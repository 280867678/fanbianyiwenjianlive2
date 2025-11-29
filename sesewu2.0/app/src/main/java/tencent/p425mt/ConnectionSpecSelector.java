package tencent.p425mt;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import tencent.p332jt.C2776b;
import tencent.p332jt.CipherSuite;
import tencent.p332jt.ConnectionSpec;
import tencent.p332jt.OkHttpClient;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p583s1.outline;

/* renamed from: tencent.mt.c */
/* loaded from: classes.dex */
public final class ConnectionSpecSelector {

    /* renamed from: a */
    public final List<ConnectionSpec> f13997a;

    /* renamed from: b */
    public int f13998b = 0;

    /* renamed from: c */
    public boolean f13999c;

    /* renamed from: d */
    public boolean f14000d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        this.f13997a = list;
    }

    /* renamed from: a */
    public ConnectionSpec m6980a(SSLSocket sSLSocket) {
        ConnectionSpec nVar;
        boolean z;
        String[] strArr;
        String[] strArr2;
        int i = this.f13998b;
        int size = this.f13997a.size();
        while (true) {
            if (i >= size) {
                nVar = null;
                break;
            }
            nVar = this.f13997a.get(i);
            if (nVar.m7627a(sSLSocket)) {
                this.f13998b = i + 1;
                break;
            }
            i++;
        }
        if (nVar != null) {
            int i2 = this.f13998b;
            while (true) {
                if (i2 >= this.f13997a.size()) {
                    z = false;
                    break;
                } else if (this.f13997a.get(i2).m7627a(sSLSocket)) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            this.f13999c = z;
            Internal cVar = Internal.f12973a;
            boolean z2 = this.f14000d;
            Objects.requireNonNull((OkHttpClient.C2774a) cVar);
            if (nVar.f12243c != null) {
                Map<String, CipherSuite> map = CipherSuite.f12209b;
                strArr = C3002e.m7291q(C2776b.f12081a, sSLSocket.getEnabledCipherSuites(), nVar.f12243c);
            } else {
                strArr = sSLSocket.getEnabledCipherSuites();
            }
            if (nVar.f12244d != null) {
                strArr2 = C3002e.m7291q(C3002e.f12983i, sSLSocket.getEnabledProtocols(), nVar.f12244d);
            } else {
                strArr2 = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            Map<String, CipherSuite> map2 = CipherSuite.f12209b;
            C2776b bVar = C2776b.f12081a;
            byte[] bArr = C3002e.f12975a;
            int length = supportedCipherSuites.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (bVar.compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                    break;
                } else {
                    i3++;
                }
            }
            if (z2 && i3 != -1) {
                String str = supportedCipherSuites[i3];
                int length2 = strArr.length + 1;
                String[] strArr3 = new String[length2];
                System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
                strArr3[length2 - 1] = str;
                strArr = strArr3;
            }
            boolean z3 = nVar.f12241a;
            if (!z3) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                String[] strArr4 = (String[]) strArr.clone();
                if (!z3) {
                    throw new IllegalStateException("no TLS versions for cleartext connections");
                } else if (strArr2.length != 0) {
                    String[] strArr5 = (String[]) strArr2.clone();
                    if (strArr5 != null) {
                        sSLSocket.setEnabledProtocols(strArr5);
                    }
                    if (strArr4 != null) {
                        sSLSocket.setEnabledCipherSuites(strArr4);
                    }
                    return nVar;
                } else {
                    throw new IllegalArgumentException("At least one TLS version is required");
                }
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        } else {
            StringBuilder T = outline.m3646T("Unable to find acceptable protocols. isFallback=");
            T.append(this.f14000d);
            T.append(", modes=");
            T.append(this.f13997a);
            T.append(", supported protocols=");
            T.append(Arrays.toString(sSLSocket.getEnabledProtocols()));
            throw new UnknownServiceException(T.toString());
        }
    }
}
