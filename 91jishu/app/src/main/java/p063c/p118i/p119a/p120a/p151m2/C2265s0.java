package p063c.p118i.p119a.p120a.p151m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: c.i.a.a.m2.s0 */
/* loaded from: classes.dex */
public final class C2265s0 implements Parcelable {

    /* renamed from: b */
    public final int f9640b;

    /* renamed from: c */
    private final C2262r0[] f9641c;

    /* renamed from: d */
    private int f9642d;

    /* renamed from: a */
    public static final C2265s0 f9639a = new C2265s0(new C2262r0[0]);
    public static final Parcelable.Creator<C2265s0> CREATOR = new C2266a();

    /* renamed from: c.i.a.a.m2.s0$a */
    /* loaded from: classes.dex */
    class C2266a implements Parcelable.Creator<C2265s0> {
        C2266a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2265s0 createFromParcel(Parcel parcel) {
            return new C2265s0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2265s0[] newArray(int i) {
            return new C2265s0[i];
        }
    }

    C2265s0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9640b = readInt;
        this.f9641c = new C2262r0[readInt];
        for (int i = 0; i < this.f9640b; i++) {
            this.f9641c[i] = (C2262r0) parcel.readParcelable(C2262r0.class.getClassLoader());
        }
    }

    public C2265s0(C2262r0... c2262r0Arr) {
        this.f9641c = c2262r0Arr;
        this.f9640b = c2262r0Arr.length;
    }

    /* renamed from: C */
    public int m18260C(C2262r0 c2262r0) {
        for (int i = 0; i < this.f9640b; i++) {
            if (this.f9641c[i] == c2262r0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: D */
    public boolean m18259D() {
        return this.f9640b == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2265s0.class != obj.getClass()) {
            return false;
        }
        C2265s0 c2265s0 = (C2265s0) obj;
        return this.f9640b == c2265s0.f9640b && Arrays.equals(this.f9641c, c2265s0.f9641c);
    }

    public int hashCode() {
        if (this.f9642d == 0) {
            this.f9642d = Arrays.hashCode(this.f9641c);
        }
        return this.f9642d;
    }

    /* renamed from: l */
    public C2262r0 m18258l(int i) {
        return this.f9641c[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9640b);
        for (int i2 = 0; i2 < this.f9640b; i2++) {
            parcel.writeParcelable(this.f9641c[i2], 0);
        }
    }
}
