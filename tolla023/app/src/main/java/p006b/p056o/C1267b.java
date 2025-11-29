package p006b.p056o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.umeng.umcrash.UMCrash;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* renamed from: b.o.b */
/* loaded from: classes.dex */
final class C1267b implements Closeable {

    /* renamed from: a */
    private final File f6087a;

    /* renamed from: b */
    private final long f6088b;

    /* renamed from: c */
    private final File f6089c;

    /* renamed from: d */
    private final RandomAccessFile f6090d;

    /* renamed from: e */
    private final FileChannel f6091e;

    /* renamed from: f */
    private final FileLock f6092f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.o.b$a */
    /* loaded from: classes.dex */
    public class C1268a implements FileFilter {
        C1268a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.o.b$b */
    /* loaded from: classes.dex */
    public static class C1269b extends File {

        /* renamed from: a */
        public long f6094a = -1;

        public C1269b(File file, String str) {
            super(file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1267b(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f6087a = file;
        this.f6089c = file2;
        this.f6088b = m22172F(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f6090d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f6091e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f6092f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e) {
                e = e;
                m22165d(this.f6091e);
                throw e;
            } catch (Error e2) {
                e = e2;
                m22165d(this.f6091e);
                throw e;
            } catch (RuntimeException e3) {
                e = e3;
                m22165d(this.f6091e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e4) {
            m22165d(this.f6090d);
            throw e4;
        }
    }

    /* renamed from: D */
    private static SharedPreferences m22174D(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    /* renamed from: E */
    private static long m22173E(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    /* renamed from: F */
    private static long m22172F(File file) {
        long m22161c = C1270c.m22161c(file);
        return m22161c == -1 ? m22161c - 1 : m22161c;
    }

    /* renamed from: G */
    private static boolean m22171G(Context context, File file, long j, String str) {
        SharedPreferences m22174D = m22174D(context);
        if (m22174D.getLong(str + UMCrash.SP_KEY_TIMESTAMP, -1L) == m22173E(file)) {
            if (m22174D.getLong(str + "crc", -1L) == j) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I */
    private List<C1269b> m22169I(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f6087a.getName() + ".classes";
        SharedPreferences m22174D = m22174D(context);
        int i = m22174D.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            C1269b c1269b = new C1269b(this.f6089c, str2 + i2 + ".zip");
            if (!c1269b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c1269b.getPath() + "'");
            }
            c1269b.f6094a = m22172F(c1269b);
            long j = m22174D.getLong(str + "dex.crc." + i2, -1L);
            long j2 = m22174D.getLong(str + "dex.time." + i2, -1L);
            long lastModified = c1269b.lastModified();
            if (j2 == lastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = m22174D;
                if (j == c1269b.f6094a) {
                    arrayList.add(c1269b);
                    i2++;
                    m22174D = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c1269b + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + c1269b.f6094a);
        }
        return arrayList;
    }

    /* renamed from: J */
    private List<C1269b> m22168J() {
        boolean z;
        String str = this.f6087a.getName() + ".classes";
        m22166b();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f6087a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i = 2;
            while (entry != null) {
                C1269b c1269b = new C1269b(this.f6089c, str + i + ".zip");
                arrayList.add(c1269b);
                Log.i("MultiDex", "Extraction is needed for file " + c1269b);
                int i2 = 0;
                boolean z2 = false;
                while (i2 < 3 && !z2) {
                    int i3 = i2 + 1;
                    m22164n(zipFile, entry, c1269b, str);
                    try {
                        c1269b.f6094a = m22172F(c1269b);
                        z = true;
                    } catch (IOException e) {
                        Log.w("MultiDex", "Failed to read crc from " + c1269b.getAbsolutePath(), e);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c1269b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c1269b.length());
                    sb.append(" - crc: ");
                    sb.append(c1269b.f6094a);
                    Log.i("MultiDex", sb.toString());
                    if (!z) {
                        c1269b.delete();
                        if (c1269b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c1269b.getPath() + "'");
                        }
                    }
                    z2 = z;
                    i2 = i3;
                }
                if (!z2) {
                    throw new IOException("Could not create zip file " + c1269b.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
                i++;
                entry = zipFile.getEntry("classes" + i + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w("MultiDex", "Failed to close resource", e2);
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException e3) {
                Log.w("MultiDex", "Failed to close resource", e3);
            }
            throw th;
        }
    }

    /* renamed from: K */
    private static void m22167K(Context context, String str, long j, long j2, List<C1269b> list) {
        SharedPreferences.Editor edit = m22174D(context).edit();
        edit.putLong(str + UMCrash.SP_KEY_TIMESTAMP, j);
        edit.putLong(str + "crc", j2);
        edit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (C1269b c1269b : list) {
            edit.putLong(str + "dex.crc." + i, c1269b.f6094a);
            edit.putLong(str + "dex.time." + i, c1269b.lastModified());
            i++;
        }
        edit.commit();
    }

    /* renamed from: b */
    private void m22166b() {
        File[] listFiles = this.f6089c.listFiles(new C1268a());
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f6089c.getPath() + ").");
            return;
        }
        for (File file : listFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (!file.delete()) {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            } else {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            }
        }
    }

    /* renamed from: d */
    private static void m22165d(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("MultiDex", "Failed to close resource", e);
        }
    }

    /* renamed from: n */
    private static void m22164n(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (!createTempFile.setReadOnly()) {
                throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
            }
            Log.i("MultiDex", "Renaming to " + file.getPath());
            if (createTempFile.renameTo(file)) {
                return;
            }
            throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
        } finally {
            m22165d(inputStream);
            createTempFile.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public List<? extends File> m22170H(Context context, String str, boolean z) {
        List<C1269b> list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f6087a.getPath() + ", " + z + ", " + str + ")");
        if (this.f6092f.isValid()) {
            if (!z && !m22171G(context, this.f6087a, this.f6088b, str)) {
                try {
                    list = m22169I(context, str);
                } catch (IOException e) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                }
                Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
                return list;
            }
            Log.i("MultiDex", z ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
            List<C1269b> m22168J = m22168J();
            m22167K(context, str, m22173E(this.f6087a), this.f6088b, m22168J);
            list = m22168J;
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6092f.release();
        this.f6091e.close();
        this.f6090d.close();
    }
}
