package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.k */
/* loaded from: classes.dex */
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f4825a = "TypefaceCompatApi21Impl";

    /* renamed from: b */
    private static final String f4826b = "android.graphics.FontFamily";

    /* renamed from: c */
    private static final String f4827c = "addFontWeightStyle";

    /* renamed from: d */
    private static final String f4828d = "createFromFamiliesWithDefault";

    /* renamed from: e */
    private static Class<?> f4829e;

    /* renamed from: f */
    private static Constructor<?> f4830f;

    /* renamed from: g */
    private static Method f4831g;

    /* renamed from: h */
    private static Method f4832h;

    /* renamed from: i */
    private static boolean f4833i;

    /* renamed from: a */
    private static void m39404a() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!f4833i) {
            f4833i = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName(f4826b);
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod(f4827c, String.class, Integer.TYPE, Boolean.TYPE);
                method2 = Typeface.class.getMethod(f4828d, Array.newInstance(cls, 1).getClass());
            } catch (ClassNotFoundException | NoSuchMethodException e) {
                Log.e(f4825a, e.getClass().getName(), e);
                method2 = null;
                cls = null;
                method = null;
            }
            f4830f = constructor;
            f4829e = cls;
            f4831g = method;
            f4832h = method2;
        }
    }

    /* renamed from: a */
    private File m39403a(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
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

    /* renamed from: b */
    private static Object m39400b() {
        m39404a();
        try {
            return f4830f.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static Typeface m39402a(Object obj) {
        m39404a();
        try {
            Object newInstance = Array.newInstance(f4829e, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f4832h.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static boolean m39401a(Object obj, String str, int i, boolean z) {
        m39404a();
        try {
            return ((Boolean) f4831g.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo39380a(Context context, CancellationSignal cancellationSignal, @NonNull FontsContractCompat.C0557c[] cVarArr, int i) {
        if (cVarArr.length < 1) {
            return null;
        }
        FontsContractCompat.C0557c a = mo39374a(cVarArr, i);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(a.m39230a(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            File a2 = m39403a(openFileDescriptor);
            if (a2 != null && a2.canRead()) {
                Typeface createFromFile = Typeface.createFromFile(a2);
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return createFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                Typeface a3 = super.mo39378a(context, fileInputStream);
                fileInputStream.close();
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return a3;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo39379a(Context context, FontResourcesParserCompat.C0516b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0517c[] a;
        Object b = m39400b();
        for (FontResourcesParserCompat.C0517c cVar : bVar.m39651a()) {
            File a2 = TypefaceCompatUtil.m39365a(context);
            if (a2 == null) {
                return null;
            }
            try {
                if (!TypefaceCompatUtil.m39360a(a2, resources, cVar.m39645f())) {
                    return null;
                }
                if (!m39401a(b, a2.getPath(), cVar.m39649b(), cVar.m39648c())) {
                    return null;
                }
                a2.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                a2.delete();
            }
        }
        return m39402a(b);
    }
}
