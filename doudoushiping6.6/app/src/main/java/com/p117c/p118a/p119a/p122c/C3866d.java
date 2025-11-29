package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.d */
/* loaded from: classes2.dex */
public class C3866d extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11353a = "mfhd";

    /* renamed from: b */
    private long f11354b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 8L;
    }

    public C3866d() {
        super(f11353a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11354b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11354b = C3928g.m57280b(byteBuffer);
    }

    /* renamed from: c */
    public long m57599c() {
        return this.f11354b;
    }

    /* renamed from: a */
    public void m57600a(long j) {
        this.f11354b = j;
    }

    public String toString() {
        return "MovieFragmentHeaderBox{sequenceNumber=" + this.f11354b + '}';
    }
}
