package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();

    /* renamed from: a */
    public final int f20056a;

    /* renamed from: b */
    public final long f20057b;

    /* renamed from: c */
    public int f20058c;

    /* renamed from: d */
    public final String f20059d;

    /* renamed from: e */
    public final String f20060e;

    /* renamed from: f */
    public final String f20061f;

    /* renamed from: g */
    public final int f20062g;

    /* renamed from: h */
    public final List<String> f20063h;

    /* renamed from: i */
    public final String f20064i;

    /* renamed from: j */
    public final long f20065j;

    /* renamed from: k */
    public int f20066k;

    /* renamed from: l */
    public final String f20067l;

    /* renamed from: m */
    public final float f20068m;

    /* renamed from: n */
    public final long f20069n;

    /* renamed from: o */
    public final boolean f20070o;

    /* renamed from: p */
    public long f20071p = -1;

    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) long j, @SafeParcelable.Param(id = 11) int i2, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) int i3, @SafeParcelable.Param(id = 6) List<String> list, @SafeParcelable.Param(id = 12) String str2, @SafeParcelable.Param(id = 8) long j2, @SafeParcelable.Param(id = 14) int i4, @SafeParcelable.Param(id = 10) String str3, @SafeParcelable.Param(id = 13) String str4, @SafeParcelable.Param(id = 15) float f, @SafeParcelable.Param(id = 16) long j3, @SafeParcelable.Param(id = 17) String str5, @SafeParcelable.Param(id = 18) boolean z) {
        this.f20056a = i;
        this.f20057b = j;
        this.f20058c = i2;
        this.f20059d = str;
        this.f20060e = str3;
        this.f20061f = str5;
        this.f20062g = i3;
        this.f20063h = list;
        this.f20064i = str2;
        this.f20065j = j2;
        this.f20066k = i4;
        this.f20067l = str4;
        this.f20068m = f;
        this.f20069n = j3;
        this.f20070o = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: a */
    public final int mo24771a() {
        return this.f20058c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: e */
    public final long mo24770e() {
        return this.f20057b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: h */
    public final long mo24769h() {
        return this.f20071p;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: i */
    public final String mo24768i() {
        String str = this.f20059d;
        int i = this.f20062g;
        List<String> list = this.f20063h;
        String str2 = "";
        String join = list == null ? str2 : TextUtils.join(",", list);
        int i2 = this.f20066k;
        String str3 = this.f20060e;
        if (str3 == null) {
            str3 = str2;
        }
        String str4 = this.f20067l;
        if (str4 == null) {
            str4 = str2;
        }
        float f = this.f20068m;
        String str5 = this.f20061f;
        if (str5 != null) {
            str2 = str5;
        }
        boolean z = this.f20070o;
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
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, this.f20056a);
        SafeParcelWriter.m24820a(parcel, 2, mo24770e());
        SafeParcelWriter.m24812a(parcel, 4, this.f20059d, false);
        SafeParcelWriter.m24821a(parcel, 5, this.f20062g);
        SafeParcelWriter.m24811a(parcel, 6, this.f20063h, false);
        SafeParcelWriter.m24820a(parcel, 8, this.f20065j);
        SafeParcelWriter.m24812a(parcel, 10, this.f20060e, false);
        SafeParcelWriter.m24821a(parcel, 11, mo24771a());
        SafeParcelWriter.m24812a(parcel, 12, this.f20064i, false);
        SafeParcelWriter.m24812a(parcel, 13, this.f20067l, false);
        SafeParcelWriter.m24821a(parcel, 14, this.f20066k);
        SafeParcelWriter.m24822a(parcel, 15, this.f20068m);
        SafeParcelWriter.m24820a(parcel, 16, this.f20069n);
        SafeParcelWriter.m24812a(parcel, 17, this.f20061f, false);
        SafeParcelWriter.m24810a(parcel, 18, this.f20070o);
        SafeParcelWriter.m24823a(parcel, a);
    }
}
