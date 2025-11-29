package p460i;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.a0 */
/* loaded from: classes2.dex */
public final class C7568a0 extends C7575d {

    /* renamed from: m */
    private final Socket f30229m;

    public C7568a0(Socket socket) {
        C7261l.m1863e(socket, "socket");
        this.f30229m = socket;
    }

    @Override // p460i.C7575d
    /* renamed from: t */
    protected IOException mo667t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p460i.C7575d
    /* renamed from: x */
    protected void mo663x() {
        Logger logger;
        Level level;
        StringBuilder sb;
        Logger logger2;
        Exception exc;
        Logger logger3;
        try {
            this.f30229m.close();
        } catch (AssertionError e) {
            if (!C7597p.m567e(e)) {
                throw e;
            }
            logger3 = C7598q.f30271a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e;
            logger2 = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f30229m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        } catch (Exception e2) {
            logger = C7598q.f30271a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e2;
            logger2 = logger;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f30229m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
