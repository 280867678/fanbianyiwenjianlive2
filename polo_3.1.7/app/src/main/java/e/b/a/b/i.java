package e.b.a.b;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import java.util.Locale;

/* compiled from: LanguageUtils.java */
/* loaded from: classes.dex */
public class i {
    public static void a(@NonNull Activity activity) {
        if (activity != null) {
            String c2 = Utils.i().c("KEY_LOCALE");
            if (!TextUtils.isEmpty(c2)) {
                if ("VALUE_FOLLOW_SYSTEM".equals(c2)) {
                    Locale locale = Resources.getSystem().getConfiguration().locale;
                    a(Utils.c(), locale);
                    a(activity, locale);
                    return;
                }
                String[] split = c2.split("\\$");
                if (split.length != 2) {
                    Log.e("LanguageUtils", "The string of " + c2 + " is not in the correct format.");
                    return;
                }
                Locale locale2 = new Locale(split[0], split[1]);
                a(Utils.c(), locale2);
                a(activity, locale2);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public static void a(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Locale locale2 = configuration.locale;
        if (!a(locale2.getLanguage(), locale.getLanguage()) || !a(locale2.getCountry(), locale.getCountry())) {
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

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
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
        for (int i2 = 0; i2 < length; i2++) {
            if (charSequence.charAt(i2) != charSequence2.charAt(i2)) {
                return false;
            }
        }
        return true;
    }
}
