package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.k */
/* loaded from: classes.dex */
public final class C2156k extends AbstractC2153i {
    public static final Parcelable.Creator<C2156k> CREATOR = new C2157a();

    /* renamed from: b */
    public final int f9289b;

    /* renamed from: c */
    public final int f9290c;

    /* renamed from: d */
    public final int f9291d;

    /* renamed from: e */
    public final int[] f9292e;

    /* renamed from: f */
    public final int[] f9293f;

    /* renamed from: c.i.a.a.k2.m.k$a */
    /* loaded from: classes.dex */
    class C2157a implements Parcelable.Creator<C2156k> {
        C2157a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2156k createFromParcel(Parcel parcel) {
            return new C2156k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2156k[] newArray(int i) {
            return new C2156k[i];
        }
    }

    public C2156k(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9289b = i;
        this.f9290c = i2;
        this.f9291d = i3;
        this.f9292e = iArr;
        this.f9293f = iArr2;
    }

    C2156k(Parcel parcel) {
        super("MLLT");
        this.f9289b = parcel.readInt();
        this.f9290c = parcel.readInt();
        this.f9291d = parcel.readInt();
        this.f9292e = (int[]) C2476p0.m17387i(parcel.createIntArray());
        this.f9293f = (int[]) C2476p0.m17387i(parcel.createIntArray());
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2156k.class != obj.getClass()) {
            return false;
        }
        C2156k c2156k = (C2156k) obj;
        return this.f9289b == c2156k.f9289b && this.f9290c == c2156k.f9290c && this.f9291d == c2156k.f9291d && Arrays.equals(this.f9292e, c2156k.f9292e) && Arrays.equals(this.f9293f, c2156k.f9293f);
    }

    public int hashCode() {
        return ((((((((527 + this.f9289b) * 31) + this.f9290c) * 31) + this.f9291d) * 31) + Arrays.hashCode(this.f9292e)) * 31) + Arrays.hashCode(this.f9293f);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9289b);
        parcel.writeInt(this.f9290c);
        parcel.writeInt(this.f9291d);
        parcel.writeIntArray(this.f9292e);
        parcel.writeIntArray(this.f9293f);
    }
}
