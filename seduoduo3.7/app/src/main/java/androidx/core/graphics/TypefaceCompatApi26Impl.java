package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* renamed from: g */
    public final Class<?> f3288g;

    /* renamed from: h */
    public final Constructor<?> f3289h;

    /* renamed from: i */
    public final Method f3290i;

    /* renamed from: j */
    public final Method f3291j;

    /* renamed from: k */
    public final Method f3292k;

    /* renamed from: l */
    public final Method f3293l;

    /* renamed from: m */
    public final Method f3294m;

    public TypefaceCompatApi26Impl() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> d = m39999d();
            constructor = m39998e(d);
            method4 = m40004b(d);
            method3 = m40001c(d);
            method2 = m39997f(d);
            method = m40007a(d);
            method5 = mo39995d(d);
            cls = d;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f3288g = cls;
        this.f3289h = constructor;
        this.f3290i = method4;
        this.f3291j = method3;
        this.f3292k = method2;
        this.f3293l = method;
        this.f3294m = method5;
    }

    @Nullable
    /* renamed from: b */
    private Object m40005b() {
        try {
            return this.f3289h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final boolean m40008a(Context context, Object obj, String str, int i, int i2, int i3, @Nullable FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f3290i.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public final boolean m40002c() {
        if (this.f3290i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f3290i != null;
    }

    /* renamed from: d */
    public Class<?> m39999d() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: e */
    public Constructor<?> m39998e(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    /* renamed from: f */
    public Method m39997f(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }

    /* renamed from: b */
    public final void m40003b(Object obj) {
        try {
            this.f3293l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: d */
    public Method mo39995d(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: b */
    public Method m40004b(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: c */
    public final boolean m40000c(Object obj) {
        try {
            return ((Boolean) this.f3292k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m40006a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f3291j.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public Method m40001c(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    @Nullable
    /* renamed from: a */
    public Typeface mo39996a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3288g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3294m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39992a(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        FontResourcesParserCompat.FontFileResourceEntry[] a;
        if (!m40002c()) {
            return super.mo39992a(context, fontFamilyFilesResourceEntry, resources, i);
        }
        Object b = m40005b();
        if (b == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m40099a()) {
            if (!m40008a(context, b, fontFileResourceEntry.m40098a(), fontFileResourceEntry.m40096c(), fontFileResourceEntry.m40094e(), fontFileResourceEntry.m40093f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fontFileResourceEntry.m40095d()))) {
                m40003b(b);
                return null;
            }
        }
        if (!m40000c(b)) {
            return null;
        }
        return mo39996a(b);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39993a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Typeface a;
        if (fontInfoArr.length < 1) {
            return null;
        }
        if (!m40002c()) {
            FontsContractCompat.FontInfo a2 = mo39987a(fontInfoArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a2.m39851c(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(a2.m39850d()).setItalic(a2.m39849e()).build();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> a3 = TypefaceCompatUtil.m39975a(context, fontInfoArr, cancellationSignal);
            Object b = m40005b();
            if (b == null) {
                return null;
            }
            boolean z = false;
            for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
                ByteBuffer byteBuffer = a3.get(fontInfo.m39851c());
                if (byteBuffer != null) {
                    if (!m40006a(b, byteBuffer, fontInfo.m39852b(), fontInfo.m39850d(), fontInfo.m39849e() ? 1 : 0)) {
                        m40003b(b);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                m40003b(b);
                return null;
            } else if (m40000c(b) && (a = mo39996a(b)) != null) {
                return Typeface.create(a, i);
            } else {
                return null;
            }
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39994a(Context context, Resources resources, int i, String str, int i2) {
        if (!m40002c()) {
            return super.mo39994a(context, resources, i, str, i2);
        }
        Object b = m40005b();
        if (b == null) {
            return null;
        }
        if (!m40008a(context, b, str, 0, -1, -1, null)) {
            m40003b(b);
            return null;
        } else if (!m40000c(b)) {
            return null;
        } else {
            return mo39996a(b);
        }
    }

    /* renamed from: a */
    public Method m40007a(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }
}
