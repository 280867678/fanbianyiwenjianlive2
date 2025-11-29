package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.util.aa */
/* loaded from: classes.dex */
public class C3308aa {

    /* renamed from: a */
    private static final Pattern f21779a = Pattern.compile("\\$\\{(.*?)\\}");

    private C3308aa() {
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public static String m21101a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @KeepForSdk
    /* renamed from: b */
    public static boolean m21100b(@Nullable String str) {
        return str == null || str.trim().isEmpty();
    }
}
