package p462i;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: i.a0 */
/* loaded from: classes2.dex */
public final class C7541a0 extends C7548d {

    /* renamed from: m */
    private final Socket f27380m;

    public C7541a0(Socket socket) {
        C7234l.m30617e(socket, "socket");
        this.f27380m = socket;
    }

    @Override // p462i.C7548d
    /* renamed from: t */
    protected IOException mo25683t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p462i.C7548d
    /* renamed from: x */
    protected void mo25471x() {
        Logger logger;
        Level level;
        StringBuilder sb;
        Logger logger2;
        Exception exc;
        Logger logger3;
        try {
            this.f27380m.close();
        } catch (AssertionError e) {
            if (!C7570p.m32195e(e)) {
                throw e;
            }
            logger3 = C7571q.f27422a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e;
            logger2 = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f27380m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        } catch (Exception e2) {
            logger = C7571q.f27422a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e2;
            logger2 = logger;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f27380m);
            logger2.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
