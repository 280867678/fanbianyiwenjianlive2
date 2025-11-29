package com.jg.ids.d;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ String f5446a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f5447b;

    /* renamed from: ًٌٌٌٍٍَُُُِِّْْْٕٕٕٟٖٖٜٓٓٗٚ٘ٝٚٚٓٔ٘ٝٓٞٛٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4491(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-869050233);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٍٍَََُُِِِّّّْْٕٕٟٞٝٛٔٝٛٗ٘ٓٞٝٙٙٞٛٙٓ  reason: not valid java name and contains not printable characters */
    private static String m4492(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50809));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57093));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33314));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, String str) {
        this.f5447b = aVar;
        this.f5446a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5447b.a(this.f5446a);
    }
}
