package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bc */
/* loaded from: classes2.dex */
public class C3849bc extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11309a = "stss";

    /* renamed from: b */
    private long[] f11310b;

    public C3849bc() {
        super(f11309a);
    }

    /* renamed from: c */
    public long[] m57666c() {
        return this.f11310b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11310b.length * 4) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f11310b = new long[a];
        for (int i = 0; i < a; i++) {
            this.f11310b[i] = C3928g.m57280b(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11310b.length);
        for (long j : this.f11310b) {
            C3930i.m57260b(byteBuffer, j);
        }
    }

    public String toString() {
        return "SyncSampleBox[entryCount=" + this.f11310b.length + "]";
    }

    /* renamed from: a */
    public void m57667a(long[] jArr) {
        this.f11310b = jArr;
    }
}
