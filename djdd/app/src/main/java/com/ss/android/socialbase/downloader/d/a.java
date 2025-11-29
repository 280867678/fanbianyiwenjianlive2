package com.ss.android.socialbase.downloader.d;

import android.os.Parcel;
import android.os.Parcelable;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.d.a.i.d;

/* compiled from: BaseException.java */
/* loaded from: classes.dex */
public class a extends Exception implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0142a();

    /* renamed from: a  reason: collision with root package name */
    private int f5840a;

    /* renamed from: b  reason: collision with root package name */
    private String f5841b;

    /* compiled from: BaseException.java */
    /* renamed from: com.ss.android.socialbase.downloader.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0142a implements Parcelable.Creator<a> {
        C0142a() {
        }

        /* renamed from: ًًٌٍٍََََُُُِِّْٖٜٖٕٕٟٟٜٕٗٛٔٗٚٝٝٝٝٚٛ٘ٝٓ٘  reason: not valid java name and contains not printable characters */
        private static String m4976(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60386));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49710));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64428));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍَُُُُِِِِْْٖٟٜٜٕٕٟٟٙٓٙٛٚٝٞٔٝٝٛٔٙٗ٘  reason: not valid java name and contains not printable characters */
        private static int m4977(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1832833358);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* renamed from: a */
        public a[] newArray(int i2) {
            return new a[i2];
        }
    }

    public a() {
    }

    /* renamed from: ٌٌٌٍََُِِّّّْْٜٟٟٞٛٓٔٙٝٙٗٝٛٙٛٞٛٝٚٛٝٓ٘ٔٝٚ  reason: not valid java name and contains not printable characters */
    private static String m4974(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56279));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24863));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29571));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍََََُِْْْٜٜٕٕٕٕٜٜٕٕٚٚٝٔ٘ٔٚٚٙ٘ٞٝٛٚٓ  reason: not valid java name and contains not printable characters */
    private static int m4975(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1868815086);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(String str) {
        this.f5841b = str;
    }

    public String b() {
        return this.f5841b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f5840a);
        parcel.writeString(this.f5841b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(int r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "\udb8c慻玮ﾚ\udbaf慂玹"
            java.lang.String r1 = m4974(r1)
            java.lang.String r1 = r1.intern()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r2.f5841b = r4
            r2.f5840a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.d.a.<init>(int, java.lang.String):void");
    }

    public void a(Parcel parcel) {
        this.f5840a = parcel.readInt();
        this.f5841b = parcel.readString();
    }

    public int a() {
        return this.f5840a;
    }

    public a(int i2, Throwable th) {
        this(i2, d.g(th));
    }

    protected a(Parcel parcel) {
        a(parcel);
    }
}
