package com.flurry.sdk;

import android.text.TextUtils;

/* renamed from: com.flurry.sdk.fg */
/* loaded from: classes.dex */
public final class C1244fg {
    /* renamed from: a */
    public static boolean m19441a(String... strArr) {
        for (int i = 0; i < 4; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m19442a(Object... objArr) {
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return false;
            }
        }
        return true;
    }
}
