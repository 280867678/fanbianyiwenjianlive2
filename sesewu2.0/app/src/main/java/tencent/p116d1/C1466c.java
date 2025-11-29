package tencent.p116d1;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: MultiDexExtractor.java */
/* renamed from: tencent.d1.c */
/* loaded from: classes.dex */
public final class C1466c implements Closeable {

    /* renamed from: a */
    public final File f7148a;

    /* renamed from: b */
    public final long f7149b;

    /* renamed from: c */
    public final File f7150c;

    /* renamed from: d */
    public final RandomAccessFile f7151d;

    /* renamed from: e */
    public final FileChannel f7152e;

    /* renamed from: f */
    public final FileLock f7153f;

    /* compiled from: MultiDexExtractor.java */
    /* renamed from: tencent.d1.c$a */
    /* loaded from: classes.dex */
    public static class C1467a extends File {
        public long crc = -1;

        public C1467a(File file, String str) {
            super(file, str);
        }
    }

    public C1466c(File file, File file2) {
        Throwable e;
        StringBuilder T = outline.m3646T("MultiDexExtractor(");
        T.append(file.getPath());
        T.append(", ");
        T.append(file2.getPath());
        T.append(")");
        Log.i("MultiDex", T.toString());
        this.f7148a = file;
        this.f7150c = file2;
        this.f7149b = m9296Q(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f7151d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f7152e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f7153f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                m9291b(this.f7152e);
                throw e;
            } catch (Error e3) {
                e = e3;
                m9291b(this.f7152e);
                throw e;
            } catch (RuntimeException e4) {
                e = e4;
                m9291b(this.f7152e);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e5) {
            m9291b(this.f7151d);
            throw e5;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: Q */
    public static long m9296Q(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            ZipUtil k = AppOpsManagerCompat.m8997k(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = k.f7155b;
            randomAccessFile.seek(k.f7154a);
            byte[] bArr = new byte[16384];
            int read = randomAccessFile.read(bArr, 0, (int) Math.min((long) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, j));
            while (read != -1) {
                crc32.update(bArr, 0, read);
                j -= read;
                if (j == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min((long) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    /* renamed from: a0 */
    public static void m9292a0(Context context, String str, long j, long j2, List<C1467a> list) {
        SharedPreferences.Editor edit = context.getSharedPreferences("multidex.version", 4).edit();
        edit.putLong(str + "timestamp", j);
        edit.putLong(outline.m3653M(new StringBuilder(), str, "crc"), j2);
        edit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (C1467a aVar : list) {
            edit.putLong(str + "dex.crc." + i, aVar.crc);
            edit.putLong(str + "dex.time." + i, aVar.lastModified());
            i++;
        }
        edit.commit();
    }

    /* renamed from: b */
    public static void m9291b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("MultiDex", "Failed to close resource", e);
        }
    }

    /* renamed from: q */
    public static void m9290q(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile(outline.m3662D("tmp-", str), ".zip", file.getParentFile());
        StringBuilder T = outline.m3646T("Extracting ");
        T.append(createTempFile.getPath());
        Log.i("MultiDex", T.toString());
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
            m9291b(inputStream);
            createTempFile.delete();
        }
    }

    /* renamed from: s */
    public static long m9289s(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<? extends java.io.File> m9295S(android.content.Context r13, java.lang.String r14, boolean r15) {
        /*
            r12 = this;
            java.lang.String r0 = "MultiDexExtractor.load("
            java.lang.StringBuilder r0 = tencent.p583s1.outline.m3646T(r0)
            java.io.File r1 = r12.f7148a
            java.lang.String r1 = r1.getPath()
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r15)
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MultiDex"
            android.util.Log.i(r1, r0)
            java.nio.channels.FileLock r0 = r12.f7153f
            boolean r0 = r0.isValid()
            if (r0 == 0) goto Ld6
            if (r15 != 0) goto L9c
            java.io.File r0 = r12.f7148a
            long r2 = r12.f7149b
            r4 = 4
            java.lang.String r5 = "multidex.version"
            android.content.SharedPreferences r4 = r13.getSharedPreferences(r5, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r14)
            java.lang.String r6 = "timestamp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = -1
            long r8 = r4.getLong(r5, r6)
            long r10 = m9289s(r0)
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 != 0) goto L7b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            java.lang.String r5 = "crc"
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            long r4 = r4.getLong(r0, r6)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L79
            goto L7b
        L79:
            r0 = 0
            goto L7c
        L7b:
            r0 = 1
        L7c:
            if (r0 != 0) goto L9c
            java.util.List r13 = r12.m9294T(r13, r14)     // Catch: java.io.IOException -> L83
            goto Lbc
        L83:
            r15 = move-exception
            java.lang.String r0 = "Failed to reload existing extracted secondary dex files, falling back to fresh extraction"
            android.util.Log.w(r1, r0, r15)
            java.util.List r15 = r12.m9293W()
            java.io.File r0 = r12.f7148a
            long r4 = m9289s(r0)
            long r6 = r12.f7149b
            r2 = r13
            r3 = r14
            r8 = r15
            m9292a0(r2, r3, r4, r6, r8)
            goto Lbb
        L9c:
            if (r15 == 0) goto La4
            java.lang.String r15 = "Forced extraction must be performed."
            android.util.Log.i(r1, r15)
            goto La9
        La4:
            java.lang.String r15 = "Detected that extraction must be performed."
            android.util.Log.i(r1, r15)
        La9:
            java.util.List r15 = r12.m9293W()
            java.io.File r0 = r12.f7148a
            long r4 = m9289s(r0)
            long r6 = r12.f7149b
            r2 = r13
            r3 = r14
            r8 = r15
            m9292a0(r2, r3, r4, r6, r8)
        Lbb:
            r13 = r15
        Lbc:
            java.lang.String r14 = "load found "
            java.lang.StringBuilder r14 = tencent.p583s1.outline.m3646T(r14)
            int r15 = r13.size()
            r14.append(r15)
            java.lang.String r15 = " secondary dex files"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            android.util.Log.i(r1, r14)
            return r13
        Ld6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "MultiDexExtractor was closed"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p116d1.C1466c.m9295S(android.content.Context, java.lang.String, boolean):java.util.List");
    }

    /* renamed from: T */
    public final List<C1467a> m9294T(Context context, String str) {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f7148a.getName() + ".classes";
        SharedPreferences sharedPreferences = context.getSharedPreferences("multidex.version", 4);
        int i = sharedPreferences.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        for (int i2 = 2; i2 <= i; i2++) {
            C1467a aVar = new C1467a(this.f7150c, outline.m3591y(str2, i2, ".zip"));
            if (aVar.isFile()) {
                aVar.crc = m9296Q(aVar);
                long j = sharedPreferences.getLong(str + "dex.crc." + i2, -1L);
                long j2 = sharedPreferences.getLong(str + "dex.time." + i2, -1L);
                long lastModified = aVar.lastModified();
                if (j2 == lastModified) {
                    str2 = str2;
                    sharedPreferences = sharedPreferences;
                    if (j == aVar.crc) {
                        arrayList.add(aVar);
                    }
                }
                throw new IOException("Invalid extracted dex: " + aVar + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + aVar.crc);
            }
            StringBuilder T = outline.m3646T("Missing extracted secondary dex file '");
            T.append(aVar.getPath());
            T.append("'");
            throw new IOException(T.toString());
        }
        return arrayList;
    }

    /* renamed from: W */
    public final List<C1467a> m9293W() {
        String str = this.f7148a.getName() + ".classes";
        File[] listFiles = this.f7150c.listFiles(new MultiDexExtractor(this));
        if (listFiles == null) {
            StringBuilder T = outline.m3646T("Failed to list secondary dex dir content (");
            T.append(this.f7150c.getPath());
            T.append(").");
            Log.w("MultiDex", T.toString());
        } else {
            for (File file : listFiles) {
                StringBuilder T2 = outline.m3646T("Trying to delete old file ");
                T2.append(file.getPath());
                T2.append(" of size ");
                T2.append(file.length());
                Log.i("MultiDex", T2.toString());
                if (!file.delete()) {
                    StringBuilder T3 = outline.m3646T("Failed to delete old file ");
                    T3.append(file.getPath());
                    Log.w("MultiDex", T3.toString());
                } else {
                    StringBuilder T4 = outline.m3646T("Deleted old file ");
                    T4.append(file.getPath());
                    Log.i("MultiDex", T4.toString());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f7148a);
        int i = 2;
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            while (entry != null) {
                C1467a aVar = new C1467a(this.f7150c, str + i + ".zip");
                arrayList.add(aVar);
                Log.i("MultiDex", "Extraction is needed for file " + aVar);
                int i2 = 0;
                boolean z = false;
                while (i2 < 3 && !z) {
                    i2++;
                    m9290q(zipFile, entry, aVar, str);
                    try {
                        aVar.crc = m9296Q(aVar);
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
                    sb.append(aVar.crc);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7153f.release();
        this.f7152e.close();
        this.f7151d.close();
    }
}
