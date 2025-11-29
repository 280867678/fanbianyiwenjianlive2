package com.efs.sdk.net.p315a.p316a;

import java.io.ByteArrayOutputStream;

/* renamed from: com.efs.sdk.net.a.a.h */
/* loaded from: classes.dex */
public final class C4251h {

    /* renamed from: a */
    public final AbstractC4245f f15598a;

    /* renamed from: b */
    public ByteArrayOutputStream f15599b;

    /* renamed from: c */
    public C4239a f15600c;

    /* renamed from: d */
    private final String f15601d;

    public C4251h(AbstractC4245f abstractC4245f, String str) {
        this.f15598a = abstractC4245f;
        this.f15601d = str;
    }

    /* renamed from: a */
    public final boolean m13362a() {
        return this.f15599b != null;
    }

    /* renamed from: b */
    public final void m13361b() {
        if (m13362a()) {
            return;
        }
        throw new IllegalStateException("No body found; has createBodySink been called?");
    }
}
