package com.wasai.apk.p436j;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* renamed from: com.wasai.apk.j.v */
/* loaded from: classes2.dex */
public class VerifyUtils {
    /* renamed from: a */
    public static boolean m3812a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^1[3,4,5,6,7,8,9]\\d{9}$").matcher(str).matches();
    }
}
