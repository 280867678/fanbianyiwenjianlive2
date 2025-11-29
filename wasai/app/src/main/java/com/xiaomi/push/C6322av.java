package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.lang.reflect.Method;

/* renamed from: com.xiaomi.push.av */
/* loaded from: classes2.dex */
class C6322av implements AbstractC6317ar {

    /* renamed from: a */
    private Context f24042a;

    /* renamed from: a */
    private Class<?> f24043a;

    /* renamed from: a */
    private Object f24044a;

    /* renamed from: a */
    private Method f24045a = null;

    /* renamed from: b */
    private Method f24046b = null;

    /* renamed from: c */
    private Method f24047c = null;

    /* renamed from: d */
    private Method f24048d = null;

    public C6322av(Context context) {
        this.f24042a = context;
        m2635a(context);
    }

    /* renamed from: a */
    private String m2633a(Context context, Method method) {
        Object obj = this.f24044a;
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
            AbstractC6188c.m3171a("miui invoke error", e);
            return null;
        }
    }

    /* renamed from: a */
    private void m2635a(Context context) {
        try {
            this.f24043a = C6749t.m417a(context, "com.android.id.impl.IdProviderImpl");
            this.f24044a = this.f24043a.newInstance();
            this.f24045a = this.f24043a.getMethod("getUDID", Context.class);
            this.f24046b = this.f24043a.getMethod("getOAID", Context.class);
            this.f24047c = this.f24043a.getMethod("getVAID", Context.class);
            this.f24048d = this.f24043a.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            AbstractC6188c.m3171a("miui load class error", e);
        }
    }

    /* renamed from: a */
    public static boolean m2634a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        return (this.f24043a == null || this.f24044a == null) ? false : true;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        return m2633a(this.f24042a, this.f24046b);
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        return m2633a(this.f24042a, this.f24047c);
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        return m2633a(this.f24042a, this.f24048d);
    }
}
