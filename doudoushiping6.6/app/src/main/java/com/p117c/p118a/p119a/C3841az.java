package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.az */
/* loaded from: classes2.dex */
public class C3841az extends AbstractC3895f {

    /* renamed from: a */
    public static final String f11291a = "stco";

    /* renamed from: b */
    private long[] f11292b = new long[0];

    public C3841az() {
        super(f11291a);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3895f
    /* renamed from: a */
    public long[] mo57393a() {
        return this.f11292b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11292b.length * 4) + 8;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3895f
    /* renamed from: a */
    public void mo57392a(long[] jArr) {
        this.f11292b = jArr;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11292b = new long[a];
        for (int i = 0; i < a; i++) {
            this.f11292b[i] = C3928g.m57280b(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11292b.length);
        for (long j : this.f11292b) {
            C3930i.m57260b(byteBuffer, j);
        }
    }
}
