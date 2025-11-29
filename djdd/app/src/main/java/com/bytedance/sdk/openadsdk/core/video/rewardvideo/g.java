package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: RewardVideoController.java */
/* loaded from: classes.dex */
public class g extends a {
    public g(Context context, ViewGroup viewGroup, k kVar) {
        super(context, viewGroup, kVar);
    }

    /* renamed from: ًًٌٍٍََُُُُِّّْْْٕٜٕٟٟٕٖٔٙ٘ٝٗٚٙٓٚٓٔٛ٘ٞٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1741(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 136849041;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍٍَُُُِّّّّّْٖٜٖٟٜٜٖٕٟٝٓٔٔٝٙٛٗٛٙٙ  reason: not valid java name and contains not printable characters */
    private static String m1742(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16326));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26023));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16551));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected int a() {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void a(int i2, int i3) {
        if (this.f2551b != null) {
            boolean z = z();
            String intern = z ? m1742("㾶旋䃆ﾆ㾙旂䃕ﾍ㾩旕").intern() : m1742("㾶旋䃆ﾆ㾙旔䃓ﾞ㾴旓䃸ﾚ㾴旕䃈ﾍ").intern();
            Map<String, Object> a2 = af.a(this.f2551b, i2, i3, t());
            a2.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
            if (z) {
                a2.put(m1742("㾢旒䃕ﾞ㾲旎䃈ﾑ").intern(), Long.valueOf(o()));
                a2.put(m1742("㾶旂䃕ﾜ㾣旉䃓").intern(), Integer.valueOf(q()));
                a2.put(m1742("㾤旒䃁ﾙ㾣旕䃔ﾠ㾲旎䃊ﾚ").intern(), Long.valueOf(n()));
            }
            d.k(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), intern, a2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void b() {
        Map<String, Object> B = B();
        B.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), m1742("㾠旂䃂ﾛ㾙旈䃑ﾚ㾴").intern(), this.f2552c, 100, B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void c() {
        Map<String, Object> B = B();
        B.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), m1742("㾶旋䃆ﾆ㾙旗䃆ﾊ㾵旂").intern(), o(), q(), B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void d() {
        Map<String, Object> B = B();
        B.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), m1742("㾥旈䃉ﾋ㾯旉䃒ﾚ㾙旗䃋ﾞ㾿").intern(), this.f2557h, q(), B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void e() {
        Map<String, Object> A = A();
        A.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.j(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), m1742("㾠旂䃂ﾛ㾙旗䃋ﾞ㾿").intern(), A);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void f() {
        Map<String, Object> A = A();
        A.put(m1742("㾶旋䃆ﾆ㾙旓䃞ﾏ㾣").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.j(this.f2550a.get(), this.f2551b, m1742("㾴旂䃐ﾞ㾴旃䃂ﾛ㾙旑䃎ﾛ㾣旈").intern(), m1742("㾠旂䃂ﾛ㾙旗䃋ﾞ㾿").intern(), A);
    }
}
