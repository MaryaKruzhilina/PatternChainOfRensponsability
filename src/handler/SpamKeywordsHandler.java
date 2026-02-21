package handler;

import entityEmail.Folder;
import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;

import java.util.Arrays;
import java.util.List;

public class SpamKeywordsHandler implements EmailHandler {
    private final static List<String> SPAM_KEYWORDS = Arrays.asList("free", "winner", "prize", "bitcoin");
    private final static String TAG = "spam_suspected";
    @Override
    public StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result) {
        if(email.getSubject() == null){
            result.getActionsLog().add("Subject is null");
            return StatusResponceHendler.CONTINUE;
        }
        if(isSpam(email)) {
            result.getTags().add(TAG);
        }
        result.getActionsLog().add("spam handler is completed");
        return StatusResponceHendler.CONTINUE;
    }

    private boolean isSpam(IncomingEmail email) {
        for (String keyword : SPAM_KEYWORDS) {
            if(email.getSubject().toLowerCase().contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}
