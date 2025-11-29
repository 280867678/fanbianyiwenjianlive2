package com.yanzhenjie.permission.i;

import android.content.Context;
import android.net.sip.SipManager;
import android.net.sip.SipProfile;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SipTest.java */
/* loaded from: classes.dex */
class q implements m {

    /* renamed from: a  reason: collision with root package name */
    private Context f6153a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Context context) {
        this.f6153a = context;
    }

    /* renamed from: ًََُُُُِِّّّْٕٕٟٟٟٖٛٓٙٙٚٗٚٞٝٙٚٓٓٛٚٚ٘ٗٓٗٚ  reason: not valid java name and contains not printable characters */
    private static String m5460(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28101));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7882));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2753));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍََُُِِْٖٟٜٖٟٕٟٕٛٛٔٝٙٔٞٙ٘ٝ٘ٝ٘ٝٛٗ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m5461(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 224272430;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        SipManager newInstance;
        if (!SipManager.isApiSupported(this.f6153a) || (newInstance = SipManager.newInstance(this.f6153a)) == null) {
            return true;
        }
        SipProfile.Builder builder = new SipProfile.Builder(m5460("涕ắળﾒ涬ẹલﾖ涪Ấ").intern(), m5460("淴Ỹ\u0af6\uffd1淵Ụ૱\uffd1淴").intern());
        builder.setPassword(m5460("涵ẫલﾌ液ấળﾛ").intern());
        SipProfile build = builder.build();
        newInstance.open(build);
        newInstance.close(build.getUriString());
        return true;
    }
}
