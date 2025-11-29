package tencent.p735wt;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p766xt.SubscriberInfo;

/* renamed from: tencent.wt.p */
/* loaded from: classes.dex */
public class SubscriberMethodFinder {

    /* renamed from: a */
    public static final Map<Class<?>, List<SubscriberMethod>> f23999a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final C6315a[] f24000b = new C6315a[4];

    /* compiled from: SubscriberMethodFinder.java */
    /* renamed from: tencent.wt.p$a */
    /* loaded from: classes.dex */
    public static class C6315a {

        /* renamed from: a */
        public final List<SubscriberMethod> f24001a = new ArrayList();

        /* renamed from: b */
        public final Map<Class, Object> f24002b = new HashMap();

        /* renamed from: c */
        public final Map<String, Class> f24003c = new HashMap();

        /* renamed from: d */
        public final StringBuilder f24004d = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);

        /* renamed from: e */
        public Class<?> f24005e;

        /* renamed from: f */
        public boolean f24006f;

        /* renamed from: g */
        public SubscriberInfo f24007g;

        /* renamed from: a */
        public boolean m1703a(Method method, Class<?> cls) {
            Object put = this.f24002b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (m1702b((Method) put, cls)) {
                    this.f24002b.put(cls, this);
                } else {
                    throw new IllegalStateException();
                }
            }
            return m1702b(method, cls);
        }

        /* renamed from: b */
        public final boolean m1702b(Method method, Class<?> cls) {
            this.f24004d.setLength(0);
            this.f24004d.append(method.getName());
            StringBuilder sb = this.f24004d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.f24004d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.f24003c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f24003c.put(sb2, put);
            return false;
        }

        /* renamed from: c */
        public void m1701c() {
            if (this.f24006f) {
                this.f24005e = null;
                return;
            }
            Class<? super Object> superclass = this.f24005e.getSuperclass();
            this.f24005e = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.")) {
                this.f24005e = null;
            }
        }
    }

    public SubscriberMethodFinder(List<Object> list, boolean z, boolean z2) {
    }

    /* renamed from: a */
    public final void m1706a(C6315a aVar) {
        Method[] methodArr;
        Subscribe mVar;
        try {
            methodArr = aVar.f24005e.getDeclaredMethods();
        } catch (Throwable unused) {
            methodArr = aVar.f24005e.getMethods();
            aVar.f24006f = true;
        }
        for (Method method : methodArr) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && (mVar = (Subscribe) method.getAnnotation(Subscribe.class)) != null) {
                    Class<?> cls = parameterTypes[0];
                    if (aVar.m1703a(method, cls)) {
                        aVar.f24001a.add(new SubscriberMethod(method, cls, mVar.threadMode(), mVar.priority(), mVar.sticky()));
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final List<SubscriberMethod> m1705b(C6315a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f24001a);
        aVar.f24001a.clear();
        aVar.f24002b.clear();
        aVar.f24003c.clear();
        int i = 0;
        aVar.f24004d.setLength(0);
        aVar.f24005e = null;
        aVar.f24006f = false;
        aVar.f24007g = null;
        synchronized (f24000b) {
            while (true) {
                if (i >= 4) {
                    break;
                }
                C6315a[] aVarArr = f24000b;
                if (aVarArr[i] == null) {
                    aVarArr[i] = aVar;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final C6315a m1704c() {
        synchronized (f24000b) {
            for (int i = 0; i < 4; i++) {
                C6315a[] aVarArr = f24000b;
                C6315a aVar = aVarArr[i];
                if (aVar != null) {
                    aVarArr[i] = null;
                    return aVar;
                }
            }
            return new C6315a();
        }
    }
}
