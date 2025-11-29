package com.heytap.p283a.p287d;

import android.text.TextUtils;

/* renamed from: com.heytap.a.d.e */
/* loaded from: classes.dex */
public class C3149e {
    /* renamed from: a */
    public static int m9588a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                C3147c.m9591b("parseInt--NumberFormatException" + e.getMessage());
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m9587a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i : iArr) {
            sb.append((char) i);
        }
        return sb.toString();
    }
}
