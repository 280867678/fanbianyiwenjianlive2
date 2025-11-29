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
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

@RequiresApi(26)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.j */
/* loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* renamed from: h */
    private static final String f3468h = "TypefaceCompatApi26Impl";

    /* renamed from: i */
    private static final String f3469i = "android.graphics.FontFamily";

    /* renamed from: j */
    private static final String f3470j = "addFontFromAssetManager";

    /* renamed from: k */
    private static final String f3471k = "addFontFromBuffer";

    /* renamed from: l */
    private static final String f3472l = "createFromFamiliesWithDefault";

    /* renamed from: m */
    private static final String f3473m = "freeze";

    /* renamed from: n */
    private static final String f3474n = "abortCreation";

    /* renamed from: o */
    private static final int f3475o = -1;

    /* renamed from: a */
    protected final Class f3476a;

    /* renamed from: b */
    protected final Constructor f3477b;

    /* renamed from: c */
    protected final Method f3478c;

    /* renamed from: d */
    protected final Method f3479d;

    /* renamed from: e */
    protected final Method f3480e;

    /* renamed from: f */
    protected final Method f3481f;

    /* renamed from: g */
    protected final Method f3482g;

    public TypefaceCompatApi26Impl() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor constructor;
        Method method5;
        Class cls = null;
        try {
            Class a = m35620a();
            constructor = m35618a(a);
            method4 = m35615b(a);
            method3 = m35612c(a);
            method2 = m35610d(a);
            method = m35609e(a);
            method5 = mo35607f(a);
            cls = a;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(f3468h, "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f3476a = cls;
        this.f3477b = constructor;
        this.f3478c = method4;
        this.f3479d = method3;
        this.f3480e = method2;
        this.f3481f = method;
        this.f3482g = method5;
    }

    /* renamed from: b */
    private boolean m35616b() {
        if (this.f3478c == null) {
            Log.w(f3468h, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f3478c != null;
    }

    @Nullable
    /* renamed from: c */
    private Object m35613c() {
        try {
            return this.f3477b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private boolean m35619a(Context context, Object obj, String str, int i, int i2, int i3, @Nullable FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f3478c.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m35617a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f3479d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Nullable
    /* renamed from: a */
    protected Typeface mo35608a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3476a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3482g.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: b */
    private boolean m35614b(Object obj) {
        try {
            return ((Boolean) this.f3480e.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private void m35611c(Object obj) {
        try {
            this.f3481f.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo35604a(Context context, FontResourcesParserCompat.C0400b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0401c[] a;
        if (!m35616b()) {
            return super.mo35604a(context, bVar, resources, i);
        }
        Object c = m35613c();
        if (c == null) {
            return null;
        }
        for (FontResourcesParserCompat.C0401c cVar : bVar.m35858a()) {
            if (!m35619a(context, c, cVar.m35857a(), cVar.m35853e(), cVar.m35856b(), cVar.m35855c() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.m35854d()))) {
                m35611c(c);
                return null;
            }
        }
        if (!m35614b(c)) {
            return null;
        }
        return mo35608a(c);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo35605a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0437c[] cVarArr, int i) {
        Typeface a;
        if (cVarArr.length < 1) {
            return null;
        }
        if (!m35616b()) {
            FontsContractCompat.C0437c a2 = m35599a(cVarArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a2.m35462a(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(a2.m35460c()).setItalic(a2.m35459d()).build();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> a3 = FontsContractCompat.m35476a(context, cVarArr, cancellationSignal);
            Object c = m35613c();
            if (c == null) {
                return null;
            }
            boolean z = false;
            for (FontsContractCompat.C0437c cVar : cVarArr) {
                ByteBuffer byteBuffer = a3.get(cVar.m35462a());
                if (byteBuffer != null) {
                    if (!m35617a(c, byteBuffer, cVar.m35461b(), cVar.m35460c(), cVar.m35459d() ? 1 : 0)) {
                        m35611c(c);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                m35611c(c);
                return null;
            } else if (m35614b(c) && (a = mo35608a(c)) != null) {
                return Typeface.create(a, i);
            } else {
                return null;
            }
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo35606a(Context context, Resources resources, int i, String str, int i2) {
        if (!m35616b()) {
            return super.mo35606a(context, resources, i, str, i2);
        }
        Object c = m35613c();
        if (c == null) {
            return null;
        }
        if (!m35619a(context, c, str, 0, -1, -1, null)) {
            m35611c(c);
            return null;
        } else if (!m35614b(c)) {
            return null;
        } else {
            return mo35608a(c);
        }
    }

    /* renamed from: a */
    protected Class m35620a() throws ClassNotFoundException {
        return Class.forName(f3469i);
    }

    /* renamed from: a */
    protected Constructor m35618a(Class cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    /* renamed from: b */
    protected Method m35615b(Class cls) throws NoSuchMethodException {
        return cls.getMethod(f3470j, AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    /* renamed from: c */
    protected Method m35612c(Class cls) throws NoSuchMethodException {
        return cls.getMethod(f3471k, ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
    }

    /* renamed from: d */
    protected Method m35610d(Class cls) throws NoSuchMethodException {
        return cls.getMethod(f3473m, new Class[0]);
    }

    /* renamed from: e */
    protected Method m35609e(Class cls) throws NoSuchMethodException {
        return cls.getMethod(f3474n, new Class[0]);
    }

    /* renamed from: f */
    protected Method mo35607f(Class cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod(f3472l, Array.newInstance(cls, 1).getClass(), Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
