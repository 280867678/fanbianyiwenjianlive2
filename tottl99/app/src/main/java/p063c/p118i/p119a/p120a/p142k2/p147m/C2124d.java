package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.d */
/* loaded from: classes.dex */
public final class C2124d extends AbstractC2135i {
    public static final Parcelable.Creator<C2124d> CREATOR = new C2125a();

    /* renamed from: b */
    public final String f9256b;

    /* renamed from: c */
    public final int f9257c;

    /* renamed from: d */
    public final int f9258d;

    /* renamed from: e */
    public final long f9259e;

    /* renamed from: f */
    public final long f9260f;

    /* renamed from: g */
    private final AbstractC2135i[] f9261g;

    /* renamed from: c.i.a.a.k2.m.d$a */
    /* loaded from: classes.dex */
    class C2125a implements Parcelable.Creator<C2124d> {
        C2125a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2124d createFromParcel(Parcel parcel) {
            return new C2124d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2124d[] newArray(int i) {
            return new C2124d[i];
        }
    }

    C2124d(Parcel parcel) {
        super("CHAP");
        this.f9256b = (String) C2458p0.m11962i(parcel.readString());
        this.f9257c = parcel.readInt();
        this.f9258d = parcel.readInt();
        this.f9259e = parcel.readLong();
        this.f9260f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f9261g = new AbstractC2135i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9261g[i] = (AbstractC2135i) parcel.readParcelable(AbstractC2135i.class.getClassLoader());
        }
    }

    public C2124d(String str, int i, int i2, long j, long j2, AbstractC2135i[] abstractC2135iArr) {
        super("CHAP");
        this.f9256b = str;
        this.f9257c = i;
        this.f9258d = i2;
        this.f9259e = j;
        this.f9260f = j2;
        this.f9261g = abstractC2135iArr;
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2124d.class != obj.getClass()) {
            return false;
        }
        C2124d c2124d = (C2124d) obj;
        return this.f9257c == c2124d.f9257c && this.f9258d == c2124d.f9258d && this.f9259e == c2124d.f9259e && this.f9260f == c2124d.f9260f && C2458p0.m11948b(this.f9256b, c2124d.f9256b) && Arrays.equals(this.f9261g, c2124d.f9261g);
    }

    public int hashCode() {
        int i = (((((((527 + this.f9257c) * 31) + this.f9258d) * 31) + ((int) this.f9259e)) * 31) + ((int) this.f9260f)) * 31;
        String str = this.f9256b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9256b);
        parcel.writeInt(this.f9257c);
        parcel.writeInt(this.f9258d);
        parcel.writeLong(this.f9259e);
        parcel.writeLong(this.f9260f);
        parcel.writeInt(this.f9261g.length);
        for (AbstractC2135i abstractC2135i : this.f9261g) {
            parcel.writeParcelable(abstractC2135i, 0);
        }
    }
}
