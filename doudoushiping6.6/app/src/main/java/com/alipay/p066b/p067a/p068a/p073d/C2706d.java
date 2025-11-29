package com.alipay.p066b.p067a.p068a.p073d;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.alipay.b.a.a.d.d */
/* loaded from: classes2.dex */
public final class C2706d {

    /* renamed from: a */
    private static String f5296a = "";

    /* renamed from: b */
    private static String f5297b = "";

    /* renamed from: c */
    private static String f5298c = "";

    /* renamed from: a */
    public static synchronized void m66907a(String str) {
        synchronized (C2706d.class) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            m66904a(arrayList);
        }
    }

    /* renamed from: a */
    public static synchronized void m66906a(String str, String str2, String str3) {
        synchronized (C2706d.class) {
            f5296a = str;
            f5297b = str2;
            f5298c = str3;
        }
    }

    /* renamed from: a */
    public static synchronized void m66905a(Throwable th) {
        String str;
        synchronized (C2706d.class) {
            ArrayList arrayList = new ArrayList();
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = stringWriter.toString();
            } else {
                str = "";
            }
            arrayList.add(str);
            m66904a(arrayList);
        }
    }

    /* renamed from: a */
    private static synchronized void m66904a(List<String> list) {
        synchronized (C2706d.class) {
            if (!C2688a.m67004a(f5297b) && !C2688a.m67004a(f5298c)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(f5298c);
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    stringBuffer.append(", " + it2.next());
                }
                stringBuffer.append("\n");
                try {
                    File file = new File(f5296a);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(f5296a, f5297b);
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
