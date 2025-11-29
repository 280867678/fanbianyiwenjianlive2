package com.google.zxing.common;

import java.nio.charset.Charset;

/* loaded from: classes2.dex */
public final class StringUtils {

    /* renamed from: a */
    public static final String f28212a = Charset.defaultCharset().name();

    /* renamed from: b */
    public static final boolean f28213b;

    static {
        f28213b = "SJIS".equalsIgnoreCase(f28212a) || "EUC_JP".equalsIgnoreCase(f28212a);
    }
}
