package cn.jpush.android.p141ad;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: cn.jpush.android.ad.c */
/* loaded from: classes.dex */
public class C1324c {
    /* renamed from: a */
    public static File m18618a(Context context, String str) {
        File filesDir;
        if (context != null && (filesDir = context.getFilesDir()) != null) {
            return new File(filesDir, str);
        }
        Logger.m18388w("FileUtils", "can't get file :" + str);
        return null;
    }

    /* renamed from: a */
    public static Object m18615a(File file) {
        Throwable th;
        ObjectInputStream objectInputStream = null;
        if (file == null || !file.exists() || file.isDirectory()) {
            return null;
        }
        try {
            ObjectInputStream objectInputStream2 = new ObjectInputStream(new FileInputStream(file));
            try {
                Object readObject = objectInputStream2.readObject();
                C1333i.m18578a((Closeable) objectInputStream2);
                return readObject;
            } catch (Throwable th2) {
                th = th2;
                objectInputStream = objectInputStream2;
                C1333i.m18578a((Closeable) objectInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static String m18617a(Context context, String str, int i) {
        String str2;
        File file = null;
        if (context == null) {
            return null;
        }
        try {
            if (C1320a.m18677a()) {
                String str3 = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + File.separator + str + File.separator;
                File file2 = new File(str3);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                str2 = str3;
                file = file2;
            } else {
                str2 = m18610b(context, str + File.separator);
            }
            m18616a(context, str, i, file);
            return str2;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    private static void m18616a(Context context, String str, int i, File file) {
        File[] listFiles;
        if (file == null) {
            file = m18618a(context, str);
        }
        if (file != null && file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length > i) {
            Arrays.sort(listFiles, new Comparator<File>() { // from class: cn.jpush.android.ad.c.1
                /* renamed from: a */
                public int compare(File file2, File file3) {
                    if (file2.lastModified() > file3.lastModified()) {
                        return -1;
                    }
                    return file2.lastModified() < file3.lastModified() ? 1 : 0;
                }
            });
            m18604c(listFiles[listFiles.length - 1]);
        }
    }

    /* renamed from: a */
    public static boolean m18614a(File file, Object obj) {
        Throwable th;
        if (file == null || file.isDirectory()) {
            Logger.m18388w("FileUtils", "file should not be null or a directory");
            return false;
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            m18609b(file);
            objectOutputStream = new ObjectOutputStream(new FileOutputStream(file));
            try {
                objectOutputStream.writeObject(obj);
                return true;
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream = objectOutputStream;
                try {
                    Logger.m18388w("FileUtils", "save to file exception:" + th + " path = " + file.getAbsolutePath());
                    return false;
                } finally {
                    C1333i.m18578a(objectOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static boolean m18613a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new File(str).exists();
        } catch (Throwable th) {
            Logger.m18388w("FileUtils", "FileUtils e:" + th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m18612a(String str, String str2) {
        byte[] bytes;
        if (str2 != null) {
            try {
                bytes = str2.getBytes("UTF-8");
            } catch (Exception e) {
                Logger.m18388w("FileUtils", "getBytes exception:" + e);
                return false;
            }
        } else {
            bytes = null;
        }
        return m18606b(str, bytes);
    }

    /* renamed from: a */
    public static boolean m18611a(String str, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        return m18606b(str, bArr);
    }

    /* renamed from: b */
    public static String m18610b(Context context, String str) {
        try {
            File a = m18618a(context, str);
            if (a == null) {
                Logger.m18388w("FileUtils", str + " can't be null");
                return "";
            }
            if (a.isFile()) {
                a.delete();
            }
            if (!a.exists()) {
                a.mkdirs();
            }
            return a.getAbsolutePath() + File.separator;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m18608b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int indexOf = str.indexOf("?");
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
        }
        return str.substring(str.lastIndexOf("/") + 1);
    }

    /* renamed from: b */
    public static void m18609b(File file) {
        if (file != null && !file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m18607b(String str, String str2) {
        Logger.m18390v("FileUtils", "action:createHtmlFile - filePath:" + str + ", content:" + str2);
        if (!TextUtils.isEmpty(str2)) {
            return m18612a(str, str2);
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m18606b(String str, byte[] bArr) {
        Throwable th;
        Exception e;
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                m18609b(file);
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(bArr);
            C1333i.m18578a(fileOutputStream);
            return true;
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Logger.m18388w("FileUtils", "save to file exception:" + e + " path = " + str);
            C1333i.m18578a(fileOutputStream2);
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            C1333i.m18578a(fileOutputStream2);
            throw th;
        }
    }

    /* renamed from: c */
    public static String m18605c(Context context, String str) {
        try {
            if (C1320a.m18677a()) {
                String str2 = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + File.separator + str + File.separator;
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                return str2;
            }
            m18616a(context, "rich", 10, null);
            return m18610b(context, "rich" + File.separator + str);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m18604c(File file) {
        try {
            if (!file.exists()) {
                return false;
            }
            if (file.isFile()) {
                return file.delete();
            }
            String[] list = file.list();
            if (list != null) {
                for (String str : list) {
                    File file2 = new File(file, str);
                    if (file2.isDirectory()) {
                        m18604c(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
            return file.delete();
        } catch (Exception unused) {
            Logger.m18396e("FileUtils", "Delete dir error");
            return false;
        }
    }

    /* renamed from: d */
    public static String m18603d(Context context, String str) {
        try {
            if (!C1320a.m18677a()) {
                return "";
            }
            String str2 = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + File.separator + str;
            if (new File(str2).exists()) {
                return str2;
            }
            Logger.m18387ww("FileUtils", "Can't find developer picture resource in SDCard.");
            return "";
        } catch (Throwable th) {
            Logger.m18387ww("FileUtils", "Get developer picture resource failed.");
            th.printStackTrace();
            return "";
        }
    }
}
