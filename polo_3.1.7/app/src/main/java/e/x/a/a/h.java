package e.x.a.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;

/* loaded from: classes2.dex */
public class h {
    public static boolean a(Context context) {
        return g.a(context) >= 6060100;
    }

    public static void b(Context context, String str, String str2, Language language, Language language2) {
        if (a(context)) {
            f.a("querysdk_jump_to_dict", str, "app", language, language2);
            String format = String.format("yddict://m.youdao.com/dict?q=%s&le=%s", str, str2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(format));
            context.startActivity(intent);
        }
    }

    public static void c(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (a(context)) {
            b(context, str, str2, language, language2);
        } else {
            a(context, a(str, str2, language, language2));
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            a(context, str2);
        } else if (g.a(context) >= 6060100) {
            b(context, str, str5, e.a(str3), e.a(str4));
        } else {
            String format = String.format("http://www.u-dictionary.com/home/word/%s/from/" + str3 + "/to/" + str4, str);
            f.a("querysdk_jump_to_dict", str, "web", e.a(str3), e.a(str4));
            a(context, format);
        }
    }

    public static boolean a(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str) || !a(context)) {
            return false;
        }
        b(context, str, str2, language, language2);
        return true;
    }

    public static String a(String str, String str2, Language language, Language language2) {
        f.a("querysdk_jump_to_dict", str, "web", language, language2);
        return String.format("http://m.youdao.com/dict?le=%s&q=%s", str2, str);
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        }
    }

    public static void a(Context context, String str, String str2, Language language, Language language2, String str3) {
        if (a(context)) {
            f.a("querysdk_jump_to_dict", str, "app", language, language2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str3));
            context.startActivity(intent);
        }
    }

    public static void a(Context context, String str, String str2, Language language, Language language2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (a(context)) {
            a(context, str, str2, language, language2, str4);
        } else {
            a(context, str3);
        }
    }
}
