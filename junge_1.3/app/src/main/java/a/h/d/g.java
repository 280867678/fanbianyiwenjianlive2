package a.h.d;

import a.e.f;
import a.h.c.b.c;
import a.h.c.b.d;
import a.h.d.j;
import a.h.g.e;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import b.a.a.a.a;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: g  reason: collision with root package name */
    public final Class<?> f808g;
    public final Constructor<?> h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;

    public g() {
        Method method;
        Method method2;
        Method method3;
        Constructor<?> constructor;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(new Class[0]);
            method3 = q(cls2);
            method2 = r(cls2);
            method = cls2.getMethod("freeze", new Class[0]);
            method4 = cls2.getMethod("abortCreation", new Class[0]);
            method5 = s(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            StringBuilder i = a.i("Unable to collect necessary methods for class ");
            i.append(e2.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", i.toString(), e2);
            method5 = null;
            method4 = null;
            constructor = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f808g = cls;
        this.h = constructor;
        this.i = method3;
        this.j = method2;
        this.k = method;
        this.l = method4;
        this.m = method5;
    }

    private Object p() {
        try {
            return this.h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // a.h.d.e, a.h.d.j
    public Typeface a(Context context, c cVar, Resources resources, int i) {
        d[] dVarArr;
        if (!o()) {
            return super.a(context, cVar, resources, i);
        }
        Object p = p();
        if (p == null) {
            return null;
        }
        for (d dVar : cVar.f774a) {
            if (!l(context, p, dVar.f775a, dVar.f779e, dVar.f776b, dVar.f777c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.f778d))) {
                k(p);
                return null;
            }
        }
        if (!n(p)) {
            return null;
        }
        return m(p);
    }

    @Override // a.h.d.e, a.h.d.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        Typeface m;
        boolean z;
        if (cVarArr.length < 1) {
            return null;
        }
        if (!o()) {
            e.c cVar = (e.c) j.e(cVarArr, i, new j.a(this));
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(cVar.f839a, "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(cVar.f841c).setItalic(cVar.f842d).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            f<String, Typeface> fVar = e.f832a;
            HashMap hashMap = new HashMap();
            for (e.c cVar2 : cVarArr) {
                if (cVar2.f843e == 0) {
                    Uri uri = cVar2.f839a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, a.h.b.g.H(context, cancellationSignal, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object p = p();
            if (p == null) {
                return null;
            }
            boolean z2 = false;
            for (e.c cVar3 : cVarArr) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(cVar3.f839a);
                if (byteBuffer != null) {
                    try {
                        z = ((Boolean) this.j.invoke(p, byteBuffer, Integer.valueOf(cVar3.f840b), null, Integer.valueOf(cVar3.f841c), Integer.valueOf(cVar3.f842d ? 1 : 0))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        z = false;
                    }
                    if (!z) {
                        k(p);
                        return null;
                    }
                    z2 = true;
                }
            }
            if (!z2) {
                k(p);
                return null;
            } else if (n(p) && (m = m(p)) != null) {
                return Typeface.create(m, i);
            } else {
                return null;
            }
        }
    }

    @Override // a.h.d.j
    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        if (!o()) {
            return super.d(context, resources, i, str, i2);
        }
        Object p = p();
        if (p == null) {
            return null;
        }
        if (!l(context, p, str, 0, -1, -1, null)) {
            k(p);
            return null;
        } else if (!n(p)) {
            return null;
        } else {
            return m(p);
        }
    }

    public final void k(Object obj) {
        try {
            this.l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean l(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface m(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f808g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean n(Object obj) {
        try {
            return ((Boolean) this.k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean o() {
        if (this.i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.i != null;
    }

    public Method q(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method r(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method s(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
