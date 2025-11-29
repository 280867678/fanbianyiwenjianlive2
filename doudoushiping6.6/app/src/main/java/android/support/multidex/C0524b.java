package android.support.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

/* renamed from: android.support.multidex.b */
/* loaded from: classes3.dex */
public final class C0524b {

    /* renamed from: a */
    static final String f2327a = "MultiDex";

    /* renamed from: b */
    private static final String f2328b = "secondary-dexes";

    /* renamed from: c */
    private static final String f2329c = "code_cache";

    /* renamed from: d */
    private static final String f2330d = "secondary-dexes";

    /* renamed from: e */
    private static final int f2331e = 20;

    /* renamed from: f */
    private static final int f2332f = 4;

    /* renamed from: g */
    private static final int f2333g = 2;

    /* renamed from: h */
    private static final int f2334h = 1;

    /* renamed from: i */
    private static final String f2335i = "";

    /* renamed from: j */
    private static final Set<File> f2336j = new HashSet();

    /* renamed from: k */
    private static final boolean f2337k = m70894a(System.getProperty("java.vm.version"));

    private C0524b() {
    }

    /* renamed from: a */
    public static void m70903a(Context context) {
        Log.i(f2327a, "Installing application");
        if (f2337k) {
            Log.i(f2327a, "VM has multidex support, MultiDex support library is disabled.");
        } else if (Build.VERSION.SDK_INT >= 4) {
            try {
                ApplicationInfo b = m70893b(context);
                if (b == null) {
                    Log.i(f2327a, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                m70901a(context, new File(b.sourceDir), new File(b.dataDir), "secondary-dexes", "");
                Log.i(f2327a, "install done");
            } catch (Exception e) {
                Log.e(f2327a, "MultiDex installation failure", e);
                throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
            }
        } else {
            throw new RuntimeException("MultiDex installation failed. SDK " + Build.VERSION.SDK_INT + " is unsupported. Min SDK version is 4.");
        }
    }

    /* renamed from: a */
    public static void m70902a(Context context, Context context2) {
        Log.i(f2327a, "Installing instrumentation");
        if (f2337k) {
            Log.i(f2327a, "VM has multidex support, MultiDex support library is disabled.");
        } else if (Build.VERSION.SDK_INT >= 4) {
            try {
                ApplicationInfo b = m70893b(context);
                if (b == null) {
                    Log.i(f2327a, "No ApplicationInfo available for instrumentation, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                ApplicationInfo b2 = m70893b(context2);
                if (b2 == null) {
                    Log.i(f2327a, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                }
                String str = context.getPackageName() + ".";
                File file = new File(b2.dataDir);
                m70901a(context2, new File(b.sourceDir), file, str + "secondary-dexes", str);
                m70901a(context2, new File(b2.sourceDir), file, "secondary-dexes", "");
                Log.i(f2327a, "Installation done");
            } catch (Exception e) {
                Log.e(f2327a, "MultiDex installation failure", e);
                throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
            }
        } else {
            throw new RuntimeException("MultiDex installation failed. SDK " + Build.VERSION.SDK_INT + " is unsupported. Min SDK version is 4.");
        }
    }

    /* renamed from: a */
    private static void m70901a(Context context, File file, File file2, String str, String str2) throws IOException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
        synchronized (f2336j) {
            if (!f2336j.contains(file)) {
                f2336j.add(file);
                if (Build.VERSION.SDK_INT > 20) {
                    Log.w(f2327a, "MultiDex is not guaranteed to work in SDK version " + Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");
                }
                try {
                    ClassLoader classLoader = context.getClassLoader();
                    if (classLoader == null) {
                        Log.e(f2327a, "Context class loader is null. Must be running in test mode. Skip patching.");
                        return;
                    }
                    m70889c(context);
                    File a = m70900a(context, file2, str);
                    m70898a(classLoader, a, MultiDexExtractor.m70911a(context, file, a, str2, false));
                } catch (RuntimeException e) {
                    Log.w(f2327a, "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e);
                }
            }
        }
    }

    /* renamed from: b */
    private static ApplicationInfo m70893b(Context context) {
        try {
            return context.getApplicationInfo();
        } catch (RuntimeException e) {
            Log.w(f2327a, "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
            return null;
        }
    }

    /* renamed from: a */
    static boolean m70894a(String str) {
        boolean z = false;
        if (str != null) {
            Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
            if (matcher.matches()) {
                try {
                    int parseInt = Integer.parseInt(matcher.group(1));
                    int parseInt2 = Integer.parseInt(matcher.group(2));
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z = true;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("VM with version ");
        sb.append(str);
        sb.append(z ? " has multidex support" : " does not have multidex support");
        Log.i(f2327a, sb.toString());
        return z;
    }

    /* renamed from: a */
    private static void m70898a(ClassLoader classLoader, File file, List<? extends File> list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
        if (list.isEmpty()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            C0526b.m70883b(classLoader, list, file);
        } else if (Build.VERSION.SDK_INT >= 14) {
            C0525a.m70886b(classLoader, list, file);
        } else {
            C0527c.m70881b(classLoader, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Field m70892b(Object obj, String str) throws NoSuchFieldException {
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
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Method m70891b(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m70890b(Object obj, String str, Object[] objArr) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field b = m70892b(obj, str);
        Object[] objArr2 = (Object[]) b.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        b.set(obj, objArr3);
    }

    /* renamed from: c */
    private static void m70889c(Context context) throws Exception {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            Log.i(f2327a, "Clearing old secondary dex dir (" + file.getPath() + ").");
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                Log.w(f2327a, "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : listFiles) {
                Log.i(f2327a, "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (!file2.delete()) {
                    Log.w(f2327a, "Failed to delete old file " + file2.getPath());
                } else {
                    Log.i(f2327a, "Deleted old file " + file2.getPath());
                }
            }
            if (!file.delete()) {
                Log.w(f2327a, "Failed to delete secondary dex dir " + file.getPath());
                return;
            }
            Log.i(f2327a, "Deleted old secondary dex dir " + file.getPath());
        }
    }

    /* renamed from: a */
    private static File m70900a(Context context, File file, String str) throws IOException {
        File file2 = new File(file, f2329c);
        try {
            m70899a(file2);
        } catch (IOException unused) {
            file2 = new File(context.getFilesDir(), f2329c);
            m70899a(file2);
        }
        File file3 = new File(file2, str);
        m70899a(file3);
        return file3;
    }

    /* renamed from: a */
    private static void m70899a(File file) throws IOException {
        file.mkdir();
        if (!file.isDirectory()) {
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                Log.e(f2327a, "Failed to create dir " + file.getPath() + ". Parent file is null.");
            } else {
                Log.e(f2327a, "Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite());
            }
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.multidex.b$b */
    /* loaded from: classes3.dex */
    public static final class C0526b {
        private C0526b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m70883b(ClassLoader classLoader, List<? extends File> list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            IOException[] iOExceptionArr;
            Object obj = C0524b.m70892b(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C0524b.m70890b(obj, "dexElements", m70884a(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Log.w(C0524b.f2327a, "Exception in makeDexElement", (IOException) it2.next());
                }
                Field b = C0524b.m70892b(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) b.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                b.set(obj, iOExceptionArr);
            }
        }

        /* renamed from: a */
        private static Object[] m70884a(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            return (Object[]) C0524b.m70891b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class}).invoke(obj, arrayList, file, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.multidex.b$a */
    /* loaded from: classes3.dex */
    public static final class C0525a {
        private C0525a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m70886b(ClassLoader classLoader, List<? extends File> list, File file) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException {
            Object obj = C0524b.m70892b(classLoader, "pathList").get(classLoader);
            C0524b.m70890b(obj, "dexElements", m70887a(obj, new ArrayList(list), file));
        }

        /* renamed from: a */
        private static Object[] m70887a(Object obj, ArrayList<File> arrayList, File file) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            return (Object[]) C0524b.m70891b(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, arrayList, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.multidex.b$c */
    /* loaded from: classes3.dex */
    public static final class C0527c {
        private C0527c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m70881b(ClassLoader classLoader, List<? extends File> list) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
            int size = list.size();
            Field b = C0524b.m70892b(classLoader, "path");
            StringBuilder sb = new StringBuilder((String) b.get(classLoader));
            String[] strArr = new String[size];
            File[] fileArr = new File[size];
            ZipFile[] zipFileArr = new ZipFile[size];
            DexFile[] dexFileArr = new DexFile[size];
            ListIterator<? extends File> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                File next = listIterator.next();
                String absolutePath = next.getAbsolutePath();
                sb.append(':');
                sb.append(absolutePath);
                int previousIndex = listIterator.previousIndex();
                strArr[previousIndex] = absolutePath;
                fileArr[previousIndex] = next;
                zipFileArr[previousIndex] = new ZipFile(next);
                dexFileArr[previousIndex] = DexFile.loadDex(absolutePath, absolutePath + ShareConstants.DEX_SUFFIX, 0);
            }
            b.set(classLoader, sb.toString());
            C0524b.m70890b(classLoader, "mPaths", strArr);
            C0524b.m70890b(classLoader, "mFiles", fileArr);
            C0524b.m70890b(classLoader, "mZips", zipFileArr);
            C0524b.m70890b(classLoader, "mDexs", dexFileArr);
        }
    }
}
