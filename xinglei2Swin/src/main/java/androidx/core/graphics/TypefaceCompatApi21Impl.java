package androidx.core.graphics;

import android.graphics.Typeface;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
    private static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    private static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    private static final String TAG = "TypefaceCompatApi21Impl";
    private static Method sAddFontWeightStyle;
    private static Method sCreateFromFamiliesWithDefault;
    private static Class<?> sFontFamily;
    private static Constructor<?> sFontFamilyCtor;
    private static boolean sHasInitBeenCalled;

    TypefaceCompatApi21Impl() {
    }

    private static void init() {
        Class cls;
        Method method;
        Method method2;
        Throwable e;
        if (!sHasInitBeenCalled) {
            sHasInitBeenCalled = true;
            Constructor constructor = null;
            try {
                cls = Class.forName(FONT_FAMILY_CLASS);
                Constructor constructor2 = cls.getConstructor(new Class[0]);
                method = cls.getMethod(ADD_FONT_WEIGHT_STYLE_METHOD, new Class[]{String.class, Integer.TYPE, Boolean.TYPE});
                Object newInstance = Array.newInstance(cls, 1);
                constructor = Typeface.class.getMethod(CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD, new Class[]{newInstance.getClass()});
                method2 = constructor;
                constructor = constructor2;
            } catch (ClassNotFoundException e2) {
                e = e2;
                Log.e(TAG, e.getClass().getName(), e);
                method2 = constructor;
                cls = method2;
                method = cls;
                sFontFamilyCtor = constructor;
                sFontFamily = cls;
                sAddFontWeightStyle = method;
                sCreateFromFamiliesWithDefault = method2;
            } catch (NoSuchMethodException e3) {
                e = e3;
                Log.e(TAG, e.getClass().getName(), e);
                method2 = constructor;
                cls = method2;
                method = cls;
                sFontFamilyCtor = constructor;
                sFontFamily = cls;
                sAddFontWeightStyle = method;
                sCreateFromFamiliesWithDefault = method2;
            }
            sFontFamilyCtor = constructor;
            sFontFamily = cls;
            sAddFontWeightStyle = method;
            sCreateFromFamiliesWithDefault = method2;
        }
    }

    private java.io.File getFile(@androidx.annotation.NonNull android.os.ParcelFileDescriptor r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = new java.lang.StringBuilder;	 Catch:{ ErrnoException -> 0x002c }
        r1.<init>();	 Catch:{ ErrnoException -> 0x002c }
        r2 = "/proc/self/fd/";	 Catch:{ ErrnoException -> 0x002c }
        r1.append(r2);	 Catch:{ ErrnoException -> 0x002c }
        r4 = r4.getFd();	 Catch:{ ErrnoException -> 0x002c }
        r1.append(r4);	 Catch:{ ErrnoException -> 0x002c }
        r4 = r1.toString();	 Catch:{ ErrnoException -> 0x002c }
        r4 = android.system.Os.readlink(r4);	 Catch:{ ErrnoException -> 0x002c }
        r1 = android.system.Os.stat(r4);	 Catch:{ ErrnoException -> 0x002c }
        r1 = r1.st_mode;	 Catch:{ ErrnoException -> 0x002c }
        r1 = android.system.OsConstants.S_ISREG(r1);	 Catch:{ ErrnoException -> 0x002c }
        if (r1 == 0) goto L_0x002c;	 Catch:{ ErrnoException -> 0x002c }
    L_0x0026:
        r1 = new java.io.File;	 Catch:{ ErrnoException -> 0x002c }
        r1.<init>(r4);	 Catch:{ ErrnoException -> 0x002c }
        return r1;
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.getFile(android.os.ParcelFileDescriptor):java.io.File");
    }

    private static Object newFamily() {
        Throwable e;
        init();
        try {
            return sFontFamilyCtor.newInstance(new Object[0]);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new RuntimeException(e);
        }
    }

    private static Typeface createFromFamiliesWithDefault(Object obj) {
        init();
        try {
            Array.set(Array.newInstance(sFontFamily, 1), 0, obj);
            return (Typeface) sCreateFromFamiliesWithDefault.invoke(null, new Object[]{r0});
        } catch (IllegalAccessException e) {
            obj = e;
            throw new RuntimeException(obj);
        } catch (InvocationTargetException e2) {
            obj = e2;
            throw new RuntimeException(obj);
        }
    }

    private static boolean addFontWeightStyle(Object obj, String str, int i, boolean z) {
        init();
        try {
            return ((Boolean) sAddFontWeightStyle.invoke(obj, new Object[]{str, Integer.valueOf(i), Boolean.valueOf(z)})).booleanValue();
        } catch (IllegalAccessException e) {
            obj = e;
            throw new RuntimeException(obj);
        } catch (InvocationTargetException e2) {
            obj = e2;
            throw new RuntimeException(obj);
        }
    }

    public android.graphics.Typeface createFromFontInfo(android.content.Context r4, android.os.CancellationSignal r5, @androidx.annotation.NonNull androidx.core.provider.FontsContractCompat.FontInfo[] r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r6.length;
        r1 = 0;
        r2 = 1;
        if (r0 >= r2) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r6 = r3.findBestInfo(r6, r7);
        r7 = r4.getContentResolver();
        r6 = r6.getUri();	 Catch:{ IOException -> 0x0063 }
        r0 = "r";	 Catch:{ IOException -> 0x0063 }
        r5 = r7.openFileDescriptor(r6, r0, r5);	 Catch:{ IOException -> 0x0063 }
        if (r5 != 0) goto L_0x0020;	 Catch:{ IOException -> 0x0063 }
    L_0x001a:
        if (r5 == 0) goto L_0x001f;	 Catch:{ IOException -> 0x0063 }
    L_0x001c:
        r5.close();	 Catch:{ IOException -> 0x0063 }
    L_0x001f:
        return r1;
    L_0x0020:
        r6 = r3.getFile(r5);	 Catch:{ all -> 0x0057 }
        if (r6 == 0) goto L_0x0037;	 Catch:{ all -> 0x0057 }
    L_0x0026:
        r7 = r6.canRead();	 Catch:{ all -> 0x0057 }
        if (r7 != 0) goto L_0x002d;	 Catch:{ all -> 0x0057 }
    L_0x002c:
        goto L_0x0037;	 Catch:{ all -> 0x0057 }
    L_0x002d:
        r4 = android.graphics.Typeface.createFromFile(r6);	 Catch:{ all -> 0x0057 }
        if (r5 == 0) goto L_0x0036;
    L_0x0033:
        r5.close();	 Catch:{ IOException -> 0x0063 }
    L_0x0036:
        return r4;
    L_0x0037:
        r6 = new java.io.FileInputStream;	 Catch:{ all -> 0x0057 }
        r7 = r5.getFileDescriptor();	 Catch:{ all -> 0x0057 }
        r6.<init>(r7);	 Catch:{ all -> 0x0057 }
        r4 = super.createFromInputStream(r4, r6);	 Catch:{ all -> 0x004d }
        r6.close();	 Catch:{ all -> 0x0057 }
        if (r5 == 0) goto L_0x004c;
    L_0x0049:
        r5.close();	 Catch:{ IOException -> 0x0063 }
    L_0x004c:
        return r4;
    L_0x004d:
        r4 = move-exception;
        r6.close();	 Catch:{ all -> 0x0052 }
        goto L_0x0056;
    L_0x0052:
        r6 = move-exception;
        r4.addSuppressed(r6);	 Catch:{ all -> 0x0057 }
    L_0x0056:
        throw r4;	 Catch:{ all -> 0x0057 }
    L_0x0057:
        r4 = move-exception;
        if (r5 == 0) goto L_0x0062;
    L_0x005a:
        r5.close();	 Catch:{ all -> 0x005e }
        goto L_0x0062;
    L_0x005e:
        r5 = move-exception;
        r4.addSuppressed(r5);	 Catch:{ IOException -> 0x0063 }
    L_0x0062:
        throw r4;	 Catch:{ IOException -> 0x0063 }
    L_0x0063:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createFromFontInfo(android.content.Context, android.os.CancellationSignal, androidx.core.provider.FontsContractCompat$FontInfo[], int):android.graphics.Typeface");
    }

    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context r8, androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry r9, android.content.res.Resources r10, int r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r11 = newFamily();
        r9 = r9.getEntries();
        r0 = r9.length;
        r1 = 0;
    L_0x000a:
        if (r1 >= r0) goto L_0x0049;
    L_0x000c:
        r2 = r9[r1];
        r3 = androidx.core.graphics.TypefaceCompatUtil.getTempFile(r8);
        r4 = 0;
        if (r3 != 0) goto L_0x0016;
    L_0x0015:
        return r4;
    L_0x0016:
        r5 = r2.getResourceId();	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        r5 = androidx.core.graphics.TypefaceCompatUtil.copyToFile(r3, r10, r5);	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        if (r5 != 0) goto L_0x0024;
    L_0x0020:
        r3.delete();
        return r4;
    L_0x0024:
        r5 = r3.getPath();	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        r6 = r2.getWeight();	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        r2 = r2.isItalic();	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        r2 = addFontWeightStyle(r11, r5, r6, r2);	 Catch:{ RuntimeException -> 0x0045, all -> 0x0040 }
        if (r2 != 0) goto L_0x003a;
    L_0x0036:
        r3.delete();
        return r4;
    L_0x003a:
        r3.delete();
        r1 = r1 + 1;
        goto L_0x000a;
    L_0x0040:
        r8 = move-exception;
        r3.delete();
        throw r8;
    L_0x0045:
        r3.delete();
        return r4;
    L_0x0049:
        r8 = createFromFamiliesWithDefault(r11);
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi21Impl.createFromFontFamilyFilesResourceEntry(android.content.Context, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry, android.content.res.Resources, int):android.graphics.Typeface");
    }
}
