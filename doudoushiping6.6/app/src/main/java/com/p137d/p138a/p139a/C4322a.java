package com.p137d.p138a.p139a;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.a.a */
/* loaded from: classes2.dex */
public final class C4322a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f12623a = "btrt";

    /* renamed from: b */
    private long f12624b;

    /* renamed from: c */
    private long f12625c;

    /* renamed from: d */
    private long f12626d;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 12L;
    }

    public C4322a() {
        super(f12623a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f12624b = C3928g.m57280b(byteBuffer);
        this.f12625c = C3928g.m57280b(byteBuffer);
        this.f12626d = C3928g.m57280b(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57260b(byteBuffer, this.f12624b);
        C3930i.m57260b(byteBuffer, this.f12625c);
        C3930i.m57260b(byteBuffer, this.f12626d);
    }

    /* renamed from: a */
    public long m56237a() {
        return this.f12624b;
    }

    /* renamed from: a */
    public void m56236a(long j) {
        this.f12624b = j;
    }

    /* renamed from: b */
    public long m56235b() {
        return this.f12625c;
    }

    /* renamed from: b */
    public void m56234b(long j) {
        this.f12625c = j;
    }

    /* renamed from: c */
    public long m56233c() {
        return this.f12626d;
    }

    /* renamed from: c */
    public void m56232c(long j) {
        this.f12626d = j;
    }
}
