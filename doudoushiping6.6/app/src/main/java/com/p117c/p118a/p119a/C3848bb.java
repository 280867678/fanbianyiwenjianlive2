package com.p117c.p118a.p119a;

import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bb */
/* loaded from: classes2.dex */
public class C3848bb extends AbstractC3803a {

    /* renamed from: a */
    public static final String f11308a = "sthd";

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 4L;
    }

    public String toString() {
        return "SubtitleMediaHeaderBox";
    }

    public C3848bb() {
        super(f11308a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
    }
}
