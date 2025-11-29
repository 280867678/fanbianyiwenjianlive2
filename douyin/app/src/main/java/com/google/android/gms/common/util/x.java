package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

@KeepForSdk
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private static String f6118a;

    /* renamed from: b  reason: collision with root package name */
    private static int f6119b;

    private x() {
    }

    @KeepForSdk
    @Nullable
    public static String a() {
        if (f6118a == null) {
            if (f6119b == 0) {
                f6119b = Process.myPid();
            }
            f6118a = a(f6119b);
        }
        return f6118a;
    }

    @Nullable
    private static String a(int i) {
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
            bufferedReader = a(sb.toString());
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            str = bufferedReader.readLine().trim();
            q.a(bufferedReader);
        } catch (IOException unused2) {
            q.a(bufferedReader);
            return str;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            q.a(bufferedReader2);
            throw th;
        }
        return str;
    }

    private static BufferedReader a(String str) throws IOException {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
