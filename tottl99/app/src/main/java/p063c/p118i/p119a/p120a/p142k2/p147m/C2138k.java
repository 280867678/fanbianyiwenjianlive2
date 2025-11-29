package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.k */
/* loaded from: classes.dex */
public final class C2138k extends AbstractC2135i {
    public static final Parcelable.Creator<C2138k> CREATOR = new C2139a();

    /* renamed from: b */
    public final int f9283b;

    /* renamed from: c */
    public final int f9284c;

    /* renamed from: d */
    public final int f9285d;

    /* renamed from: e */
    public final int[] f9286e;

    /* renamed from: f */
    public final int[] f9287f;

    /* renamed from: c.i.a.a.k2.m.k$a */
    /* loaded from: classes.dex */
    class C2139a implements Parcelable.Creator<C2138k> {
        C2139a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2138k createFromParcel(Parcel parcel) {
            return new C2138k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2138k[] newArray(int i) {
            return new C2138k[i];
        }
    }

    public C2138k(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9283b = i;
        this.f9284c = i2;
        this.f9285d = i3;
        this.f9286e = iArr;
        this.f9287f = iArr2;
    }

    C2138k(Parcel parcel) {
        super("MLLT");
        this.f9283b = parcel.readInt();
        this.f9284c = parcel.readInt();
        this.f9285d = parcel.readInt();
        this.f9286e = (int[]) C2458p0.m11962i(parcel.createIntArray());
        this.f9287f = (int[]) C2458p0.m11962i(parcel.createIntArray());
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2138k.class != obj.getClass()) {
            return false;
        }
        C2138k c2138k = (C2138k) obj;
        return this.f9283b == c2138k.f9283b && this.f9284c == c2138k.f9284c && this.f9285d == c2138k.f9285d && Arrays.equals(this.f9286e, c2138k.f9286e) && Arrays.equals(this.f9287f, c2138k.f9287f);
    }

    public int hashCode() {
        return ((((((((527 + this.f9283b) * 31) + this.f9284c) * 31) + this.f9285d) * 31) + Arrays.hashCode(this.f9286e)) * 31) + Arrays.hashCode(this.f9287f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9283b);
        parcel.writeInt(this.f9284c);
        parcel.writeInt(this.f9285d);
        parcel.writeIntArray(this.f9286e);
        parcel.writeIntArray(this.f9287f);
    }
}
