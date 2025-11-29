package com.alipay.p188b.p189a.p190a.p195d;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.b.a.a.d.d */
/* loaded from: classes.dex */
public final class C1849d {

    /* renamed from: a */
    private static String f8118a = "";

    /* renamed from: b */
    private static String f8119b = "";

    /* renamed from: c */
    private static String f8120c = "";

    /* renamed from: a */
    public static synchronized void m16520a(String str) {
        synchronized (C1849d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m16517a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m16519a(String str, String str2, String str3) {
        synchronized (C1849d.class) {
            f8118a = str;
            f8119b = str2;
            f8120c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m16518a(Throwable th) {
        String str;
        synchronized (C1849d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m16517a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m16517a(List<String> list) {
        synchronized (C1849d.class) {
            if (!C1831a.m16621a(f8119b) && !C1831a.m16621a(f8120c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f8120c);
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    stringBuffer.append(", " + it2.next());
                }
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                try {
                    File file = new File(f8118a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f8118a, f8119b);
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
