package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.Map;

/* renamed from: com.xiaomi.push.ax */
/* loaded from: classes2.dex */
public class C6324ax implements AbstractC6317ar {

    /* renamed from: a */
    private static volatile C6324ax f24050a;

    /* renamed from: a */
    private int f24051a = C6323aw.f24049a;

    /* renamed from: a */
    private AbstractC6317ar f24052a;

    private C6324ax(Context context) {
        this.f24052a = C6323aw.m2632a(context);
        AbstractC6188c.m3173a("create id manager is: " + this.f24051a);
    }

    /* renamed from: a */
    public static C6324ax m2631a(Context context) {
        if (f24050a == null) {
            synchronized (C6324ax.class) {
                if (f24050a == null) {
                    f24050a = new C6324ax(context.getApplicationContext());
                }
            }
        }
        return f24050a;
    }

    /* renamed from: a */
    private String m2630a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: b */
    private String m2628b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.length() > 5 ? str.substring(str.length() - 5) : str;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        return m2630a(this.f24052a.mo26295a());
    }

    /* renamed from: a */
    public void m2629a(Map<String, String> map) {
        if (map != null) {
            String a = mo26295a();
            if (!TextUtils.isEmpty(a)) {
                map.put("udid", a);
            }
            String b = mo2584b();
            if (!TextUtils.isEmpty(b)) {
                map.put("oaid", b);
            }
            String c = mo2583c();
            if (!TextUtils.isEmpty(c)) {
                map.put("vaid", c);
            }
            String d = mo2582d();
            if (!TextUtils.isEmpty(d)) {
                map.put("aaid", d);
            }
            map.put("oaid_type", String.valueOf(this.f24051a));
        }
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        return this.f24052a.m2648a();
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        return m2630a(this.f24052a.mo2584b());
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        return m2630a(this.f24052a.mo2583c());
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        return m2630a(this.f24052a.mo2582d());
    }

    /* renamed from: e */
    public String m2627e() {
        return "t:" + this.f24051a + " s:" + mo26295a() + " d:" + m2628b(mo26295a()) + " | " + m2628b(mo2584b()) + " | " + m2628b(mo2583c()) + " | " + m2628b(mo2582d());
    }
}
