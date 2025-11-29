package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.p005d.C0469c;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p020d.C0947g;
import p006b.p028g.p035i.C1052b;

/* renamed from: b.g.d.f */
/* loaded from: classes.dex */
class C1032f extends C1036j {

    /* renamed from: b */
    private static final Class<?> f5507b;

    /* renamed from: c */
    private static final Constructor<?> f5508c;

    /* renamed from: d */
    private static final Method f5509d;

    /* renamed from: e */
    private static final Method f5510e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f5508c = constructor;
        f5507b = cls;
        f5509d = method2;
        f5510e = method;
    }

    /* renamed from: k */
    private static boolean m23036k(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f5509d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: l */
    private static Typeface m23035l(Object obj) {
        try {
            Object newInstance = Array.newInstance(f5507b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5510e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static boolean m23034m() {
        Method method = f5509d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* renamed from: n */
    private static Object m23033n() {
        try {
            return f5508c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: b */
    public Typeface mo23017b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m25645a;
        Object m23033n = m23033n();
        if (m23033n == null) {
            return null;
        }
        for (C0469c.C0472c c0472c : c0471b.m25645a()) {
            ByteBuffer m23001b = C1040k.m23001b(context, resources, c0472c.m25643b());
            if (m23001b == null || !m23036k(m23033n, m23001b, c0472c.m25642c(), c0472c.m25640e(), c0472c.m25639f())) {
                return null;
            }
        }
        return m23035l(m23033n);
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: c */
    public Typeface mo23016c(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        Object m23033n = m23033n();
        if (m23033n == null) {
            return null;
        }
        C0947g c0947g = new C0947g();
        for (C1052b.C1058f c1058f : c1058fArr) {
            Uri m22957c = c1058f.m22957c();
            ByteBuffer byteBuffer = (ByteBuffer) c0947g.get(m22957c);
            if (byteBuffer == null) {
                byteBuffer = C1040k.m22997f(context, cancellationSignal, m22957c);
                c0947g.put(m22957c, byteBuffer);
            }
            if (byteBuffer == null || !m23036k(m23033n, byteBuffer, c1058f.m22958b(), c1058f.m22956d(), c1058f.m22955e())) {
                return null;
            }
        }
        Typeface m23035l = m23035l(m23033n);
        if (m23035l != null) {
            return Typeface.create(m23035l, i);
        }
        return null;
    }
}
