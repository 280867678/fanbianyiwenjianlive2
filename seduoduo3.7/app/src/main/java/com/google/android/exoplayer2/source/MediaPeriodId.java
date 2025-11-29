package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class MediaPeriodId {

    /* renamed from: a */
    public final Object f16640a;

    /* renamed from: b */
    public final int f16641b;

    /* renamed from: c */
    public final int f16642c;

    /* renamed from: d */
    public final long f16643d;

    /* renamed from: e */
    public final int f16644e;

    public MediaPeriodId(Object obj) {
        this(obj, -1L);
    }

    /* renamed from: a */
    public MediaPeriodId mo28166a(Object obj) {
        return this.f16640a.equals(obj) ? this : new MediaPeriodId(obj, this.f16641b, this.f16642c, this.f16643d, this.f16644e);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPeriodId)) {
            return false;
        }
        MediaPeriodId mediaPeriodId = (MediaPeriodId) obj;
        return this.f16640a.equals(mediaPeriodId.f16640a) && this.f16641b == mediaPeriodId.f16641b && this.f16642c == mediaPeriodId.f16642c && this.f16643d == mediaPeriodId.f16643d && this.f16644e == mediaPeriodId.f16644e;
    }

    public int hashCode() {
        return ((((((((527 + this.f16640a.hashCode()) * 31) + this.f16641b) * 31) + this.f16642c) * 31) + ((int) this.f16643d)) * 31) + this.f16644e;
    }

    public MediaPeriodId(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public MediaPeriodId(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    /* renamed from: a */
    public boolean m28177a() {
        return this.f16641b != -1;
    }

    public MediaPeriodId(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    public MediaPeriodId(MediaPeriodId mediaPeriodId) {
        this.f16640a = mediaPeriodId.f16640a;
        this.f16641b = mediaPeriodId.f16641b;
        this.f16642c = mediaPeriodId.f16642c;
        this.f16643d = mediaPeriodId.f16643d;
        this.f16644e = mediaPeriodId.f16644e;
    }

    public MediaPeriodId(Object obj, int i, int i2, long j, int i3) {
        this.f16640a = obj;
        this.f16641b = i;
        this.f16642c = i2;
        this.f16643d = j;
        this.f16644e = i3;
    }
}
