package android.support.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.multidex.b */
/* loaded from: classes.dex */
public final class MultiDexExtractor implements Closeable {

    /* renamed from: a */
    private final File f1525a;

    /* renamed from: b */
    private final long f1526b;

    /* renamed from: c */
    private final File f1527c;

    /* renamed from: d */
    private final RandomAccessFile f1528d;

    /* renamed from: e */
    private final FileChannel f1529e;

    /* renamed from: f */
    private final FileLock f1530f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiDexExtractor.java */
    /* renamed from: android.support.multidex.b$a */
    /* loaded from: classes.dex */
    public static class C0230a extends File {

        /* renamed from: a */
        public long f1532a = -1;

        public C0230a(File file, String str) {
            super(file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiDexExtractor(File file, File file2) throws IOException {
        Throwable e;
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f1525a = file;
        this.f1527c = file2;
        this.f1526b = m24899b(file);
        File file3 = new File(file2, "MultiDex.lock");
        this.f1528d = new RandomAccessFile(file3, "rw");
        try {
            this.f1529e = this.f1528d.getChannel();
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f1530f = this.f1529e.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                m24903a(this.f1529e);
                throw e;
            } catch (Error e3) {
                e = e3;
                m24903a(this.f1529e);
                throw e;
            } catch (RuntimeException e4) {
                e = e4;
                m24903a(this.f1529e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e5) {
            m24903a(this.f1528d);
            throw e5;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<? extends File> m24904a(Context context, String str, boolean z) throws IOException {
        List<C0230a> list;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f1525a.getPath() + ", " + z + ", " + str + ")");
        if (this.f1530f.isValid()) {
            if (z || m24907a(context, this.f1525a, this.f1526b, str)) {
                if (z) {
                    Log.i("MultiDex", "Forced extraction must be performed.");
                } else {
                    Log.i("MultiDex", "Detected that extraction must be performed.");
                }
                list = m24909a();
                m24905a(context, str, m24902a(this.f1525a), this.f1526b, list);
            } else {
                try {
                    list = m24906a(context, str);
                } catch (IOException e) {
                    Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                    list = m24909a();
                    m24905a(context, str, m24902a(this.f1525a), this.f1526b, list);
                }
            }
            Log.i("MultiDex", "load found " + list.size() + " secondary dex files");
            return list;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1530f.release();
        this.f1529e.close();
        this.f1528d.close();
    }

    /* renamed from: a */
    private List<C0230a> m24906a(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f1525a.getName() + ".classes";
        SharedPreferences a = m24908a(context);
        int i = a.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            C0230a aVar = new C0230a(this.f1527c, str2 + i2 + ".zip");
            if (aVar.isFile()) {
                aVar.f1532a = m24899b(aVar);
                long j = a.getLong(str + "dex.crc." + i2, -1L);
                long j2 = a.getLong(str + "dex.time." + i2, -1L);
                long lastModified = aVar.lastModified();
                if (j2 == lastModified && j == aVar.f1532a) {
                    arrayList.add(aVar);
                    i2++;
                    a = a;
                    str2 = str2;
                } else {
                    throw new IOException("Invalid extracted dex: " + aVar + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + aVar.f1532a);
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + aVar.getPath() + "'");
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static boolean m24907a(Context context, File file, long j, String str) {
        SharedPreferences a = m24908a(context);
        if (a.getLong(str + "timestamp", -1L) == m24902a(file)) {
            if (a.getLong(str + "crc", -1L) == j) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static long m24902a(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    /* renamed from: b */
    private static long m24899b(File file) throws IOException {
        long a = ZipUtil.m24898a(file);
        return a == -1 ? a - 1 : a;
    }

    /* renamed from: a */
    private List<C0230a> m24909a() throws IOException {
        String str = this.f1525a.getName() + ".classes";
        m24900b();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f1525a);
        int i = 2;
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            while (entry != null) {
                C0230a aVar = new C0230a(this.f1527c, str + i + ".zip");
                arrayList.add(aVar);
                Log.i("MultiDex", "Extraction is needed for file " + aVar);
                int i2 = 0;
                boolean z = false;
                while (i2 < 3 && !z) {
                    i2++;
                    m24901a(zipFile, entry, aVar, str);
                    try {
                        aVar.f1532a = m24899b(aVar);
                        z = true;
                    } catch (IOException e) {
                        Log.w("MultiDex", "Failed to read crc from " + aVar.getAbsolutePath(), e);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(aVar.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(aVar.length());
                    sb.append(" - crc: ");
                    sb.append(aVar.f1532a);
                    Log.i("MultiDex", sb.toString());
                    if (!z) {
                        aVar.delete();
                        if (aVar.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + aVar.getPath() + "'");
                        }
                    }
                }
                if (z) {
                    i++;
                    entry = zipFile.getEntry("classes" + i + ".dex");
                } else {
                    throw new IOException("Could not create zip file " + aVar.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
            }
            return arrayList;
        } finally {
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w("MultiDex", "Failed to close resource", e2);
            }
        }
    }

    /* renamed from: a */
    private static void m24905a(Context context, String str, long j, long j2, List<C0230a> list) {
        SharedPreferences.Editor edit = m24908a(context).edit();
        edit.putLong(str + "timestamp", j);
        edit.putLong(str + "crc", j2);
        edit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (C0230a aVar : list) {
            edit.putLong(str + "dex.crc." + i, aVar.f1532a);
            edit.putLong(str + "dex.time." + i, aVar.lastModified());
            i++;
        }
        edit.commit();
    }

    /* renamed from: a */
    private static SharedPreferences m24908a(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    /* renamed from: b */
    private void m24900b() {
        File[] listFiles = this.f1527c.listFiles(new FileFilter() { // from class: android.support.multidex.b.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return !file.getName().equals("MultiDex.lock");
            }
        });
        if (listFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.f1527c.getPath() + ").");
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

    /* renamed from: a */
    private static void m24901a(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException, FileNotFoundException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + createTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (createTempFile.setReadOnly()) {
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (!createTempFile.renameTo(file)) {
                    throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
                }
                return;
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
        } finally {
            m24903a(inputStream);
            createTempFile.delete();
        }
    }

    /* renamed from: a */
    private static void m24903a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("MultiDex", "Failed to close resource", e);
        }
    }
}
