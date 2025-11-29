package com.bumptech.glide.load;

import java.io.IOException;

/* renamed from: com.bumptech.glide.load.e */
/* loaded from: classes.dex */
public final class C3510e extends IOException {

    /* renamed from: a */
    private final int f14072a;

    public C3510e(int i) {
        this("Http request failed", i);
    }

    public C3510e(String str, int i) {
        this(str, i, null);
    }

    public C3510e(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
        this.f14072a = i;
    }
}
