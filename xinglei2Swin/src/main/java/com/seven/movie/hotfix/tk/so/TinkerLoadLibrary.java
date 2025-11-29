package com.seven.movie.hotfix.tk.so;

import android.os.Build.VERSION;
import com.seven.movie.hotfix.tk.shareutil.ShareReflectUtil;
import com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class TinkerLoadLibrary {
    private static final String TAG = "Tinker.LoadLibrary";

    private static final class V14 {
        private V14() {
        }

        private static void install(ClassLoader classLoader, File file) throws Throwable {
            Object obj = ShareReflectUtil.findField((Object) classLoader, "pathList").get(classLoader);
            Field findField = ShareReflectUtil.findField(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) findField.get(obj);
            List arrayList = new ArrayList(fileArr.length + 1);
            arrayList.add(file);
            for (Object obj2 : fileArr) {
                if (!file.equals(obj2)) {
                    arrayList.add(obj2);
                }
            }
            findField.set(obj, arrayList.toArray(new File[0]));
        }
    }

    private static final class V23 {
        private V23() {
        }

        private static void install(ClassLoader classLoader, File file) throws Throwable {
            Object obj = ShareReflectUtil.findField((Object) classLoader, "pathList").get(classLoader);
            Collection collection = (List) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
            if (collection == null) {
                collection = new ArrayList(2);
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (file.equals((File) it.next())) {
                    it.remove();
                    break;
                }
            }
            collection.add(0, file);
            file = (List) ShareReflectUtil.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (file == null) {
                file = new ArrayList(2);
            }
            List arrayList = new ArrayList((collection.size() + file.size()) + 1);
            arrayList.addAll(collection);
            arrayList.addAll(file);
            Method findMethod = ShareReflectUtil.findMethod(obj, "makePathElements", List.class, File.class, List.class);
            ArrayList arrayList2 = new ArrayList();
            ShareReflectUtil.findField(obj, "nativeLibraryPathElements").set(obj, (Object[]) findMethod.invoke(obj, new Object[]{arrayList, null, arrayList2}));
        }
    }

    private static final class V25 {
        private V25() {
        }

        private static void install(ClassLoader classLoader, File file) throws Throwable {
            Object obj = ShareReflectUtil.findField((Object) classLoader, "pathList").get(classLoader);
            Collection collection = (List) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
            if (collection == null) {
                collection = new ArrayList(2);
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (file.equals((File) it.next())) {
                    it.remove();
                    break;
                }
            }
            collection.add(0, file);
            file = (List) ShareReflectUtil.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (file == null) {
                file = new ArrayList(2);
            }
            List arrayList = new ArrayList((collection.size() + file.size()) + 1);
            arrayList.addAll(collection);
            arrayList.addAll(file);
            ShareReflectUtil.findField(obj, "nativeLibraryPathElements").set(obj, (Object[]) ShareReflectUtil.findMethod(obj, "makePathElements", List.class).invoke(obj, new Object[]{arrayList}));
        }
    }

    private static final class V4 {
        private V4() {
        }

        private static void install(ClassLoader classLoader, File file) throws Throwable {
            file = file.getPath();
            Field findField = ShareReflectUtil.findField((Object) classLoader, "libPath");
            String[] split = ((String) findField.get(classLoader)).split(":");
            StringBuilder stringBuilder = new StringBuilder(file);
            for (String str : split) {
                if (str != null) {
                    if (!file.equals(str)) {
                        stringBuilder.append(':');
                        stringBuilder.append(str);
                    }
                }
            }
            findField.set(classLoader, stringBuilder.toString());
            findField = ShareReflectUtil.findField((Object) classLoader, "libraryPathElements");
            List list = (List) findField.get(classLoader);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (file.equals((String) it.next())) {
                    it.remove();
                    break;
                }
            }
            list.add(0, file);
            findField.set(classLoader, list);
        }
    }

    public static void installNativeLibraryPath(ClassLoader classLoader, File file) throws Throwable {
        String str = TAG;
        if (file != null) {
            if (file.exists()) {
                if (VERSION.SDK_INT != 25 || VERSION.PREVIEW_SDK_INT == 0) {
                    int i = VERSION.SDK_INT;
                    if (i <= 25) {
                        if (i >= 23) {
                            try {
                                V23.install(classLoader, file);
                            } catch (Throwable th) {
                                ShareTinkerLog.e(str, "installNativeLibraryPath, v23 fail, sdk: %d, error: %s, try to fallback to V14", Integer.valueOf(VERSION.SDK_INT), th.getMessage());
                                V14.install(classLoader, file);
                            }
                        } else if (i >= 14) {
                            V14.install(classLoader, file);
                        } else {
                            V4.install(classLoader, file);
                        }
                        return;
                    }
                }
                try {
                    V25.install(classLoader, file);
                } catch (Throwable th2) {
                    ShareTinkerLog.e(str, "installNativeLibraryPath, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(VERSION.SDK_INT), th2.getMessage());
                    V23.install(classLoader, file);
                }
                return;
            }
        }
        ShareTinkerLog.e(str, "installNativeLibraryPath, folder %s is illegal", new Object[]{file});
    }
}
