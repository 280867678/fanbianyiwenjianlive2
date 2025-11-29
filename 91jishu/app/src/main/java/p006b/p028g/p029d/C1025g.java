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
import p006b.p028g.p035i.C1044b;

/* renamed from: b.g.d.g */
/* loaded from: classes.dex */
public class C1025g extends C1023e {

    /* renamed from: g */
    protected final Class<?> f5526g;

    /* renamed from: h */
    protected final Constructor<?> f5527h;

    /* renamed from: i */
    protected final Method f5528i;

    /* renamed from: j */
    protected final Method f5529j;

    /* renamed from: k */
    protected final Method f5530k;

    /* renamed from: l */
    protected final Method f5531l;

    /* renamed from: m */
    protected final Method f5532m;

    public C1025g() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> m21977y = m21977y();
            constructor = m21976z(m21977y);
            method2 = m21979v(m21977y);
            method3 = m21978w(m21977y);
            method4 = m21987A(m21977y);
            method5 = m21980u(m21977y);
            method = mo21974x(m21977y);
            cls = m21977y;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f5526g = cls;
        this.f5527h = constructor;
        this.f5528i = method2;
        this.f5529j = method3;
        this.f5530k = method4;
        this.f5531l = method5;
        this.f5532m = method;
    }

    /* renamed from: o */
    private Object m21986o() {
        try {
            return this.f5527h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: p */
    private void m21985p(Object obj) {
        try {
            this.f5531l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: q */
    private boolean m21984q(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5528i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: r */
    private boolean m21983r(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f5529j.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: s */
    private boolean m21982s(Object obj) {
        try {
            return ((Boolean) this.f5530k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: t */
    private boolean m21981t() {
        if (this.f5528i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f5528i != null;
    }

    /* renamed from: A */
    protected Method m21987A(Class<?> cls) {
        return cls.getMethod("freeze", new Class[0]);
    }

    @Override // p006b.p028g.p029d.C1023e, p006b.p028g.p029d.C1028j
    /* renamed from: b */
    public Typeface mo21972b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m24610a;
        if (!m21981t()) {
            return super.mo21972b(context, c0471b, resources, i);
        }
        Object m21986o = m21986o();
        if (m21986o == null) {
            return null;
        }
        for (C0469c.C0472c c0472c : c0471b.m24610a()) {
            if (!m21984q(context, m21986o, c0472c.m24609a(), c0472c.m24607c(), c0472c.m24605e(), c0472c.m24604f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0472c.m24606d()))) {
                m21985p(m21986o);
                return null;
            }
        }
        if (m21982s(m21986o)) {
            return mo21975l(m21986o);
        }
        return null;
    }

    @Override // p006b.p028g.p029d.C1023e, p006b.p028g.p029d.C1028j
    /* renamed from: c */
    public Typeface mo21971c(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        Typeface mo21975l;
        if (c1050fArr.length < 1) {
            return null;
        }
        if (!m21981t()) {
            C1044b.C1050f mo21966h = mo21966h(c1050fArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo21966h.m21912c(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo21966h.m21911d()).setItalic(mo21966h.m21910e()).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> m21921i = C1044b.m21921i(context, c1050fArr, cancellationSignal);
        Object m21986o = m21986o();
        if (m21986o == null) {
            return null;
        }
        boolean z = false;
        for (C1044b.C1050f c1050f : c1050fArr) {
            ByteBuffer byteBuffer = m21921i.get(c1050f.m21912c());
            if (byteBuffer != null) {
                if (!m21983r(m21986o, byteBuffer, c1050f.m21913b(), c1050f.m21911d(), c1050f.m21910e() ? 1 : 0)) {
                    m21985p(m21986o);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            m21985p(m21986o);
            return null;
        } else if (m21982s(m21986o) && (mo21975l = mo21975l(m21986o)) != null) {
            return Typeface.create(mo21975l, i);
        } else {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: e */
    public Typeface mo21969e(Context context, Resources resources, int i, String str, int i2) {
        if (!m21981t()) {
            return super.mo21969e(context, resources, i, str, i2);
        }
        Object m21986o = m21986o();
        if (m21986o == null) {
            return null;
        }
        if (!m21984q(context, m21986o, str, 0, -1, -1, null)) {
            m21985p(m21986o);
            return null;
        } else if (m21982s(m21986o)) {
            return mo21975l(m21986o);
        } else {
            return null;
        }
    }

    /* renamed from: l */
    protected Typeface mo21975l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f5526g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f5532m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: u */
    protected Method m21980u(Class<?> cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    /* renamed from: v */
    protected Method m21979v(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: w */
    protected Method m21978w(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: x */
    protected Method mo21974x(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: y */
    protected Class<?> m21977y() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: z */
    protected Constructor<?> m21976z(Class<?> cls) {
        return cls.getConstructor(new Class[0]);
    }
}
