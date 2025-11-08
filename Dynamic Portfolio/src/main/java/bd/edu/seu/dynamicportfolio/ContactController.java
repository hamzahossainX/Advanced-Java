package bd.edu.seu.dynamicportfolio;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactController {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Value("${app.contact.receiver-email}")
    private String receiverEmail;


    @GetMapping("/")
    public String showContactForm(Model model, HttpSession session) {
        generateCaptcha(model, session);
        return "index";
    }


    @PostMapping("/submit-contact")
    public String submitContact(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "email", required = false) String email,
            @RequestParam(name = "phone", required = false) String phone,
            @RequestParam(name = "message", required = false) String message,
            @RequestParam(name = "captcha", required = false) String captchaUserAnswer,
            Model model,
            HttpSession session) {

        boolean hasError = false;


        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("error_name", "Name field is required.");
            hasError = true;
        }
        if (message == null || message.trim().isEmpty()) {
            model.addAttribute("error_message", "Message field is required.");
            hasError = true;
        }

        if ((email == null || email.trim().isEmpty()) && (phone == null || phone.trim().isEmpty())) {
            model.addAttribute("error_contact", "Phone or email, any one of the fields is required.");
            hasError = true;
        }


        Integer expectedSum = (Integer) session.getAttribute("captchaSum");
        if (expectedSum == null) {
            model.addAttribute("error_captcha", "Session expired. Please reload.");
            hasError = true;
        } else {
            try {
                if (captchaUserAnswer == null || captchaUserAnswer.trim().isEmpty()) {
                    model.addAttribute("error_captcha", "Captcha answer is required.");
                    hasError = true;
                } else {
                    int userAnswer = Integer.parseInt(captchaUserAnswer.trim());
                    if (userAnswer != expectedSum) {
                        model.addAttribute("error_captcha", "Incorrect answer.");
                        hasError = true;
                    }
                }
            } catch (NumberFormatException e) {
                model.addAttribute("error_captcha", "Please enter a valid number.");
                hasError = true;
            }
        }


        if (hasError) {
            model.addAttribute("name", name);
            model.addAttribute("email", email);
            model.addAttribute("phone", phone);
            model.addAttribute("message", message);
            generateCaptcha(model, session);
            return "index";
        }


        System.out.println("\n---  New Contact Submission  ---");
        System.out.println(" Name: " + name);
        System.out.println(" Email: " + (email != null && !email.trim().isEmpty() ? email : "N/A"));
        System.out.println(" Phone: " + (phone != null && !phone.trim().isEmpty() ? phone : "N/A"));
        System.out.println(" Message: " + message);
        System.out.println("------------------------------------\n");


        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom(senderEmail);
            mailMessage.setTo(receiverEmail);
            mailMessage.setSubject("Website Contact: " + name);
            mailMessage.setText(
                    "You have a new message!\n\n" +
                            "Name: " + name + "\n" +
                            "Email: " + (email == null || email.trim().isEmpty() ? "Not Provided" : email) + "\n" +
                            "Phone: " + (phone == null || phone.trim().isEmpty() ? "Not Provided" : phone) + "\n\n" +
                            "Message:\n" + message
            );

            mailSender.send(mailMessage);
            System.out.println(" Email successfully sent to " + receiverEmail);
            model.addAttribute("success_message", "Thank you! Your message has been sent successfully.");

        } catch (Exception e) {
            System.err.println(" Error sending email: " + e.getMessage());

            model.addAttribute("error_general", "We received your message, but email notification failed temporarily.");
        }


        generateCaptcha(model, session);


        return "index";
    }


    private void generateCaptcha(Model model, HttpSession session) {
        int num1 = (int) (Math.random() * 10) + 1;
        int num2 = (int) (Math.random() * 10) + 1;
        session.setAttribute("captchaSum", num1 + num2);
        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
    }
}