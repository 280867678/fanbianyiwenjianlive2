package tencent.p116d1;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import tencent.p583s1.outline;

/* renamed from: tencent.d1.a */
/* loaded from: classes.dex */
public final class MultiDex {

    /* renamed from: a */
    public static final Set<File> f7146a = new HashSet();

    /* renamed from: b */
    public static final boolean f7147b;

    static {
        String property = System.getProperty("java.vm.version");
        boolean z = false;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ".");
            String str = null;
            String nextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreTokens()) {
                str = stringTokenizer.nextToken();
            }
            if (!(nextToken == null || str == null)) {
                try {
                    int parseInt = Integer.parseInt(nextToken);
                    int parseInt2 = Integer.parseInt(str);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder V = outline.m3644V("VM with version ", property);
        V.append(z ? " has multidex support" : " does not have multidex support");
        Log.i("MultiDex", V.toString());
        f7147b = z;
    }

    /* renamed from: a */
    public static void m9302a(Object obj, String str, Object[] objArr) {
        Field d = m9299d(obj, str);
        Object[] objArr2 = (Object[]) d.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        d.set(obj, objArr3);
    }

    /* renamed from: b */
    public static void m9301b(Context context) {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            StringBuilder T = outline.m3646T("Clearing old secondary dex dir (");
            T.append(file.getPath());
            T.append(").");
            Log.i("MultiDex", T.toString());
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                StringBuilder T2 = outline.m3646T("Failed to list secondary dex dir content (");
                T2.append(file.getPath());
                T2.append(").");
                Log.w("MultiDex", T2.toString());
                return;
            }
            for (File file2 : listFiles) {
                StringBuilder T3 = outline.m3646T("Trying to delete old file ");
                T3.append(file2.getPath());
                T3.append(" of size ");
                T3.append(file2.length());
                Log.i("MultiDex", T3.toString());
                if (!file2.delete()) {
                    StringBuilder T4 = outline.m3646T("Failed to delete old file ");
                    T4.append(file2.getPath());
                    Log.w("MultiDex", T4.toString());
                } else {
                    StringBuilder T5 = outline.m3646T("Deleted old file ");
                    T5.append(file2.getPath());
                    Log.i("MultiDex", T5.toString());
                }
            }
            if (!file.delete()) {
                StringBuilder T6 = outline.m3646T("Failed to delete secondary dex dir ");
                T6.append(file.getPath());
                Log.w("MultiDex", T6.toString());
                return;
            }
            StringBuilder T7 = outline.m3646T("Deleted old secondary dex dir ");
            T7.append(file.getPath());
            Log.i("MultiDex", T7.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068 A[Catch: all -> 0x00c5, DONT_GENERATE, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x000b, B:10:0x0050, B:11:0x0054, B:14:0x0059, B:16:0x0060, B:19:0x0068, B:22:0x0076, B:23:0x007d, B:24:0x0081, B:25:0x008d, B:32:0x00b5, B:35:0x00bc, B:37:0x00be, B:27:0x009b, B:28:0x009f, B:31:0x00a6, B:38:0x00bf, B:21:0x006a), top: B:50:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x000b, B:10:0x0050, B:11:0x0054, B:14:0x0059, B:16:0x0060, B:19:0x0068, B:22:0x0076, B:23:0x007d, B:24:0x0081, B:25:0x008d, B:32:0x00b5, B:35:0x00bc, B:37:0x00be, B:27:0x009b, B:28:0x009f, B:31:0x00a6, B:38:0x00bf, B:21:0x006a), top: B:50:0x0003 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m9300c(android.content.Context r6, java.io.File r7, java.io.File r8, java.lang.String r9, java.lang.String r10, boolean r11) {
        /*
            java.util.Set<java.io.File> r0 = tencent.p116d1.MultiDex.f7146a
            monitor-enter(r0)
            boolean r1 = r0.contains(r7)     // Catch: java.lang.Throwable -> Lc5
            if (r1 == 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            return
        Lb:
            r0.add(r7)     // Catch: java.lang.Throwable -> Lc5
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r2 = "MultiDex"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc5
            r3.<init>()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r4 = "MultiDex is not guaranteed to work in SDK version "
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc5
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = ": SDK version higher than "
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            r1 = 20
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = " should be backed by "
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "runtime with built-in multidex capabilty but it's not the "
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "case here: java.vm.version=\""
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "java.vm.version"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.Throwable -> Lc5
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "\""
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> Lc5
            android.util.Log.w(r2, r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r1 = "MultiDex"
            r2 = 0
            java.lang.ClassLoader r3 = r6.getClassLoader()     // Catch: java.lang.RuntimeException -> L5f java.lang.Throwable -> Lc5
            boolean r4 = r3 instanceof dalvik.system.BaseDexClassLoader     // Catch: java.lang.Throwable -> Lc5
            if (r4 == 0) goto L59
            goto L66
        L59:
            java.lang.String r3 = "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching."
            android.util.Log.e(r1, r3)     // Catch: java.lang.Throwable -> Lc5
            goto L65
        L5f:
            r3 = move-exception
            java.lang.String r4 = "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching."
            android.util.Log.w(r1, r4, r3)     // Catch: java.lang.Throwable -> Lc5
        L65:
            r3 = r2
        L66:
            if (r3 != 0) goto L6a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            return
        L6a:
            m9301b(r6)     // Catch: java.lang.Throwable -> L6e
            goto L76
        L6e:
            r1 = move-exception
            java.lang.String r4 = "MultiDex"
            java.lang.String r5 = "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning."
            android.util.Log.w(r4, r5, r1)     // Catch: java.lang.Throwable -> Lc5
        L76:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r4 = "code_cache"
            r1.<init>(r8, r4)     // Catch: java.lang.Throwable -> Lc5
            m9297f(r1)     // Catch: java.io.IOException -> L81 java.lang.Throwable -> Lc5
            goto L8d
        L81:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lc5
            java.io.File r8 = r6.getFilesDir()     // Catch: java.lang.Throwable -> Lc5
            r1.<init>(r8, r4)     // Catch: java.lang.Throwable -> Lc5
            m9297f(r1)     // Catch: java.lang.Throwable -> Lc5
        L8d:
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> Lc5
            r8.<init>(r1, r9)     // Catch: java.lang.Throwable -> Lc5
            m9297f(r8)     // Catch: java.lang.Throwable -> Lc5
            tencent.d1.c r9 = new tencent.d1.c     // Catch: java.lang.Throwable -> Lc5
            r9.<init>(r7, r8)     // Catch: java.lang.Throwable -> Lc5
            r7 = 0
            java.util.List r7 = r9.m9295S(r6, r10, r7)     // Catch: java.lang.Throwable -> Lc0
            m9298e(r3, r8, r7)     // Catch: java.io.IOException -> La3 java.lang.Throwable -> Lc0
            goto Lb5
        La3:
            r7 = move-exception
            if (r11 == 0) goto Lbf
            java.lang.String r11 = "MultiDex"
            java.lang.String r1 = "Failed to install extracted secondary dex files, retrying with forced extraction"
            android.util.Log.w(r11, r1, r7)     // Catch: java.lang.Throwable -> Lc0
            r7 = 1
            java.util.List r6 = r9.m9295S(r6, r10, r7)     // Catch: java.lang.Throwable -> Lc0
            m9298e(r3, r8, r6)     // Catch: java.lang.Throwable -> Lc0
        Lb5:
            r9.close()     // Catch: java.io.IOException -> Lb9 java.lang.Throwable -> Lc5
            goto Lba
        Lb9:
            r2 = move-exception
        Lba:
            if (r2 != 0) goto Lbe
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            return
        Lbe:
            throw r2     // Catch: java.lang.Throwable -> Lc5
        Lbf:
            throw r7     // Catch: java.lang.Throwable -> Lc0
        Lc0:
            r6 = move-exception
            r9.close()     // Catch: java.io.IOException -> Lc4 java.lang.Throwable -> Lc5
        Lc4:
            throw r6     // Catch: java.lang.Throwable -> Lc5
        Lc5:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc5
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p116d1.MultiDex.m9300c(android.content.Context, java.io.File, java.io.File, java.lang.String, java.lang.String, boolean):void");
    }

    /* renamed from: d */
    public static Field m9299d(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        StringBuilder W = outline.m3643W("Field ", str, " not found in ");
        W.append(obj.getClass());
        throw new NoSuchFieldException(W.toString());
    }

    /* renamed from: e */
    public static void m9298e(ClassLoader classLoader, File file, List<? extends File> list) {
        IOException[] iOExceptionArr;
        if (!list.isEmpty()) {
            Object obj = m9299d(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(list);
            Class<?>[] clsArr = {ArrayList.class, File.class, ArrayList.class};
            for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("makeDexElements", clsArr);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                    }
                    m9302a(obj, "dexElements", (Object[]) declaredMethod.invoke(obj, arrayList2, file, arrayList));
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Log.w("MultiDex", "Exception in makeDexElement", (IOException) it.next());
                        }
                        Field d = m9299d(obj, "dexElementsSuppressedExceptions");
                        IOException[] iOExceptionArr2 = (IOException[]) d.get(obj);
                        if (iOExceptionArr2 == null) {
                            iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                        } else {
                            IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                            arrayList.toArray(iOExceptionArr3);
                            System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                            iOExceptionArr = iOExceptionArr3;
                        }
                        d.set(obj, iOExceptionArr);
                        IOException iOException = new IOException("I/O exception during makeDexElement");
                        iOException.initCause((Throwable) arrayList.get(0));
                        throw iOException;
                    }
                    return;
                } catch (NoSuchMethodException unused) {
                }
            }
            StringBuilder W = outline.m3643W("Method ", "makeDexElements", " with parameters ");
            W.append(Arrays.asList(clsArr));
            W.append(" not found in ");
            W.append(obj.getClass());
            throw new NoSuchMethodException(W.toString());
        }
    }

    /* renamed from: f */
    public static void m9297f(File file) {
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                StringBuilder T = outline.m3646T("Failed to create dir ");
                T.append(file.getPath());
                T.append(". Parent file is null.");
                Log.e("MultiDex", T.toString());
            } else {
                StringBuilder T2 = outline.m3646T("Failed to create dir ");
                T2.append(file.getPath());
                T2.append(". parent file is a dir ");
                T2.append(parentFile.isDirectory());
                T2.append(", a file ");
                T2.append(parentFile.isFile());
                T2.append(", exists ");
                T2.append(parentFile.exists());
                T2.append(", readable ");
                T2.append(parentFile.canRead());
                T2.append(", writable ");
                T2.append(parentFile.canWrite());
                Log.e("MultiDex", T2.toString());
            }
            StringBuilder T3 = outline.m3646T("Failed to create directory ");
            T3.append(file.getPath());
            throw new IOException(T3.toString());
        }
    }
}
