package p063c.p118i.p119a.p120a.p142k2.p144j;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.k2.j.a */
/* loaded from: classes.dex */
public final class C2106a implements C2092a.AbstractC2094b {

    /* renamed from: c */
    public final String f9220c;

    /* renamed from: d */
    public final String f9221d;

    /* renamed from: e */
    public final long f9222e;

    /* renamed from: f */
    public final long f9223f;

    /* renamed from: g */
    public final byte[] f9224g;

    /* renamed from: h */
    private int f9225h;

    /* renamed from: a */
    private static final C2503v0 f9218a = new C2503v0.C2505b().mo9076e0("application/id3").mo9050E();

    /* renamed from: b */
    private static final C2503v0 f9219b = new C2503v0.C2505b().mo9076e0("application/x-scte35").mo9050E();
    public static final Parcelable.Creator<C2106a> CREATOR = new C2107a();

    /* renamed from: c.i.a.a.k2.j.a$a */
    /* loaded from: classes.dex */
    class C2107a implements Parcelable.Creator<C2106a> {
        C2107a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2106a createFromParcel(Parcel parcel) {
            return new C2106a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2106a[] newArray(int i) {
            return new C2106a[i];
        }
    }

    C2106a(Parcel parcel) {
        this.f9220c = (String) C2458p0.m11962i(parcel.readString());
        this.f9221d = (String) C2458p0.m11962i(parcel.readString());
        this.f9222e = parcel.readLong();
        this.f9223f = parcel.readLong();
        this.f9224g = (byte[]) C2458p0.m11962i(parcel.createByteArray());
    }

    public C2106a(String str, String str2, long j, long j2, byte[] bArr) {
        this.f9220c = str;
        this.f9221d = str2;
        this.f9222e = j;
        this.f9223f = j2;
        this.f9224g = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2106a.class != obj.getClass()) {
            return false;
        }
        C2106a c2106a = (C2106a) obj;
        return this.f9222e == c2106a.f9222e && this.f9223f == c2106a.f9223f && C2458p0.m11948b(this.f9220c, c2106a.f9220c) && C2458p0.m11948b(this.f9221d, c2106a.f9221d) && Arrays.equals(this.f9224g, c2106a.f9224g);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: f */
    public C2503v0 mo7981f() {
        String str = this.f9220c;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return f9219b;
            case 1:
            case 2:
                return f9218a;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f9225h == 0) {
            String str = this.f9220c;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f9221d;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f9222e;
            long j2 = this.f9223f;
            this.f9225h = ((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f9224g);
        }
        return this.f9225h;
    }

    public String toString() {
        String str = this.f9220c;
        long j = this.f9223f;
        long j2 = this.f9222e;
        String str2 = this.f9221d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(str2).length());
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(j);
        sb.append(", durationMs=");
        sb.append(j2);
        sb.append(", value=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9220c);
        parcel.writeString(this.f9221d);
        parcel.writeLong(this.f9222e);
        parcel.writeLong(this.f9223f);
        parcel.writeByteArray(this.f9224g);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2092a.AbstractC2094b
    /* renamed from: z */
    public byte[] mo7982z() {
        if (mo7981f() != null) {
            return this.f9224g;
        }
        return null;
    }
}
