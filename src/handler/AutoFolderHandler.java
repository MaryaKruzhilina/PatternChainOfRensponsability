package handler;

import entityEmail.Folder;
import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;

public class AutoFolderHandler implements EmailHandler {
    @Override
    public StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result) {
        if(email.getTo() == null || email.getTo().isEmpty()){
            result.getActionsLog().add("Place TO is null");
            return StatusResponceHendler.CONTINUE;
        }
        String to = email.getTo();
        if (to.toLowerCase().contains("support@")) {
            result.setFolder(Folder.INBOX);
            result.getTags().add("support");
        }
        if (to.toLowerCase().contains("jobs@")) {
            result.setFolder(Folder.INBOX);
            result.getTags().add("jobs");
        }
        result.getActionsLog().add("auto folder handler is complete");
        return StatusResponceHendler.CONTINUE;
    }
}
