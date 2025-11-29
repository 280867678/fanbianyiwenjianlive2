package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f6088a = Pattern.compile("\\$\\{(.*?)\\}");

    private a0() {
    }

    @Nullable
    @KeepForSdk
    public static String a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @KeepForSdk
    public static boolean b(@Nullable String str) {
        return str == null || str.trim().isEmpty();
    }
}
