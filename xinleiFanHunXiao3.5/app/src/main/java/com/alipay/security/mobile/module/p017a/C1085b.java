package com.alipay.security.mobile.module.p017a;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: com.alipay.security.mobile.module.a.b */
/* loaded from: classes.dex */
public final class C1085b {
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        if (r4 == null) goto L_0x0041;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1872a(String str, String str2) {
        BufferedReader bufferedReader;
        Throwable th;
        File file;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            file = new File(str, str2);
        } catch (IOException unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (!file.exists()) {
            return null;
        }
        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                }
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
            try {
                break;
            } catch (Throwable unused4) {
                return sb.toString();
            }
        }
        bufferedReader.close();
    }
}
