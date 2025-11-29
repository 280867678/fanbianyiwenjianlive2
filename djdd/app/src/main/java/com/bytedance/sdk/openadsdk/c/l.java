package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: StatsBatchEventRepertoryImpl.java */
/* loaded from: classes.dex */
public class l extends n {
    public l(Context context) {
        super(context);
    }

    public static String e() {
        return m1127("篢輗菙ﾾ篵輀莼ﾫ篠輇菐ﾺ箁輌菚\uffdf篯輊菈\uffdf篤輝菕ﾬ篵輖莼").intern() + m1127("篍輪菻ﾌ篕輤菨ﾌ篃輤菨ﾜ築").intern() + m1127("箁轭菃ﾖ篅轥菕ﾱ篵輀菛ﾺ篳轥菌ﾭ篨輈菝ﾭ篸轥菗ﾺ篸轥菝ﾪ篵輊菕ﾱ篢輗菙ﾲ篤輋菈ￓ").intern() + m1127("篈輡").intern() + m1127("箁輑菙ﾧ篵轥菉ﾱ篨輔菉ﾺ箍").intern() + m1127("篗輤菰ﾊ範").intern() + m1127("箁輑菙ﾧ篵轥莰").intern() + m1127("篆輠菲ﾠ篕輬菱ﾚ").intern() + m1127("箁輑菙ﾧ篵轥莰\uffdf").intern() + m1127("篓輠菨ﾍ篘").intern() + m1127("箁輌菒ﾫ篤輂菙ﾭ箁輡菹ﾙ節輰菰ﾋ箁轵").intern() + m1127("箈").intern();
    }

    /* renamed from: ًٍَََََُُُِِْْٟٜٖٟٟٙٝٝٛٙٓٝٓٛٙٔٗٗٚٔٝٛٚٚ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m1127(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31649));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36677));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33692));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍَََُُِِِِِٜٕٖٕٗ٘ٓٞ٘ٔٔٔٙ٘ٙ٘ٚٞٓٝٗٓٓٛٚٞ  reason: not valid java name and contains not printable characters */
    private static int m1128(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 72330635;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.c.n, com.bytedance.sdk.openadsdk.c.e
    public void a(int i2) {
        this.f1756a.a(m1127("篒輱菽ﾋ篒輚華ﾚ篓輳菹ﾍ篃輰華ﾆ篾輷菹ﾋ篓輼菿ﾐ篔輫菨").intern(), i2);
    }

    @Override // com.bytedance.sdk.openadsdk.c.n, com.bytedance.sdk.openadsdk.c.e
    public int c() {
        return this.f1756a.b(m1127("篒輱菽ﾋ篒輚華ﾚ篓輳菹ﾍ篃輰華ﾆ篾輷菹ﾋ篓輼菿ﾐ篔輫菨").intern(), 0);
    }

    @Override // com.bytedance.sdk.openadsdk.c.n
    public String d() {
        return m1127("篍輪菻ﾌ篕輤菨ﾌ篃輤菨ﾜ築").intern();
    }
}
