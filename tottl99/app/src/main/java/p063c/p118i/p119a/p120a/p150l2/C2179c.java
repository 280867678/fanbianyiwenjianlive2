package p063c.p118i.p119a.p120a.p150l2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.i.a.a.l2.c */
/* loaded from: classes.dex */
public final class C2179c implements Comparable<C2179c>, Parcelable {
    public static final Parcelable.Creator<C2179c> CREATOR = new C2180a();

    /* renamed from: a */
    public final int f9378a;

    /* renamed from: b */
    public final int f9379b;

    /* renamed from: c */
    public final int f9380c;

    /* renamed from: c.i.a.a.l2.c$a */
    /* loaded from: classes.dex */
    class C2180a implements Parcelable.Creator<C2179c> {
        C2180a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2179c createFromParcel(Parcel parcel) {
            return new C2179c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2179c[] newArray(int i) {
            return new C2179c[i];
        }
    }

    public C2179c(int i, int i2, int i3) {
        this.f9378a = i;
        this.f9379b = i2;
        this.f9380c = i3;
    }

    C2179c(Parcel parcel) {
        this.f9378a = parcel.readInt();
        this.f9379b = parcel.readInt();
        this.f9380c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2179c.class != obj.getClass()) {
            return false;
        }
        C2179c c2179c = (C2179c) obj;
        return this.f9378a == c2179c.f9378a && this.f9379b == c2179c.f9379b && this.f9380c == c2179c.f9380c;
    }

    public int hashCode() {
        return (((this.f9378a * 31) + this.f9379b) * 31) + this.f9380c;
    }

    @Override // java.lang.Comparable
    /* renamed from: l */
    public int compareTo(C2179c c2179c) {
        int i = this.f9378a - c2179c.f9378a;
        if (i == 0) {
            int i2 = this.f9379b - c2179c.f9379b;
            return i2 == 0 ? this.f9380c - c2179c.f9380c : i2;
        }
        return i;
    }

    public String toString() {
        int i = this.f9378a;
        int i2 = this.f9379b;
        int i3 = this.f9380c;
        StringBuilder sb = new StringBuilder(35);
        sb.append(i);
        sb.append(".");
        sb.append(i2);
        sb.append(".");
        sb.append(i3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9378a);
        parcel.writeInt(this.f9379b);
        parcel.writeInt(this.f9380c);
    }
}
