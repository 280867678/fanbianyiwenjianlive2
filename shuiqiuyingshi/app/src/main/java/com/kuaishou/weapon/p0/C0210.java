package com.kuaishou.weapon.p0;

import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashSet;

/* renamed from: com.kuaishou.weapon.p0.ᵎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0210 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public String[] f614 = {"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m2251() {
        File file = new File(String.format("/proc/%d/mounts", Integer.valueOf(Process.myPid())));
        try {
            HashSet hashSet = new HashSet();
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    fileInputStream.close();
                    return hashSet.size();
                }
                String[] strArr = this.f614;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (readLine.contains(strArr[i])) {
                        hashSet.add(readLine);
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } catch (Exception unused) {
            return 0;
        }
    }
}
