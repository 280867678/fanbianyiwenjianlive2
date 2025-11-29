package cn.jiguang.p079al;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: cn.jiguang.al.c */
/* loaded from: classes.dex */
public class C0935c {

    /* renamed from: a */
    private String f5259a = "";

    /* renamed from: b */
    private Context f5260b;

    public C0935c(Context context) {
        this.f5260b = context;
    }

    /* renamed from: a */
    public String m20809a() {
        String b = C0933b.m20820a(this.f5260b).m20815b(this.f5259a);
        return TextUtils.isEmpty(b) ? "" : b;
    }

    /* renamed from: a */
    public void m20808a(String str) {
        this.f5259a = str;
    }

    /* renamed from: b */
    public String m20807b() {
        String c = C0933b.m20820a(this.f5260b).m20814c();
        return c == null ? "" : c;
    }

    /* renamed from: c */
    public String m20806c() {
        String a = C0933b.m20820a(this.f5260b).m20819a(this.f5259a);
        return a == null ? "" : a;
    }
}
