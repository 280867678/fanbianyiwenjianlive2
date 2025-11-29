package com.taobao.sophix.p370b.p371a.p373b;

import android.os.Build;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.core.dex.hot.MethodReplace;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p370b.p371a.AbstractC6380a;
import com.taobao.sophix.p379e.C6404b;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6412i;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Enumeration;

/* renamed from: com.taobao.sophix.b.a.b.b */
/* loaded from: classes.dex */
public class C6386b implements AbstractC6380a {

    /* renamed from: a */
    private static boolean f25668a = true;

    /* renamed from: b */
    private C6385a f25669b = new C6385a(C6387b.f25671b.getClassLoader());

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21 && (i == 21 || i == 22)) {
            for (String str : Build.SUPPORTED_64_BIT_ABIS) {
                if (str.equals("arm64-v8a")) {
                    f25668a = false;
                }
            }
        }
        f25668a = SophixNative.initHotNative();
        f25668a = !C6404b.m4638b();
    }

    /* renamed from: a */
    public static boolean m4709a() {
        C6407e.m4614c("HotDexManager", "isSupport", Boolean.valueOf(f25668a));
        return f25668a;
    }

    /* renamed from: a */
    private Class<?>[] m4707a(Class<?>[] clsArr) {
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
    @Override // com.taobao.sophix.p370b.p371a.AbstractC6380a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo4708a(File file) {
        boolean z;
        Enumeration<String> entries;
        Class<?> cls;
        Constructor<?>[] declaredConstructors;
        Method[] declaredMethods;
        C6407e.m4614c("HotDexManager", "patch", "sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        File file2 = new File(file.getParentFile(), "hotfix-patch.odex");
        try {
            if (file2.exists()) {
                if (C6412i.m4599b(file2)) {
                    C6407e.m4615b("HotDexManager", "patch", "verifyOpt odex is legal");
                    z = false;
                    long currentTimeMillis = System.currentTimeMillis();
                    DexFile loadDex = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
                    this.f25669b.m4710a(loadDex);
                    C6407e.m4614c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    if (z) {
                        C6412i.m4598c(file2);
                    }
                    entries = loadDex.entries();
                    while (entries.hasMoreElements()) {
                        String nextElement = entries.nextElement();
                        try {
                            cls = Class.forName(nextElement, true, C6387b.f25671b.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        try {
                            Class<?> cls2 = Class.forName(nextElement, true, this.f25669b);
                            for (Constructor<?> constructor : cls2.getDeclaredConstructors()) {
                                if (constructor.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(m4707a(constructor.getParameterTypes()));
                                        C6407e.m4614c("HotDexManager", "patch replaceMethod", "oldConstructor", declaredConstructor, "newConstructor", constructor);
                                        SophixNative.replaceMethod(declaredConstructor, constructor);
                                    } catch (NoSuchMethodException e) {
                                        throw new C6365b(83, e);
                                    }
                                }
                            }
                            for (Method method : cls2.getDeclaredMethods()) {
                                if (method.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Method declaredMethod = cls.getDeclaredMethod(method.getName(), m4707a(method.getParameterTypes()));
                                        C6407e.m4614c("HotDexManager", "patch replaceMethod", "oldMethod", declaredMethod, "newMethod", method);
                                        SophixNative.replaceMethod(declaredMethod, method);
                                    } catch (NoSuchMethodException e2) {
                                        throw new C6365b(84, e2);
                                    }
                                }
                            }
                            continue;
                        } catch (ClassNotFoundException e3) {
                            throw new C6365b(82, e3);
                        }
                    }
                    return true;
                }
                C6407e.m4613d("HotDexManager", "patch", "verifyOpt fail, try to delete opt file.");
                if (!file2.delete()) {
                    C6407e.m4612e("HotDexManager", "patch", "verifyOpt fail to delete opt file.");
                    throw new C6365b(80, "verifyOpt fail to delete opt file");
                }
            }
            DexFile loadDex2 = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
            this.f25669b.m4710a(loadDex2);
            C6407e.m4614c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (z) {
            }
            entries = loadDex2.entries();
            while (entries.hasMoreElements()) {
            }
            return true;
        } catch (IOException e4) {
            throw new C6365b(81, e4);
        }
        z = true;
        long currentTimeMillis2 = System.currentTimeMillis();
    }
}
