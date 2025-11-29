package tencent.p704vt;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* compiled from: Okio.java */
/* renamed from: tencent.vt.q */
/* loaded from: classes.dex */
public final class C5974q extends C5967c {

    /* renamed from: k */
    public final /* synthetic */ Socket f22813k;

    public C5974q(Socket socket) {
        this.f22813k = socket;
    }

    @Override // tencent.p704vt.C5967c
    /* renamed from: l */
    public IOException mo2093l(@Nullable IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // tencent.p704vt.C5967c
    /* renamed from: m */
    public void mo2092m() {
        try {
            this.f22813k.close();
        } catch (AssertionError e) {
            if (Okio.m2100b(e)) {
                Logger logger = Okio.f22808a;
                Level level = Level.WARNING;
                StringBuilder T = outline.m3646T("Failed to close timed out socket ");
                T.append(this.f22813k);
                logger.log(level, T.toString(), (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e2) {
            Logger logger2 = Okio.f22808a;
            Level level2 = Level.WARNING;
            StringBuilder T2 = outline.m3646T("Failed to close timed out socket ");
            T2.append(this.f22813k);
            logger2.log(level2, T2.toString(), (Throwable) e2);
        }
    }
}
