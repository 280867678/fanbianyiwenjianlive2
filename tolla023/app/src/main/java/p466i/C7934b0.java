package p466i;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.b0 */
/* loaded from: classes2.dex */
public final class C7934b0 extends C7937d {

    /* renamed from: m */
    private final Socket f31091m;

    public C7934b0(Socket socket) {
        C7603l.m1980e(socket, "socket");
        this.f31091m = socket;
    }

    @Override // p466i.C7937d
    /* renamed from: t */
    protected IOException mo713t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p466i.C7937d
    /* renamed from: x */
    protected void mo709x() {
        Logger logger;
        Level level;
        StringBuilder sb;
        Logger logger2;
        Exception exc;
        Logger logger3;
        try {
            this.f31091m.close();
        } catch (AssertionError e) {
            if (!C7964q.m602e(e)) {
                throw e;
            }
            logger3 = C7965r.f31143a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e;
            logger2 = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f31091m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        } catch (Exception e2) {
            logger = C7965r.f31143a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e2;
            logger2 = logger;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f31091m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
