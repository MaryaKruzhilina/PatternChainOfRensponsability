package handler;

import entityEmail.IncomingEmail;
import entityEmail.ProcessingResult;

public interface EmailHandler {
    StatusResponceHendler emailHendler(IncomingEmail email, ProcessingResult result);
}
