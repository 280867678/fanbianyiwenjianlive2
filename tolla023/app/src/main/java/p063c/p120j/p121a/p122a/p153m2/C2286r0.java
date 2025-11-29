package p063c.p120j.p121a.p122a.p153m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.r0 */
/* loaded from: classes.dex */
public final class C2286r0 implements Parcelable {
    public static final Parcelable.Creator<C2286r0> CREATOR = new C2287a();

    /* renamed from: a */
    public final int f9656a;

    /* renamed from: b */
    private final C2545v0[] f9657b;

    /* renamed from: c */
    private int f9658c;

    /* renamed from: c.j.a.a.m2.r0$a */
    /* loaded from: classes.dex */
    class C2287a implements Parcelable.Creator<C2286r0> {
        C2287a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2286r0 createFromParcel(Parcel parcel) {
            return new C2286r0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2286r0[] newArray(int i) {
            return new C2286r0[i];
        }
    }

    C2286r0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9656a = readInt;
        this.f9657b = new C2545v0[readInt];
        for (int i = 0; i < this.f9656a; i++) {
            this.f9657b[i] = (C2545v0) parcel.readParcelable(C2545v0.class.getClassLoader());
        }
    }

    public C2286r0(C2545v0... c2545v0Arr) {
        C2469f.m18566f(c2545v0Arr.length > 0);
        this.f9657b = c2545v0Arr;
        this.f9656a = c2545v0Arr.length;
    }

    /* renamed from: C */
    public int m19272C(C2545v0 c2545v0) {
        int i = 0;
        while (true) {
            C2545v0[] c2545v0Arr = this.f9657b;
            if (i < c2545v0Arr.length) {
                if (c2545v0 == c2545v0Arr[i]) {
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
        if (obj == null || C2286r0.class != obj.getClass()) {
            return false;
        }
        C2286r0 c2286r0 = (C2286r0) obj;
        return this.f9656a == c2286r0.f9656a && Arrays.equals(this.f9657b, c2286r0.f9657b);
    }

    public int hashCode() {
        if (this.f9658c == 0) {
            this.f9658c = 527 + Arrays.hashCode(this.f9657b);
        }
        return this.f9658c;
    }

    /* renamed from: n */
    public C2545v0 m19271n(int i) {
        return this.f9657b[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9656a);
        for (int i2 = 0; i2 < this.f9656a; i2++) {
            parcel.writeParcelable(this.f9657b[i2], 0);
        }
    }
}
