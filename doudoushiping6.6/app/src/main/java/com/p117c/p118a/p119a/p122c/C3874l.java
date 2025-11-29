package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.c.l */
/* loaded from: classes2.dex */
public class C3874l extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11379a = "tfhd";

    /* renamed from: b */
    private long f11380b;

    /* renamed from: d */
    private long f11382d;

    /* renamed from: o */
    private C3869g f11385o;

    /* renamed from: p */
    private boolean f11386p;

    /* renamed from: q */
    private boolean f11387q;

    /* renamed from: c */
    private long f11381c = -1;

    /* renamed from: e */
    private long f11383e = -1;

    /* renamed from: f */
    private long f11384f = -1;

    public C3874l() {
        super(f11379a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int o_ = mo45084o_();
        long j = (o_ & 1) == 1 ? 16L : 8L;
        if ((o_ & 2) == 2) {
            j += 4;
        }
        if ((o_ & 8) == 8) {
            j += 4;
        }
        if ((o_ & 16) == 16) {
            j += 4;
        }
        return (o_ & 32) == 32 ? j + 4 : j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11380b);
        if ((mo45084o_() & 1) == 1) {
            C3930i.m57264a(byteBuffer, m57547n());
        }
        if ((mo45084o_() & 2) == 2) {
            C3930i.m57260b(byteBuffer, m57546o());
        }
        if ((mo45084o_() & 8) == 8) {
            C3930i.m57260b(byteBuffer, m57545p());
        }
        if ((mo45084o_() & 16) == 16) {
            C3930i.m57260b(byteBuffer, m57544q());
        }
        if ((mo45084o_() & 32) == 32) {
            this.f11385o.m57594a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11380b = C3928g.m57280b(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            this.f11381c = C3928g.m57274h(byteBuffer);
        }
        if ((mo45084o_() & 2) == 2) {
            this.f11382d = C3928g.m57280b(byteBuffer);
        }
        if ((mo45084o_() & 8) == 8) {
            this.f11383e = C3928g.m57280b(byteBuffer);
        }
        if ((mo45084o_() & 16) == 16) {
            this.f11384f = C3928g.m57280b(byteBuffer);
        }
        if ((mo45084o_() & 32) == 32) {
            this.f11385o = new C3869g(byteBuffer);
        }
        if ((mo45084o_() & 65536) == 65536) {
            this.f11386p = true;
        }
        if ((mo45084o_() & 131072) == 131072) {
            this.f11387q = true;
        }
    }

    /* renamed from: c */
    public boolean m57556c() {
        return (mo45084o_() & 1) != 0;
    }

    /* renamed from: i */
    public boolean m57552i() {
        return (mo45084o_() & 2) != 0;
    }

    /* renamed from: j */
    public boolean m57551j() {
        return (mo45084o_() & 8) != 0;
    }

    /* renamed from: k */
    public boolean m57550k() {
        return (mo45084o_() & 16) != 0;
    }

    /* renamed from: l */
    public boolean m57549l() {
        return (mo45084o_() & 32) != 0;
    }

    /* renamed from: m */
    public long m57548m() {
        return this.f11380b;
    }

    /* renamed from: n */
    public long m57547n() {
        return this.f11381c;
    }

    /* renamed from: o */
    public long m57546o() {
        return this.f11382d;
    }

    /* renamed from: p */
    public long m57545p() {
        return this.f11383e;
    }

    /* renamed from: q */
    public long m57544q() {
        return this.f11384f;
    }

    /* renamed from: r */
    public C3869g m57543r() {
        return this.f11385o;
    }

    /* renamed from: s */
    public boolean m57542s() {
        return this.f11386p;
    }

    /* renamed from: t */
    public boolean m57541t() {
        return this.f11387q;
    }

    /* renamed from: a */
    public void m57561a(long j) {
        this.f11380b = j;
    }

    /* renamed from: b */
    public void m57558b(long j) {
        if (j == -1) {
            mo45088b(mo45084o_() & 2147483646);
        } else {
            mo45088b(mo45084o_() | 1);
        }
        this.f11381c = j;
    }

    /* renamed from: c */
    public void m57555c(long j) {
        if (j == -1) {
            mo45088b(mo45084o_() & 2147483645);
        } else {
            mo45088b(mo45084o_() | 2);
        }
        this.f11382d = j;
    }

    /* renamed from: d */
    public void m57554d(long j) {
        mo45088b(mo45084o_() | 8);
        this.f11383e = j;
    }

    /* renamed from: e */
    public void m57553e(long j) {
        mo45088b(mo45084o_() | 16);
        this.f11384f = j;
    }

    /* renamed from: a */
    public void m57560a(C3869g gVar) {
        mo45088b(mo45084o_() | 32);
        this.f11385o = gVar;
    }

    /* renamed from: a */
    public void m57559a(boolean z) {
        mo45088b(mo45084o_() | 65536);
        this.f11386p = z;
    }

    /* renamed from: b */
    public void m57557b(boolean z) {
        mo45088b(mo45084o_() | 131072);
        this.f11387q = z;
    }

    public String toString() {
        return "TrackFragmentHeaderBox{trackId=" + this.f11380b + ", baseDataOffset=" + this.f11381c + ", sampleDescriptionIndex=" + this.f11382d + ", defaultSampleDuration=" + this.f11383e + ", defaultSampleSize=" + this.f11384f + ", defaultSampleFlags=" + this.f11385o + ", durationIsEmpty=" + this.f11386p + ", defaultBaseIsMoof=" + this.f11387q + '}';
    }
}
