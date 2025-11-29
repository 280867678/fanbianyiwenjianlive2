package com.alipay.security.mobile.module.p329d;

import com.alipay.security.mobile.module.p325a.C2654a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.security.mobile.module.d.d */
/* loaded from: classes.dex */
public final class C2672d {

    /* renamed from: a */
    public static String f9049a = "";

    /* renamed from: b */
    public static String f9050b = "";

    /* renamed from: c */
    public static String f9051c = "";

    /* renamed from: a */
    public static synchronized void m35224a(String str) {
        synchronized (C2672d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m35221a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m35223a(String str, String str2, String str3) {
        synchronized (C2672d.class) {
            f9049a = str;
            f9050b = str2;
            f9051c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m35222a(Throwable th) {
        String str;
        synchronized (C2672d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m35221a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m35221a(List<String> list) {
        synchronized (C2672d.class) {
            if (!C2654a.m35321a(f9050b) && !C2654a.m35321a(f9051c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f9051c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f9049a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f9049a, f9050b);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileWriter fileWriter = ((long) stringBuffer.length()) + file2.length() <= 51200 ? new FileWriter(file2, true) : new FileWriter(file2);
                    fileWriter.write(stringBuffer.toString());
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Exception unused) {
                }
            }
        }
    }
}
