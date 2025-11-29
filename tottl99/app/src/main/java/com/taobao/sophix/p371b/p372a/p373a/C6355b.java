package com.taobao.sophix.p371b.p372a.p373a;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.listener.C6391a;
import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p371b.p372a.AbstractC6353a;
import com.taobao.sophix.p375c.C6364b;
import com.taobao.sophix.p375c.C6365c;
import com.taobao.sophix.p380e.C6377b;
import com.taobao.sophix.p380e.C6378c;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6382f;
import com.taobao.sophix.p380e.C6383g;
import com.taobao.sophix.p380e.C6384h;
import com.taobao.sophix.p380e.C6385i;
import com.taobao.sophix.p380e.C6386j;
import com.taobao.sophix.p380e.C6389l;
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
public class C6355b implements AbstractC6353a {

    /* renamed from: b */
    private static PatchLoadStatusListener f23501b;

    /* renamed from: c */
    private static String f23502c;

    /* renamed from: a */
    private C6365c f23503a;

    /* renamed from: com.taobao.sophix.b.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C6357a {

        /* renamed from: a */
        private static final List<Class> f23506a = m27384b();

        /* renamed from: b */
        private static List<Class> m27384b() {
            List<Class> m27372e = C6355b.m27372e();
            PatchLoadStatusListener patchLoadStatusListener = C6360b.f23519g;
            if (patchLoadStatusListener != null && !(patchLoadStatusListener instanceof C6391a)) {
                m27385b(m27372e, patchLoadStatusListener.getClass());
            }
            return m27372e;
        }

        /* renamed from: b */
        public static void m27385b(List<Class> list, Class cls) {
            if (cls == null || list.contains(cls)) {
                return;
            }
            list.add(cls);
        }
    }

    public C6355b(PatchLoadStatusListener patchLoadStatusListener, C6365c c6365c) {
        f23501b = patchLoadStatusListener;
        this.f23503a = c6365c;
    }

    /* renamed from: a */
    public static String m27355a(String str) {
        return str + ".odex";
    }

    /* renamed from: a */
    public static List<Class> m27356a() {
        return C6357a.f23506a;
    }

    /* renamed from: a */
    public static void m27358a(Class cls) {
        Method method;
        if (Build.VERSION.SDK_INT > 20) {
            C6380e.m27481a("ColdDexManager", "setClearPreVerified", "ignore in art.");
            return;
        }
        C6380e.m27488b("ColdDexManager", "setClearPreVerified", "clz", cls.getName());
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors.length == 0) {
            C6380e.m27488b("ColdDexManager", "setClearPreVerified", "don't have any constructor", cls.getName());
            Method[] declaredMethods = cls.getDeclaredMethods();
            if (declaredMethods.length == 0) {
                C6380e.m27491d("ColdDexManager", "setClearPreVerified", "don't have any method", cls.getName());
                return;
            }
            method = declaredMethods[0];
        } else {
            method = declaredConstructors[0];
        }
        SophixNative.clearPreVerified(method);
    }

    /* renamed from: a */
    private static void m27359a(List<Class> list, Class cls) {
        Class<?>[] interfaces;
        for (Class<?> cls2 : cls.getInterfaces()) {
            m27369c(list, cls2);
            m27359a(list, cls2);
        }
    }

    /* renamed from: a */
    private void m27360a(ZipFile zipFile, ZipEntry zipEntry, String str) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = zipFile.getInputStream(zipEntry);
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    C6378c.m27474a(inputStream2, fileOutputStream);
                    C6378c.m27470a(inputStream2);
                    C6378c.m27470a(fileOutputStream);
                } catch (IOException e) {
                    e = e;
                    inputStream = inputStream2;
                    try {
                        throw new C6338b(104, e);
                    } catch (Throwable th) {
                        th = th;
                        C6378c.m27470a(inputStream);
                        C6378c.m27470a(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStream2;
                    C6378c.m27470a(inputStream);
                    C6378c.m27470a(fileOutputStream);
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
    private boolean m27361a(String str, String str2) {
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
        arrayList.add("--instruction-set=" + m27374f());
        arrayList.add("--compiler-filter=interpret-only");
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.redirectErrorStream(true);
        try {
            int waitFor = processBuilder.start().waitFor();
            if (waitFor == 0) {
                return true;
            }
            C6380e.m27492e("ColdDexManager", "dex2oat exit un-normally: " + waitFor, new Object[0]);
            return false;
        } catch (IOException e) {
            C6380e.m27487b("ColdDexManager", "dex2oat failed to start", e, new Object[0]);
            return false;
        } catch (InterruptedException e2) {
            C6380e.m27487b("ColdDexManager", "dex2oat was interrupted: ", e2, new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    private static String[] m27362a(List<Class> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            String str = "L" + it.next().getName().replace(".", "/") + ";";
            C6380e.m27481a("ColdDexManager", "exclude " + str, new Object[0]);
            arrayList.add(str);
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    /* renamed from: b */
    public static void m27363b(Class cls) {
        C6357a.m27385b(C6357a.f23506a, cls);
    }

    /* renamed from: b */
    private static void m27364b(List<Class> list, Class cls) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Application.class);
        for (Class superclass = cls.getSuperclass(); !arrayList.contains(superclass); superclass = superclass.getSuperclass()) {
            m27369c(list, superclass);
        }
    }

    /* renamed from: b */
    public static boolean m27365b() {
        return Build.VERSION.SDK_INT >= 24 && !C6360b.f23518f;
    }

    /* renamed from: b */
    private boolean m27366b(File file) {
        String parent = file.getParent();
        if (C6377b.m27466b()) {
            if (Build.VERSION.SDK_INT < 29) {
                return m27371d(m27368c(new File(parent, m27355a(file.getName()))));
            }
            if (this.f23503a.f23526b != 3) {
                C6380e.m27490c("ColdDexManager", "android version >= 29, preload, not apply patch under enhanced.", new Object[0]);
                return false;
            }
            boolean exists = file.exists();
            C6380e.m27490c("ColdDexManager", "android version >= 29, check patch file exists: ", Boolean.valueOf(exists));
            return exists;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            if (i > 20) {
                return m27371d(m27368c(new File(parent, m27355a("sophix-merged.zip"))));
            }
            boolean m27371d = m27371d(new File(parent, m27355a("classes.dex")));
            int m27507a = C6386j.m27507a(C6360b.f23514b, "SP_BASE_DEX_COUNT", 0);
            boolean z = m27507a != 0 && m27371d;
            while (m27507a != 0 && z) {
                String parent2 = file.getParent();
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                sb.append(String.valueOf(m27507a));
                sb.append(".dex");
                z = m27371d(new File(parent2, m27355a(sb.toString()))) && z;
                m27507a--;
            }
            return z;
        }
        boolean exists2 = new File(parent, "sophix-merged.zip").exists();
        C6380e.m27490c("ColdDexManager", "android version >= 29, check zip exists: ", Boolean.valueOf(exists2));
        if (!exists2) {
            return false;
        }
        int m27507a2 = C6386j.m27507a(C6360b.f23514b, "oat_sdk_int", -1);
        C6380e.m27488b("ColdDexManager", "oat sdk int: " + m27507a2, new Object[0]);
        if (m27507a2 >= 29) {
            File m27368c = m27368c(new File(parent, m27355a("sophix-merged.zip")));
            C6380e.m27488b("ColdDexManager", "opt file exists: " + m27368c.exists(), new Object[0]);
            if (!m27368c.exists()) {
                return true;
            }
            return m27371d(m27368c);
        }
        C6386j.m27510a(C6360b.f23514b, "oat_sdk_int");
        File m27368c2 = m27368c(new File(parent, m27355a("sophix-merged.zip")));
        C6380e.m27488b("ColdDexManager", "opt file exists: " + m27368c2.exists(), new Object[0]);
        if (!m27368c2.exists() || !C6383g.m27495a(C6360b.f23514b) || m27368c2.delete()) {
            return false;
        }
        C6380e.m27492e("ColdDexManager", "hasValidOptPatches", "fail to delete illegal odex file.");
        throw new C6338b(80, "fail to delete odex file.");
    }

    /* renamed from: c */
    private File m27368c(File file) {
        if (Build.VERSION.SDK_INT >= 26) {
            String name = file.getName();
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append("oat");
            String str = File.separator;
            sb.append(str);
            sb.append(m27374f());
            sb.append(str);
            sb.append(name.substring(0, name.indexOf(".")) + ".odex");
            return new File(parentFile, sb.toString());
        }
        return file;
    }

    /* renamed from: c */
    private static void m27369c(List<Class> list, Class cls) {
        if (!list.contains(cls)) {
            list.add(cls);
        }
    }

    /* renamed from: d */
    private boolean m27371d(File file) {
        C6380e.m27488b("ColdDexManager", "isOptFileValid", "file", file.getName());
        if (!file.exists()) {
            C6380e.m27488b("ColdDexManager", "isOptFileValid", "odex not exist");
            return false;
        } else if (C6385i.m27505b(file)) {
            C6380e.m27481a("ColdDexManager", "isOptFileValid", "odex is legal");
            return true;
        } else if (!C6383g.m27495a(C6360b.f23514b)) {
            return false;
        } else {
            C6380e.m27491d("ColdDexManager", "isOptFileValid", "odex is illegal");
            if (file.delete()) {
                return false;
            }
            C6380e.m27492e("ColdDexManager", "isOptFileValid", "fail to delete illegal odex file.");
            throw new C6338b(80, "fail to delete odex file.");
        }
    }

    /* renamed from: e */
    public static List<Class> m27372e() {
        Class<?> cls = C6360b.f23514b.getClass();
        ArrayList arrayList = new ArrayList();
        m27369c(arrayList, cls);
        m27364b(arrayList, cls);
        m27359a(arrayList, cls);
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m27373e(File file) {
        C6380e.m27490c("ColdDexManager", "doOptPatch start", new Object[0]);
        if (!C6383g.m27495a(C6360b.f23514b)) {
            C6380e.m27491d("ColdDexManager", "doOptPatch", "skip in main process");
            return;
        }
        if (C6377b.m27466b()) {
            m27378i(file);
        } else {
            m27379j(file);
            if (Build.VERSION.SDK_INT > 20) {
                m27377h(file);
            } else {
                m27375f(file);
            }
        }
        C6386j.m27513b(C6360b.f23514b, "sophix_system_fingerprint", Build.FINGERPRINT);
    }

    /* renamed from: f */
    private static String m27374f() {
        if (f23502c == null) {
            try {
                f23502c = (String) C6384h.m27499a(Class.forName("dalvik.system.VMRuntime"), "getInstructionSet", String.class).invoke(null, (String) C6384h.m27498a(ApplicationInfo.class, "primaryCpuAbi").get(C6360b.f23514b.getApplicationInfo()));
            } catch (Exception e) {
                C6380e.m27487b("ColdDexManager", "fail to get primary cpu abi", e, new Object[0]);
            }
        }
        return f23502c;
    }

    /* renamed from: f */
    private void m27375f(File file) {
        C6380e.m27488b("ColdDexManager", "optProcessedBaseDexFiles start", new Object[0]);
        m27378i(new File(file.getParent(), "classes.dex"));
        for (int m27507a = C6386j.m27507a(C6360b.f23514b, "SP_BASE_DEX_COUNT", 0); m27507a != 0; m27507a--) {
            File file2 = new File(file.getParent(), "classes" + String.valueOf(m27507a) + ".dex");
            if (!m27376g(file2)) {
                throw new C6338b(105, "processBaseDexFiles fail");
            }
            m27378i(file2);
        }
    }

    /* renamed from: g */
    private boolean m27376g(File file) {
        return SophixNative.removeClassesInBase(file.getPath(), new File(file.getParent(), "classes.dex").getPath(), m27362a(m27356a()));
    }

    /* renamed from: h */
    private void m27377h(File file) {
        File createTempFile;
        ZipOutputStream zipOutputStream;
        C6380e.m27488b("ColdDexManager", "optMergedAllDexFiles start", new Object[0]);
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
            C6378c.m27474a(fileInputStream, zipOutputStream);
            fileInputStream.close();
            file2.delete();
            String parent = file.getParent();
            File file3 = new File(parent, "classes" + String.valueOf(1) + ".dex");
            if (Build.VERSION.SDK_INT < 27 && m27365b() && !SophixNative.markKeptMethods(file3.getPath(), m27362a(m27356a()))) {
                C6380e.m27492e("ColdDexManager", "fail to mark kept methods", new Object[0]);
                throw new C6338b(106, "fail to mark kept methods");
            }
            int i = 1;
            while (file3.exists()) {
                C6380e.m27488b("ColdDexManager", "append dex file " + file3.getName() + " to jar", new Object[0]);
                StringBuilder sb = new StringBuilder();
                sb.append("classes");
                i++;
                sb.append(String.valueOf(i));
                sb.append(".dex");
                zipOutputStream.putNextEntry(new ZipEntry(sb.toString()));
                FileInputStream fileInputStream2 = new FileInputStream(file3);
                C6378c.m27474a(fileInputStream2, zipOutputStream);
                fileInputStream2.close();
                file3.delete();
                String parent2 = file.getParent();
                file3 = new File(parent2, "classes" + String.valueOf(i) + ".dex");
            }
            zipOutputStream.close();
            File file4 = new File(file.getParentFile(), "sophix-merged.zip");
            if (file4.exists()) {
                C6380e.m27488b("ColdDexManager", "mergedFile", file4.getAbsolutePath() + " exist, delete first.");
                file4.delete();
            }
            if (!createTempFile.renameTo(file4)) {
                throw new IOException("fail to rename");
            }
            m27378i(file4);
            C6378c.m27470a(zipOutputStream);
        } catch (IOException e2) {
            e = e2;
            zipOutputStream2 = zipOutputStream;
            throw new C6338b(107, e);
        } catch (Throwable th2) {
            th = th2;
            zipOutputStream2 = zipOutputStream;
            C6378c.m27470a(zipOutputStream2);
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
    private void m27378i(File file) {
        String absolutePath;
        String path;
        File m27368c;
        String m27493a;
        long j;
        int i;
        C6380e.m27490c("ColdDexManager", "preloadDex start", file.getName());
        long currentTimeMillis = System.currentTimeMillis();
        File file2 = new File(m27355a(file.getPath()));
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 && i2 >= 21 && i2 < 26 && file.length() > 2000000) {
                if (!m27361a(file.getAbsolutePath(), file2.getPath())) {
                    C6380e.m27491d("ColdDexManager", "preloadDex switch to traditional odex", new Object[0]);
                    absolutePath = file.getAbsolutePath();
                    path = file2.getPath();
                }
                m27368c = m27368c(file2);
                m27493a = C6382f.m27493a(m27368c);
                j = 1000;
                while (true) {
                    if (TextUtils.isEmpty(m27493a) && m27493a.equals(C6382f.m27493a(m27368c))) {
                        break;
                    }
                    m27493a = C6382f.m27493a(m27368c);
                    try {
                        C6380e.m27488b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                        Thread.sleep(j);
                    } catch (InterruptedException unused) {
                    }
                    if (j >= 10000) {
                        j += 1000;
                    } else if (TextUtils.isEmpty(m27493a)) {
                        C6380e.m27491d("ColdDexManager", "preloadDex signature is always empty, abandon.", new Object[0]);
                        break;
                    }
                }
                C6380e.m27490c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                C6385i.m27501a(m27368c, m27493a);
                i = Build.VERSION.SDK_INT;
                if (i > 20) {
                    return;
                }
                C6386j.m27512b(C6360b.f23514b, "oat_sdk_int", i);
                return;
            }
            absolutePath = file.getAbsolutePath();
            path = file2.getPath();
            DexFile.loadDex(absolutePath, path, 0);
            m27368c = m27368c(file2);
            m27493a = C6382f.m27493a(m27368c);
            j = 1000;
            while (true) {
                if (TextUtils.isEmpty(m27493a)) {
                }
                m27493a = C6382f.m27493a(m27368c);
                C6380e.m27488b("ColdDexManager", "preloadDex wait dexopt " + String.valueOf(j) + "ms", new Object[0]);
                Thread.sleep(j);
                if (j >= 10000) {
                }
            }
            C6380e.m27490c("ColdDexManager", "preloadDex end", "time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            C6385i.m27501a(m27368c, m27493a);
            i = Build.VERSION.SDK_INT;
            if (i > 20) {
            }
        } catch (IOException e) {
            throw new C6338b(102, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.taobao.sophix.b.a.a.b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.zip.ZipFile] */
    /* renamed from: j */
    private void m27379j(File file) {
        ZipFile zipFile;
        int i = 0;
        ?? r4 = "ColdDexManager";
        C6380e.m27488b(r4, "extractAllBaseDexFiles start", new Object[0]);
        ZipFile zipFile2 = null;
        try {
            try {
                r4 = new ZipFile(file);
                try {
                    zipFile = new ZipFile(C6360b.f23514b.getApplicationInfo().sourceDir);
                    try {
                        File parentFile = file.getParentFile();
                        ZipEntry entry = r4.getEntry("classes.dex");
                        if (entry != null) {
                            m27360a(r4, entry, parentFile + File.separator + "classes.dex");
                        }
                        C6386j.m27512b(C6360b.f23514b, "SP_BASE_DEX_COUNT", 0);
                        Enumeration<? extends ZipEntry> entries = zipFile.entries();
                        while (entries.hasMoreElements()) {
                            ZipEntry nextElement = entries.nextElement();
                            String name = nextElement.getName();
                            if (name.startsWith("classes") && name.endsWith(".dex")) {
                                if (name.equals("classes.dex")) {
                                    name = "classes1.dex";
                                }
                                m27360a(zipFile, nextElement, parentFile + File.separator + name);
                                i++;
                            }
                        }
                        C6386j.m27512b(C6360b.f23514b, "SP_BASE_DEX_COUNT", i);
                        C6378c.m27475a((ZipFile) r4);
                        C6378c.m27475a(zipFile);
                    } catch (Throwable th) {
                        th = th;
                        zipFile2 = r4;
                        C6378c.m27475a(zipFile2);
                        C6378c.m27475a(zipFile);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    throw new C6338b(103, e);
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
            C6378c.m27475a(zipFile2);
            C6378c.m27475a(zipFile);
            throw th;
        }
    }

    /* renamed from: k */
    private void m27380k(File file) {
        C6380e.m27490c("ColdDexManager", "doApplyPatch", new Object[0]);
        C6354a c6354a = new C6354a(getClass().getClassLoader());
        if (C6377b.m27466b()) {
            c6354a.mo23314a(file);
        } else if (Build.VERSION.SDK_INT >= 21) {
            c6354a.mo23314a(new File(file.getParentFile(), "sophix-merged.zip"));
        } else {
            int m27507a = C6386j.m27507a(C6360b.f23514b, "SP_BASE_DEX_COUNT", 0);
            File file2 = new File(file.getParent(), "classes.dex");
            int i = 0;
            while (i <= m27507a) {
                if (!file2.exists()) {
                    C6380e.m27492e("ColdDexManager", "doApplyPatch", "file not exist", file2.getName());
                    throw new C6338b(79, "file not exist:" + file2.getName());
                }
                c6354a.mo23314a(file2);
                i++;
                String parent = file.getParent();
                file2 = new File(parent, "classes" + String.valueOf(i) + ".dex");
            }
        }
    }

    @Override // com.taobao.sophix.p371b.p372a.AbstractC6353a
    /* renamed from: a */
    public boolean mo23313a(final File file) {
        if (!m27366b(file)) {
            C6389l.m27519a(new Runnable() { // from class: com.taobao.sophix.b.a.a.b.1
                {
                    C6355b.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles;
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        C6355b.this.m27373e(file);
                        long j = 0;
                        for (File file2 : file.getParentFile().listFiles()) {
                            if (file2.getName().endsWith(".dex") || file2.getName().equals("sophix-merged.zip")) {
                                j += file2.length();
                            }
                        }
                        C6355b.this.f23503a.mo23331a();
                        C6355b.this.f23503a.f23531g = j;
                        C6355b.this.f23503a.f23529e = System.currentTimeMillis() - currentTimeMillis;
                        C6355b.this.f23503a.f23527c = "181";
                        C6364b.m27410a(C6355b.this.f23503a);
                        C6355b.f23501b.onLoad(0, 100, "preload success", C6355b.this.f23503a.f23528d);
                        C6355b.f23501b.onLoad(0, 12, "relaunch app", C6355b.this.f23503a.f23528d);
                    } catch (C6338b e) {
                        C6355b.this.f23503a.mo23331a();
                        C6355b.this.f23503a.f23527c = "182";
                        C6355b.this.f23503a.f23533i = e.mo23275a();
                        C6364b.m27410a(C6355b.this.f23503a);
                        C6380e.m27487b("ColdDexManager", "patch", e, "code", Integer.valueOf(e.mo23275a()), "msg", e.getMessage());
                        C6355b.f23501b.onLoad(0, e.mo23275a(), e.getMessage(), C6355b.this.f23503a.f23528d);
                    } catch (Throwable th) {
                        C6355b.this.f23503a.mo23331a();
                        C6355b.this.f23503a.f23527c = "182";
                        C6355b.this.f23503a.f23533i = 101;
                        C6364b.m27410a(C6355b.this.f23503a);
                        C6380e.m27487b("ColdDexManager", "patch", th, new Object[0]);
                        C6355b.f23501b.onLoad(0, 101, th.getMessage(), C6355b.this.f23503a.f23528d);
                    }
                }
            });
            return false;
        }
        this.f23503a.mo23331a();
        C6365c c6365c = this.f23503a;
        c6365c.f23527c = "181";
        C6364b.m27410a(c6365c);
        m27380k(file);
        return true;
    }
}
