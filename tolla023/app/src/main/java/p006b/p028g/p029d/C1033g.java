package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.p005d.C0469c;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import p006b.p028g.p035i.C1052b;

/* renamed from: b.g.d.g */
/* loaded from: classes.dex */
public class C1033g extends C1031e {

    /* renamed from: g */
    protected final Class<?> f5511g;

    /* renamed from: h */
    protected final Constructor<?> f5512h;

    /* renamed from: i */
    protected final Method f5513i;

    /* renamed from: j */
    protected final Method f5514j;

    /* renamed from: k */
    protected final Method f5515k;

    /* renamed from: l */
    protected final Method f5516l;

    /* renamed from: m */
    protected final Method f5517m;

    public C1033g() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> m23022y = m23022y();
            constructor = m23021z(m23022y);
            method2 = m23024v(m23022y);
            method3 = m23023w(m23022y);
            method4 = m23032A(m23022y);
            method5 = m23025u(m23022y);
            method = mo23019x(m23022y);
            cls = m23022y;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f5511g = cls;
        this.f5512h = constructor;
        this.f5513i = method2;
        this.f5514j = method3;
        this.f5515k = method4;
        this.f5516l = method5;
        this.f5517m = method;
    }

    /* renamed from: o */
    private Object m23031o() {
        try {
            return this.f5512h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: p */
    private void m23030p(Object obj) {
        try {
            this.f5516l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: q */
    private boolean m23029q(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5513i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: r */
    private boolean m23028r(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f5514j.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: s */
    private boolean m23027s(Object obj) {
        try {
            return ((Boolean) this.f5515k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: t */
    private boolean m23026t() {
        if (this.f5513i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f5513i != null;
    }

    /* renamed from: A */
    protected Method m23032A(Class<?> cls) {
        return cls.getMethod("freeze", new Class[0]);
    }

    @Override // p006b.p028g.p029d.C1031e, p006b.p028g.p029d.C1036j
    /* renamed from: b */
    public Typeface mo23017b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m25645a;
        if (!m23026t()) {
            return super.mo23017b(context, c0471b, resources, i);
        }
        Object m23031o = m23031o();
        if (m23031o == null) {
            return null;
        }
        for (C0469c.C0472c c0472c : c0471b.m25645a()) {
            if (!m23029q(context, m23031o, c0472c.m25644a(), c0472c.m25642c(), c0472c.m25640e(), c0472c.m25639f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0472c.m25641d()))) {
                m23030p(m23031o);
                return null;
            }
        }
        if (m23027s(m23031o)) {
            return mo23020l(m23031o);
        }
        return null;
    }

    @Override // p006b.p028g.p029d.C1031e, p006b.p028g.p029d.C1036j
    /* renamed from: c */
    public Typeface mo23016c(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        Typeface mo23020l;
        if (c1058fArr.length < 1) {
            return null;
        }
        if (!m23026t()) {
            C1052b.C1058f mo23011h = mo23011h(c1058fArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo23011h.m22957c(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo23011h.m22956d()).setItalic(mo23011h.m22955e()).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> m22966i = C1052b.m22966i(context, c1058fArr, cancellationSignal);
        Object m23031o = m23031o();
        if (m23031o == null) {
            return null;
        }
        boolean z = false;
        for (C1052b.C1058f c1058f : c1058fArr) {
            ByteBuffer byteBuffer = m22966i.get(c1058f.m22957c());
            if (byteBuffer != null) {
                if (!m23028r(m23031o, byteBuffer, c1058f.m22958b(), c1058f.m22956d(), c1058f.m22955e() ? 1 : 0)) {
                    m23030p(m23031o);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            m23030p(m23031o);
            return null;
        } else if (m23027s(m23031o) && (mo23020l = mo23020l(m23031o)) != null) {
            return Typeface.create(mo23020l, i);
        } else {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: e */
    public Typeface mo23014e(Context context, Resources resources, int i, String str, int i2) {
        if (!m23026t()) {
            return super.mo23014e(context, resources, i, str, i2);
        }
        Object m23031o = m23031o();
        if (m23031o == null) {
            return null;
        }
        if (!m23029q(context, m23031o, str, 0, -1, -1, null)) {
            m23030p(m23031o);
            return null;
        } else if (m23027s(m23031o)) {
            return mo23020l(m23031o);
        } else {
            return null;
        }
    }

    /* renamed from: l */
    protected Typeface mo23020l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f5511g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f5517m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: u */
    protected Method m23025u(Class<?> cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    /* renamed from: v */
    protected Method m23024v(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: w */
    protected Method m23023w(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: x */
    protected Method mo23019x(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: y */
    protected Class<?> m23022y() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: z */
    protected Constructor<?> m23021z(Class<?> cls) {
        return cls.getConstructor(new Class[0]);
    }
}
