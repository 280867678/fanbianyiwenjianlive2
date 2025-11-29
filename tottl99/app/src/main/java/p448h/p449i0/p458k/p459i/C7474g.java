package p448h.p449i0.p458k.p459i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.C7450c;
import p448h.p449i0.p458k.C7462h;
import p448h.p449i0.p458k.p459i.C7482j;

/* renamed from: h.i0.k.i.g */
/* loaded from: classes2.dex */
public final class C7474g implements AbstractC7484k {

    /* renamed from: b */
    public static final C7476b f27250b = new C7476b(null);

    /* renamed from: a */
    private static final C7482j.AbstractC7483a f27249a = new C7475a();

    /* renamed from: h.i0.k.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7475a implements C7482j.AbstractC7483a {
        C7475a() {
        }

        @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
        /* renamed from: a */
        public boolean mo25785a(SSLSocket sSLSocket) {
            C7234l.m30617e(sSLSocket, "sslSocket");
            return C7450c.f27210e.mo25747b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
        /* renamed from: b */
        public AbstractC7484k mo25786b(SSLSocket sSLSocket) {
            C7234l.m30617e(sSLSocket, "sslSocket");
            return new C7474g();
        }
    }

    /* renamed from: h.i0.k.i.g$b */
    /* loaded from: classes2.dex */
    public static final class C7476b {
        private C7476b() {
        }

        public /* synthetic */ C7476b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7482j.AbstractC7483a mo25787a() {
            return C7474g.f27249a;
        }
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: a */
    public boolean mo25768a(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: b */
    public boolean mo25769b() {
        return C7450c.f27210e.mo25747b();
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: c */
    public String mo25770c(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: d */
    public void mo25771d(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (mo25768a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C7234l.m30616d(parameters, "sslParameters");
            Object[] array = C7462h.f27232c.mo25764b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
