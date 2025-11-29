package p067e.p475x.p476a.p477a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;

/* renamed from: e.x.a.a.h */
/* loaded from: classes2.dex */
public class C6111h {
    /* renamed from: a */
    public static boolean m808a(Context context) {
        return C6110g.m812a(context) >= 6060100;
    }

    /* renamed from: b */
    public static void m801b(Context context, String str, String str2, Language language, Language language2) {
        if (m808a(context)) {
            C6108f.m818a("querysdk_jump_to_dict", str, "app", language, language2);
            String format = String.format("yddict://m.youdao.com/dict?q=%s&le=%s", str, str2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(format));
            context.startActivity(intent);
        }
    }

    /* renamed from: c */
    public static void m800c(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m808a(context)) {
            m801b(context, str, str2, language, language2);
        } else {
            m807a(context, m802a(str, str2, language, language2));
        }
    }

    /* renamed from: a */
    public static void m803a(Context context, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            m807a(context, str2);
        } else if (C6110g.m812a(context) >= 6060100) {
            m801b(context, str, str5, C6107e.m822a(str3), C6107e.m822a(str4));
        } else {
            String format = String.format("http://www.u-dictionary.com/home/word/%s/from/" + str3 + "/to/" + str4, str);
            C6108f.m818a("querysdk_jump_to_dict", str, "web", C6107e.m822a(str3), C6107e.m822a(str4));
            m807a(context, format);
        }
    }

    /* renamed from: a */
    public static boolean m806a(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str) || !m808a(context)) {
            return false;
        }
        m801b(context, str, str2, language, language2);
        return true;
    }

    /* renamed from: a */
    public static String m802a(String str, String str2, Language language, Language language2) {
        C6108f.m818a("querysdk_jump_to_dict", str, "web", language, language2);
        return String.format("http://m.youdao.com/dict?le=%s&q=%s", str2, str);
    }

    /* renamed from: a */
    public static void m807a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m805a(Context context, String str, String str2, Language language, Language language2, String str3) {
        if (m808a(context)) {
            C6108f.m818a("querysdk_jump_to_dict", str, "app", language, language2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str3));
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m804a(Context context, String str, String str2, Language language, Language language2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m808a(context)) {
            m805a(context, str, str2, language, language2, str4);
        } else {
            m807a(context, str3);
        }
    }
}
