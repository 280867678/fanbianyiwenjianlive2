package com.google.android.exoplayer2.util;

import android.text.TextUtils;

/* renamed from: com.google.android.exoplayer2.util.fc */
/* loaded from: classes6.dex */
public final class C1391fc {
    public static boolean OooO00o(Object... objArr) {
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0O0(String... strArr) {
        for (int i = 0; i < 4; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                return false;
            }
        }
        return true;
    }
}
