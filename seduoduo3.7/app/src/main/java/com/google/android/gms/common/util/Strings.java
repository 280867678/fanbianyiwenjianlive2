package com.google.android.gms.common.util;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public class Strings {

    /* renamed from: a */
    public static final Pattern f20093a = Pattern.compile("\\$\\{(.*?)\\}");

    @KeepForSdk
    /* renamed from: a */
    public static boolean m24734a(@Nullable String str) {
        return str == null || str.trim().isEmpty();
    }
}
