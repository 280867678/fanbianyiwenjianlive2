package com.lahm.library;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;

/* renamed from: com.lahm.library.a */
/* loaded from: classes.dex */
public class AccessibilityServicesCheckUtil {
    private AccessibilityServicesCheckUtil() {
    }

    /* compiled from: AccessibilityServicesCheckUtil.java */
    /* renamed from: com.lahm.library.a$a */
    /* loaded from: classes.dex */
    private static class C4332a {

        /* renamed from: a */
        private static AccessibilityServicesCheckUtil f24622a = new AccessibilityServicesCheckUtil();

        private C4332a() {
        }
    }

    /* renamed from: a */
    public static final AccessibilityServicesCheckUtil m12190a() {
        return C4332a.f24622a;
    }

    /* renamed from: b */
    public Intent m12188b() {
        Intent intent = new Intent();
        intent.setAction("android.settings.ACCESSIBILITY_SETTINGS");
        return intent;
    }

    /* renamed from: a */
    public boolean m12189a(Context context, String str) {
        String string;
        try {
            int i = Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "accessibility_enabled");
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
            if (i != 1 || (string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services")) == null) {
                return false;
            }
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                if (simpleStringSplitter.next().contains(str)) {
                    return true;
                }
            }
            return false;
        } catch (Settings.SettingNotFoundException unused) {
            return false;
        }
    }
}
