package com.kuaishou.weapon.p0;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ʽﹳ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0155 {

    /* renamed from: com.kuaishou.weapon.p0.ʽﹳ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static final class C0156 {
        /* renamed from: ʼ  reason: contains not printable characters */
        public static void m1783(ClassLoader classLoader, File file) {
            Object obj = C0162.m1802(classLoader, "pathList").get(classLoader);
            Field m1802 = C0162.m1802(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) m1802.get(obj);
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            arrayList.add(file);
            m1802.set(obj, arrayList.toArray(new File[0]));
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.ʽﹳ$ʼ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static final class C0157 {
        /* renamed from: ʼ  reason: contains not printable characters */
        public static void m1785(ClassLoader classLoader, File file) {
            Object obj = C0162.m1802(classLoader, "pathList").get(classLoader);
            Field m1802 = C0162.m1802(obj, "nativeLibraryDirectories");
            Collection collection = (List) m1802.get(obj);
            if (collection == null) {
                collection = new ArrayList(2);
            }
            ArrayList<File> arrayList = new ArrayList(collection);
            for (File file2 : arrayList) {
                if (file.equals(file2)) {
                    return;
                }
            }
            arrayList.add(file);
            m1802.set(obj, arrayList);
            if (m1802.get(obj) != arrayList) {
                C0162.m1804(obj, "nativeLibraryDirectories").set(obj, arrayList);
            }
            List list = (List) C0162.m1802(obj, "systemNativeLibraryDirectories").get(obj);
            if (list == null) {
                list = new ArrayList(2);
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size() + list.size() + 1);
            arrayList2.addAll(arrayList);
            arrayList2.addAll(list);
            Object[] objArr = (Object[]) C0162.m1803(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList2, null, new ArrayList());
            Field m18022 = C0162.m1802(obj, "nativeLibraryPathElements");
            m18022.set(obj, objArr);
            if (m18022.get(obj) != objArr) {
                C0162.m1804(obj, "nativeLibraryPathElements").set(obj, objArr);
            }
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.ʽﹳ$ʽ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static final class C0158 {
        /* renamed from: ʼ  reason: contains not printable characters */
        public static void m1787(ClassLoader classLoader, File file) {
            Object obj = C0162.m1802(classLoader, "pathList").get(classLoader);
            List<File> list = (List) C0162.m1802(obj, "nativeLibraryDirectories").get(obj);
            if (list == null) {
                list = new ArrayList(2);
            }
            for (File file2 : list) {
                if (file.equals(file2)) {
                    return;
                }
            }
            list.add(file);
            List list2 = (List) C0162.m1802(obj, "systemNativeLibraryDirectories").get(obj);
            if (list2 == null) {
                list2 = new ArrayList(2);
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size() + 1);
            arrayList.addAll(list);
            arrayList.addAll(list2);
            C0162.m1802(obj, "nativeLibraryPathElements").set(obj, (Object[]) C0162.m1803(obj, "makePathElements", List.class, File.class, List.class).invoke(obj, arrayList, null, new ArrayList()));
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.ʽﹳ$ʾ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static final class C0159 {
        /* renamed from: ʼ  reason: contains not printable characters */
        public static void m1789(ClassLoader classLoader, File file) {
            Object obj = C0162.m1802(classLoader, "pathList").get(classLoader);
            List<File> list = (List) C0162.m1802(obj, "nativeLibraryDirectories").get(obj);
            if (list == null) {
                list = new ArrayList(2);
            }
            for (File file2 : list) {
                if (file.equals(file2)) {
                    return;
                }
            }
            list.add(file);
            List list2 = (List) C0162.m1802(obj, "systemNativeLibraryDirectories").get(obj);
            if (list2 == null) {
                list2 = new ArrayList(2);
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size() + 1);
            arrayList.addAll(list);
            arrayList.addAll(list2);
            C0162.m1802(obj, "nativeLibraryPathElements").set(obj, (Object[]) C0162.m1803(obj, "makePathElements", List.class).invoke(obj, arrayList));
        }
    }

    /* renamed from: com.kuaishou.weapon.p0.ʽﹳ$ʿ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static final class C0160 {
        /* renamed from: ʼ  reason: contains not printable characters */
        public static void m1791(ClassLoader classLoader, File file) {
            String path = file.getPath();
            Field m1802 = C0162.m1802(classLoader, "libPath");
            String valueOf = String.valueOf(m1802.get(classLoader));
            m1802.set(classLoader, !TextUtils.isEmpty(valueOf) ? valueOf + ":" + path : path);
            Field m18022 = C0162.m1802(classLoader, "libraryPathElements");
            List<String> list = (List) m18022.get(classLoader);
            for (String str : list) {
                if (path.equals(str)) {
                    return;
                }
            }
            list.add(path);
            m18022.set(classLoader, list);
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static synchronized void m1781(ClassLoader classLoader, File file) {
        int i;
        synchronized (C0155.class) {
            if (file != null) {
                if (file.exists()) {
                    if ((Build.VERSION.SDK_INT == 25 && Build.VERSION.PREVIEW_SDK_INT != 0) || (i = Build.VERSION.SDK_INT) > 25) {
                        C0159.m1789(classLoader, file);
                    } else if (i == 24) {
                        C0158.m1787(classLoader, file);
                    } else if (i >= 23) {
                        C0157.m1785(classLoader, file);
                    } else if (i >= 14) {
                        C0156.m1783(classLoader, file);
                    } else {
                        C0160.m1791(classLoader, file);
                    }
                }
            }
        }
    }
}
