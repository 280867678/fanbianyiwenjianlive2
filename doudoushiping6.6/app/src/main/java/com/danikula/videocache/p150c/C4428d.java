package com.danikula.videocache.p150c;

import android.content.Context;
import android.text.TextUtils;
import com.danikula.videocache.C4479q;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.net.URLDecoder;
import java.net.URLEncoder;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.c.d */
/* loaded from: classes2.dex */
public class C4428d {

    /* renamed from: a */
    private static final int f12943a = 4;

    /* renamed from: b */
    private static final String f12944b = "url_key";

    /* renamed from: a */
    public static String m55828a(String str, String str2) {
        String e = m55823e(str);
        String d = m55824d(str2);
        return e + "/" + d;
    }

    /* renamed from: a */
    public static String m55827a(String str, String str2, String str3) {
        String e = m55823e(str);
        String d = m55824d(str2);
        if (TextUtils.isEmpty(str3)) {
            return e + "/" + d;
        }
        return e + "/" + str3 + "/" + d;
    }

    /* renamed from: a */
    public static String m55829a(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    /* renamed from: b */
    public static String m55826b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    /* renamed from: c */
    public static String m55825c(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    /* renamed from: d */
    public static String m55824d(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        String str2 = "";
        if (lastIndexOf3 != -1) {
            int i = lastIndexOf2 + 1;
            if (lastIndexOf3 < i) {
                String substring = str.substring(0, lastIndexOf3);
                return str.substring(substring.lastIndexOf(47) + 1, substring.length());
            } else if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2) {
                str2 = str.substring(i, lastIndexOf3);
            }
        } else if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2 && lastIndexOf + 2 + 4 > str.length()) {
            str2 = str.substring(lastIndexOf2 + 1, str.length());
        }
        return str2;
    }

    /* renamed from: e */
    public static String m55823e(String str) {
        return C4479q.m55589d(m55822f(str));
    }

    /* renamed from: f */
    public static String m55822f(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    /* renamed from: g */
    public static boolean m55821g(String str) {
        return m55822f(str).trim().toLowerCase().endsWith(IjkMediaMeta.IJKM_KEY_M3U8);
    }

    /* renamed from: h */
    public static String m55820h(String str) {
        String str2;
        int lastIndexOf = str.lastIndexOf("token=");
        String f = m55822f(str);
        if (lastIndexOf != -1) {
            str2 = str.substring(lastIndexOf + 6, str.length());
            f = f + "?token=";
        } else {
            str2 = "";
        }
        try {
            return URLEncoder.encode(f, "utf-8") + str2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: i */
    public static String m55819i(String str) {
        String str2;
        try {
            str2 = URLDecoder.decode(str, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        if (str2.lastIndexOf("token=") != -1) {
            str2 = m55822f(str2) + "?token=" + str.substring(str.lastIndexOf("token%3D") + 8, str.length());
            if (str2.split("token=").length > 1) {
                str2 = str2.substring(0, str.lastIndexOf("token%3D") - 1);
            }
        }
        C1002b.m70391a("TTT").mo70352c("decodeUrl:" + str2, new Object[0]);
        return str2;
    }

    /* renamed from: a */
    public static boolean m55830a(Context context, String str) {
        return !TextUtils.isEmpty(str) && str.contains(context.getPackageName());
    }
}
