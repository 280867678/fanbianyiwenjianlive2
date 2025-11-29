package android.support.p025v4.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.p025v4.content.p030a.FontResourcesParserCompat;
import android.support.p025v4.p031d.FontsContractCompat;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: android.support.v4.graphics.f */
/* loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* renamed from: a */
    protected final Class f2147a;

    /* renamed from: b */
    protected final Constructor f2148b;

    /* renamed from: c */
    protected final Method f2149c;

    /* renamed from: d */
    protected final Method f2150d;

    /* renamed from: e */
    protected final Method f2151e;

    /* renamed from: f */
    protected final Method f2152f;

    /* renamed from: g */
    protected final Method f2153g;

    public TypefaceCompatApi26Impl() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor constructor;
        Method method5;
        Class cls = null;
        try {
            Class a = m24165a();
            constructor = m24163a(a);
            method4 = m24160b(a);
            method3 = m24157c(a);
            method2 = m24155d(a);
            method = m24154e(a);
            method5 = mo24152f(a);
            cls = a;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f2147a = cls;
        this.f2148b = constructor;
        this.f2149c = method4;
        this.f2150d = method3;
        this.f2151e = method2;
        this.f2152f = method;
        this.f2153g = method5;
    }

    /* renamed from: b */
    private boolean m24161b() {
        if (this.f2149c == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2149c != null;
    }

    /* renamed from: c */
    private Object m24158c() {
        try {
            return this.f2148b.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private boolean m24164a(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2149c.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private boolean m24162a(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f2150d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    protected Typeface mo24153a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f2147a, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f2153g.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    private boolean m24159b(Object obj) {
        try {
            return ((Boolean) this.f2151e.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    private void m24156c(Object obj) {
        try {
            this.f2152f.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo24149a(Context context, FontResourcesParserCompat.C0312b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0313c[] a;
        if (!m24161b()) {
            return super.mo24149a(context, bVar, resources, i);
        }
        Object c = m24158c();
        for (FontResourcesParserCompat.C0313c cVar : bVar.m24440a()) {
            if (!m24164a(context, c, cVar.m24439a(), cVar.m24435e(), cVar.m24438b(), cVar.m24437c() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.m24436d()))) {
                m24156c(c);
                return null;
            }
        }
        if (!m24159b(c)) {
            return null;
        }
        return mo24153a(c);
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatApi21Impl, android.support.p025v4.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo24150a(Context context, CancellationSignal cancellationSignal, FontsContractCompat.C0335b[] bVarArr, int i) {
        if (bVarArr.length < 1) {
            return null;
        }
        if (!m24161b()) {
            FontsContractCompat.C0335b a = m24146a(bVarArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a.m24360a(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(a.m24358c()).setItalic(a.m24357d()).build();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> a2 = FontsContractCompat.m24371a(context, bVarArr, cancellationSignal);
            Object c = m24158c();
            boolean z = false;
            for (FontsContractCompat.C0335b bVar : bVarArr) {
                ByteBuffer byteBuffer = a2.get(bVar.m24360a());
                if (byteBuffer != null) {
                    if (!m24162a(c, byteBuffer, bVar.m24359b(), bVar.m24358c(), bVar.m24357d() ? 1 : 0)) {
                        m24156c(c);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                m24156c(c);
                return null;
            } else if (!m24159b(c)) {
                return null;
            } else {
                return Typeface.create(mo24153a(c), i);
            }
        }
    }

    @Override // android.support.p025v4.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo24151a(Context context, Resources resources, int i, String str, int i2) {
        if (!m24161b()) {
            return super.mo24151a(context, resources, i, str, i2);
        }
        Object c = m24158c();
        if (!m24164a(context, c, str, 0, -1, -1, null)) {
            m24156c(c);
            return null;
        } else if (!m24159b(c)) {
            return null;
        } else {
            return mo24153a(c);
        }
    }

    /* renamed from: a */
    protected Class m24165a() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: a */
    protected Constructor m24163a(Class cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    /* renamed from: b */
    protected Method m24160b(Class cls) throws NoSuchMethodException {
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    /* renamed from: c */
    protected Method m24157c(Class cls) throws NoSuchMethodException {
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
    }

    /* renamed from: d */
    protected Method m24155d(Class cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", new Class[0]);
    }

    /* renamed from: e */
    protected Method m24154e(Class cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    /* renamed from: f */
    protected Method mo24152f(Class cls) throws NoSuchMethodException {
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), Integer.TYPE, Integer.TYPE);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
