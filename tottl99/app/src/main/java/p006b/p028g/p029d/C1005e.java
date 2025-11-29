package p006b.p028g.p029d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.content.p005d.C0458c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p028g.p035i.C1026b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.g.d.e */
/* loaded from: classes.dex */
public class C1005e extends C1010j {

    /* renamed from: b */
    private static Class<?> f5511b = null;

    /* renamed from: c */
    private static Constructor<?> f5512c = null;

    /* renamed from: d */
    private static Method f5513d = null;

    /* renamed from: e */
    private static Method f5514e = null;

    /* renamed from: f */
    private static boolean f5515f = false;

    /* renamed from: k */
    private static boolean m5789k(Object obj, String str, int i, boolean z) {
        m5792n();
        try {
            return ((Boolean) f5513d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: l */
    private static Typeface mo5820l(Object obj) {
        m5792n();
        try {
            Object newInstance = Array.newInstance(f5511b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5514e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: m */
    private File m5791m(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* renamed from: n */
    private static void m5792n() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5515f) {
            return;
        }
        f5515f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f5512c = constructor;
        f5511b = cls;
        f5513d = method2;
        f5514e = method;
    }

    /* renamed from: o */
    private static Object m5793o() {
        m5792n();
        try {
            return f5512c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: b */
    public Typeface mo5816b(Context context, C0458c.C0460b c0460b, Resources resources, int i) {
        C0458c.C0461c[] mo2686a;
        Object m5793o = m5793o();
        for (C0458c.C0461c c0461c : c0460b.mo2686a()) {
            File m5850e = C1014k.m5850e(context);
            if (m5850e == null) {
                return null;
            }
            try {
                if (!C1014k.m5848c(m5850e, resources, c0461c.mo2688b())) {
                    return null;
                }
                if (!m5789k(m5793o, m5850e.getPath(), c0461c.mo2691e(), c0461c.mo2692f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                m5850e.delete();
            }
        }
        return mo5820l(m5793o);
    }

    @Override // p006b.p028g.p029d.C1010j
    /* renamed from: c */
    public Typeface mo5817c(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        if (c1032fArr.length < 1) {
            return null;
        }
        C1026b.C1032f mo5828h = mo5828h(c1032fArr, i);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo5828h.mo5859c(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File m5791m = m5791m(openFileDescriptor);
            if (m5791m != null && m5791m.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(m5791m);
                openFileDescriptor.close();
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            Typeface mo5827d = super.mo5827d(context, fileInputStream);
            fileInputStream.close();
            openFileDescriptor.close();
            return mo5827d;
        } catch (IOException unused) {
            return null;
        }
    }
}
