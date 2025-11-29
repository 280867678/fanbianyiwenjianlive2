package com.jg.bh.e;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class d extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ c f5423a;

    /* renamed from: ًٌٌٍٍَُِِِّّْْٕٟٜٖٜٟٖٕٟٕٗٚٚٙٞٙٞٝٚٓٚٗٞٙٔٛ  reason: not valid java name and contains not printable characters */
    private static int m4449(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 396132436;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍِِّّّّّْٟٟٖٕٟٛٙٞٗٗٞٝٚٗٓٗٚ٘٘ٙٚٝٚٙٔٚ  reason: not valid java name and contains not printable characters */
    private static String m4450(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62358));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43686));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10414));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar) {
        this.f5423a = cVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        long j2 = 10;
        while (true) {
            try {
                new StringBuilder(m4450("\uf3abꪛ⢓ￂ\uf3abꪛ⢟ￎ\uf3a7ꪗ⢟ￂ\uf3abꪛ⢓ￂ\uf3abꪛ⢓ￂ\uf3abꪛ⣝ﾓ\uf3f3\uaac3⣞\uffdf").intern()).append(j2);
                Thread.sleep(1000 * j2);
                if (j2 < 60) {
                    j2 += 10;
                }
                if (c.a(this.f5423a)) {
                    try {
                        c.a(this.f5423a, false);
                        c.b(this.f5423a);
                    } catch (Throwable th) {
                        return;
                    }
                }
            } catch (InterruptedException e2) {
                return;
            }
        }
    }
}
