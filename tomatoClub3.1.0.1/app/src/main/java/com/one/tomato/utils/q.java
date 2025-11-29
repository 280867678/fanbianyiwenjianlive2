package com.one.tomato.utils;

import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: NetParamSort.java */
/* loaded from: classes2.dex */
public class q {
    private static StringBuffer a;

    /* compiled from: NetParamSort.java */
    /* loaded from: classes2.dex */
    static class a implements Comparator<String> {
        a() {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            String str3 = str.split("\\=")[0];
            String str4 = str2.split("\\=")[0];
            for (int i = 0; i < Math.max(str3.length(), str4.length()); i++) {
                if (i == str3.length() || i == str4.length()) {
                    return str3.length() > str4.length() ? 1 : -1;
                }
                if (str3.charAt(i) != str4.charAt(i)) {
                    return str3.charAt(i) > str4.charAt(i) ? 1 : -1;
                }
                if (str3.length() == str4.length() && i == str3.length()) {
                    return 0;
                }
            }
            return 0;
        }
    }

    public static String a(String str) {
        String[] split = str.split("\\&");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < split.length; i++) {
            if (!TextUtils.isEmpty(split[i])) {
                arrayList.add(split[i]);
            }
        }
        a = new StringBuffer();
        Collections.sort(arrayList, new a());
        Iterator it2 = arrayList.iterator();
        String str2 = "";
        while (it2.hasNext()) {
            StringBuilder sb = new StringBuilder();
            StringBuffer stringBuffer = a;
            stringBuffer.append(((String) it2.next()) + HttpUtils.PARAMETERS_SEPARATOR);
            sb.append((Object) stringBuffer);
            sb.append("");
            str2 = sb.toString();
        }
        return str2.substring(0, str2.length() - 1);
    }
}
