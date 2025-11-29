package com.taobao.sophix.p375b.p376a.p378b;

import android.os.Build;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.core.dex.hot.MethodReplace;
import com.taobao.sophix.p374a.C6707b;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p375b.p376a.AbstractC6722a;
import com.taobao.sophix.p384e.C6746b;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6754i;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Enumeration;

/* renamed from: com.taobao.sophix.b.a.b.b */
/* loaded from: classes.dex */
public class C6728b implements AbstractC6722a {

    /* renamed from: a */
    private static boolean f26426a = true;

    /* renamed from: b */
    private C6727a f26427b = new C6727a(C6729b.f26429b.getClassLoader());

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21 && (i == 21 || i == 22)) {
            for (String str : Build.SUPPORTED_64_BIT_ABIS) {
                if (str.equals("arm64-v8a")) {
                    f26426a = false;
                }
            }
        }
        f26426a = SophixNative.initHotNative();
        f26426a = !C6746b.m4767b();
    }

    /* renamed from: a */
    public static boolean m4838a() {
        C6749e.m4743c("HotDexManager", "isSupport", Boolean.valueOf(f26426a));
        return f26426a;
    }

    /* renamed from: a */
    private Class<?>[] m4836a(Class<?>[] clsArr) {
        Class<?>[] clsArr2 = new Class[clsArr.length];
        for (int i = 0; i != clsArr.length; i++) {
            Class<?> cls = clsArr[i];
            try {
                cls = Class.forName(cls.getName());
            } catch (ClassNotFoundException unused) {
            }
            clsArr2[i] = cls;
        }
        return clsArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0098  */
    @Override // com.taobao.sophix.p375b.p376a.AbstractC6722a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo4837a(File file) {
        boolean z;
        Enumeration<String> entries;
        Class<?> cls;
        Constructor<?>[] declaredConstructors;
        Method[] declaredMethods;
        C6749e.m4743c("HotDexManager", "patch", "sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        File file2 = new File(file.getParentFile(), "hotfix-patch.odex");
        try {
            if (file2.exists()) {
                if (C6754i.m4728b(file2)) {
                    C6749e.m4744b("HotDexManager", "patch", "verifyOpt odex is legal");
                    z = false;
                    long currentTimeMillis = System.currentTimeMillis();
                    DexFile loadDex = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
                    this.f26427b.m4839a(loadDex);
                    C6749e.m4743c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    if (z) {
                        C6754i.m4727c(file2);
                    }
                    entries = loadDex.entries();
                    while (entries.hasMoreElements()) {
                        String nextElement = entries.nextElement();
                        try {
                            cls = Class.forName(nextElement, true, C6729b.f26429b.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        try {
                            Class<?> cls2 = Class.forName(nextElement, true, this.f26427b);
                            for (Constructor<?> constructor : cls2.getDeclaredConstructors()) {
                                if (constructor.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(m4836a(constructor.getParameterTypes()));
                                        C6749e.m4743c("HotDexManager", "patch replaceMethod", "oldConstructor", declaredConstructor, "newConstructor", constructor);
                                        SophixNative.replaceMethod(declaredConstructor, constructor);
                                    } catch (NoSuchMethodException e) {
                                        throw new C6707b(83, e);
                                    }
                                }
                            }
                            for (Method method : cls2.getDeclaredMethods()) {
                                if (method.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Method declaredMethod = cls.getDeclaredMethod(method.getName(), m4836a(method.getParameterTypes()));
                                        C6749e.m4743c("HotDexManager", "patch replaceMethod", "oldMethod", declaredMethod, "newMethod", method);
                                        SophixNative.replaceMethod(declaredMethod, method);
                                    } catch (NoSuchMethodException e2) {
                                        throw new C6707b(84, e2);
                                    }
                                }
                            }
                            continue;
                        } catch (ClassNotFoundException e3) {
                            throw new C6707b(82, e3);
                        }
                    }
                    return true;
                }
                C6749e.m4742d("HotDexManager", "patch", "verifyOpt fail, try to delete opt file.");
                if (!file2.delete()) {
                    C6749e.m4741e("HotDexManager", "patch", "verifyOpt fail to delete opt file.");
                    throw new C6707b(80, "verifyOpt fail to delete opt file");
                }
            }
            DexFile loadDex2 = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
            this.f26427b.m4839a(loadDex2);
            C6749e.m4743c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (z) {
            }
            entries = loadDex2.entries();
            while (entries.hasMoreElements()) {
            }
            return true;
        } catch (IOException e4) {
            throw new C6707b(81, e4);
        }
        z = true;
        long currentTimeMillis2 = System.currentTimeMillis();
    }
}
