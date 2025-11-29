package cn.jiguang.p073af;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: cn.jiguang.af.c */
/* loaded from: classes.dex */
public class C0923c {

    /* renamed from: a */
    private String f5229a = "";

    /* renamed from: b */
    private Context f5230b;

    public C0923c(Context context) {
        this.f5230b = context;
    }

    /* renamed from: a */
    public String m20840a() {
        String b = C0921b.m20850a(this.f5230b).m20846b(this.f5229a);
        return TextUtils.isEmpty(b) ? "" : b;
    }

    /* renamed from: b */
    public String m20839b() {
        String c = C0921b.m20850a(this.f5230b).m20845c();
        return c == null ? "" : c;
    }

    /* renamed from: c */
    public String m20838c() {
        String a = C0921b.m20850a(this.f5230b).m20849a(this.f5229a);
        return a == null ? "" : a;
    }
}
