package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class(creator = "WakeLockEventCreator")
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new C2937e();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19703a;
    @SafeParcelable.Field(getter = "getTimeMillis", m18767id = 2)

    /* renamed from: b */
    private final long f19704b;
    @SafeParcelable.Field(getter = "getEventType", m18767id = 11)

    /* renamed from: c */
    private int f19705c;
    @SafeParcelable.Field(getter = "getWakeLockName", m18767id = 4)

    /* renamed from: d */
    private final String f19706d;
    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", m18767id = 10)

    /* renamed from: e */
    private final String f19707e;
    @SafeParcelable.Field(getter = "getCodePackage", m18767id = 17)

    /* renamed from: f */
    private final String f19708f;
    @SafeParcelable.Field(getter = "getWakeLockType", m18767id = 5)

    /* renamed from: g */
    private final int f19709g;
    @SafeParcelable.Field(getter = "getCallingPackages", m18767id = 6)

    /* renamed from: h */
    private final List<String> f19710h;
    @SafeParcelable.Field(getter = "getEventKey", m18767id = 12)

    /* renamed from: i */
    private final String f19711i;
    @SafeParcelable.Field(getter = "getElapsedRealtime", m18767id = 8)

    /* renamed from: j */
    private final long f19712j;
    @SafeParcelable.Field(getter = "getDeviceState", m18767id = 14)

    /* renamed from: k */
    private int f19713k;
    @SafeParcelable.Field(getter = "getHostPackage", m18767id = 13)

    /* renamed from: l */
    private final String f19714l;
    @SafeParcelable.Field(getter = "getBeginPowerPercentage", m18767id = 15)

    /* renamed from: m */
    private final float f19715m;
    @SafeParcelable.Field(getter = "getTimeout", m18767id = 16)

    /* renamed from: n */
    private final long f19716n;
    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", m18767id = 18)

    /* renamed from: o */
    private final boolean f19717o;

    /* renamed from: p */
    private long f19718p;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) long j, @SafeParcelable.Param(m18766id = 11) int i2, @SafeParcelable.Param(m18766id = 4) String str, @SafeParcelable.Param(m18766id = 5) int i3, @SafeParcelable.Param(m18766id = 6) List<String> list, @SafeParcelable.Param(m18766id = 12) String str2, @SafeParcelable.Param(m18766id = 8) long j2, @SafeParcelable.Param(m18766id = 14) int i4, @SafeParcelable.Param(m18766id = 10) String str3, @SafeParcelable.Param(m18766id = 13) String str4, @SafeParcelable.Param(m18766id = 15) float f, @SafeParcelable.Param(m18766id = 16) long j3, @SafeParcelable.Param(m18766id = 17) String str5, @SafeParcelable.Param(m18766id = 18) boolean z) {
        this.f19703a = i;
        this.f19704b = j;
        this.f19705c = i2;
        this.f19706d = str;
        this.f19707e = str3;
        this.f19708f = str5;
        this.f19709g = i3;
        this.f19718p = -1L;
        this.f19710h = list;
        this.f19711i = str2;
        this.f19712j = j2;
        this.f19713k = i4;
        this.f19714l = str4;
        this.f19715m = f;
        this.f19716n = j3;
        this.f19717o = z;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5, boolean z) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5, z);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: a */
    public final long mo18540a() {
        return this.f19704b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: b */
    public final int mo18539b() {
        return this.f19705c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: c */
    public final long mo18538c() {
        return this.f19718p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19703a);
        C2890a.m18757a(parcel, 2, mo18540a());
        C2890a.m18743a(parcel, 4, this.f19706d, false);
        C2890a.m18758a(parcel, 5, this.f19709g);
        C2890a.m18710f(parcel, 6, this.f19710h, false);
        C2890a.m18757a(parcel, 8, this.f19712j);
        C2890a.m18743a(parcel, 10, this.f19707e, false);
        C2890a.m18758a(parcel, 11, mo18539b());
        C2890a.m18743a(parcel, 12, this.f19711i, false);
        C2890a.m18743a(parcel, 13, this.f19714l, false);
        C2890a.m18758a(parcel, 14, this.f19713k);
        C2890a.m18759a(parcel, 15, this.f19715m);
        C2890a.m18757a(parcel, 16, this.f19716n);
        C2890a.m18743a(parcel, 17, this.f19708f, false);
        C2890a.m18738a(parcel, 18, this.f19717o);
        C2890a.m18763a(parcel, a);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: d */
    public final String mo18537d() {
        String str = this.f19706d;
        int i = this.f19709g;
        List<String> list = this.f19710h;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i2 = this.f19713k;
        String str2 = this.f19707e;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f19714l;
        if (str3 == null) {
            str3 = "";
        }
        float f = this.f19715m;
        String str4 = this.f19708f;
        if (str4 == null) {
            str4 = "";
        }
        boolean z = this.f19717o;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(join).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }
}
