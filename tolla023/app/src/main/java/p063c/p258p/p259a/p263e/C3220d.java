package p063c.p258p.p259a.p263e;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* renamed from: c.p.a.e.d */
/* loaded from: classes.dex */
class C3220d implements HostnameVerifier {

    /* renamed from: a */
    public String f13276a;

    public C3220d(String str) {
        this.f13276a = str;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f13276a) || !(obj instanceof C3220d)) {
            return false;
        }
        String str = ((C3220d) obj).f13276a;
        if (!TextUtils.isEmpty(str)) {
            return this.f13276a.equals(str);
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f13276a, sSLSession);
    }
}
