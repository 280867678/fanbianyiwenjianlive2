package com.taobao.sophix.p370b.p371a.p372a;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.listener.C6418a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p370b.p371a.AbstractC6380a;
import com.taobao.sophix.p374c.C6391b;
import com.taobao.sophix.p374c.C6392c;
import com.taobao.sophix.p379e.C6404b;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6409f;
import com.taobao.sophix.p379e.C6410g;
import com.taobao.sophix.p379e.C6411h;
import com.taobao.sophix.p379e.C6412i;
import com.taobao.sophix.p379e.C6413j;
import com.taobao.sophix.p379e.C6416l;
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
public class C6382b implements AbstractC6380a {

    /* renamed from: b */
    private static PatchLoadStatusListener f25658b;

    /* renamed from: c */
    private static String f25659c;

    /* renamed from: a */
    private C6392c f25660a;

    /* renamed from: com.taobao.sophix.b.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C6384a {

        /* renamed from: a */
        private static final List<Class> f25663a = m4712b();

        /* renamed from: b */
        private static List<Class> m4712b() {
            List<Class> m4723e = C6382b.m4723e();
            PatchLoadStatusListener patchLoadStatusListener = C6387b.f25676g;
            if (patchLoadStatusListener != null && !(patchLoadStatusListener instanceof C6418a)) {
                m4711b(m4723e, patchLoadStatusListener.getClass());
            }
            return m4723e;
        }

        /* renamed from: b */
        public static void m4711b(List<Class> list, Class cls) {
            if (cls == null || list.contains(cls)) {
                return;
            }
            list.add(cls);
        }
    }

    public C6382b(PatchLoadStatusListener patchLoadStatusListener, C6392c c6392c) {
        f25658b = patchLoadStatusListener;
        this.f25660a = c6392c;
    }

    /* renamed from: a */
    public static String m4737a(String str) {
        return str + ".odex";
    }

    /* renamed from: a */
    public static List<Class> m4741a() {
        return C6384a.f25663a;
    }

    /* renamed from: a */
    public static void m4738a(Class cls) {
        Method method;
        if (Build.VERSION.SDK_INT > 20) {
            C6407e.m4620a("ColdDexManager", "setClearPreVerified", "ignore in art.");
            return;
        }
        C6407e.m4615b("ColdDexManager", "setClearPreVerified", "clz", cls.getName());
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors.length == 0) {
            C6407e.m4615b("ColdDexManager", "setClearPreVerified", "don't have any constructor", cls.getName());
            Method[] declaredMethods = cls.getDeclaredMethods();
            if (declaredMethods.length == 0) {
                C6407e.m4613d("ColdDexManager", "setClearPreVerified", "don't have any method", cls.getName());
                return;
            }
            method = declaredMethods[0];
        } else {
            method = declaredConstructors[0];
        }
        SophixNative.clearPreVerified(method);
    }

    /* renamed from: a */
    private static void m4734a(List<Class> list, Class cls) {
        Class<?>[] interfaces;
        for (Class<?> cls2 : cls.getInterfaces()) {
            m4726c(list, cls2);
            m4734a(list, cls2);
        }
    }

    /* renamed from: a */
    private void m4733a(ZipFile zipFile, ZipEntry zipEntry, String str) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = zipFile.getInputStream(zipEntry);
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    C6405c.m4630a(inputStream2, fileOutputStream);
                    C6405c.m4635a(inputStream2);
                    C6405c.m4635a(fileOutputStream);
                } catch (IOException e) {
                    e = e;
                    inputStream = inputStream2;
                    try {
                        throw new C6365b(104, e);
                    } catch (Throwable th) {
                        th = th;
                        C6405c.m4635a(inputStream);
                        C6405c.m4635a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStream2;
                    C6405c.m4635a(inputStream);
                    C6405c.m4635a(fileOutputStream);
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
    private boolean m4736a(String str, String str2) {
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
        arrayList.add("--instruction-set=" + m4721f());
        arrayList.add("--compiler-filter=interpret-only");
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.redirectErrorStream(true);
        try {
            int waitFor = processBuilder.start().waitFor();
            if (waitFor == 0) {
                return true;
            }
            C6407e.m4612e("ColdDexManager", "dex2oat exit un-normally: " + waitFor, new Object[0]);
            return false;
        } catch (IOException e) {
            C6407e.m4616b("ColdDexManager", "dex2oat failed to start", e, new Object[0]);
            return false;
        } catch (InterruptedException e2) {
            C6407e.m4616b("ColdDexManager", "dex2oat was interrupted: ", e2, new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    private static String[] m4735a(List<Class> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            String str = "L" + it.next().getName().replace(".", "/") + ";";
            C6407e.m4620a("ColdDexManager", "exclude " + str, new Object[0]);
            arrayList.add(str);
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    /* renamed from: b */
    public static void m4730b(Class cls) {
        C6384a.m4711b(C6384a.f25663a, cls);
    }

    /* renamed from: b */
    private static void m4729b(List<Class> list, Class cls) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Application.class);
        for (Class superclass = cls.getSuperclass(); !arrayList.contains(superclass); superclass = superclass.getSuperclass()) {
            m4726c(list, superclass);
        }
    }

    /* renamed from: b */
    public static boolean m4732b() {
        return Build.VERSION.SDK_INT >= 24 && !C6387b.f25675f;
    }

    /* renamed from: b */
    private boolean m4731b(File file) {
        String parent = file.getParent();
        if (C6404b.m4638b()) {
            if (Build.VERSION.SDK_INT < 29) {
                return m4724d(m4727c(new File(parent, m4737a(file.getName()))));
            }
            if (this.f25660a.f25683b != 3) {
                C6407e.m4614c("ColdDexManager", "android version >= 29, preload, not apply patch under enhanced.", new Object[0]);
                return false;
            }
            boolean exists = file.exists();
            C6407e.m4614c("ColdDexManager", "android version >= 29, check patch file exists: ", Boolean.valueOf(exists));
            return exists;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            if (i > 20) {
                return m4724d(m4727c(new File(parent, m4737a("sophix-merged.zip"))));
            }
            boolean m4724d = m4724d(new File(parent, m4737a("classes.dex")));
            int m4595a = C6413j.m4595a(C6387b.f25671b, "SP_BASE_DEX_COUNT", 0);
            boolean z = m4595a != 0 && m4724d;
            while (m4595a != 0 && z) {
                String parent2 = file.getParent();
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                sb.append(String.valueOf(m4595a));
                sb.append(".dex");
                z = m4724d(new File(parent2, m4737a(sb.toString()))) && z;
                m4595a--;
            }
            return z;
        }
        boolean exists2 = new File(parent, "sophix-merged.zip").exists();
        C6407e.m4614c("ColdDexManager", "android version >= 29, check zip exists: ", Boolean.valueOf(exists2));
        if (!exists2) {
            return false;
        }
        int m4595a2 = C6413j.m4595a(C6387b.f25671b, "oat_sdk_int", -1);
        C6407e.m4615b("ColdDexManager", "oat sdk int: " + m4595a2, new Object[0]);
        if (m4595a2 >= 29) {
            File m4727c = m4727c(new File(parent, m4737a("sophix-merged.zip")));
            C6407e.m4615b("ColdDexManager", "opt file exists: " + m4727c.exists(), new Object[0]);
            if (!m4727c.exists()) {
                return true;
            }
            return m4724d(m4727c);
        }
        C6413j.m4596a(C6387b.f25671b, "oat_sdk_int");
        File m4727c2 = m4727c(new File(parent, m4737a("sophix-merged.zip")));
        C6407e.m4615b("ColdDexManager", "opt file exists: " + m4727c2.exists(), new Object[0]);
        if (!m4727c2.exists() || !C6410g.m4609a(C6387b.f25671b) || m4727c2.delete()) {
            return false;
        }
        C6407e.m4612e("ColdDexManager", "hasValidOptPatches", "fail to delete illegal odex file.");
        throw new C6365b(80, "fail to delete odex file.");
    }

    /* renamed from: c */
    private File m4727c(File file) {
        if (Build.VERSION.SDK_INT >= 26) {
            String name = file.getName();
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append("oat");
            String str = File.separator;
            sb.append(str);
            sb.append(m4721f());
            sb.append(str);
            sb.append(name.substring(0, name.indexOf(".")) + ".odex");
            return new File(parentFile, sb.toString());
        }
        return file;
    }

    /* renamed from: c */
    private static void m4726c(List<Class> list, Class cls) {
        if (!list.contains(cls)) {
            list.add(cls);
        }
    }

    /* renamed from: d */
    private boolean m4724d(File file) {
        C6407e.m4615b("ColdDexManager", "isOptFileValid", "file", file.getName());
        if (!file.exists()) {
            C6407e.m4615b("ColdDexManager", "isOptFileValid", "odex not exist");
            return false;
        } else if (C6412i.m4599b(file)) {
            C6407e.m4620a("ColdDexManager", "isOptFileValid", "odex is legal");
            return true;
        } else if (!C6410g.m4609a(C6387b.f25671b)) {
            return false;
        } else {
            C6407e.m4613d("ColdDexManager", "isOptFileValid", "odex is illegal");
            if (file.delete()) {
                return false;
            }
            C6407e.m4612e("ColdDexManager", "isOptFileValid", "fail to delete illegal odex file.");
            throw new C6365b(80, "fail to delete odex file.");
        }
    }

    /* renamed from: e */
    public static List<Class> m4723e() {
        Class<?> cls = C6387b.f25671b.getClass();
        ArrayList arrayList = new ArrayList();
        m4726c(arrayList, cls);
        m4729b(arrayList, cls);
        m4734a(arrayList, cls);
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m4722e(File file) {
        C6407e.m4614c("ColdDexManager", "doOptPatch start", new Object[0]);
        if (!C6410g.m4609a(C6387b.f25671b)) {
            C6407e.m4613d("ColdDexManager", "doOptPatch", "skip in main process");
            return;
        }
        if (C6404b.m4638b()) {
            m4717i(file);
        } else {
            m4716j(file);
            if (Build.VERSION.SDK_INT > 20) {
                m4718h(file);
            } else {
                m4720f(file);
            }
        }
        C6413j.m4591b(C6387b.f25671b, "sophix_system_fingerprint", Build.FINGERPRINT);
    }

    /* renamed from: f */
    private static String m4721f() {
        if (f25659c == null) {
            try {
                f25659c = (String) C6411h.m4607a(Class.forName("dalvik.system.VMRuntime"), "getInstructionSet", String.class).invoke(null, (String) C6411h.m4608a(ApplicationInfo.class, "primaryCpuAbi").get(C6387b.f25671b.getApplicationInfo()));
            } catch (Exception e) {
                C6407e.m4616b("ColdDexManager", "fail to get primary cpu abi", e, new Object[0]);
            }
        }
        return f25659c;
    }

    /* renamed from: f */
    private void m4720f(File file) {
        C6407e.m4615b("ColdDexManager", "optProcessedBaseDexFiles start", new Object[0]);
        m4717i(new File(file.getParent(), "classes.dex"));
        for (int m4595a = C6413j.m4595a(C6387b.f25671b, "SP_BASE_DEX_COUNT", 0); m4595a != 0; m4595a--) {
            File file2 = new File(file.getParent(), "classes" + String.valueOf(m4595a) + ".dex");
            if (!m4719g(file2)) {
                throw new C6365b(105, "processBaseDexFiles fail");
            }
            m4717i(file2);
        }
    }

    /* renamed from: g */
    private boolean m4719g(File file) {
        return SophixNative.removeClassesInBase(file.getPath(), new File(file.getParent(), "classes.dex").getPath(), m4735a(m4741a()));
    }

    /* renamed from: h */
    private void m4718h(File file) {
        File createTempFile;
        ZipOutputStream zipOutputStream;
        C6407e.m4615b("ColdDexManager", "optMergedAllDexFiles start", new Object[0]);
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
            C6405c.m4630a(fileInputStream, zipOutputStream);
            fileInputStream.close();
            file2.delete();
            String parent = file.getParent();
            File file3 = new File(parent, "classes" + String.valueOf(1) + ".dex");
            if (Build.VERSION.SDK_INT < 27 && m4732b() && !SophixNative.markKeptMethods(file3.getPath(), m4735a(m4741a()))) {
                C6407e.m4612e("ColdDexManager", "fail to mark kept methods", new Object[0]);
                throw new C6365b(106, "fail to mark kept methods");
            }
            int i = 1;
            while (file3.exists()) {
                C6407e.m4615b("ColdDexManager", "append dex file " + file3.getName() + " to jar", new Object[0]);
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                i++;
                sb.append(String.valueOf(i));
                sb.append(".dex");
                zipOutputStream.putNextEntry(new ZipEntry(sb.toString()));
                FileInputStream fileInputStream2 = new FileInputStream(file3);
                C6405c.m4630a(fileInputStream2, zipOutputStream);
                fileInputStream2.close();
                file3.delete();
                String parent2 = file.getParent();
                file3 = new File(parent2, "classes" + String.valueOf(i) + ".dex");
            }
            zipOutputStream.close();
            File file4 = new File(file.getParentFile(), "sophix-merged.zip");
            if (file4.exists()) {
                C6407e.m4615b("ColdDexManager", "mergedFile", file4.getAbsolutePath() + " exist, delete first.");
                file4.delete();
            }
            if (!createTempFile.renameTo(file4)) {
                throw new IOException("fail to rename");
            }
            m4717i(file4);
            C6405c.m4635a(zipOutputStream);
        } catch (IOException e2) {
            e = e2;
            zipOutputStream2 = zipOutputStream;
            throw new C6365b(107, e);
        } catch (Throwable th2) {
            th = th2;
            zipOutputStream2 = zipOutputStream;
            C6405c.m4635a(zipOutputStream2);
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
    private void m4717i(File file) {
        String absolutePath;
        String path;
        File m4727c;
        String m4611a;
        long j;
        int i;
        C6407e.m4614c("ColdDexManager", "preloadDex start", file.getName());
        long currentTimeMillis = System.currentTimeMillis();
        File file2 = new File(m4737a(file.getPath()));
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 && i2 >= 21 && i2 < 26 && file.length() > 2000000) {
                if (!m4736a(file.getAbsolutePath(), file2.getPath())) {
                    C6407e.m4613d("ColdDexManager", "preloadDex switch to traditional odex", new Object[0]);
                    absolutePath = file.getAbsolutePath();
                    path = file2.getPath();
                }
                m4727c = m4727c(file2);
                m4611a = C6409f.m4611a(m4727c);
                j = 1000;
                while (true) {
                    if (TextUtils.isEmpty(m4611a) && m4611a.equals(C6409f.m4611a(m4727c))) {
                        break;
                    }
                    m4611a = C6409f.m4611a(m4727c);
                    try {
                        C6407e.m4615b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                        Thread.sleep(j);
                    } catch (InterruptedException unused) {
                    }
                    if (j >= 10000) {
                        j += 1000;
                    } else if (TextUtils.isEmpty(m4611a)) {
                        C6407e.m4613d("ColdDexManager", "preloadDex signature is always empty, abandon.", new Object[0]);
                        break;
                    }
                }
                C6407e.m4614c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                C6412i.m4602a(m4727c, m4611a);
                i = Build.VERSION.SDK_INT;
                if (i > 20) {
                    return;
                }
                C6413j.m4592b(C6387b.f25671b, "oat_sdk_int", i);
                return;
            }
            absolutePath = file.getAbsolutePath();
            path = file2.getPath();
            DexFile.loadDex(absolutePath, path, 0);
            m4727c = m4727c(file2);
            m4611a = C6409f.m4611a(m4727c);
            j = 1000;
            while (true) {
                if (TextUtils.isEmpty(m4611a)) {
                }
                m4611a = C6409f.m4611a(m4727c);
                C6407e.m4615b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                Thread.sleep(j);
                if (j >= 10000) {
                }
            }
            C6407e.m4614c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            C6412i.m4602a(m4727c, m4611a);
            i = Build.VERSION.SDK_INT;
            if (i > 20) {
            }
        } catch (IOException e) {
            throw new C6365b(102, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.taobao.sophix.b.a.a.b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.zip.ZipFile] */
    /* renamed from: j */
    private void m4716j(File file) {
        ZipFile zipFile;
        int i = 0;
        ?? r4 = "ColdDexManager";
        C6407e.m4615b(r4, "extractAllBaseDexFiles start", new Object[0]);
        ZipFile zipFile2 = null;
        try {
            try {
                r4 = new ZipFile(file);
                try {
                    zipFile = new ZipFile(C6387b.f25671b.getApplicationInfo().sourceDir);
                    try {
                        File parentFile = file.getParentFile();
                        ZipEntry entry = r4.getEntry("classes.dex");
                        if (entry != null) {
                            m4733a(r4, entry, parentFile + File.separator + "classes.dex");
                        }
                        C6413j.m4592b(C6387b.f25671b, "SP_BASE_DEX_COUNT", 0);
                        Enumeration<? extends ZipEntry> entries = zipFile.entries();
                        while (entries.hasMoreElements()) {
                            ZipEntry nextElement = entries.nextElement();
                            String name = nextElement.getName();
                            if (name.startsWith("classes") && name.endsWith(".dex")) {
                                if (name.equals("classes.dex")) {
                                    name = "classes1.dex";
                                }
                                m4733a(zipFile, nextElement, parentFile + File.separator + name);
                                i++;
                            }
                        }
                        C6413j.m4592b(C6387b.f25671b, "SP_BASE_DEX_COUNT", i);
                        C6405c.m4629a((ZipFile) r4);
                        C6405c.m4629a(zipFile);
                    } catch (Throwable th) {
                        th = th;
                        zipFile2 = r4;
                        C6405c.m4629a(zipFile2);
                        C6405c.m4629a(zipFile);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    throw new C6365b(103, e);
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
            C6405c.m4629a(zipFile2);
            C6405c.m4629a(zipFile);
            throw th;
        }
    }

    /* renamed from: k */
    private void m4715k(File file) {
        C6407e.m4614c("ColdDexManager", "doApplyPatch", new Object[0]);
        C6381a c6381a = new C6381a(getClass().getClassLoader());
        if (C6404b.m4638b()) {
            c6381a.m4746a(file);
        } else if (Build.VERSION.SDK_INT >= 21) {
            c6381a.m4746a(new File(file.getParentFile(), "sophix-merged.zip"));
        } else {
            int m4595a = C6413j.m4595a(C6387b.f25671b, "SP_BASE_DEX_COUNT", 0);
            File file2 = new File(file.getParent(), "classes.dex");
            int i = 0;
            while (i <= m4595a) {
                if (!file2.exists()) {
                    C6407e.m4612e("ColdDexManager", "doApplyPatch", "file not exist", file2.getName());
                    throw new C6365b(79, "file not exist:" + file2.getName());
                }
                c6381a.m4746a(file2);
                i++;
                String parent = file.getParent();
                file2 = new File(parent, "classes" + String.valueOf(i) + ".dex");
            }
        }
    }

    @Override // com.taobao.sophix.p370b.p371a.AbstractC6380a
    /* renamed from: a */
    public boolean mo4708a(final File file) {
        if (!m4731b(file)) {
            C6416l.m4585a(new Runnable() { // from class: com.taobao.sophix.b.a.a.b.1
                {
                    C6382b.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles;
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        C6382b.this.m4722e(file);
                        long j = 0;
                        for (File file2 : file.getParentFile().listFiles()) {
                            if (file2.getName().endsWith(".dex") || file2.getName().equals("sophix-merged.zip")) {
                                j += file2.length();
                            }
                        }
                        C6382b.this.f25660a.m4686a();
                        C6382b.this.f25660a.f25688g = j;
                        C6382b.this.f25660a.f25686e = System.currentTimeMillis() - currentTimeMillis;
                        C6382b.this.f25660a.f25684c = "181";
                        C6391b.m4687a(C6382b.this.f25660a);
                        C6382b.f25658b.onLoad(0, 100, "preload success", C6382b.this.f25660a.f25685d);
                        C6382b.f25658b.onLoad(0, 12, "relaunch app", C6382b.this.f25660a.f25685d);
                    } catch (C6365b e) {
                        C6382b.this.f25660a.m4686a();
                        C6382b.this.f25660a.f25684c = "182";
                        C6382b.this.f25660a.f25690i = e.m4799a();
                        C6391b.m4687a(C6382b.this.f25660a);
                        C6407e.m4616b("ColdDexManager", "patch", e, "code", Integer.valueOf(e.m4799a()), "msg", e.getMessage());
                        C6382b.f25658b.onLoad(0, e.m4799a(), e.getMessage(), C6382b.this.f25660a.f25685d);
                    } catch (Throwable th) {
                        C6382b.this.f25660a.m4686a();
                        C6382b.this.f25660a.f25684c = "182";
                        C6382b.this.f25660a.f25690i = 101;
                        C6391b.m4687a(C6382b.this.f25660a);
                        C6407e.m4616b("ColdDexManager", "patch", th, new Object[0]);
                        C6382b.f25658b.onLoad(0, 101, th.getMessage(), C6382b.this.f25660a.f25685d);
                    }
                }
            });
            return false;
        }
        this.f25660a.m4686a();
        C6392c c6392c = this.f25660a;
        c6392c.f25684c = "181";
        C6391b.m4687a(c6392c);
        m4715k(file);
        return true;
    }
}
