package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.l */
/* loaded from: classes.dex */
public final class C2140l extends AbstractC2135i {
    public static final Parcelable.Creator<C2140l> CREATOR = new C2141a();

    /* renamed from: b */
    public final String f9288b;

    /* renamed from: c */
    public final byte[] f9289c;

    /* renamed from: c.i.a.a.k2.m.l$a */
    /* loaded from: classes.dex */
    class C2141a implements Parcelable.Creator<C2140l> {
        C2141a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2140l createFromParcel(Parcel parcel) {
            return new C2140l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2140l[] newArray(int i) {
            return new C2140l[i];
        }
    }

    C2140l(Parcel parcel) {
        super("PRIV");
        this.f9288b = (String) C2458p0.m11962i(parcel.readString());
        this.f9289c = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    public C2140l(String str, byte[] bArr) {
        super("PRIV");
        this.f9288b = str;
        this.f9289c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2140l.class != obj.getClass()) {
            return false;
        }
        C2140l c2140l = (C2140l) obj;
        return C2458p0.m11948b(this.f9288b, c2140l.f9288b) && Arrays.equals(this.f9289c, c2140l.f9289c);
    }

    public int hashCode() {
        String str = this.f9288b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f9289c);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9288b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(": owner=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9288b);
        parcel.writeByteArray(this.f9289c);
    }
}
