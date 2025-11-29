package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C2061C;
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
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.ab */
/* loaded from: classes.dex */
public final class SingleSampleMediaPeriod implements MediaPeriod, Loader.AbstractC2474a<C2278b> {

    /* renamed from: i */
    private static final int f15847i = 1024;

    /* renamed from: b */
    final Format f15849b;

    /* renamed from: c */
    final boolean f15850c;

    /* renamed from: d */
    boolean f15851d;

    /* renamed from: e */
    boolean f15852e;

    /* renamed from: f */
    boolean f15853f;

    /* renamed from: g */
    byte[] f15854g;

    /* renamed from: h */
    int f15855h;

    /* renamed from: j */
    private final DataSpec f15856j;

    /* renamed from: k */
    private final DataSource.AbstractC2486a f15857k;

    /* renamed from: l */
    private final int f15858l;

    /* renamed from: m */
    private final MediaSourceEventListener.C2383a f15859m;

    /* renamed from: n */
    private final TrackGroupArray f15860n;

    /* renamed from: p */
    private final long f15862p;

    /* renamed from: q */
    private int f15863q;

    /* renamed from: o */
    private final ArrayList<C2277a> f15861o = new ArrayList<>();

    /* renamed from: a */
    final Loader f15848a = new Loader("Loader:SingleSampleMediaPeriod");

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21427a(long j, SeekParameters aaVar) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public void mo21346a(long j) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21426a(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: j_ */
    public void mo21418j_() throws IOException {
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.AbstractC2486a aVar, Format format, long j, int i, MediaSourceEventListener.C2383a aVar2, boolean z) {
        this.f15856j = dataSpec;
        this.f15857k = aVar;
        this.f15849b = format;
        this.f15862p = j;
        this.f15858l = i;
        this.f15859m = aVar2;
        this.f15850c = z;
        this.f15860n = new TrackGroupArray(new TrackGroup(format));
        aVar2.m21451a();
    }

    /* renamed from: f */
    public void m22156f() {
        this.f15848a.m20639d();
        this.f15859m.m21434b();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo21425a(MediaPeriod.AbstractC2366a aVar, long j) {
        aVar.mo21424a((MediaPeriod) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public TrackGroupArray mo21422b() {
        return this.f15860n;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo21423a(TrackSelection[] fVarArr, boolean[] zArr, SampleStream[] xVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null && (fVarArr[i] == null || !zArr[i])) {
                this.f15861o.remove(xVarArr[i]);
                xVarArr[i] = null;
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                C2277a aVar = new C2277a();
                this.f15861o.add(aVar);
                xVarArr[i] = aVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        if (this.f15852e || this.f15848a.m20642b()) {
            return false;
        }
        this.f15859m.m21440a(this.f15856j, 1, -1, this.f15849b, 0, null, 0L, this.f15862p, this.f15848a.m20647a(new C2278b(this.f15856j, this.f15857k.mo20430a()), this, this.f15858l));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: c */
    public long mo21419c() {
        if (this.f15851d) {
            return C2061C.f13111b;
        }
        this.f15859m.m21429c();
        this.f15851d = true;
        return C2061C.f13111b;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public long mo21343e() {
        return (this.f15852e || this.f15848a.m20642b()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public long mo21344d() {
        return this.f15852e ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: b */
    public long mo21421b(long j) {
        for (int i = 0; i < this.f15861o.size(); i++) {
            this.f15861o.get(i).m22155a();
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20638a(C2278b bVar, long j, long j2) {
        this.f15859m.m21439a(bVar.f15870a, 1, -1, this.f15849b, 0, null, 0L, this.f15862p, j, j2, bVar.f15872c);
        this.f15855h = bVar.f15872c;
        this.f15854g = bVar.f15873d;
        this.f15852e = true;
        this.f15853f = true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo20636a(C2278b bVar, long j, long j2, boolean z) {
        this.f15859m.m21431b(bVar.f15870a, 1, -1, null, 0, null, 0L, this.f15862p, j, j2, bVar.f15872c);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo20637a(C2278b bVar, long j, long j2, IOException iOException) {
        this.f15863q++;
        boolean z = this.f15850c && this.f15863q >= this.f15858l;
        this.f15859m.m21438a(bVar.f15870a, 1, -1, this.f15849b, 0, null, 0L, this.f15862p, j, j2, bVar.f15872c, iOException, z);
        if (!z) {
            return 0;
        }
        this.f15852e = true;
        return 2;
    }

    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.ab$a */
    /* loaded from: classes.dex */
    private final class C2277a implements SampleStream {

        /* renamed from: b */
        private static final int f15864b = 0;

        /* renamed from: c */
        private static final int f15865c = 1;

        /* renamed from: d */
        private static final int f15866d = 2;

        /* renamed from: e */
        private int f15868e;

        /* renamed from: f */
        private boolean f15869f;

        private C2277a() {
        }

        /* renamed from: a */
        public void m22155a() {
            if (this.f15868e == 2) {
                this.f15868e = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo21348b() {
            return SingleSampleMediaPeriod.this.f15852e;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: c */
        public void mo21347c() throws IOException {
            if (!SingleSampleMediaPeriod.this.f15850c) {
                SingleSampleMediaPeriod.this.f15848a.mo20438a();
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo21350a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z) {
            int i = this.f15868e;
            if (i == 2) {
                decoderInputBuffer.m23411b(4);
                return -4;
            } else if (z || i == 0) {
                mVar.f15307a = SingleSampleMediaPeriod.this.f15849b;
                this.f15868e = 1;
                return -5;
            } else if (!SingleSampleMediaPeriod.this.f15852e) {
                return -3;
            } else {
                if (SingleSampleMediaPeriod.this.f15853f) {
                    decoderInputBuffer.f13670f = 0L;
                    decoderInputBuffer.m23411b(1);
                    decoderInputBuffer.m23416e(SingleSampleMediaPeriod.this.f15855h);
                    decoderInputBuffer.f13669e.put(SingleSampleMediaPeriod.this.f15854g, 0, SingleSampleMediaPeriod.this.f15855h);
                    m22154d();
                } else {
                    decoderInputBuffer.m23411b(4);
                }
                this.f15868e = 2;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a_ */
        public int mo21349a_(long j) {
            if (j <= 0 || this.f15868e == 2) {
                return 0;
            }
            this.f15868e = 2;
            m22154d();
            return 1;
        }

        /* renamed from: d */
        private void m22154d() {
            if (!this.f15869f) {
                SingleSampleMediaPeriod.this.f15859m.m21449a(MimeTypes.m20240h(SingleSampleMediaPeriod.this.f15849b.f13187h), SingleSampleMediaPeriod.this.f15849b, 0, (Object) null, 0L);
                this.f15869f = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SingleSampleMediaPeriod.java */
    /* renamed from: com.google.android.exoplayer2.source.ab$b */
    /* loaded from: classes.dex */
    public static final class C2278b implements Loader.AbstractC2476c {

        /* renamed from: a */
        public final DataSpec f15870a;

        /* renamed from: b */
        private final DataSource f15871b;

        /* renamed from: c */
        private int f15872c;

        /* renamed from: d */
        private byte[] f15873d;

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
        /* renamed from: a */
        public void mo20436a() {
        }

        public C2278b(DataSpec dataSpec, DataSource hVar) {
            this.f15870a = dataSpec;
            this.f15871b = hVar;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
        /* renamed from: b */
        public void mo20434b() throws IOException, InterruptedException {
            int i = 0;
            this.f15872c = 0;
            try {
                this.f15871b.mo9037a(this.f15870a);
                while (i != -1) {
                    this.f15872c += i;
                    if (this.f15873d == null) {
                        this.f15873d = new byte[1024];
                    } else if (this.f15872c == this.f15873d.length) {
                        this.f15873d = Arrays.copyOf(this.f15873d, this.f15873d.length * 2);
                    }
                    i = this.f15871b.mo9034a(this.f15873d, this.f15872c, this.f15873d.length - this.f15872c);
                }
            } finally {
                C2493ab.m20374a(this.f15871b);
            }
        }
    }
}
