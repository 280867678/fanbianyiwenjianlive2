package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.p005d.C0458c;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p006b.p020d.C0921g;
import p006b.p028g.p035i.C1026b;

/* renamed from: b.g.d.f */
/* loaded from: classes.dex */
class C1006f extends C1010j {

    /* renamed from: b */
    private static final Class<?> f5516b;

    /* renamed from: c */
    private static final Constructor<?> f5517c;

    /* renamed from: d */
    private static final Method f5518d;

    /* renamed from: e */
    private static final Method f5519e;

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
        f5517c = constructor;
        f5516b = cls;
        f5518d = method2;
        f5519e = method;
    }

    /* renamed from: k */
    private static boolean m5796k(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f5518d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: l */
    private static Typeface m5797l(Object obj) {
        try {
            Object newInstance = Array.newInstance(f5516b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5519e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static boolean m5798m() {
        Method method = f5518d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* renamed from: n */
    private static Object m5799n() {
        try {
            return f5517c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: b */
    public Typeface mo5816b(Context context, C0458c.C0460b c0460b, Resources resources, int i) {
        C0458c.C0461c[] mo2686a;
        Object m5799n = m5799n();
        if (m5799n == null) {
            return null;
        }
        for (C0458c.C0461c c0461c : c0460b.mo2686a()) {
            ByteBuffer m5847b = C1014k.m5847b(context, resources, c0461c.mo2688b());
            if (m5847b == null || !m5796k(m5799n, m5847b, c0461c.mo2689c(), c0461c.mo2691e(), c0461c.mo2692f())) {
                return null;
            }
        }
        return m5797l(m5799n);
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: c */
    public Typeface mo5817c(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        Object m5799n = m5799n();
        if (m5799n == null) {
            return null;
        }
        C0921g c0921g = new C0921g();
        for (C1026b.C1032f c1032f : c1032fArr) {
            Uri mo5859c = c1032f.mo5859c();
            ByteBuffer byteBuffer = (ByteBuffer) c0921g.get(mo5859c);
            if (byteBuffer == null) {
                byteBuffer = C1014k.m5851f(context, cancellationSignal, mo5859c);
                c0921g.put(mo5859c, byteBuffer);
            }
            if (byteBuffer == null || !m5796k(m5799n, byteBuffer, c1032f.mo5858b(), c1032f.mo5860d(), c1032f.mo5861e())) {
                return null;
            }
        }
        Typeface m5797l = m5797l(m5799n);
        if (m5797l != null) {
            return Typeface.create(m5797l, i);
        }
        return null;
    }
}
