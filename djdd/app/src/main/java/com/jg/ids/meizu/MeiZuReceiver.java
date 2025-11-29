package com.jg.ids.meizu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MeiZuReceiver extends BroadcastReceiver {
    /* renamed from: ًًًٌٍَُُِّّّٕٖٟٟٕٕٖٓٚٞٚٙٝٚٛٛٔٔٙٙٞٚٙٗٞٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m4523(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1124537280;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍَُُُُِِْْْْٖٟٕٜٕٖٕٜٖٝٗٝٞٞٚٚٔٝٙٛٛٙٙ  reason: not valid java name and contains not printable characters */
    private static String m4524(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54445));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11712));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12698));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (context != null && intent != null) {
            try {
                int intExtra = intent.getIntExtra(m4524("퓂ⶰㇿﾑ퓤ⶤ㇔ﾐ퓙ⶩㇼﾆ퓫ⶬㇻﾘ").intern(), 0);
                if (intExtra != 1 ? intExtra != 2 || ((stringArrayListExtra = intent.getStringArrayListExtra(m4524("퓂ⶰㇿﾑ퓤ⶤ㇊ﾞ퓎ⶫㇻﾘ퓈ⶌㇳﾌ퓙").intern())) != null && stringArrayListExtra.contains(context.getPackageName())) : TextUtils.equals(intent.getStringExtra(m4524("퓂ⶰㇿﾑ퓤ⶤ㇊ﾞ퓎ⶫㇻﾘ퓈").intern()), context.getPackageName())) {
                    String stringExtra = intent.getStringExtra(m4524("퓂ⶰㇿﾑ퓤ⶤ㇎ﾆ퓝ⶥ").intern());
                    if (m4524("퓌ⶡㇳﾛ").intern().equals(stringExtra)) {
                        a.a().a(2);
                    } else if (m4524("퓛ⶡㇳﾛ").intern().equals(stringExtra)) {
                        a.a().a(1);
                    } else if (m4524("퓂ⶡㇳﾛ").intern().equals(stringExtra)) {
                        a.a().a(0);
                    }
                }
            } catch (Throwable th) {
            }
        }
    }
}
