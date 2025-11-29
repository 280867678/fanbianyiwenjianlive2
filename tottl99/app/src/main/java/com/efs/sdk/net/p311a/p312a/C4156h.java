package com.efs.sdk.net.p311a.p312a;

import java.io.ByteArrayOutputStream;

/* renamed from: com.efs.sdk.net.a.a.h */
/* loaded from: classes.dex */
public final class C4156h {

    /* renamed from: a */
    public final AbstractC4150f f15413a;

    /* renamed from: b */
    public ByteArrayOutputStream f15414b;

    /* renamed from: c */
    public C4144a f15415c;

    /* renamed from: d */
    private final String f15416d;

    public C4156h(AbstractC4150f abstractC4150f, String str) {
        this.f15413a = abstractC4150f;
        this.f15416d = str;
    }

    /* renamed from: a */
    public final boolean mo14665a() {
        return this.f15414b != null;
    }

    /* renamed from: b */
    public final void mo14666b() {
        if (mo14665a()) {
            return;
        }
        throw new IllegalStateException("No body found; has createBodySink been called?");
    }
}
