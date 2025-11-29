package p063c.p118i.p119a.p120a.p142k2.p145k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.k.a */
/* loaded from: classes.dex */
public final class C2110a implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2110a> CREATOR = new C2111a();

    /* renamed from: a */
    public final int f9228a;

    /* renamed from: b */
    public final String f9229b;

    /* renamed from: c */
    public final String f9230c;

    /* renamed from: d */
    public final int f9231d;

    /* renamed from: e */
    public final int f9232e;

    /* renamed from: f */
    public final int f9233f;

    /* renamed from: g */
    public final int f9234g;

    /* renamed from: h */
    public final byte[] f9235h;

    /* renamed from: c.i.a.a.k2.k.a$a */
    /* loaded from: classes.dex */
    class C2111a implements Parcelable.Creator<C2110a> {
        C2111a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2110a createFromParcel(Parcel parcel) {
            return new C2110a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2110a[] newArray(int i) {
            return new C2110a[i];
        }
    }

    public C2110a(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f9228a = i;
        this.f9229b = str;
        this.f9230c = str2;
        this.f9231d = i2;
        this.f9232e = i3;
        this.f9233f = i4;
        this.f9234g = i5;
        this.f9235h = bArr;
    }

    C2110a(Parcel parcel) {
        this.f9228a = parcel.readInt();
        this.f9229b = (String) C2458p0.m11962i(parcel.readString());
        this.f9230c = (String) C2458p0.m11962i(parcel.readString());
        this.f9231d = parcel.readInt();
        this.f9232e = parcel.readInt();
        this.f9233f = parcel.readInt();
        this.f9234g = parcel.readInt();
        this.f9235h = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2110a.class != obj.getClass()) {
            return false;
        }
        C2110a c2110a = (C2110a) obj;
        return this.f9228a == c2110a.f9228a && this.f9229b.equals(c2110a.f9229b) && this.f9230c.equals(c2110a.f9230c) && this.f9231d == c2110a.f9231d && this.f9232e == c2110a.f9232e && this.f9233f == c2110a.f9233f && this.f9234g == c2110a.f9234g && Arrays.equals(this.f9235h, c2110a.f9235h);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f9228a) * 31) + this.f9229b.hashCode()) * 31) + this.f9230c.hashCode()) * 31) + this.f9231d) * 31) + this.f9232e) * 31) + this.f9233f) * 31) + this.f9234g) * 31) + Arrays.hashCode(this.f9235h);
    }

    public String toString() {
        String str = this.f9229b;
        String str2 = this.f9230c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(str2).length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9228a);
        parcel.writeString(this.f9229b);
        parcel.writeString(this.f9230c);
        parcel.writeInt(this.f9231d);
        parcel.writeInt(this.f9232e);
        parcel.writeInt(this.f9233f);
        parcel.writeInt(this.f9234g);
        parcel.writeByteArray(this.f9235h);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
