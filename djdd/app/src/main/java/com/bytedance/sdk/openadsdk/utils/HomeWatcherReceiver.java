package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private a f3464a;

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًٌٌٌٍٍٍُُُْْْْْٟٖٟٖٓٗ٘ٞٗٓٗٝٗٗٞ٘ٔٔٞٔٝٝٝٚٙ  reason: not valid java name and contains not printable characters */
        private static String m2401(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18730));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44098));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24092));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍُُُُِّْْْْْٕٕٕٜٖٜٟٜٟٕٟٗٚٚٝٙٔٛٙٙٙٔٓ٘ٝٛ  reason: not valid java name and contains not printable characters */
        private static int m2402(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-547640881);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void A();

        void B();
    }

    /* renamed from: ًًًًٌٌٌٌٌٌٍٍَُُُِّّْٟٜٖٟٟٜٕٜٟٝ٘ٚٗٛٚٙٗٗٚٗ  reason: not valid java name and contains not printable characters */
    private static int m2399(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-821708698);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍٍَََِِِّّّّّْْٜٖٜٜٕٟٟٜٞٔ٘ٚ٘ٙٙ٘ٞٓٝ  reason: not valid java name and contains not printable characters */
    private static String m2400(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1418));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16610));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61429));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(a aVar) {
        this.f3464a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            String intern = m2400("ׂ䂍\uef98ﾚט䂇\uef96ﾚף䂔\uef90ﾍ").intern();
            Log.i(intern, m2400("ץ䂌\uefa7ﾚש䂇\uef9cﾉ\u05ef䃘\uefd5ﾞש䂖\uef9cﾐפ䃘\uefd5").intern() + action);
            if (m2400("\u05eb䂌\uef91ﾍץ䂋\uef91\uffd1ף䂌\uef81ﾚפ䂖\uefdbﾞש䂖\uef9cﾐפ䃌\uefb6ﾳׅ䂱\uefb0ﾠי䂻\uefa6ﾫ\u05cf䂯\uefaaﾻ׃䂣\uefb9ﾰ\u05cd䂱").intern().equals(action)) {
                String stringExtra = intent.getStringExtra(m2400("\u05f8䂇\uef94ﾌץ䂌").intern());
                Log.i(intern, m2400("\u05f8䂇\uef94ﾌץ䂌\uefcf\uffdf").intern() + stringExtra);
                String intern2 = m2400("ע䂍\uef98ﾚס䂇\uef8c").intern();
                if (intern2.equals(stringExtra)) {
                    Log.i(intern, intern2);
                    a aVar = this.f3464a;
                    if (aVar != null) {
                        aVar.A();
                    }
                } else if (m2400("\u05f8䂇\uef96ﾚפ䂖\uef94ﾏ\u05fa䂑").intern().equals(stringExtra)) {
                    Log.i(intern, m2400("צ䂍\uef9bﾘ֪䂒\uef87ﾚ\u05f9䂑\uefd5ﾗץ䂏\uef90\uffdfס䂇\uef8c\uffdfץ䂐\uefd5ﾞש䂖\uef9cﾉף䂖\uef8c\uffdf\u05f9䂕\uef9cﾋש䂊").intern());
                    a aVar2 = this.f3464a;
                    if (aVar2 != null) {
                        aVar2.B();
                    }
                } else {
                    String intern3 = m2400("\u05eb䂑\uef86ﾖ\u05f9䂖").intern();
                    if (intern3.equals(stringExtra)) {
                        Log.i(intern, intern3);
                    }
                }
            }
        }
    }
}
