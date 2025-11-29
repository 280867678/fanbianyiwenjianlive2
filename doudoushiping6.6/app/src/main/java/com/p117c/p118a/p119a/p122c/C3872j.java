package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.j */
/* loaded from: classes2.dex */
public class C3872j extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11376a = "tfdt";

    /* renamed from: b */
    private long f11377b;

    public C3872j() {
        super(f11376a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return mo45085n_() == 0 ? 8L : 12L;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, this.f11377b);
        } else {
            C3930i.m57260b(byteBuffer, this.f11377b);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            this.f11377b = C3928g.m57274h(byteBuffer);
        } else {
            this.f11377b = C3928g.m57280b(byteBuffer);
        }
    }

    /* renamed from: c */
    public long m57563c() {
        return this.f11377b;
    }

    /* renamed from: a */
    public void m57564a(long j) {
        this.f11377b = j;
    }

    public String toString() {
        return "TrackFragmentBaseMediaDecodeTimeBox{baseMediaDecodeTime=" + this.f11377b + '}';
    }
}
