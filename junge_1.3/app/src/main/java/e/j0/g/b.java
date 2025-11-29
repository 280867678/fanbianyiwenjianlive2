package e.j0.g;

import d.h.a;
import d.j.b.d;
import e.j;
import e.j0.c;
import e.m;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public int f3071a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3072b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3073c;

    /* renamed from: d  reason: collision with root package name */
    public final List<m> f3074d;

    public b(List<m> list) {
        d.d(list, "connectionSpecs");
        this.f3074d = list;
    }

    public final m a(SSLSocket sSLSocket) {
        m mVar;
        boolean z;
        String[] strArr;
        d.d(sSLSocket, "sslSocket");
        int i = this.f3071a;
        int size = this.f3074d.size();
        while (true) {
            if (i >= size) {
                mVar = null;
                break;
            }
            mVar = this.f3074d.get(i);
            if (mVar.b(sSLSocket)) {
                this.f3071a = i + 1;
                break;
            }
            i++;
        }
        if (mVar != null) {
            int i2 = this.f3071a;
            int size2 = this.f3074d.size();
            while (true) {
                if (i2 >= size2) {
                    z = false;
                    break;
                } else if (this.f3074d.get(i2).b(sSLSocket)) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            this.f3072b = z;
            boolean z2 = this.f3073c;
            d.d(sSLSocket, "sslSocket");
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            d.c(enabledCipherSuites, "socketEnabledCipherSuites");
            d.d(mVar, "$this$effectiveCipherSuites");
            d.d(enabledCipherSuites, "socketEnabledCipherSuites");
            String[] strArr2 = mVar.f3377c;
            if (strArr2 != null) {
                j.b bVar = j.t;
                Comparator<String> comparator = j.f3028b;
                enabledCipherSuites = c.o(enabledCipherSuites, strArr2, j.f3028b);
            }
            if (mVar.f3378d != null) {
                String[] enabledProtocols = sSLSocket.getEnabledProtocols();
                d.c(enabledProtocols, "sslSocket.enabledProtocols");
                strArr = c.o(enabledProtocols, mVar.f3378d, a.f2900b);
            } else {
                strArr = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            d.c(supportedCipherSuites, "supportedCipherSuites");
            j.b bVar2 = j.t;
            Comparator<String> comparator2 = j.f3028b;
            Comparator<String> comparator3 = j.f3028b;
            byte[] bArr = c.f3038a;
            d.d(supportedCipherSuites, "$this$indexOf");
            d.d("TLS_FALLBACK_SCSV", "value");
            d.d(comparator3, "comparator");
            int length = supportedCipherSuites.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (((j.a) comparator3).compare(supportedCipherSuites[i3], "TLS_FALLBACK_SCSV") == 0) {
                    break;
                }
                i3++;
            }
            if (z2 && i3 != -1) {
                String str = supportedCipherSuites[i3];
                d.c(str, "supportedCipherSuites[indexOfFallbackScsv]");
                d.d(enabledCipherSuites, "$this$concat");
                d.d(str, "value");
                Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
                d.c(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                enabledCipherSuites = (String[]) copyOf;
                d.d(enabledCipherSuites, "$this$lastIndex");
                enabledCipherSuites[enabledCipherSuites.length - 1] = str;
            }
            m.a aVar = new m.a(mVar);
            aVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
            d.c(strArr, "tlsVersionsIntersection");
            aVar.e((String[]) Arrays.copyOf(strArr, strArr.length));
            m a2 = aVar.a();
            if (a2.c() != null) {
                sSLSocket.setEnabledProtocols(a2.f3378d);
            }
            if (a2.a() != null) {
                sSLSocket.setEnabledCipherSuites(a2.f3377c);
            }
            return mVar;
        }
        StringBuilder i4 = b.a.a.a.a.i("Unable to find acceptable protocols. isFallback=");
        i4.append(this.f3073c);
        i4.append(',');
        i4.append(" modes=");
        i4.append(this.f3074d);
        i4.append(',');
        i4.append(" supported protocols=");
        String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
        d.b(enabledProtocols2);
        String arrays = Arrays.toString(enabledProtocols2);
        d.c(arrays, "java.util.Arrays.toString(this)");
        i4.append(arrays);
        throw new UnknownServiceException(i4.toString());
    }
}
