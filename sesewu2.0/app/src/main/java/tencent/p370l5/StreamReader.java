package tencent.p370l5;

import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.i */
/* loaded from: classes.dex */
public abstract class StreamReader {

    /* renamed from: b */
    public TrackOutput f13114b;

    /* renamed from: c */
    public ExtractorOutput f13115c;

    /* renamed from: d */
    public OggSeeker f13116d;

    /* renamed from: e */
    public long f13117e;

    /* renamed from: f */
    public long f13118f;

    /* renamed from: g */
    public long f13119g;

    /* renamed from: h */
    public int f13120h;

    /* renamed from: i */
    public int f13121i;

    /* renamed from: k */
    public long f13123k;

    /* renamed from: l */
    public boolean f13124l;

    /* renamed from: m */
    public boolean f13125m;

    /* renamed from: a */
    public final OggPacket f13113a = new OggPacket();

    /* renamed from: j */
    public C3038b f13122j = new C3038b();

    /* compiled from: StreamReader.java */
    /* renamed from: tencent.l5.i$b */
    /* loaded from: classes.dex */
    public static class C3038b {

        /* renamed from: a */
        public Format f13126a;

        /* renamed from: b */
        public OggSeeker f13127b;
    }

    /* compiled from: StreamReader.java */
    /* renamed from: tencent.l5.i$c */
    /* loaded from: classes.dex */
    public static final class C3039c implements OggSeeker {
        public C3039c(C3037a aVar) {
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: a */
        public SeekMap mo7240a() {
            return new SeekMap.C1491b(-9223372036854775807L, 0L);
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: b */
        public long mo7239b(ExtractorInput hVar) {
            return -1L;
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: c */
        public void mo7238c(long j) {
        }
    }

    /* renamed from: a */
    public long m7241a(long j) {
        return (this.f13121i * j) / 1000000;
    }

    /* renamed from: b */
    public void mo7237b(long j) {
        this.f13119g = j;
    }

    /* renamed from: c */
    public abstract long mo7236c(ParsableByteArray b0Var);

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: d */
    public abstract boolean mo7235d(ParsableByteArray b0Var, long j, C3038b bVar);

    /* renamed from: e */
    public void mo7234e(boolean z) {
        if (z) {
            this.f13122j = new C3038b();
            this.f13118f = 0L;
            this.f13120h = 0;
        } else {
            this.f13120h = 1;
        }
        this.f13117e = -1L;
        this.f13119g = 0L;
    }
}
