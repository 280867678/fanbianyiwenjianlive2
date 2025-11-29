package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: FullScreenVideoController.java */
/* loaded from: classes.dex */
public class c extends a {
    public c(Context context, ViewGroup viewGroup, k kVar) {
        super(context, viewGroup, kVar);
    }

    /* renamed from: ًٌٌٍٍُُُُُِِّّْْٖٕٖٖٖٖٜٖٖٙٛٓٙٗٗٞٔٝ٘ٞٚٝٞ٘  reason: not valid java name and contains not printable characters */
    private static int m1715(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1015012779;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍٍَََُّّْْْْٟٜٜٖٕٖٜٜٝ٘٘ٓٗٗٚٝٓٗٙٗٞٙٗٙ  reason: not valid java name and contains not printable characters */
    private static String m1716(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45578));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57473));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40550));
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
        return 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void a(int i2, int i3) {
        if (this.f2551b != null) {
            boolean z = z();
            String intern = z ? m1716("뉺\ue0ed鸇ﾆ뉕\ue0e4鸔ﾍ뉥\ue0f3").intern() : m1716("뉺\ue0ed鸇ﾆ뉕\ue0f2鸒ﾞ뉸\ue0f5鸹ﾚ뉸\ue0f3鸉ﾍ").intern();
            Map<String, Object> a2 = af.a(this.f2551b, i2, i3, t());
            a2.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
            if (z) {
                a2.put(m1716("뉮\ue0f4鸔ﾞ뉾\ue0e8鸉ﾑ").intern(), Long.valueOf(o()));
                a2.put(m1716("뉺\ue0e4鸔ﾜ뉯\ue0ef鸒").intern(), Integer.valueOf(q()));
                a2.put(m1716("뉨\ue0f4鸀ﾙ뉯\ue0f3鸕ﾠ뉾\ue0e8鸋ﾚ").intern(), Long.valueOf(n()));
            }
            d.k(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), intern, a2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void b() {
        Map<String, Object> B = B();
        B.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), m1716("뉬\ue0e4鸃ﾛ뉕\ue0ee鸐ﾚ뉸").intern(), this.f2552c, 100, B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void c() {
        Map<String, Object> B = B();
        B.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), m1716("뉺\ue0ed鸇ﾆ뉕\ue0f1鸇ﾊ뉹\ue0e4").intern(), o(), q(), B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void d() {
        Map<String, Object> B = B();
        B.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.a(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), m1716("뉩\ue0ee鸈ﾋ뉣\ue0ef鸓ﾚ뉕\ue0f1鸊ﾞ뉳").intern(), this.f2557h, q(), B);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void e() {
        Map<String, Object> A = A();
        A.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.j(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), m1716("뉬\ue0e4鸃ﾛ뉕\ue0f1鸊ﾞ뉳").intern(), A);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void f() {
        Map<String, Object> A = A();
        A.put(m1716("뉺\ue0ed鸇ﾆ뉕\ue0f5鸟ﾏ뉯").intern(), Integer.valueOf(af.a(this, this.f2556g)));
        d.j(this.f2550a.get(), this.f2551b, m1716("뉬\ue0f4鸊ﾓ뉹\ue0e2鸔ﾚ뉯\ue0ef鸹ﾖ뉤\ue0f5鸃ﾍ뉹\ue0f5鸏ﾋ뉣\ue0e0鸊ﾠ뉫\ue0e5").intern(), m1716("뉬\ue0e4鸃ﾛ뉕\ue0f1鸊ﾞ뉳").intern(), A);
    }
}
