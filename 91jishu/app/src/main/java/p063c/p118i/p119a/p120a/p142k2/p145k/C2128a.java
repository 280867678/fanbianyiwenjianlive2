package p063c.p118i.p119a.p120a.p142k2.p145k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.C2113b;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.k.a */
/* loaded from: classes.dex */
public final class C2128a implements C2110a.AbstractC2112b {
    public static final Parcelable.Creator<C2128a> CREATOR = new C2129a();

    /* renamed from: a */
    public final int f9234a;

    /* renamed from: b */
    public final String f9235b;

    /* renamed from: c */
    public final String f9236c;

    /* renamed from: d */
    public final int f9237d;

    /* renamed from: e */
    public final int f9238e;

    /* renamed from: f */
    public final int f9239f;

    /* renamed from: g */
    public final int f9240g;

    /* renamed from: h */
    public final byte[] f9241h;

    /* renamed from: c.i.a.a.k2.k.a$a */
    /* loaded from: classes.dex */
    class C2129a implements Parcelable.Creator<C2128a> {
        C2129a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2128a createFromParcel(Parcel parcel) {
            return new C2128a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2128a[] newArray(int i) {
            return new C2128a[i];
        }
    }

    public C2128a(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f9234a = i;
        this.f9235b = str;
        this.f9236c = str2;
        this.f9237d = i2;
        this.f9238e = i3;
        this.f9239f = i4;
        this.f9240g = i5;
        this.f9241h = bArr;
    }

    C2128a(Parcel parcel) {
        this.f9234a = parcel.readInt();
        this.f9235b = (String) C2476p0.m17387i(parcel.readString());
        this.f9236c = (String) C2476p0.m17387i(parcel.readString());
        this.f9237d = parcel.readInt();
        this.f9238e = parcel.readInt();
        this.f9239f = parcel.readInt();
        this.f9240g = parcel.readInt();
        this.f9241h = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2128a.class != obj.getClass()) {
            return false;
        }
        C2128a c2128a = (C2128a) obj;
        return this.f9234a == c2128a.f9234a && this.f9235b.equals(c2128a.f9235b) && this.f9236c.equals(c2128a.f9236c) && this.f9237d == c2128a.f9237d && this.f9238e == c2128a.f9238e && this.f9239f == c2128a.f9239f && this.f9240g == c2128a.f9240g && Arrays.equals(this.f9241h, c2128a.f9241h);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public /* synthetic */ C2521v0 mo11870f() {
        return C2113b.m18633b(this);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f9234a) * 31) + this.f9235b.hashCode()) * 31) + this.f9236c.hashCode()) * 31) + this.f9237d) * 31) + this.f9238e) * 31) + this.f9239f) * 31) + this.f9240g) * 31) + Arrays.hashCode(this.f9241h);
    }

    public String toString() {
        String str = this.f9235b;
        String str2 = this.f9236c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9234a);
        parcel.writeString(this.f9235b);
        parcel.writeString(this.f9236c);
        parcel.writeInt(this.f9237d);
        parcel.writeInt(this.f9238e);
        parcel.writeInt(this.f9239f);
        parcel.writeInt(this.f9240g);
        parcel.writeByteArray(this.f9241h);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public /* synthetic */ byte[] mo11869z() {
        return C2113b.m18634a(this);
    }
}
