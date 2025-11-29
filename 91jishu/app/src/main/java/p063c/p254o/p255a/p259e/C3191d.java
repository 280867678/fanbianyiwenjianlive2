package p063c.p254o.p255a.p259e;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* renamed from: c.o.a.e.d */
/* loaded from: classes.dex */
class C3191d implements HostnameVerifier {

    /* renamed from: a */
    public String f13221a;

    public C3191d(String str) {
        this.f13221a = str;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13221a) || !(obj instanceof C3191d)) {
            return false;
        }
        String str = ((C3191d) obj).f13221a;
        if (!TextUtils.isEmpty(str)) {
            return this.f13221a.equals(str);
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f13221a, sSLSession);
    }
}
