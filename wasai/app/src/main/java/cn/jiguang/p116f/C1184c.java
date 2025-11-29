package cn.jiguang.p116f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.p097bc.C1037c;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.LinkedList;

/* renamed from: cn.jiguang.f.c */
/* loaded from: classes.dex */
public class C1184c {

    /* renamed from: cn.jiguang.f.c$a */
    /* loaded from: classes.dex */
    public static class C1185a implements FileFilter {

        /* renamed from: a */
        public static final C1185a f6125a = new C1185a(true, false);

        /* renamed from: b */
        public static final C1185a f6126b = new C1185a(false, true);

        /* renamed from: c */
        private final boolean f6127c;

        /* renamed from: d */
        private final boolean f6128d;

        /* renamed from: e */
        private final String f6129e;

        /* renamed from: f */
        private final int f6130f;

        public C1185a(boolean z, boolean z2) {
            this.f6127c = z;
            this.f6128d = z2;
            this.f6129e = null;
            this.f6130f = 0;
        }

        public C1185a(boolean z, boolean z2, String str, int i) {
            this.f6129e = str;
            this.f6130f = i;
            this.f6127c = z;
            this.f6128d = z2;
        }

        /* renamed from: a */
        public static C1185a m19445a(String str) {
            return new C1185a(false, true, str, 3);
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (this.f6127c && !file.isFile()) {
                return false;
            }
            if (this.f6128d && !file.isDirectory()) {
                return false;
            }
            if (TextUtils.isEmpty(this.f6129e)) {
                return true;
            }
            switch (this.f6130f) {
                case 1:
                    return file.getName().startsWith(this.f6129e);
                case 2:
                    return file.getName().endsWith(this.f6129e);
                case 3:
                    return file.getName().equals(this.f6129e);
                case 4:
                    return file.getName().contains(this.f6129e);
                default:
                    return false;
            }
        }
    }

    /* renamed from: a */
    public static File m19460a(Context context, String str) {
        File filesDir;
        if (context != null && (filesDir = context.getFilesDir()) != null) {
            return new File(filesDir, str);
        }
        C1037c.m20337g("FileUtils", "can't get file :" + str);
        return null;
    }

    /* renamed from: a */
    public static File m19452a(File[] fileArr) {
        File file = null;
        if (!(fileArr == null || fileArr.length == 0)) {
            for (File file2 : fileArr) {
                if (file2.lastModified() > (file != null ? file.lastModified() : 0L)) {
                    file = file2;
                }
            }
        }
        return file;
    }

    /* renamed from: a */
    public static String m19454a(InputStream inputStream) {
        byte[] b = m19449b(inputStream);
        if (b == null) {
            return null;
        }
        try {
            return new String(b, "UTF-8");
        } catch (Throwable th) {
            Log.d("FileUtils", "can't encoding, give up read :" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m19458a(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    file.delete();
                    C1037c.m20344c("FileUtils", "delete File:" + file.getPath());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m19459a(Context context, String str, String str2) {
        return m19457a(m19460a(context, str), str2);
    }

    /* renamed from: a */
    public static boolean m19457a(File file, String str) {
        String str2;
        String str3;
        Throwable th;
        if (file == null || file.isDirectory()) {
            str2 = "FileUtils";
            str3 = "file should not be null or a directory";
        } else if (TextUtils.isEmpty(str)) {
            str2 = "FileUtils";
            str3 = "append data should not be empty";
        } else {
            FileWriter fileWriter = null;
            try {
                m19451b(file);
                fileWriter = new FileWriter(file, true);
                try {
                    fileWriter.write(str);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter = fileWriter;
                    try {
                        C1037c.m20337g("FileUtils", "append to file exception:" + th + " path = " + file.getAbsolutePath());
                        return false;
                    } finally {
                        C1191i.m19397a(fileWriter);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        C1037c.m20337g(str2, str3);
        return false;
    }

    /* renamed from: a */
    public static boolean m19456a(File file, byte[] bArr) {
        Throwable th;
        if (file == null || file.isDirectory()) {
            C1037c.m20337g("FileUtils", "file should not be null or a directory");
            return false;
        }
        FileOutputStream fileOutputStream = null;
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1037c.m20337g("FileUtils", "save to file exception:" + th + " path = " + file.getAbsolutePath());
                    return false;
                } finally {
                    C1191i.m19397a(fileOutputStream);
                }
            }
        }
        m19451b(file);
        fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            return true;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = fileOutputStream;
            C1037c.m20337g("FileUtils", "save to file exception:" + th + " path = " + file.getAbsolutePath());
            return false;
        }
    }

    /* renamed from: a */
    public static File[] m19455a(File file, FileFilter... fileFilterArr) {
        if (file == null || !file.exists() || !file.isDirectory()) {
            return null;
        }
        if (fileFilterArr == null || fileFilterArr.length == 0 || (fileFilterArr.length == 1 && fileFilterArr[0] == null)) {
            return file.listFiles();
        }
        if (fileFilterArr.length == 1) {
            return file.listFiles(fileFilterArr[0]);
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(file);
        int length = fileFilterArr.length;
        LinkedList<File> linkedList2 = linkedList;
        int i = 0;
        while (i < length) {
            FileFilter fileFilter = fileFilterArr[i];
            LinkedList linkedList3 = new LinkedList();
            for (File file2 : linkedList2) {
                File[] listFiles = fileFilter != null ? file2.listFiles(fileFilter) : file2.listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    Collections.addAll(linkedList3, listFiles);
                }
            }
            if (linkedList3.isEmpty()) {
                return null;
            }
            i++;
            linkedList2 = linkedList3;
        }
        return (File[]) linkedList2.toArray(new File[0]);
    }

    /* renamed from: a */
    public static File[] m19453a(String str, FileFilter... fileFilterArr) {
        try {
            return m19455a(new File(str), fileFilterArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m19451b(File file) {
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
    public static boolean m19450b(File file, String str) {
        byte[] bytes;
        if (str != null) {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Throwable th) {
                C1037c.m20337g("FileUtils", "getBytes exception:" + th);
                return false;
            }
        } else {
            bytes = null;
        }
        return m19456a(file, bytes);
    }

    /* renamed from: b */
    public static byte[] m19449b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            return C1191i.m19396a(inputStream);
        } catch (Throwable th) {
            Log.d("FileUtils", "can't read, give up read. e:" + th);
            return null;
        }
    }

    /* renamed from: c */
    public static byte[] m19448c(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        if (file == null || !file.exists() || file.isDirectory()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                return C1191i.m19396a((InputStream) fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1037c.m20344c("FileUtils", "can't read, give up read. e:" + th);
                    return null;
                } finally {
                    C1191i.m19397a((Closeable) fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* renamed from: d */
    public static String m19447d(File file) {
        byte[] c = m19448c(file);
        if (c == null) {
            return null;
        }
        try {
            return new String(c, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C1037c.m20344c("FileUtils", "can't encoding, give up read :" + e);
            return null;
        }
    }

    /* renamed from: e */
    public static void m19446e(File file) {
        File[] listFiles;
        if (file != null && file.exists()) {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    m19446e(file2);
                    file2.delete();
                }
            }
            file.delete();
        }
    }
}
