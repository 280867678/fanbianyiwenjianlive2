package com.duoduo.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;

/* loaded from: classes.dex */
public class DuoDownloadReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static SparseArray<String> f4751a = new SparseArray<>();

    public static void a(int i2, String str) {
        f4751a.append(i2, str);
    }

    /* renamed from: ًًٌٌٍََُُِِّّْْٕٖٖٕٙٓ٘٘ٛٛ٘ٝٝٚٓٗٓٞٚٙٞٞٞ٘٘  reason: not valid java name and contains not printable characters */
    private static String m3865(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7072));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47065));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20065));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََََُِّّْْٜٟٕٟٜٜٖٟٖٛ٘ٛٔٓٗٗٗٝٙٚٞٗٓٔٗ  reason: not valid java name and contains not printable characters */
    private static int m3866(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-226702839);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a.b(m3865("ᯌ랡丑ﾒᯏ랶丏").intern(), m3865("ᯒ랼丂ﾚᯉ랯丄ﾍᮀ랮与ﾍᯋ랰丏ﾘ").intern());
        int longExtra = (int) intent.getLongExtra(m3865("ᯅ랡丕ﾍᯁ랆丅ﾐᯗ랷不ﾐᯁ랽举ﾖᯄ").intern(), 0L);
        String str = f4751a.get(longExtra);
        if (!k0.e(str)) {
            l0.a(new File(str));
        }
        f4751a.remove(longExtra);
    }
}
