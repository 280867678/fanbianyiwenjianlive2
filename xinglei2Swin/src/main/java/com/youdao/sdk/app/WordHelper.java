package com.youdao.sdk.app;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

public class WordHelper {
    public static boolean supportWordDeepLink(Context context) {
        return Utils.checkYoudaoDictInstalled(context) >= 6060100 ? true : null;
    }

    @Deprecated
    public static void openMore(Context context, String str) {
        openMore(context, str, Language.ENGLISH.getVoiceCode(), null, null);
    }

    public static void openMore(Context context, String str, String str2, Language language, Language language2) {
        if (!TextUtils.isEmpty(str)) {
            if (supportWordDeepLink(context)) {
                openDict(context, str, str2, language, language2);
            } else {
                openBrowser(context, getWordDetailUrl(str, str2, language, language2));
            }
        }
    }

    public static void openMore_Foreigner(Context context, String str, String str2, String str3, String str4, String str5) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                openBrowser(context, str2);
            } else if (Utils.checkYoudaoDictInstalled(context) >= 6060100) {
                openDict(context, str, str5, LanguageUtils.getLangByCode(str3), LanguageUtils.getLangByCode(str4));
            } else {
                str2 = new StringBuilder();
                str2.append("http://www.u-dictionary.com/home/word/%s/from/");
                str2.append(str3);
                str2.append("/to/");
                str2.append(str4);
                str2 = String.format(str2.toString(), new Object[]{str});
                Stats.doOtherStatistics("querysdk_jump_to_dict", str, "web", LanguageUtils.getLangByCode(str3), LanguageUtils.getLangByCode(str4));
                openBrowser(context, str2);
            }
        }
    }

    @Deprecated
    public static boolean openDeepLink(Context context, String str) {
        if (TextUtils.isEmpty(str) || !supportWordDeepLink(context)) {
            return null;
        }
        openDict(context, str, Language.ENGLISH.getVoiceCode(), null, null);
        return true;
    }

    public static boolean openDeepLink(Context context, String str, String str2, Language language, Language language2) {
        if (TextUtils.isEmpty(str) || !supportWordDeepLink(context)) {
            return null;
        }
        openDict(context, str, str2, language, language2);
        return true;
    }

    @Deprecated
    public static String getWordDetailUrl(String str) {
        return getWordDetailUrl(str, Language.ENGLISH.getVoiceCode(), null, null);
    }

    public static String getWordDetailUrl(String str, String str2, Language language, Language language2) {
        Stats.doOtherStatistics("querysdk_jump_to_dict", str, "web", language, language2);
        return String.format("http://m.youdao.com/dict?le=%s&q=%s", new Object[]{str2, str});
    }

    @Deprecated
    public static void openWordBrowser(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            openBrowser(context, getWordDetailUrl(str));
        }
    }

    private static void openBrowser(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        }
    }

    private static void openDict(Context context, String str, String str2, Language language, Language language2) {
        if (supportWordDeepLink(context)) {
            Stats.doOtherStatistics("querysdk_jump_to_dict", str, "app", language, language2);
            str = String.format("yddict://m.youdao.com/dict?q=%s&le=%s", new Object[]{str, str2});
            str2 = new Intent("android.intent.action.VIEW");
            str2.setData(Uri.parse(str));
            context.startActivity(str2);
        }
    }

    private static void openDictWithDeeplink(Context context, String str, String str2, Language language, Language language2, String str3) {
        if (supportWordDeepLink(context) != null) {
            Stats.doOtherStatistics("querysdk_jump_to_dict", str, "app", language, language2);
            str = new Intent("android.intent.action.VIEW");
            str.setData(Uri.parse(str3));
            context.startActivity(str);
        }
    }

    public static void openMore(Context context, String str, String str2, Language language, Language language2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            if (supportWordDeepLink(context)) {
                openDictWithDeeplink(context, str, str2, language, language2, str4);
            } else {
                openBrowser(context, str3);
            }
        }
    }
}
