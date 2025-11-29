package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@KeepForSdk
/* loaded from: classes.dex */
public class ProcessUtils {

    /* renamed from: a */
    public static String f20091a;

    /* renamed from: b */
    public static int f20092b;

    @KeepForSdk
    /* renamed from: a */
    public static String m24737a() {
        if (f20091a == null) {
            if (f20092b == 0) {
                f20092b = Process.myPid();
            }
            f20091a = m24736a(f20092b);
        }
        return f20091a;
    }

    /* renamed from: a */
    public static String m24736a(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        BufferedReader bufferedReader2 = null;
        String str = null;
        if (i <= 0) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder(25);
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            bufferedReader = m24735a(sb.toString());
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            str = bufferedReader.readLine().trim();
            IOUtils.m24746a(bufferedReader);
        } catch (IOException unused2) {
            IOUtils.m24746a(bufferedReader);
            return str;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            IOUtils.m24746a(bufferedReader2);
            throw th;
        }
        return str;
    }

    /* renamed from: a */
    public static BufferedReader m24735a(String str) throws IOException {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
