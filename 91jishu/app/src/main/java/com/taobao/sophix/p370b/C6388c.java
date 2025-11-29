package com.taobao.sophix.p370b;

import android.annotation.TargetApi;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.PatchStatus;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6411h;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.taobao.sophix.b.c */
/* loaded from: classes.dex */
public class C6388c {

    /* renamed from: a */
    private static String[] f25677a;

    public C6388c() {
        ApplicationInfo applicationInfo;
        if (f25677a != null) {
            return;
        }
        try {
            PackageManager packageManager = C6387b.f25671b.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(C6387b.f25671b.getBaseContext().getPackageName(), 0)) != null) {
                f25677a = Build.VERSION.SDK_INT >= 21 ? new String[]{(String) C6411h.m4608a(ApplicationInfo.class, "primaryCpuAbi").get(applicationInfo)} : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
            C6407e.m4615b("NativeLibManager", "init", "primaryCpuAbis", Arrays.toString(f25677a));
        } catch (Throwable th) {
            C6407e.m4616b("NativeLibManager", "init", th, new Object[0]);
        }
    }

    /* renamed from: a */
    private Object m4704a(File file) {
        Constructor m4606a = C6411h.m4606a(Class.forName("dalvik.system.DexPathList$Element"), File.class, Boolean.TYPE, File.class, DexFile.class);
        if (m4606a != null) {
            return m4606a.newInstance(file, Boolean.TRUE, null, null);
        }
        throw new Exception("make nativeElement fail no such constructor");
    }

    /* renamed from: a */
    private Field m4703a(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                return C6411h.m4608a(cls, str);
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new Exception("Field " + str + " not found in " + obj.getClass());
    }

    /* renamed from: a */
    private static Map<String, String> m4701a(String str) {
        String[] strArr = f25677a;
        if (strArr == null || strArr.length == 0) {
            C6407e.m4613d("NativeLibManager", "getLibPatchMap", "primaryCpuAbis is null");
            throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_CPUABIS, "primaryCpuAbis is null");
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONArray optJSONArray = jSONObject.optJSONArray(next);
                String[] strArr2 = f25677a;
                int length = strArr2.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String str2 = strArr2[i];
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            String optString = optJSONArray.optString(i2);
                            if (str2.equals(optString)) {
                                hashMap.put(next, optString);
                                break;
                            }
                        }
                        i++;
                    }
                }
            }
            C6407e.m4620a("NativeLibManager", "getLibPatchMap", "libPatchMap", hashMap);
            return hashMap;
        } catch (JSONException e) {
            throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_JSON, e);
        }
    }

    @TargetApi(18)
    /* renamed from: a */
    public static void m4705a() {
        try {
            ClassLoader classLoader = C6388c.class.getClassLoader();
            ClassLoader classLoader2 = C6387b.f25671b.getClassLoader();
            if (!(classLoader instanceof BaseDexClassLoader) || !classLoader2.getClass().getName().startsWith("com.taobao.sophix")) {
                C6407e.m4620a("NativeLibManager", "no need to process ld path", new Object[0]);
                return;
            }
            String str = (String) C6411h.m4607a(BaseDexClassLoader.class, "getLdLibraryPath", new Class[0]).invoke(classLoader, new Object[0]);
            int i = Build.VERSION.SDK_INT;
            int i2 = 1;
            if (i < 29) {
                if (i < 27) {
                    if (i >= 24) {
                        C6411h.m4607a(Class.forName("com.android.internal.os.PathClassLoaderFactory"), "createClassloaderNamespace", ClassLoader.class, Integer.TYPE, String.class, String.class, Boolean.TYPE).invoke(null, classLoader2, 14, str, null, Boolean.FALSE);
                        return;
                    } else {
                        C6407e.m4620a("NativeLibManager", "classloader has processed it", new Object[0]);
                        return;
                    }
                }
                Class<?> cls = Class.forName("com.android.internal.os.ClassLoaderFactory");
                Class cls2 = Boolean.TYPE;
                Method m4607a = C6411h.m4607a(cls, "createClassloaderNamespace", ClassLoader.class, Integer.TYPE, String.class, String.class, cls2, cls2);
                Boolean bool = Boolean.FALSE;
                m4607a.invoke(null, classLoader2, 14, str, null, bool, bool);
                return;
            }
            Class<?> cls3 = Class.forName("com.android.internal.os.ClassLoaderFactory");
            C6407e.m4614c("NativeLibManager", "com.android.internal.os.ClassLoaderFactory exits", new Object[0]);
            Method[] declaredMethods = cls3.getDeclaredMethods();
            int i3 = 0;
            while (i3 < declaredMethods.length) {
                Method method = declaredMethods[i3];
                Object[] objArr = new Object[i2];
                objArr[0] = method.getName();
                C6407e.m4614c("NativeLibManager", "method name: ", objArr);
                Class<?>[] parameterTypes = method.getParameterTypes();
                Parameter[] parameters = method.getParameters();
                for (int i4 = 0; i4 < method.getParameterCount(); i4++) {
                    C6407e.m4614c("NativeLibManager", "param[" + i4 + "]: ", parameterTypes[i4], " ", parameters[i4]);
                }
                i3++;
                i2 = 1;
            }
            C6411h.m4607a(Class.forName("com.android.internal.os.ClassLoaderFactory"), "createClassloaderNamespace", ClassLoader.class, Integer.TYPE, String.class, String.class, Boolean.TYPE, String.class).invoke(null, classLoader2, 14, str, null, Boolean.FALSE, null);
        } catch (Throwable th) {
            throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_NS, th);
        }
    }

    /* renamed from: a */
    private void m4702a(Object obj, String str, Object obj2) {
        Field m4703a = m4703a(obj, str);
        Object[] objArr = (Object[]) m4703a.get(obj);
        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), objArr.length + 1);
        objArr2[0] = obj2;
        System.arraycopy(objArr, 0, objArr2, 1, objArr.length);
        m4703a.set(obj, objArr2);
    }

    /* renamed from: a */
    private static boolean m4699a(String str, File file, Map<String, String> map) {
        if (!TextUtils.isEmpty(str)) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String str2 = entry.getValue() + File.separator + System.mapLibraryName(entry.getKey());
                if (new File(file, str2).exists()) {
                    return false;
                }
                if (str.endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private Object m4697b(File file) {
        Constructor m4606a = C6411h.m4606a(Class.forName("dalvik.system.DexPathList$NativeLibraryElement"), File.class);
        if (m4606a != null) {
            m4606a.setAccessible(true);
            return m4606a.newInstance(file);
        }
        throw new Exception("make nativeElement fail no such constructor");
    }

    /* renamed from: b */
    private void m4696b(Object obj, String str, Object obj2) {
        ((List) m4703a(obj, str).get(obj)).add(0, obj2);
    }

    /* renamed from: a */
    public void m4698a(String str, ZipFile zipFile, File file) {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        File file2 = file;
        int i = 4;
        int i2 = 1;
        char c = 2;
        int i3 = 3;
        C6407e.m4615b("NativeLibManager", "unZipLibFile", "libPath", str, "libDir", file2);
        try {
            Map<String, String> m4701a = m4701a(str);
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                String name = nextElement.getName();
                if (m4699a(name, file2, m4701a)) {
                    String substring = name.substring(name.lastIndexOf(File.separator) + i2);
                    Object[] objArr = new Object[i];
                    objArr[0] = "entryName";
                    objArr[i2] = name;
                    objArr[c] = "soName";
                    objArr[i3] = substring;
                    C6407e.m4620a("NativeLibManager", "unZipLibFile", objArr);
                    int i4 = 0;
                    boolean z = false;
                    while (i4 < i3 && !z) {
                        int i5 = i4 + 1;
                        BufferedOutputStream bufferedOutputStream2 = null;
                        try {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file2, substring)));
                            try {
                                try {
                                } catch (IOException e) {
                                    e = e;
                                }
                                try {
                                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(nextElement));
                                } catch (IOException e2) {
                                    e = e2;
                                    bufferedInputStream = null;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    try {
                                        C6407e.m4621a("NativeLibManager", "unZipLibFile", e, "entryName", name, "libName", substring, "numAttempts", Integer.valueOf(i5));
                                        C6405c.m4635a(bufferedOutputStream2);
                                        C6405c.m4635a(bufferedInputStream);
                                        file2 = file;
                                        i4 = i5;
                                        i3 = 3;
                                    } catch (Throwable th) {
                                        th = th;
                                        C6405c.m4635a(bufferedOutputStream2);
                                        C6405c.m4635a(bufferedInputStream);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = null;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            bufferedInputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedInputStream = null;
                        }
                        try {
                            byte[] bArr = new byte[1024];
                            for (int read = bufferedInputStream.read(bArr); read != -1; read = bufferedInputStream.read(bArr)) {
                                bufferedOutputStream.write(bArr, 0, read);
                            }
                            C6405c.m4635a(bufferedOutputStream);
                            C6405c.m4635a(bufferedInputStream);
                            z = true;
                        } catch (IOException e4) {
                            e = e4;
                            bufferedOutputStream2 = bufferedOutputStream;
                            C6407e.m4621a("NativeLibManager", "unZipLibFile", e, "entryName", name, "libName", substring, "numAttempts", Integer.valueOf(i5));
                            C6405c.m4635a(bufferedOutputStream2);
                            C6405c.m4635a(bufferedInputStream);
                            file2 = file;
                            i4 = i5;
                            i3 = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedOutputStream2 = bufferedOutputStream;
                            C6405c.m4635a(bufferedOutputStream2);
                            C6405c.m4635a(bufferedInputStream);
                            throw th;
                        }
                        file2 = file;
                        i4 = i5;
                        i3 = 3;
                    }
                    if (!z) {
                        throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_UNZIP, "unZipLibFile entryName:" + name);
                    }
                }
                file2 = file;
                i = 4;
                i2 = 1;
                i3 = 3;
                c = 2;
            }
        } catch (C6365b e5) {
            throw e5;
        } catch (Throwable th5) {
            throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_UNDEFINED, th5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m4700a(String str, File file) {
        boolean z;
        boolean z2;
        C6407e.m4620a("NativeLibManager", "patch", "libDir", file.getAbsolutePath());
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length != 0) {
            Map<String, String> m4701a = m4701a(str);
            if (listFiles.length == m4701a.keySet().size()) {
                for (String str2 : m4701a.keySet()) {
                    int length = listFiles.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z2 = true;
                            continue;
                            break;
                        } else if (listFiles[i].getName().equals(System.mapLibraryName(str2))) {
                            z2 = false;
                            continue;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (z2) {
                    }
                }
                z = true;
                if (z) {
                    throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_LOST, "lost some libs");
                }
                try {
                    ClassLoader classLoader = getClass().getClassLoader();
                    C6407e.m4620a("NativeLibManager", "patch", "inject before classLoader", classLoader);
                    Object obj = m4703a(classLoader, "pathList").get(classLoader);
                    if (!TextUtils.isEmpty(file.getAbsolutePath()) && file.exists()) {
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 26) {
                            m4702a(obj, "nativeLibraryPathElements", m4697b(file));
                        } else if (i2 >= 23) {
                            m4702a(obj, "nativeLibraryPathElements", m4704a(file));
                        } else {
                            m4702a(obj, "nativeLibraryDirectories", file);
                        }
                        m4696b(obj, "nativeLibraryDirectories", file);
                    }
                    C6407e.m4620a("NativeLibManager", "patch", "inject after classLoader", classLoader);
                    return true;
                } catch (Throwable th) {
                    throw new C6365b((int) PatchStatus.CODE_LOAD_LIB_INJECT, th);
                }
            }
        }
        z = false;
        if (z) {
        }
    }
}
