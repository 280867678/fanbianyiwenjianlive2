package com.flurry.sdk;

import com.tencent.qcloud.core.util.IOUtils;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: c  reason: collision with root package name */
    public static SimpleDateFormat f2353c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);

    /* renamed from: a  reason: collision with root package name */
    public String f2354a;

    /* renamed from: b  reason: collision with root package name */
    public long f2355b;

    public v(String str, long j) {
        this.f2354a = str;
        this.f2355b = j;
    }

    public final String toString() {
        return f2353c.format(Long.valueOf(this.f2355b)) + ": " + this.f2354a + IOUtils.LINE_SEPARATOR_UNIX;
    }
}
