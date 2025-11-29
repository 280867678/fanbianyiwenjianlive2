package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.xiaomi.p449b.p450a.C6192b;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p450a.C6194d;
import com.xiaomi.p449b.p451b.C6196a;

/* renamed from: com.xiaomi.push.el */
/* loaded from: classes2.dex */
public class C6452el {

    /* renamed from: a */
    private static volatile C6452el f24434a;

    /* renamed from: a */
    private Context f24435a;

    private C6452el(Context context) {
        this.f24435a = context;
    }

    /* renamed from: a */
    public static C6452el m2038a(Context context) {
        if (f24434a == null) {
            synchronized (C6452el.class) {
                if (f24434a == null) {
                    f24434a = new C6452el(context);
                }
            }
        }
        return f24434a;
    }

    /* renamed from: a */
    private void m2037a(C6194d dVar) {
        if (dVar instanceof C6193c) {
            C6196a.m3128a(this.f24435a, (C6193c) dVar);
        } else if (dVar instanceof C6192b) {
            C6196a.m3129a(this.f24435a, (C6192b) dVar);
        }
    }

    /* renamed from: a */
    public void m2036a(String str, int i, long j, long j2) {
        if (i >= 0 && j2 >= 0 && j > 0) {
            C6193c a = C6450ek.m2048a(this.f24435a, i, j, j2);
            a.m3134a(str);
            a.m3132b("3_8_5");
            m2037a(a);
        }
    }

    /* renamed from: a */
    public void m2035a(String str, Intent intent, int i, String str2) {
        if (intent != null) {
            m2033a(str, C6450ek.m2052a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), i, System.currentTimeMillis(), str2);
        }
    }

    /* renamed from: a */
    public void m2034a(String str, Intent intent, String str2) {
        if (intent != null) {
            m2033a(str, C6450ek.m2052a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), GLMapStaticValue.AM_PARAMETERNAME_NETWORK, System.currentTimeMillis(), str2);
        }
    }

    /* renamed from: a */
    public void m2033a(String str, String str2, String str3, int i, long j, String str4) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            C6192b a = C6450ek.m2044a(this.f24435a, str2, str3, i, j, str4);
            a.m3134a(str);
            a.m3132b("3_8_5");
            m2037a(a);
        }
    }

    /* renamed from: a */
    public void m2032a(String str, String str2, String str3, int i, String str4) {
        m2033a(str, str2, str3, i, System.currentTimeMillis(), str4);
    }

    /* renamed from: a */
    public void m2031a(String str, String str2, String str3, String str4) {
        m2033a(str, str2, str3, GLMapStaticValue.AM_PARAMETERNAME_MAX_RENDER_DURATION, System.currentTimeMillis(), str4);
    }

    /* renamed from: b */
    public void m2030b(String str, String str2, String str3, String str4) {
        m2033a(str, str2, str3, GLMapStaticValue.AM_PARAMETERNAME_NETWORK, System.currentTimeMillis(), str4);
    }

    /* renamed from: c */
    public void m2029c(String str, String str2, String str3, String str4) {
        m2033a(str, str2, str3, 4002, System.currentTimeMillis(), str4);
    }
}
