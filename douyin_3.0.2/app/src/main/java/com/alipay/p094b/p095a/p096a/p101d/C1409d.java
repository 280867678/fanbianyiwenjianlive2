package com.alipay.p094b.p095a.p096a.p101d;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.b.a.a.d.d */
/* loaded from: classes.dex */
public final class C1409d {

    /* renamed from: a */
    private static String f9524a = "";

    /* renamed from: b */
    private static String f9525b = "";

    /* renamed from: c */
    private static String f9526c = "";

    /* renamed from: a */
    public static synchronized void m29017a(String str) {
        synchronized (C1409d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m29014a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m29016a(String str, String str2, String str3) {
        synchronized (C1409d.class) {
            f9524a = str;
            f9525b = str2;
            f9526c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m29015a(Throwable th) {
        String str;
        synchronized (C1409d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m29014a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m29014a(List<String> list) {
        synchronized (C1409d.class) {
            if (!C1391a.m29114a(f9525b) && !C1391a.m29114a(f9526c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f9526c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f9524a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f9524a, f9525b);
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
