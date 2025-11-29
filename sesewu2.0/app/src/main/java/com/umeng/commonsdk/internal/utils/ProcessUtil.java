package com.umeng.commonsdk.internal.utils;

import android.os.Process;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

/* renamed from: com.umeng.commonsdk.internal.utils.g */
/* loaded from: classes.dex */
public class ProcessUtil {

    /* renamed from: a */
    private static final String f4153a = "\n";

    /* renamed from: b */
    private static final byte[] f4154b = "\nexit\n".getBytes();

    /* renamed from: c */
    private static byte[] f4155c = new byte[32];

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c4, code lost:
        if (r9 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d1, code lost:
        if (r9 != null) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m10839a(java.lang.String... r9) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.internal.utils.ProcessUtil.m10839a(java.lang.String[]):java.lang.String");
    }

    /* renamed from: b */
    private static int m10838b(Process process) {
        String obj = process.toString();
        try {
            return Integer.parseInt(obj.substring(obj.indexOf("=") + 1, obj.indexOf("]")));
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: c */
    private static void m10837c(Process process) {
        if (process != null) {
            try {
                if (process.exitValue() != 0) {
                    m10840a(process);
                }
            } catch (IllegalThreadStateException unused) {
                m10840a(process);
            }
        }
    }

    /* renamed from: a */
    private static void m10841a(OutputStream outputStream, InputStream inputStream, InputStream inputStream2, InputStreamReader inputStreamReader, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException unused3) {
            }
        }
        if (inputStreamReader != null) {
            try {
                inputStreamReader.close();
            } catch (IOException unused4) {
            }
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException unused5) {
            }
        }
    }

    /* renamed from: a */
    private static void m10840a(Process process) {
        int b = m10838b(process);
        if (b != 0) {
            try {
                try {
                    Process.killProcess(b);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                process.destroy();
            }
        }
    }
}
