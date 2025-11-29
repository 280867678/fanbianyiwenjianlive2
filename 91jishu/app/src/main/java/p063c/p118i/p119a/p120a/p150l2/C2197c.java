package p063c.p118i.p119a.p120a.p150l2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.i.a.a.l2.c */
/* loaded from: classes.dex */
public final class C2197c implements Comparable<C2197c>, Parcelable {
    public static final Parcelable.Creator<C2197c> CREATOR = new C2198a();

    /* renamed from: a */
    public final int f9384a;

    /* renamed from: b */
    public final int f9385b;

    /* renamed from: c */
    public final int f9386c;

    /* renamed from: c.i.a.a.l2.c$a */
    /* loaded from: classes.dex */
    class C2198a implements Parcelable.Creator<C2197c> {
        C2198a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2197c createFromParcel(Parcel parcel) {
            return new C2197c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2197c[] newArray(int i) {
            return new C2197c[i];
        }
    }

    public C2197c(int i, int i2, int i3) {
        this.f9384a = i;
        this.f9385b = i2;
        this.f9386c = i3;
    }

    C2197c(Parcel parcel) {
        this.f9384a = parcel.readInt();
        this.f9385b = parcel.readInt();
        this.f9386c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2197c.class != obj.getClass()) {
            return false;
        }
        C2197c c2197c = (C2197c) obj;
        return this.f9384a == c2197c.f9384a && this.f9385b == c2197c.f9385b && this.f9386c == c2197c.f9386c;
    }

    public int hashCode() {
        return (((this.f9384a * 31) + this.f9385b) * 31) + this.f9386c;
    }

    @Override // java.lang.Comparable
    /* renamed from: l */
    public int compareTo(C2197c c2197c) {
        int i = this.f9384a - c2197c.f9384a;
        if (i == 0) {
            int i2 = this.f9385b - c2197c.f9385b;
            return i2 == 0 ? this.f9386c - c2197c.f9386c : i2;
        }
        return i;
    }

    public String toString() {
        int i = this.f9384a;
        int i2 = this.f9385b;
        int i3 = this.f9386c;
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
        parcel.writeInt(this.f9384a);
        parcel.writeInt(this.f9385b);
        parcel.writeInt(this.f9386c);
    }
}
