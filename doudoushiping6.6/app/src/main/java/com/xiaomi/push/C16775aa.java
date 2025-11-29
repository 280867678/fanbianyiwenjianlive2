package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.lang.reflect.Method;

/* renamed from: com.xiaomi.push.aa */
/* loaded from: classes3.dex */
class C16775aa implements AbstractC17233w {

    /* renamed from: a */
    private Context f52703a;

    /* renamed from: b */
    private Class<?> f52704b;

    /* renamed from: c */
    private Object f52705c;

    /* renamed from: d */
    private Method f52706d = null;

    /* renamed from: e */
    private Method f52707e = null;

    /* renamed from: f */
    private Method f52708f = null;

    /* renamed from: g */
    private Method f52709g = null;

    public C16775aa(Context context) {
        this.f52703a = context;
        m21462b(context);
    }

    /* renamed from: a */
    private String m21463a(Context context, Method method) {
        Object obj = this.f52705c;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception e) {
            AbstractC16662c.m22021a("miui invoke error", e);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m21464a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    /* renamed from: b */
    private void m21462b(Context context) {
        try {
            this.f52704b = C17076je.m19647a(context, "com.android.id.impl.IdProviderImpl");
            this.f52705c = this.f52704b.newInstance();
            this.f52706d = this.f52704b.getMethod("getUDID", Context.class);
            this.f52707e = this.f52704b.getMethod("getOAID", Context.class);
            this.f52708f = this.f52704b.getMethod("getVAID", Context.class);
            this.f52709g = this.f52704b.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            AbstractC16662c.m22021a("miui load class error", e);
        }
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        return (this.f52704b == null || this.f52705c == null) ? false : true;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        return m21463a(this.f52703a, this.f52707e);
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        return m21463a(this.f52703a, this.f52708f);
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        return m21463a(this.f52703a, this.f52709g);
    }
}
