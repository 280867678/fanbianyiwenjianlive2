package com.alipay.security.mobile.module.p050d;

import com.alipay.security.mobile.module.p046a.C1027a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.security.mobile.module.d.d */
public final class C1045d {

    /* renamed from: a */
    private static String f1147a = "";

    /* renamed from: b */
    private static String f1148b = "";

    /* renamed from: c */
    private static String f1149c = "";

    /* renamed from: a */
    public static synchronized void m1561a(String str) {
        synchronized (C1045d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m1564a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m1562a(String str, String str2, String str3) {
        synchronized (C1045d.class) {
            f1147a = str;
            f1148b = str2;
            f1149c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m1563a(Throwable th) {
        String str;
        synchronized (C1045d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m1564a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m1564a(List<String> list) {
        synchronized (C1045d.class) {
            if (!C1027a.m1466a(f1148b)) {
                if (!C1027a.m1466a(f1149c)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(f1149c);
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        stringBuffer.append(", " + it.next());
                    }
                    stringBuffer.append("\n");
                    try {
                        File file = new File(f1147a);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file2 = new File(f1147a, f1148b);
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
}
