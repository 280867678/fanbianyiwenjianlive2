package a.b.v.d;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import a.b.v.j.d;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.v4.content.m.d;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* compiled from: TypefaceCompatApi26Impl.java */
@l0(26)
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class j extends h {

    /* renamed from: k  reason: collision with root package name */
    private static final String f364k = "TypefaceCompatApi26Impl";
    private static final String l = "android.graphics.FontFamily";
    private static final String m = "addFontFromAssetManager";
    private static final String n = "addFontFromBuffer";
    private static final String o = "createFromFamiliesWithDefault";
    private static final String p = "freeze";
    private static final String q = "abortCreation";
    private static final int r = -1;
    private static final String s = "sans-serif";

    /* renamed from: d  reason: collision with root package name */
    protected final Class f365d;

    /* renamed from: e  reason: collision with root package name */
    protected final Constructor f366e;

    /* renamed from: f  reason: collision with root package name */
    protected final Method f367f;

    /* renamed from: g  reason: collision with root package name */
    protected final Method f368g;

    /* renamed from: h  reason: collision with root package name */
    protected final Method f369h;

    /* renamed from: i  reason: collision with root package name */
    protected final Method f370i;

    /* renamed from: j  reason: collision with root package name */
    protected final Method f371j;

    public j() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor constructor;
        Method method5;
        Class cls = null;
        try {
            Class a2 = a();
            constructor = e(a2);
            method4 = b(a2);
            method3 = c(a2);
            method2 = f(a2);
            method = a(a2);
            method5 = d(a2);
            cls = a2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e(f364k, "Unable to collect necessary methods for class " + e2.getClass().getName(), e2);
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f365d = cls;
        this.f366e = constructor;
        this.f367f = method4;
        this.f368g = method3;
        this.f369h = method2;
        this.f370i = method;
        this.f371j = method5;
    }

    private boolean a(Context context, Object obj, String str, int i2, int i3, int i4, @h0 FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f367f.invoke(obj, context.getAssets(), str, 0, false, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private boolean b() {
        if (this.f367f == null) {
            Log.w(f364k, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f367f != null;
    }

    private Object c() {
        try {
            return this.f366e.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    protected Method d(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod(o, Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Constructor e(Class cls) throws NoSuchMethodException {
        return cls.getConstructor(new Class[0]);
    }

    protected Method f(Class cls) throws NoSuchMethodException {
        return cls.getMethod(p, new Class[0]);
    }

    private boolean c(Object obj) {
        try {
            return ((Boolean) this.f369h.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void b(Object obj) {
        try {
            this.f370i.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    protected Method b(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod(m, AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method c(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod(n, ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    private boolean a(Object obj, ByteBuffer byteBuffer, int i2, int i3, int i4) {
        try {
            return ((Boolean) this.f368g.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Integer.valueOf(i4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    protected Typeface a(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f365d, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f371j.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // a.b.v.d.l
    public Typeface a(Context context, d.c cVar, Resources resources, int i2) {
        d.d[] a2;
        if (!b()) {
            return super.a(context, cVar, resources, i2);
        }
        Object c2 = c();
        for (d.d dVar : cVar.a()) {
            if (!a(context, c2, dVar.a(), dVar.c(), dVar.e(), dVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.d()))) {
                b(c2);
                return null;
            }
        }
        if (!c(c2)) {
            return null;
        }
        return a(c2);
    }

    @Override // a.b.v.d.h, a.b.v.d.l
    public Typeface a(Context context, @h0 CancellationSignal cancellationSignal, @g0 d.h[] hVarArr, int i2) {
        if (hVarArr.length < 1) {
            return null;
        }
        if (!b()) {
            d.h a2 = a(hVarArr, i2);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a2.c(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(a2.d()).setItalic(a2.e()).build();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            Map<Uri, ByteBuffer> a3 = a.b.v.j.d.a(context, hVarArr, cancellationSignal);
            Object c2 = c();
            boolean z = false;
            for (d.h hVar : hVarArr) {
                ByteBuffer byteBuffer = a3.get(hVar.c());
                if (byteBuffer != null) {
                    if (!a(c2, byteBuffer, hVar.b(), hVar.d(), hVar.e() ? 1 : 0)) {
                        b(c2);
                        return null;
                    }
                    z = true;
                }
            }
            if (!z) {
                b(c2);
                return null;
            } else if (!c(c2)) {
                return null;
            } else {
                return Typeface.create(a(c2), i2);
            }
        }
    }

    @Override // a.b.v.d.l
    @h0
    public Typeface a(Context context, Resources resources, int i2, String str, int i3) {
        if (!b()) {
            return super.a(context, resources, i2, str, i3);
        }
        Object c2 = c();
        if (!a(context, c2, str, 0, -1, -1, null)) {
            b(c2);
            return null;
        } else if (!c(c2)) {
            return null;
        } else {
            return a(c2);
        }
    }

    protected Class a() throws ClassNotFoundException {
        return Class.forName(l);
    }

    protected Method a(Class cls) throws NoSuchMethodException {
        return cls.getMethod(q, new Class[0]);
    }
}
