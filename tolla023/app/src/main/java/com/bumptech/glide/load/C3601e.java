package com.bumptech.glide.load;

import java.io.IOException;

/* renamed from: com.bumptech.glide.load.e */
/* loaded from: classes.dex */
public final class C3601e extends IOException {

    /* renamed from: a */
    private final int f14251a;

    public C3601e(int i) {
        this("Http request failed", i);
    }

    public C3601e(String str, int i) {
        this(str, i, null);
    }

    public C3601e(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
        this.f14251a = i;
    }
}
