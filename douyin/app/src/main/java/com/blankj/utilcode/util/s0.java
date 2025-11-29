package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.format.Formatter;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SDCardUtils.java */
/* loaded from: classes.dex */
public final class s0 {

    /* compiled from: SDCardUtils.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f3625a;

        /* renamed from: b  reason: collision with root package name */
        private String f3626b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3627c;

        /* renamed from: d  reason: collision with root package name */
        private long f3628d;
        private long e;

        a(String str, String str2, boolean z) {
            this.f3625a = str;
            this.f3626b = str2;
            this.f3627c = z;
            this.f3628d = i1.f(str);
            this.e = i1.e(str);
        }

        public String c() {
            return this.f3626b;
        }

        public long d() {
            return this.f3628d;
        }

        public boolean e() {
            return this.f3627c;
        }

        public String toString() {
            return "SDCardInfo {path = " + this.f3625a + ", state = " + this.f3626b + ", isRemovable = " + this.f3627c + ", totalSize = " + Formatter.formatFileSize(g1.a(), this.f3628d) + ", availableSize = " + Formatter.formatFileSize(g1.a(), this.e) + '}';
        }

        public long a() {
            return this.e;
        }

        public String b() {
            return this.f3625a;
        }
    }

    private s0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static long a() {
        return i1.e(g());
    }

    public static long b() {
        return i1.f(g());
    }

    public static long c() {
        return i1.e(Environment.getDataDirectory().getAbsolutePath());
    }

    public static long d() {
        return i1.f(Environment.getDataDirectory().getAbsolutePath());
    }

    public static List<String> e() {
        ArrayList arrayList = new ArrayList();
        List<a> f = f();
        if (f != null && !f.isEmpty()) {
            for (a aVar : f) {
                String str = aVar.f3626b;
                if (str != null && "mounted".equals(str.toLowerCase())) {
                    arrayList.add(aVar.f3625a);
                }
            }
        }
        return arrayList;
    }

    public static List<a> f() {
        ArrayList arrayList = new ArrayList();
        StorageManager storageManager = (StorageManager) g1.a().getSystemService("storage");
        if (storageManager == null) {
            return arrayList;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            List<StorageVolume> storageVolumes = storageManager.getStorageVolumes();
            try {
                Method method = StorageVolume.class.getMethod("getPath", new Class[0]);
                for (StorageVolume storageVolume : storageVolumes) {
                    arrayList.add(new a((String) method.invoke(storageVolume, new Object[0]), storageVolume.getState(), storageVolume.isRemovable()));
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        } else {
            try {
                Class<?> cls = Class.forName("android.os.storage.StorageVolume");
                Method method2 = cls.getMethod("getPath", new Class[0]);
                Method method3 = cls.getMethod("isRemovable", new Class[0]);
                Method method4 = StorageManager.class.getMethod("getVolumeState", String.class);
                Object invoke = StorageManager.class.getMethod("getVolumeList", new Class[0]).invoke(storageManager, new Object[0]);
                int length = Array.getLength(invoke);
                for (int i = 0; i < length; i++) {
                    Object obj = Array.get(invoke, i);
                    String str = (String) method2.invoke(obj, new Object[0]);
                    arrayList.add(new a(str, (String) method4.invoke(storageManager, str), ((Boolean) method3.invoke(obj, new Object[0])).booleanValue()));
                }
            } catch (ClassNotFoundException e4) {
                e4.printStackTrace();
            } catch (IllegalAccessException e5) {
                e5.printStackTrace();
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            } catch (InvocationTargetException e7) {
                e7.printStackTrace();
            }
        }
        return arrayList;
    }

    public static String g() {
        return h() ? Environment.getExternalStorageDirectory().getAbsolutePath() : "";
    }

    public static boolean h() {
        return "mounted".equals(Environment.getExternalStorageState());
    }
}
