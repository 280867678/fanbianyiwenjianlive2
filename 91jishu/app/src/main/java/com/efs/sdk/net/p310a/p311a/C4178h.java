package com.efs.sdk.net.p310a.p311a;

import java.io.ByteArrayOutputStream;

/* renamed from: com.efs.sdk.net.a.a.h */
/* loaded from: classes.dex */
public final class C4178h {

    /* renamed from: a */
    public final AbstractC4172f f15425a;

    /* renamed from: b */
    public ByteArrayOutputStream f15426b;

    /* renamed from: c */
    public C4166a f15427c;

    /* renamed from: d */
    private final String f15428d;

    public C4178h(AbstractC4172f abstractC4172f, String str) {
        this.f15425a = abstractC4172f;
        this.f15428d = str;
    }

    /* renamed from: a */
    public final boolean m12451a() {
        return this.f15426b != null;
    }

    /* renamed from: b */
    public final void m12450b() {
        if (m12451a()) {
            return;
        }
        throw new IllegalStateException("No body found; has createBodySink been called?");
    }
}
