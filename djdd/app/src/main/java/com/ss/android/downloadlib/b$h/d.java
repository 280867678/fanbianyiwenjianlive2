package com.ss.android.downloadlib.b$h;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: DownloadInstallInfo.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f5609a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static int f5610b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static int f5611c = 2;

    /* renamed from: d  reason: collision with root package name */
    private int f5612d = f5609a;

    /* renamed from: e  reason: collision with root package name */
    private long f5613e = 0;

    /* renamed from: f  reason: collision with root package name */
    private JSONObject f5614f = null;

    /* renamed from: g  reason: collision with root package name */
    private int f5615g = 0;

    /* renamed from: h  reason: collision with root package name */
    private String f5616h = "";

    /* renamed from: i  reason: collision with root package name */
    private String f5617i = "";

    /* renamed from: ًًٌٍٍََُِِّْْْْٖٟٕٖٕٜٜٟٜٟٚٓٝٚٗٗٔٓٔٙ٘ٔٔٞ٘  reason: not valid java name and contains not printable characters */
    private static String m4730(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30482));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41456));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21480));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَُِِِِّْٜٖٕٜٕٟٚٛٙٚٞٗٛٗ٘ٗٓٚٞٓٝٝٞٗٛ٘٘ٓٛ  reason: not valid java name and contains not printable characters */
    private static int m4731(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1636369011;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean a() {
        return this.f5612d == f5610b;
    }

    public d a(int i2) {
        this.f5612d = i2;
        return this;
    }
}
