package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* renamed from: com.xiaomi.push.as */
/* loaded from: classes2.dex */
class C6318as implements AbstractC6317ar, InvocationHandler {

    /* renamed from: a */
    private static final String[][] f24020a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* renamed from: a */
    private Context f24023a;

    /* renamed from: a */
    private Class f24025a = null;

    /* renamed from: b */
    private Class f24028b = null;

    /* renamed from: a */
    private Method f24027a = null;

    /* renamed from: b */
    private Method f24029b = null;

    /* renamed from: c */
    private Method f24030c = null;

    /* renamed from: d */
    private Method f24031d = null;

    /* renamed from: e */
    private Method f24032e = null;

    /* renamed from: f */
    private Method f24033f = null;

    /* renamed from: g */
    private Method f24034g = null;

    /* renamed from: a */
    private final Object f24026a = new Object();

    /* renamed from: a */
    private volatile int f24021a = 0;

    /* renamed from: a */
    private volatile long f24022a = 0;

    /* renamed from: a */
    private volatile C6319a f24024a = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.as$a */
    /* loaded from: classes2.dex */
    public class C6319a {

        /* renamed from: a */
        Boolean f24036a;

        /* renamed from: a */
        String f24037a;

        /* renamed from: b */
        String f24038b;

        /* renamed from: c */
        String f24039c;

        /* renamed from: d */
        String f24040d;

        private C6319a() {
            this.f24036a = null;
            this.f24037a = null;
            this.f24038b = null;
            this.f24039c = null;
            this.f24040d = null;
        }

        /* renamed from: a */
        boolean m2638a() {
            if (!TextUtils.isEmpty(this.f24037a) || !TextUtils.isEmpty(this.f24038b) || !TextUtils.isEmpty(this.f24039c) || !TextUtils.isEmpty(this.f24040d)) {
                this.f24036a = true;
            }
            return this.f24036a != null;
        }
    }

    public C6318as(Context context) {
        this.f24023a = context.getApplicationContext();
        m2646a(context);
        m2640b(context);
    }

    /* renamed from: a */
    private static Class<?> m2645a(Context context, String str) {
        try {
            return C6749t.m417a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m2641a(Method method, Object obj, Object... objArr) {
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
    private static Method m2644a(Class<?> cls, String str, Class<?>... clsArr) {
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
    private void m2647a() {
        synchronized (this.f24026a) {
            try {
                this.f24026a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m2646a(Context context) {
        Class<?> a = m2645a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = f24020a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> a2 = m2645a(context, strArr2[0]);
            Class<?> a3 = m2645a(context, strArr2[1]);
            if (a2 != null && a3 != null) {
                m2639b("found class in index " + i);
                cls2 = a3;
                cls = a2;
                break;
            }
            i++;
            cls2 = a3;
            cls = a2;
        }
        this.f24025a = a;
        this.f24027a = m2644a(a, "InitSdk", Context.class, cls);
        this.f24028b = cls;
        this.f24029b = m2644a(cls2, "getUDID", new Class[0]);
        this.f24030c = m2644a(cls2, "getOAID", new Class[0]);
        this.f24031d = m2644a(cls2, "getVAID", new Class[0]);
        this.f24032e = m2644a(cls2, "getAAID", new Class[0]);
        this.f24033f = m2644a(cls2, "isSupported", new Class[0]);
        this.f24034g = m2644a(cls2, "shutDown", new Class[0]);
    }

    /* renamed from: a */
    private void m2642a(String str) {
        if (this.f24024a == null) {
            long j = this.f24022a;
            long elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
            int i = this.f24021a;
            if (elapsedRealtime > 3000 && i < 3) {
                synchronized (this.f24026a) {
                    if (this.f24022a == j && this.f24021a == i) {
                        m2639b("retry, current count is " + i);
                        this.f24021a = this.f24021a + 1;
                        m2640b(this.f24023a);
                        j = this.f24022a;
                        elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                    }
                }
            }
            if (this.f24024a == null && j >= 0 && elapsedRealtime <= 3000 && Looper.myLooper() != Looper.getMainLooper()) {
                synchronized (this.f24026a) {
                    if (this.f24024a == null) {
                        try {
                            m2639b(str + " wait...");
                            this.f24026a.wait(3000L);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m2643a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    /* renamed from: b */
    private void m2640b(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        elapsedRealtime = -elapsedRealtime;
        Class cls = this.f24028b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                m2641a(this.f24027a, this.f24025a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.f24028b}, this));
            } catch (Throwable th) {
                m2639b("call init sdk error:" + th);
            }
            this.f24022a = elapsedRealtime;
        }
        this.f24022a = elapsedRealtime;
    }

    /* renamed from: b */
    private static void m2639b(String str) {
        AbstractC6188c.m3173a("mdid:" + str);
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        m2642a("getUDID");
        if (this.f24024a == null) {
            return null;
        }
        return this.f24024a.f24037a;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        m2642a("isSupported");
        return this.f24024a != null && Boolean.TRUE.equals(this.f24024a.f24036a);
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        m2642a("getOAID");
        if (this.f24024a == null) {
            return null;
        }
        return this.f24024a.f24038b;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        m2642a("getVAID");
        if (this.f24024a == null) {
            return null;
        }
        return this.f24024a.f24039c;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        m2642a("getAAID");
        if (this.f24024a == null) {
            return null;
        }
        return this.f24024a.f24040d;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f24022a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            C6319a aVar = new C6319a();
            int length = objArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !m2643a(obj2)) {
                    aVar.f24037a = (String) m2641a(this.f24029b, obj2, new Object[0]);
                    aVar.f24038b = (String) m2641a(this.f24030c, obj2, new Object[0]);
                    aVar.f24039c = (String) m2641a(this.f24031d, obj2, new Object[0]);
                    aVar.f24040d = (String) m2641a(this.f24032e, obj2, new Object[0]);
                    aVar.f24036a = (Boolean) m2641a(this.f24033f, obj2, new Object[0]);
                    m2641a(this.f24034g, obj2, new Object[0]);
                    if (aVar.m2638a()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("has get succ, check duplicate:");
                        if (this.f24024a != null) {
                            z = true;
                        }
                        sb.append(z);
                        m2639b(sb.toString());
                        synchronized (C6318as.class) {
                            if (this.f24024a == null) {
                                this.f24024a = aVar;
                            }
                        }
                    }
                }
                i++;
            }
        }
        m2647a();
        return null;
    }
}
