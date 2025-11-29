package com.amap.api.p215b.p216a;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* compiled from: Request.java */
/* renamed from: com.amap.api.b.a.bm */
/* loaded from: classes.dex */
public abstract class AbstractC2290bm {

    /* renamed from: f */
    int f11166f = 20000;

    /* renamed from: g */
    int f11167g = 20000;

    /* renamed from: h */
    Proxy f11168h = null;

    /* renamed from: d */
    public abstract Map<String, String> mo13249d();

    /* renamed from: d_ */
    public abstract String mo13213d_();

    /* renamed from: e */
    public abstract Map<String, String> mo13212e();

    /* renamed from: h */
    public byte[] mo13245h() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public String m13383n() {
        return "";
    }

    /* renamed from: p */
    public boolean m13381p() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public String m13384m() {
        byte[] h = mo13245h();
        if (h == null || h.length == 0) {
            return mo13213d_();
        }
        Map<String, String> d = mo13249d();
        if (d == null) {
            return mo13213d_();
        }
        String a = C2283bk.m13404a(d);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(mo13213d_());
        stringBuffer.append("?");
        stringBuffer.append(a);
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean m13382o() {
        return !TextUtils.isEmpty(m13383n());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public byte[] m13380q() {
        byte[] h = mo13245h();
        if (h != null && h.length != 0) {
            return h;
        }
        String a = C2283bk.m13404a(mo13249d());
        return !TextUtils.isEmpty(a) ? C2369s.m13085a(a) : h;
    }

    /* renamed from: a */
    public final void m13387a(int i) {
        this.f11166f = i;
    }

    /* renamed from: b */
    public final void m13385b(int i) {
        this.f11167g = i;
    }

    /* renamed from: a */
    public final void m13386a(Proxy proxy) {
        this.f11168h = proxy;
    }
}
