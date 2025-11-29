package com.android.volley.toolbox;

import com.alipay.sdk.util.C2794j;
import com.android.volley.AbstractC3098b;
import com.android.volley.C3108h;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Map;
import org.apache.http.impl.cookie.DateParseException;
import org.apache.http.impl.cookie.DateUtils;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.util.C20975u;

/* renamed from: com.android.volley.toolbox.h */
/* loaded from: classes2.dex */
public class C3134h {
    /* renamed from: a */
    public static AbstractC3098b.C3099a m61648a(C3108h hVar) {
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = hVar.f9323c;
        String str = map.get("Date");
        long j2 = 0;
        long a = str != null ? m61647a(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] split = str2.split(C16737c.f52602r);
            j = 0;
            while (i < split.length) {
                String trim = split[i].trim();
                if (trim.equals(C20551j.f63435j) || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    j = 0;
                }
                i++;
            }
            i = 1;
        } else {
            j = 0;
        }
        String str3 = map.get("Expires");
        long a2 = str3 != null ? m61647a(str3) : 0L;
        String str4 = map.get("ETag");
        if (i != 0) {
            j2 = currentTimeMillis + (j * 1000);
        } else if (a > 0 && a2 >= a) {
            j2 = currentTimeMillis + (a2 - a);
        }
        AbstractC3098b.C3099a aVar = new AbstractC3098b.C3099a();
        aVar.f9288a = hVar.f9322b;
        aVar.f9289b = str4;
        aVar.f9292e = j2;
        aVar.f9291d = aVar.f9292e;
        aVar.f9290c = a;
        aVar.f9293f = map;
        return aVar;
    }

    /* renamed from: a */
    public static long m61647a(String str) {
        try {
            return DateUtils.parseDate(str).getTime();
        } catch (DateParseException unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static String m61646a(Map<String, String> map) {
        String str = map.get("Content-Type");
        if (str == null) {
            return C20975u.f65395d;
        }
        String[] split = str.split(C2794j.f5764b);
        for (int i = 1; i < split.length; i++) {
            String[] split2 = split[i].trim().split("=");
            if (split2.length == 2 && split2[0].equals("charset")) {
                return split2[1];
            }
        }
        return C20975u.f65395d;
    }
}
