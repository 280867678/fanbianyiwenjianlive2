package com.bumptech.glide.load;

import java.io.IOException;

/* renamed from: com.bumptech.glide.load.e */
/* loaded from: classes.dex */
public final class C3528e extends IOException {

    /* renamed from: a */
    private final int f14078a;

    public C3528e(int i) {
        this("Http request failed", i);
    }

    public C3528e(String str, int i) {
        this(str, i, null);
    }

    public C3528e(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
        this.f14078a = i;
    }
}
