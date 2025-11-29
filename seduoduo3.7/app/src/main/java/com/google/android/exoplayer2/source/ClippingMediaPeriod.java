package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {

    /* renamed from: a */
    public final MediaPeriod f16507a;
    @Nullable

    /* renamed from: b */
    public MediaPeriod.Callback f16508b;

    /* renamed from: c */
    public ClippingSampleStream[] f16509c = new ClippingSampleStream[0];

    /* renamed from: d */
    public long f16510d;

    /* renamed from: e */
    public long f16511e;

    /* renamed from: f */
    public long f16512f;

    /* loaded from: classes.dex */
    private final class ClippingSampleStream implements SampleStream {

        /* renamed from: a */
        public final SampleStream f16513a;

        /* renamed from: b */
        public boolean f16514b;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.f16513a = sampleStream;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public void mo27158a() throws IOException {
            this.f16513a.mo27158a();
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: b */
        public boolean mo27156b() {
            return !ClippingMediaPeriod.this.m28267a() && this.f16513a.mo27156b();
        }

        /* renamed from: c */
        public void m28262c() {
            this.f16514b = false;
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: d */
        public int mo27155d(long j) {
            if (ClippingMediaPeriod.this.m28267a()) {
                return -3;
            }
            return this.f16513a.mo27155d(j);
        }

        @Override // com.google.android.exoplayer2.source.SampleStream
        /* renamed from: a */
        public int mo27157a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (ClippingMediaPeriod.this.m28267a()) {
                return -3;
            }
            if (this.f16514b) {
                decoderInputBuffer.m29594e(4);
                return -4;
            }
            int a = this.f16513a.mo27157a(formatHolder, decoderInputBuffer, i);
            if (a == -5) {
                Format format = formatHolder.f13978b;
                Assertions.m25717a(format);
                Format format2 = format;
                if (!(format2.f13916B == 0 && format2.f13917C == 0)) {
                    int i2 = 0;
                    int i3 = ClippingMediaPeriod.this.f16511e != 0 ? 0 : format2.f13916B;
                    if (ClippingMediaPeriod.this.f16512f == Long.MIN_VALUE) {
                        i2 = format2.f13917C;
                    }
                    formatHolder.f13978b = format2.m30541a().m30512d(i3).m30509e(i2).m30531a();
                }
                return -5;
            }
            long j = ClippingMediaPeriod.this.f16512f;
            if (j == Long.MIN_VALUE || ((a != -4 || decoderInputBuffer.f14853e < j) && (a != -3 || ClippingMediaPeriod.this.mo27017g() != Long.MIN_VALUE || decoderInputBuffer.f14852d))) {
                return a;
            }
            decoderInputBuffer.mo26949c();
            decoderInputBuffer.m29594e(4);
            this.f16514b = true;
            return -4;
        }
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z, long j, long j2) {
        this.f16507a = mediaPeriod;
        this.f16510d = z ? j : -9223372036854775807L;
        this.f16511e = j;
        this.f16512f = j2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        return this.f16507a.mo27023b(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public void mo27021c(long j) {
        this.f16507a.mo27021c(j);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: d */
    public long mo27020d() {
        if (m28267a()) {
            long j = this.f16510d;
            this.f16510d = -9223372036854775807L;
            long d = mo27020d();
            return d != -9223372036854775807L ? d : j;
        }
        long d2 = this.f16507a.mo27020d();
        if (d2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z = true;
        Assertions.m25710b(d2 >= this.f16511e);
        long j2 = this.f16512f;
        if (j2 != Long.MIN_VALUE && d2 > j2) {
            z = false;
        }
        Assertions.m25710b(z);
        return d2;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: e */
    public void mo27019e() throws IOException {
        this.f16507a.mo27019e();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: f */
    public TrackGroupArray mo27018f() {
        return this.f16507a.mo27018f();
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public long mo27017g() {
        long g = this.f16507a.mo27017g();
        if (g != Long.MIN_VALUE) {
            long j = this.f16512f;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        return this.f16507a.isLoading();
    }

    /* renamed from: a */
    public void m28266a(long j, long j2) {
        this.f16511e = j;
        this.f16512f = j2;
    }

    /* renamed from: b */
    public void mo27029a(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.f16508b;
        Assertions.m25717a(callback);
        callback.mo27029a((MediaPeriod.Callback) this);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public long mo27022c() {
        long c = this.f16507a.mo27022c();
        if (c != Long.MIN_VALUE) {
            long j = this.f16512f;
            if (j == Long.MIN_VALUE || c < j) {
                return c;
            }
        }
        return Long.MIN_VALUE;
    }

    /* renamed from: b */
    public final SeekParameters m28264b(long j, SeekParameters seekParameters) {
        long b = Util.m25302b(seekParameters.f14236f, 0L, j - this.f16511e);
        long j2 = seekParameters.f14237g;
        long j3 = this.f16512f;
        long b2 = Util.m25302b(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (b == seekParameters.f14236f && b2 == seekParameters.f14237g) ? seekParameters : new SeekParameters(b, b2);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27030a(MediaPeriod.Callback callback, long j) {
        this.f16508b = callback;
        this.f16507a.mo27030a(this, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r2 > r4) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo27024a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[] r13, boolean[] r14, com.google.android.exoplayer2.source.SampleStream[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r2 = new com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream[r2]
            r0.f16509c = r2
            int r2 = r1.length
            com.google.android.exoplayer2.source.SampleStream[] r9 = new com.google.android.exoplayer2.source.SampleStream[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L25
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r3 = r0.f16509c
            r4 = r1[r2]
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream r4 = (com.google.android.exoplayer2.source.ClippingMediaPeriod.ClippingSampleStream) r4
            r3[r2] = r4
            r4 = r3[r2]
            if (r4 == 0) goto L20
            r3 = r3[r2]
            com.google.android.exoplayer2.source.SampleStream r11 = r3.f16513a
        L20:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L25:
            com.google.android.exoplayer2.source.MediaPeriod r2 = r0.f16507a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.mo27024a(r3, r4, r5, r6, r7)
            boolean r4 = r12.m28267a()
            if (r4 == 0) goto L47
            long r4 = r0.f16511e
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L47
            r6 = r13
            boolean r4 = m28265a(r4, r13)
            if (r4 == 0) goto L47
            r4 = r2
            goto L4c
        L47:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L4c:
            r0.f16510d = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L67
            long r4 = r0.f16511e
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L65
            long r4 = r0.f16512f
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L67
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L65
            goto L67
        L65:
            r4 = 0
            goto L68
        L67:
            r4 = 1
        L68:
            com.google.android.exoplayer2.util.Assertions.m25710b(r4)
        L6b:
            int r4 = r1.length
            if (r10 >= r4) goto L99
            r4 = r9[r10]
            if (r4 != 0) goto L77
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r4 = r0.f16509c
            r4[r10] = r11
            goto L90
        L77:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r4 = r0.f16509c
            r5 = r4[r10]
            if (r5 == 0) goto L85
            r4 = r4[r10]
            com.google.android.exoplayer2.source.SampleStream r4 = r4.f16513a
            r5 = r9[r10]
            if (r4 == r5) goto L90
        L85:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r4 = r0.f16509c
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream r5 = new com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L90:
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r4 = r0.f16509c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L6b
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo27024a(com.google.android.exoplayer2.trackselection.ExoTrackSelection[], boolean[], com.google.android.exoplayer2.source.SampleStream[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public void mo27031a(long j, boolean z) {
        this.f16507a.mo27031a(j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L17;
     */
    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo27033a(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f16510d = r0
            com.google.android.exoplayer2.source.ClippingMediaPeriod$ClippingSampleStream[] r0 = r6.f16509c
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.m28262c()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r6.f16507a
            long r0 = r0.mo27033a(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.f16511e
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f16512f
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.android.exoplayer2.util.Assertions.m25710b(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaPeriod.mo27033a(long):long");
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    /* renamed from: a */
    public long mo27032a(long j, SeekParameters seekParameters) {
        long j2 = this.f16511e;
        if (j == j2) {
            return j2;
        }
        return this.f16507a.mo27032a(j, m28264b(j, seekParameters));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* renamed from: a */
    public void mo28136a(MediaPeriod mediaPeriod) {
        MediaPeriod.Callback callback = this.f16508b;
        Assertions.m25717a(callback);
        callback.mo28136a((MediaPeriod) this);
    }

    /* renamed from: a */
    public boolean m28267a() {
        return this.f16510d != -9223372036854775807L;
    }

    /* renamed from: a */
    public static boolean m28265a(long j, ExoTrackSelection[] exoTrackSelectionArr) {
        if (j != 0) {
            for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
                if (exoTrackSelection != null) {
                    Format h = exoTrackSelection.mo26533h();
                    if (!MimeTypes.m25580a(h.f13932l, h.f13929i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
