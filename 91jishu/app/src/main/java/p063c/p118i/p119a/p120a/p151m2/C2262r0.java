package p063c.p118i.p119a.p120a.p151m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.r0 */
/* loaded from: classes.dex */
public final class C2262r0 implements Parcelable {
    public static final Parcelable.Creator<C2262r0> CREATOR = new C2263a();

    /* renamed from: a */
    public final int f9628a;

    /* renamed from: b */
    private final C2521v0[] f9629b;

    /* renamed from: c */
    private int f9630c;

    /* renamed from: c.i.a.a.m2.r0$a */
    /* loaded from: classes.dex */
    class C2263a implements Parcelable.Creator<C2262r0> {
        C2263a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2262r0 createFromParcel(Parcel parcel) {
            return new C2262r0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2262r0[] newArray(int i) {
            return new C2262r0[i];
        }
    }

    C2262r0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9628a = readInt;
        this.f9629b = new C2521v0[readInt];
        for (int i = 0; i < this.f9628a; i++) {
            this.f9629b[i] = (C2521v0) parcel.readParcelable(C2521v0.class.getClassLoader());
        }
    }

    public C2262r0(C2521v0... c2521v0Arr) {
        C2445f.m17559f(c2521v0Arr.length > 0);
        this.f9629b = c2521v0Arr;
        this.f9628a = c2521v0Arr.length;
    }

    /* renamed from: C */
    public int m18265C(C2521v0 c2521v0) {
        int i = 0;
        while (true) {
            C2521v0[] c2521v0Arr = this.f9629b;
            if (i < c2521v0Arr.length) {
                if (c2521v0 == c2521v0Arr[i]) {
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
        if (obj == null || C2262r0.class != obj.getClass()) {
            return false;
        }
        C2262r0 c2262r0 = (C2262r0) obj;
        return this.f9628a == c2262r0.f9628a && Arrays.equals(this.f9629b, c2262r0.f9629b);
    }

    public int hashCode() {
        if (this.f9630c == 0) {
            this.f9630c = 527 + Arrays.hashCode(this.f9629b);
        }
        return this.f9630c;
    }

    /* renamed from: l */
    public C2521v0 m18264l(int i) {
        return this.f9629b[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9628a);
        for (int i2 = 0; i2 < this.f9628a; i2++) {
            parcel.writeParcelable(this.f9629b[i2], 0);
        }
    }
}
