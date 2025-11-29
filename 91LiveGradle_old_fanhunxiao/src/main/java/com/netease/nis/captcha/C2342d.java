package com.netease.nis.captcha;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.LocaleList;
import android.util.DisplayMetrics;
import android.util.Log;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.netease.nis.captcha.CaptchaConfiguration;
import java.util.Locale;

/* renamed from: com.netease.nis.captcha.d */
public class C2342d {

    /* renamed from: a */
    private static boolean f1700a;

    /* renamed from: com.netease.nis.captcha.d$1 */
    static /* synthetic */ class C23431 {

        /* renamed from: a */
        static final /* synthetic */ int[] f1701a = new int[CaptchaConfiguration.LangType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(42:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|(3:41|42|44)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|44) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x004b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x007a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0086 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0092 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00aa */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00ce */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00da */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f2 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            f1701a[CaptchaConfiguration.LangType.LANG_ZH_TW.ordinal()] = 1;
            f1701a[CaptchaConfiguration.LangType.LANG_EN.ordinal()] = 2;
            f1701a[CaptchaConfiguration.LangType.LANG_JA.ordinal()] = 3;
            f1701a[CaptchaConfiguration.LangType.LANG_KO.ordinal()] = 4;
            f1701a[CaptchaConfiguration.LangType.LANG_TH.ordinal()] = 5;
            f1701a[CaptchaConfiguration.LangType.LANG_VI.ordinal()] = 6;
            f1701a[CaptchaConfiguration.LangType.LANG_FR.ordinal()] = 7;
            f1701a[CaptchaConfiguration.LangType.LANG_RU.ordinal()] = 8;
            f1701a[CaptchaConfiguration.LangType.LANG_AR.ordinal()] = 9;
            f1701a[CaptchaConfiguration.LangType.LANG_DE.ordinal()] = 10;
            f1701a[CaptchaConfiguration.LangType.LANG_IT.ordinal()] = 11;
            f1701a[CaptchaConfiguration.LangType.LANG_HE.ordinal()] = 12;
            f1701a[CaptchaConfiguration.LangType.LANG_HI.ordinal()] = 13;
            f1701a[CaptchaConfiguration.LangType.LANG_ID.ordinal()] = 14;
            f1701a[CaptchaConfiguration.LangType.LANG_MY.ordinal()] = 15;
            f1701a[CaptchaConfiguration.LangType.LANG_LO.ordinal()] = 16;
            f1701a[CaptchaConfiguration.LangType.LANG_MS.ordinal()] = 17;
            f1701a[CaptchaConfiguration.LangType.LANG_PL.ordinal()] = 18;
            f1701a[CaptchaConfiguration.LangType.LANG_PT.ordinal()] = 19;
            f1701a[CaptchaConfiguration.LangType.LANG_ES.ordinal()] = 20;
            try {
                f1701a[CaptchaConfiguration.LangType.LANG_TR.ordinal()] = 21;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: a */
    public static String m2038a(CaptchaConfiguration.LangType langType) {
        switch (C23431.f1701a[langType.ordinal()]) {
            case 1:
                return "zh-TW";
            case 2:
                return "en";
            case 3:
                return "ja";
            case 4:
                return "ko";
            case 5:
                return "th";
            case 6:
                return "vi";
            case 7:
                return "fr";
            case 8:
                return "ru";
            case 9:
                return "ar";
            case 10:
                return "de";
            case 11:
                return "it";
            case 12:
                return "he";
            case 13:
                return "hi";
            case 14:
                return DatabaseFieldConfigLoader.FIELD_NAME_ID;
            case 15:
                return "my";
            case 16:
                return "lo";
            case 17:
                return "ms";
            case 18:
                return "pl";
            case 19:
                return "pt";
            case 20:
                return "es";
            case 21:
                return "tr";
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static void m2039a(Context context, CaptchaConfiguration.LangType langType) {
        Locale locale;
        switch (C23431.f1701a[langType.ordinal()]) {
            case 1:
                locale = Locale.TAIWAN;
                break;
            case 2:
                locale = Locale.US;
                break;
            case 3:
                locale = Locale.JAPAN;
                break;
            case 4:
                locale = Locale.KOREA;
                break;
            case 5:
                locale = new Locale("th", "TH");
                break;
            case 6:
                locale = new Locale("vi", "VN");
                break;
            case 7:
                locale = Locale.FRANCE;
                break;
            case 8:
                locale = new Locale("ru", "RU");
                break;
            case 9:
                locale = new Locale("ar", "SA");
                break;
            case 10:
                locale = new Locale("de", "DE");
                break;
            case 11:
                locale = new Locale("it", "IT");
                break;
            case 12:
                locale = new Locale("iw", "IL");
                break;
            case 13:
                locale = new Locale("hi", "IN");
                break;
            case 14:
                locale = new Locale("in", "ID");
                break;
            case 15:
                locale = new Locale("my", "MM");
                break;
            case 16:
                locale = new Locale("lo", "LA");
                break;
            case 17:
                locale = new Locale("ms", "MY");
                break;
            case 18:
                locale = new Locale("pl", "PL");
                break;
            case 19:
                locale = new Locale("pt", "PT");
                break;
            case 20:
                locale = new Locale("es", "ES");
                break;
            case 21:
                locale = new Locale("tr", "TR");
                break;
            default:
                locale = Locale.SIMPLIFIED_CHINESE;
                break;
        }
        m2040a(context, locale);
    }

    /* renamed from: a */
    private static void m2040a(Context context, Locale locale) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            LocaleList localeList = new LocaleList(locale);
            LocaleList.setDefault(localeList);
            configuration.setLocales(localeList);
            context.createConfigurationContext(configuration);
        } else if (i >= 19) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
        resources.updateConfiguration(configuration, displayMetrics);
    }

    /* renamed from: a */
    static void m2041a(String str, Object... objArr) {
        if (f1700a) {
            Log.d(Captcha.TAG, String.format(str, objArr));
        }
    }

    /* renamed from: a */
    static void m2042a(boolean z) {
        f1700a = z;
    }

    /* renamed from: a */
    static boolean m2043a() {
        return f1700a;
    }

    /* renamed from: a */
    public static boolean m2044a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    /* renamed from: b */
    static void m2045b(String str, Object... objArr) {
        if (f1700a) {
            Log.e(Captcha.TAG, String.format(str, objArr));
        }
    }
}
