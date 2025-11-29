package com.bytedance.sdk.openadsdk.component.splash;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* compiled from: SplashVideoController.java */
/* loaded from: classes.dex */
public class d extends a {

    /* renamed from: i  reason: collision with root package name */
    private boolean f1884i = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, ViewGroup viewGroup, k kVar) {
        super(context, viewGroup, kVar);
    }

    /* renamed from: ًٌٌٍََُُُِْْْٟٟٜٕٖٖٕٜٖٖٟٜٜٓٓٛٓٙٛٝٙٝٔٞٝٙٓ  reason: not valid java name and contains not printable characters */
    private static String m1213(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25935));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19446));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8444));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٍَُِِّْْْٕٕٜٖٖٟٙٓٛٞٛٛٔٞٛٔٔٙٗٚٔٙٛ  reason: not valid java name and contains not printable characters */
    private static int m1214(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-803654950);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected int a() {
        return 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void a(int i2, int i3) {
        if (this.f2551b != null && i2 != 308) {
            boolean z = z();
            String intern = z ? m1213("政䮚\u209dﾆ攐䮓₎ﾍ攠䮄").intern() : m1213("政䮚\u209dﾆ攐䮅₈ﾞ攽䮂₣ﾚ攽䮄ₓﾍ").intern();
            Map<String, Object> a2 = af.a(this.f2551b, i2, i3, t());
            if (z) {
                a2.put(m1213("攫䮃₎ﾞ攻䮟ₓﾑ").intern(), Long.valueOf(o()));
                a2.put(m1213("政䮓₎ﾜ攪䮘₈").intern(), Integer.valueOf(q()));
                a2.put(m1213("攭䮃ₚﾙ攪䮄\u208fﾠ攻䮟ₑﾚ").intern(), Long.valueOf(n()));
            }
            com.bytedance.sdk.openadsdk.c.d.k(this.f2550a.get(), this.f2551b, m1213("攼䮆ₐﾞ攼䮞₣ﾞ攫").intern(), intern, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    public void b() {
        if (!this.f1884i) {
            this.f1884i = true;
            com.bytedance.sdk.openadsdk.c.d.a(this.f2550a.get(), this.f2551b, m1213("攼䮆ₐﾞ攼䮞₣ﾞ攫").intern(), m1213("攩䮓ₙﾛ攐䮙₊ﾚ攽").intern(), this.f2552c, 100, B());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void c() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void d() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void e() {
        com.bytedance.sdk.openadsdk.c.d.j(this.f2550a.get(), this.f2551b, m1213("攼䮆ₐﾞ攼䮞₣ﾞ攫").intern(), m1213("攩䮓ₙﾛ攐䮆ₐﾞ收").intern(), A());
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.rewardvideo.a
    protected void f() {
        com.bytedance.sdk.openadsdk.c.d.j(this.f2550a.get(), this.f2551b, m1213("攼䮆ₐﾞ攼䮞₣ﾞ攫").intern(), m1213("攩䮓ₙﾛ攐䮆ₐﾞ收").intern(), A());
    }
}
