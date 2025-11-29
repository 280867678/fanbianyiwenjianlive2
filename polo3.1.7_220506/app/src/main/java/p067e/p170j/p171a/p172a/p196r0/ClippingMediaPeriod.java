package p067e.p170j.p171a.p172a.p196r0;

import android.support.p004v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.SeekParameters;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

/* renamed from: e.j.a.a.r0.o */
/* loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.AbstractC4573a {

    /* renamed from: b */
    public final MediaPeriod f15606b;

    /* renamed from: c */
    public MediaPeriod.AbstractC4573a f15607c;

    /* renamed from: d */
    public C4561a[] f15608d = new C4561a[0];

    /* renamed from: e */
    public long f15609e;

    /* renamed from: f */
    public long f15610f;

    /* renamed from: g */
    public long f15611g;

    /* compiled from: ClippingMediaPeriod.java */
    /* renamed from: e.j.a.a.r0.o$a */
    /* loaded from: classes.dex */
    public final class C4561a implements SampleStream {

        /* renamed from: b */
        public final SampleStream f15612b;

        /* renamed from: c */
        public boolean f15613c;

        public C4561a(SampleStream d0Var) {
            this.f15612b = d0Var;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public void mo7059a() throws IOException {
            this.f15612b.mo7059a();
        }

        /* renamed from: b */
        public void m7108b() {
            this.f15613c = false;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: d */
        public int mo7056d(long j) {
            if (ClippingMediaPeriod.this.m7113a()) {
                return -3;
            }
            return this.f15612b.mo7056d(j);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        public boolean isReady() {
            return !ClippingMediaPeriod.this.m7113a() && this.f15612b.isReady();
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
        /* renamed from: a */
        public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
            if (ClippingMediaPeriod.this.m7113a()) {
                return -3;
            }
            if (this.f15613c) {
                eVar.m8518e(4);
                return -4;
            }
            int a = this.f15612b.mo7058a(oVar, eVar, z);
            if (a == -5) {
                Format format = oVar.f14817a;
                if (!(format.f3266x == 0 && format.f3267y == 0)) {
                    int i = 0;
                    int i2 = ClippingMediaPeriod.this.f15610f != 0 ? 0 : format.f3266x;
                    if (ClippingMediaPeriod.this.f15611g == Long.MIN_VALUE) {
                        i = format.f3267y;
                    }
                    oVar.f14817a = format.m19273a(i2, i);
                }
                return -5;
            }
            long j = ClippingMediaPeriod.this.f15611g;
            if (j == Long.MIN_VALUE || ((a != -4 || eVar.f13669e < j) && (a != -3 || ClippingMediaPeriod.this.mo7017f() != Long.MIN_VALUE))) {
                return a;
            }
            eVar.mo6962b();
            eVar.m8518e(4);
            this.f15613c = true;
            return -4;
        }
    }

    public ClippingMediaPeriod(MediaPeriod yVar, boolean z, long j, long j2) {
        this.f15606b = yVar;
        this.f15609e = z ? j : -9223372036854775807L;
        this.f15610f = j;
        this.f15611g = j2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public long mo7023b() {
        long b = this.f15606b.mo7023b();
        if (b != Long.MIN_VALUE) {
            long j = this.f15611g;
            if (j == Long.MIN_VALUE || b < j) {
                return b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: c */
    public void mo7021c() throws IOException {
        this.f15606b.mo7021c();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: d */
    public long mo7019d() {
        if (m7113a()) {
            long j = this.f15609e;
            this.f15609e = -9223372036854775807L;
            long d = mo7019d();
            return d != -9223372036854775807L ? d : j;
        }
        long d2 = this.f15606b.mo7019d();
        if (d2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        Assertions.m6341b(d2 >= this.f15610f);
        long j2 = this.f15611g;
        if (j2 != Long.MIN_VALUE && d2 > j2) {
            z = false;
        }
        Assertions.m6341b(z);
        return d2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: e */
    public TrackGroupArray mo7018e() {
        return this.f15606b.mo7018e();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public long mo7017f() {
        long f = this.f15606b.mo7017f();
        if (f != Long.MIN_VALUE) {
            long j = this.f15611g;
            if (j == Long.MIN_VALUE || f < j) {
                return f;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7025a(MediaPeriod.AbstractC4573a aVar, long j) {
        this.f15607c = aVar;
        this.f15606b.mo7025a(this, j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public void mo7020c(long j) {
        this.f15606b.mo7020c(j);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod, p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        return this.f15606b.mo7022b(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L_0x0065;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7024a(AbstractC4604f[] fVarArr, boolean[] zArr, SampleStream[] d0VarArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.f15608d = new C4561a[d0VarArr.length];
        SampleStream[] d0VarArr2 = new SampleStream[d0VarArr.length];
        int i = 0;
        while (true) {
            SampleStream d0Var = null;
            if (i >= d0VarArr.length) {
                break;
            }
            C4561a[] aVarArr = this.f15608d;
            aVarArr[i] = (C4561a) d0VarArr[i];
            if (aVarArr[i] != null) {
                d0Var = aVarArr[i].f15612b;
            }
            d0VarArr2[i] = d0Var;
            i++;
        }
        long a = this.f15606b.mo7024a(fVarArr, zArr, d0VarArr2, zArr2, j);
        if (m7113a()) {
            long j3 = this.f15610f;
            if (j == j3 && m7112a(j3, fVarArr)) {
                j2 = a;
                this.f15609e = j2;
                if (a != j) {
                    if (a >= this.f15610f) {
                        long j4 = this.f15611g;
                        if (j4 != Long.MIN_VALUE) {
                        }
                    }
                    z = false;
                    Assertions.m6341b(z);
                    for (int i2 = 0; i2 < d0VarArr.length; i2++) {
                        if (d0VarArr2[i2] == null) {
                            this.f15608d[i2] = null;
                        } else if (d0VarArr[i2] == null || this.f15608d[i2].f15612b != d0VarArr2[i2]) {
                            this.f15608d[i2] = new C4561a(d0VarArr2[i2]);
                        }
                        d0VarArr[i2] = this.f15608d[i2];
                    }
                    return a;
                }
                z = true;
                Assertions.m6341b(z);
                while (i2 < d0VarArr.length) {
                }
                return a;
            }
        }
        j2 = -9223372036854775807L;
        this.f15609e = j2;
        if (a != j) {
        }
        z = true;
        Assertions.m6341b(z);
        while (i2 < d0VarArr.length) {
        }
        return a;
    }

    /* renamed from: b */
    public void mo7111a(MediaPeriod yVar) {
        this.f15607c.mo7111a((MediaPeriod.AbstractC4573a) this);
    }

    /* renamed from: b */
    public final SeekParameters m7110b(long j, SeekParameters e0Var) {
        long b = C4643i0.m6241b(e0Var.f13367a, 0L, j - this.f15610f);
        long j2 = e0Var.f13368b;
        long j3 = this.f15611g;
        long b2 = C4643i0.m6241b(j2, 0L, j3 == Long.MIN_VALUE ? RecyclerView.FOREVER_NS : j3 - j);
        return (b == e0Var.f13367a && b2 == e0Var.f13368b) ? e0Var : new SeekParameters(b, b2);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public void mo7026a(long j, boolean z) {
        this.f15606b.mo7026a(j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L_0x0035;
     */
    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7028a(long j) {
        C4561a[] aVarArr;
        this.f15609e = -9223372036854775807L;
        boolean z = false;
        for (C4561a aVar : this.f15608d) {
            if (aVar != null) {
                aVar.m7108b();
            }
        }
        long a = this.f15606b.mo7028a(j);
        if (a != j) {
            if (a >= this.f15610f) {
                long j2 = this.f15611g;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            Assertions.m6341b(z);
            return a;
        }
        z = true;
        Assertions.m6341b(z);
        return a;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod
    /* renamed from: a */
    public long mo7027a(long j, SeekParameters e0Var) {
        long j2 = this.f15610f;
        if (j == j2) {
            return j2;
        }
        return this.f15606b.mo7027a(j, m7110b(j, e0Var));
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod.AbstractC4573a
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7016a(MediaPeriod yVar) {
        this.f15607c.mo7016a((MediaPeriod) this);
    }

    /* renamed from: a */
    public boolean m7113a() {
        return this.f15609e != -9223372036854775807L;
    }

    /* renamed from: a */
    public static boolean m7112a(long j, AbstractC4604f[] fVarArr) {
        if (j != 0) {
            for (AbstractC4604f fVar : fVarArr) {
                if (!(fVar == null || MimeTypes.m6164j(fVar.mo6640f().f3250h))) {
                    return true;
                }
            }
        }
        return false;
    }
}
