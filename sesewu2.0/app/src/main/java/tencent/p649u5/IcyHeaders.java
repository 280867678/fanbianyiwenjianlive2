package tencent.p649u5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.u5.b */
/* loaded from: classes.dex */
public final class IcyHeaders implements Metadata.AbstractC4477b {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new C5559a();

    /* renamed from: a */
    public final int f21044a;

    /* renamed from: b */
    public final String f21045b;

    /* renamed from: c */
    public final String f21046c;

    /* renamed from: d */
    public final String f21047d;

    /* renamed from: e */
    public final boolean f21048e;

    /* renamed from: f */
    public final int f21049f;

    /* compiled from: IcyHeaders.java */
    /* renamed from: tencent.u5.b$a */
    /* loaded from: classes.dex */
    public class C5559a implements Parcelable.Creator<IcyHeaders> {
        @Override // android.os.Parcelable.Creator
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public IcyHeaders[] newArray(int i) {
            return new IcyHeaders[i];
        }
    }

    public IcyHeaders(int i, String str, String str2, String str3, boolean z, int i2) {
        C5817h0.m2460f(i2 == -1 || i2 > 0);
        this.f21044a = i;
        this.f21045b = str;
        this.f21046c = str2;
        this.f21047d = str3;
        this.f21048e = z;
        this.f21049f = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p649u5.IcyHeaders m3127a(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p649u5.IcyHeaders.m3127a(java.util.Map):tencent.u5.b");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders bVar = (IcyHeaders) obj;
        return this.f21044a == bVar.f21044a && C6958m0.m628a(this.f21045b, bVar.f21045b) && C6958m0.m628a(this.f21046c, bVar.f21046c) && C6958m0.m628a(this.f21047d, bVar.f21047d) && this.f21048e == bVar.f21048e && this.f21049f == bVar.f21049f;
    }

    public int hashCode() {
        int i = (527 + this.f21044a) * 31;
        String str = this.f21045b;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21046c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f21047d;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((((hashCode2 + i2) * 31) + (this.f21048e ? 1 : 0)) * 31) + this.f21049f;
    }

    public String toString() {
        String str = this.f21046c;
        String str2 = this.f21045b;
        int i = this.f21044a;
        int i2 = this.f21049f;
        StringBuilder R = outline.m3648R(outline.m3657I(str2, outline.m3657I(str, 80)), "IcyHeaders: name=\"", str, "\", genre=\"", str2);
        R.append("\", bitrate=");
        R.append(i);
        R.append(", metadataInterval=");
        R.append(i2);
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f21044a);
        parcel.writeString(this.f21045b);
        parcel.writeString(this.f21046c);
        parcel.writeString(this.f21047d);
        boolean z = this.f21048e;
        int i2 = C6958m0.f26345a;
        parcel.writeInt(z ? 1 : 0);
        parcel.writeInt(this.f21049f);
    }

    public IcyHeaders(Parcel parcel) {
        this.f21044a = parcel.readInt();
        this.f21045b = parcel.readString();
        this.f21046c = parcel.readString();
        this.f21047d = parcel.readString();
        int i = C6958m0.f26345a;
        this.f21048e = parcel.readInt() != 0;
        this.f21049f = parcel.readInt();
    }
}
