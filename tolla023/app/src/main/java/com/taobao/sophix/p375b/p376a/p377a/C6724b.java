package com.taobao.sophix.p375b.p376a.p377a;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.listener.C6760a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p374a.C6707b;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p375b.p376a.AbstractC6722a;
import com.taobao.sophix.p379c.C6733b;
import com.taobao.sophix.p379c.C6734c;
import com.taobao.sophix.p384e.C6746b;
import com.taobao.sophix.p384e.C6747c;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6751f;
import com.taobao.sophix.p384e.C6752g;
import com.taobao.sophix.p384e.C6753h;
import com.taobao.sophix.p384e.C6754i;
import com.taobao.sophix.p384e.C6755j;
import com.taobao.sophix.p384e.C6758l;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* renamed from: com.taobao.sophix.b.a.a.b */
/* loaded from: classes.dex */
public class C6724b implements AbstractC6722a {

    /* renamed from: b */
    private static PatchLoadStatusListener f26416b;

    /* renamed from: c */
    private static String f26417c;

    /* renamed from: a */
    private C6734c f26418a;

    /* renamed from: com.taobao.sophix.b.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C6726a {

        /* renamed from: a */
        private static final List<Class> f26421a = m4841b();

        /* renamed from: b */
        private static List<Class> m4841b() {
            List<Class> m4852e = C6724b.m4852e();
            PatchLoadStatusListener patchLoadStatusListener = C6729b.f26434g;
            if (patchLoadStatusListener != null && !(patchLoadStatusListener instanceof C6760a)) {
                m4840b(m4852e, patchLoadStatusListener.getClass());
            }
            return m4852e;
        }

        /* renamed from: b */
        public static void m4840b(List<Class> list, Class cls) {
            if (cls == null || list.contains(cls)) {
                return;
            }
            list.add(cls);
        }
    }

    public C6724b(PatchLoadStatusListener patchLoadStatusListener, C6734c c6734c) {
        f26416b = patchLoadStatusListener;
        this.f26418a = c6734c;
    }

    /* renamed from: a */
    public static String m4866a(String str) {
        return str + ".odex";
    }

    /* renamed from: a */
    public static List<Class> m4870a() {
        return C6726a.f26421a;
    }

    /* renamed from: a */
    public static void m4867a(Class cls) {
        Method method;
        if (Build.VERSION.SDK_INT > 20) {
            C6749e.m4749a("ColdDexManager", "setClearPreVerified", "ignore in art.");
            return;
        }
        C6749e.m4744b("ColdDexManager", "setClearPreVerified", "clz", cls.getName());
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors.length == 0) {
            C6749e.m4744b("ColdDexManager", "setClearPreVerified", "don't have any constructor", cls.getName());
            Method[] declaredMethods = cls.getDeclaredMethods();
            if (declaredMethods.length == 0) {
                C6749e.m4742d("ColdDexManager", "setClearPreVerified", "don't have any method", cls.getName());
                return;
            }
            method = declaredMethods[0];
        } else {
            method = declaredConstructors[0];
        }
        SophixNative.clearPreVerified(method);
    }

    /* renamed from: a */
    private static void m4863a(List<Class> list, Class cls) {
        Class<?>[] interfaces;
        for (Class<?> cls2 : cls.getInterfaces()) {
            m4855c(list, cls2);
            m4863a(list, cls2);
        }
    }

    /* renamed from: a */
    private void m4862a(ZipFile zipFile, ZipEntry zipEntry, String str) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = zipFile.getInputStream(zipEntry);
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    C6747c.m4759a(inputStream2, fileOutputStream);
                    C6747c.m4764a(inputStream2);
                    C6747c.m4764a(fileOutputStream);
                } catch (IOException e) {
                    e = e;
                    inputStream = inputStream2;
                    try {
                        throw new C6707b(104, e);
                    } catch (Throwable th) {
                        th = th;
                        C6747c.m4764a(inputStream);
                        C6747c.m4764a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStream2;
                    C6747c.m4764a(inputStream);
                    C6747c.m4764a(fileOutputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    private boolean m4865a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
        }
        arrayList.add("--dex-file=" + str);
        arrayList.add("--oat-file=" + str2);
        arrayList.add("--instruction-set=" + m4850f());
        arrayList.add("--compiler-filter=interpret-only");
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.redirectErrorStream(true);
        try {
            int waitFor = processBuilder.start().waitFor();
            if (waitFor == 0) {
                return true;
            }
            C6749e.m4741e("ColdDexManager", "dex2oat exit un-normally: " + waitFor, new Object[0]);
            return false;
        } catch (IOException e) {
            C6749e.m4745b("ColdDexManager", "dex2oat failed to start", e, new Object[0]);
            return false;
        } catch (InterruptedException e2) {
            C6749e.m4745b("ColdDexManager", "dex2oat was interrupted: ", e2, new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    private static String[] m4864a(List<Class> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            String str = "L" + it.next().getName().replace(".", "/") + ";";
            C6749e.m4749a("ColdDexManager", "exclude " + str, new Object[0]);
            arrayList.add(str);
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    /* renamed from: b */
    public static void m4859b(Class cls) {
        C6726a.m4840b(C6726a.f26421a, cls);
    }

    /* renamed from: b */
    private static void m4858b(List<Class> list, Class cls) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Application.class);
        for (Class superclass = cls.getSuperclass(); !arrayList.contains(superclass); superclass = superclass.getSuperclass()) {
            m4855c(list, superclass);
        }
    }

    /* renamed from: b */
    public static boolean m4861b() {
        return Build.VERSION.SDK_INT >= 24 && !C6729b.f26433f;
    }

    /* renamed from: b */
    private boolean m4860b(File file) {
        String parent = file.getParent();
        if (C6746b.m4767b()) {
            if (Build.VERSION.SDK_INT < 29) {
                return m4853d(m4856c(new File(parent, m4866a(file.getName()))));
            }
            if (this.f26418a.f26441b != 3) {
                C6749e.m4743c("ColdDexManager", "android version >= 29, preload, not apply patch under enhanced.", new Object[0]);
                return false;
            }
            boolean exists = file.exists();
            C6749e.m4743c("ColdDexManager", "android version >= 29, check patch file exists: ", Boolean.valueOf(exists));
            return exists;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            if (i > 20) {
                return m4853d(m4856c(new File(parent, m4866a("sophix-merged.zip"))));
            }
            boolean m4853d = m4853d(new File(parent, m4866a("classes.dex")));
            int m4724a = C6755j.m4724a(C6729b.f26429b, "SP_BASE_DEX_COUNT", 0);
            boolean z = m4724a != 0 && m4853d;
            while (m4724a != 0 && z) {
                String parent2 = file.getParent();
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                sb.append(String.valueOf(m4724a));
                sb.append(".dex");
                z = m4853d(new File(parent2, m4866a(sb.toString()))) && z;
                m4724a--;
            }
            return z;
        }
        boolean exists2 = new File(parent, "sophix-merged.zip").exists();
        C6749e.m4743c("ColdDexManager", "android version >= 29, check zip exists: ", Boolean.valueOf(exists2));
        if (!exists2) {
            return false;
        }
        int m4724a2 = C6755j.m4724a(C6729b.f26429b, "oat_sdk_int", -1);
        C6749e.m4744b("ColdDexManager", "oat sdk int: " + m4724a2, new Object[0]);
        if (m4724a2 >= 29) {
            File m4856c = m4856c(new File(parent, m4866a("sophix-merged.zip")));
            C6749e.m4744b("ColdDexManager", "opt file exists: " + m4856c.exists(), new Object[0]);
            if (!m4856c.exists()) {
                return true;
            }
            return m4853d(m4856c);
        }
        C6755j.m4725a(C6729b.f26429b, "oat_sdk_int");
        File m4856c2 = m4856c(new File(parent, m4866a("sophix-merged.zip")));
        C6749e.m4744b("ColdDexManager", "opt file exists: " + m4856c2.exists(), new Object[0]);
        if (!m4856c2.exists() || !C6752g.m4738a(C6729b.f26429b) || m4856c2.delete()) {
            return false;
        }
        C6749e.m4741e("ColdDexManager", "hasValidOptPatches", "fail to delete illegal odex file.");
        throw new C6707b(80, "fail to delete odex file.");
    }

    /* renamed from: c */
    private File m4856c(File file) {
        if (Build.VERSION.SDK_INT >= 26) {
            String name = file.getName();
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append("oat");
            String str = File.separator;
            sb.append(str);
            sb.append(m4850f());
            sb.append(str);
            sb.append(name.substring(0, name.indexOf(".")) + ".odex");
            return new File(parentFile, sb.toString());
        }
        return file;
    }

    /* renamed from: c */
    private static void m4855c(List<Class> list, Class cls) {
        if (!list.contains(cls)) {
            list.add(cls);
        }
    }

    /* renamed from: d */
    private boolean m4853d(File file) {
        C6749e.m4744b("ColdDexManager", "isOptFileValid", "file", file.getName());
        if (!file.exists()) {
            C6749e.m4744b("ColdDexManager", "isOptFileValid", "odex not exist");
            return false;
        } else if (C6754i.m4728b(file)) {
            C6749e.m4749a("ColdDexManager", "isOptFileValid", "odex is legal");
            return true;
        } else if (!C6752g.m4738a(C6729b.f26429b)) {
            return false;
        } else {
            C6749e.m4742d("ColdDexManager", "isOptFileValid", "odex is illegal");
            if (file.delete()) {
                return false;
            }
            C6749e.m4741e("ColdDexManager", "isOptFileValid", "fail to delete illegal odex file.");
            throw new C6707b(80, "fail to delete odex file.");
        }
    }

    /* renamed from: e */
    public static List<Class> m4852e() {
        Class<?> cls = C6729b.f26429b.getClass();
        ArrayList arrayList = new ArrayList();
        m4855c(arrayList, cls);
        m4858b(arrayList, cls);
        m4863a(arrayList, cls);
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m4851e(File file) {
        C6749e.m4743c("ColdDexManager", "doOptPatch start", new Object[0]);
        if (!C6752g.m4738a(C6729b.f26429b)) {
            C6749e.m4742d("ColdDexManager", "doOptPatch", "skip in main process");
            return;
        }
        if (C6746b.m4767b()) {
            m4846i(file);
        } else {
            m4845j(file);
            if (Build.VERSION.SDK_INT > 20) {
                m4847h(file);
            } else {
                m4849f(file);
            }
        }
        C6755j.m4720b(C6729b.f26429b, "sophix_system_fingerprint", Build.FINGERPRINT);
    }

    /* renamed from: f */
    private static String m4850f() {
        if (f26417c == null) {
            try {
                f26417c = (String) C6753h.m4736a(Class.forName("dalvik.system.VMRuntime"), "getInstructionSet", String.class).invoke(null, (String) C6753h.m4737a(ApplicationInfo.class, "primaryCpuAbi").get(C6729b.f26429b.getApplicationInfo()));
            } catch (Exception e) {
                C6749e.m4745b("ColdDexManager", "fail to get primary cpu abi", e, new Object[0]);
            }
        }
        return f26417c;
    }

    /* renamed from: f */
    private void m4849f(File file) {
        C6749e.m4744b("ColdDexManager", "optProcessedBaseDexFiles start", new Object[0]);
        m4846i(new File(file.getParent(), "classes.dex"));
        for (int m4724a = C6755j.m4724a(C6729b.f26429b, "SP_BASE_DEX_COUNT", 0); m4724a != 0; m4724a--) {
            File file2 = new File(file.getParent(), "classes" + String.valueOf(m4724a) + ".dex");
            if (!m4848g(file2)) {
                throw new C6707b(105, "processBaseDexFiles fail");
            }
            m4846i(file2);
        }
    }

    /* renamed from: g */
    private boolean m4848g(File file) {
        return SophixNative.removeClassesInBase(file.getPath(), new File(file.getParent(), "classes.dex").getPath(), m4864a(m4870a()));
    }

    /* renamed from: h */
    private void m4847h(File file) {
        File createTempFile;
        ZipOutputStream zipOutputStream;
        C6749e.m4744b("ColdDexManager", "optMergedAllDexFiles start", new Object[0]);
        ZipOutputStream zipOutputStream2 = null;
        try {
            try {
                createTempFile = File.createTempFile("sophix-merged.zip", ".tmp", file.getParentFile());
                zipOutputStream = new ZipOutputStream(new FileOutputStream(createTempFile));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            zipOutputStream.putNextEntry(new ZipEntry("classes.dex"));
            File file2 = new File(file.getParent(), "classes.dex");
            FileInputStream fileInputStream = new FileInputStream(file2);
            C6747c.m4759a(fileInputStream, zipOutputStream);
            fileInputStream.close();
            file2.delete();
            String parent = file.getParent();
            File file3 = new File(parent, "classes" + String.valueOf(1) + ".dex");
            if (Build.VERSION.SDK_INT < 27 && m4861b() && !SophixNative.markKeptMethods(file3.getPath(), m4864a(m4870a()))) {
                C6749e.m4741e("ColdDexManager", "fail to mark kept methods", new Object[0]);
                throw new C6707b(106, "fail to mark kept methods");
            }
            int i = 1;
            while (file3.exists()) {
                C6749e.m4744b("ColdDexManager", "append dex file " + file3.getName() + " to jar", new Object[0]);
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                i++;
                sb.append(String.valueOf(i));
                sb.append(".dex");
                zipOutputStream.putNextEntry(new ZipEntry(sb.toString()));
                FileInputStream fileInputStream2 = new FileInputStream(file3);
                C6747c.m4759a(fileInputStream2, zipOutputStream);
                fileInputStream2.close();
                file3.delete();
                String parent2 = file.getParent();
                file3 = new File(parent2, "classes" + String.valueOf(i) + ".dex");
            }
            zipOutputStream.close();
            File file4 = new File(file.getParentFile(), "sophix-merged.zip");
            if (file4.exists()) {
                C6749e.m4744b("ColdDexManager", "mergedFile", file4.getAbsolutePath() + " exist, delete first.");
                file4.delete();
            }
            if (!createTempFile.renameTo(file4)) {
                throw new IOException("fail to rename");
            }
            m4846i(file4);
            C6747c.m4764a(zipOutputStream);
        } catch (IOException e2) {
            e = e2;
            zipOutputStream2 = zipOutputStream;
            throw new C6707b(107, e);
        } catch (Throwable th2) {
            th = th2;
            zipOutputStream2 = zipOutputStream;
            C6747c.m4764a(zipOutputStream2);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m4846i(File file) {
        String absolutePath;
        String path;
        File m4856c;
        String m4740a;
        long j;
        int i;
        C6749e.m4743c("ColdDexManager", "preloadDex start", file.getName());
        long currentTimeMillis = System.currentTimeMillis();
        File file2 = new File(m4866a(file.getPath()));
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 && i2 >= 21 && i2 < 26 && file.length() > 2000000) {
                if (!m4865a(file.getAbsolutePath(), file2.getPath())) {
                    C6749e.m4742d("ColdDexManager", "preloadDex switch to traditional odex", new Object[0]);
                    absolutePath = file.getAbsolutePath();
                    path = file2.getPath();
                }
                m4856c = m4856c(file2);
                m4740a = C6751f.m4740a(m4856c);
                j = 1000;
                while (true) {
                    if (TextUtils.isEmpty(m4740a) && m4740a.equals(C6751f.m4740a(m4856c))) {
                        break;
                    }
                    m4740a = C6751f.m4740a(m4856c);
                    try {
                        C6749e.m4744b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                        Thread.sleep(j);
                    } catch (InterruptedException unused) {
                    }
                    if (j >= 10000) {
                        j += 1000;
                    } else if (TextUtils.isEmpty(m4740a)) {
                        C6749e.m4742d("ColdDexManager", "preloadDex signature is always empty, abandon.", new Object[0]);
                        break;
                    }
                }
                C6749e.m4743c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                C6754i.m4731a(m4856c, m4740a);
                i = Build.VERSION.SDK_INT;
                if (i > 20) {
                    return;
                }
                C6755j.m4721b(C6729b.f26429b, "oat_sdk_int", i);
                return;
            }
            absolutePath = file.getAbsolutePath();
            path = file2.getPath();
            DexFile.loadDex(absolutePath, path, 0);
            m4856c = m4856c(file2);
            m4740a = C6751f.m4740a(m4856c);
            j = 1000;
            while (true) {
                if (TextUtils.isEmpty(m4740a)) {
                }
                m4740a = C6751f.m4740a(m4856c);
                C6749e.m4744b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                Thread.sleep(j);
                if (j >= 10000) {
                }
            }
            C6749e.m4743c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            C6754i.m4731a(m4856c, m4740a);
            i = Build.VERSION.SDK_INT;
            if (i > 20) {
            }
        } catch (IOException e) {
            throw new C6707b(102, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.taobao.sophix.b.a.a.b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.zip.ZipFile] */
    /* renamed from: j */
    private void m4845j(File file) {
        ZipFile zipFile;
        int i = 0;
        ?? r4 = "ColdDexManager";
        C6749e.m4744b(r4, "extractAllBaseDexFiles start", new Object[0]);
        ZipFile zipFile2 = null;
        try {
            try {
                r4 = new ZipFile(file);
                try {
                    zipFile = new ZipFile(C6729b.f26429b.getApplicationInfo().sourceDir);
                    try {
                        File parentFile = file.getParentFile();
                        ZipEntry entry = r4.getEntry("classes.dex");
                        if (entry != null) {
                            m4862a(r4, entry, parentFile + File.separator + "classes.dex");
                        }
                        C6755j.m4721b(C6729b.f26429b, "SP_BASE_DEX_COUNT", 0);
                        Enumeration<? extends ZipEntry> entries = zipFile.entries();
                        while (entries.hasMoreElements()) {
                            ZipEntry nextElement = entries.nextElement();
                            String name = nextElement.getName();
                            if (name.startsWith("classes") && name.endsWith(".dex")) {
                                if (name.equals("classes.dex")) {
                                    name = "classes1.dex";
                                }
                                m4862a(zipFile, nextElement, parentFile + File.separator + name);
                                i++;
                            }
                        }
                        C6755j.m4721b(C6729b.f26429b, "SP_BASE_DEX_COUNT", i);
                        C6747c.m4758a((ZipFile) r4);
                        C6747c.m4758a(zipFile);
                    } catch (Throwable th) {
                        th = th;
                        zipFile2 = r4;
                        C6747c.m4758a(zipFile2);
                        C6747c.m4758a(zipFile);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    throw new C6707b(103, e);
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile = null;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            zipFile = null;
            C6747c.m4758a(zipFile2);
            C6747c.m4758a(zipFile);
            throw th;
        }
    }

    /* renamed from: k */
    private void m4844k(File file) {
        C6749e.m4743c("ColdDexManager", "doApplyPatch", new Object[0]);
        C6723a c6723a = new C6723a(getClass().getClassLoader());
        if (C6746b.m4767b()) {
            c6723a.m4875a(file);
        } else if (Build.VERSION.SDK_INT >= 21) {
            c6723a.m4875a(new File(file.getParentFile(), "sophix-merged.zip"));
        } else {
            int m4724a = C6755j.m4724a(C6729b.f26429b, "SP_BASE_DEX_COUNT", 0);
            File file2 = new File(file.getParent(), "classes.dex");
            int i = 0;
            while (i <= m4724a) {
                if (!file2.exists()) {
                    C6749e.m4741e("ColdDexManager", "doApplyPatch", "file not exist", file2.getName());
                    throw new C6707b(79, "file not exist:" + file2.getName());
                }
                c6723a.m4875a(file2);
                i++;
                String parent = file.getParent();
                file2 = new File(parent, "classes" + String.valueOf(i) + ".dex");
            }
        }
    }

    @Override // com.taobao.sophix.p375b.p376a.AbstractC6722a
    /* renamed from: a */
    public boolean mo4837a(final File file) {
        if (!m4860b(file)) {
            C6758l.m4714a(new Runnable() { // from class: com.taobao.sophix.b.a.a.b.1
                {
                    C6724b.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles;
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        C6724b.this.m4851e(file);
                        long j = 0;
                        for (File file2 : file.getParentFile().listFiles()) {
                            if (file2.getName().endsWith(".dex") || file2.getName().equals("sophix-merged.zip")) {
                                j += file2.length();
                            }
                        }
                        C6724b.this.f26418a.m4815a();
                        C6724b.this.f26418a.f26446g = j;
                        C6724b.this.f26418a.f26444e = System.currentTimeMillis() - currentTimeMillis;
                        C6724b.this.f26418a.f26442c = "181";
                        C6733b.m4816a(C6724b.this.f26418a);
                        C6724b.f26416b.onLoad(0, 100, "preload success", C6724b.this.f26418a.f26443d);
                        C6724b.f26416b.onLoad(0, 12, "relaunch app", C6724b.this.f26418a.f26443d);
                    } catch (C6707b e) {
                        C6724b.this.f26418a.m4815a();
                        C6724b.this.f26418a.f26442c = "182";
                        C6724b.this.f26418a.f26448i = e.m4928a();
                        C6733b.m4816a(C6724b.this.f26418a);
                        C6749e.m4745b("ColdDexManager", "patch", e, "code", Integer.valueOf(e.m4928a()), "msg", e.getMessage());
                        C6724b.f26416b.onLoad(0, e.m4928a(), e.getMessage(), C6724b.this.f26418a.f26443d);
                    } catch (Throwable th) {
                        C6724b.this.f26418a.m4815a();
                        C6724b.this.f26418a.f26442c = "182";
                        C6724b.this.f26418a.f26448i = 101;
                        C6733b.m4816a(C6724b.this.f26418a);
                        C6749e.m4745b("ColdDexManager", "patch", th, new Object[0]);
                        C6724b.f26416b.onLoad(0, 101, th.getMessage(), C6724b.this.f26418a.f26443d);
                    }
                }
            });
            return false;
        }
        this.f26418a.m4815a();
        C6734c c6734c = this.f26418a;
        c6734c.f26442c = "181";
        C6733b.m4816a(c6734c);
        m4844k(file);
        return true;
    }
}
