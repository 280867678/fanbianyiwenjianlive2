package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p182b.p186d.C2766d;

/* renamed from: c.i.a.a.k2.n.c */
/* loaded from: classes.dex */
public final class C2167c implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2167c> CREATOR = new C2168a();

    /* renamed from: a */
    public final long f9305a;

    /* renamed from: b */
    public final long f9306b;

    /* renamed from: c */
    public final long f9307c;

    /* renamed from: d */
    public final long f9308d;

    /* renamed from: e */
    public final long f9309e;

    /* renamed from: c.i.a.a.k2.n.c$a */
    /* loaded from: classes.dex */
    class C2168a implements Parcelable.Creator<C2167c> {
        C2168a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2167c createFromParcel(Parcel parcel) {
            return new C2167c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2167c[] newArray(int i) {
            return new C2167c[i];
        }
    }

    public C2167c(long j, long j2, long j3, long j4, long j5) {
        this.f9305a = j;
        this.f9306b = j2;
        this.f9307c = j3;
        this.f9308d = j4;
        this.f9309e = j5;
    }

    private C2167c(Parcel parcel) {
        this.f9305a = parcel.readLong();
        this.f9306b = parcel.readLong();
        this.f9307c = parcel.readLong();
        this.f9308d = parcel.readLong();
        this.f9309e = parcel.readLong();
    }

    /* synthetic */ C2167c(Parcel parcel, C2168a c2168a) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2167c.class != obj.getClass()) {
            return false;
        }
        C2167c c2167c = (C2167c) obj;
        return this.f9305a == c2167c.f9305a && this.f9306b == c2167c.f9306b && this.f9307c == c2167c.f9307c && this.f9308d == c2167c.f9308d && this.f9309e == c2167c.f9309e;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return ((((((((527 + C2766d.m16096b(this.f9305a)) * 31) + C2766d.m16096b(this.f9306b)) * 31) + C2766d.m16096b(this.f9307c)) * 31) + C2766d.m16096b(this.f9308d)) * 31) + C2766d.m16096b(this.f9309e);
    }

    public String toString() {
        long j = this.f9305a;
        long j2 = this.f9306b;
        long j3 = this.f9307c;
        long j4 = this.f9308d;
        long j5 = this.f9309e;
        StringBuilder sb = new StringBuilder(218);
        sb.append("Motion photo metadata: photoStartPosition=");
        sb.append(j);
        sb.append(", photoSize=");
        sb.append(j2);
        sb.append(", photoPresentationTimestampUs=");
        sb.append(j3);
        sb.append(", videoStartPosition=");
        sb.append(j4);
        sb.append(", videoSize=");
        sb.append(j5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f9305a);
        parcel.writeLong(this.f9306b);
        parcel.writeLong(this.f9307c);
        parcel.writeLong(this.f9308d);
        parcel.writeLong(this.f9309e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
