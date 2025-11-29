package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.github.mjdev.libaums.e.e;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: ReLinker.java */
/* loaded from: classes.dex */
class r {

    /* renamed from: a  reason: collision with root package name */
    private static final String f13223a = System.mapLibraryName("pl_droidsonroids_gif");

    /* renamed from: b  reason: collision with root package name */
    private static final String f13224b = "lib";

    /* renamed from: c  reason: collision with root package name */
    private static final int f13225c = 5;

    /* renamed from: d  reason: collision with root package name */
    private static final int f13226d = 8192;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReLinker.java */
    /* loaded from: classes.dex */
    public static class a implements FilenameFilter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f13227a;

        a(String str) {
            this.f13227a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(r.f13223a) || str.startsWith(this.f13227a);
        }
    }

    private r() {
    }

    private static File b(Context context) {
        Throwable th;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        Throwable th2;
        String str = f13223a + b.VERSION_NAME;
        int i2 = 0;
        File file = new File(context.getDir(f13224b, 0), str);
        if (file.isFile()) {
            return file;
        }
        File file2 = new File(context.getCacheDir(), str);
        if (file2.isFile()) {
            return file2;
        }
        a aVar = new a(System.mapLibraryName("pl_droidsonroids_gif_surface"));
        a(file, aVar);
        a(file2, aVar);
        File file3 = new File(context.getApplicationInfo().sourceDir);
        FileOutputStream fileOutputStream2 = null;
        try {
            zipFile = a(file3);
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= 5) {
                    break;
                }
                try {
                    ZipEntry a2 = a(zipFile);
                    if (a2 != null) {
                        try {
                            inputStream = zipFile.getInputStream(a2);
                            try {
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    a(inputStream, fileOutputStream);
                                    a(inputStream);
                                    a(fileOutputStream);
                                    b(file);
                                    break;
                                } catch (IOException unused) {
                                    if (i3 > 2) {
                                        file = file2;
                                    }
                                    a(inputStream);
                                    a(fileOutputStream);
                                    i2 = i3;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    fileOutputStream2 = fileOutputStream;
                                    a(inputStream);
                                    a(fileOutputStream2);
                                    throw th2;
                                }
                            } catch (IOException unused2) {
                                fileOutputStream = null;
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        } catch (IOException unused3) {
                            inputStream = null;
                            fileOutputStream = null;
                        } catch (Throwable th5) {
                            th2 = th5;
                            inputStream = null;
                        }
                    } else {
                        throw new IllegalStateException("Library " + f13223a + " for supported ABIs not found in APK file");
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                a(inputStream);
                a(fileOutputStream);
                i2 = i3;
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused5) {
                }
            }
            return file;
        } catch (Throwable th7) {
            th = th7;
            zipFile = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public static void a(Context context) {
        synchronized (r.class) {
            System.load(b(context).getAbsolutePath());
        }
    }

    private static ZipEntry a(ZipFile zipFile) {
        for (String str : b()) {
            ZipEntry a2 = a(zipFile, str);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    private static ZipEntry a(ZipFile zipFile, String str) {
        return zipFile.getEntry("lib/" + str + e.separator + f13223a);
    }

    private static ZipFile a(File file) {
        ZipFile zipFile;
        int i2 = 0;
        while (true) {
            i2++;
            if (i2 >= 5) {
                zipFile = null;
                break;
            }
            try {
                zipFile = new ZipFile(file, 1);
                break;
            } catch (IOException unused) {
            }
        }
        if (zipFile != null) {
            return zipFile;
        }
        throw new IllegalStateException("Could not open APK file: " + file.getAbsolutePath());
    }

    private static void a(File file, FilenameFilter filenameFilter) {
        File[] listFiles = file.getParentFile().listFiles(filenameFilter);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    private static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static String[] b() {
        return Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    @SuppressLint({"SetWorldReadable"})
    private static void b(File file) {
        file.setReadable(true, false);
        file.setExecutable(true, false);
        file.setWritable(true);
    }
}
