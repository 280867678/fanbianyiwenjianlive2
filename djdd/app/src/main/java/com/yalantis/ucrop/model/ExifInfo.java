package com.yalantis.ucrop.model;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class ExifInfo {
    private int mExifDegrees;
    private int mExifOrientation;
    private int mExifTranslation;

    public ExifInfo(int i2, int i3, int i4) {
        this.mExifOrientation = i2;
        this.mExifDegrees = i3;
        this.mExifTranslation = i4;
    }

    /* renamed from: ًًًًًًًٌٍٍَََِّّّْْْْْْٜٟٕٕٜٕٚٙٛٙٚٙ٘ٔٙٓٚ  reason: not valid java name and contains not printable characters */
    private static String m5286(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19139));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47972));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46921));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَُُُِِِِّْْْْٟٟٕٜٟٕٙٚٙٛٓٗٙٞٝٞٝ٘ٝٓٞٗ  reason: not valid java name and contains not printable characters */
    private static int m5287(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1356166685;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ExifInfo.class != obj.getClass()) {
            return false;
        }
        ExifInfo exifInfo = (ExifInfo) obj;
        return this.mExifOrientation == exifInfo.mExifOrientation && this.mExifDegrees == exifInfo.mExifDegrees && this.mExifTranslation == exifInfo.mExifTranslation;
    }

    public int getExifDegrees() {
        return this.mExifDegrees;
    }

    public int getExifOrientation() {
        return this.mExifOrientation;
    }

    public int getExifTranslation() {
        return this.mExifTranslation;
    }

    public int hashCode() {
        return (((this.mExifOrientation * 31) + this.mExifDegrees) * 31) + this.mExifTranslation;
    }

    public void setExifDegrees(int i2) {
        this.mExifDegrees = i2;
    }

    public void setExifOrientation(int i2) {
        this.mExifOrientation = i2;
    }

    public void setExifTranslation(int i2) {
        this.mExifTranslation = i2;
    }
}
