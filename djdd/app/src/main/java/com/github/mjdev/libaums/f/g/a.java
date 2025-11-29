package com.github.mjdev.libaums.f.g;

import android.util.Log;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.github.mjdev.libaums.f.b;
import com.github.mjdev.libaums.f.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: MasterBootRecord.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static Map<Integer, Integer> f5288b = new C0119a();

    /* renamed from: c  reason: collision with root package name */
    private static final String f5289c = a.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    private static final int f5290d = 446;

    /* renamed from: e  reason: collision with root package name */
    private static final int f5291e = 16;

    /* renamed from: a  reason: collision with root package name */
    private List<c> f5292a = new ArrayList();

    /* compiled from: MasterBootRecord.java */
    /* renamed from: com.github.mjdev.libaums.f.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0119a extends HashMap<Integer, Integer> {
        C0119a() {
            put(11, 2);
            put(12, 2);
            put(27, 2);
            put(28, 2);
            put(1, 0);
            put(4, 1);
            put(6, 1);
            put(14, 1);
            put(131, 3);
            put(7, 6);
            put(175, 4);
        }

        /* renamed from: ًًٌٌٍٍٍَُُُّْْٕٕٖٟٜٟٜٜٕٕٜٙٓٝٞٝٚٙ٘ٝٔٞٔ٘٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m4309(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1972557974;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍُُُِِّّْْٟٕٟٕٜٞٝٙٙ٘ٛٝٚٛٙٛٛٚٛٓٙٗٚٞٔ  reason: not valid java name and contains not printable characters */
        private static String m4310(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 47540));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51397));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46827));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private a() {
    }

    public static a a(ByteBuffer byteBuffer) throws IOException {
        a aVar = new a();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        if (byteBuffer.limit() < 512) {
            throw new IOException(m4307("᚛⇬陒ﾚᛨ⇨陁ﾌᚥ⇤陜ﾜᚠ↤").intern());
        } else if (byteBuffer.get(510) == 85 && byteBuffer.get(511) == -86) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = (i2 * 16) + f5290d;
                byte b2 = byteBuffer.get(i3 + 4);
                if (b2 != 0) {
                    if (b2 == 5 || b2 == 15) {
                        Log.w(f5289c, m4307("ᚭ⇽陜ﾚᚦ⇡降ﾛᛨ⇵陉ﾍᚼ⇬陜ﾖᚧ⇫陛\uffdfᚩ⇷降\uffdfᚫ⇰陚ﾍᚭ⇫陜ﾓᚱ↥陝ﾑᚻ⇰陘ﾏᚧ⇷陜ﾚᚬ↤").intern());
                    } else {
                        Integer num = f5288b.get(Integer.valueOf(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT));
                        if (num == null) {
                            String str = f5289c;
                            Log.d(str, m4307("\u169d⇫陃ﾑᚧ⇲陆\uffdfᚸ⇤陚ﾋᚡ⇱陁ﾐᚦ↥陜ﾆᚸ⇠").intern() + ((int) b2));
                            num = -1;
                        }
                        aVar.f5292a.add(new c(num.intValue(), byteBuffer.getInt(i3 + 8), byteBuffer.getInt(i3 + 12)));
                    }
                }
            }
            return aVar;
        } else {
            Log.i(f5289c, m4307("ᚦ⇪陜\uffdfᚩ↥陞ﾞᚤ⇬陌\uffdfᚥ⇧陚\uffdfᚸ⇤陚ﾋᚡ⇱陁ﾐᚦ↥陜ﾞᚪ⇩降\uffde").intern());
            return null;
        }
    }

    /* renamed from: ٌٌٍَََُُُُِِِِّْْٕٟٕٜٜٖٕٟٖ٘ٔٛٙٙٚ٘ٛٗٔٛٔٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4307(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5832));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8581));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38440));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََُِِِّّّّْْٟٜٖٕٜٕٝٗٔٔٔٔٞٙٔٓٚٔٚٓٗٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4308(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-723280123);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.f.b
    public int b() {
        return e.a.a.c.b.FILTER_TYPE_OVERLAPPING;
    }

    @Override // com.github.mjdev.libaums.f.b
    public List<c> a() {
        return this.f5292a;
    }
}
