package org.eclipse.jetty.util.p572a;

import com.umeng.commonsdk.proguard.C16041ao;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.eclipse.jetty.util.p572a.C20859a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.a.f */
/* loaded from: classes.dex */
public class C20874f implements C20859a.AbstractC20863c {

    /* renamed from: c */
    protected boolean f65045c;

    /* renamed from: d */
    protected Class<?> f65046d;

    /* renamed from: e */
    protected Map<String, Method> f65047e;

    /* renamed from: f */
    protected Map<String, C20881b> f65048f;

    /* renamed from: g */
    protected Set<String> f65049g;

    /* renamed from: m */
    private static final AbstractC20904e f65043m = C20902d.m3444a(C20874f.class);

    /* renamed from: a */
    public static final Object[] f65036a = new Object[0];

    /* renamed from: b */
    public static final Object[] f65037b = {null};

    /* renamed from: n */
    private static final Map<Class<?>, AbstractC20880a> f65044n = new HashMap();

    /* renamed from: h */
    public static final AbstractC20880a f65038h = new AbstractC20880a() { // from class: org.eclipse.jetty.util.a.f.1
        @Override // org.eclipse.jetty.util.p572a.C20874f.AbstractC20880a
        /* renamed from: a */
        public Object mo3510a(Number number) {
            return new Short(number.shortValue());
        }
    };

    /* renamed from: i */
    public static final AbstractC20880a f65039i = new AbstractC20880a() { // from class: org.eclipse.jetty.util.a.f.2
        @Override // org.eclipse.jetty.util.p572a.C20874f.AbstractC20880a
        /* renamed from: a */
        public Object mo3510a(Number number) {
            return new Integer(number.intValue());
        }
    };

    /* renamed from: j */
    public static final AbstractC20880a f65040j = new AbstractC20880a() { // from class: org.eclipse.jetty.util.a.f.3
        @Override // org.eclipse.jetty.util.p572a.C20874f.AbstractC20880a
        /* renamed from: a */
        public Object mo3510a(Number number) {
            return new Float(number.floatValue());
        }
    };

    /* renamed from: k */
    public static final AbstractC20880a f65041k = new AbstractC20880a() { // from class: org.eclipse.jetty.util.a.f.4
        @Override // org.eclipse.jetty.util.p572a.C20874f.AbstractC20880a
        /* renamed from: a */
        public Object mo3510a(Number number) {
            return number instanceof Long ? number : new Long(number.longValue());
        }
    };

    /* renamed from: l */
    public static final AbstractC20880a f65042l = new AbstractC20880a() { // from class: org.eclipse.jetty.util.a.f.5
        @Override // org.eclipse.jetty.util.p572a.C20874f.AbstractC20880a
        /* renamed from: a */
        public Object mo3510a(Number number) {
            return number instanceof Double ? number : new Double(number.doubleValue());
        }
    };

    /* renamed from: org.eclipse.jetty.util.a.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC20880a {
        /* renamed from: a */
        Object mo3510a(Number number);
    }

    static {
        f65044n.put(Short.class, f65038h);
        f65044n.put(Short.TYPE, f65038h);
        f65044n.put(Integer.class, f65039i);
        f65044n.put(Integer.TYPE, f65039i);
        f65044n.put(Long.class, f65041k);
        f65044n.put(Long.TYPE, f65041k);
        f65044n.put(Float.class, f65040j);
        f65044n.put(Float.TYPE, f65040j);
        f65044n.put(Double.class, f65042l);
        f65044n.put(Double.TYPE, f65042l);
    }

    /* renamed from: a */
    public static AbstractC20880a m3520a(Class<?> cls) {
        return f65044n.get(cls);
    }

    public C20874f(Class<?> cls) {
        this(cls, null, true);
    }

    public C20874f(Class<?> cls, String[] strArr) {
        this(cls, new HashSet(Arrays.asList(strArr)), true);
    }

    public C20874f(Class<?> cls, Set<String> set) {
        this(cls, set, true);
    }

    public C20874f(Class<?> cls, Set<String> set, boolean z) {
        this.f65047e = new HashMap();
        this.f65048f = new HashMap();
        this.f65046d = cls;
        this.f65049g = set;
        this.f65045c = z;
        m3521a();
    }

    public C20874f(Class<?> cls, boolean z) {
        this(cls, null, z);
    }

    /* renamed from: a */
    protected void m3521a() {
        Method[] methods;
        String str;
        for (Method method : this.f65046d.getMethods()) {
            if (!Modifier.isStatic(method.getModifiers()) && method.getDeclaringClass() != Object.class) {
                String name = method.getName();
                int length = method.getParameterTypes().length;
                if (length != 0) {
                    if (length == 1 && name.startsWith("set") && name.length() > 3) {
                        String str2 = name.substring(3, 4).toLowerCase(Locale.ENGLISH) + name.substring(4);
                        if (m3512c(str2, method)) {
                            m3514b(str2, method);
                        }
                    }
                } else if (method.getReturnType() != null) {
                    if (name.startsWith(C16041ao.f49850ac) && name.length() > 2) {
                        str = name.substring(2, 3).toLowerCase(Locale.ENGLISH) + name.substring(3);
                    } else if (name.startsWith("get") && name.length() > 3) {
                        str = name.substring(3, 4).toLowerCase(Locale.ENGLISH) + name.substring(4);
                    }
                    if (m3512c(str, method)) {
                        m3517a(str, method);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected void m3517a(String str, Method method) {
        this.f65047e.put(str, method);
    }

    /* renamed from: b */
    protected void m3514b(String str, Method method) {
        this.f65048f.put(str, new C20881b(str, method));
    }

    /* renamed from: a */
    protected C20881b m3518a(String str) {
        return this.f65048f.get(str);
    }

    /* renamed from: c */
    protected boolean m3512c(String str, Method method) {
        Set<String> set = this.f65049g;
        return set == null || !set.contains(str);
    }

    /* renamed from: b */
    protected int m3515b() {
        Set<String> set = this.f65049g;
        if (set == null) {
            return 0;
        }
        return set.size();
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public Object mo3500a(Map map) {
        try {
            Object newInstance = this.f65046d.newInstance();
            m3519a(newInstance, map);
            return newInstance;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public int m3519a(Object obj, Map<?, ?> map) {
        int i = 0;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            C20881b a = m3518a((String) entry.getKey());
            if (a != null) {
                try {
                    a.m3508a(obj, entry.getValue());
                    i++;
                } catch (Exception e) {
                    AbstractC20904e eVar = f65043m;
                    eVar.mo3414a(this.f65046d.getName() + "#" + a.m3509a() + " not set from " + entry.getValue().getClass().getName() + "=" + entry.getValue().toString(), new Object[0]);
                    m3516a(e);
                }
            }
        }
        return i;
    }

    @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c
    /* renamed from: a */
    public void mo3501a(Object obj, C20859a.AbstractC20866f fVar) {
        if (this.f65045c) {
            fVar.mo3534a((Class) this.f65046d);
        }
        for (Map.Entry<String, Method> entry : this.f65047e.entrySet()) {
            try {
                fVar.mo3530a(entry.getKey(), entry.getValue().invoke(obj, f65036a));
            } catch (Exception e) {
                f65043m.mo3414a("{} property '{}' excluded. (errors)", this.f65046d.getName(), entry.getKey());
                m3516a(e);
            }
        }
    }

    /* renamed from: a */
    protected void m3516a(Throwable th) {
        f65043m.mo3390d(th);
    }

    /* renamed from: org.eclipse.jetty.util.a.f$b */
    /* loaded from: classes.dex */
    public static class C20881b {

        /* renamed from: a */
        protected String f65050a;

        /* renamed from: b */
        protected Method f65051b;

        /* renamed from: c */
        protected AbstractC20880a f65052c;

        /* renamed from: d */
        protected Class<?> f65053d;

        /* renamed from: e */
        protected Class<?> f65054e;

        public C20881b(String str, Method method) {
            this.f65050a = str;
            this.f65051b = method;
            this.f65053d = method.getParameterTypes()[0];
            this.f65052c = (AbstractC20880a) C20874f.f65044n.get(this.f65053d);
            if (this.f65052c == null && this.f65053d.isArray()) {
                this.f65054e = this.f65053d.getComponentType();
                this.f65052c = (AbstractC20880a) C20874f.f65044n.get(this.f65054e);
            }
        }

        /* renamed from: a */
        public String m3509a() {
            return this.f65050a;
        }

        /* renamed from: b */
        public Method m3507b() {
            return this.f65051b;
        }

        /* renamed from: c */
        public AbstractC20880a m3505c() {
            return this.f65052c;
        }

        /* renamed from: d */
        public Class<?> m3504d() {
            return this.f65053d;
        }

        /* renamed from: e */
        public Class<?> m3503e() {
            return this.f65054e;
        }

        /* renamed from: f */
        public boolean m3502f() {
            return this.f65052c != null;
        }

        /* renamed from: a */
        public void m3508a(Object obj, Object obj2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            if (obj2 == null) {
                this.f65051b.invoke(obj, C20874f.f65037b);
            } else {
                m3506b(obj, obj2);
            }
        }

        /* renamed from: b */
        protected void m3506b(Object obj, Object obj2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
            if (!this.f65053d.isEnum()) {
                AbstractC20880a aVar = this.f65052c;
                if (aVar != null && (obj2 instanceof Number)) {
                    this.f65051b.invoke(obj, aVar.mo3510a((Number) obj2));
                } else if (Character.TYPE.equals(this.f65053d) || Character.class.equals(this.f65053d)) {
                    this.f65051b.invoke(obj, Character.valueOf(String.valueOf(obj2).charAt(0)));
                } else if (this.f65054e == null || !obj2.getClass().isArray()) {
                    this.f65051b.invoke(obj, obj2);
                } else if (this.f65052c == null) {
                    int length = Array.getLength(obj2);
                    Object newInstance = Array.newInstance(this.f65054e, length);
                    try {
                        System.arraycopy(obj2, 0, newInstance, 0, length);
                        this.f65051b.invoke(obj, newInstance);
                    } catch (Exception e) {
                        C20874f.f65043m.mo3390d(e);
                        this.f65051b.invoke(obj, obj2);
                    }
                } else {
                    Object[] objArr = (Object[]) obj2;
                    Object newInstance2 = Array.newInstance(this.f65054e, objArr.length);
                    for (int i = 0; i < objArr.length; i++) {
                        try {
                            Array.set(newInstance2, i, this.f65052c.mo3510a((Number) objArr[i]));
                        } catch (Exception e2) {
                            C20874f.f65043m.mo3390d(e2);
                            this.f65051b.invoke(obj, obj2);
                            return;
                        }
                    }
                    this.f65051b.invoke(obj, newInstance2);
                }
            } else if (obj2 instanceof Enum) {
                this.f65051b.invoke(obj, obj2);
            } else {
                this.f65051b.invoke(obj, Enum.valueOf(this.f65053d, obj2.toString()));
            }
        }
    }
}
