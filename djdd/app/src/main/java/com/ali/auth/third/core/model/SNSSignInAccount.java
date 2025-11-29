package com.ali.auth.third.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class SNSSignInAccount implements Parcelable {
    public static final Parcelable.Creator<SNSSignInAccount> CREATOR = new Parcelable.Creator<SNSSignInAccount>() { // from class: com.ali.auth.third.core.model.SNSSignInAccount.1
        /* renamed from: ًًٌٌٌٍٍٍَََِِِِّْٟٜٖٕٟٖٟٟٖٖ٘ٝٗٗٚٓٗٝٛٙٞٞٔ  reason: not valid java name and contains not printable characters */
        private static String m98(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10043));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16615));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55970));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍََََُِّْْْْٜٟٖٖٟٟٜٖٙٞٗٛٝٞ٘ٗٗٛٗٔٙٚ  reason: not valid java name and contains not printable characters */
        private static int m99(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2114285080);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public SNSSignInAccount createFromParcel(Parcel parcel) {
            return new SNSSignInAccount(parcel);
        }

        /* renamed from: a */
        public SNSSignInAccount[] newArray(int i2) {
            return new SNSSignInAccount[i2];
        }
    };
    public String app_id;
    public String company;
    public String countryAbbr;
    public String countryFullName;
    public String email;
    public String firstName;
    public String lastName;
    public boolean neetBindExpressOpenId;
    public int site;
    public String snsType;
    public String token;
    public String trustOpenId;
    public String userId;

    public SNSSignInAccount() {
    }

    protected SNSSignInAccount(Parcel parcel) {
        this.snsType = parcel.readString();
        this.userId = parcel.readString();
        this.token = parcel.readString();
        this.email = parcel.readString();
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.company = parcel.readString();
        this.countryFullName = parcel.readString();
        this.countryAbbr = parcel.readString();
    }

    /* renamed from: ًٌٌٍَُِِِّّْْٕٕٖٟٜٖٖٟٟٟٛٛٛٔ٘ٞٚ٘ٞٝٔٝٓ٘ٛٛٝ  reason: not valid java name and contains not printable characters */
    private static int m96(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1374961463);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍَََُُُُِِِّْٜٕٖٕٟٜٕٜٛٗٞٙٞٗٗٔٔٞٛٚٛٞٚ  reason: not valid java name and contains not printable characters */
    private static String m97(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16063));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37446));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42733));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return m97("㻬鈈ꚾﾬ㻖鈡ꚃﾶ㻑鈇Ꚏﾜ㻐鈳ꚃﾋ㻄鈵ꚃﾌ㻫鈿\ua69dﾚ㺂鉡").intern() + this.snsType + '\'' + m97("㺓鉦\ua698ﾌ㻚鈴ꚤﾛ㺂鉡").intern() + this.userId + '\'' + m97("㺓鉦\ua699ﾐ㻔鈣ꚃￂ㺘").intern() + this.token + '\'' + m97("㺓鉦Ꚉﾒ㻞鈯ꚁￂ㺘").intern() + this.email + '\'' + m97("㺓鉦ꚋﾖ㻍鈵\ua699ﾱ㻞鈫Ꚉￂ㺘").intern() + this.firstName + '\'' + m97("㺓鉦ꚁﾞ㻌鈲ꚣﾞ㻒鈣ꛐ\uffd8").intern() + this.lastName + '\'' + m97("㺓鉦Ꚏﾐ㻒鈶Ꚍﾑ㻆鉻ꛊ").intern() + this.company + '\'' + m97("㺓鉦Ꚏﾐ㻊鈨\ua699ﾍ㻆鈀\ua698ﾓ㻓鈈Ꚍﾒ㻚鉻ꛊ").intern() + this.countryFullName + '\'' + m97("㺓鉦Ꚏﾐ㻊鈨\ua699ﾍ㻆鈇ꚏﾝ㻍鉻ꛊ").intern() + this.countryAbbr + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.snsType);
        parcel.writeString(this.userId);
        parcel.writeString(this.token);
        parcel.writeString(this.email);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.company);
        parcel.writeString(this.countryFullName);
        parcel.writeString(this.countryAbbr);
    }
}
