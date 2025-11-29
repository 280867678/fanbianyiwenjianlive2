package com.youdao.sdk.app;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.youdao.sdk.app.h */
/* loaded from: classes5.dex */
public class C17328h {
    /* renamed from: a */
    public static boolean m18740a(Context context) {
        return C17327g.m18744a(context) >= 6060100;
    }

    @Deprecated
    /* renamed from: a */
    public static void m18739a(Context context, String str) {
        m18738a(context, str, Language.ENGLISH.getVoiceCode(), null, null);
    }

    /* renamed from: a */
    public static void m18738a(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m18740a(context)) {
            m18729c(context, str, str2, language, language2);
        } else {
            m18728d(context, m18733a(str, str2, language, language2));
        }
    }

    /* renamed from: a */
    public static void m18735a(Context context, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            m18728d(context, str2);
        } else if (C17327g.m18744a(context) >= 6060100) {
            m18729c(context, str, str5, C17324e.m18753b(str3), C17324e.m18753b(str4));
        } else {
            String format = String.format("http://www.u-dictionary.com/home/word/%s/from/" + str3 + "/to/" + str4, str);
            C17325f.m18750a("querysdk_jump_to_dict", str, "web", C17324e.m18753b(str3), C17324e.m18753b(str4));
            m18728d(context, format);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m18732b(Context context, String str) {
        if (TextUtils.isEmpty(str) || !m18740a(context)) {
            return false;
        }
        m18729c(context, str, Language.ENGLISH.getVoiceCode(), null, null);
        return true;
    }

    /* renamed from: b */
    public static boolean m18731b(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str) || !m18740a(context)) {
            return false;
        }
        m18729c(context, str, str2, language, language2);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public static String m18734a(String str) {
        return m18733a(str, Language.ENGLISH.getVoiceCode(), null, null);
    }

    /* renamed from: a */
    public static String m18733a(String str, String str2, Language language, Language language2) {
        C17325f.m18750a("querysdk_jump_to_dict", str, "web", language, language2);
        return String.format("http://m.youdao.com/dict?le=%s&q=%s", str2, str);
    }

    @Deprecated
    /* renamed from: c */
    public static void m18730c(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            m18728d(context, m18734a(str));
        }
    }

    /* renamed from: d */
    private static void m18728d(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        }
    }

    /* renamed from: c */
    private static void m18729c(Context context, String str, String str2, Language language, Language language2) {
        if (m18740a(context)) {
            C17325f.m18750a("querysdk_jump_to_dict", str, C17720u.f56329b, language, language2);
            String format = String.format("yddict://m.youdao.com/dict?q=%s&le=%s", str, str2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(format));
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    private static void m18737a(Context context, String str, String str2, Language language, Language language2, String str3) {
        if (m18740a(context)) {
            C17325f.m18750a("querysdk_jump_to_dict", str, C17720u.f56329b, language, language2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str3));
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m18736a(Context context, String str, String str2, Language language, Language language2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m18740a(context)) {
            m18737a(context, str, str2, language, language2, str4);
        } else {
            m18728d(context, str3);
        }
    }
}
