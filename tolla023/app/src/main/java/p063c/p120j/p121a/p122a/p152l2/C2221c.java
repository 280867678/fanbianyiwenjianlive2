package p063c.p120j.p121a.p122a.p152l2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.j.a.a.l2.c */
/* loaded from: classes.dex */
public final class C2221c implements Comparable<C2221c>, Parcelable {
    public static final Parcelable.Creator<C2221c> CREATOR = new C2222a();

    /* renamed from: a */
    public final int f9412a;

    /* renamed from: b */
    public final int f9413b;

    /* renamed from: c */
    public final int f9414c;

    /* renamed from: c.j.a.a.l2.c$a */
    /* loaded from: classes.dex */
    class C2222a implements Parcelable.Creator<C2221c> {
        C2222a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2221c createFromParcel(Parcel parcel) {
            return new C2221c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2221c[] newArray(int i) {
            return new C2221c[i];
        }
    }

    public C2221c(int i, int i2, int i3) {
        this.f9412a = i;
        this.f9413b = i2;
        this.f9414c = i3;
    }

    C2221c(Parcel parcel) {
        this.f9412a = parcel.readInt();
        this.f9413b = parcel.readInt();
        this.f9414c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2221c.class != obj.getClass()) {
            return false;
        }
        C2221c c2221c = (C2221c) obj;
        return this.f9412a == c2221c.f9412a && this.f9413b == c2221c.f9413b && this.f9414c == c2221c.f9414c;
    }

    public int hashCode() {
        return (((this.f9412a * 31) + this.f9413b) * 31) + this.f9414c;
    }

    @Override // java.lang.Comparable
    /* renamed from: n */
    public int compareTo(C2221c c2221c) {
        int i = this.f9412a - c2221c.f9412a;
        if (i == 0) {
            int i2 = this.f9413b - c2221c.f9413b;
            return i2 == 0 ? this.f9414c - c2221c.f9414c : i2;
        }
        return i;
    }

    public String toString() {
        int i = this.f9412a;
        int i2 = this.f9413b;
        int i3 = this.f9414c;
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
        parcel.writeInt(this.f9412a);
        parcel.writeInt(this.f9413b);
        parcel.writeInt(this.f9414c);
    }
}
