package handler;

import entityEmail.Folder;
import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;


public class AttachmentPolicyHandler implements EmailHandler {
    @Override
    public StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result) {
        if(email.getAttachmentCount() > 3){
            result.setFolder(Folder.QUARANTINE);
            result.getActionsLog().add("Too many attachments");
            return StatusResponceHendler.STOP;
        } else {
            result.getActionsLog().add("attachment policy is ok");
            return StatusResponceHendler.CONTINUE;
        }
    }
}
