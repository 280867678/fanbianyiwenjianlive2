package com.efs.sdk.net.a.a;

import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final f f1292a;

    /* renamed from: b  reason: collision with root package name */
    public ByteArrayOutputStream f1293b;
    public a c;
    private final String d;

    public h(f fVar, String str) {
        this.f1292a = fVar;
        this.d = str;
    }

    public final boolean a() {
        return this.f1293b != null;
    }

    public final void b() {
        if (a()) {
            return;
        }
        throw new IllegalStateException("No body found; has createBodySink been called?");
    }
}
