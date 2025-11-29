package com.android.p331dx;

import com.lody.virtual.p369os.VUserHandle;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* renamed from: com.android.dx.AppDataDirGuesser */
/* loaded from: classes.dex */
public class AppDataDirGuesser {
    /* renamed from: d */
    public static String m35135d(String str) {
        if (str.contains("DexPathList")) {
            return m35133f(str);
        }
        return m35134e(str);
    }

    /* renamed from: e */
    public static String m35134e(String str) {
        int lastIndexOf = str.lastIndexOf(91);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        int indexOf = str.indexOf(93);
        return indexOf == -1 ? str : str.substring(0, indexOf);
    }

    /* renamed from: f */
    public static String m35133f(String str) {
        int indexOf = str.indexOf("DexPathList") + 11;
        if (str.length() <= indexOf + 4) {
            return str;
        }
        String substring = str.substring(indexOf);
        int indexOf2 = substring.indexOf(93);
        if (!(substring.charAt(0) == '[' && substring.charAt(1) == '[' && indexOf2 >= 0)) {
            return str;
        }
        String[] split = substring.substring(2, indexOf2).split(",");
        for (int i = 0; i < split.length; i++) {
            int indexOf3 = split[i].indexOf(34);
            int lastIndexOf = split[i].lastIndexOf(34);
            if (indexOf3 > 0 && indexOf3 < lastIndexOf) {
                split[i] = split[i].substring(indexOf3 + 1, lastIndexOf);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            if (sb.length() > 0) {
                sb.append(':');
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: g */
    public static String[] m35132g(String str) {
        if (str.startsWith("dexPath=")) {
            int indexOf = str.indexOf(44);
            str = indexOf == -1 ? str.substring(8) : str.substring(8, indexOf);
        }
        return str.split(":");
    }

    /* renamed from: a */
    public final String m35142a(ClassLoader classLoader, Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField("path");
            declaredField.setAccessible(true);
            return (String) declaredField.get(classLoader);
        } catch (ClassCastException | IllegalAccessException | NoSuchFieldException unused) {
            return m35135d(classLoader.toString());
        }
    }

    /* renamed from: b */
    public File m35140b() {
        try {
            ClassLoader c = m35137c();
            Class<?> cls = Class.forName("dalvik.system.PathClassLoader");
            cls.cast(c);
            File[] b = m35138b(m35142a(c, cls));
            if (b.length > 0) {
                return b[0];
            }
            return null;
        } catch (ClassCastException | ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final ClassLoader m35137c() {
        return AppDataDirGuesser.class.getClassLoader();
    }

    /* renamed from: c */
    public File m35136c(String str) {
        Integer a = m35144a();
        if (a == null) {
            return null;
        }
        return m35141a(String.format("/data/user/%d/%s", Integer.valueOf(a.intValue() / VUserHandle.PER_USER_RANGE), str));
    }

    /* renamed from: a */
    public boolean m35143a(File file) {
        return file.exists();
    }

    /* renamed from: a */
    public Integer m35144a() {
        try {
            return (Integer) Class.forName("android.os.Process").getMethod("myUid", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public File[] m35138b(String str) {
        String[] g;
        int lastIndexOf;
        ArrayList arrayList = new ArrayList();
        for (String str2 : m35132g(str)) {
            if (str2.startsWith("/data/app/") && (lastIndexOf = str2.lastIndexOf(".apk")) == str2.length() - 4) {
                int indexOf = str2.indexOf("-");
                if (indexOf != -1) {
                    lastIndexOf = indexOf;
                }
                String substring = str2.substring(10, lastIndexOf);
                File a = m35141a("/data/data/" + substring);
                if (a == null) {
                    a = m35136c(substring);
                }
                if (a != null) {
                    File file = new File(a, "cache");
                    if ((m35143a(file) || file.mkdir()) && m35139b(file)) {
                        arrayList.add(file);
                    }
                }
            }
        }
        return (File[]) arrayList.toArray(new File[arrayList.size()]);
    }

    /* renamed from: a */
    public final File m35141a(String str) {
        File file = new File(str);
        if (m35139b(file)) {
            return file;
        }
        return null;
    }

    /* renamed from: b */
    public boolean m35139b(File file) {
        return file.isDirectory() && file.canWrite();
    }
}
