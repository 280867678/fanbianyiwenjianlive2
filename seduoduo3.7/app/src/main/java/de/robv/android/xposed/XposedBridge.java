package de.robv.android.xposed;

import android.util.Log;
import com.swift.sandhook.xposedcompat.methodgen.DynamicBridge;
import com.swift.sandhook.xposedcompat.utils.DexLog;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.callbacks.XC_InitPackageResources;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class XposedBridge {

    /* renamed from: a */
    public static final ClassLoader f35137a = XposedBridge.class.getClassLoader();

    /* renamed from: b */
    public static boolean f35138b = true;

    /* renamed from: c */
    public static int f35139c = 2;

    /* renamed from: d */
    public static boolean f35140d = false;

    /* renamed from: e */
    public static final Object[] f35141e = new Object[0];

    /* renamed from: f */
    public static final Map<Member, CopyOnWriteSortedSet<XC_MethodHook>> f35142f = new HashMap();

    /* renamed from: g */
    public static final CopyOnWriteSortedSet<XC_LoadPackage> f35143g = new CopyOnWriteSortedSet<>();

    /* renamed from: h */
    public static final CopyOnWriteSortedSet<XC_InitPackageResources> f35144h = new CopyOnWriteSortedSet<>();

    /* loaded from: classes2.dex */
    public static class AdditionalHookInfo {

        /* renamed from: a */
        public final CopyOnWriteSortedSet<XC_MethodHook> f35145a;

        /* renamed from: b */
        public final Class<?>[] f35146b;

        /* renamed from: c */
        public final Class<?> f35147c;

        public AdditionalHookInfo(CopyOnWriteSortedSet<XC_MethodHook> copyOnWriteSortedSet, Class<?>[] clsArr, Class<?> cls) {
            this.f35145a = copyOnWriteSortedSet;
            this.f35146b = clsArr;
            this.f35147c = cls;
        }
    }

    /* renamed from: a */
    public static synchronized void m6107a(String str) {
        synchronized (XposedBridge.class) {
            if (DexLog.DEBUG) {
                Log.i(DexLog.TAG, str);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m6106a(Throwable th) {
        synchronized (XposedBridge.class) {
            if (DexLog.DEBUG) {
                Log.e(DexLog.TAG, Log.getStackTraceString(th));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class CopyOnWriteSortedSet<E> {

        /* renamed from: a */
        public volatile transient Object[] f35148a = XposedBridge.f35141e;

        /* renamed from: a */
        public synchronized boolean m6102a(E e) {
            if (m6101b(e) >= 0) {
                return false;
            }
            Object[] objArr = new Object[this.f35148a.length + 1];
            System.arraycopy(this.f35148a, 0, objArr, 0, this.f35148a.length);
            objArr[this.f35148a.length] = e;
            Arrays.sort(objArr);
            this.f35148a = objArr;
            return true;
        }

        /* renamed from: b */
        public final int m6101b(Object obj) {
            for (int i = 0; i < this.f35148a.length; i++) {
                if (obj.equals(this.f35148a[i])) {
                    return i;
                }
            }
            return -1;
        }

        /* renamed from: a */
        public Object[] m6103a() {
            return this.f35148a;
        }
    }

    /* renamed from: a */
    public static XC_MethodHook.Unhook m6105a(Member member, XC_MethodHook xC_MethodHook) {
        CopyOnWriteSortedSet<XC_MethodHook> copyOnWriteSortedSet;
        boolean z;
        int i;
        Class<?> cls;
        Class<?>[] clsArr;
        boolean z2 = member instanceof Method;
        if (!z2 && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("Only methods and constructors can be hooked: " + member.toString());
        } else if (member.getDeclaringClass().isInterface()) {
            throw new IllegalArgumentException("Cannot hook interfaces: " + member.toString());
        } else if (Modifier.isAbstract(member.getModifiers())) {
            throw new IllegalArgumentException("Cannot hook abstract methods: " + member.toString());
        } else if (xC_MethodHook != null) {
            synchronized (f35142f) {
                copyOnWriteSortedSet = f35142f.get(member);
                if (copyOnWriteSortedSet == null) {
                    copyOnWriteSortedSet = new CopyOnWriteSortedSet<>();
                    f35142f.put(member, copyOnWriteSortedSet);
                    z = true;
                } else {
                    z = false;
                }
            }
            copyOnWriteSortedSet.m6102a(xC_MethodHook);
            if (z) {
                Class<?> declaringClass = member.getDeclaringClass();
                if (f35139c == 2) {
                    clsArr = null;
                    cls = null;
                    i = 0;
                } else if (z2) {
                    int a = XposedHelpers.m6091a(member, "slot");
                    Method method = (Method) member;
                    clsArr = method.getParameterTypes();
                    cls = method.getReturnType();
                    i = a;
                } else {
                    int a2 = XposedHelpers.m6091a(member, "slot");
                    clsArr = ((Constructor) member).getParameterTypes();
                    i = a2;
                    cls = null;
                }
                m6104a(member, declaringClass, i, new AdditionalHookInfo(copyOnWriteSortedSet, clsArr, cls));
            }
            xC_MethodHook.getClass();
            return new XC_MethodHook.Unhook(member);
        } else {
            throw new IllegalArgumentException("callback should not be null!");
        }
    }

    /* renamed from: a */
    public static void m6108a(XC_LoadPackage xC_LoadPackage) {
        synchronized (f35143g) {
            f35143g.m6102a(xC_LoadPackage);
        }
    }

    /* renamed from: a */
    public static synchronized void m6104a(Member member, Class<?> cls, int i, Object obj) {
        synchronized (XposedBridge.class) {
            DynamicBridge.hookMethod(member, (AdditionalHookInfo) obj);
        }
    }
}
