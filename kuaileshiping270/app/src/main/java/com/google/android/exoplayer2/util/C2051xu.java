package com.google.android.exoplayer2.util;

import java.lang.reflect.Method;

/* renamed from: com.google.android.exoplayer2.util.xu */
/* loaded from: classes5.dex */
public final class C2051xu {
    public static OooO00o OooO0O0;
    public static final C2051xu OooO0OO = new C2051xu();
    public static final OooO00o OooO00o = new OooO00o(null, null, null);

    /* renamed from: com.google.android.exoplayer2.util.xu$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final Method OooO00o;
        public final Method OooO0O0;
        public final Method OooO0OO;

        public OooO00o(Method method, Method method2, Method method3) {
            this.OooO00o = method;
            this.OooO0O0 = method2;
            this.OooO0OO = method3;
        }
    }

    public final OooO00o OooO00o(AbstractC1762pu puVar) {
        try {
            OooO00o oooO00o = new OooO00o(Class.class.getDeclaredMethod("getModule", new Class[0]), puVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), puVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            OooO0O0 = oooO00o;
            return oooO00o;
        } catch (Exception unused) {
            OooO00o oooO00o2 = OooO00o;
            OooO0O0 = oooO00o2;
            return oooO00o2;
        }
    }

    public final String OooO0O0(AbstractC1762pu puVar) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C1907tw.OooO0o0(puVar, "continuation");
        OooO00o oooO00o = OooO0O0;
        if (oooO00o == null) {
            oooO00o = OooO00o(puVar);
        }
        String str = null;
        if (oooO00o == OooO00o || (method = oooO00o.OooO00o) == null || (invoke = method.invoke(puVar.getClass(), new Object[0])) == null || (method2 = oooO00o.OooO0O0) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = oooO00o.OooO0OO;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            str = invoke3;
        }
        return str;
    }
}
