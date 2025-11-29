package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.e */
/* loaded from: classes2.dex */
public class C3882e extends AbstractC3895f {

    /* renamed from: a */
    public static final String f11416a = "co64";

    /* renamed from: b */
    private long[] f11417b;

    public C3882e() {
        super(f11416a);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3895f
    /* renamed from: a */
    public long[] mo57393a() {
        return this.f11417b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3895f
    /* renamed from: a */
    public void mo57392a(long[] jArr) {
        this.f11417b = jArr;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11417b.length * 8) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11417b = new long[a];
        for (int i = 0; i < a; i++) {
            this.f11417b[i] = C3928g.m57274h(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11417b.length);
        for (long j : this.f11417b) {
            C3930i.m57264a(byteBuffer, j);
        }
    }
}
