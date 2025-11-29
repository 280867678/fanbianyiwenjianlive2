package com.google.android.exoplayer2.util;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.multidex.MultiDexExtractor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class oO0o0o {
    @NonNull
    public final oO000O0O OooO00o;

    public oO0o0o(@NonNull oO000O0O oo000o0o) {
        this.OooO00o = oo000o0o;
    }

    public static String OooO0O0(String str, oO000 oo000, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? oo000.OooO00o() : oo000.OooO0Oo);
        return sb.toString();
    }

    @Nullable
    @WorkerThread
    public Pair<oO000, InputStream> OooO00o(String str) {
        oO000 oo000;
        try {
            File OooO0OO = OooO0OO(str);
            if (OooO0OO == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(OooO0OO);
            if (OooO0OO.getAbsolutePath().endsWith(MultiDexExtractor.EXTRACTED_SUFFIX)) {
                oo000 = oO000.ZIP;
            } else {
                oo000 = oO000.JSON;
            }
            oO0OO0O.OooO00o("Cache hit for " + str + " at " + OooO0OO.getAbsolutePath());
            return new Pair<>(oo000, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Nullable
    public final File OooO0OO(String str) throws FileNotFoundException {
        File file = new File(OooO0Oo(), OooO0O0(str, oO000.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(OooO0Oo(), OooO0O0(str, oO000.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public final File OooO0Oo() {
        File OooO00o = this.OooO00o.OooO00o();
        if (OooO00o.isFile()) {
            OooO00o.delete();
        }
        if (!OooO00o.exists()) {
            OooO00o.mkdirs();
        }
        return OooO00o;
    }

    public File OooO0o(String str, InputStream inputStream, oO000 oo000) throws IOException {
        File file = new File(OooO0Oo(), OooO0O0(str, oo000, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return file;
                }
            }
        } finally {
            inputStream.close();
        }
    }

    public void OooO0o0(String str, oO000 oo000) {
        File file = new File(OooO0Oo(), OooO0O0(str, oo000, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean renameTo = file.renameTo(file2);
        oO0OO0O.OooO00o("Copying temp file to real file (" + file2 + ")");
        if (!renameTo) {
            oO0OO0O.OooO0OO("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
        }
    }
}
