package com.flurry.sdk;

import com.tencent.qcloud.core.util.IOUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.flurry.sdk.v */
/* loaded from: classes.dex */
public final class C1427v {

    /* renamed from: c */
    public static SimpleDateFormat f3221c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);

    /* renamed from: a */
    public String f3222a;

    /* renamed from: b */
    public long f3223b;

    public C1427v(String str, long j) {
        this.f3222a = str;
        this.f3223b = j;
    }

    public final String toString() {
        return f3221c.format(Long.valueOf(this.f3223b)) + ": " + this.f3222a + IOUtils.LINE_SEPARATOR_UNIX;
    }
}
