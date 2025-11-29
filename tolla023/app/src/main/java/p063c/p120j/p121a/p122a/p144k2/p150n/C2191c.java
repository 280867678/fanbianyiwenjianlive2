package p063c.p120j.p121a.p122a.p144k2.p150n;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p184b.p188d.C2790d;

/* renamed from: c.j.a.a.k2.n.c */
/* loaded from: classes.dex */
public final class C2191c implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2191c> CREATOR = new C2192a();

    /* renamed from: a */
    public final long f9333a;

    /* renamed from: b */
    public final long f9334b;

    /* renamed from: c */
    public final long f9335c;

    /* renamed from: d */
    public final long f9336d;

    /* renamed from: e */
    public final long f9337e;

    /* renamed from: c.j.a.a.k2.n.c$a */
    /* loaded from: classes.dex */
    class C2192a implements Parcelable.Creator<C2191c> {
        C2192a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2191c createFromParcel(Parcel parcel) {
            return new C2191c(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2191c[] newArray(int i) {
            return new C2191c[i];
        }
    }

    public C2191c(long j, long j2, long j3, long j4, long j5) {
        this.f9333a = j;
        this.f9334b = j2;
        this.f9335c = j3;
        this.f9336d = j4;
        this.f9337e = j5;
    }

    private C2191c(Parcel parcel) {
        this.f9333a = parcel.readLong();
        this.f9334b = parcel.readLong();
        this.f9335c = parcel.readLong();
        this.f9336d = parcel.readLong();
        this.f9337e = parcel.readLong();
    }

    /* synthetic */ C2191c(Parcel parcel, C2192a c2192a) {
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
        if (obj == null || C2191c.class != obj.getClass()) {
            return false;
        }
        C2191c c2191c = (C2191c) obj;
        return this.f9333a == c2191c.f9333a && this.f9334b == c2191c.f9334b && this.f9335c == c2191c.f9335c && this.f9336d == c2191c.f9336d && this.f9337e == c2191c.f9337e;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return ((((((((527 + C2790d.m17103b(this.f9333a)) * 31) + C2790d.m17103b(this.f9334b)) * 31) + C2790d.m17103b(this.f9335c)) * 31) + C2790d.m17103b(this.f9336d)) * 31) + C2790d.m17103b(this.f9337e);
    }

    public String toString() {
        long j = this.f9333a;
        long j2 = this.f9334b;
        long j3 = this.f9335c;
        long j4 = this.f9336d;
        long j5 = this.f9337e;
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
        parcel.writeLong(this.f9333a);
        parcel.writeLong(this.f9334b);
        parcel.writeLong(this.f9335c);
        parcel.writeLong(this.f9336d);
        parcel.writeLong(this.f9337e);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
