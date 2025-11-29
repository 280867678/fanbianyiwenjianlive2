package tencent.p456nt;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.Interceptor;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Request;
import tencent.p425mt.ExchangeFinder;
import tencent.p425mt.Transmitter;

/* renamed from: tencent.nt.h */
/* loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a */
    public final OkHttpClient f15048a;

    public RetryAndFollowUpInterceptor(OkHttpClient a0Var) {
        this.f15048a = a0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x017b, code lost:
        if (r4.equals("HEAD") == false) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0185  */
    /* JADX WARN: Type inference failed for: r19v0, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [tencent.mt.e, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r3v48 */
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p332jt.C2793i0 mo61a(tencent.p332jt.Interceptor.AbstractC2808a r27) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p456nt.RetryAndFollowUpInterceptor.mo61a(tencent.jt.x$a):tencent.jt.i0");
    }

    /* renamed from: b */
    public final boolean m6686b(IOException iOException, Transmitter kVar, boolean z, Request d0Var) {
        boolean z2;
        if (!this.f15048a.f12049w) {
            return false;
        }
        if (z) {
            AbstractC2790h0 h0Var = d0Var.f12101d;
            if (iOException instanceof FileNotFoundException) {
                return false;
            }
        }
        if (!(!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && !z))) {
            return false;
        }
        ExchangeFinder eVar = kVar.f14066h;
        synchronized (eVar.f14017c) {
            z2 = eVar.f14023i;
        }
        return z2 && kVar.f14066h.m6970c();
    }

    /* renamed from: c */
    public final int m6685c(C2793i0 i0Var, int i) {
        String c = i0Var.f12176f.m7605c("Retry-After");
        if (c == null) {
            c = null;
        }
        if (c == null) {
            return i;
        }
        if (c.matches("\\d+")) {
            return Integer.valueOf(c).intValue();
        }
        return Integer.MAX_VALUE;
    }
}
