package com.kuaishou.weapon.p0;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* renamed from: com.kuaishou.weapon.p0.ʻʽ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0065 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f16 = "/proc/cpuinfo";

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1403() {
        try {
            String str = Build.CPU_ABI;
            String str2 = Build.CPU_ABI2;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(";" + str2);
            }
            String m2168 = C0204.m2168("ro.product.cpu.abilist");
            if (!TextUtils.isEmpty(m2168)) {
                sb.append(";" + m2168);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static C0064 m1404() {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        String[] split;
        try {
            fileInputStream = new FileInputStream(new File(f16));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                } catch (Throwable unused) {
                    bufferedReader = null;
                }
            } catch (Throwable unused2) {
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable unused3) {
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        }
        try {
            C0064 c0064 = new C0064();
            int i = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    c0064.m1398(i);
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    return c0064;
                } else if (!TextUtils.isEmpty(readLine)) {
                    if (readLine.contains("Processor")) {
                        String[] split2 = readLine.split(":");
                        if (split2 != null) {
                            String trim = split2[1].trim();
                            if (!TextUtils.isEmpty(trim)) {
                                c0064.m1399(trim);
                            }
                        }
                    }
                    if (readLine.contains("processor")) {
                        String[] split3 = readLine.split(":");
                        if (split3 != null) {
                            String trim2 = split3[1].trim();
                            if (!TextUtils.isEmpty(trim2)) {
                                i = Integer.parseInt(trim2) + 1;
                            }
                        }
                    }
                    if (readLine.contains("Hardware") && (split = readLine.split(":")) != null) {
                        String str = split[1];
                        if (!TextUtils.isEmpty(str)) {
                            c0064.m1401(str);
                        }
                    }
                }
            }
        } catch (Throwable unused4) {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (inputStreamReader != null) {
                inputStreamReader.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        }
    }
}
