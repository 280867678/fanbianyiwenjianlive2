package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.c.a.a.c.n */
/* loaded from: classes2.dex */
public class C3877n extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11400a = "trun";

    /* renamed from: b */
    private int f11401b;

    /* renamed from: c */
    private C3869g f11402c;

    /* renamed from: d */
    private List<C3878a> f11403d = new ArrayList();

    /* renamed from: c */
    public List<C3878a> m57504c() {
        return this.f11403d;
    }

    /* renamed from: com.c.a.a.c.n$a */
    /* loaded from: classes2.dex */
    public static class C3878a {

        /* renamed from: a */
        private long f11404a;

        /* renamed from: b */
        private long f11405b;

        /* renamed from: c */
        private C3869g f11406c;

        /* renamed from: d */
        private long f11407d;

        public C3878a() {
        }

        public C3878a(long j, long j2, C3869g gVar, int i) {
            this.f11404a = j;
            this.f11405b = j2;
            this.f11406c = gVar;
            this.f11407d = i;
        }

        /* renamed from: a */
        public long m57489a() {
            return this.f11404a;
        }

        /* renamed from: b */
        public long m57482b() {
            return this.f11405b;
        }

        /* renamed from: c */
        public C3869g m57478c() {
            return this.f11406c;
        }

        /* renamed from: d */
        public long m57475d() {
            return this.f11407d;
        }

        /* renamed from: a */
        public void m57487a(long j) {
            this.f11404a = j;
        }

        /* renamed from: b */
        public void m57481b(long j) {
            this.f11405b = j;
        }

        /* renamed from: a */
        public void m57486a(C3869g gVar) {
            this.f11406c = gVar;
        }

        /* renamed from: a */
        public void m57488a(int i) {
            this.f11407d = i;
        }

        public String toString() {
            return "Entry{duration=" + this.f11404a + ", size=" + this.f11405b + ", dlags=" + this.f11406c + ", compTimeOffset=" + this.f11407d + '}';
        }
    }

    /* renamed from: c */
    public void m57503c(int i) {
        if (i == -1) {
            mo45088b(mo45084o_() & 16777214);
        } else {
            mo45088b(mo45084o_() | 1);
        }
        this.f11401b = i;
    }

    /* renamed from: i */
    public long[] m57499i() {
        if (!m57492p()) {
            return null;
        }
        long[] jArr = new long[this.f11403d.size()];
        for (int i = 0; i < jArr.length; i++) {
            jArr[i] = this.f11403d.get(i).m57475d();
        }
        return jArr;
    }

    public C3877n() {
        super(f11400a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int o_ = mo45084o_();
        long j = (o_ & 1) == 1 ? 12L : 8L;
        if ((o_ & 4) == 4) {
            j += 4;
        }
        long j2 = 0;
        if ((o_ & 256) == 256) {
            j2 = 4;
        }
        if ((o_ & 512) == 512) {
            j2 += 4;
        }
        if ((o_ & 1024) == 1024) {
            j2 += 4;
        }
        if ((o_ & 2048) == 2048) {
            j2 += 4;
        }
        return j + (j2 * this.f11403d.size());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11403d.size());
        int o_ = mo45084o_();
        if ((o_ & 1) == 1) {
            C3930i.m57260b(byteBuffer, this.f11401b);
        }
        if ((o_ & 4) == 4) {
            this.f11402c.m57594a(byteBuffer);
        }
        for (C3878a aVar : this.f11403d) {
            if ((o_ & 256) == 256) {
                C3930i.m57260b(byteBuffer, aVar.f11404a);
            }
            if ((o_ & 512) == 512) {
                C3930i.m57260b(byteBuffer, aVar.f11405b);
            }
            if ((o_ & 1024) == 1024) {
                aVar.f11406c.m57594a(byteBuffer);
            }
            if ((o_ & 2048) == 2048) {
                if (mo45085n_() == 0) {
                    C3930i.m57260b(byteBuffer, aVar.f11407d);
                } else {
                    byteBuffer.putInt((int) aVar.f11407d);
                }
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        long b = C3928g.m57280b(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            this.f11401b = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        } else {
            this.f11401b = -1;
        }
        if ((mo45084o_() & 4) == 4) {
            this.f11402c = new C3869g(byteBuffer);
        }
        for (int i = 0; i < b; i++) {
            C3878a aVar = new C3878a();
            if ((mo45084o_() & 256) == 256) {
                aVar.f11404a = C3928g.m57280b(byteBuffer);
            }
            if ((mo45084o_() & 512) == 512) {
                aVar.f11405b = C3928g.m57280b(byteBuffer);
            }
            if ((mo45084o_() & 1024) == 1024) {
                aVar.f11406c = new C3869g(byteBuffer);
            }
            if ((mo45084o_() & 2048) == 2048) {
                aVar.f11407d = byteBuffer.getInt();
            }
            this.f11403d.add(aVar);
        }
    }

    /* renamed from: j */
    public long m57498j() {
        return this.f11403d.size();
    }

    /* renamed from: k */
    public boolean m57497k() {
        return (mo45084o_() & 1) == 1;
    }

    /* renamed from: l */
    public boolean m57496l() {
        return (mo45084o_() & 4) == 4;
    }

    /* renamed from: m */
    public boolean m57495m() {
        return (mo45084o_() & 512) == 512;
    }

    /* renamed from: n */
    public boolean m57494n() {
        return (mo45084o_() & 256) == 256;
    }

    /* renamed from: o */
    public boolean m57493o() {
        return (mo45084o_() & 1024) == 1024;
    }

    /* renamed from: p */
    public boolean m57492p() {
        return (mo45084o_() & 2048) == 2048;
    }

    /* renamed from: a */
    public void m57506a(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 1);
        } else {
            mo45088b(mo45084o_() & 16777214);
        }
    }

    /* renamed from: b */
    public void m57505b(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 512);
        } else {
            mo45088b(mo45084o_() & 16776703);
        }
    }

    /* renamed from: c */
    public void m57502c(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 256);
        } else {
            mo45088b(mo45084o_() & 16776959);
        }
    }

    /* renamed from: d */
    public void m57501d(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 1024);
        } else {
            mo45088b(mo45084o_() & 16776191);
        }
    }

    /* renamed from: e */
    public void m57500e(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 2048);
        } else {
            mo45088b(mo45084o_() & 16775167);
        }
    }

    /* renamed from: q */
    public int m57491q() {
        return this.f11401b;
    }

    /* renamed from: r */
    public C3869g m57490r() {
        return this.f11402c;
    }

    /* renamed from: a */
    public void m57508a(C3869g gVar) {
        if (gVar == null) {
            mo45088b(mo45084o_() & 16777211);
        } else {
            mo45088b(mo45084o_() | 4);
        }
        this.f11402c = gVar;
    }

    public String toString() {
        return "TrackRunBox{sampleCount=" + this.f11403d.size() + ", dataOffset=" + this.f11401b + ", dataOffsetPresent=" + m57497k() + ", sampleSizePresent=" + m57495m() + ", sampleDurationPresent=" + m57494n() + ", sampleFlagsPresentPresent=" + m57493o() + ", sampleCompositionTimeOffsetPresent=" + m57492p() + ", firstSampleFlags=" + this.f11402c + '}';
    }

    /* renamed from: a */
    public void m57507a(List<C3878a> list) {
        this.f11403d = list;
    }
}
