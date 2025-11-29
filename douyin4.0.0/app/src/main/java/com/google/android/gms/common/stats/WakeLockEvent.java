package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class(creator = "WakeLockEventCreator")
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new C3300e();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21729a;
    @SafeParcelable.Field(getter = "getTimeMillis", m21352id = 2)

    /* renamed from: b */
    private final long f21730b;
    @SafeParcelable.Field(getter = "getEventType", m21352id = 11)

    /* renamed from: c */
    private int f21731c;
    @SafeParcelable.Field(getter = "getWakeLockName", m21352id = 4)

    /* renamed from: d */
    private final String f21732d;
    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", m21352id = 10)

    /* renamed from: e */
    private final String f21733e;
    @SafeParcelable.Field(getter = "getCodePackage", m21352id = 17)

    /* renamed from: f */
    private final String f21734f;
    @SafeParcelable.Field(getter = "getWakeLockType", m21352id = 5)

    /* renamed from: g */
    private final int f21735g;
    @SafeParcelable.Field(getter = "getCallingPackages", m21352id = 6)

    /* renamed from: h */
    private final List<String> f21736h;
    @SafeParcelable.Field(getter = "getEventKey", m21352id = 12)

    /* renamed from: i */
    private final String f21737i;
    @SafeParcelable.Field(getter = "getElapsedRealtime", m21352id = 8)

    /* renamed from: j */
    private final long f21738j;
    @SafeParcelable.Field(getter = "getDeviceState", m21352id = 14)

    /* renamed from: k */
    private int f21739k;
    @SafeParcelable.Field(getter = "getHostPackage", m21352id = 13)

    /* renamed from: l */
    private final String f21740l;
    @SafeParcelable.Field(getter = "getBeginPowerPercentage", m21352id = 15)

    /* renamed from: m */
    private final float f21741m;
    @SafeParcelable.Field(getter = "getTimeout", m21352id = 16)

    /* renamed from: n */
    private final long f21742n;
    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", m21352id = 18)

    /* renamed from: o */
    private final boolean f21743o;

    /* renamed from: p */
    private long f21744p;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) long j, @SafeParcelable.Param(m21351id = 11) int i2, @SafeParcelable.Param(m21351id = 4) String str, @SafeParcelable.Param(m21351id = 5) int i3, @SafeParcelable.Param(m21351id = 6) List<String> list, @SafeParcelable.Param(m21351id = 12) String str2, @SafeParcelable.Param(m21351id = 8) long j2, @SafeParcelable.Param(m21351id = 14) int i4, @SafeParcelable.Param(m21351id = 10) String str3, @SafeParcelable.Param(m21351id = 13) String str4, @SafeParcelable.Param(m21351id = 15) float f, @SafeParcelable.Param(m21351id = 16) long j3, @SafeParcelable.Param(m21351id = 17) String str5, @SafeParcelable.Param(m21351id = 18) boolean z) {
        this.f21729a = i;
        this.f21730b = j;
        this.f21731c = i2;
        this.f21732d = str;
        this.f21733e = str3;
        this.f21734f = str5;
        this.f21735g = i3;
        this.f21744p = -1L;
        this.f21736h = list;
        this.f21737i = str2;
        this.f21738j = j2;
        this.f21739k = i4;
        this.f21740l = str4;
        this.f21741m = f;
        this.f21742n = j3;
        this.f21743o = z;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5, boolean z) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5, z);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: a */
    public final long mo21125a() {
        return this.f21730b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: b */
    public final int mo21124b() {
        return this.f21731c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: c */
    public final long mo21123c() {
        return this.f21744p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21729a);
        C3253a.m21342a(parcel, 2, mo21125a());
        C3253a.m21328a(parcel, 4, this.f21732d, false);
        C3253a.m21343a(parcel, 5, this.f21735g);
        C3253a.m21295f(parcel, 6, this.f21736h, false);
        C3253a.m21342a(parcel, 8, this.f21738j);
        C3253a.m21328a(parcel, 10, this.f21733e, false);
        C3253a.m21343a(parcel, 11, mo21124b());
        C3253a.m21328a(parcel, 12, this.f21737i, false);
        C3253a.m21328a(parcel, 13, this.f21740l, false);
        C3253a.m21343a(parcel, 14, this.f21739k);
        C3253a.m21344a(parcel, 15, this.f21741m);
        C3253a.m21342a(parcel, 16, this.f21742n);
        C3253a.m21328a(parcel, 17, this.f21734f, false);
        C3253a.m21323a(parcel, 18, this.f21743o);
        C3253a.m21348a(parcel, a);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: d */
    public final String mo21122d() {
        String str = this.f21732d;
        int i = this.f21735g;
        List<String> list = this.f21736h;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i2 = this.f21739k;
        String str2 = this.f21733e;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f21740l;
        if (str3 == null) {
            str3 = "";
        }
        float f = this.f21741m;
        String str4 = this.f21734f;
        if (str4 == null) {
            str4 = "";
        }
        boolean z = this.f21743o;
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
