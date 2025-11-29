package com.p117c.p118a.p119a.p124e;

import android.support.p019v4.media.session.PlaybackStateCompat;
import com.googlecode.mp4parser.AbstractC7461e;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

/* renamed from: com.c.a.a.e.g */
/* loaded from: classes2.dex */
public class C3890g extends AbstractC3883a {

    /* renamed from: b */
    public static final String f11457b = "tx3g";

    /* renamed from: c */
    public static final String f11458c = "enct";

    /* renamed from: d */
    private long f11459d;

    /* renamed from: e */
    private int f11460e;

    /* renamed from: f */
    private int f11461f;

    /* renamed from: g */
    private int[] f11462g;

    /* renamed from: h */
    private C3891a f11463h;

    /* renamed from: i */
    private C3892b f11464i;

    @Override // com.googlecode.mp4parser.C7441d
    public String toString() {
        return "TextSampleEntry";
    }

    public C3890g() {
        super(f11457b);
        this.f11462g = new int[4];
        this.f11463h = new C3891a();
        this.f11464i = new C3892b();
    }

    public C3890g(String str) {
        super(str);
        this.f11462g = new int[4];
        this.f11463h = new C3891a();
        this.f11464i = new C3892b();
    }

    /* renamed from: a */
    public void m57435a(String str) {
        this.f24385p = str;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(38);
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        this.f11459d = C3928g.m57280b(allocate);
        this.f11460e = C3928g.m57276f(allocate);
        this.f11461f = C3928g.m57276f(allocate);
        this.f11462g = new int[4];
        this.f11462g[0] = C3928g.m57276f(allocate);
        this.f11462g[1] = C3928g.m57276f(allocate);
        this.f11462g[2] = C3928g.m57276f(allocate);
        this.f11462g[3] = C3928g.m57276f(allocate);
        this.f11463h = new C3891a();
        this.f11463h.m57413a(allocate);
        this.f11464i = new C3892b();
        this.f11464i.m57410a(allocate);
        mo45224a(eVar, j - 38, cVar);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(38);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        C3930i.m57260b(allocate, this.f11459d);
        C3930i.m57254d(allocate, this.f11460e);
        C3930i.m57254d(allocate, this.f11461f);
        C3930i.m57254d(allocate, this.f11462g[0]);
        C3930i.m57254d(allocate, this.f11462g[1]);
        C3930i.m57254d(allocate, this.f11462g[2]);
        C3930i.m57254d(allocate, this.f11462g[3]);
        this.f11463h.m57412b(allocate);
        this.f11464i.m57409b(allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    /* renamed from: b */
    public C3891a m57432b() {
        return this.f11463h;
    }

    /* renamed from: a */
    public void m57437a(C3891a aVar) {
        this.f11463h = aVar;
    }

    /* renamed from: d */
    public C3892b m57427d() {
        return this.f11464i;
    }

    /* renamed from: a */
    public void m57436a(C3892b bVar) {
        this.f11464i = bVar;
    }

    /* renamed from: i */
    public boolean m57423i() {
        return (this.f11459d & 32) == 32;
    }

    /* renamed from: a */
    public void m57434a(boolean z) {
        if (z) {
            this.f11459d |= 32;
        } else {
            this.f11459d &= -33;
        }
    }

    /* renamed from: j */
    public boolean m57422j() {
        return (this.f11459d & 64) == 64;
    }

    /* renamed from: b */
    public void m57430b(boolean z) {
        if (z) {
            this.f11459d |= 64;
        } else {
            this.f11459d &= -65;
        }
    }

    /* renamed from: k */
    public boolean m57421k() {
        return (this.f11459d & 384) == 384;
    }

    /* renamed from: c */
    public void m57428c(boolean z) {
        if (z) {
            this.f11459d |= 384;
        } else {
            this.f11459d &= -385;
        }
    }

    /* renamed from: l */
    public boolean m57420l() {
        return (this.f11459d & 2048) == 2048;
    }

    /* renamed from: d */
    public void m57426d(boolean z) {
        if (z) {
            this.f11459d |= 2048;
        } else {
            this.f11459d &= -2049;
        }
    }

    /* renamed from: m */
    public boolean m57419m() {
        return (this.f11459d & 131072) == 131072;
    }

    /* renamed from: e */
    public void m57425e(boolean z) {
        if (z) {
            this.f11459d |= 131072;
        } else {
            this.f11459d &= -131073;
        }
    }

    /* renamed from: n */
    public boolean m57418n() {
        return (this.f11459d & PlaybackStateCompat.ACTION_SET_REPEAT_MODE) == PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    /* renamed from: f */
    public void m57424f(boolean z) {
        if (z) {
            this.f11459d |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        } else {
            this.f11459d &= -262145;
        }
    }

    /* renamed from: o */
    public int m57417o() {
        return this.f11460e;
    }

    /* renamed from: b */
    public void m57431b(int i) {
        this.f11460e = i;
    }

    /* renamed from: p */
    public int m57416p() {
        return this.f11461f;
    }

    /* renamed from: c */
    public void m57429c(int i) {
        this.f11461f = i;
    }

    /* renamed from: q */
    public int[] m57415q() {
        return this.f11462g;
    }

    /* renamed from: a */
    public void m57433a(int[] iArr) {
        this.f11462g = iArr;
    }

    /* renamed from: com.c.a.a.e.g$a */
    /* loaded from: classes2.dex */
    public static class C3891a {

        /* renamed from: a */
        int f11465a;

        /* renamed from: b */
        int f11466b;

        /* renamed from: c */
        int f11467c;

        /* renamed from: d */
        int f11468d;

        /* renamed from: a */
        public int m57414a() {
            return 8;
        }

        public C3891a() {
        }

        public C3891a(int i, int i2, int i3, int i4) {
            this.f11465a = i;
            this.f11466b = i2;
            this.f11467c = i3;
            this.f11468d = i4;
        }

        /* renamed from: a */
        public void m57413a(ByteBuffer byteBuffer) {
            this.f11465a = C3928g.m57278d(byteBuffer);
            this.f11466b = C3928g.m57278d(byteBuffer);
            this.f11467c = C3928g.m57278d(byteBuffer);
            this.f11468d = C3928g.m57278d(byteBuffer);
        }

        /* renamed from: b */
        public void m57412b(ByteBuffer byteBuffer) {
            C3930i.m57261b(byteBuffer, this.f11465a);
            C3930i.m57261b(byteBuffer, this.f11466b);
            C3930i.m57261b(byteBuffer, this.f11467c);
            C3930i.m57261b(byteBuffer, this.f11468d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3891a aVar = (C3891a) obj;
            return this.f11467c == aVar.f11467c && this.f11466b == aVar.f11466b && this.f11468d == aVar.f11468d && this.f11465a == aVar.f11465a;
        }

        public int hashCode() {
            return (((((this.f11465a * 31) + this.f11466b) * 31) + this.f11467c) * 31) + this.f11468d;
        }
    }

    /* renamed from: com.c.a.a.e.g$b */
    /* loaded from: classes2.dex */
    public static class C3892b {

        /* renamed from: a */
        int f11469a;

        /* renamed from: b */
        int f11470b;

        /* renamed from: c */
        int f11471c;

        /* renamed from: d */
        int f11472d;

        /* renamed from: e */
        int f11473e;

        /* renamed from: f */
        int[] f11474f;

        /* renamed from: a */
        public int m57411a() {
            return 12;
        }

        public C3892b() {
            this.f11474f = new int[]{255, 255, 255, 255};
        }

        public C3892b(int i, int i2, int i3, int i4, int i5, int[] iArr) {
            this.f11474f = new int[]{255, 255, 255, 255};
            this.f11469a = i;
            this.f11470b = i2;
            this.f11471c = i3;
            this.f11472d = i4;
            this.f11473e = i5;
            this.f11474f = iArr;
        }

        /* renamed from: a */
        public void m57410a(ByteBuffer byteBuffer) {
            this.f11469a = C3928g.m57278d(byteBuffer);
            this.f11470b = C3928g.m57278d(byteBuffer);
            this.f11471c = C3928g.m57278d(byteBuffer);
            this.f11472d = C3928g.m57276f(byteBuffer);
            this.f11473e = C3928g.m57276f(byteBuffer);
            this.f11474f = new int[4];
            this.f11474f[0] = C3928g.m57276f(byteBuffer);
            this.f11474f[1] = C3928g.m57276f(byteBuffer);
            this.f11474f[2] = C3928g.m57276f(byteBuffer);
            this.f11474f[3] = C3928g.m57276f(byteBuffer);
        }

        /* renamed from: b */
        public void m57409b(ByteBuffer byteBuffer) {
            C3930i.m57261b(byteBuffer, this.f11469a);
            C3930i.m57261b(byteBuffer, this.f11470b);
            C3930i.m57261b(byteBuffer, this.f11471c);
            C3930i.m57254d(byteBuffer, this.f11472d);
            C3930i.m57254d(byteBuffer, this.f11473e);
            C3930i.m57254d(byteBuffer, this.f11474f[0]);
            C3930i.m57254d(byteBuffer, this.f11474f[1]);
            C3930i.m57254d(byteBuffer, this.f11474f[2]);
            C3930i.m57254d(byteBuffer, this.f11474f[3]);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3892b bVar = (C3892b) obj;
            return this.f11470b == bVar.f11470b && this.f11472d == bVar.f11472d && this.f11471c == bVar.f11471c && this.f11473e == bVar.f11473e && this.f11469a == bVar.f11469a && Arrays.equals(this.f11474f, bVar.f11474f);
        }

        public int hashCode() {
            int i = ((((((((this.f11469a * 31) + this.f11470b) * 31) + this.f11471c) * 31) + this.f11472d) * 31) + this.f11473e) * 31;
            int[] iArr = this.f11474f;
            return i + (iArr != null ? Arrays.hashCode(iArr) : 0);
        }
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 38;
        return u + ((this.f24386q || u >= 4294967296L) ? 16 : 8);
    }
}
