package cd;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̖̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22349 {
    public static final String LOG_TAG = "Reflector";

    /* renamed from: ̖̖̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    protected Object f67913;

    /* renamed from: ̖̙̙̗̖̖̗  reason: not valid java name and contains not printable characters */
    protected Class<?> f67914;

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    protected Method f67915;

    /* renamed from: ̙̖̖̗̖̖̙  reason: not valid java name and contains not printable characters */
    protected Field f67916;

    /* renamed from: ̙̖̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    protected Constructor f67917;

    /* renamed from: ̙̙̙̙  reason: not valid java name and contains not printable characters */
    public static C22349 m72632(@AbstractC22905 String str) throws Exception {
        return m69645(str, true, C22349.class.getClassLoader());
    }

    /* renamed from: ̗ */
    public static C22349 m69646(@AbstractC22905 String str, boolean z) throws Exception {
        return m69645(str, z, C22349.class.getClassLoader());
    }

    /* renamed from: ̗ */
    public static C22349 m69645(@AbstractC22905 String str, boolean z, @AbstractC22926 ClassLoader classLoader) throws Exception {
        try {
            return m72630(Class.forName(str, z, classLoader));
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public static C22349 m72630(@AbstractC22905 Class<?> cls) {
        C22349 r0 = new C22349();
        r0.f67914 = cls;
        return r0;
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public static C22349 m72631(@AbstractC22905 Object obj) throws Exception {
        return m72630(obj.getClass()).mo72624(obj);
    }

    /* renamed from: ̗ */
    public C22349 mo69643(@AbstractC22926 Class<?>... clsArr) throws Exception {
        try {
            this.f67917 = this.f67914.getDeclaredConstructor(clsArr);
            this.f67917.setAccessible(true);
            this.f67916 = null;
            this.f67915 = null;
            return this;
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }

    public <R> R newInstance(@AbstractC22926 Object... objArr) throws Exception {
        Constructor constructor = this.f67917;
        if (constructor != null) {
            try {
                return (R) constructor.newInstance(objArr);
            } catch (InvocationTargetException e) {
                throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), e.getTargetException());
            } catch (Throwable th) {
                throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
            }
        } else {
            throw new Exception(CryptoBox.decrypt("ABE0E02AA611094E693D7AA27004D9476D7BECC94A9E275C"));
        }
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    protected Object m72633(@AbstractC22926 Object obj) throws Exception {
        if (obj == null || this.f67914.isInstance(obj)) {
            return obj;
        }
        throw new Exception(CryptoBox.decrypt("DED948501A3260A87C3CB54ECCEEB475") + obj + CryptoBox.decrypt("DF4F7C479D85A37F8FFB4B99A1ACA025C80A6935D923582D91C88F8BDDDF8FED") + this.f67914 + CryptoBox.decrypt("5E1F92D9EEC1A136"));
    }

    /* renamed from: ̗ */
    protected void m69647(@AbstractC22926 Object obj, @AbstractC22926 Member member, @AbstractC22905 String str) throws Exception {
        if (member == null) {
            throw new Exception(str + CryptoBox.decrypt("8A37C197D451F06A3C29DBA6835829C6"));
        } else if (obj != null || Modifier.isStatic(member.getModifiers())) {
            m72633(obj);
        } else {
            throw new Exception(CryptoBox.decrypt("978CF4020DBCE0268863EA59A5C383CC"));
        }
    }

    /* renamed from: ̗̗̗ */
    public C22349 mo72624(@AbstractC22926 Object obj) throws Exception {
        this.f67913 = m72633(obj);
        return this;
    }

    /* renamed from: ̙̖̖̖̙̙ */
    public C22349 mo72626() {
        this.f67913 = null;
        return this;
    }

    /* renamed from: ̖̙̙̗ */
    public C22349 mo72621(@AbstractC22905 String str) throws Exception {
        try {
            this.f67916 = m72634(str);
            this.f67916.setAccessible(true);
            this.f67917 = null;
            this.f67915 = null;
            return this;
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }

    /* renamed from: ̙̙̙̗  reason: not valid java name and contains not printable characters */
    protected Field m72634(@AbstractC22905 String str) throws NoSuchFieldException {
        try {
            return this.f67914.getField(str);
        } catch (NoSuchFieldException e) {
            for (Class<?> cls = this.f67914; cls != null; cls = cls.getSuperclass()) {
                try {
                    return cls.getDeclaredField(str);
                } catch (NoSuchFieldException unused) {
                }
            }
            throw e;
        }
    }

    public <R> R get() throws Exception {
        return (R) get(this.f67913);
    }

    public <R> R get(@AbstractC22926 Object obj) throws Exception {
        m69647(obj, this.f67916, CryptoBox.decrypt("8E2A26511B8988B3"));
        try {
            return (R) this.f67916.get(obj);
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }

    /* renamed from: ̗̖̗ */
    public C22349 mo72622(@AbstractC22926 Object obj) throws Exception {
        return mo69642(this.f67913, obj);
    }

    /* renamed from: ̗̗ */
    public C22349 mo69642(@AbstractC22926 Object obj, @AbstractC22926 Object obj2) throws Exception {
        m69647(obj, this.f67916, CryptoBox.decrypt("8E2A26511B8988B3"));
        try {
            this.f67916.set(obj, obj2);
            return this;
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }

    /* renamed from: ̗ */
    public C22349 mo69644(@AbstractC22905 String str, @AbstractC22926 Class<?>... clsArr) throws Exception {
        try {
            this.f67915 = m69648(str, clsArr);
            this.f67915.setAccessible(true);
            this.f67917 = null;
            this.f67916 = null;
            return this;
        } catch (NoSuchMethodException e) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), e);
        }
    }

    /* renamed from: ̖ */
    protected Method m69648(@AbstractC22905 String str, @AbstractC22926 Class<?>... clsArr) throws NoSuchMethodException {
        try {
            return this.f67914.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            for (Class<?> cls = this.f67914; cls != null; cls = cls.getSuperclass()) {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused) {
                }
            }
            throw e;
        }
    }

    public <R> R call(@AbstractC22926 Object... objArr) throws Exception {
        return (R) mo69649(this.f67913, objArr);
    }

    /* renamed from: ̖ */
    public <R> R mo69649(@AbstractC22926 Object obj, @AbstractC22926 Object... objArr) throws Exception {
        m69647(obj, this.f67915, CryptoBox.decrypt("001D2762A753560B"));
        try {
            return (R) this.f67915.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), e.getTargetException());
        } catch (Throwable th) {
            throw new Exception(CryptoBox.decrypt("5DDEFA90E18126E5"), th);
        }
    }
}
