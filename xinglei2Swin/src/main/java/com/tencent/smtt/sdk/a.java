package com.tencent.smtt.sdk;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class a {
    public static int a = 600;
    private static int b;

    public static int a() {
        BufferedReader bufferedReader;
        IOException e;
        Throwable th;
        Object obj = "k";
        int i = b;
        if (i > 0) {
            return i;
        }
        int i2 = 0;
        try {
            int indexOf;
            String readLine;
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            do {
                try {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        indexOf = readLine.indexOf("MemTotal:");
                    }
                    break;
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (-1 == indexOf);
            readLine = readLine.substring(indexOf + 9).trim();
            if (readLine != null && readLine.length() != 0 && readLine.contains(obj)) {
                i2 = Integer.parseInt(readLine.substring(0, readLine.indexOf(obj)).trim()) / 1024;
            }
            try {
                bufferedReader.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (IOException e4) {
            e3 = e4;
            bufferedReader = null;
            e3.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            b = i2;
            return b;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            try {
                th.printStackTrace();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                b = i2;
                return b;
            } catch (Throwable th4) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
            }
        }
        b = i2;
        return b;
    }
}
