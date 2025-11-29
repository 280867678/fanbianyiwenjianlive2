package org.eclipse.jetty.util.p574c;

import com.tomatolive.library.websocket.nvwebsocket.ConnectSocketParams;
import java.lang.reflect.Method;

/* renamed from: org.eclipse.jetty.util.c.f */
/* loaded from: classes.dex */
public class C20905f extends AbstractC20899a {

    /* renamed from: a */
    private final Object f65090a;

    /* renamed from: b */
    private final Method f65091b;

    /* renamed from: c */
    private final Method f65092c;

    /* renamed from: d */
    private final Method f65093d;

    /* renamed from: e */
    private final Method f65094e;

    /* renamed from: f */
    private final Method f65095f;

    /* renamed from: g */
    private final Method f65096g;

    /* renamed from: h */
    private final Method f65097h;

    /* renamed from: i */
    private final Method f65098i;

    /* renamed from: j */
    private final Method f65099j;

    /* renamed from: k */
    private volatile boolean f65100k;

    public C20905f(Object obj) {
        try {
            this.f65090a = obj;
            Class<?> cls = obj.getClass();
            this.f65091b = cls.getMethod("debug", String.class, Throwable.class);
            this.f65092c = cls.getMethod("debug", String.class, Object[].class);
            this.f65093d = cls.getMethod("info", String.class, Throwable.class);
            this.f65094e = cls.getMethod("info", String.class, Object[].class);
            this.f65095f = cls.getMethod(ConnectSocketParams.MESSAGE_WARN_TYPE, String.class, Throwable.class);
            this.f65096g = cls.getMethod(ConnectSocketParams.MESSAGE_WARN_TYPE, String.class, Object[].class);
            Method method = cls.getMethod("isDebugEnabled", new Class[0]);
            this.f65097h = cls.getMethod("setDebugEnabled", Boolean.TYPE);
            this.f65098i = cls.getMethod("getLogger", String.class);
            this.f65099j = cls.getMethod("getName", new Class[0]);
            this.f65100k = ((Boolean) method.invoke(this.f65090a, new Object[0])).booleanValue();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public String mo3419a() {
        try {
            return (String) this.f65099j.invoke(this.f65090a, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3414a(String str, Object... objArr) {
        try {
            this.f65096g.invoke(this.f65090a, objArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3407a(Throwable th) {
        mo3415a("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3415a(String str, Throwable th) {
        try {
            this.f65095f.invoke(this.f65090a, str, th);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3400b(String str, Object... objArr) {
        try {
            this.f65094e.invoke(this.f65090a, objArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3399b(Throwable th) {
        mo3401b("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3401b(String str, Throwable th) {
        try {
            this.f65093d.invoke(this.f65090a, str, th);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public boolean mo3403b() {
        return this.f65100k;
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3404a(boolean z) {
        try {
            this.f65097h.invoke(this.f65090a, Boolean.valueOf(z));
            this.f65100k = z;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3394c(String str, Object... objArr) {
        if (this.f65100k) {
            try {
                this.f65092c.invoke(this.f65090a, objArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3393c(Throwable th) {
        mo3395c("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3395c(String str, Throwable th) {
        if (this.f65100k) {
            try {
                this.f65091b.invoke(this.f65090a, str, th);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: d */
    public void mo3390d(Throwable th) {
        if (C20902d.m3427d()) {
            mo3415a(C20902d.f65083b, th);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20899a
    /* renamed from: b */
    protected AbstractC20904e mo3402b(String str) {
        try {
            return new C20905f(this.f65098i.invoke(this.f65090a, str));
        } catch (Exception e) {
            e.printStackTrace();
            return this;
        }
    }
}
