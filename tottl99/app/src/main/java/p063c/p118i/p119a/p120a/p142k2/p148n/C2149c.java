package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p182b.p186d.C2748d;

/* renamed from: c.i.a.a.k2.n.c */
/* loaded from: classes.dex */
public final class C2149c implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2149c> CREATOR = new C2150a();

    /* renamed from: a */
    public final long f9299a;

    /* renamed from: b */
    public final long f9300b;

    /* renamed from: c */
    public final long f9301c;

    /* renamed from: d */
    public final long f9302d;

    /* renamed from: e */
    public final long f9303e;

    /* renamed from: c.i.a.a.k2.n.c$a */
    /* loaded from: classes.dex */
    class C2150a implements Parcelable.Creator<C2149c> {
        C2150a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2149c createFromParcel(Parcel parcel) {
            return new C2149c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2149c[] newArray(int i) {
            return new C2149c[i];
        }
    }

    public C2149c(long j, long j2, long j3, long j4, long j5) {
        this.f9299a = j;
        this.f9300b = j2;
        this.f9301c = j3;
        this.f9302d = j4;
        this.f9303e = j5;
    }

    private C2149c(Parcel parcel) {
        this.f9299a = parcel.readLong();
        this.f9300b = parcel.readLong();
        this.f9301c = parcel.readLong();
        this.f9302d = parcel.readLong();
        this.f9303e = parcel.readLong();
    }

    /* synthetic */ C2149c(Parcel parcel, C2150a c2150a) {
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
        if (obj == null || C2149c.class != obj.getClass()) {
            return false;
        }
        C2149c c2149c = (C2149c) obj;
        return this.f9299a == c2149c.f9299a && this.f9300b == c2149c.f9300b && this.f9301c == c2149c.f9301c && this.f9302d == c2149c.f9302d && this.f9303e == c2149c.f9303e;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return ((((((((527 + C2748d.m13444b(this.f9299a)) * 31) + C2748d.m13444b(this.f9300b)) * 31) + C2748d.m13444b(this.f9301c)) * 31) + C2748d.m13444b(this.f9302d)) * 31) + C2748d.m13444b(this.f9303e);
    }

    public String toString() {
        long j = this.f9299a;
        long j2 = this.f9300b;
        long j3 = this.f9301c;
        long j4 = this.f9302d;
        long j5 = this.f9303e;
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
        parcel.writeLong(this.f9299a);
        parcel.writeLong(this.f9300b);
        parcel.writeLong(this.f9301c);
        parcel.writeLong(this.f9302d);
        parcel.writeLong(this.f9303e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
