package p063c.p118i.p119a.p120a.p151m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.r0 */
/* loaded from: classes.dex */
public final class C2244r0 implements Parcelable {
    public static final Parcelable.Creator<C2244r0> CREATOR = new C2245a();

    /* renamed from: a */
    public final int f9622a;

    /* renamed from: b */
    private final C2503v0[] f9623b;

    /* renamed from: c */
    private int f9624c;

    /* renamed from: c.i.a.a.m2.r0$a */
    /* loaded from: classes.dex */
    class C2245a implements Parcelable.Creator<C2244r0> {
        C2245a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2244r0 createFromParcel(Parcel parcel) {
            return new C2244r0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2244r0[] newArray(int i) {
            return new C2244r0[i];
        }
    }

    C2244r0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9622a = readInt;
        this.f9623b = new C2503v0[readInt];
        for (int i = 0; i < this.f9622a; i++) {
            this.f9623b[i] = (C2503v0) parcel.readParcelable(C2503v0.class.getClassLoader());
        }
    }

    public C2244r0(C2503v0... c2503v0Arr) {
        C2427f.m11767f(c2503v0Arr.length > 0);
        this.f9623b = c2503v0Arr;
        this.f9622a = c2503v0Arr.length;
    }

    /* renamed from: C */
    public int mo8453C(C2503v0 c2503v0) {
        int i = 0;
        while (true) {
            C2503v0[] c2503v0Arr = this.f9623b;
            if (i < c2503v0Arr.length) {
                if (c2503v0 == c2503v0Arr[i]) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2244r0.class != obj.getClass()) {
            return false;
        }
        C2244r0 c2244r0 = (C2244r0) obj;
        return this.f9622a == c2244r0.f9622a && Arrays.equals(this.f9623b, c2244r0.f9623b);
    }

    public int hashCode() {
        if (this.f9624c == 0) {
            this.f9624c = 527 + Arrays.hashCode(this.f9623b);
        }
        return this.f9624c;
    }

    /* renamed from: l */
    public C2503v0 mo8457l(int i) {
        return this.f9623b[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9622a);
        for (int i2 = 0; i2 < this.f9622a; i2++) {
            parcel.writeParcelable(this.f9623b[i2], 0);
        }
    }
}
