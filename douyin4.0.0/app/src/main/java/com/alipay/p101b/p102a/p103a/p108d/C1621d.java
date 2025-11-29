package com.alipay.p101b.p102a.p103a.p108d;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.b.a.a.d.d */
/* loaded from: classes.dex */
public final class C1621d {

    /* renamed from: a */
    private static String f11054a = "";

    /* renamed from: b */
    private static String f11055b = "";

    /* renamed from: c */
    private static String f11056c = "";

    /* renamed from: a */
    public static synchronized void m32861a(String str) {
        synchronized (C1621d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m32858a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m32860a(String str, String str2, String str3) {
        synchronized (C1621d.class) {
            f11054a = str;
            f11055b = str2;
            f11056c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m32859a(Throwable th) {
        String str;
        synchronized (C1621d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m32858a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m32858a(List<String> list) {
        synchronized (C1621d.class) {
            if (!C1603a.m32958a(f11055b) && !C1603a.m32958a(f11056c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f11056c);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    stringBuffer.append(", " + it.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f11054a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f11054a, f11055b);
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
