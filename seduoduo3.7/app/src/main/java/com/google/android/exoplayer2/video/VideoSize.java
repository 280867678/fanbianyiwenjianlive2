package com.google.android.exoplayer2.video;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.tencent.smtt.sdk.TbsListener;
import p013c.p017b.p018a.p019a.p057q.C1026l;

/* loaded from: classes.dex */
public final class VideoSize implements Bundleable {

    /* renamed from: a */
    public static final VideoSize f19763a = new VideoSize(0, 0);

    /* renamed from: b */
    public static final Bundleable.Creator<VideoSize> f19764b = C1026l.f6974a;

    /* renamed from: c */
    public final int f19765c;

    /* renamed from: d */
    public final int f19766d;

    /* renamed from: e */
    public final int f19767e;

    /* renamed from: f */
    public final float f19768f;

    public VideoSize(@IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        this(i, i2, 0, 1.0f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.f19765c == videoSize.f19765c && this.f19766d == videoSize.f19766d && this.f19767e == videoSize.f19767e && this.f19768f == videoSize.f19768f;
    }

    public int hashCode() {
        return ((((((TbsListener.ErrorCode.INCR_UPDATE_FAIL + this.f19765c) * 31) + this.f19766d) * 31) + this.f19767e) * 31) + Float.floatToRawIntBits(this.f19768f);
    }

    public VideoSize(@IntRange(from = 0) int i, @IntRange(from = 0) int i2, @IntRange(from = 0, to = 359) int i3, @FloatRange(from = 0.0d, fromInclusive = false) float f) {
        this.f19765c = i;
        this.f19766d = i2;
        this.f19767e = i3;
        this.f19768f = f;
    }
}
