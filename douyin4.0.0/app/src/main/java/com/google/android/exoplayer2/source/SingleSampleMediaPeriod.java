package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.ab */
/* loaded from: classes.dex */
public final class SingleSampleMediaPeriod implements MediaPeriod, Loader.AbstractC2836a<C2640b> {

    /* renamed from: i */
    private static final int f17873i = 1024;

    /* renamed from: b */
    final Format f17875b;

    /* renamed from: c */
    final boolean f17876c;

    /* renamed from: d */
    boolean f17877d;

    /* renamed from: e */
    boolean f17878e;

    /* renamed from: f */
    boolean f17879f;

    /* renamed from: g */
    byte[] f17880g;

    /* renamed from: h */
    int f17881h;

    /* renamed from: j */
    private final DataSpec f17882j;

    /* renamed from: k */
    private final DataSource.AbstractC2848a f17883k;

    /* renamed from: l */
    private final int f17884l;

    /* renamed from: m */
    private final MediaSourceEventListener.C2745a f17885m;

    /* renamed from: n */
    private final TrackGroupArray f17886n;

    /* renamed from: p */
    private final long f17888p;

    /* renamed from: q */
    private int f17889q;

    /* renamed from: o */
    private final ArrayList<C2639a> f17887o = new ArrayList<>();

    /* renamed from: a */
    final Loader f17874a = new Loader("Loader:SingleSampleMediaPeriod");

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24012a(long j, SeekParameters aaVar) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo23931a(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24011a(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: i_ */
    public void mo24003i_() throws IOException {
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.AbstractC2848a aVar, Format format, long j, int i, MediaSourceEventListener.C2745a aVar2, boolean z) {
        this.f17882j = dataSpec;
        this.f17883k = aVar;
        this.f17875b = format;
        this.f17888p = j;
        this.f17884l = i;
        this.f17885m = aVar2;
        this.f17876c = z;
        this.f17886n = new TrackGroupArray(new TrackGroup(format));
        aVar2.m24036a();
    }

    /* renamed from: f */
    public void m24741f() {
        this.f17874a.m23224d();
        this.f17885m.m24019b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo24010a(MediaPeriod.AbstractC2728a aVar, long j) {
        aVar.mo24009a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo24007b() {
        return this.f17886n;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo24008a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null && (fVarArr[i] == null || !zArr[i])) {
                this.f17887o.remove(xVarArr[i]);
                xVarArr[i] = null;
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                C2639a aVar = new C2639a();
                this.f17887o.add(aVar);
                xVarArr[i] = aVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        if (this.f17878e || this.f17874a.m23227b()) {
            return false;
        }
        this.f17885m.m24025a(this.f17882j, 1, -1, this.f17875b, 0, null, 0L, this.f17888p, this.f17874a.m23232a(new C2640b(this.f17882j, this.f17883k.mo23015a()), this, this.f17884l));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo24004c() {
        if (this.f17877d) {
            return C2423C.f15137b;
        }
        this.f17885m.m24014c();
        this.f17877d = true;
        return C2423C.f15137b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo23928e() {
        return (this.f17878e || this.f17874a.m23227b()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo23929d() {
        return this.f17878e ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo24006b(long j) {
        for (int i = 0; i < this.f17887o.size(); i++) {
            this.f17887o.get(i).m24740a();
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23223a(C2640b bVar, long j, long j2) {
        this.f17885m.m24024a(bVar.f17896a, 1, -1, this.f17875b, 0, null, 0L, this.f17888p, j, j2, bVar.f17898c);
        this.f17881h = bVar.f17898c;
        this.f17880g = bVar.f17899d;
        this.f17878e = true;
        this.f17879f = true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo23221a(C2640b bVar, long j, long j2, boolean z) {
        this.f17885m.m24016b(bVar.f17896a, 1, -1, null, 0, null, 0L, this.f17888p, j, j2, bVar.f17898c);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo23222a(C2640b bVar, long j, long j2, IOException iOException) {
        this.f17889q++;
        boolean z = this.f17876c && this.f17889q >= this.f17884l;
        this.f17885m.m24023a(bVar.f17896a, 1, -1, this.f17875b, 0, null, 0L, this.f17888p, j, j2, bVar.f17898c, iOException, z);
        if (!z) {
            return 0;
        }
        this.f17878e = true;
        return 2;
    }

    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.ab$a */
    /* loaded from: classes.dex */
    private final class C2639a implements SampleStream {

        /* renamed from: b */
        private static final int f17890b = 0;

        /* renamed from: c */
        private static final int f17891c = 1;

        /* renamed from: d */
        private static final int f17892d = 2;

        /* renamed from: e */
        private int f17894e;

        /* renamed from: f */
        private boolean f17895f;

        private C2639a() {
        }

        /* renamed from: a */
        public void m24740a() {
            if (this.f17894e == 2) {
                this.f17894e = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo23933b() {
            return SingleSampleMediaPeriod.this.f17878e;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo23932c() throws IOException {
            if (!SingleSampleMediaPeriod.this.f17876c) {
                SingleSampleMediaPeriod.this.f17874a.mo23023a();
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo23935a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            int i = this.f17894e;
            if (i == 2) {
                decoderInputBuffer.m25996b(4);
                return -4;
            } else if (z || i == 0) {
                mVar.f17333a = SingleSampleMediaPeriod.this.f17875b;
                this.f17894e = 1;
                return -5;
            } else if (!SingleSampleMediaPeriod.this.f17878e) {
                return -3;
            } else {
                if (SingleSampleMediaPeriod.this.f17879f) {
                    decoderInputBuffer.f15696f = 0L;
                    decoderInputBuffer.m25996b(1);
                    decoderInputBuffer.m26001e(SingleSampleMediaPeriod.this.f17881h);
                    decoderInputBuffer.f15695e.put(SingleSampleMediaPeriod.this.f17880g, 0, SingleSampleMediaPeriod.this.f17881h);
                    m24739d();
                } else {
                    decoderInputBuffer.m25996b(4);
                }
                this.f17894e = 2;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo23934a_(long j) {
            if (j <= 0 || this.f17894e == 2) {
                return 0;
            }
            this.f17894e = 2;
            m24739d();
            return 1;
        }

        /* renamed from: d */
        private void m24739d() {
            if (!this.f17895f) {
                SingleSampleMediaPeriod.this.f17885m.m24034a(MimeTypes.m22825h(SingleSampleMediaPeriod.this.f17875b.f15213h), SingleSampleMediaPeriod.this.f17875b, 0, (Object) null, 0L);
                this.f17895f = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.ab$b */
    /* loaded from: classes.dex */
    public static final class C2640b implements Loader.AbstractC2838c {

        /* renamed from: a */
        public final DataSpec f17896a;

        /* renamed from: b */
        private final DataSource f17897b;

        /* renamed from: c */
        private int f17898c;

        /* renamed from: d */
        private byte[] f17899d;

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
        /* renamed from: a */
        public void mo23021a() {
        }

        public C2640b(DataSpec dataSpec, DataSource hVar) {
            this.f17896a = dataSpec;
            this.f17897b = hVar;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
        /* renamed from: b */
        public void mo23019b() throws IOException, InterruptedException {
            int i = 0;
            this.f17898c = 0;
            try {
                this.f17897b.mo11334a(this.f17896a);
                while (i != -1) {
                    this.f17898c += i;
                    if (this.f17899d == null) {
                        this.f17899d = new byte[1024];
                    } else if (this.f17898c == this.f17899d.length) {
                        this.f17899d = Arrays.copyOf(this.f17899d, this.f17899d.length * 2);
                    }
                    i = this.f17897b.mo11331a(this.f17899d, this.f17898c, this.f17899d.length - this.f17898c);
                }
            } finally {
                C2855ab.m22959a(this.f17897b);
            }
        }
    }
}
