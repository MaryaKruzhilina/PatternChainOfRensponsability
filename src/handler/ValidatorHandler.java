package handler;

import entityEmail.Folder;
import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;

public class ValidatorHandler implements EmailHandler {
    @Override
    public StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result) {
        if(email.getSubject()==null || email.getFrom()==null ||  email.getTo()==null){

            if(email.getSubject()==null){
                result.getActionsLog().add("Subject is null");
            }
            if(email.getFrom()==null){
                result.getActionsLog().add("Place FROM is null");
            }
            if(email.getTo()==null){
                result.getActionsLog().add("Place TO is null");
            }
            result.setFolder(Folder.REJECTED);
            return StatusResponceHendler.STOP;
        }
        result.getActionsLog().add("validation is ok");
        return StatusResponceHendler.CONTINUE;
    }
}
