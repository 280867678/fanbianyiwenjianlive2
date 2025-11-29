package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;
import p013c.p017b.p018a.p019a.p021b.C0838a;

/* loaded from: classes.dex */
public final class AudioAttributes implements Bundleable {

    /* renamed from: a */
    public static final AudioAttributes f14541a = new Builder().m29888a();

    /* renamed from: b */
    public static final Bundleable.Creator<AudioAttributes> f14542b = C0838a.f6696a;

    /* renamed from: c */
    public final int f14543c;

    /* renamed from: d */
    public final int f14544d;

    /* renamed from: e */
    public final int f14545e;

    /* renamed from: f */
    public final int f14546f;
    @Nullable

    /* renamed from: g */
    public android.media.AudioAttributes f14547g;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public int f14548a = 0;

        /* renamed from: b */
        public int f14549b = 0;

        /* renamed from: c */
        public int f14550c = 1;

        /* renamed from: d */
        public int f14551d = 1;

        /* renamed from: a */
        public AudioAttributes m29888a() {
            return new AudioAttributes(this.f14548a, this.f14549b, this.f14550c, this.f14551d);
        }
    }

    /* renamed from: a */
    public android.media.AudioAttributes m29889a() {
        if (this.f14547g == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f14543c).setFlags(this.f14544d).setUsage(this.f14545e);
            if (Util.f19577a >= 29) {
                usage.setAllowedCapturePolicy(this.f14546f);
            }
            this.f14547g = usage.build();
        }
        return this.f14547g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.f14543c == audioAttributes.f14543c && this.f14544d == audioAttributes.f14544d && this.f14545e == audioAttributes.f14545e && this.f14546f == audioAttributes.f14546f;
    }

    public int hashCode() {
        return ((((((527 + this.f14543c) * 31) + this.f14544d) * 31) + this.f14545e) * 31) + this.f14546f;
    }

    public AudioAttributes(int i, int i2, int i3, int i4) {
        this.f14543c = i;
        this.f14544d = i2;
        this.f14545e = i3;
        this.f14546f = i4;
    }
}
