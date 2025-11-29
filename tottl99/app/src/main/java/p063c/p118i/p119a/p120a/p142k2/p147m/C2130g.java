package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.g */
/* loaded from: classes.dex */
public final class C2130g extends AbstractC2135i {
    public static final Parcelable.Creator<C2130g> CREATOR = new C2131a();

    /* renamed from: b */
    public final String f9270b;

    /* renamed from: c */
    public final String f9271c;

    /* renamed from: d */
    public final String f9272d;

    /* renamed from: e */
    public final byte[] f9273e;

    /* renamed from: c.i.a.a.k2.m.g$a */
    /* loaded from: classes.dex */
    class C2131a implements Parcelable.Creator<C2130g> {
        C2131a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2130g createFromParcel(Parcel parcel) {
            return new C2130g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2130g[] newArray(int i) {
            return new C2130g[i];
        }
    }

    C2130g(Parcel parcel) {
        super("GEOB");
        this.f9270b = (String) C2458p0.m11962i(parcel.readString());
        this.f9271c = (String) C2458p0.m11962i(parcel.readString());
        this.f9272d = (String) C2458p0.m11962i(parcel.readString());
        this.f9273e = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    public C2130g(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9270b = str;
        this.f9271c = str2;
        this.f9272d = str3;
        this.f9273e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2130g.class != obj.getClass()) {
            return false;
        }
        C2130g c2130g = (C2130g) obj;
        return C2458p0.m11948b(this.f9270b, c2130g.f9270b) && C2458p0.m11948b(this.f9271c, c2130g.f9271c) && C2458p0.m11948b(this.f9272d, c2130g.f9272d) && Arrays.equals(this.f9273e, c2130g.f9273e);
    }

    public int hashCode() {
        String str = this.f9270b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9271c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9272d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f9273e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9270b;
        String str3 = this.f9271c;
        String str4 = this.f9272d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", filename=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9270b);
        parcel.writeString(this.f9271c);
        parcel.writeString(this.f9272d);
        parcel.writeByteArray(this.f9273e);
    }
}
