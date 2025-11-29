package com.ss.android.socialbase.downloader.f;

import android.os.Parcel;
import android.os.Parcelable;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: HttpHeader.java */
/* loaded from: classes.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f5973a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5974b;

    /* compiled from: HttpHeader.java */
    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<e> {
        a() {
        }

        /* renamed from: ًًٍٍٍَُُُُُِِّّْْْٟٖٖٖٜٔٙٙٓٞٗٙٚٗٚٙٞٙٝٔٗٞ  reason: not valid java name and contains not printable characters */
        private static String m5074(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38082));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9123));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52326));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍُِِّّْٟٖٕٖٟٖٕٜٖٕٖٖٟٜٓٝٓٗٚٝٛٚٛٙٛٚٞ٘  reason: not valid java name and contains not printable characters */
        private static int m5075(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 128131697;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        /* renamed from: a */
        public e[] newArray(int i2) {
            return new e[i2];
        }
    }

    public e(String str, String str2) {
        this.f5973a = str;
        this.f5974b = str2;
    }

    /* renamed from: ًٌٌٍٍََُُُِِّّْْْٖٕٕٖٜٟٕٕٝٙٚٛٚٔٞٞٔٓٙٞٔٝٙ  reason: not valid java name and contains not printable characters */
    private static String m5072(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49376));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13871));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61787));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٍٍٍَُِِِِِِّّْٟٗٞ٘ٚٓ٘ٚٝ٘ٓ٘٘٘ٛٙٛٓٞٛ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m5073(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1244868062);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return this.f5973a;
    }

    public String b() {
        return this.f5974b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f5973a);
        parcel.writeString(this.f5974b);
    }

    protected e(Parcel parcel) {
        this.f5973a = parcel.readString();
        this.f5974b = parcel.readString();
    }
}
