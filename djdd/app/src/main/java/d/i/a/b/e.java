package d.i.a.b;

import android.content.Context;
import android.os.Build;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static List<String> f9550a = new ArrayList();

    private static File a(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "libso");
        if (!file.exists()) {
            b.a(file.getAbsolutePath());
        }
        return file;
    }

    private static String a(Context context, String str, File file) {
        InputStream inputStream;
        Throwable th;
        ZipFile zipFile;
        String message;
        ZipEntry entry;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
            try {
                entry = zipFile.getEntry("lib/" + Build.CPU_ABI + com.github.mjdev.libaums.e.e.separator + System.mapLibraryName(str));
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            zipFile = null;
        }
        if (entry == null) {
            int indexOf = Build.CPU_ABI.indexOf(45);
            StringBuilder sb = new StringBuilder();
            sb.append("lib/");
            String str2 = Build.CPU_ABI;
            if (indexOf <= 0) {
                indexOf = Build.CPU_ABI.length();
            }
            sb.append(str2.substring(0, indexOf));
            sb.append(com.github.mjdev.libaums.e.e.separator);
            sb.append(System.mapLibraryName(str));
            String sb2 = sb.toString();
            ZipEntry entry2 = zipFile.getEntry(sb2);
            if (entry2 == null) {
                message = "Library entry not found:" + sb2;
                b.a((Closeable) null);
                b.a((Closeable) null);
                b.a(zipFile);
                return message;
            }
            entry = entry2;
        }
        file.createNewFile();
        inputStream = zipFile.getInputStream(entry);
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read > 0) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        b.a(file.getAbsolutePath(), 493);
                        return null;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = fileOutputStream;
                inputStream = inputStream;
                try {
                    message = th.getMessage();
                    b.a(fileOutputStream);
                    b.a(inputStream);
                    b.a(zipFile);
                    return message;
                } finally {
                    b.a(fileOutputStream);
                    b.a(inputStream);
                    b.a(zipFile);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = inputStream;
        }
    }

    public static synchronized boolean a(Context context, String str) {
        synchronized (e.class) {
            if (f9550a.contains(str)) {
                return true;
            }
            try {
                System.loadLibrary(str);
                f9550a.add(str);
            } catch (UnsatisfiedLinkError unused) {
                File b2 = b(context, str);
                if (b2 == null) {
                    return false;
                }
                if (b2.exists()) {
                    b2.delete();
                }
                if (a(context, str, b2) != null) {
                    return false;
                }
                try {
                    System.load(b2.getAbsolutePath());
                    f9550a.add(str);
                } catch (Throwable unused2) {
                    return false;
                }
            } catch (Throwable unused3) {
                return false;
            }
            return true;
        }
    }

    private static File b(Context context, String str) {
        String mapLibraryName = System.mapLibraryName(str);
        File a2 = a(context);
        if (a2 != null) {
            return new File(a2, mapLibraryName);
        }
        return null;
    }
}
