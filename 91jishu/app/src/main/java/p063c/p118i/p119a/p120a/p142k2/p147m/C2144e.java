package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.e */
/* loaded from: classes.dex */
public final class C2144e extends AbstractC2153i {
    public static final Parcelable.Creator<C2144e> CREATOR = new C2145a();

    /* renamed from: b */
    public final String f9268b;

    /* renamed from: c */
    public final boolean f9269c;

    /* renamed from: d */
    public final boolean f9270d;

    /* renamed from: e */
    public final String[] f9271e;

    /* renamed from: f */
    private final AbstractC2153i[] f9272f;

    /* renamed from: c.i.a.a.k2.m.e$a */
    /* loaded from: classes.dex */
    class C2145a implements Parcelable.Creator<C2144e> {
        C2145a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2144e createFromParcel(Parcel parcel) {
            return new C2144e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2144e[] newArray(int i) {
            return new C2144e[i];
        }
    }

    C2144e(Parcel parcel) {
        super("CTOC");
        this.f9268b = (String) C2476p0.m17387i(parcel.readString());
        boolean z = true;
        this.f9269c = parcel.readByte() != 0;
        this.f9270d = parcel.readByte() == 0 ? false : z;
        this.f9271e = (String[]) C2476p0.m17387i(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f9272f = new AbstractC2153i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9272f[i] = (AbstractC2153i) parcel.readParcelable(AbstractC2153i.class.getClassLoader());
        }
    }

    public C2144e(String str, boolean z, boolean z2, String[] strArr, AbstractC2153i[] abstractC2153iArr) {
        super("CTOC");
        this.f9268b = str;
        this.f9269c = z;
        this.f9270d = z2;
        this.f9271e = strArr;
        this.f9272f = abstractC2153iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2144e.class != obj.getClass()) {
            return false;
        }
        C2144e c2144e = (C2144e) obj;
        return this.f9269c == c2144e.f9269c && this.f9270d == c2144e.f9270d && C2476p0.m17401b(this.f9268b, c2144e.f9268b) && Arrays.equals(this.f9271e, c2144e.f9271e) && Arrays.equals(this.f9272f, c2144e.f9272f);
    }

    public int hashCode() {
        int i = (((527 + (this.f9269c ? 1 : 0)) * 31) + (this.f9270d ? 1 : 0)) * 31;
        String str = this.f9268b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9268b);
        parcel.writeByte(this.f9269c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9270d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f9271e);
        parcel.writeInt(this.f9272f.length);
        for (AbstractC2153i abstractC2153i : this.f9272f) {
            parcel.writeParcelable(abstractC2153i, 0);
        }
    }
}
