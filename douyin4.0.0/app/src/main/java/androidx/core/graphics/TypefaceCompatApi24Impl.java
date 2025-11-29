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
/* renamed from: androidx.core.graphics.l */
/* loaded from: classes.dex */
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f4834a = "TypefaceCompatApi24Impl";

    /* renamed from: b */
    private static final String f4835b = "android.graphics.FontFamily";

    /* renamed from: c */
    private static final String f4836c = "addFontWeightStyle";

    /* renamed from: d */
    private static final String f4837d = "createFromFamiliesWithDefault";

    /* renamed from: e */
    private static final Class<?> f4838e;

    /* renamed from: f */
    private static final Constructor<?> f4839f;

    /* renamed from: g */
    private static final Method f4840g;

    /* renamed from: h */
    private static final Method f4841h;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(f4835b);
            constructor = cls.getConstructor(new Class[0]);
            method = cls.getMethod(f4836c, ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            method2 = Typeface.class.getMethod(f4837d, Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(f4834a, e.getClass().getName(), e);
            cls = null;
            method2 = null;
            method = null;
        }
        f4839f = constructor;
        f4838e = cls;
        f4840g = method;
        f4841h = method2;
    }

    /* renamed from: a */
    public static boolean m39399a() {
        if (f4840g == null) {
            Log.w(f4834a, "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return f4840g != null;
    }

    /* renamed from: b */
    private static Object m39396b() {
        try {
            return f4839f.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m39397a(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f4840g.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static Typeface m39398a(Object obj) {
        try {
            Object newInstance = Array.newInstance(f4838e, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f4841h.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39380a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0557c[] cVarArr, int i) {
        Object b = m39396b();
        if (b == null) {
            return null;
        }
        SimpleArrayMap iVar = new SimpleArrayMap();
        for (FontsContractCompat.C0557c cVar : cVarArr) {
            Uri a = cVar.m39230a();
            ByteBuffer byteBuffer = (ByteBuffer) iVar.get(a);
            if (byteBuffer == null) {
                byteBuffer = TypefaceCompatUtil.m39363a(context, cancellationSignal, a);
                iVar.put(a, byteBuffer);
            }
            if (byteBuffer == null || !m39397a(b, byteBuffer, cVar.m39229b(), cVar.m39228c(), cVar.m39227d())) {
                return null;
            }
        }
        Typeface a2 = m39398a(b);
        if (a2 == null) {
            return null;
        }
        return Typeface.create(a2, i);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39379a(Context context, FontResourcesParserCompat.C0516b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0517c[] a;
        Object b = m39396b();
        if (b == null) {
            return null;
        }
        for (FontResourcesParserCompat.C0517c cVar : bVar.m39651a()) {
            ByteBuffer a2 = TypefaceCompatUtil.m39364a(context, resources, cVar.m39645f());
            if (a2 == null || !m39397a(b, a2, cVar.m39646e(), cVar.m39649b(), cVar.m39648c())) {
                return null;
            }
        }
        return m39398a(b);
    }
}
