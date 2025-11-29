package cn.jiguang.net;

import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public class DefaultHostVerifier implements HostnameVerifier {

    /* renamed from: a */
    public String f6227a;

    public DefaultHostVerifier(String str) {
        this.f6227a = null;
        this.f6227a = str;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        C1037c.m20344c("DefaultHostVerifier", "host:" + str + ",checkHost:" + this.f6227a);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f6227a, str);
    }
}
