package p063c.p254o.p255a.p259e;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* renamed from: c.o.a.e.d */
/* loaded from: classes.dex */
class C3173d implements HostnameVerifier {

    /* renamed from: a */
    public String f13215a;

    public C3173d(String str) {
        this.f13215a = str;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13215a) || !(obj instanceof C3173d)) {
            return false;
        }
        String str = ((C3173d) obj).f13215a;
        if (!TextUtils.isEmpty(str)) {
            return this.f13215a.equals(str);
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f13215a, sSLSession);
    }
}
