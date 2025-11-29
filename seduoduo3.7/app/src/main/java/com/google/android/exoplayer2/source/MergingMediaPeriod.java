package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* loaded from: classes.dex */
public final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* renamed from: a */
    public final MediaPeriod[] f16651a;

    /* renamed from: c */
    public final CompositeSequenceableLoaderFactory f16653c;
    @Nullable

    /* renamed from: e */
    public MediaPeriod.Callback f16655e;
    @Nullable

    /* renamed from: f */
    public TrackGroupArray f16656f;

    /* renamed from: h */
    public SequenceableLoader f16658h;

    /* renamed from: d */
    public final ArrayList<MediaPeriod> f16654d = new ArrayList<>();

    /* renamed from: b */
    public final IdentityHashMap<SampleStream, Integer> f16652b = new IdentityHashMap<>();

    /* renamed from: g */
    public MediaPeriod[] f16657g = new MediaPeriod[0];

    /* loaded from: classes.dex */
    private static final class TimeOffsetMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

        /* renamed from: a */
        public final MediaPeriod f16659a;

        /* renamed from: b */
        public final long f16660b;

        /* renamed from: c */
        public MediaPeriod.Callback f16661c;

        public TimeOffsetMediaPeriod(MediaPeriod mediaPeriod, long j) {
            this.f16659a = mediaPeriod;
            this.f16660b = j;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: b */
        public boolean mo27023b(long j) {
            return this.f16659a.mo27023b(j - this.f16660b);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: c */
        public long mo27022c() {
            long c = this.f16659a.mo27022c();
            if (c == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f16660b + c;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: d */
        public long mo27020d() {
            long d = this.f16659a.mo27020d();
            if (d == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f16660b + d;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: e */
        public void mo27019e() throws IOException {
            this.f16659a.mo27019e();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: f */
        public TrackGroupArray mo27018f() {
            return this.f16659a.mo27018f();
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: g */
        public long mo27017g() {
            long g = this.f16659a.mo27017g();
            if (g == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f16660b + g;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        public boolean isLoading() {
            return this.f16659a.isLoading();
        }

        /* renamed from: b */
        public void mo27029a(MediaPeriod mediaPeriod) {
            MediaPeriod.Callback callback = this.f16661c;
            Assertions.m25717a(callback);
            callback.mo27029a((MediaPeriod.Callback) this);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public void mo27030a(MediaPeriod.Callback callback, long j) {
            this.f16661c = callback;
            this.f16659a.mo27030a(this, j - this.f16660b);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
        /* renamed from: c */
        public void mo27021c(long j) {
            this.f16659a.mo27021c(j - this.f16660b);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
            SampleStream[] sampleStreamArr2 = new SampleStream[sampleStreamArr.length];
            int i = 0;
            while (true) {
                SampleStream sampleStream = null;
                if (i >= sampleStreamArr.length) {
                    break;
                }
                TimeOffsetSampleStream timeOffsetSampleStream = (TimeOffsetSampleStream) sampleStreamArr[i];
                if (timeOffsetSampleStream != null) {
                    sampleStream = timeOffsetSampleStream.m28133c();
                }
                sampleStreamArr2[i] = sampleStream;
                i++;
            }
            long a = this.f16659a.mo27024a(exoTrackSelectionArr, zArr, sampleStreamArr2, zArr2, j - this.f16660b);
            for (int i2 = 0; i2 < sampleStreamArr.length; i2++) {
                SampleStream sampleStream2 = sampleStreamArr2[i2];
                if (sampleStream2 == null) {
                    sampleStreamArr[i2] = null;
                } else if (sampleStreamArr[i2] == null || ((TimeOffsetSampleStream) sampleStreamArr[i2]).m28133c() != sampleStream2) {
                    sampleStreamArr[i2] = new TimeOffsetSampleStream(sampleStream2, this.f16660b);
                }
            }
            return a + this.f16660b;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public void mo27031a(long j, boolean z) {
            this.f16659a.mo27031a(j - this.f16660b, z);
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27033a(long j) {
            return this.f16659a.mo27033a(j - this.f16660b) + this.f16660b;
        }

        @Override // com.google.android.exoplayer2.source.MediaPeriod
        /* renamed from: a */
        public long mo27032a(long j, SeekParameters seekParameters) {
            return this.f16659a.mo27032a(j - this.f16660b, seekParameters) + this.f16660b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
        /* renamed from: a */
        public void mo28136a(MediaPeriod mediaPeriod) {
            MediaPeriod.Callback callback = this.f16661c;
            Assertions.m25717a(callback);
            callback.mo28136a((MediaPeriod) this);
        }
    }

    /* loaded from: classes.dex */
    private static final class TimeOffsetSampleStream implements SampleStream {

        /* renamed from: a */
        public final SampleStream f16662a;

        /* renamed from: b */
        public final long f16663b;

        public TimeOffsetSampleStream(SampleStream sampleStream, long j) {
            this.f16662a = sampleStream;
            this.f16663b = j;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() throws IOException {
            this.f16662a.mo27158a();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return this.f16662a.mo27156b();
        }

        /* renamed from: c */
        public SampleStream m28133c() {
            return this.f16662a;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            return this.f16662a.mo27155d(j - this.f16663b);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            int a = this.f16662a.mo27157a(formatHolder, decoderInputBuffer, i);
            if (a == -4) {
                decoderInputBuffer.f14853e = Math.max(0L, decoderInputBuffer.f14853e + this.f16663b);
            }
            return a;
        }
    }

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, long[] jArr, MediaPeriod... mediaPeriodArr) {
        this.f16653c = compositeSequenceableLoaderFactory;
        this.f16651a = mediaPeriodArr;
        this.f16658h = compositeSequenceableLoaderFactory.mo28216a(new SequenceableLoader[0]);
        for (int i = 0; i < mediaPeriodArr.length; i++) {
            if (jArr[i] != 0) {
                this.f16651a[i] = new TimeOffsetMediaPeriod(mediaPeriodArr[i], jArr[i]);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        if (this.f16654d.isEmpty()) {
            return this.f16658h.mo27023b(j);
        }
        int size = this.f16654d.size();
        for (int i = 0; i < size; i++) {
            this.f16654d.get(i).mo27023b(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        this.f16658h.mo27021c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        MediaPeriod[] mediaPeriodArr;
        MediaPeriod[] mediaPeriodArr2;
        long j = -9223372036854775807L;
        for (MediaPeriod mediaPeriod : this.f16657g) {
            long d = mediaPeriod.mo27020d();
            if (d != -9223372036854775807L) {
                if (j == -9223372036854775807L) {
                    for (MediaPeriod mediaPeriod2 : this.f16657g) {
                        if (mediaPeriod2 == mediaPeriod) {
                            break;
                        } else if (mediaPeriod2.mo27033a(d) != d) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = d;
                } else if (d != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (!(j == -9223372036854775807L || mediaPeriod.mo27033a(j) == j)) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        for (MediaPeriod mediaPeriod : this.f16651a) {
            mediaPeriod.mo27019e();
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        TrackGroupArray trackGroupArray = this.f16656f;
        Assertions.m25717a(trackGroupArray);
        return trackGroupArray;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        return this.f16658h.mo27017g();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f16658h.isLoading();
    }

    /* renamed from: a */
    public MediaPeriod m28138a(int i) {
        MediaPeriod[] mediaPeriodArr = this.f16651a;
        if (mediaPeriodArr[i] instanceof TimeOffsetMediaPeriod) {
            return ((TimeOffsetMediaPeriod) mediaPeriodArr[i]).f16659a;
        }
        return mediaPeriodArr[i];
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        return this.f16658h.mo27022c();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f16655e = callback;
        Collections.addAll(this.f16654d, this.f16651a);
        for (MediaPeriod mediaPeriod : this.f16651a) {
            mediaPeriod.mo27030a(this, j);
        }
    }

    /* renamed from: b */
    public void mo27029a(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.f16655e;
        Assertions.m25717a(callback);
        callback.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27024a(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        int[] iArr = new int[exoTrackSelectionArr.length];
        int[] iArr2 = new int[exoTrackSelectionArr.length];
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            Integer num = sampleStreamArr[i] == null ? null : this.f16652b.get(sampleStreamArr[i]);
            iArr[i] = num == null ? -1 : num.intValue();
            iArr2[i] = -1;
            if (exoTrackSelectionArr[i] != null) {
                TrackGroup e = exoTrackSelectionArr[i].mo26508e();
                int i2 = 0;
                while (true) {
                    MediaPeriod[] mediaPeriodArr = this.f16651a;
                    if (i2 >= mediaPeriodArr.length) {
                        break;
                    } else if (mediaPeriodArr[i2].mo27018f().m27959a(e) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.f16652b.clear();
        SampleStream[] sampleStreamArr2 = new SampleStream[exoTrackSelectionArr.length];
        SampleStream[] sampleStreamArr3 = new SampleStream[exoTrackSelectionArr.length];
        ExoTrackSelection[] exoTrackSelectionArr2 = new ExoTrackSelection[exoTrackSelectionArr.length];
        ArrayList arrayList = new ArrayList(this.f16651a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f16651a.length) {
            for (int i4 = 0; i4 < exoTrackSelectionArr.length; i4++) {
                sampleStreamArr3[i4] = iArr[i4] == i3 ? sampleStreamArr[i4] : null;
                exoTrackSelectionArr2[i4] = iArr2[i4] == i3 ? exoTrackSelectionArr[i4] : null;
            }
            ExoTrackSelection[] exoTrackSelectionArr3 = exoTrackSelectionArr2;
            int i5 = i3;
            exoTrackSelectionArr2 = exoTrackSelectionArr2;
            ArrayList arrayList2 = arrayList;
            long a = this.f16651a[i3].mo27024a(exoTrackSelectionArr3, zArr, sampleStreamArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = a;
            } else if (a != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < exoTrackSelectionArr.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    SampleStream sampleStream = sampleStreamArr3[i6];
                    Assertions.m25717a(sampleStream);
                    sampleStreamArr2[i6] = sampleStreamArr3[i6];
                    this.f16652b.put(sampleStream, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (sampleStreamArr3[i6] != null) {
                        z2 = false;
                    }
                    Assertions.m25710b(z2);
                }
            }
            if (z) {
                arrayList2.add(this.f16651a[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
        }
        System.arraycopy(sampleStreamArr2, 0, sampleStreamArr, 0, sampleStreamArr2.length);
        this.f16657g = (MediaPeriod[]) arrayList.toArray(new MediaPeriod[0]);
        this.f16658h = this.f16653c.mo28216a(this.f16657g);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        for (MediaPeriod mediaPeriod : this.f16657g) {
            mediaPeriod.mo27031a(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27033a(long j) {
        long a = this.f16657g[0].mo27033a(j);
        int i = 1;
        while (true) {
            MediaPeriod[] mediaPeriodArr = this.f16657g;
            if (i >= mediaPeriodArr.length) {
                return a;
            }
            if (mediaPeriodArr[i].mo27033a(a) == a) {
                i++;
            } else {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        MediaPeriod[] mediaPeriodArr = this.f16657g;
        return (mediaPeriodArr.length > 0 ? mediaPeriodArr[0] : this.f16651a[0]).mo27032a(j, seekParameters);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* renamed from: a */
    public void mo28136a(MediaPeriod mediaPeriod) {
        this.f16654d.remove(mediaPeriod);
        if (this.f16654d.isEmpty()) {
            int i = 0;
            for (MediaPeriod mediaPeriod2 : this.f16651a) {
                i += mediaPeriod2.mo27018f().f16881b;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            MediaPeriod[] mediaPeriodArr = this.f16651a;
            int length = mediaPeriodArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                TrackGroupArray f = mediaPeriodArr[i2].mo27018f();
                int i4 = f.f16881b;
                int i5 = i3;
                for (int i6 = 0; i6 < i4; i6++) {
                    i5++;
                    trackGroupArr[i5] = f.m27960a(i6);
                }
                i2++;
                i3 = i5;
            }
            this.f16656f = new TrackGroupArray(trackGroupArr);
            MediaPeriod.Callback callback = this.f16655e;
            Assertions.m25717a(callback);
            callback.mo28136a((MediaPeriod) this);
        }
    }
}
