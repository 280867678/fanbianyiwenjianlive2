package android.support.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.alipay.sdk.util.C2789f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes3.dex */
final class MultiDexExtractor {

    /* renamed from: a */
    private static final String f2305a = "MultiDex";

    /* renamed from: b */
    private static final String f2306b = "classes";

    /* renamed from: c */
    private static final String f2307c = ".dex";

    /* renamed from: d */
    private static final String f2308d = ".classes";

    /* renamed from: e */
    private static final String f2309e = ".zip";

    /* renamed from: f */
    private static final int f2310f = 3;

    /* renamed from: g */
    private static final String f2311g = "multidex.version";

    /* renamed from: h */
    private static final String f2312h = "timestamp";

    /* renamed from: i */
    private static final String f2313i = "crc";

    /* renamed from: j */
    private static final String f2314j = "dex.number";

    /* renamed from: k */
    private static final String f2315k = "dex.crc.";

    /* renamed from: l */
    private static final String f2316l = "dex.time.";

    /* renamed from: m */
    private static final int f2317m = 16384;

    /* renamed from: n */
    private static final long f2318n = -1;

    /* renamed from: o */
    private static final String f2319o = "MultiDex.lock";

    MultiDexExtractor() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class ExtractedDex extends File {
        public long crc = -1;

        public ExtractedDex(File file, String str) {
            super(file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<? extends java.io.File> m70911a(android.content.Context r15, java.io.File r16, java.io.File r17, java.lang.String r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.multidex.MultiDexExtractor.m70911a(android.content.Context, java.io.File, java.io.File, java.lang.String, boolean):java.util.List");
    }

    /* renamed from: a */
    private static List<ExtractedDex> m70912a(Context context, File file, File file2, String str) throws IOException {
        Log.i(f2305a, "loading existing secondary dex files");
        String str2 = file.getName() + f2308d;
        SharedPreferences a = m70914a(context);
        int i = a.getInt(str + f2314j, 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        for (int i2 = 2; i2 <= i; i2++) {
            ExtractedDex extractedDex = new ExtractedDex(file2, str2 + i2 + f2309e);
            if (extractedDex.isFile()) {
                extractedDex.crc = m70904b(extractedDex);
                long j = a.getLong(str + f2315k + i2, -1L);
                long j2 = a.getLong(str + f2316l + i2, -1L);
                long lastModified = extractedDex.lastModified();
                if (j2 == lastModified) {
                    str2 = str2;
                    a = a;
                    if (j == extractedDex.crc) {
                        arrayList.add(extractedDex);
                    }
                }
                throw new IOException("Invalid extracted dex: " + extractedDex + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + lastModified + ", expected crc: " + j + ", file crc: " + extractedDex.crc);
            }
            throw new IOException("Missing extracted secondary dex file '" + extractedDex.getPath() + "'");
        }
        return arrayList;
    }

    /* renamed from: a */
    private static boolean m70913a(Context context, File file, long j, String str) {
        SharedPreferences a = m70914a(context);
        if (a.getLong(str + "timestamp", -1L) == m70908a(file)) {
            if (a.getLong(str + f2313i, -1L) == j) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static long m70908a(File file) {
        long lastModified = file.lastModified();
        return lastModified == -1 ? lastModified - 1 : lastModified;
    }

    /* renamed from: b */
    private static long m70904b(File file) throws IOException {
        long a = C0529d.m70880a(file);
        return a == -1 ? a - 1 : a;
    }

    /* renamed from: a */
    private static List<ExtractedDex> m70907a(File file, File file2) throws IOException {
        boolean z;
        String str = file.getName() + f2308d;
        m70906a(file2, str);
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipEntry entry = zipFile.getEntry(f2306b + "2.dex");
            int i = 2;
            while (entry != null) {
                ExtractedDex extractedDex = new ExtractedDex(file2, str + i + f2309e);
                arrayList.add(extractedDex);
                Log.i(f2305a, "Extraction is needed for file " + extractedDex);
                int i2 = 0;
                boolean z2 = false;
                while (i2 < 3 && !z2) {
                    i2++;
                    m70905a(zipFile, entry, extractedDex, str);
                    try {
                        extractedDex.crc = m70904b(extractedDex);
                        z = true;
                    } catch (IOException e) {
                        Log.w(f2305a, "Failed to read crc from " + extractedDex.getAbsolutePath(), e);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : C2789f.f5748a);
                    sb.append(" - length ");
                    sb.append(extractedDex.getAbsolutePath());
                    sb.append(": ");
                    sb.append(extractedDex.length());
                    sb.append(" - crc: ");
                    sb.append(extractedDex.crc);
                    Log.i(f2305a, sb.toString());
                    if (!z) {
                        extractedDex.delete();
                        if (extractedDex.exists()) {
                            Log.w(f2305a, "Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                        }
                    }
                    z2 = z;
                }
                if (z2) {
                    i++;
                    entry = zipFile.getEntry(f2306b + i + ".dex");
                } else {
                    throw new IOException("Could not create zip file " + extractedDex.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w(f2305a, "Failed to close resource", e2);
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (IOException e3) {
                Log.w(f2305a, "Failed to close resource", e3);
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static void m70910a(Context context, String str, long j, long j2, List<ExtractedDex> list) {
        SharedPreferences.Editor edit = m70914a(context).edit();
        edit.putLong(str + "timestamp", j);
        edit.putLong(str + f2313i, j2);
        edit.putInt(str + f2314j, list.size() + 1);
        int i = 2;
        for (ExtractedDex extractedDex : list) {
            edit.putLong(str + f2315k + i, extractedDex.crc);
            edit.putLong(str + f2316l + i, extractedDex.lastModified());
            i++;
        }
        edit.commit();
    }

    /* renamed from: a */
    private static SharedPreferences m70914a(Context context) {
        return context.getSharedPreferences(f2311g, Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    /* renamed from: a */
    private static void m70906a(File file, final String str) {
        File[] listFiles = file.listFiles(new FileFilter() { // from class: android.support.multidex.MultiDexExtractor.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                return !name.startsWith(str) && !name.equals(MultiDexExtractor.f2319o);
            }
        });
        if (listFiles == null) {
            Log.w(f2305a, "Failed to list secondary dex dir content (" + file.getPath() + ").");
            return;
        }
        for (File file2 : listFiles) {
            Log.i(f2305a, "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
            if (!file2.delete()) {
                Log.w(f2305a, "Failed to delete old file " + file2.getPath());
            } else {
                Log.i(f2305a, "Deleted old file " + file2.getPath());
            }
        }
    }

    /* renamed from: a */
    private static void m70905a(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException, FileNotFoundException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-" + str, f2309e, file.getParentFile());
        Log.i(f2305a, "Extracting " + createTempFile.getPath());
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
                Log.i(f2305a, "Renaming to " + file.getPath());
                if (!createTempFile.renameTo(file)) {
                    throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
                }
                return;
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
        } finally {
            m70909a(inputStream);
            createTempFile.delete();
        }
    }

    /* renamed from: a */
    private static void m70909a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w(f2305a, "Failed to close resource", e);
        }
    }
}
