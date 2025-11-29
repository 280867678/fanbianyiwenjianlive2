package android.support.p025v4.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.support.p025v4.content.p030a.FontResourcesParserCompat;
import android.support.p025v4.p031d.FontsContractCompat;
import android.support.p025v4.p033f.SimpleArrayMap;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: android.support.v4.graphics.e */
/* loaded from: classes.dex */
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final Class f2143a;

    /* renamed from: b */
    private static final Constructor f2144b;

    /* renamed from: c */
    private static final Method f2145c;

    /* renamed from: d */
    private static final Method f2146d;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method = cls.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method2 = null;
            method = null;
        }
        f2144b = constructor;
        f2143a = cls;
        f2145c = method;
        f2146d = method2;
    }

    /* renamed from: a */
    public static boolean m24169a() {
        if (f2145c == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return f2145c != null;
    }

    /* renamed from: b */
    private static Object m24166b() {
        try {
            return f2144b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static boolean m24167a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f2145c.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static Typeface m24168a(Object obj) {
        try {
            Object newInstance = Array.newInstance(f2143a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f2146d.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo24150a(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C0335b[] bVarArr, int i) {
        Object b = m24166b();
        SimpleArrayMap mVar = new SimpleArrayMap();
        for (FontsContractCompat.C0335b bVar : bVarArr) {
            Uri a = bVar.m24360a();
            ByteBuffer byteBuffer = (ByteBuffer) mVar.get(a);
            if (byteBuffer == null) {
                byteBuffer = TypefaceCompatUtil.m24136a(context, cancellationSignal, a);
                mVar.put(a, byteBuffer);
            }
            if (!m24167a(b, byteBuffer, bVar.m24359b(), bVar.m24358c(), bVar.m24357d())) {
                return null;
            }
        }
        return Typeface.create(m24168a(b), i);
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo24149a(Context context, FontResourcesParserCompat.C0312b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0313c[] a;
        Object b = m24166b();
        for (FontResourcesParserCompat.C0313c cVar : bVar.m24440a()) {
            ByteBuffer a2 = TypefaceCompatUtil.m24137a(context, resources, cVar.m24434f());
            if (a2 == null || !m24167a(b, a2, cVar.m24435e(), cVar.m24438b(), cVar.m24437c())) {
                return null;
            }
        }
        return m24168a(b);
    }
}
