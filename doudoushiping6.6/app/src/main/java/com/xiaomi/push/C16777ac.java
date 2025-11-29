package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.Map;

/* renamed from: com.xiaomi.push.ac */
/* loaded from: classes3.dex */
public class C16777ac implements AbstractC17233w {

    /* renamed from: a */
    private static volatile C16777ac f52711a;

    /* renamed from: b */
    private AbstractC17233w f52712b;

    /* renamed from: c */
    private int f52713c = C16776ab.f52710a;

    private C16777ac(Context context) {
        this.f52712b = C16776ab.m21461a(context);
        AbstractC16662c.m22023a("create id manager is: " + this.f52713c);
    }

    /* renamed from: a */
    public static C16777ac m21460a(Context context) {
        if (f52711a == null) {
            synchronized (C16777ac.class) {
                if (f52711a == null) {
                    f52711a = new C16777ac(context.getApplicationContext());
                }
            }
        }
        return f52711a;
    }

    /* renamed from: a */
    private String m21459a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: b */
    private String m21457b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.length() > 5 ? str.substring(str.length() - 5) : str;
    }

    /* renamed from: a */
    public void m21458a(Map<String, String> map) {
        if (map != null) {
            String b = mo19054b();
            if (!TextUtils.isEmpty(b)) {
                map.put("udid", b);
            }
            String c = mo19051c();
            if (!TextUtils.isEmpty(c)) {
                map.put("oaid", c);
            }
            String d = mo19050d();
            if (!TextUtils.isEmpty(d)) {
                map.put("vaid", d);
            }
            String e = mo19049e();
            if (!TextUtils.isEmpty(e)) {
                map.put("aaid", e);
            }
            map.put("oaid_type", String.valueOf(this.f52713c));
        }
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        return this.f52712b.mo19061a();
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        return m21459a(this.f52712b.mo19054b());
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        return m21459a(this.f52712b.mo19051c());
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        return m21459a(this.f52712b.mo19050d());
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        return m21459a(this.f52712b.mo19049e());
    }

    /* renamed from: f */
    public String m21456f() {
        return "t:" + this.f52713c + " s:" + mo19061a() + " d:" + m21457b(mo19054b()) + " | " + m21457b(mo19051c()) + " | " + m21457b(mo19050d()) + " | " + m21457b(mo19049e());
    }
}
