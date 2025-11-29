package f;

import b.b.a.a.a;
import d.j.b.d;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class x extends b {
    public final Socket l;

    public x(Socket socket) {
        d.d(socket, "socket");
        this.l = socket;
    }

    @Override // f.b
    public IOException j(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.b
    public void k() {
        StringBuilder sb;
        Level level;
        Logger logger;
        Exception exc;
        try {
            this.l.close();
        } catch (AssertionError e2) {
            if (a.B(e2)) {
                Logger logger2 = o.f3456a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e2;
                logger = logger2;
                sb.append("Failed to close timed out socket ");
                sb.append(this.l);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
            throw e2;
        } catch (Exception e3) {
            Logger logger3 = o.f3456a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e3;
            logger = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.l);
            logger.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
