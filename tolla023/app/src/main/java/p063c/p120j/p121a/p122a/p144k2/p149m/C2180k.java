package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.k */
/* loaded from: classes.dex */
public final class C2180k extends AbstractC2177i {
    public static final Parcelable.Creator<C2180k> CREATOR = new C2181a();

    /* renamed from: b */
    public final int f9317b;

    /* renamed from: c */
    public final int f9318c;

    /* renamed from: d */
    public final int f9319d;

    /* renamed from: e */
    public final int[] f9320e;

    /* renamed from: f */
    public final int[] f9321f;

    /* renamed from: c.j.a.a.k2.m.k$a */
    /* loaded from: classes.dex */
    class C2181a implements Parcelable.Creator<C2180k> {
        C2181a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2180k createFromParcel(Parcel parcel) {
            return new C2180k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2180k[] newArray(int i) {
            return new C2180k[i];
        }
    }

    public C2180k(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9317b = i;
        this.f9318c = i2;
        this.f9319d = i3;
        this.f9320e = iArr;
        this.f9321f = iArr2;
    }

    C2180k(Parcel parcel) {
        super("MLLT");
        this.f9317b = parcel.readInt();
        this.f9318c = parcel.readInt();
        this.f9319d = parcel.readInt();
        this.f9320e = (int[]) C2500p0.m18394i(parcel.createIntArray());
        this.f9321f = (int[]) C2500p0.m18394i(parcel.createIntArray());
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2180k.class != obj.getClass()) {
            return false;
        }
        C2180k c2180k = (C2180k) obj;
        return this.f9317b == c2180k.f9317b && this.f9318c == c2180k.f9318c && this.f9319d == c2180k.f9319d && Arrays.equals(this.f9320e, c2180k.f9320e) && Arrays.equals(this.f9321f, c2180k.f9321f);
    }

    public int hashCode() {
        return ((((((((527 + this.f9317b) * 31) + this.f9318c) * 31) + this.f9319d) * 31) + Arrays.hashCode(this.f9320e)) * 31) + Arrays.hashCode(this.f9321f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9317b);
        parcel.writeInt(this.f9318c);
        parcel.writeInt(this.f9319d);
        parcel.writeIntArray(this.f9320e);
        parcel.writeIntArray(this.f9321f);
    }
}
