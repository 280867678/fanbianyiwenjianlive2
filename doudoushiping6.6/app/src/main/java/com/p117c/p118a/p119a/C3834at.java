package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.at */
/* loaded from: classes2.dex */
public class C3834at extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11272a = "stsz";

    /* renamed from: b */
    int f11273b;

    /* renamed from: c */
    private long f11274c;

    /* renamed from: d */
    private long[] f11275d = new long[0];

    public C3834at() {
        super(f11272a);
    }

    /* renamed from: c */
    public long m57722c() {
        return this.f11274c;
    }

    /* renamed from: a */
    public void m57724a(long j) {
        this.f11274c = j;
    }

    /* renamed from: c */
    public long m57721c(int i) {
        long j = this.f11274c;
        return j > 0 ? j : this.f11275d[i];
    }

    /* renamed from: i */
    public long m57720i() {
        int length;
        if (this.f11274c > 0) {
            length = this.f11273b;
        } else {
            length = this.f11275d.length;
        }
        return length;
    }

    /* renamed from: j */
    public long[] m57719j() {
        return this.f11275d;
    }

    /* renamed from: a */
    public void m57723a(long[] jArr) {
        this.f11275d = jArr;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11274c == 0 ? this.f11275d.length * 4 : 0) + 12;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11274c = C3928g.m57280b(byteBuffer);
        this.f11273b = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        if (this.f11274c == 0) {
            this.f11275d = new long[this.f11273b];
            for (int i = 0; i < this.f11273b; i++) {
                this.f11275d[i] = C3928g.m57280b(byteBuffer);
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11274c);
        if (this.f11274c == 0) {
            C3930i.m57260b(byteBuffer, this.f11275d.length);
            for (long j : this.f11275d) {
                C3930i.m57260b(byteBuffer, j);
            }
            return;
        }
        C3930i.m57260b(byteBuffer, this.f11273b);
    }

    public String toString() {
        return "SampleSizeBox[sampleSize=" + m57722c() + ";sampleCount=" + m57720i() + "]";
    }
}
