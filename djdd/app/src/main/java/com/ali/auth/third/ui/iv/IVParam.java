package com.ali.auth.third.ui.iv;

import android.os.Parcel;
import android.os.Parcelable;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class IVParam implements Parcelable {
    public static final Parcelable.Creator<IVParam> CREATOR = new Parcelable.Creator<IVParam>() { // from class: com.ali.auth.third.ui.iv.IVParam.1
        /* renamed from: ًًٌَُِِِّّّّْْْٖٟٜٜٖٕ٘ٚٗٞٗٚٗٙٗ٘ٗٙ٘ٛٛٙٚٛٗ  reason: not valid java name and contains not printable characters */
        private static int m448(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-445191012);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَََُِِِِّْٖٖٜٖٕٖٜٚ٘ٙٗٗٔٗٓٓٓٓٔٛٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m449(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 53570));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48485));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31196));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: a */
        public IVParam createFromParcel(Parcel parcel) {
            return new IVParam(parcel);
        }

        /* renamed from: a */
        public IVParam[] newArray(int i2) {
            return new IVParam[i2];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public String f1181a;

    /* renamed from: b  reason: collision with root package name */
    public String f1182b;

    /* renamed from: c  reason: collision with root package name */
    public String f1183c;

    /* renamed from: d  reason: collision with root package name */
    public String f1184d;

    /* renamed from: e  reason: collision with root package name */
    public String f1185e;

    /* renamed from: f  reason: collision with root package name */
    public String f1186f;

    /* renamed from: g  reason: collision with root package name */
    public String f1187g;

    /* renamed from: h  reason: collision with root package name */
    public String f1188h;

    public IVParam() {
    }

    protected IVParam(Parcel parcel) {
        this.f1181a = parcel.readString();
        this.f1182b = parcel.readString();
        this.f1183c = parcel.readString();
        this.f1184d = parcel.readString();
        this.f1185e = parcel.readString();
        this.f1186f = parcel.readString();
        this.f1187g = parcel.readString();
        this.f1188h = parcel.readString();
    }

    /* renamed from: ًًًٍََُُُِِِِِِّْٖٕٕٔٚٓٙٔٙٚٛٔ٘ٓٔٔٗٓٞٗٔٙٞ  reason: not valid java name and contains not printable characters */
    private static String m446(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14257));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45316));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40095));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍَََُِِّْْْْٖٜٟٜٕٜٕٟٖٟٛٞٞٞ٘ٓ٘ٛٞٛٙٓٙ٘ٝٗ  reason: not valid java name and contains not printable characters */
    private static int m447(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1975300740;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1181a);
        parcel.writeString(this.f1182b);
        parcel.writeString(this.f1183c);
        parcel.writeString(this.f1184d);
        parcel.writeString(this.f1185e);
        parcel.writeString(this.f1186f);
        parcel.writeString(this.f1187g);
        parcel.writeString(this.f1188h);
    }
}
