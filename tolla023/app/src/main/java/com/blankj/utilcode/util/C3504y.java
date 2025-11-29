package com.blankj.utilcode.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* renamed from: com.blankj.utilcode.util.y */
/* loaded from: classes.dex */
public class C3504y {

    /* renamed from: a */
    private static final String f14008a = System.getProperty("line.separator");

    /* renamed from: a */
    public static String m15114a(Throwable th) {
        List<String> list;
        ArrayList arrayList = new ArrayList();
        while (th != null && !arrayList.contains(th)) {
            arrayList.add(th);
            th = th.getCause();
        }
        int size = arrayList.size();
        ArrayList<String> arrayList2 = new ArrayList();
        int i = size - 1;
        List<String> m15113b = m15113b((Throwable) arrayList.get(i));
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (size != 0) {
                list = m15113b((Throwable) arrayList.get(size - 1));
                m15112c(m15113b, list);
            } else {
                list = m15113b;
            }
            arrayList2.add(size == i ? ((Throwable) arrayList.get(size)).toString() : " Caused by: " + ((Throwable) arrayList.get(size)).toString());
            arrayList2.addAll(m15113b);
            m15113b = list;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList2) {
            sb.append(str);
            sb.append(f14008a);
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static List<String> m15113b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.toString(), f14008a);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf("at");
            if (indexOf != -1 && nextToken.substring(0, indexOf).trim().isEmpty()) {
                arrayList.add(nextToken);
                z = true;
            } else if (z) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private static void m15112c(List<String> list, List<String> list2) {
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (list.get(size).equals(list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }
}
