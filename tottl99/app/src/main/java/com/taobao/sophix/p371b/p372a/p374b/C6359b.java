package com.taobao.sophix.p371b.p372a.p374b;

import android.os.Build;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.core.dex.hot.MethodReplace;
import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p371b.p372a.AbstractC6353a;
import com.taobao.sophix.p380e.C6377b;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6385i;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Enumeration;

/* renamed from: com.taobao.sophix.b.a.b.b */
/* loaded from: classes.dex */
public class C6359b implements AbstractC6353a {

    /* renamed from: a */
    private static boolean f23511a = true;

    /* renamed from: b */
    private C6358a f23512b = new C6358a(C6360b.f23514b.getClassLoader());

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21 && (i == 21 || i == 22)) {
            for (String str : Build.SUPPORTED_64_BIT_ABIS) {
                if (str.equals("arm64-v8a")) {
                    f23511a = false;
                }
            }
        }
        f23511a = SophixNative.initHotNative();
        f23511a = !C6377b.m27466b();
    }

    /* renamed from: a */
    public static boolean m27387a() {
        C6380e.m27490c("HotDexManager", "isSupport", Boolean.valueOf(f23511a));
        return f23511a;
    }

    /* renamed from: a */
    private Class<?>[] m27388a(Class<?>[] clsArr) {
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
    @Override // com.taobao.sophix.p371b.p372a.AbstractC6353a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo23313a(File file) {
        boolean z;
        Enumeration<String> entries;
        Class<?> cls;
        Constructor<?>[] declaredConstructors;
        Method[] declaredMethods;
        C6380e.m27490c("HotDexManager", "patch", "sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        File file2 = new File(file.getParentFile(), "hotfix-patch.odex");
        try {
            if (file2.exists()) {
                if (C6385i.m27505b(file2)) {
                    C6380e.m27488b("HotDexManager", "patch", "verifyOpt odex is legal");
                    z = false;
                    long currentTimeMillis = System.currentTimeMillis();
                    DexFile loadDex = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
                    this.f23512b.mo23322a(loadDex);
                    C6380e.m27490c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    if (z) {
                        C6385i.m27506c(file2);
                    }
                    entries = loadDex.entries();
                    while (entries.hasMoreElements()) {
                        String nextElement = entries.nextElement();
                        try {
                            cls = Class.forName(nextElement, true, C6360b.f23514b.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        try {
                            Class<?> cls2 = Class.forName(nextElement, true, this.f23512b);
                            for (Constructor<?> constructor : cls2.getDeclaredConstructors()) {
                                if (constructor.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(m27388a(constructor.getParameterTypes()));
                                        C6380e.m27490c("HotDexManager", "patch replaceMethod", "oldConstructor", declaredConstructor, "newConstructor", constructor);
                                        SophixNative.replaceMethod(declaredConstructor, constructor);
                                    } catch (NoSuchMethodException e) {
                                        throw new C6338b(83, e);
                                    }
                                }
                            }
                            for (Method method : cls2.getDeclaredMethods()) {
                                if (method.getAnnotation(MethodReplace.class) != null) {
                                    try {
                                        Method declaredMethod = cls.getDeclaredMethod(method.getName(), m27388a(method.getParameterTypes()));
                                        C6380e.m27490c("HotDexManager", "patch replaceMethod", "oldMethod", declaredMethod, "newMethod", method);
                                        SophixNative.replaceMethod(declaredMethod, method);
                                    } catch (NoSuchMethodException e2) {
                                        throw new C6338b(84, e2);
                                    }
                                }
                            }
                            continue;
                        } catch (ClassNotFoundException e3) {
                            throw new C6338b(82, e3);
                        }
                    }
                    return true;
                }
                C6380e.m27491d("HotDexManager", "patch", "verifyOpt fail, try to delete opt file.");
                if (!file2.delete()) {
                    C6380e.m27492e("HotDexManager", "patch", "verifyOpt fail to delete opt file.");
                    throw new C6338b(80, "verifyOpt fail to delete opt file");
                }
            }
            DexFile loadDex2 = DexFile.loadDex(file.getPath(), file2.getAbsolutePath(), 0);
            this.f23512b.mo23322a(loadDex2);
            C6380e.m27490c("HotDexManager", "patch", "loadDex time consumed(ms)", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (z) {
            }
            entries = loadDex2.entries();
            while (entries.hasMoreElements()) {
            }
            return true;
        } catch (IOException e4) {
            throw new C6338b(81, e4);
        }
        z = true;
        long currentTimeMillis2 = System.currentTimeMillis();
    }
}
