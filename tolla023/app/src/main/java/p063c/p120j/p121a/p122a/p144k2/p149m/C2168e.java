package p063c.p120j.p121a.p122a.p144k2.p149m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.m.e */
/* loaded from: classes.dex */
public final class C2168e extends AbstractC2177i {
    public static final Parcelable.Creator<C2168e> CREATOR = new C2169a();

    /* renamed from: b */
    public final String f9296b;

    /* renamed from: c */
    public final boolean f9297c;

    /* renamed from: d */
    public final boolean f9298d;

    /* renamed from: e */
    public final String[] f9299e;

    /* renamed from: f */
    private final AbstractC2177i[] f9300f;

    /* renamed from: c.j.a.a.k2.m.e$a */
    /* loaded from: classes.dex */
    class C2169a implements Parcelable.Creator<C2168e> {
        C2169a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2168e createFromParcel(Parcel parcel) {
            return new C2168e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2168e[] newArray(int i) {
            return new C2168e[i];
        }
    }

    C2168e(Parcel parcel) {
        super("CTOC");
        this.f9296b = (String) C2500p0.m18394i(parcel.readString());
        boolean z = true;
        this.f9297c = parcel.readByte() != 0;
        this.f9298d = parcel.readByte() == 0 ? false : z;
        this.f9299e = (String[]) C2500p0.m18394i(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f9300f = new AbstractC2177i[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f9300f[i] = (AbstractC2177i) parcel.readParcelable(AbstractC2177i.class.getClassLoader());
        }
    }

    public C2168e(String str, boolean z, boolean z2, String[] strArr, AbstractC2177i[] abstractC2177iArr) {
        super("CTOC");
        this.f9296b = str;
        this.f9297c = z;
        this.f9298d = z2;
        this.f9299e = strArr;
        this.f9300f = abstractC2177iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2168e.class != obj.getClass()) {
            return false;
        }
        C2168e c2168e = (C2168e) obj;
        return this.f9297c == c2168e.f9297c && this.f9298d == c2168e.f9298d && C2500p0.m18408b(this.f9296b, c2168e.f9296b) && Arrays.equals(this.f9299e, c2168e.f9299e) && Arrays.equals(this.f9300f, c2168e.f9300f);
    }

    public int hashCode() {
        int i = (((527 + (this.f9297c ? 1 : 0)) * 31) + (this.f9298d ? 1 : 0)) * 31;
        String str = this.f9296b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9296b);
        parcel.writeByte(this.f9297c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9298d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f9299e);
        parcel.writeInt(this.f9300f.length);
        for (AbstractC2177i abstractC2177i : this.f9300f) {
            parcel.writeParcelable(abstractC2177i, 0);
        }
    }
}
