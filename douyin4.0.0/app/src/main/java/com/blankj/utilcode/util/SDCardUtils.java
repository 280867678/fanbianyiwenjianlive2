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

/* renamed from: com.blankj.utilcode.util.ar */
/* loaded from: classes.dex */
public final class SDCardUtils {
    private SDCardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30499a() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: b */
    public static String m30498b() {
        return m30499a() ? Environment.getExternalStorageDirectory().getAbsolutePath() : "";
    }

    /* renamed from: c */
    public static List<C1930a> m30497c() {
        ArrayList arrayList = new ArrayList();
        StorageManager storageManager = (StorageManager) C1973bg.m29992a().getSystemService("storage");
        if (storageManager == null) {
            return arrayList;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            List<StorageVolume> storageVolumes = storageManager.getStorageVolumes();
            try {
                Method method = StorageVolume.class.getMethod("getPath", new Class[0]);
                for (StorageVolume storageVolume : storageVolumes) {
                    arrayList.add(new C1930a((String) method.invoke(storageVolume, new Object[0]), storageVolume.getState(), storageVolume.isRemovable()));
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
                    arrayList.add(new C1930a(str, (String) method4.invoke(storageManager, str), ((Boolean) method3.invoke(obj, new Object[0])).booleanValue()));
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

    /* renamed from: d */
    public static List<String> m30496d() {
        ArrayList arrayList = new ArrayList();
        List<C1930a> c = m30497c();
        if (c == null || c.isEmpty()) {
            return arrayList;
        }
        for (C1930a aVar : c) {
            String str = aVar.f12657b;
            if (str != null && "mounted".equals(str.toLowerCase())) {
                arrayList.add(aVar.f12656a);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static long m30495e() {
        return UtilsBridge.m29874g(m30498b());
    }

    /* renamed from: f */
    public static long m30494f() {
        return UtilsBridge.m29870h(m30498b());
    }

    /* renamed from: g */
    public static long m30493g() {
        return UtilsBridge.m29874g(Environment.getDataDirectory().getAbsolutePath());
    }

    /* renamed from: h */
    public static long m30492h() {
        return UtilsBridge.m29870h(Environment.getDataDirectory().getAbsolutePath());
    }

    /* compiled from: SDCardUtils.java */
    /* renamed from: com.blankj.utilcode.util.ar$a */
    /* loaded from: classes.dex */
    public static class C1930a {

        /* renamed from: a */
        private String f12656a;

        /* renamed from: b */
        private String f12657b;

        /* renamed from: c */
        private boolean f12658c;

        /* renamed from: d */
        private long f12659d;

        /* renamed from: e */
        private long f12660e;

        C1930a(String str, String str2, boolean z) {
            this.f12656a = str;
            this.f12657b = str2;
            this.f12658c = z;
            this.f12659d = UtilsBridge.m29874g(str);
            this.f12660e = UtilsBridge.m29870h(str);
        }

        /* renamed from: a */
        public String m30491a() {
            return this.f12656a;
        }

        /* renamed from: b */
        public String m30489b() {
            return this.f12657b;
        }

        /* renamed from: c */
        public boolean m30487c() {
            return this.f12658c;
        }

        /* renamed from: d */
        public long m30486d() {
            return this.f12659d;
        }

        /* renamed from: e */
        public long m30485e() {
            return this.f12660e;
        }

        public String toString() {
            return "SDCardInfo {path = " + this.f12656a + ", state = " + this.f12657b + ", isRemovable = " + this.f12658c + ", totalSize = " + Formatter.formatFileSize(C1973bg.m29992a(), this.f12659d) + ", availableSize = " + Formatter.formatFileSize(C1973bg.m29992a(), this.f12660e) + '}';
        }
    }
}
