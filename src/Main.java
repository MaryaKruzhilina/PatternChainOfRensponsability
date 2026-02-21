import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;
import handler.AttachmentPolicyHandler;
import handler.AutoFolderHandler;
import handler.EmailHandler;
import handler.FinalizeHendler;
import handler.SpamKeywordsHandler;
import handler.StatusResponceHendler;
import handler.ValidatorHandler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        List<EmailHandler> handlers = Arrays.asList(new ValidatorHandler(), new SpamKeywordsHandler(),
                new AttachmentPolicyHandler(), new AutoFolderHandler(), new FinalizeHendler());

        IncomingEmail email1 = new IncomingEmail("bil1@mail.com", "companysupport@gmail.com",
                "Rlkdfhjgi", "a;ksdhf", 2, "ieury");
        IncomingEmail email2 = new IncomingEmail(null, "companysupport@gmail.com",
                "Rlkdfhjgi", "a;ksdhf", 2, "ieury");
        IncomingEmail email3 = new IncomingEmail("bil1@mail.com", null,
                "Rlkdfhjgi", "a;ksdhf", 2, "ieury");
        IncomingEmail email4 = new IncomingEmail("bil1@mail.com", "company@gmail.com",
                "Rlkdfhjgi", "a;ksdhf", 2, "ieury");
        IncomingEmail email5 = new IncomingEmail("bil1@mail.com", "companysupport@gmail.com",
                "Rlkd bitcoin fhjgi", "a;ksdhf", 3, "ieury");
        IncomingEmail email6 = new IncomingEmail("bil1@mail.com", "companyjobs@gmail.com",
                "Rlkdfhjgi", "a;ksdhf", 6, "ieury");
        IncomingEmail email7 = new IncomingEmail("bil1@mail.com", "companyjobs@gmail.com",
                null, "a;ksdhf", 6, "ieury");

        List<IncomingEmail> incomingEmails = new ArrayList<>();
        incomingEmails.add(email1);
        incomingEmails.add(email2);
        incomingEmails.add(email3);
        incomingEmails.add(email4);
        incomingEmails.add(email5);
        incomingEmails.add(email6);
        incomingEmails.add(email7);

        for(IncomingEmail email : incomingEmails){
            ProcessingResult processingResult = new ProcessingResult();

            for(EmailHandler emailHandler : handlers) {
                if (emailHandler.emailHendler(email, processingResult).equals(StatusResponceHendler.STOP)) {
                    break;
                }
            }
            System.out.println(processingResult.toString());
        }
    }

}