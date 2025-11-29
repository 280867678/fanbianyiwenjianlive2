package p063c.p120j.p121a.p122a.p144k2.p150n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.C2137b;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.n.b */
/* loaded from: classes.dex */
public final class C2189b implements C2134a.AbstractC2136b {
    public static final Parcelable.Creator<C2189b> CREATOR = new C2190a();

    /* renamed from: a */
    public final String f9329a;

    /* renamed from: b */
    public final byte[] f9330b;

    /* renamed from: c */
    public final int f9331c;

    /* renamed from: d */
    public final int f9332d;

    /* renamed from: c.j.a.a.k2.n.b$a */
    /* loaded from: classes.dex */
    class C2190a implements Parcelable.Creator<C2189b> {
        C2190a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2189b createFromParcel(Parcel parcel) {
            return new C2189b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2189b[] newArray(int i) {
            return new C2189b[i];
        }
    }

    private C2189b(Parcel parcel) {
        this.f9329a = (String) C2500p0.m18394i(parcel.readString());
        this.f9330b = (byte[]) C2500p0.m18394i(parcel.createByteArray());
        this.f9331c = parcel.readInt();
        this.f9332d = parcel.readInt();
    }

    /* synthetic */ C2189b(Parcel parcel, C2190a c2190a) {
        this(parcel);
    }

    public C2189b(String str, byte[] bArr, int i, int i2) {
        this.f9329a = str;
        this.f9330b = bArr;
        this.f9331c = i;
        this.f9332d = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2189b.class != obj.getClass()) {
            return false;
        }
        C2189b c2189b = (C2189b) obj;
        return this.f9329a.equals(c2189b.f9329a) && Arrays.equals(this.f9330b, c2189b.f9330b) && this.f9331c == c2189b.f9331c && this.f9332d == c2189b.f9332d;
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public /* synthetic */ C2545v0 mo12780f() {
        return C2137b.m19640b(this);
    }

    public int hashCode() {
        return ((((((527 + this.f9329a.hashCode()) * 31) + Arrays.hashCode(this.f9330b)) * 31) + this.f9331c) * 31) + this.f9332d;
    }

    public String toString() {
        String valueOf = String.valueOf(this.f9329a);
        return valueOf.length() != 0 ? "mdta: key=".concat(valueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9329a);
        parcel.writeByteArray(this.f9330b);
        parcel.writeInt(this.f9331c);
        parcel.writeInt(this.f9332d);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public /* synthetic */ byte[] mo12779z() {
        return C2137b.m19641a(this);
    }
}
