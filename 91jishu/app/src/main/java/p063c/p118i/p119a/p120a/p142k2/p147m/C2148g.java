package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.m.g */
/* loaded from: classes.dex */
public final class C2148g extends AbstractC2153i {
    public static final Parcelable.Creator<C2148g> CREATOR = new C2149a();

    /* renamed from: b */
    public final String f9276b;

    /* renamed from: c */
    public final String f9277c;

    /* renamed from: d */
    public final String f9278d;

    /* renamed from: e */
    public final byte[] f9279e;

    /* renamed from: c.i.a.a.k2.m.g$a */
    /* loaded from: classes.dex */
    class C2149a implements Parcelable.Creator<C2148g> {
        C2149a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2148g createFromParcel(Parcel parcel) {
            return new C2148g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2148g[] newArray(int i) {
            return new C2148g[i];
        }
    }

    C2148g(Parcel parcel) {
        super("GEOB");
        this.f9276b = (String) C2476p0.m17387i(parcel.readString());
        this.f9277c = (String) C2476p0.m17387i(parcel.readString());
        this.f9278d = (String) C2476p0.m17387i(parcel.readString());
        this.f9279e = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    public C2148g(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f9276b = str;
        this.f9277c = str2;
        this.f9278d = str3;
        this.f9279e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2148g.class != obj.getClass()) {
            return false;
        }
        C2148g c2148g = (C2148g) obj;
        return C2476p0.m17401b(this.f9276b, c2148g.f9276b) && C2476p0.m17401b(this.f9277c, c2148g.f9277c) && C2476p0.m17401b(this.f9278d, c2148g.f9278d) && Arrays.equals(this.f9279e, c2148g.f9279e);
    }

    public int hashCode() {
        String str = this.f9276b;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9277c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9278d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + Arrays.hashCode(this.f9279e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i
    public String toString() {
        String str = this.f9285a;
        String str2 = this.f9276b;
        String str3 = this.f9277c;
        String str4 = this.f9278d;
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
        parcel.writeString(this.f9276b);
        parcel.writeString(this.f9277c);
        parcel.writeString(this.f9278d);
        parcel.writeByteArray(this.f9279e);
    }
}
