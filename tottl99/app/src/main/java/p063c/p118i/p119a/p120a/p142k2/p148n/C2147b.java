package p063c.p118i.p119a.p120a.p142k2.p148n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.C2095b;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.n.b */
/* loaded from: classes.dex */
public final class C2147b implements C2092a.AbstractC2094b {
    public static final Parcelable.Creator<C2147b> CREATOR = new C2148a();

    /* renamed from: a */
    public final String f9295a;

    /* renamed from: b */
    public final byte[] f9296b;

    /* renamed from: c */
    public final int f9297c;

    /* renamed from: d */
    public final int f9298d;

    /* renamed from: c.i.a.a.k2.n.b$a */
    /* loaded from: classes.dex */
    class C2148a implements Parcelable.Creator<C2147b> {
        C2148a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2147b createFromParcel(Parcel parcel) {
            return new C2147b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2147b[] newArray(int i) {
            return new C2147b[i];
        }
    }

    private C2147b(Parcel parcel) {
        this.f9295a = (String) C2458p0.m11962i(parcel.readString());
        this.f9296b = (byte[]) C2458p0.m11962i(parcel.createByteArray());
        this.f9297c = parcel.readInt();
        this.f9298d = parcel.readInt();
    }

    /* synthetic */ C2147b(Parcel parcel, C2148a c2148a) {
        this(parcel);
    }

    public C2147b(String str, byte[] bArr, int i, int i2) {
        this.f9295a = str;
        this.f9296b = bArr;
        this.f9297c = i;
        this.f9298d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2147b.class != obj.getClass()) {
            return false;
        }
        C2147b c2147b = (C2147b) obj;
        return this.f9295a.equals(c2147b.f9295a) && Arrays.equals(this.f9296b, c2147b.f9296b) && this.f9297c == c2147b.f9297c && this.f9298d == c2147b.f9298d;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public /* synthetic */ C2503v0 mo7981f() {
        return C2095b.m10204b(this);
    }

    public int hashCode() {
        return ((((((527 + this.f9295a.hashCode()) * 31) + Arrays.hashCode(this.f9296b)) * 31) + this.f9297c) * 31) + this.f9298d;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9295a);
        return valueOf.length() != 0 ? "mdta: key=".concat(valueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9295a);
        parcel.writeByteArray(this.f9296b);
        parcel.writeInt(this.f9297c);
        parcel.writeInt(this.f9298d);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public /* synthetic */ byte[] mo7982z() {
        return C2095b.m10203a(this);
    }
}
