package com;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: ۖۢۢۖۢۢۢۢۢۢۖۖۖۖۢۖۢۖۢۢۖۢۖۢۖۢۖۢۢۖ */
/* renamed from: com.gL */
/* loaded from: classes6.dex */
public final class C5181gL extends C3992cm {

    /* renamed from: k */
    public final /* synthetic */ Socket f15418k;

    public C5181gL(Socket socket) {
        this.f15418k = socket;
    }

    @Override // com.C3992cm
    /* renamed from: a */
    public IOException mo52380a(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.C3992cm
    /* renamed from: h */
    public void mo52379h() {
        StringBuilder sb;
        Level level;
        Logger logger;
        Exception exc;
        try {
            this.f15418k.close();
        } catch (AssertionError e) {
            if (C5200ge.m52355a(e)) {
                Logger logger2 = C5200ge.f15460a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e;
                logger = logger2;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f15418k);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
            throw e;
        } catch (Exception e2) {
            Logger logger3 = C5200ge.f15460a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e2;
            logger = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f15418k);
            logger.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
