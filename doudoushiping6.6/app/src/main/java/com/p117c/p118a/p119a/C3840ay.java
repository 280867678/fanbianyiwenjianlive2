package com.p117c.p118a.p119a;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.ay */
/* loaded from: classes2.dex */
public class C3840ay extends AbstractC3803a {

    /* renamed from: a */
    public static final String f11289a = "smhd";

    /* renamed from: b */
    private float f11290b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 8L;
    }

    public C3840ay() {
        super(f11289a);
    }

    /* renamed from: c */
    public float m57695c() {
        return this.f11290b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11290b = C3928g.m57271k(byteBuffer);
        C3928g.m57278d(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57258c(byteBuffer, this.f11290b);
        C3930i.m57261b(byteBuffer, 0);
    }

    public String toString() {
        return "SoundMediaHeaderBox[balance=" + m57695c() + "]";
    }
}
