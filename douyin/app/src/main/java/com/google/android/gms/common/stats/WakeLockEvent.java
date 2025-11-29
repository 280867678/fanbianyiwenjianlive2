package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.List;

@SafeParcelable.Class(creator = "WakeLockEventCreator")
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new e();
    @SafeParcelable.Field(getter = "getBeginPowerPercentage", id = 15)
    private final float A0;
    @SafeParcelable.Field(getter = "getTimeout", id = 16)
    private final long B0;
    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", id = 18)
    private final boolean C0;
    private long D0;
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(getter = "getTimeMillis", id = 2)
    private final long p0;
    @SafeParcelable.Field(getter = "getEventType", id = 11)
    private int q0;
    @SafeParcelable.Field(getter = "getWakeLockName", id = 4)
    private final String r0;
    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", id = 10)
    private final String s0;
    @SafeParcelable.Field(getter = "getCodePackage", id = 17)
    private final String t0;
    @SafeParcelable.Field(getter = "getWakeLockType", id = 5)
    private final int u0;
    @SafeParcelable.Field(getter = "getCallingPackages", id = 6)
    private final List<String> v0;
    @SafeParcelable.Field(getter = "getEventKey", id = 12)
    private final String w0;
    @SafeParcelable.Field(getter = "getElapsedRealtime", id = 8)
    private final long x0;
    @SafeParcelable.Field(getter = "getDeviceState", id = 14)
    private int y0;
    @SafeParcelable.Field(getter = "getHostPackage", id = 13)
    private final String z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) long j, @SafeParcelable.Param(id = 11) int i2, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) int i3, @SafeParcelable.Param(id = 6) List<String> list, @SafeParcelable.Param(id = 12) String str2, @SafeParcelable.Param(id = 8) long j2, @SafeParcelable.Param(id = 14) int i4, @SafeParcelable.Param(id = 10) String str3, @SafeParcelable.Param(id = 13) String str4, @SafeParcelable.Param(id = 15) float f, @SafeParcelable.Param(id = 16) long j3, @SafeParcelable.Param(id = 17) String str5, @SafeParcelable.Param(id = 18) boolean z) {
        this.o0 = i;
        this.p0 = j;
        this.q0 = i2;
        this.r0 = str;
        this.s0 = str3;
        this.t0 = str5;
        this.u0 = i3;
        this.D0 = -1L;
        this.v0 = list;
        this.w0 = str2;
        this.x0 = j2;
        this.y0 = i4;
        this.z0 = str4;
        this.A0 = f;
        this.B0 = j3;
        this.C0 = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int X() {
        return this.q0;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long Y() {
        return this.p0;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long Z() {
        return this.D0;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String a0() {
        String str = this.r0;
        int i = this.u0;
        List<String> list = this.v0;
        String str2 = "";
        String join = list == null ? str2 : TextUtils.join(",", list);
        int i2 = this.y0;
        String str3 = this.s0;
        if (str3 == null) {
            str3 = str2;
        }
        String str4 = this.z0;
        if (str4 == null) {
            str4 = str2;
        }
        float f = this.A0;
        String str5 = this.t0;
        if (str5 != null) {
            str2 = str5;
        }
        boolean z = this.C0;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(join).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str2).length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, Y());
        a.a(parcel, 4, this.r0, false);
        a.a(parcel, 5, this.u0);
        a.i(parcel, 6, this.v0, false);
        a.a(parcel, 8, this.x0);
        a.a(parcel, 10, this.s0, false);
        a.a(parcel, 11, X());
        a.a(parcel, 12, this.w0, false);
        a.a(parcel, 13, this.z0, false);
        a.a(parcel, 14, this.y0);
        a.a(parcel, 15, this.A0);
        a.a(parcel, 16, this.B0);
        a.a(parcel, 17, this.t0, false);
        a.a(parcel, 18, this.C0);
        a.a(parcel, a2);
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5, boolean z) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5, z);
    }
}
