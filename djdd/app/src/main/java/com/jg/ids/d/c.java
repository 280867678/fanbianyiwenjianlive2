package com.jg.ids.d;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ String f5444a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f5445b;

    /* renamed from: ًًٌٌٍٍٍَُُِِِِِِّْٖٜٜٕٟٜٕٕٓٙٔٝٗٝٗٓٛٛٙٙٓٗ  reason: not valid java name and contains not printable characters */
    private static String m4489(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43664));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43423));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60384));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍَُُُِّّّّّْْْٜٜٖٖٜٕٔٚٝٗٚٚٙٚٗٙٝٓٚٔٞٛ٘ٝٗ  reason: not valid java name and contains not printable characters */
    private static int m4490(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 78959124;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar, String str) {
        this.f5445b = aVar;
        this.f5444a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5445b.b(this.f5444a);
    }
}
