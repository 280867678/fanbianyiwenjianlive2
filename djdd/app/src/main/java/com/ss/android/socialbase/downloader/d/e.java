package com.ss.android.socialbase.downloader.d;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadOutOfSpaceException.java */
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: c  reason: collision with root package name */
    private final long f5844c;

    /* renamed from: d  reason: collision with root package name */
    private final long f5845d;

    public e(long j2, long j3) {
        super(1006, String.format(m4985("⇩郊\ue49bﾜ⇿邚\ue493ﾌ↺郔\ue495ﾋ↺郟\ue494ﾐ⇯郝\ue492\uffdf⇨郟\ue48bﾊ⇳郈\ue49fﾛ↺郉\ue48aﾞ⇹郟\ue4daﾖ⇩邚\ue4c0\uffdf↿郉\ue4daﾝ⇯郎\ue4daﾞ⇬郛\ue493ﾓ⇻郘\ue496ﾚ↺郉\ue48aﾞ⇹郟\ue4daﾖ⇩邚\ue4c0ￚ⇩").intern(), String.valueOf(j3), String.valueOf(j2)));
        this.f5844c = j2;
        this.f5845d = j3;
    }

    /* renamed from: ًًًًٌٍٍَُُُِِّْْٕٜٕٖٟٟٟٚٔ٘ٚٓٞٚٗٛٙ٘ٞٞٛٛ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m4984(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 894975387;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍَََُُِّْْٕٜٕٖٟٜٕٖٕٕٟٜٟٗٓٗٓٓ٘ٔٔٝٓٗ  reason: not valid java name and contains not printable characters */
    private static String m4985(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8602));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37050));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58618));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public long c() {
        return this.f5844c;
    }

    public long d() {
        return this.f5845d;
    }
}
