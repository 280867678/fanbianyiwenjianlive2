package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Locale;

/* renamed from: com.blankj.utilcode.util.ae */
/* loaded from: classes3.dex */
public class C3615ae {

    /* renamed from: a */
    private static final String f10863a = "KEY_LOCALE";

    private C3615ae() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m59455a(Class<? extends Activity> cls) {
        m59453a(Resources.getSystem().getConfiguration().locale, cls, true);
    }

    /* renamed from: a */
    public static void m59454a(@AbstractC0208af Locale locale, Class<? extends Activity> cls) {
        if (locale != null) {
            m59453a(locale, cls, false);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static void m59453a(@AbstractC0208af Locale locale, Class<? extends Activity> cls, boolean z) {
        Intent intent;
        if (locale != null) {
            if (z) {
                C3639ar.m59096a().m59087a(f10863a, "");
            } else {
                String language = locale.getLanguage();
                String country = locale.getCountry();
                C3639ar a = C3639ar.m59096a();
                a.m59087a(f10863a, language + "$" + country);
            }
            m59457a(Utils.m59791a(), locale);
            if (cls == null) {
                intent = new Intent();
                intent.setComponent(new ComponentName(Utils.m59791a(), m59459a()));
            } else {
                intent = new Intent(Utils.m59791a(), cls);
            }
            intent.addFlags(335577088);
            Utils.m59791a().startActivity(intent);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m59458a(@AbstractC0208af Activity activity) {
        if (activity != null) {
            String b = C3639ar.m59096a().m59079b(f10863a);
            if (TextUtils.isEmpty(b)) {
                Locale locale = Resources.getSystem().getConfiguration().locale;
                m59457a(Utils.m59791a(), locale);
                m59457a(activity, locale);
                return;
            }
            String[] split = b.split("\\$");
            if (split.length != 2) {
                Log.e("LanguageUtils", "The string of " + b + " is not in the correct format.");
                return;
            }
            Locale locale2 = new Locale(split[0], split[1]);
            m59457a(Utils.m59791a(), locale2);
            m59457a(activity, locale2);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static void m59457a(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Locale locale2 = configuration.locale;
        if (!m59456a(locale2.getLanguage(), locale.getLanguage()) || !m59456a(locale2.getCountry(), locale.getCountry())) {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (Build.VERSION.SDK_INT >= 17) {
                configuration.setLocale(locale);
                context.createConfigurationContext(configuration);
            } else {
                configuration.locale = locale;
            }
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    /* renamed from: a */
    private static boolean m59456a(CharSequence charSequence, CharSequence charSequence2) {
        int length;
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || (length = charSequence.length()) != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static String m59459a() {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(Utils.m59791a().getPackageName());
        ResolveInfo next = Utils.m59791a().getPackageManager().queryIntentActivities(intent, 0).iterator().next();
        return next != null ? next.activityInfo.name : "no launcher activity";
    }
}
