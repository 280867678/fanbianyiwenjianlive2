package tencent.p241h0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p210g0.C2068b;
import tencent.p210g0.C2069c;
import tencent.p365l0.C3011l;
import tencent.p583s1.outline;

/* renamed from: tencent.h0.e */
/* loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* renamed from: g */
    public final Class<?> f10042g;

    /* renamed from: h */
    public final Constructor<?> f10043h;

    /* renamed from: i */
    public final Method f10044i;

    /* renamed from: j */
    public final Method f10045j;

    /* renamed from: k */
    public final Method f10046k;

    /* renamed from: l */
    public final Method f10047l;

    /* renamed from: m */
    public final Method f10048m;

    public TypefaceCompatApi26Impl() {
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
            method3 = m8369m(cls2);
            method2 = m8368n(cls2);
            method = cls2.getMethod("freeze", new Class[0]);
            method4 = cls2.getMethod("abortCreation", new Class[0]);
            method5 = mo8366o(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            StringBuilder T = outline.m3646T("Unable to collect necessary methods for class ");
            T.append(e.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", T.toString(), e);
            method5 = null;
            method4 = null;
            constructor = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f10042g = cls;
        this.f10043h = constructor;
        this.f10044i = method3;
        this.f10045j = method2;
        this.f10046k = method;
        this.f10047l = method4;
        this.f10048m = method5;
    }

    /* renamed from: l */
    private Object m8370l() {
        try {
            return this.f10043h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // tencent.p241h0.TypefaceCompatApi21Impl, tencent.p241h0.C2220i
    /* renamed from: a */
    public Typeface mo8365a(Context context, C2068b bVar, Resources resources, int i) {
        C2069c[] cVarArr;
        if (!m8371k()) {
            return super.mo8365a(context, bVar, resources, i);
        }
        Object l = m8370l();
        if (l == null) {
            return null;
        }
        for (C2069c cVar : bVar.f9485a) {
            if (!m8373h(context, l, cVar.f9486a, cVar.f9490e, cVar.f9487b, cVar.f9488c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.f9489d))) {
                m8374g(l);
                return null;
            }
        }
        if (!m8372j(l)) {
            return null;
        }
        return mo8367i(l);
    }

    @Override // tencent.p241h0.C2220i
    /* renamed from: b */
    public Typeface mo8364b(Context context, CancellationSignal cancellationSignal, C3011l[] lVarArr, int i) {
        Typeface i2;
        boolean z;
        if (lVarArr.length < 1) {
            return null;
        }
        if (!m8371k()) {
            C3011l lVar = (C3011l) C2220i.m8362d(lVarArr, i, new TypefaceCompatBaseImpl(this));
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(lVar.f13017a, "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(lVar.f13019c).setItalic(lVar.f13020d).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        } else {
            HashMap hashMap = new HashMap();
            for (C3011l lVar2 : lVarArr) {
                if (lVar2.f13021e == 0) {
                    Uri uri = lVar2.f13017a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, AppOpsManagerCompat.m8986v(context, cancellationSignal, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object l = m8370l();
            if (l == null) {
                return null;
            }
            int length = lVarArr.length;
            int i3 = 0;
            boolean z2 = false;
            while (i3 < length) {
                C3011l lVar3 = lVarArr[i3];
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(lVar3.f13017a);
                if (byteBuffer != null) {
                    try {
                        z = ((Boolean) this.f10045j.invoke(l, byteBuffer, Integer.valueOf(lVar3.f13018b), null, Integer.valueOf(lVar3.f13019c), Integer.valueOf(lVar3.f13020d ? 1 : 0))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        z = false;
                    }
                    if (!z) {
                        m8374g(l);
                        return null;
                    }
                    z2 = true;
                }
                i3++;
                z2 = z2;
            }
            if (!z2) {
                m8374g(l);
                return null;
            } else if (m8372j(l) && (i2 = mo8367i(l)) != null) {
                return Typeface.create(i2, i);
            } else {
                return null;
            }
        }
    }

    @Override // tencent.p241h0.C2220i
    /* renamed from: c */
    public Typeface mo8363c(Context context, Resources resources, int i, String str, int i2) {
        if (!m8371k()) {
            return super.mo8363c(context, resources, i, str, i2);
        }
        Object l = m8370l();
        if (l == null) {
            return null;
        }
        if (!m8373h(context, l, str, 0, -1, -1, null)) {
            m8374g(l);
            return null;
        } else if (!m8372j(l)) {
            return null;
        } else {
            return mo8367i(l);
        }
    }

    /* renamed from: g */
    public final void m8374g(Object obj) {
        try {
            this.f10047l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: h */
    public final boolean m8373h(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f10044i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: i */
    public Typeface mo8367i(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f10042g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f10048m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public final boolean m8372j(Object obj) {
        try {
            return ((Boolean) this.f10046k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: k */
    public final boolean m8371k() {
        if (this.f10044i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f10044i != null;
    }

    /* renamed from: m */
    public Method m8369m(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: n */
    public Method m8368n(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: o */
    public Method mo8366o(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
