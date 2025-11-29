package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.graphics.h */
/* loaded from: classes.dex */
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {

    /* renamed from: a */
    private static final String f3451a = "TypefaceCompatApi21Impl";

    /* renamed from: b */
    private static final String f3452b = "android.graphics.FontFamily";

    /* renamed from: c */
    private static final String f3453c = "addFontWeightStyle";

    /* renamed from: d */
    private static final String f3454d = "createFromFamiliesWithDefault";

    /* renamed from: e */
    private static Class f3455e;

    /* renamed from: f */
    private static Constructor f3456f;

    /* renamed from: g */
    private static Method f3457g;

    /* renamed from: h */
    private static Method f3458h;

    /* renamed from: i */
    private static boolean f3459i;

    /* renamed from: a */
    private static void m35629a() {
        Method method;
        Class<?> cls;
        Method method2;
        if (!f3459i) {
            f3459i = true;
            Constructor<?> constructor = null;
            try {
                cls = Class.forName(f3452b);
                constructor = cls.getConstructor(new Class[0]);
                method = cls.getMethod(f3453c, String.class, Integer.TYPE, Boolean.TYPE);
                method2 = Typeface.class.getMethod(f3454d, Array.newInstance(cls, 1).getClass());
            } catch (ClassNotFoundException | NoSuchMethodException e) {
                Log.e(f3451a, e.getClass().getName(), e);
                method2 = null;
                cls = null;
                method = null;
            }
            f3456f = constructor;
            f3455e = cls;
            f3457g = method;
            f3458h = method2;
        }
    }

    /* renamed from: a */
    private File m35628a(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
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
    private static Object m35625b() {
        m35629a();
        try {
            return f3456f.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static Typeface m35627a(Object obj) {
        m35629a();
        try {
            Object newInstance = Array.newInstance(f3455e, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f3458h.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static boolean m35626a(Object obj, String str, int i, boolean z) {
        m35629a();
        try {
            return ((Boolean) f3457g.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:26:0x004d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public android.graphics.Typeface mo35605a(android.content.Context r5, android.os.CancellationSignal r6, @androidx.annotation.NonNull androidx.core.provider.FontsContractCompat.C0437c[] r7, int r8) {
        /*
            r4 = this;
            int r0 = r7.length
            r1 = 0
            r2 = 1
            if (r0 >= r2) goto L_0x0006
            return r1
        L_0x0006:
            androidx.core.provider.FontsContractCompat$c r7 = r4.m35599a(r7, r8)
            android.content.ContentResolver r8 = r5.getContentResolver()
            android.net.Uri r7 = r7.m35462a()     // Catch: IOException -> 0x007f
            java.lang.String r0 = "r"
            android.os.ParcelFileDescriptor r6 = r8.openFileDescriptor(r7, r0, r6)     // Catch: IOException -> 0x007f
            if (r6 != 0) goto L_0x0020
            if (r6 == 0) goto L_0x001f
            r6.close()     // Catch: IOException -> 0x007f
        L_0x001f:
            return r1
        L_0x0020:
            java.io.File r7 = r4.m35628a(r6)     // Catch: Throwable -> 0x0068
            if (r7 == 0) goto L_0x0037
            boolean r8 = r7.canRead()     // Catch: Throwable -> 0x0068
            if (r8 != 0) goto L_0x002d
            goto L_0x0037
        L_0x002d:
            android.graphics.Typeface r5 = android.graphics.Typeface.createFromFile(r7)     // Catch: Throwable -> 0x0068
            if (r6 == 0) goto L_0x0036
            r6.close()     // Catch: IOException -> 0x007f
        L_0x0036:
            return r5
        L_0x0037:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: Throwable -> 0x0068
            java.io.FileDescriptor r8 = r6.getFileDescriptor()     // Catch: Throwable -> 0x0068
            r7.<init>(r8)     // Catch: Throwable -> 0x0068
            android.graphics.Typeface r5 = super.m35603a(r5, r7)     // Catch: Throwable -> 0x0050
            r7.close()     // Catch: Throwable -> 0x0068
            if (r6 == 0) goto L_0x004c
            r6.close()     // Catch: IOException -> 0x007f
        L_0x004c:
            return r5
        L_0x004d:
            r5 = move-exception
            r8 = r1
            goto L_0x0056
        L_0x0050:
            r5 = move-exception
            throw r5     // Catch: all -> 0x0052
        L_0x0052:
            r8 = move-exception
            r3 = r8
            r8 = r5
            r5 = r3
        L_0x0056:
            if (r8 == 0) goto L_0x0061
            r7.close()     // Catch: Throwable -> 0x005c
            goto L_0x0064
        L_0x005c:
            r7 = move-exception
            r8.addSuppressed(r7)     // Catch: Throwable -> 0x0068
            goto L_0x0064
        L_0x0061:
            r7.close()     // Catch: Throwable -> 0x0068
        L_0x0064:
            throw r5     // Catch: Throwable -> 0x0068
        L_0x0065:
            r5 = move-exception
            r7 = r1
            goto L_0x006e
        L_0x0068:
            r5 = move-exception
            throw r5     // Catch: all -> 0x006a
        L_0x006a:
            r7 = move-exception
            r3 = r7
            r7 = r5
            r5 = r3
        L_0x006e:
            if (r6 == 0) goto L_0x007e
            if (r7 == 0) goto L_0x007b
            r6.close()     // Catch: Throwable -> 0x0076
            goto L_0x007e
        L_0x0076:
            r6 = move-exception
            r7.addSuppressed(r6)     // Catch: IOException -> 0x007f
            goto L_0x007e
        L_0x007b:
            r6.close()     // Catch: IOException -> 0x007f
        L_0x007e:
            throw r5     // Catch: IOException -> 0x007f
        L_0x007f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.mo35605a(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$c[], int):android.graphics.Typeface");
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* renamed from: a */
    public Typeface mo35604a(Context context, FontResourcesParserCompat.C0400b bVar, Resources resources, int i) {
        FontResourcesParserCompat.C0401c[] a;
        Object b = m35625b();
        for (FontResourcesParserCompat.C0401c cVar : bVar.m35858a()) {
            File a2 = TypefaceCompatUtil.m35590a(context);
            if (a2 == null) {
                return null;
            }
            try {
                if (!TypefaceCompatUtil.m35585a(a2, resources, cVar.m35852f())) {
                    return null;
                }
                if (!m35626a(b, a2.getPath(), cVar.m35856b(), cVar.m35855c())) {
                    return null;
                }
                a2.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                a2.delete();
            }
        }
        return m35627a(b);
    }
}
