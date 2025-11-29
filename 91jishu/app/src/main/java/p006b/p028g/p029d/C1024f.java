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
import p006b.p020d.C0939g;
import p006b.p028g.p035i.C1044b;

/* renamed from: b.g.d.f */
/* loaded from: classes.dex */
class C1024f extends C1028j {

    /* renamed from: b */
    private static final Class<?> f5522b;

    /* renamed from: c */
    private static final Constructor<?> f5523c;

    /* renamed from: d */
    private static final Method f5524d;

    /* renamed from: e */
    private static final Method f5525e;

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
        f5523c = constructor;
        f5522b = cls;
        f5524d = method2;
        f5525e = method;
    }

    /* renamed from: k */
    private static boolean m21991k(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f5524d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: l */
    private static Typeface m21990l(Object obj) {
        try {
            Object newInstance = Array.newInstance(f5522b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5525e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static boolean m21989m() {
        Method method = f5524d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* renamed from: n */
    private static Object m21988n() {
        try {
            return f5523c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: b */
    public Typeface mo21972b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m24610a;
        Object m21988n = m21988n();
        if (m21988n == null) {
            return null;
        }
        for (C0469c.C0472c c0472c : c0471b.m24610a()) {
            ByteBuffer m21956b = C1032k.m21956b(context, resources, c0472c.m24608b());
            if (m21956b == null || !m21991k(m21988n, m21956b, c0472c.m24607c(), c0472c.m24605e(), c0472c.m24604f())) {
                return null;
            }
        }
        return m21990l(m21988n);
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: c */
    public Typeface mo21971c(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        Object m21988n = m21988n();
        if (m21988n == null) {
            return null;
        }
        C0939g c0939g = new C0939g();
        for (C1044b.C1050f c1050f : c1050fArr) {
            Uri m21912c = c1050f.m21912c();
            ByteBuffer byteBuffer = (ByteBuffer) c0939g.get(m21912c);
            if (byteBuffer == null) {
                byteBuffer = C1032k.m21952f(context, cancellationSignal, m21912c);
                c0939g.put(m21912c, byteBuffer);
            }
            if (byteBuffer == null || !m21991k(m21988n, byteBuffer, c1050f.m21913b(), c1050f.m21911d(), c1050f.m21910e())) {
                return null;
            }
        }
        Typeface m21990l = m21990l(m21988n);
        if (m21990l != null) {
            return Typeface.create(m21990l, i);
        }
        return null;
    }
}
