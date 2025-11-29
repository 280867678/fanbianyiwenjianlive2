package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.p013b.SimpleArrayMap;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

@RequiresApi(24)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.i */
/* loaded from: classes.dex */
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f3460a = "TypefaceCompatApi24Impl";

    /* renamed from: b */
    private static final String f3461b = "android.graphics.FontFamily";

    /* renamed from: c */
    private static final String f3462c = "addFontWeightStyle";

    /* renamed from: d */
    private static final String f3463d = "createFromFamiliesWithDefault";

    /* renamed from: e */
    private static final Class f3464e;

    /* renamed from: f */
    private static final Constructor f3465f;

    /* renamed from: g */
    private static final Method f3466g;

    /* renamed from: h */
    private static final Method f3467h;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(f3461b);
            constructor = cls.getConstructor(new Class[0]);
            method = cls.getMethod(f3462c, ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method2 = Typeface.class.getMethod(f3463d, Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(f3460a, e.getClass().getName(), e);
            cls = null;
            method2 = null;
            method = null;
        }
        f3465f = constructor;
        f3464e = cls;
        f3466g = method;
        f3467h = method2;
    }

    /* renamed from: a */
    public static boolean m35624a() {
        if (f3466g == null) {
            Log.w(f3460a, "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return f3466g != null;
    }

    /* renamed from: b */
    private static Object m35621b() {
        try {
            return f3465f.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m35622a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f3466g.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static Typeface m35623a(Object obj) {
        try {
            Object newInstance = Array.newInstance(f3464e, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3467h.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo35605a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0437c[] cVarArr, int i) {
        Object b = m35621b();
        if (b == null) {
            return null;
        }
        SimpleArrayMap iVar = new SimpleArrayMap();
        for (FontsContractCompat.C0437c cVar : cVarArr) {
            Uri a = cVar.m35462a();
            ByteBuffer byteBuffer = (ByteBuffer) iVar.get(a);
            if (byteBuffer == null) {
                byteBuffer = TypefaceCompatUtil.m35588a(context, cancellationSignal, a);
                iVar.put(a, byteBuffer);
            }
            if (byteBuffer == null || !m35622a(b, byteBuffer, cVar.m35461b(), cVar.m35460c(), cVar.m35459d())) {
                return null;
            }
        }
        Typeface a2 = m35623a(b);
        if (a2 == null) {
            return null;
        }
        return Typeface.create(a2, i);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo35604a(Context context, FontResourcesParserCompat.C0400b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0401c[] a;
        Object b = m35621b();
        if (b == null) {
            return null;
        }
        for (FontResourcesParserCompat.C0401c cVar : bVar.m35858a()) {
            ByteBuffer a2 = TypefaceCompatUtil.m35589a(context, resources, cVar.m35852f());
            if (a2 == null || !m35622a(b, a2, cVar.m35853e(), cVar.m35856b(), cVar.m35855c())) {
                return null;
            }
        }
        return m35623a(b);
    }
}
