package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.x */
/* loaded from: classes3.dex */
public class C17234x implements AbstractC17233w, InvocationHandler {

    /* renamed from: a */
    private static final String[][] f54830a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* renamed from: k */
    private Context f54840k;

    /* renamed from: b */
    private Class f54831b = null;

    /* renamed from: c */
    private Class f54832c = null;

    /* renamed from: d */
    private Method f54833d = null;

    /* renamed from: e */
    private Method f54834e = null;

    /* renamed from: f */
    private Method f54835f = null;

    /* renamed from: g */
    private Method f54836g = null;

    /* renamed from: h */
    private Method f54837h = null;

    /* renamed from: i */
    private Method f54838i = null;

    /* renamed from: j */
    private Method f54839j = null;

    /* renamed from: l */
    private final Object f54841l = new Object();

    /* renamed from: m */
    private volatile int f54842m = 0;

    /* renamed from: n */
    private volatile long f54843n = 0;

    /* renamed from: o */
    private volatile C17235a f54844o = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.x$a */
    /* loaded from: classes3.dex */
    public class C17235a {

        /* renamed from: a */
        Boolean f54845a;

        /* renamed from: b */
        String f54846b;

        /* renamed from: c */
        String f54847c;

        /* renamed from: d */
        String f54848d;

        /* renamed from: e */
        String f54849e;

        private C17235a() {
            this.f54845a = null;
            this.f54846b = null;
            this.f54847c = null;
            this.f54848d = null;
            this.f54849e = null;
        }

        /* renamed from: a */
        boolean m19047a() {
            if (!TextUtils.isEmpty(this.f54846b) || !TextUtils.isEmpty(this.f54847c) || !TextUtils.isEmpty(this.f54848d) || !TextUtils.isEmpty(this.f54849e)) {
                this.f54845a = true;
            }
            return this.f54845a != null;
        }
    }

    public C17234x(Context context) {
        this.f54840k = context.getApplicationContext();
        m19060a(context);
        m19053b(context);
    }

    /* renamed from: a */
    private static Class<?> m19059a(Context context, String str) {
        try {
            return C17076je.m19647a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m19055a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t = (T) method.invoke(obj, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Method m19058a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private void m19060a(Context context) {
        Class<?> a = m19059a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = f54830a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> a2 = m19059a(context, strArr2[0]);
            Class<?> a3 = m19059a(context, strArr2[1]);
            if (a2 != null && a3 != null) {
                m19052b("found class in index " + i);
                cls2 = a3;
                cls = a2;
                break;
            }
            i++;
            cls2 = a3;
            cls = a2;
        }
        this.f54831b = a;
        this.f54833d = m19058a(a, "InitSdk", Context.class, cls);
        this.f54832c = cls;
        this.f54834e = m19058a(cls2, "getUDID", new Class[0]);
        this.f54835f = m19058a(cls2, "getOAID", new Class[0]);
        this.f54836g = m19058a(cls2, "getVAID", new Class[0]);
        this.f54837h = m19058a(cls2, "getAAID", new Class[0]);
        this.f54838i = m19058a(cls2, "isSupported", new Class[0]);
        this.f54839j = m19058a(cls2, "shutDown", new Class[0]);
    }

    /* renamed from: a */
    private void m19056a(String str) {
        if (this.f54844o == null) {
            long j = this.f54843n;
            long elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
            int i = this.f54842m;
            if (elapsedRealtime > 3000 && i < 3) {
                synchronized (this.f54841l) {
                    if (this.f54843n == j && this.f54842m == i) {
                        m19052b("retry, current count is " + i);
                        this.f54842m = this.f54842m + 1;
                        m19053b(this.f54840k);
                        j = this.f54843n;
                        elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                    }
                }
            }
            if (this.f54844o == null && j >= 0 && elapsedRealtime <= 3000 && Looper.myLooper() != Looper.getMainLooper()) {
                synchronized (this.f54841l) {
                    if (this.f54844o == null) {
                        try {
                            m19052b(str + " wait...");
                            this.f54841l.wait(3000L);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m19057a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    /* renamed from: b */
    private void m19053b(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        elapsedRealtime = -elapsedRealtime;
        Class cls = this.f54832c;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                m19055a(this.f54833d, this.f54831b.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.f54832c}, this));
            } catch (Throwable th) {
                m19052b("call init sdk error:" + th);
            }
            this.f54843n = elapsedRealtime;
        }
        this.f54843n = elapsedRealtime;
    }

    /* renamed from: b */
    private static void m19052b(String str) {
        AbstractC16662c.m22023a("mdid:" + str);
    }

    /* renamed from: f */
    private void m19048f() {
        synchronized (this.f54841l) {
            try {
                this.f54841l.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        m19056a("isSupported");
        return this.f54844o != null && Boolean.TRUE.equals(this.f54844o.f54845a);
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        m19056a("getUDID");
        if (this.f54844o == null) {
            return null;
        }
        return this.f54844o.f54846b;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        m19056a("getOAID");
        if (this.f54844o == null) {
            return null;
        }
        return this.f54844o.f54847c;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        m19056a("getVAID");
        if (this.f54844o == null) {
            return null;
        }
        return this.f54844o.f54848d;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        m19056a("getAAID");
        if (this.f54844o == null) {
            return null;
        }
        return this.f54844o.f54849e;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f54843n = SystemClock.elapsedRealtime();
        if (objArr != null) {
            C17235a aVar = new C17235a();
            int length = objArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !m19057a(obj2)) {
                    aVar.f54846b = (String) m19055a(this.f54834e, obj2, new Object[0]);
                    aVar.f54847c = (String) m19055a(this.f54835f, obj2, new Object[0]);
                    aVar.f54848d = (String) m19055a(this.f54836g, obj2, new Object[0]);
                    aVar.f54849e = (String) m19055a(this.f54837h, obj2, new Object[0]);
                    aVar.f54845a = (Boolean) m19055a(this.f54838i, obj2, new Object[0]);
                    m19055a(this.f54839j, obj2, new Object[0]);
                    if (aVar.m19047a()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("has get succ, check duplicate:");
                        if (this.f54844o != null) {
                            z = true;
                        }
                        sb.append(z);
                        m19052b(sb.toString());
                        synchronized (C17234x.class) {
                            if (this.f54844o == null) {
                                this.f54844o = aVar;
                            }
                        }
                    }
                }
                i++;
            }
        }
        m19048f();
        return null;
    }
}
