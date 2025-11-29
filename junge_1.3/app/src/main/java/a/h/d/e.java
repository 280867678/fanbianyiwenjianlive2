package a.h.d;

import a.h.b.g;
import a.h.c.b.c;
import a.h.c.b.d;
import a.h.d.j;
import a.h.g.e;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e extends j {

    /* renamed from: b  reason: collision with root package name */
    public static Class<?> f799b = null;

    /* renamed from: c  reason: collision with root package name */
    public static Constructor<?> f800c = null;

    /* renamed from: d  reason: collision with root package name */
    public static Method f801d = null;

    /* renamed from: e  reason: collision with root package name */
    public static Method f802e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f803f = false;

    public static boolean h(Object obj, String str, int i, boolean z) {
        j();
        try {
            return ((Boolean) f801d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void j() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!f803f) {
            f803f = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName("android.graphics.FontFamily");
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
                method2 = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            } catch (ClassNotFoundException | NoSuchMethodException e2) {
                Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
                method2 = null;
                cls = null;
                method = null;
            }
            f800c = constructor;
            f799b = cls;
            f801d = method;
            f802e = method2;
        }
    }

    @Override // a.h.d.j
    public Typeface a(Context context, c cVar, Resources resources, int i) {
        d[] dVarArr;
        j();
        try {
            Object newInstance = f800c.newInstance(new Object[0]);
            for (d dVar : cVar.f774a) {
                File A = g.A(context);
                if (A == null) {
                    return null;
                }
                try {
                    if (!g.k(A, resources, dVar.f780f)) {
                        return null;
                    }
                    if (!h(newInstance, A.getPath(), dVar.f776b, dVar.f777c)) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    A.delete();
                }
            }
            j();
            try {
                Object newInstance2 = Array.newInstance(f799b, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f802e.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // a.h.d.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        if (cVarArr.length < 1) {
            return null;
        }
        e.c cVar = (e.c) j.e(cVarArr, i, new j.a(this));
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(cVar.f839a, "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File i2 = i(openFileDescriptor);
            if (i2 != null && i2.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(i2);
                openFileDescriptor.close();
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                Typeface c2 = c(context, fileInputStream);
                fileInputStream.close();
                openFileDescriptor.close();
                return c2;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public final File i(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
            return null;
        } catch (ErrnoException unused) {
            return null;
        }
    }
}
