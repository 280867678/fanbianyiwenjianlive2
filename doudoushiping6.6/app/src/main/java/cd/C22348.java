package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̖̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22348 extends C22349 {

    /* renamed from: ̙̖̖̙̗̗̗  reason: not valid java name and contains not printable characters */
    protected Throwable f67912;

    /* renamed from: ̙̙̙̖  reason: not valid java name and contains not printable characters */
    public static C22348 m72618(@AbstractC22905 String str) {
        return m69655(str, true, C22348.class.getClassLoader());
    }

    /* renamed from: ̖ */
    public static C22348 m69656(@AbstractC22905 String str, boolean z) {
        return m69655(str, z, C22348.class.getClassLoader());
    }

    /* renamed from: ̖ */
    public static C22348 m69655(@AbstractC22905 String str, boolean z, @AbstractC22926 ClassLoader classLoader) {
        Throwable th;
        try {
            try {
                return m69652(Class.forName(str, z, classLoader), (Throwable) null);
            } catch (Throwable th2) {
                th = th2;
                return m69652((Class<?>) null, th);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ̖̙ */
    public static C22348 m69653(@AbstractC22926 Class<?> cls) {
        return m69652(cls, cls == null ? new Exception(CryptoBox.decrypt("242F1296684A219E5881AA69E01C6980")) : null);
    }

    /* renamed from: ̗ */
    private static C22348 m69652(@AbstractC22926 Class<?> cls, @AbstractC22926 Throwable th) {
        C22348 r0 = new C22348();
        r0.f67914 = cls;
        r0.f67912 = th;
        return r0;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public static C22348 m72617(@AbstractC22926 Object obj) {
        if (obj == null) {
            return m69653(null);
        }
        return m69653(obj.getClass()).mo72624(obj);
    }

    protected C22348() {
    }

    /* renamed from: ̙̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    public Throwable m72625() {
        return this.f67912;
    }

    /* renamed from: ̖̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    protected boolean m72620() {
        return m72619() || this.f67912 != null;
    }

    /* renamed from: ̖̖̖̖̖̙  reason: not valid java name and contains not printable characters */
    protected boolean m72619() {
        return this.f67914 == null;
    }

    /* renamed from: ̖ */
    public C22348 mo69643(@AbstractC22926 Class<?>... clsArr) {
        if (m72619()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo69643(clsArr);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    @Override // cd.C22349
    public <R> R newInstance(@AbstractC22926 Object... objArr) {
        if (m72620()) {
            return null;
        }
        try {
            this.f67912 = null;
            return (R) super.newInstance(objArr);
        } catch (Throwable th) {
            this.f67912 = th;
            return null;
        }
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public C22348 mo72624(@AbstractC22926 Object obj) {
        if (m72619()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo72624(obj);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    /* renamed from: ̙̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    public C22348 mo72626() {
        super.mo72626();
        return this;
    }

    /* renamed from: ̙̙̗̙  reason: not valid java name and contains not printable characters */
    public C22348 mo72621(@AbstractC22905 String str) {
        if (m72619()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo72621(str);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    @Override // cd.C22349
    public <R> R get() {
        if (m72620()) {
            return null;
        }
        try {
            this.f67912 = null;
            return (R) super.get();
        } catch (Throwable th) {
            this.f67912 = th;
            return null;
        }
    }

    @Override // cd.C22349
    public <R> R get(@AbstractC22926 Object obj) {
        if (m72620()) {
            return null;
        }
        try {
            this.f67912 = null;
            return (R) super.get(obj);
        } catch (Throwable th) {
            this.f67912 = th;
            return null;
        }
    }

    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public C22348 mo72622(@AbstractC22926 Object obj) {
        if (m72620()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo72622(obj);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    /* renamed from: ̗̖ */
    public C22348 mo69642(@AbstractC22926 Object obj, @AbstractC22926 Object obj2) {
        if (m72620()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo69642(obj, obj2);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    /* renamed from: ̗̙ */
    public C22348 mo69644(@AbstractC22905 String str, @AbstractC22926 Class<?>... clsArr) {
        if (m72619()) {
            return this;
        }
        try {
            this.f67912 = null;
            super.mo69644(str, clsArr);
        } catch (Throwable th) {
            this.f67912 = th;
        }
        return this;
    }

    @Override // cd.C22349
    public <R> R call(@AbstractC22926 Object... objArr) {
        if (m72620()) {
            return null;
        }
        try {
            this.f67912 = null;
            return (R) super.call(objArr);
        } catch (Throwable th) {
            this.f67912 = th;
            return null;
        }
    }

    @Override // cd.C22349
    /* renamed from: ̖ */
    public <R> R mo69649(@AbstractC22926 Object obj, @AbstractC22926 Object... objArr) {
        if (m72620()) {
            return null;
        }
        try {
            this.f67912 = null;
            return (R) super.mo69649(obj, objArr);
        } catch (Throwable th) {
            this.f67912 = th;
            return null;
        }
    }
}
