package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class TTAppDownloadInfo {

    /* renamed from: a  reason: collision with root package name */
    private long f1551a;

    /* renamed from: b  reason: collision with root package name */
    private int f1552b;

    /* renamed from: c  reason: collision with root package name */
    private long f1553c;

    /* renamed from: d  reason: collision with root package name */
    private long f1554d;

    /* renamed from: e  reason: collision with root package name */
    private String f1555e;

    /* renamed from: f  reason: collision with root package name */
    private String f1556f;

    /* renamed from: ًًٌٌٌٌٍٍَِّّْْٜٜٜٕٖٜٖٕٜٖٜٚٙٗٔٙٚٚٚٗٚٞٚٗٙٙ  reason: not valid java name and contains not printable characters */
    private static int m837(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1568365257);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍََََُُِْٜٟٜٖٜٟٜٕٞٗٛٛٗٙٓٗ٘ٝٗٛٛٗٗٞٞٔٚٞ  reason: not valid java name and contains not printable characters */
    private static String m838(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7721));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8260));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12141));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String getAppName() {
        return this.f1556f;
    }

    public long getCurrBytes() {
        return this.f1554d;
    }

    public String getFileName() {
        return this.f1555e;
    }

    public long getId() {
        return this.f1551a;
    }

    public int getInternalStatusKey() {
        return this.f1552b;
    }

    public long getTotalBytes() {
        return this.f1553c;
    }

    public void setAppName(String str) {
        this.f1556f = str;
    }

    public void setCurrBytes(long j2) {
        this.f1554d = j2;
    }

    public void setFileName(String str) {
        this.f1555e = str;
    }

    public void setId(long j2) {
        this.f1551a = j2;
    }

    public void setInternalStatusKey(int i2) {
        this.f1552b = i2;
    }

    public void setTotalBytes(long j2) {
        this.f1553c = j2;
    }
}
