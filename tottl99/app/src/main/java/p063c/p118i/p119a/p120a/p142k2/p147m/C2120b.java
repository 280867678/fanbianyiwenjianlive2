package p063c.p118i.p119a.p120a.p142k2.p147m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.m.b */
/* loaded from: classes.dex */
public final class C2120b extends AbstractC2135i {
    public static final Parcelable.Creator<C2120b> CREATOR = new C2121a();

    /* renamed from: b */
    public final String f9251b;

    /* renamed from: c */
    public final String f9252c;

    /* renamed from: d */
    public final int f9253d;

    /* renamed from: e */
    public final byte[] f9254e;

    /* renamed from: c.i.a.a.k2.m.b$a */
    /* loaded from: classes.dex */
    class C2121a implements Parcelable.Creator<C2120b> {
        C2121a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2120b createFromParcel(Parcel parcel) {
            return new C2120b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2120b[] newArray(int i) {
            return new C2120b[i];
        }
    }

    C2120b(Parcel parcel) {
        super("APIC");
        this.f9251b = (String) C2458p0.m11962i(parcel.readString());
        this.f9252c = parcel.readString();
        this.f9253d = parcel.readInt();
        this.f9254e = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    public C2120b(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f9251b = str;
        this.f9252c = str2;
        this.f9253d = i;
        this.f9254e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2120b.class != obj.getClass()) {
            return false;
        }
        C2120b c2120b = (C2120b) obj;
        return this.f9253d == c2120b.f9253d && C2458p0.m11948b(this.f9251b, c2120b.f9251b) && C2458p0.m11948b(this.f9252c, c2120b.f9252c) && Arrays.equals(this.f9254e, c2120b.f9254e);
    }

    public int hashCode() {
        int i = (527 + this.f9253d) * 31;
        String str = this.f9251b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9252c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return ((hashCode + i2) * 31) + Arrays.hashCode(this.f9254e);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i
    public String toString() {
        String str = this.f9279a;
        String str2 = this.f9251b;
        String str3 = this.f9252c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9251b);
        parcel.writeString(this.f9252c);
        parcel.writeInt(this.f9253d);
        parcel.writeByteArray(this.f9254e);
    }
}
