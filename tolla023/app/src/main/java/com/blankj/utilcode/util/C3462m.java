package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* renamed from: com.blankj.utilcode.util.m */
/* loaded from: classes.dex */
public class C3462m {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15278a(Activity activity) {
        String m15136c = C3449c0.m15317r().m15136c("KEY_LOCALE");
        if (TextUtils.isEmpty(m15136c)) {
            return;
        }
        Locale m15277b = "VALUE_FOLLOW_SYSTEM".equals(m15136c) ? m15277b(Resources.getSystem().getConfiguration()) : m15274e(m15136c);
        if (m15277b == null) {
            return;
        }
        m15272g(activity, m15277b);
        m15272g(C3438a0.m15386a(), m15277b);
    }

    /* renamed from: b */
    private static Locale m15277b(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(0) : configuration.locale;
    }

    /* renamed from: c */
    private static boolean m15276c(String str) {
        int i = 0;
        for (char c : str.toCharArray()) {
            if (c == '$') {
                if (i >= 1) {
                    return false;
                }
                i++;
            }
        }
        return i == 1;
    }

    /* renamed from: d */
    private static void m15275d(Configuration configuration, Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
    }

    /* renamed from: e */
    private static Locale m15274e(String str) {
        Locale m15273f = m15273f(str);
        if (m15273f == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            C3449c0.m15317r().m15133f("KEY_LOCALE");
        }
        return m15273f;
    }

    /* renamed from: f */
    private static Locale m15273f(String str) {
        if (!m15276c(str)) {
            return null;
        }
        try {
            int indexOf = str.indexOf("$");
            return new Locale(str.substring(0, indexOf), str.substring(indexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    private static void m15272g(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        m15275d(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
