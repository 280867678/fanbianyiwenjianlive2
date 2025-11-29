package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.d */
/* loaded from: classes.dex */
public final class C2142d extends AbstractC2153i {
    public static final Parcelable.Creator<C2142d> CREATOR = new C2143a();

    /* renamed from: b */
    public final String f9262b;

    /* renamed from: c */
    public final int f9263c;

    /* renamed from: d */
    public final int f9264d;

    /* renamed from: e */
    public final long f9265e;

    /* renamed from: f */
    public final long f9266f;

    /* renamed from: g */
    private final AbstractC2153i[] f9267g;

    /* renamed from: c.i.a.a.k2.m.d$a */
    /* loaded from: classes.dex */
    class C2143a implements Parcelable.Creator<C2142d> {
        C2143a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2142d createFromParcel(Parcel parcel) {
            return new C2142d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2142d[] newArray(int i) {
            return new C2142d[i];
        }
    }

    C2142d(Parcel parcel) {
        super("CHAP");
        this.f9262b = (String) C2476p0.m17387i(parcel.readString());
        this.f9263c = parcel.readInt();
        this.f9264d = parcel.readInt();
        this.f9265e = parcel.readLong();
        this.f9266f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f9267g = new AbstractC2153i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9267g[i] = (AbstractC2153i) parcel.readParcelable(AbstractC2153i.class.getClassLoader());
        }
    }

    public C2142d(String str, int i, int i2, long j, long j2, AbstractC2153i[] abstractC2153iArr) {
        super("CHAP");
        this.f9262b = str;
        this.f9263c = i;
        this.f9264d = i2;
        this.f9265e = j;
        this.f9266f = j2;
        this.f9267g = abstractC2153iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2142d.class != obj.getClass()) {
            return false;
        }
        C2142d c2142d = (C2142d) obj;
        return this.f9263c == c2142d.f9263c && this.f9264d == c2142d.f9264d && this.f9265e == c2142d.f9265e && this.f9266f == c2142d.f9266f && C2476p0.m17401b(this.f9262b, c2142d.f9262b) && Arrays.equals(this.f9267g, c2142d.f9267g);
    }

    public int hashCode() {
        int i = (((((((527 + this.f9263c) * 31) + this.f9264d) * 31) + ((int) this.f9265e)) * 31) + ((int) this.f9266f)) * 31;
        String str = this.f9262b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9262b);
        parcel.writeInt(this.f9263c);
        parcel.writeInt(this.f9264d);
        parcel.writeLong(this.f9265e);
        parcel.writeLong(this.f9266f);
        parcel.writeInt(this.f9267g.length);
        for (AbstractC2153i abstractC2153i : this.f9267g) {
            parcel.writeParcelable(abstractC2153i, 0);
        }
    }
}
