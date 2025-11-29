package com.tencent.beacon.p023a.p028e;

import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.tencent.beacon.a.e.d */
/* loaded from: classes2.dex */
public class RootUtil {

    /* renamed from: a */
    public static boolean f9890a;

    /* renamed from: a */
    public static boolean m12896a() {
        ArrayList<String> e = m12892e();
        if (e == null || e.size() <= 0) {
            ELog.m12909a("[core] no response}", new Object[0]);
            return false;
        }
        Iterator<String> it = e.iterator();
        while (it.hasNext()) {
            String next = it.next();
            ELog.m12909a(next, new Object[0]);
            if (next.contains("not found")) {
                return false;
            }
        }
        ELog.m12909a("[core] sufile}", new Object[0]);
        return true;
    }

    /* renamed from: b */
    public static boolean m12895b() {
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                ELog.m12909a("[core] super_apk", new Object[0]);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m12894c() {
        String str = Build.TAGS;
        if (str == null || !str.contains("test-keys")) {
            return false;
        }
        ELog.m12909a("[core] test-keys", new Object[0]);
        return true;
    }

    /* renamed from: d */
    public static boolean m12893d() {
        boolean z = true;
        if (f9890a) {
            return true;
        }
        if (!m12894c() && !m12895b() && !m12896a()) {
            z = false;
        }
        f9890a = z;
        return z;
    }

    /* renamed from: e */
    public static ArrayList<String> m12892e() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Process exec = Runtime.getRuntime().exec(new String[]{"/system/bin/sh", "-c", "type su"});
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream(), Charset.forName("UTF-8")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getErrorStream(), Charset.forName("UTF-8")));
            while (true) {
                String readLine2 = bufferedReader2.readLine();
                if (readLine2 == null) {
                    return arrayList;
                }
                arrayList.add(readLine2);
            }
        } catch (Throwable th) {
            ELog.m12908a(th);
            return null;
        }
    }
}
