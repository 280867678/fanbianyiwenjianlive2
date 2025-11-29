package p063c.p118i.p119a.p120a.p142k2.p144j;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.k2.j.a */
/* loaded from: classes.dex */
public final class C2124a implements C2110a.AbstractC2112b {

    /* renamed from: c */
    public final String f9226c;

    /* renamed from: d */
    public final String f9227d;

    /* renamed from: e */
    public final long f9228e;

    /* renamed from: f */
    public final long f9229f;

    /* renamed from: g */
    public final byte[] f9230g;

    /* renamed from: h */
    private int f9231h;

    /* renamed from: a */
    private static final C2521v0 f9224a = new C2521v0.C2523b().m17007e0("application/id3").m17038E();

    /* renamed from: b */
    private static final C2521v0 f9225b = new C2521v0.C2523b().m17007e0("application/x-scte35").m17038E();
    public static final Parcelable.Creator<C2124a> CREATOR = new C2125a();

    /* renamed from: c.i.a.a.k2.j.a$a */
    /* loaded from: classes.dex */
    class C2125a implements Parcelable.Creator<C2124a> {
        C2125a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2124a createFromParcel(Parcel parcel) {
            return new C2124a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2124a[] newArray(int i) {
            return new C2124a[i];
        }
    }

    C2124a(Parcel parcel) {
        this.f9226c = (String) C2476p0.m17387i(parcel.readString());
        this.f9227d = (String) C2476p0.m17387i(parcel.readString());
        this.f9228e = parcel.readLong();
        this.f9229f = parcel.readLong();
        this.f9230g = (byte[]) C2476p0.m17387i(parcel.createByteArray());
    }

    public C2124a(String str, String str2, long j, long j2, byte[] bArr) {
        this.f9226c = str;
        this.f9227d = str2;
        this.f9228e = j;
        this.f9229f = j2;
        this.f9230g = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2124a.class != obj.getClass()) {
            return false;
        }
        C2124a c2124a = (C2124a) obj;
        return this.f9228e == c2124a.f9228e && this.f9229f == c2124a.f9229f && C2476p0.m17401b(this.f9226c, c2124a.f9226c) && C2476p0.m17401b(this.f9227d, c2124a.f9227d) && Arrays.equals(this.f9230g, c2124a.f9230g);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: f */
    public C2521v0 mo11870f() {
        String str = this.f9226c;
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
                return f9225b;
            case 1:
            case 2:
                return f9224a;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f9231h == 0) {
            String str = this.f9226c;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f9227d;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f9228e;
            long j2 = this.f9229f;
            this.f9231h = ((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f9230g);
        }
        return this.f9231h;
    }

    public String toString() {
        String str = this.f9226c;
        long j = this.f9229f;
        long j2 = this.f9228e;
        String str2 = this.f9227d;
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
        parcel.writeString(this.f9226c);
        parcel.writeString(this.f9227d);
        parcel.writeLong(this.f9228e);
        parcel.writeLong(this.f9229f);
        parcel.writeByteArray(this.f9230g);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.C2110a.AbstractC2112b
    /* renamed from: z */
    public byte[] mo11869z() {
        if (mo11870f() != null) {
            return this.f9230g;
        }
        return null;
    }
}
