package p063c.p118i.p119a.p120a.p151m2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: c.i.a.a.m2.s0 */
/* loaded from: classes.dex */
public final class C2247s0 implements Parcelable {

    /* renamed from: b */
    public final int f9634b;

    /* renamed from: c */
    private final C2244r0[] f9635c;

    /* renamed from: d */
    private int f9636d;

    /* renamed from: a */
    public static final C2247s0 f9633a = new C2247s0(new C2244r0[0]);
    public static final Parcelable.Creator<C2247s0> CREATOR = new C2248a();

    /* renamed from: c.i.a.a.m2.s0$a */
    /* loaded from: classes.dex */
    class C2248a implements Parcelable.Creator<C2247s0> {
        C2248a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2247s0 createFromParcel(Parcel parcel) {
            return new C2247s0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2247s0[] newArray(int i) {
            return new C2247s0[i];
        }
    }

    C2247s0(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f9634b = readInt;
        this.f9635c = new C2244r0[readInt];
        for (int i = 0; i < this.f9634b; i++) {
            this.f9635c[i] = (C2244r0) parcel.readParcelable(C2244r0.class.getClassLoader());
        }
    }

    public C2247s0(C2244r0... c2244r0Arr) {
        this.f9635c = c2244r0Arr;
        this.f9634b = c2244r0Arr.length;
    }

    /* renamed from: C */
    public int mo8463C(C2244r0 c2244r0) {
        for (int i = 0; i < this.f9634b; i++) {
            if (this.f9635c[i] == c2244r0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: D */
    public boolean mo8464D() {
        return this.f9634b == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2247s0.class != obj.getClass()) {
            return false;
        }
        C2247s0 c2247s0 = (C2247s0) obj;
        return this.f9634b == c2247s0.f9634b && Arrays.equals(this.f9635c, c2247s0.f9635c);
    }

    public int hashCode() {
        if (this.f9636d == 0) {
            this.f9636d = Arrays.hashCode(this.f9635c);
        }
        return this.f9636d;
    }

    /* renamed from: l */
    public C2244r0 mo8468l(int i) {
        return this.f9635c[i];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9634b);
        for (int i2 = 0; i2 < this.f9634b; i2++) {
            parcel.writeParcelable(this.f9635c[i2], 0);
        }
    }
}
