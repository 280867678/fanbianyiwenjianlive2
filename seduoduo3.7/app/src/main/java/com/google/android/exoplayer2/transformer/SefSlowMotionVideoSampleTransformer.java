package com.google.android.exoplayer2.transformer;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class SefSlowMotionVideoSampleTransformer implements SampleTransformer {

    /* renamed from: a */
    public static final int f18607a = NalUnitUtil.f19495a.length;

    /* renamed from: b */
    public final byte[] f18608b = new byte[f18607a];
    @Nullable

    /* renamed from: c */
    public final SlowMotionData f18609c;

    /* renamed from: d */
    public final Iterator<SlowMotionData.Segment> f18610d;

    /* renamed from: e */
    public final float f18611e;

    /* renamed from: f */
    public final int f18612f;

    /* renamed from: g */
    public final int f18613g;
    @Nullable

    /* renamed from: h */
    public SegmentInfo f18614h;
    @Nullable

    /* renamed from: i */
    public SegmentInfo f18615i;

    /* renamed from: j */
    public long f18616j;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MetadataInfo {

        /* renamed from: a */
        public float f18617a = -3.4028235E38f;

        /* renamed from: b */
        public int f18618b = -1;

        /* renamed from: c */
        public int f18619c = -1;
        @Nullable

        /* renamed from: d */
        public SlowMotionData f18620d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SegmentInfo {

        /* renamed from: a */
        public final long f18621a;

        /* renamed from: b */
        public final long f18622b;

        /* renamed from: c */
        public final int f18623c;

        /* renamed from: d */
        public final int f18624d;

        public SegmentInfo(SlowMotionData.Segment segment, int i, int i2) {
            this.f18621a = C2980C.m30775a(segment.f16298b);
            this.f18622b = C2980C.m30775a(segment.f16299c);
            this.f18623c = segment.f16300d;
            this.f18624d = m26456a(this.f18623c, i, i2);
        }

        /* renamed from: a */
        public static int m26456a(int i, int i2, int i3) {
            int i4 = i3;
            int i5 = i;
            while (true) {
                if (i5 <= 0) {
                    break;
                }
                boolean z = true;
                if ((i5 & 1) == 1) {
                    if ((i5 >> 1) != 0) {
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder(34);
                    sb.append("Invalid speed divisor: ");
                    sb.append(i);
                    Assertions.m25709b(z, sb.toString());
                } else {
                    i4++;
                    i5 >>= 1;
                }
            }
            return Math.min(i4, i2);
        }
    }

    public SefSlowMotionVideoSampleTransformer(Format format) {
        MetadataInfo a = m26460a(format.f13930j);
        this.f18609c = a.f18620d;
        SlowMotionData slowMotionData = this.f18609c;
        this.f18610d = (slowMotionData != null ? slowMotionData.f16296a : ImmutableList.m18412o()).iterator();
        this.f18611e = a.f18617a;
        this.f18612f = a.f18618b;
        this.f18613g = a.f18619c;
        this.f18615i = this.f18610d.hasNext() ? new SegmentInfo(this.f18610d.next(), this.f18612f, this.f18613g) : null;
        if (this.f18609c != null) {
            boolean equals = "video/avc".equals(format.f13932l);
            String valueOf = String.valueOf(format.f13932l);
            Assertions.m25713a(equals, valueOf.length() != 0 ? "Unsupported MIME type for SEF slow motion video track: ".concat(valueOf) : new String("Unsupported MIME type for SEF slow motion video track: "));
        }
    }

    @Override // com.google.android.exoplayer2.transformer.SampleTransformer
    /* renamed from: a */
    public void mo26461a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f18609c != null) {
            ByteBuffer byteBuffer = decoderInputBuffer.f14851c;
            Util.m25335a(byteBuffer);
            ByteBuffer byteBuffer2 = byteBuffer;
            byteBuffer2.position(byteBuffer2.position() + f18607a);
            boolean z = false;
            byteBuffer2.get(this.f18608b, 0, 4);
            byte[] bArr = this.f18608b;
            int i = bArr[0] & 31;
            boolean z2 = ((bArr[1] & 255) >> 7) == 1;
            if (i == 14 && z2) {
                z = true;
            }
            Assertions.m25709b(z, "Missing SVC extension prefix NAL unit.");
            if (m26463a((this.f18608b[3] & 255) >> 5, decoderInputBuffer.f14853e)) {
                decoderInputBuffer.f14853e = m26462a(decoderInputBuffer.f14853e);
                m26459a(byteBuffer2);
                return;
            }
            decoderInputBuffer.f14851c = null;
        }
    }

    /* renamed from: b */
    public final void m26458b() {
        long j = this.f18616j;
        SegmentInfo segmentInfo = this.f18614h;
        this.f18616j = j + ((segmentInfo.f18622b - segmentInfo.f18621a) * (segmentInfo.f18623c - 1));
        this.f18614h = null;
    }

    /* renamed from: b */
    public final boolean m26457b(int i, long j) {
        int i2;
        SegmentInfo segmentInfo = this.f18615i;
        if (segmentInfo != null && i < (i2 = segmentInfo.f18624d)) {
            long j2 = ((segmentInfo.f18621a - j) * 30) / 1000000;
            float f = (-(1 << (this.f18612f - i2))) + 0.45f;
            for (int i3 = 1; i3 < this.f18615i.f18624d && ((float) j2) < (1 << (this.f18612f - i3)) + f; i3++) {
                if (i <= i3) {
                    return true;
                }
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m26463a(int i, long j) {
        while (true) {
            SegmentInfo segmentInfo = this.f18615i;
            if (segmentInfo == null || j < segmentInfo.f18622b) {
                break;
            }
            m26464a();
        }
        SegmentInfo segmentInfo2 = this.f18615i;
        if (segmentInfo2 == null || j < segmentInfo2.f18621a) {
            SegmentInfo segmentInfo3 = this.f18614h;
            if (segmentInfo3 != null && j >= segmentInfo3.f18622b) {
                m26458b();
            }
        } else {
            m26464a();
        }
        SegmentInfo segmentInfo4 = this.f18614h;
        return i <= (segmentInfo4 != null ? segmentInfo4.f18624d : this.f18613g) || m26457b(i, j);
    }

    /* renamed from: a */
    public final void m26464a() {
        if (this.f18614h != null) {
            m26458b();
        }
        this.f18614h = this.f18615i;
        this.f18615i = this.f18610d.hasNext() ? new SegmentInfo(this.f18610d.next(), this.f18612f, this.f18613g) : null;
    }

    @VisibleForTesting
    /* renamed from: a */
    public long m26462a(long j) {
        long j2 = this.f18616j + j;
        SegmentInfo segmentInfo = this.f18614h;
        if (segmentInfo != null) {
            j2 += (j - segmentInfo.f18621a) * (segmentInfo.f18623c - 1);
        }
        return Math.round(((float) (j2 * 30)) / this.f18611e);
    }

    /* renamed from: a */
    public final void m26459a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        while (true) {
            int remaining = byteBuffer.remaining();
            int i = f18607a;
            if (remaining >= i) {
                byteBuffer.get(this.f18608b, 0, i);
                if (Arrays.equals(this.f18608b, NalUnitUtil.f19495a)) {
                    byteBuffer.position(position);
                    return;
                } else {
                    position++;
                    byteBuffer.position(position);
                }
            } else {
                throw new IllegalStateException("Could not find NAL unit start code.");
            }
        }
    }

    /* renamed from: a */
    public static MetadataInfo m26460a(@Nullable Metadata metadata) {
        MetadataInfo metadataInfo = new MetadataInfo();
        if (metadata == null) {
            return metadataInfo;
        }
        boolean z = false;
        for (int i = 0; i < metadata.m28504a(); i++) {
            Metadata.Entry a = metadata.m28503a(i);
            if (a instanceof SmtaMetadataEntry) {
                SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) a;
                metadataInfo.f18617a = smtaMetadataEntry.f16301a;
                metadataInfo.f18618b = smtaMetadataEntry.f16302b - 1;
            } else if (a instanceof SlowMotionData) {
                metadataInfo.f18620d = (SlowMotionData) a;
            }
        }
        if (metadataInfo.f18620d == null) {
            return metadataInfo;
        }
        Assertions.m25709b(metadataInfo.f18618b != -1, "SVC temporal layer count not found.");
        Assertions.m25709b(metadataInfo.f18617a != -3.4028235E38f, "Capture frame rate not found.");
        float f = metadataInfo.f18617a;
        boolean z2 = f % 1.0f == 0.0f && f % 30.0f == 0.0f;
        float f2 = metadataInfo.f18617a;
        StringBuilder sb = new StringBuilder(43);
        sb.append("Invalid capture frame rate: ");
        sb.append(f2);
        Assertions.m25709b(z2, sb.toString());
        int i2 = ((int) metadataInfo.f18617a) / 30;
        int i3 = metadataInfo.f18618b;
        while (true) {
            if (i3 < 0) {
                break;
            } else if ((i2 & 1) == 1) {
                if ((i2 >> 1) == 0) {
                    z = true;
                }
                float f3 = metadataInfo.f18617a;
                StringBuilder sb2 = new StringBuilder(84);
                sb2.append("Could not compute normal speed max SVC layer for capture frame rate  ");
                sb2.append(f3);
                Assertions.m25709b(z, sb2.toString());
                metadataInfo.f18619c = i3;
            } else {
                i2 >>= 1;
                i3--;
            }
        }
        return metadataInfo;
    }
}
