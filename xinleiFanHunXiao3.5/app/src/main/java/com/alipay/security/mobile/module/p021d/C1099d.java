package com.alipay.security.mobile.module.p021d;

import com.alipay.security.mobile.module.p017a.C1081a;
import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.security.mobile.module.d.d */
/* loaded from: classes.dex */
public final class C1099d {

    /* renamed from: a */
    private static String f762a = "";

    /* renamed from: b */
    private static String f763b = "";

    /* renamed from: c */
    private static String f764c = "";

    /* renamed from: a */
    public static synchronized void m1794a(String str) {
        synchronized (C1099d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m1791a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m1793a(String str, String str2, String str3) {
        synchronized (C1099d.class) {
            f762a = str;
            f763b = str2;
            f764c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m1792a(Throwable th) {
        String str;
        synchronized (C1099d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m1791a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m1791a(List<String> list) {
        synchronized (C1099d.class) {
            if (!C1081a.m1891a(f763b) && !C1081a.m1891a(f764c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f764c);
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    stringBuffer.append(", " + it2.next());
                }
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                try {
                    File file = new File(f762a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f762a, f763b);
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
