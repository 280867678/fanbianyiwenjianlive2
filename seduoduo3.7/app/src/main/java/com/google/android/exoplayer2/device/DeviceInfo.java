package com.google.android.exoplayer2.device;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p013c.p017b.p018a.p019a.p022c.C0851a;

/* loaded from: classes.dex */
public final class DeviceInfo implements Bundleable {

    /* renamed from: a */
    public static final DeviceInfo f14881a = new DeviceInfo(0, 0, 0);

    /* renamed from: b */
    public static final Bundleable.Creator<DeviceInfo> f14882b = C0851a.f6725a;

    /* renamed from: c */
    public final int f14883c;

    /* renamed from: d */
    public final int f14884d;

    /* renamed from: e */
    public final int f14885e;

    @Target({ElementType.TYPE_PARAMETER, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaybackType {
    }

    public DeviceInfo(int i, int i2, int i3) {
        this.f14883c = i;
        this.f14884d = i2;
        this.f14885e = i3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        return this.f14883c == deviceInfo.f14883c && this.f14884d == deviceInfo.f14884d && this.f14885e == deviceInfo.f14885e;
    }

    public int hashCode() {
        return ((((527 + this.f14883c) * 31) + this.f14884d) * 31) + this.f14885e;
    }
}
