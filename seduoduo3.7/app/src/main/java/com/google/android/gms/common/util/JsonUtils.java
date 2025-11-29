package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public final class JsonUtils {

    /* renamed from: a */
    public static final Pattern f20089a = Pattern.compile("\\\\.");

    /* renamed from: b */
    public static final Pattern f20090b = Pattern.compile("[\\\\\"/\b\f\n\r\t]");
}
