package com.lahm.library;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;

/* renamed from: com.lahm.library.a */
/* loaded from: classes2.dex */
public class AccessibilityServicesCheckUtil {
    private AccessibilityServicesCheckUtil() {
    }

    /* compiled from: AccessibilityServicesCheckUtil.java */
    /* renamed from: com.lahm.library.a$a */
    /* loaded from: classes2.dex */
    private static class C4721a {

        /* renamed from: a */
        private static AccessibilityServicesCheckUtil f26806a = new AccessibilityServicesCheckUtil();

        private C4721a() {
        }
    }

    /* renamed from: a */
    public static final AccessibilityServicesCheckUtil m14566a() {
        return C4721a.f26806a;
    }

    /* renamed from: b */
    public Intent m14564b() {
        Intent intent = new Intent();
        intent.setAction("android.settings.ACCESSIBILITY_SETTINGS");
        return intent;
    }

    /* renamed from: a */
    public boolean m14565a(Context context, String str) {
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
