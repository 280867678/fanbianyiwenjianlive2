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
/* renamed from: androidx.core.graphics.m */
/* loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* renamed from: h */
    private static final String f4842h = "TypefaceCompatApi26Impl";

    /* renamed from: i */
    private static final String f4843i = "android.graphics.FontFamily";

    /* renamed from: j */
    private static final String f4844j = "addFontFromAssetManager";

    /* renamed from: k */
    private static final String f4845k = "addFontFromBuffer";

    /* renamed from: l */
    private static final String f4846l = "createFromFamiliesWithDefault";

    /* renamed from: m */
    private static final String f4847m = "freeze";

    /* renamed from: n */
    private static final String f4848n = "abortCreation";

    /* renamed from: o */
    private static final int f4849o = -1;

    /* renamed from: a */
    protected final Class<?> f4850a;

    /* renamed from: b */
    protected final Constructor<?> f4851b;

    /* renamed from: c */
    protected final Method f4852c;

    /* renamed from: d */
    protected final Method f4853d;

    /* renamed from: e */
    protected final Method f4854e;

    /* renamed from: f */
    protected final Method f4855f;

    /* renamed from: g */
    protected final Method f4856g;

    public TypefaceCompatApi26Impl() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> a = m39395a();
            constructor = m39393a(a);
            method4 = m39390b(a);
            method3 = m39387c(a);
            method2 = m39385d(a);
            method = m39384e(a);
            method5 = mo39382f(a);
            cls = a;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(f4842h, "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f4850a = cls;
        this.f4851b = constructor;
        this.f4852c = method4;
        this.f4853d = method3;
        this.f4854e = method2;
        this.f4855f = method;
        this.f4856g = method5;
    }

    /* renamed from: b */
    private boolean m39391b() {
        if (this.f4852c == null) {
            Log.w(f4842h, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f4852c != null;
    }

    @Nullable
    /* renamed from: c */
    private Object m39388c() {
        try {
            return this.f4851b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private boolean m39394a(Context context, Object obj, String str, int i, int i2, int i3, @Nullable FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f4852c.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m39392a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f4853d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Nullable
    /* renamed from: a */
    protected Typeface mo39383a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f4850a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f4856g.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: b */
    private boolean m39389b(Object obj) {
        try {
            return ((Boolean) this.f4854e.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: c */
    private void m39386c(Object obj) {
        try {
            this.f4855f.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39379a(Context context, FontResourcesParserCompat.C0516b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0517c[] a;
        if (!m39391b()) {
            return super.mo39379a(context, bVar, resources, i);
        }
        Object c = m39388c();
        if (c == null) {
            return null;
        }
        for (FontResourcesParserCompat.C0517c cVar : bVar.m39651a()) {
            if (!m39394a(context, c, cVar.m39650a(), cVar.m39646e(), cVar.m39649b(), cVar.m39648c() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.m39647d()))) {
                m39386c(c);
                return null;
            }
        }
        if (!m39389b(c)) {
            return null;
        }
        return mo39383a(c);
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39380a(Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0557c[] cVarArr, int i) {
        Typeface a;
        if (cVarArr.length < 1) {
            return null;
        }
        if (!m39391b()) {
            FontsContractCompat.C0557c a2 = mo39374a(cVarArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a2.m39230a(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(a2.m39228c()).setItalic(a2.m39227d()).build();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> a3 = FontsContractCompat.m39244a(context, cVarArr, cancellationSignal);
            Object c = m39388c();
            if (c == null) {
                return null;
            }
            boolean z = false;
            for (FontsContractCompat.C0557c cVar : cVarArr) {
                ByteBuffer byteBuffer = a3.get(cVar.m39230a());
                if (byteBuffer != null) {
                    if (!m39392a(c, byteBuffer, cVar.m39229b(), cVar.m39228c(), cVar.m39227d() ? 1 : 0)) {
                        m39386c(c);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                m39386c(c);
                return null;
            } else if (m39389b(c) && (a = mo39383a(c)) != null) {
                return Typeface.create(a, i);
            } else {
                return null;
            }
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    @Nullable
    /* renamed from: a */
    public Typeface mo39381a(Context context, Resources resources, int i, String str, int i2) {
        if (!m39391b()) {
            return super.mo39381a(context, resources, i, str, i2);
        }
        Object c = m39388c();
        if (c == null) {
            return null;
        }
        if (!m39394a(context, c, str, 0, -1, -1, null)) {
            m39386c(c);
            return null;
        } else if (!m39389b(c)) {
            return null;
        } else {
            return mo39383a(c);
        }
    }

    /* renamed from: a */
    protected Class<?> m39395a() throws ClassNotFoundException {
        return Class.forName(f4843i);
    }

    /* renamed from: a */
    protected Constructor<?> m39393a(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    /* renamed from: b */
    protected Method m39390b(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f4844j, AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    /* renamed from: c */
    protected Method m39387c(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f4845k, ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
    }

    /* renamed from: d */
    protected Method m39385d(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f4847m, new Class[0]);
    }

    /* renamed from: e */
    protected Method m39384e(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(f4848n, new Class[0]);
    }

    /* renamed from: f */
    protected Method mo39382f(Class<?> cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod(f4846l, Array.newInstance(cls, 1).getClass(), Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
