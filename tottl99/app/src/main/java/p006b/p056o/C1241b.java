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
final class C1241b implements Closeable {

    /* renamed from: a */
    private final File f6096a;

    /* renamed from: b */
    private final long f6097b;

    /* renamed from: c */
    private final File f6098c;

    /* renamed from: d */
    private final RandomAccessFile f6099d;

    /* renamed from: e */
    private final FileChannel f6100e;

    /* renamed from: f */
    private final FileLock f6101f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.o.b$a */
    /* loaded from: classes.dex */
    public class C1242a implements FileFilter {
        C1242a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.o.b$b */
    /* loaded from: classes.dex */
    public static class C1243b extends File {

        /* renamed from: a */
        public long f6103a = -1;

        public C1243b(File file, String str) {
            super(file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1241b(File file, File file2) {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f6096a = file;
        this.f6098c = file2;
        this.f6097b = m6810D(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f6099d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f6100e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f6101f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e) {
                e = e;
                m6816d(this.f6100e);
                throw e;
            } catch (Error e2) {
                e = e2;
                m6816d(this.f6100e);
                throw e;
            } catch (RuntimeException e3) {
                e = e3;
                m6816d(this.f6100e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e4) {
            m6816d(this.f6099d);
            throw e4;
        }
    }

    /* renamed from: B */
    private static SharedPreferences m6808B(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    /* renamed from: C */
    private static long m6809C(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    /* renamed from: D */
    private static long m6810D(File file) {
        long m6821c = C1244c.m6821c(file);
        return m6821c == -1 ? m6821c - 1 : m6821c;
    }

    /* renamed from: E */
    private static boolean m6811E(Context context, File file, long j, String str) {
        SharedPreferences m6808B = m6808B(context);
        if (m6808B.getLong(str + UMCrash.SP_KEY_TIMESTAMP, -1L) == m6809C(file)) {
            if (m6808B.getLong(str + "crc", -1L) == j) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    private List<C1243b> m6812G(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f6096a.getName() + ".classes";
        SharedPreferences m6808B = m6808B(context);
        int i = m6808B.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            C1243b c1243b = new C1243b(this.f6098c, str2 + i2 + ".zip");
            if (!c1243b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c1243b.getPath() + "'");
            }
            c1243b.f6103a = m6810D(c1243b);
            long j = m6808B.getLong(str + "dex.crc." + i2, -1L);
            long j2 = m6808B.getLong(str + "dex.time." + i2, -1L);
            long lastModified = c1243b.lastModified();
            if (j2 == lastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = m6808B;
                if (j == c1243b.f6103a) {
                    arrayList.add(c1243b);
                    i2++;
                    m6808B = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c1243b + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + c1243b.f6103a);
        }
        return arrayList;
    }

    /* renamed from: H */
    private List<C1243b> m6813H() {
        boolean z;
        String str = this.f6096a.getName() + ".classes";
        m6815b();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f6096a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i = 2;
            while (entry != null) {
                C1243b c1243b = new C1243b(this.f6098c, str + i + ".zip");
                arrayList.add(c1243b);
                Log.i("MultiDex", "Extraction is needed for file " + c1243b);
                int i2 = 0;
                boolean z2 = false;
                while (i2 < 3 && !z2) {
                    int i3 = i2 + 1;
                    m6817l(zipFile, entry, c1243b, str);
                    try {
                        c1243b.f6103a = m6810D(c1243b);
                        z = true;
                    } catch (IOException e) {
                        Log.w("MultiDex", "Failed to read crc from " + c1243b.getAbsolutePath(), e);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c1243b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c1243b.length());
                    sb.append(" - crc: ");
                    sb.append(c1243b.f6103a);
                    Log.i("MultiDex", sb.toString());
                    if (!z) {
                        c1243b.delete();
                        if (c1243b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c1243b.getPath() + "'");
                        }
                    }
                    z2 = z;
                    i2 = i3;
                }
                if (!z2) {
                    throw new IOException("Could not create zip file " + c1243b.getAbsolutePath() + " for secondary dex (" + i + ")");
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

    /* renamed from: I */
    private static void m6814I(Context context, String str, long j, long j2, List<C1243b> list) {
        SharedPreferences.Editor edit = m6808B(context).edit();
        edit.putLong(str + UMCrash.SP_KEY_TIMESTAMP, j);
        edit.putLong(str + "crc", j2);
        edit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (C1243b c1243b : list) {
            edit.putLong(str + "dex.crc." + i, c1243b.f6103a);
            edit.putLong(str + "dex.time." + i, c1243b.lastModified());
            i++;
        }
        edit.commit();
    }

    /* renamed from: b */
    private void m6815b() {
        File[] listFiles = this.f6098c.listFiles(new C1242a());
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f6098c.getPath() + ").");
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
    private static void m6816d(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("MultiDex", "Failed to close resource", e);
        }
    }

    /* renamed from: l */
    private static void m6817l(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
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
            m6816d(inputStream);
            createTempFile.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public List<? extends File> mo6363F(Context context, String str, boolean z) {
        List<C1243b> list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f6096a.getPath() + ", " + z + ", " + str + ")");
        if (this.f6101f.isValid()) {
            if (!z && !m6811E(context, this.f6096a, this.f6097b, str)) {
                try {
                    list = m6812G(context, str);
                } catch (IOException e) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                }
                Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
                return list;
            }
            Log.i("MultiDex", z ? "Forced extraction must be performed." : "Detected that extraction must be performed.");
            List<C1243b> m6813H = m6813H();
            m6814I(context, str, m6809C(this.f6096a), this.f6097b, m6813H);
            list = m6813H;
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6101f.release();
        this.f6100e.close();
        this.f6099d.close();
    }
}
