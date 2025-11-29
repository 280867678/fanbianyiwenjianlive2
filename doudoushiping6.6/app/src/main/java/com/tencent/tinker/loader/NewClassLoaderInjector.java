package com.tencent.tinker.loader;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.tencent.tinker.loader.app.TinkerApplication;
import dalvik.system.DelegateLastClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
final class NewClassLoaderInjector {
    public static ClassLoader inject(Application application, ClassLoader classLoader, List<File> list) throws Throwable {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = list.get(i).getAbsolutePath();
        }
        ClassLoader createNewClassLoader = createNewClassLoader(application, classLoader, strArr);
        doInject(application, createNewClassLoader);
        return createNewClassLoader;
    }

    public static void triggerDex2Oat(Context context, String... strArr) throws Throwable {
        createNewClassLoader(context, TinkerApplication.class.getClassLoader(), strArr);
    }

    private static ClassLoader createNewClassLoader(Context context, ClassLoader classLoader, String... strArr) throws Throwable {
        List<File> list;
        ClassLoader classLoader2;
        Object obj = findField(Class.forName("dalvik.system.BaseDexClassLoader", false, classLoader), "pathList").get(classLoader);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                if (i > 0) {
                    sb.append(File.pathSeparator);
                }
                sb.append(strArr[i]);
            }
        }
        String sb2 = sb.toString();
        Field findField = findField(obj.getClass(), "nativeLibraryDirectories");
        if (findField.getType().isArray()) {
            list = Arrays.asList((File[]) findField.get(obj));
        } else {
            list = (List) findField.get(obj);
        }
        StringBuilder sb3 = new StringBuilder();
        for (File file : list) {
            if (file != null) {
                if (z) {
                    z = false;
                } else {
                    sb3.append(File.pathSeparator);
                }
                sb3.append(file.getAbsolutePath());
            }
        }
        String sb4 = sb3.toString();
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader2 = new DelegateLastClassLoader(sb2, sb4, null);
        } else {
            classLoader2 = new TinkerDelegateLastClassLoader(sb2, sb4, null);
        }
        findField(ClassLoader.class, "parent").set(classLoader2, classLoader);
        findField(obj.getClass(), "definingContext").set(obj, classLoader2);
        return classLoader2;
    }

    private static void doInject(Application application, ClassLoader classLoader) throws Throwable {
        Thread.currentThread().setContextClassLoader(classLoader);
        Context context = (Context) findField(application.getClass(), "mBase").get(application);
        Object obj = findField(context.getClass(), "mPackageInfo").get(context);
        findField(obj.getClass(), "mClassLoader").set(obj, classLoader);
        if (Build.VERSION.SDK_INT < 27) {
            Resources resources = application.getResources();
            try {
                findField(resources.getClass(), "mClassLoader").set(resources, classLoader);
                Object obj2 = findField(resources.getClass(), "mDrawableInflater").get(resources);
                if (obj2 != null) {
                    findField(obj2.getClass(), "mClassLoader").set(obj2, classLoader);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static Field findField(Class<?> cls, String str) throws Throwable {
        Class<?> cls2 = cls;
        while (true) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (Throwable unused) {
                if (cls2 != Object.class) {
                    cls2 = cls2.getSuperclass();
                } else {
                    throw new NoSuchFieldException("Cannot find field " + str + " in class " + cls.getName() + " and its super classes.");
                }
            }
        }
    }

    private NewClassLoaderInjector() {
        throw new UnsupportedOperationException();
    }
}
