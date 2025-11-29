package tencent.p241h0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p210g0.C2068b;
import tencent.p210g0.C2069c;

/* renamed from: tencent.h0.d */
/* loaded from: classes.dex */
public class TypefaceCompatApi21Impl extends C2220i {

    /* renamed from: b */
    public static Class<?> f10037b = null;

    /* renamed from: c */
    public static Constructor<?> f10038c = null;

    /* renamed from: d */
    public static Method f10039d = null;

    /* renamed from: e */
    public static Method f10040e = null;

    /* renamed from: f */
    public static boolean f10041f = false;

    /* renamed from: e */
    public static boolean m8376e(Object obj, String str, int i, boolean z) {
        m8375f();
        try {
            return ((Boolean) f10039d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: f */
    public static void m8375f() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!f10041f) {
            f10041f = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName("android.graphics.FontFamily");
                Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
                method = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
                method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
                constructor = constructor2;
            } catch (ClassNotFoundException | NoSuchMethodException e) {
                Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
                method2 = null;
                cls = null;
                method = null;
            }
            f10038c = constructor;
            f10037b = cls;
            f10039d = method;
            f10040e = method2;
        }
    }

    @Override // tencent.p241h0.C2220i
    /* renamed from: a */
    public Typeface mo8365a(Context context, C2068b bVar, Resources resources, int i) {
        C2069c[] cVarArr;
        m8375f();
        try {
            Object newInstance = f10038c.newInstance(new Object[0]);
            for (C2069c cVar : bVar.f9485a) {
                File o = AppOpsManagerCompat.m8993o(context);
                if (o == null) {
                    return null;
                }
                try {
                    if (!AppOpsManagerCompat.m8999i(o, resources, cVar.f9491f)) {
                        return null;
                    }
                    if (!m8376e(newInstance, o.getPath(), cVar.f9487b, cVar.f9488c)) {
                        return null;
                    }
                    o.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    o.delete();
                }
            }
            m8375f();
            try {
                Object newInstance2 = Array.newInstance(f10037b, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f10040e.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
