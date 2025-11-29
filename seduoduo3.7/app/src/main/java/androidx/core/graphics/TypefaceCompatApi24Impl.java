package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* renamed from: b */
    public static final Class<?> f3284b;

    /* renamed from: c */
    public static final Constructor<?> f3285c;

    /* renamed from: d */
    public static final Method f3286d;

    /* renamed from: e */
    public static final Method f3287e;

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
        f3285c = constructor;
        f3284b = cls;
        f3286d = method;
        f3287e = method2;
    }

    /* renamed from: a */
    public static boolean m40012a() {
        if (f3286d == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return f3286d != null;
    }

    /* renamed from: b */
    public static Object m40009b() {
        try {
            return f3285c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m40010a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f3286d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static Typeface m40011a(Object obj) {
        try {
            Object newInstance = Array.newInstance(f3284b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3287e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39993a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Object b = m40009b();
        if (b == null) {
            return null;
        }
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            Uri c = fontInfo.m39851c();
            ByteBuffer byteBuffer = (ByteBuffer) simpleArrayMap.get(c);
            if (byteBuffer == null) {
                byteBuffer = TypefaceCompatUtil.m39976a(context, cancellationSignal, c);
                simpleArrayMap.put(c, byteBuffer);
            }
            if (byteBuffer == null || !m40010a(b, byteBuffer, fontInfo.m39852b(), fontInfo.m39850d(), fontInfo.m39849e())) {
                return null;
            }
        }
        Typeface a = m40011a(b);
        if (a == null) {
            return null;
        }
        return Typeface.create(a, i);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39992a(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        FontResourcesParserCompat.FontFileResourceEntry[] a;
        Object b = m40009b();
        if (b == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m40099a()) {
            ByteBuffer a2 = TypefaceCompatUtil.m39977a(context, resources, fontFileResourceEntry.m40097b());
            if (a2 == null || !m40010a(b, a2, fontFileResourceEntry.m40096c(), fontFileResourceEntry.m40094e(), fontFileResourceEntry.m40093f())) {
                return null;
            }
        }
        return m40011a(b);
    }
}
