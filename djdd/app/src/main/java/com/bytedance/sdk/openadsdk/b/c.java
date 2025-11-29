package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.List;

/* compiled from: TotalCountLruDiskFile.java */
/* loaded from: classes.dex */
public class c extends b {

    /* renamed from: a  reason: collision with root package name */
    private int f1694a;

    /* renamed from: b  reason: collision with root package name */
    private int f1695b;

    public c(int i2, int i3) {
        this.f1694a = 15;
        this.f1695b = 3;
        if (i2 > 0) {
            this.f1694a = i2;
            this.f1695b = i3;
            return;
        }
        throw new IllegalArgumentException(m1082("▷窍\uaa3c\uffdf▙窃ꨱﾑ▎竌ꨩﾊ▉窘ꩤﾝ▟竌ꨴﾐ▉窅ꨰﾖ▌窉ꩤﾑ▏突ꨦﾚ█竍").intern());
    }

    /* renamed from: ٌٍٍُُُُُُُِِِّّّْٜٖٜٜٕٖٓ٘٘ٛٔٓٛٔ٘ٗ٘ٙٔٗٗٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1081(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1703642896);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍُُِْٕٜٟٖٖٚٙٓٞٓ٘ٙٝٞٞٝٛٝٗٝٛٞٙٓٗٝٛٝٞ  reason: not valid java name and contains not printable characters */
    private static String m1082(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9722));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31468));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43588));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.b.b
    public boolean a(long j2, int i2) {
        return i2 <= this.f1694a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.b.b
    public boolean a(File file, long j2, int i2) {
        return i2 <= this.f1695b;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected void a(List<File> list) {
        long b2 = b(list);
        int size = list.size();
        if (!a(b2, size)) {
            for (File file : list) {
                long length = file.length();
                boolean delete = file.delete();
                String intern = m1082("▮窃ꨰﾞ▖窯ꨫﾊ▔窘ꨈﾍ▏窨ꨭﾌ░窪ꨭﾓ▟").intern();
                if (delete) {
                    size--;
                    b2 -= length;
                    s.c(intern, m1082("▹窍ꨧﾗ▟竌ꨢﾖ▖窉ꩤ").intern() + file + m1082("◚窅\uaa37\uffdf▞窉ꨨﾚ▎窉ꨠ\uffdf▘窉ꨧﾞ▏窟ꨡ\uffdf▓窘ꩤﾚ▂窏ꨡﾚ▞窟ꩤﾜ▛窏ꨬﾚ◚窀ꨭﾒ▓窘").intern());
                } else {
                    s.c(intern, m1082("▿窞ꨶﾐ█竌ꨠﾚ▖窉ꨰﾖ▔窋ꩤﾙ▓窀ꨡ\uffdf").intern() + file + m1082("◚窊ꨫﾍ◚窘ꨶﾖ▗突ꨭﾑ▝竌ꨧﾞ▙窄ꨡ").intern());
                }
                if (a(file, b2, size)) {
                    return;
                }
            }
        }
    }
}
