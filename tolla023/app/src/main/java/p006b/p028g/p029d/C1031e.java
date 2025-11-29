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
import androidx.core.content.p005d.C0469c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p028g.p035i.C1052b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.g.d.e */
/* loaded from: classes.dex */
public class C1031e extends C1036j {

    /* renamed from: b */
    private static Class<?> f5502b = null;

    /* renamed from: c */
    private static Constructor<?> f5503c = null;

    /* renamed from: d */
    private static Method f5504d = null;

    /* renamed from: e */
    private static Method f5505e = null;

    /* renamed from: f */
    private static boolean f5506f = false;

    /* renamed from: k */
    private static boolean m23041k(Object obj, String str, int i, boolean z) {
        m23038n();
        try {
            return ((Boolean) f5504d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: l */
    private static Typeface m23040l(Object obj) {
        m23038n();
        try {
            Object newInstance = Array.newInstance(f5502b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5505e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: m */
    private File m23039m(ParcelFileDescriptor parcelFileDescriptor) {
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
    private static void m23038n() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5506f) {
            return;
        }
        f5506f = true;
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
        f5503c = constructor;
        f5502b = cls;
        f5504d = method2;
        f5505e = method;
    }

    /* renamed from: o */
    private static Object m23037o() {
        m23038n();
        try {
            return f5503c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: b */
    public Typeface mo23017b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m25645a;
        Object m23037o = m23037o();
        for (C0469c.C0472c c0472c : c0471b.m25645a()) {
            File m22998e = C1040k.m22998e(context);
            if (m22998e == null) {
                return null;
            }
            try {
                if (!C1040k.m23000c(m22998e, resources, c0472c.m25643b())) {
                    return null;
                }
                if (!m23041k(m23037o, m22998e.getPath(), c0472c.m25640e(), c0472c.m25639f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                m22998e.delete();
            }
        }
        return m23040l(m23037o);
    }

    @Override // p006b.p028g.p029d.C1036j
    /* renamed from: c */
    public Typeface mo23016c(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        if (c1058fArr.length < 1) {
            return null;
        }
        C1052b.C1058f mo23011h = mo23011h(c1058fArr, i);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo23011h.m22957c(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File m23039m = m23039m(openFileDescriptor);
            if (m23039m != null && m23039m.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(m23039m);
                openFileDescriptor.close();
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            Typeface mo23015d = super.mo23015d(context, fileInputStream);
            fileInputStream.close();
            openFileDescriptor.close();
            return mo23015d;
        } catch (IOException unused) {
            return null;
        }
    }
}
