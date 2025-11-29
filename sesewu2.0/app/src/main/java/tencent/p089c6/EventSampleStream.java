package tencent.p089c6;

import tencent.p121d6.EventStream;
import tencent.p587s5.EventMessageEncoder;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.SampleStream;

/* renamed from: tencent.c6.i */
/* loaded from: classes.dex */
public final class EventSampleStream implements SampleStream {

    /* renamed from: a */
    public final Format f6564a;

    /* renamed from: c */
    public long[] f6566c;

    /* renamed from: d */
    public boolean f6567d;

    /* renamed from: e */
    public EventStream f6568e;

    /* renamed from: f */
    public boolean f6569f;

    /* renamed from: g */
    public int f6570g;

    /* renamed from: b */
    public final EventMessageEncoder f6565b = new EventMessageEncoder();

    /* renamed from: h */
    public long f6571h = -9223372036854775807L;

    public EventSampleStream(EventStream eVar, Format y0Var, boolean z) {
        this.f6564a = y0Var;
        this.f6568e = eVar;
        this.f6566c = eVar.f7349b;
        m9505c(eVar, z);
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: a */
    public void mo234a() {
    }

    /* renamed from: b */
    public void m9506b(long j) {
        boolean z = true;
        int b = C6958m0.m627b(this.f6566c, j, true, false);
        this.f6570g = b;
        if (!this.f6567d || b != this.f6566c.length) {
            z = false;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f6571h = j;
    }

    /* renamed from: c */
    public void m9505c(EventStream eVar, boolean z) {
        int i = this.f6570g;
        long j = i == 0 ? -9223372036854775807L : this.f6566c[i - 1];
        this.f6567d = z;
        this.f6568e = eVar;
        long[] jArr = eVar.f7349b;
        this.f6566c = jArr;
        long j2 = this.f6571h;
        if (j2 != -9223372036854775807L) {
            m9506b(j2);
        } else if (j != -9223372036854775807L) {
            this.f6570g = C6958m0.m627b(jArr, j, false, false);
        }
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: g */
    public boolean mo233g() {
        return true;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: i */
    public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
        if ((i & 2) != 0 || !this.f6569f) {
            z0Var.f22260b = this.f6564a;
            this.f6569f = true;
            return -5;
        }
        int i2 = this.f6570g;
        if (i2 != this.f6566c.length) {
            this.f6570g = i2 + 1;
            byte[] a = this.f6565b.m3582a(this.f6568e.f7348a[i2]);
            fVar.m373p(a.length);
            fVar.f26955c.put(a);
            fVar.f26957e = this.f6566c[i2];
            fVar.f26930a = 1;
            return -4;
        } else if (this.f6567d) {
            return -3;
        } else {
            fVar.f26930a = 4;
            return -4;
        }
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: q */
    public int mo231q(long j) {
        int max = Math.max(this.f6570g, C6958m0.m627b(this.f6566c, j, true, false));
        int i = max - this.f6570g;
        this.f6570g = max;
        return i;
    }
}
