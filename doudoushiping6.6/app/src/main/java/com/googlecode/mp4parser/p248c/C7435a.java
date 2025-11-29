package com.googlecode.mp4parser.p248c;

import com.googlecode.mp4parser.p235b.p245h.AbstractC7425c;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.c.a */
/* loaded from: classes4.dex */
public class C7435a extends AbstractC7425c {

    /* renamed from: b */
    public static UUID f24772b = UUID.fromString("00000000-0000-0000-0000-000000000000");

    /* renamed from: c */
    ByteBuffer f24773c;

    static {
        f24743a.put(f24772b, C7435a.class);
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: a */
    public UUID mo45236a() {
        return f24772b;
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: a */
    public void mo45235a(ByteBuffer byteBuffer) {
        this.f24773c = byteBuffer;
    }

    @Override // com.googlecode.mp4parser.p235b.p245h.AbstractC7425c
    /* renamed from: b */
    public ByteBuffer mo45233b() {
        return this.f24773c;
    }
}
