package d.k.a.d.a.e;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f9856a = 4;

    public static void a(int i2) {
        f9856a = i2;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "DownloaderLogger";
        }
        return "Downloader-" + str;
    }

    public static boolean a() {
        return f9856a <= 3;
    }

    public static void a(String str, String str2) {
        if (str2 != null && f9856a <= 2) {
            Log.v(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (str2 != null && f9856a <= 3) {
            Log.d(b(str), str2);
        }
    }

    public static void a(String str) {
        b("DownloaderLogger", str);
    }
}
