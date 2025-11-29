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
public class C3337x {

    /* renamed from: a */
    private static String f21825a;

    /* renamed from: b */
    private static int f21826b;

    private C3337x() {
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public static String m20977a() {
        if (f21825a == null) {
            if (f21826b == 0) {
                f21826b = Process.myPid();
            }
            f21825a = m20976a(f21826b);
        }
        return f21825a;
    }

    @Nullable
    /* renamed from: a */
    private static String m20976a(int i) {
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
            bufferedReader = m20975a(sb.toString());
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            str = bufferedReader.readLine().trim();
            C3330q.m21008a(bufferedReader);
        } catch (IOException unused2) {
            C3330q.m21008a(bufferedReader);
            return str;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            C3330q.m21008a(bufferedReader2);
            throw th;
        }
        return str;
    }

    /* renamed from: a */
    private static BufferedReader m20975a(String str) throws IOException {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
