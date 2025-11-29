package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.x */
/* loaded from: classes.dex */
public class C2974x {

    /* renamed from: a */
    private static String f19799a;

    /* renamed from: b */
    private static int f19800b;

    private C2974x() {
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public static String m18392a() {
        if (f19799a == null) {
            if (f19800b == 0) {
                f19800b = Process.myPid();
            }
            f19799a = m18391a(f19800b);
        }
        return f19799a;
    }

    @Nullable
    /* renamed from: a */
    private static String m18391a(int i) {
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
            bufferedReader = m18390a(sb.toString());
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            str = bufferedReader.readLine().trim();
            C2967q.m18423a(bufferedReader);
        } catch (IOException unused2) {
            C2967q.m18423a(bufferedReader);
            return str;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            C2967q.m18423a(bufferedReader2);
            throw th;
        }
        return str;
    }

    /* renamed from: a */
    private static BufferedReader m18390a(String str) throws IOException {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
