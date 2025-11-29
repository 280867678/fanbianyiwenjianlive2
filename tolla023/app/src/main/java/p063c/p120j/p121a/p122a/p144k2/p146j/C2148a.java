package p063c.p120j.p121a.p122a.p144k2.p146j;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.k2.j.a */
/* loaded from: classes.dex */
public final class C2148a implements C2134a.AbstractC2136b {

    /* renamed from: c */
    public final String f9254c;

    /* renamed from: d */
    public final String f9255d;

    /* renamed from: e */
    public final long f9256e;

    /* renamed from: f */
    public final long f9257f;

    /* renamed from: g */
    public final byte[] f9258g;

    /* renamed from: h */
    private int f9259h;

    /* renamed from: a */
    private static final C2545v0 f9252a = new C2545v0.C2547b().m18014e0("application/id3").m18045E();

    /* renamed from: b */
    private static final C2545v0 f9253b = new C2545v0.C2547b().m18014e0("application/x-scte35").m18045E();
    public static final Parcelable.Creator<C2148a> CREATOR = new C2149a();

    /* renamed from: c.j.a.a.k2.j.a$a */
    /* loaded from: classes.dex */
    class C2149a implements Parcelable.Creator<C2148a> {
        C2149a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2148a createFromParcel(Parcel parcel) {
            return new C2148a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2148a[] newArray(int i) {
            return new C2148a[i];
        }
    }

    C2148a(Parcel parcel) {
        this.f9254c = (String) C2500p0.m18394i(parcel.readString());
        this.f9255d = (String) C2500p0.m18394i(parcel.readString());
        this.f9256e = parcel.readLong();
        this.f9257f = parcel.readLong();
        this.f9258g = (byte[]) C2500p0.m18394i(parcel.createByteArray());
    }

    public C2148a(String str, String str2, long j, long j2, byte[] bArr) {
        this.f9254c = str;
        this.f9255d = str2;
        this.f9256e = j;
        this.f9257f = j2;
        this.f9258g = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2148a.class != obj.getClass()) {
            return false;
        }
        C2148a c2148a = (C2148a) obj;
        return this.f9256e == c2148a.f9256e && this.f9257f == c2148a.f9257f && C2500p0.m18408b(this.f9254c, c2148a.f9254c) && C2500p0.m18408b(this.f9255d, c2148a.f9255d) && Arrays.equals(this.f9258g, c2148a.f9258g);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: f */
    public C2545v0 mo12780f() {
        String str = this.f9254c;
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
                return f9253b;
            case 1:
            case 2:
                return f9252a;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f9259h == 0) {
            String str = this.f9254c;
            int i = 0;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f9255d;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.f9256e;
            long j2 = this.f9257f;
            this.f9259h = ((((((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f9258g);
        }
        return this.f9259h;
    }

    public String toString() {
        String str = this.f9254c;
        long j = this.f9257f;
        long j2 = this.f9256e;
        String str2 = this.f9255d;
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
        parcel.writeString(this.f9254c);
        parcel.writeString(this.f9255d);
        parcel.writeLong(this.f9256e);
        parcel.writeLong(this.f9257f);
        parcel.writeByteArray(this.f9258g);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.C2134a.AbstractC2136b
    /* renamed from: z */
    public byte[] mo12779z() {
        if (mo12780f() != null) {
            return this.f9258g;
        }
        return null;
    }
}
