package handler;

import entityEmail.Folder;
import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;

public class FinalizeHendler implements EmailHandler {
    @Override
    public StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result) {
        if(result.getFolder() == null){
            result.setFolder(Folder.INBOX);
        }
        result.getActionsLog().add("finalize");
        return StatusResponceHendler.CONTINUE;
    }
}
