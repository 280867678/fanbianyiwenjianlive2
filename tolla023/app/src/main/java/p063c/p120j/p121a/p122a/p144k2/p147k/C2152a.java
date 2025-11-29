package p063c.p120j.p121a.p122a.p144k2.p147k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.k.a */
/* loaded from: classes.dex */
public final class C2152a implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2152a> CREATOR = new C2153a();

    /* renamed from: a */
    public final int f9262a;

    /* renamed from: b */
    public final String f9263b;

    /* renamed from: c */
    public final String f9264c;

    /* renamed from: d */
    public final int f9265d;

    /* renamed from: e */
    public final int f9266e;

    /* renamed from: f */
    public final int f9267f;

    /* renamed from: g */
    public final int f9268g;

    /* renamed from: h */
    public final byte[] f9269h;

    /* renamed from: c.j.a.a.k2.k.a$a */
    /* loaded from: classes.dex */
    class C2153a implements Parcelable.Creator<C2152a> {
        C2153a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2152a createFromParcel(Parcel parcel) {
            return new C2152a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2152a[] newArray(int i) {
            return new C2152a[i];
        }
    }

    public C2152a(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f9262a = i;
        this.f9263b = str;
        this.f9264c = str2;
        this.f9265d = i2;
        this.f9266e = i3;
        this.f9267f = i4;
        this.f9268g = i5;
        this.f9269h = bArr;
    }

    C2152a(Parcel parcel) {
        this.f9262a = parcel.readInt();
        this.f9263b = (String) C2500p0.m18394i(parcel.readString());
        this.f9264c = (String) C2500p0.m18394i(parcel.readString());
        this.f9265d = parcel.readInt();
        this.f9266e = parcel.readInt();
        this.f9267f = parcel.readInt();
        this.f9268g = parcel.readInt();
        this.f9269h = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2152a.class != obj.getClass()) {
            return false;
        }
        C2152a c2152a = (C2152a) obj;
        return this.f9262a == c2152a.f9262a && this.f9263b.equals(c2152a.f9263b) && this.f9264c.equals(c2152a.f9264c) && this.f9265d == c2152a.f9265d && this.f9266e == c2152a.f9266e && this.f9267f == c2152a.f9267f && this.f9268g == c2152a.f9268g && Arrays.equals(this.f9269h, c2152a.f9269h);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f9262a) * 31) + this.f9263b.hashCode()) * 31) + this.f9264c.hashCode()) * 31) + this.f9265d) * 31) + this.f9266e) * 31) + this.f9267f) * 31) + this.f9268g) * 31) + Arrays.hashCode(this.f9269h);
    }

    public String toString() {
        String str = this.f9263b;
        String str2 = this.f9264c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9262a);
        parcel.writeString(this.f9263b);
        parcel.writeString(this.f9264c);
        parcel.writeInt(this.f9265d);
        parcel.writeInt(this.f9266e);
        parcel.writeInt(this.f9267f);
        parcel.writeInt(this.f9268g);
        parcel.writeByteArray(this.f9269h);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
