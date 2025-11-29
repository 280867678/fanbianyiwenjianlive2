package tencent.p127dc;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: tencent.dc.e1 */
/* loaded from: classes.dex */
public class RandomKeywords {

    /* renamed from: a */
    public static int f7566a;

    /* renamed from: b */
    public static String[] f7567b = {"%E7%B4%A0%E4%BA%BA", "%E7%99%BD%E8%99%8E", "%E5%B0%91%E5%A5%B3", "%E5%AD%97%E5%B9%95", "%E7%97%B4%E5%A5%B3", "%E5%90%8C%E6%80%A7", "%E4%B8%AD%E5%87%BA", "%E5%8F%A3%E4%BA%A4", "%E5%A4%9AP", "%E4%B8%B0%E8%87%80", "%E9%95%BF%E5%8F%91", "%E5%A5%B3%E4%BB%86", "%E9%AA%91%E4%B9%98%E4%BD%8D", "%E7%9F%AD%E5%8F%91", "%E6%97%A0%E7%A0%81"};

    /* renamed from: a */
    public static String m9086a(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m9085b() {
        String[] strArr = f7567b;
        try {
            return URLDecoder.decode(strArr[(int) ((Math.random() * ((strArr.length - 1) - 0)) + 0)], "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m9084c() {
        String str;
        String[] strArr = f7567b;
        try {
            str = URLDecoder.decode(strArr[f7566a % strArr.length], "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = "";
        }
        f7566a++;
        return str;
    }
}
