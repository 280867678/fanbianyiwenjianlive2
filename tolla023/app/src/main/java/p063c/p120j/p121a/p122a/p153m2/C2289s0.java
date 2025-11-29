package p063c.p120j.p121a.p122a.p153m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: c.j.a.a.m2.s0 */
/* loaded from: classes.dex */
public final class C2289s0 implements Parcelable {

    /* renamed from: b */
    public final int f9668b;

    /* renamed from: c */
    private final C2286r0[] f9669c;

    /* renamed from: d */
    private int f9670d;

    /* renamed from: a */
    public static final C2289s0 f9667a = new C2289s0(new C2286r0[0]);
    public static final Parcelable.Creator<C2289s0> CREATOR = new C2290a();

    /* renamed from: c.j.a.a.m2.s0$a */
    /* loaded from: classes.dex */
    class C2290a implements Parcelable.Creator<C2289s0> {
        C2290a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2289s0 createFromParcel(Parcel parcel) {
            return new C2289s0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2289s0[] newArray(int i) {
            return new C2289s0[i];
        }
    }

    C2289s0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9668b = readInt;
        this.f9669c = new C2286r0[readInt];
        for (int i = 0; i < this.f9668b; i++) {
            this.f9669c[i] = (C2286r0) parcel.readParcelable(C2286r0.class.getClassLoader());
        }
    }

    public C2289s0(C2286r0... c2286r0Arr) {
        this.f9669c = c2286r0Arr;
        this.f9668b = c2286r0Arr.length;
    }

    /* renamed from: C */
    public int m19267C(C2286r0 c2286r0) {
        for (int i = 0; i < this.f9668b; i++) {
            if (this.f9669c[i] == c2286r0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: D */
    public boolean m19266D() {
        return this.f9668b == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2289s0.class != obj.getClass()) {
            return false;
        }
        C2289s0 c2289s0 = (C2289s0) obj;
        return this.f9668b == c2289s0.f9668b && Arrays.equals(this.f9669c, c2289s0.f9669c);
    }

    public int hashCode() {
        if (this.f9670d == 0) {
            this.f9670d = Arrays.hashCode(this.f9669c);
        }
        return this.f9670d;
    }

    /* renamed from: n */
    public C2286r0 m19265n(int i) {
        return this.f9669c[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9668b);
        for (int i2 = 0; i2 < this.f9668b; i2++) {
            parcel.writeParcelable(this.f9669c[i2], 0);
        }
    }
}
