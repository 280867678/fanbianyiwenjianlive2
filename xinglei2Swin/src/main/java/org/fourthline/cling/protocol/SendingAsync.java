package org.fourthline.cling.protocol;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.transport.RouterException;
import org.seamless.util.Exceptions;

public abstract class SendingAsync implements Runnable {
    private static final Logger log = Logger.getLogger(UpnpService.class.getName());
    private final UpnpService upnpService;

    protected abstract void execute() throws RouterException;

    protected SendingAsync(UpnpService upnpService) {
        this.upnpService = upnpService;
    }

    public UpnpService getUpnpService() {
        return this.upnpService;
    }

    public void run() {
        try {
            execute();
        } catch (Throwable e) {
            Throwable unwrap = Exceptions.unwrap(e);
            String str = "': ";
            if (unwrap instanceof InterruptedException) {
                Logger logger = log;
                Level level = Level.INFO;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interrupted protocol '");
                stringBuilder.append(getClass().getSimpleName());
                stringBuilder.append(str);
                stringBuilder.append(e);
                logger.log(level, stringBuilder.toString(), unwrap);
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Fatal error while executing protocol '");
            stringBuilder2.append(getClass().getSimpleName());
            stringBuilder2.append(str);
            stringBuilder2.append(e);
            throw new RuntimeException(stringBuilder2.toString(), e);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
