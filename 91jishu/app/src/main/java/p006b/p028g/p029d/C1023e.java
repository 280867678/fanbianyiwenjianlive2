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
import p006b.p028g.p035i.C1044b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.g.d.e */
/* loaded from: classes.dex */
public class C1023e extends C1028j {

    /* renamed from: b */
    private static Class<?> f5517b = null;

    /* renamed from: c */
    private static Constructor<?> f5518c = null;

    /* renamed from: d */
    private static Method f5519d = null;

    /* renamed from: e */
    private static Method f5520e = null;

    /* renamed from: f */
    private static boolean f5521f = false;

    /* renamed from: k */
    private static boolean m21996k(Object obj, String str, int i, boolean z) {
        m21993n();
        try {
            return ((Boolean) f5519d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: l */
    private static Typeface m21995l(Object obj) {
        m21993n();
        try {
            Object newInstance = Array.newInstance(f5517b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f5520e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: m */
    private File m21994m(ParcelFileDescriptor parcelFileDescriptor) {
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
    private static void m21993n() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f5521f) {
            return;
        }
        f5521f = true;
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
        f5518c = constructor;
        f5517b = cls;
        f5519d = method2;
        f5520e = method;
    }

    /* renamed from: o */
    private static Object m21992o() {
        m21993n();
        try {
            return f5518c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: b */
    public Typeface mo21972b(Context context, C0469c.C0471b c0471b, Resources resources, int i) {
        C0469c.C0472c[] m24610a;
        Object m21992o = m21992o();
        for (C0469c.C0472c c0472c : c0471b.m24610a()) {
            File m21953e = C1032k.m21953e(context);
            if (m21953e == null) {
                return null;
            }
            try {
                if (!C1032k.m21955c(m21953e, resources, c0472c.m24608b())) {
                    return null;
                }
                if (!m21996k(m21992o, m21953e.getPath(), c0472c.m24605e(), c0472c.m24604f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                m21953e.delete();
            }
        }
        return m21995l(m21992o);
    }

    @Override // p006b.p028g.p029d.C1028j
    /* renamed from: c */
    public Typeface mo21971c(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        if (c1050fArr.length < 1) {
            return null;
        }
        C1044b.C1050f mo21966h = mo21966h(c1050fArr, i);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(mo21966h.m21912c(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File m21994m = m21994m(openFileDescriptor);
            if (m21994m != null && m21994m.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(m21994m);
                openFileDescriptor.close();
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            Typeface mo21970d = super.mo21970d(context, fileInputStream);
            fileInputStream.close();
            openFileDescriptor.close();
            return mo21970d;
        } catch (IOException unused) {
            return null;
        }
    }
}
