package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Track {

    /* renamed from: a */
    public final int f15523a;

    /* renamed from: b */
    public final int f15524b;

    /* renamed from: c */
    public final long f15525c;

    /* renamed from: d */
    public final long f15526d;

    /* renamed from: e */
    public final long f15527e;

    /* renamed from: f */
    public final Format f15528f;

    /* renamed from: g */
    public final int f15529g;
    @Nullable

    /* renamed from: h */
    public final long[] f15530h;
    @Nullable

    /* renamed from: i */
    public final long[] f15531i;

    /* renamed from: j */
    public final int f15532j;
    @Nullable

    /* renamed from: k */
    public final TrackEncryptionBox[] f15533k;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Transformation {
    }

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable TrackEncryptionBox[] trackEncryptionBoxArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f15523a = i;
        this.f15524b = i2;
        this.f15525c = j;
        this.f15526d = j2;
        this.f15527e = j3;
        this.f15528f = format;
        this.f15529g = i3;
        this.f15533k = trackEncryptionBoxArr;
        this.f15532j = i4;
        this.f15530h = jArr;
        this.f15531i = jArr2;
    }

    @Nullable
    /* renamed from: a */
    public TrackEncryptionBox m28982a(int i) {
        TrackEncryptionBox[] trackEncryptionBoxArr = this.f15533k;
        if (trackEncryptionBoxArr == null) {
            return null;
        }
        return trackEncryptionBoxArr[i];
    }
}
