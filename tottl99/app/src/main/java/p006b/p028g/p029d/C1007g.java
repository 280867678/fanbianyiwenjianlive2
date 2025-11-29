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
import androidx.core.content.p005d.C0458c;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import p006b.p028g.p035i.C1026b;

/* renamed from: b.g.d.g */
/* loaded from: classes.dex */
public class C1007g extends C1005e {

    /* renamed from: g */
    protected final Class<?> f5520g;

    /* renamed from: h */
    protected final Constructor<?> f5521h;

    /* renamed from: i */
    protected final Method f5522i;

    /* renamed from: j */
    protected final Method f5523j;

    /* renamed from: k */
    protected final Method f5524k;

    /* renamed from: l */
    protected final Method f5525l;

    /* renamed from: m */
    protected final Method f5526m;

    public C1007g() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> mo5825y = mo5825y();
            constructor = mo5826z(mo5825y);
            method2 = mo5822v(mo5825y);
            method3 = mo5823w(mo5825y);
            method4 = mo5818A(mo5825y);
            method5 = mo5821u(mo5825y);
            method = mo5824x(mo5825y);
            cls = mo5825y;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f5520g = cls;
        this.f5521h = constructor;
        this.f5522i = method2;
        this.f5523j = method3;
        this.f5524k = method4;
        this.f5525l = method5;
        this.f5526m = method;
    }

    /* renamed from: o */
    private Object m5802o() {
        try {
            return this.f5521h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: p */
    private void m5803p(Object obj) {
        try {
            this.f5525l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* renamed from: q */
    private boolean m5804q(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f5522i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: r */
    private boolean m5805r(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f5523j.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: s */
    private boolean m5806s(Object obj) {
        try {
            return ((Boolean) this.f5524k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: t */
    private boolean m5807t() {
        if (this.f5522i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f5522i != null;
    }

    /* renamed from: A */
    protected Method mo5818A(Class<?> cls) {
        return cls.getMethod("freeze", new Class[0]);
    }

    @Override // p006b.p028g.p029d.C1005e, p006b.p028g.p029d.C1010j
    /* renamed from: b */
    public Typeface mo5816b(Context context, C0458c.C0460b c0460b, Resources resources, int i) {
        C0458c.C0461c[] mo2686a;
        if (!m5807t()) {
            return super.mo5816b(context, c0460b, resources, i);
        }
        Object m5802o = m5802o();
        if (m5802o == null) {
            return null;
        }
        for (C0458c.C0461c c0461c : c0460b.mo2686a()) {
            if (!m5804q(context, m5802o, c0461c.mo2687a(), c0461c.mo2689c(), c0461c.mo2691e(), c0461c.mo2692f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0461c.mo2690d()))) {
                m5803p(m5802o);
                return null;
            }
        }
        if (m5806s(m5802o)) {
            return mo5820l(m5802o);
        }
        return null;
    }

    @Override // p006b.p028g.p029d.C1005e, p006b.p028g.p029d.C1010j
    /* renamed from: c */
    public Typeface mo5817c(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        Typeface mo5820l;
        if (c1032fArr.length < 1) {
            return null;
        }
        if (!m5807t()) {
            C1026b.C1032f mo5828h = mo5828h(c1032fArr, i);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo5828h.mo5859c(), "r", cancellationSignal);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(mo5828h.mo5860d()).setItalic(mo5828h.mo5861e()).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> m5882i = C1026b.m5882i(context, c1032fArr, cancellationSignal);
        Object m5802o = m5802o();
        if (m5802o == null) {
            return null;
        }
        boolean z = false;
        for (C1026b.C1032f c1032f : c1032fArr) {
            ByteBuffer byteBuffer = m5882i.get(c1032f.mo5859c());
            if (byteBuffer != null) {
                if (!m5805r(m5802o, byteBuffer, c1032f.mo5858b(), c1032f.mo5860d(), c1032f.mo5861e() ? 1 : 0)) {
                    m5803p(m5802o);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            m5803p(m5802o);
            return null;
        } else if (m5806s(m5802o) && (mo5820l = mo5820l(m5802o)) != null) {
            return Typeface.create(mo5820l, i);
        } else {
            return null;
        }
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: e */
    public Typeface mo5819e(Context context, Resources resources, int i, String str, int i2) {
        if (!m5807t()) {
            return super.mo5819e(context, resources, i, str, i2);
        }
        Object m5802o = m5802o();
        if (m5802o == null) {
            return null;
        }
        if (!m5804q(context, m5802o, str, 0, -1, -1, null)) {
            m5803p(m5802o);
            return null;
        } else if (m5806s(m5802o)) {
            return mo5820l(m5802o);
        } else {
            return null;
        }
    }

    /* renamed from: l */
    protected Typeface mo5820l(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f5520g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f5526m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: u */
    protected Method mo5821u(Class<?> cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    /* renamed from: v */
    protected Method mo5822v(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* renamed from: w */
    protected Method mo5823w(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* renamed from: x */
    protected Method mo5824x(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* renamed from: y */
    protected Class<?> mo5825y() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* renamed from: z */
    protected Constructor<?> mo5826z(Class<?> cls) {
        return cls.getConstructor(new Class[0]);
    }
}
