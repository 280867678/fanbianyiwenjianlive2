package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import com.didi.drouter.remote.RemoteBridge;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.exoplayer2.util.s7 */
/* loaded from: classes6.dex */
public class C1847s7<T> {
    public static final Map<Class<?>, Object> OooO = new ConcurrentHashMap();
    public static final Map<Class<?>, WeakReference<Object>> OooOO0 = new ConcurrentHashMap();
    public final Class<T> OooO0O0;
    public Object OooO0Oo;
    public int OooO0o;
    public String OooO0o0;
    public WeakReference<LifecycleOwner> OooO0oO;
    @Nullable
    public T OooO0oo;
    public final Map<Class<?>, C2065y7> OooO00o = new ConcurrentHashMap();
    @NonNull
    public String OooO0OO = "";

    /* renamed from: com.google.android.exoplayer2.util.s7$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 implements InvocationHandler {
        public Object OooO00o;

        public OooO0O0(Object obj) {
            this.OooO00o = obj;
        }

        public static boolean OooO00o(Object obj) {
            return (obj instanceof AbstractC1525j7) || (obj instanceof AbstractC1561k7) || (obj instanceof AbstractC1596l7) || (obj instanceof AbstractC1631m7) || (obj instanceof AbstractC1667n7) || (obj instanceof AbstractC1703o7) || (obj instanceof AbstractC1776q7);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object[] objArr2 = (Object[]) objArr[0];
            if (objArr2 == null) {
                objArr2 = new Object[]{null};
            }
            Object obj2 = this.OooO00o;
            if ((obj2 instanceof AbstractC1525j7) && objArr2.length == 0) {
                return ((AbstractC1525j7) obj2).call();
            }
            Object obj3 = this.OooO00o;
            if ((obj3 instanceof AbstractC1561k7) && objArr2.length == 1) {
                return ((AbstractC1561k7) obj3).OooO00o(objArr2[0]);
            }
            Object obj4 = this.OooO00o;
            if ((obj4 instanceof AbstractC1596l7) && objArr2.length == 2) {
                return ((AbstractC1596l7) obj4).OooO00o(objArr2[0], objArr2[1]);
            }
            Object obj5 = this.OooO00o;
            if ((obj5 instanceof AbstractC1631m7) && objArr2.length == 3) {
                return ((AbstractC1631m7) obj5).OooO00o(objArr2[0], objArr2[1], objArr2[2]);
            }
            Object obj6 = this.OooO00o;
            if ((obj6 instanceof AbstractC1667n7) && objArr2.length == 4) {
                return ((AbstractC1667n7) obj6).OooO00o(objArr2[0], objArr2[1], objArr2[2], objArr2[3]);
            }
            Object obj7 = this.OooO00o;
            if ((obj7 instanceof AbstractC1703o7) && objArr2.length == 5) {
                return ((AbstractC1703o7) obj7).OooO00o(objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4]);
            }
            Object obj8 = this.OooO00o;
            if (obj8 instanceof AbstractC1776q7) {
                return ((AbstractC1776q7) obj8).call(objArr2);
            }
            C1387f8.OooO0o0().OooO0OO("%s not match with argument length %s ", this.OooO00o.getClass().getSimpleName(), Integer.valueOf(objArr2.length));
            return null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.s7$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO implements Comparator<Class<?>> {
        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public int compare(Class<?> cls, Class<?> cls2) {
            return ((C2065y7) C1847s7.this.OooO00o.get(cls2)).OooOOO0() - ((C2065y7) C1847s7.this.OooO00o.get(cls)).OooOOO0();
        }
    }

    public C1847s7(Class<T> cls) {
        this.OooO0O0 = cls;
        for (C2065y7 y7Var : C2102z7.OooO0o(cls)) {
            if (y7Var.OooOOOo() == C2065y7.OooOoO0 && !y7Var.OooOo()) {
                this.OooO00o.put(y7Var.OooOOO(), y7Var);
            }
        }
    }

    public void OooO(Object obj) {
        this.OooO0Oo = obj;
    }

    @NonNull
    public List<Class<? extends T>> OooO0O0() {
        ArrayList arrayList = new ArrayList();
        if (this.OooO0O0 != null) {
            for (C2065y7 y7Var : this.OooO00o.values()) {
                if (!y7Var.OooOo() && OooO0oO(y7Var.OooOOo(), y7Var.OooO0oo())) {
                    arrayList.add(y7Var.OooOOO());
                }
            }
            if (arrayList.size() > 1) {
                Collections.sort(arrayList, new OooO0OO());
            }
        }
        return arrayList;
    }

    public AbstractC1955v7 OooO0OO(Class<?> cls) {
        C2065y7 y7Var = this.OooO00o.get(cls);
        if (y7Var != null) {
            return y7Var.OooOOOO();
        }
        return null;
    }

    public T OooO0Oo(Object... objArr) {
        if (!C1457h8.OooO0o(this.OooO0o0)) {
            return (T) RemoteBridge.OooO0oo(this.OooO0o0, this.OooO0o, this.OooO0oO).OooO0oO(this.OooO0O0, this.OooO0OO, this.OooO0Oo, objArr);
        }
        for (C2065y7 y7Var : C2102z7.OooO0o(this.OooO0O0)) {
            if (y7Var.OooOo() && OooO0oO(y7Var.OooOOo(), y7Var.OooO0oo())) {
                C1387f8.OooO0o0().OooO0O0("[Local] Get dynamic service \"%s\" with impl \"%s\"", this.OooO0O0.getSimpleName(), y7Var.OooOOo0().getClass().getName());
                return (T) y7Var.OooOOo0();
            }
        }
        T t = (T) OooO0o(OooO0o0(), objArr);
        if (t == null) {
            C1387f8 OooO0o0 = C1387f8.OooO0o0();
            Object[] objArr2 = new Object[2];
            objArr2[0] = this.OooO0O0.getSimpleName();
            T t2 = this.OooO0oo;
            objArr2[1] = t2 != null ? t2.getClass().getName() : null;
            OooO0o0.OooO0oO("[Local] Get service \"%s\" fail with default \"%s\"", objArr2);
            return this.OooO0oo;
        } else if (this.OooO0O0 != AbstractC1740p7.class || !OooO0O0.OooO00o(t)) {
            C1387f8.OooO0o0().OooO0O0("[Local] Get service \"%s\" with impl \"%s\"", this.OooO0O0.getSimpleName(), t.getClass().getSimpleName());
            return t;
        } else {
            C1387f8.OooO0o0().OooO0O0("[Local] Get ICallService \"%s\" with impl \"%s\"", this.OooO0O0.getSimpleName(), t.getClass().getSimpleName());
            return (T) Proxy.newProxyInstance(C1847s7.class.getClassLoader(), new Class[]{this.OooO0O0}, new OooO0O0(t));
        }
    }

    @Nullable
    public final Object OooO0o(Class<?> cls, Object... objArr) {
        Object obj = null;
        if (cls == null) {
            return null;
        }
        Object obj2 = OooO.get(cls);
        if (obj2 == null && OooOO0.containsKey(cls)) {
            obj2 = OooOO0.get(cls).get();
        }
        if (obj2 == null) {
            synchronized (C1847s7.class) {
                obj2 = OooO.get(cls);
                if (obj2 == null && OooOO0.containsKey(cls)) {
                    obj2 = OooOO0.get(cls).get();
                }
                if (obj2 == null) {
                    C2065y7 y7Var = this.OooO00o.get(cls);
                    if (!(objArr == null || objArr.length != 0 || y7Var.OooOOOO() == null)) {
                        obj = y7Var.OooOOOO().OooO00o(null);
                    }
                    if (obj == null) {
                        obj = C1314d8.OooO00o(cls, objArr);
                    }
                    if (obj != null) {
                        if (this.OooO00o.get(cls).OooO0oO() == 2) {
                            OooO.put(cls, obj);
                        } else if (this.OooO00o.get(cls).OooO0oO() == 1) {
                            OooOO0.put(cls, new WeakReference<>(obj));
                        }
                        return obj;
                    }
                    obj2 = obj;
                }
            }
        }
        return obj2;
    }

    public Class<? extends T> OooO0o0() {
        List<Class<? extends T>> OooO0O02 = OooO0O0();
        if (!OooO0O02.isEmpty()) {
            return OooO0O02.get(0);
        }
        return null;
    }

    public final boolean OooO0oO(String str, AbstractC1811r7<Object> r7Var) {
        return this.OooO0OO.equals(str) && (r7Var == null || r7Var.OooO00o(this.OooO0Oo));
    }

    public void OooO0oo(String str) {
        if (str == null) {
            str = "";
        }
        this.OooO0OO = str;
    }
}
