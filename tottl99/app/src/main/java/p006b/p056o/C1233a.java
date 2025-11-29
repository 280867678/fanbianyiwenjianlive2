package p006b.p056o;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.ZipFile;

/* renamed from: b.o.a */
/* loaded from: classes.dex */
public final class C1233a {

    /* renamed from: a */
    private static final Set<File> f6089a = new HashSet();

    /* renamed from: b */
    private static final boolean f6090b = m6796n(System.getProperty("java.vm.version"));

    /* renamed from: b.o.a$a */
    /* loaded from: classes.dex */
    public static final class C1234a {

        /* renamed from: a */
        private static final int f6091a = 4;

        /* renamed from: b */
        private final AbstractC1235a f6092b;

        /* renamed from: b.o.a$a$a */
        /* loaded from: classes.dex */
        public interface AbstractC1235a {
            /* renamed from: a */
            Object mo6362a(File file, DexFile dexFile);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b.o.a$a$b */
        /* loaded from: classes.dex */
        public static class C1236b implements AbstractC1235a {

            /* renamed from: a */
            private final Constructor<?> f6093a;

            C1236b(Class<?> cls) {
                Constructor<?> constructor = cls.getConstructor(File.class, ZipFile.class, DexFile.class);
                this.f6093a = constructor;
                constructor.setAccessible(true);
            }

            @Override // p006b.p056o.C1233a.C1234a.AbstractC1235a
            /* renamed from: a */
            public Object mo6362a(File file, DexFile dexFile) {
                return this.f6093a.newInstance(file, new ZipFile(file), dexFile);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b.o.a$a$c */
        /* loaded from: classes.dex */
        public static class C1237c implements AbstractC1235a {

            /* renamed from: a */
            private final Constructor<?> f6094a;

            C1237c(Class<?> cls) {
                Constructor<?> constructor = cls.getConstructor(File.class, File.class, DexFile.class);
                this.f6094a = constructor;
                constructor.setAccessible(true);
            }

            @Override // p006b.p056o.C1233a.C1234a.AbstractC1235a
            /* renamed from: a */
            public Object mo6362a(File file, DexFile dexFile) {
                return this.f6094a.newInstance(file, file, dexFile);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b.o.a$a$d */
        /* loaded from: classes.dex */
        public static class C1238d implements AbstractC1235a {

            /* renamed from: a */
            private final Constructor<?> f6095a;

            C1238d(Class<?> cls) {
                Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                this.f6095a = constructor;
                constructor.setAccessible(true);
            }

            @Override // p006b.p056o.C1233a.C1234a.AbstractC1235a
            /* renamed from: a */
            public Object mo6362a(File file, DexFile dexFile) {
                return this.f6095a.newInstance(file, Boolean.FALSE, file, dexFile);
            }
        }

        private C1234a() {
            AbstractC1235a c1238d;
            Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
            try {
                try {
                    c1238d = new C1236b(cls);
                } catch (NoSuchMethodException unused) {
                    c1238d = new C1237c(cls);
                }
            } catch (NoSuchMethodException unused2) {
                c1238d = new C1238d(cls);
            }
            this.f6092b = c1238d;
        }

        /* renamed from: a */
        static void m6798a(ClassLoader classLoader, List<? extends File> list) {
            Object obj = C1233a.m6789g(classLoader, "pathList").get(classLoader);
            Object[] m6799b = new C1234a().m6799b(list);
            try {
                C1233a.m6788f(obj, "dexElements", m6799b);
            } catch (NoSuchFieldException e) {
                Log.w("MultiDex", "Failed find field 'dexElements' attempting 'pathElements'", e);
                C1233a.m6788f(obj, "pathElements", m6799b);
            }
        }

        /* renamed from: b */
        private Object[] m6799b(List<? extends File> list) {
            int size = list.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                File file = list.get(i);
                objArr[i] = this.f6092b.mo6362a(file, DexFile.loadDex(file.getPath(), m6800c(file), 0));
            }
            return objArr;
        }

        /* renamed from: c */
        private static String m6800c(File file) {
            File parentFile = file.getParentFile();
            String name = file.getName();
            return new File(parentFile, name.substring(0, name.length() - f6091a) + ".dex").getPath();
        }
    }

    /* renamed from: b.o.a$b */
    /* loaded from: classes.dex */
    public static final class C1239b {
        /* renamed from: a */
        static void m6805a(ClassLoader classLoader, List<? extends File> list, File file) {
            IOException[] iOExceptionArr;
            Object obj = C1233a.m6789g(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C1233a.m6788f(obj, "dexElements", m6806b(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Log.w("MultiDex", "Exception in makeDexElement", (IOException) it.next());
                }
                Field m6789g = C1233a.m6789g(obj, "dexElementsSuppressedExceptions");
                IOException[] iOExceptionArr2 = (IOException[]) m6789g.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (IOException[]) arrayList.toArray(new IOException[arrayList.size()]);
                } else {
                    IOException[] iOExceptionArr3 = new IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                m6789g.set(obj, iOExceptionArr);
                IOException iOException = new IOException("I/O exception during makeDexElement");
                iOException.initCause((Throwable) arrayList.get(0));
                throw iOException;
            }
        }

        /* renamed from: b */
        private static Object[] m6806b(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) {
            return (Object[]) C1233a.m6790h(obj, "makeDexElements", ArrayList.class, File.class, ArrayList.class).invoke(obj, arrayList, file, arrayList2);
        }
    }

    /* renamed from: b.o.a$c */
    /* loaded from: classes.dex */
    public static final class C1240c {
        /* renamed from: a */
        static void m6807a(ClassLoader classLoader, List<? extends File> list) {
            int size = list.size();
            Field m6789g = C1233a.m6789g(classLoader, "path");
            StringBuilder sb = new StringBuilder((String) m6789g.get(classLoader));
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
                dexFileArr[previousIndex] = DexFile.loadDex(absolutePath, absolutePath + ".dex", 0);
            }
            m6789g.set(classLoader, sb.toString());
            C1233a.m6788f(classLoader, "mPaths", strArr);
            C1233a.m6788f(classLoader, "mFiles", fileArr);
            C1233a.m6788f(classLoader, "mZips", zipFileArr);
            C1233a.m6788f(classLoader, "mDexs", dexFileArr);
        }
    }

    /* renamed from: d */
    private static void m6786d(Context context) {
        File file = new File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            Log.i("MultiDex", "Clearing old secondary dex dir (" + file.getPath() + ").");
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                Log.w("MultiDex", "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (File file2 : listFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (!file2.delete()) {
                    Log.w("MultiDex", "Failed to delete old file " + file2.getPath());
                } else {
                    Log.i("MultiDex", "Deleted old file " + file2.getPath());
                }
            }
            if (!file.delete()) {
                Log.w("MultiDex", "Failed to delete secondary dex dir " + file.getPath());
                return;
            }
            Log.i("MultiDex", "Deleted old secondary dex dir " + file.getPath());
        }
    }

    /* renamed from: e */
    private static void m6787e(Context context, File file, File file2, String str, String str2, boolean z) {
        Set<File> set = f6089a;
        synchronized (set) {
            if (set.contains(file)) {
                return;
            }
            set.add(file);
            int i = Build.VERSION.SDK_INT;
            if (i > 20) {
                Log.w("MultiDex", "MultiDex is not guaranteed to work in SDK version " + i + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");
            }
            ClassLoader m6792j = m6792j(context);
            if (m6792j == null) {
                return;
            }
            m6786d(context);
            File m6793k = m6793k(context, file2, str);
            C1241b c1241b = new C1241b(file, m6793k);
            IOException e = null;
            try {
                m6795m(m6792j, m6793k, c1241b.mo6363F(context, str2, false));
            } catch (IOException e2) {
                if (!z) {
                    throw e2;
                }
                Log.w("MultiDex", "Failed to install extracted secondary dex files, retrying with forced extraction", e2);
                m6795m(m6792j, m6793k, c1241b.mo6363F(context, str2, true));
            }
            try {
                c1241b.close();
            } catch (IOException e3) {
                e = e3;
            }
            if (e != null) {
                throw e;
            }
        }
    }

    /* renamed from: f */
    public static void m6788f(Object obj, String str, Object[] objArr) {
        Field m6789g = m6789g(obj, str);
        Object[] objArr2 = (Object[]) m6789g.get(obj);
        Object[] objArr3 = (Object[]) Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        m6789g.set(obj, objArr3);
    }

    /* renamed from: g */
    public static Field m6789g(Object obj, String str) {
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

    /* renamed from: h */
    public static Method m6790h(Object obj, String str, Class<?>... clsArr) {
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

    /* renamed from: i */
    private static ApplicationInfo m6791i(Context context) {
        try {
            return context.getApplicationInfo();
        } catch (RuntimeException e) {
            Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
            return null;
        }
    }

    /* renamed from: j */
    private static ClassLoader m6792j(Context context) {
        try {
            ClassLoader classLoader = context.getClassLoader();
            if (Build.VERSION.SDK_INT >= 14) {
                if (classLoader instanceof BaseDexClassLoader) {
                    return classLoader;
                }
            } else if ((classLoader instanceof DexClassLoader) || (classLoader instanceof PathClassLoader)) {
                return classLoader;
            }
            Log.e("MultiDex", "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
            return null;
        } catch (RuntimeException e) {
            Log.w("MultiDex", "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e);
            return null;
        }
    }

    /* renamed from: k */
    private static File m6793k(Context context, File file, String str) {
        File file2 = new File(file, "code_cache");
        try {
            m6797o(file2);
        } catch (IOException unused) {
            file2 = new File(context.getFilesDir(), "code_cache");
            m6797o(file2);
        }
        File file3 = new File(file2, str);
        m6797o(file3);
        return file3;
    }

    /* renamed from: l */
    public static void m6794l(Context context) {
        String str;
        Log.i("MultiDex", "Installing application");
        if (f6090b) {
            str = "VM has multidex support, MultiDex support library is disabled.";
        } else {
            int i = Build.VERSION.SDK_INT;
            if (i < 4) {
                throw new RuntimeException("MultiDex installation failed. SDK " + i + " is unsupported. Min SDK version is 4.");
            }
            try {
                ApplicationInfo m6791i = m6791i(context);
                if (m6791i == null) {
                    Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                    return;
                } else {
                    m6787e(context, new File(m6791i.sourceDir), new File(m6791i.dataDir), "secondary-dexes", "", true);
                    str = "install done";
                }
            } catch (Exception e) {
                Log.e("MultiDex", "MultiDex installation failure", e);
                throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
            }
        }
        Log.i("MultiDex", str);
    }

    /* renamed from: m */
    private static void m6795m(ClassLoader classLoader, File file, List<? extends File> list) {
        if (!list.isEmpty()) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 19) {
                C1239b.m6805a(classLoader, list, file);
            } else if (i >= 14) {
                C1234a.m6798a(classLoader, list);
            } else {
                C1240c.m6807a(classLoader, list);
            }
        }
    }

    /* renamed from: n */
    static boolean m6796n(String str) {
        boolean z = false;
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
            String str2 = null;
            String nextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreTokens()) {
                str2 = stringTokenizer.nextToken();
            }
            if (nextToken != null && str2 != null) {
                try {
                    int parseInt = Integer.parseInt(nextToken);
                    int parseInt2 = Integer.parseInt(str2);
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
        Log.i("MultiDex", sb.toString());
        return z;
    }

    /* renamed from: o */
    private static void m6797o(File file) {
        File parentFile;
        String str;
        file.mkdir();
        if (!file.isDirectory()) {
            if (file.getParentFile() == null) {
                str = "Failed to create dir " + file.getPath() + ". Parent file is null.";
            } else {
                str = "Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite();
            }
            Log.e("MultiDex", str);
            throw new IOException("Failed to create directory " + file.getPath());
        }
    }
}
