package defpackage;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import com.danikula.videocache.l;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;

/* compiled from: FileNameUtil.java */
/* renamed from: o4  reason: default package */
/* loaded from: classes.dex */
public class o4 {
    public static String a(String str, String str2) {
        String d = d(str);
        String c = c(str2);
        return d + HttpUtils.PATHS_SEPARATOR + c;
    }

    public static String b(String str) {
        String str2;
        int lastIndexOf = str.lastIndexOf("token=");
        String g = g(str);
        if (lastIndexOf != -1) {
            str2 = str.substring(lastIndexOf + 6, str.length());
            g = g + HttpUtils.URL_AND_PARA_SEPARATOR + "token=";
        } else {
            str2 = "";
        }
        try {
            return URLEncoder.encode(g, "utf-8") + str2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String c(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        return lastIndexOf3 != -1 ? (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf3) : (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    public static String d(String str) {
        List asList = Arrays.asList(str.split(HttpUtils.PATHS_SEPARATOR));
        int indexOf = asList.indexOf("_s3");
        return l.a("_s3" + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 1)) + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 2)) + HttpUtils.PATHS_SEPARATOR + ((String) asList.get(indexOf + 3)));
    }

    public static String e(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    public static String f(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    public static String g(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public static boolean h(String str) {
        return g(str).trim().toLowerCase().endsWith(IjkMediaMeta.IJKM_KEY_M3U8);
    }

    public static String a(String str, String str2, String str3) {
        String d = d(str);
        String c = c(str2);
        if (TextUtils.isEmpty(str3)) {
            return d + HttpUtils.PATHS_SEPARATOR + c;
        }
        return d + HttpUtils.PATHS_SEPARATOR + str3 + HttpUtils.PATHS_SEPARATOR + c;
    }

    public static String a(String str) {
        String str2;
        try {
            str2 = URLDecoder.decode(str, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        if (str2.lastIndexOf("token=") != -1) {
            str2 = g(str2) + "?token=" + str.substring(str.lastIndexOf("token%3D") + 8, str.length());
            if (str2.split("token=").length > 1) {
                str2 = str2.substring(0, str.lastIndexOf("token%3D") - 1);
            }
        }
        vw.a("TTT").i("decodeUrl:" + str2, new Object[0]);
        return str2;
    }

    public static boolean a(Context context, String str) {
        return !TextUtils.isEmpty(str) && str.contains(context.getPackageName());
    }
}
