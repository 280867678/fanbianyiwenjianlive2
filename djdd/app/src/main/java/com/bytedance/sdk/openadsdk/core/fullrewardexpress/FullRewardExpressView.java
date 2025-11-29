package com.bytedance.sdk.openadsdk.core.fullrewardexpress;

import a.b.a.g0;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class FullRewardExpressView extends NativeExpressView implements e {

    /* renamed from: a  reason: collision with root package name */
    e f2151a;

    public FullRewardExpressView(@g0 Context context, k kVar, AdSlot adSlot, String str) {
        super(context, kVar, adSlot, str);
    }

    /* renamed from: ًًٌٌٌٍٍََِِِّْٕٖٟٜٕٕٟٔ٘٘ٔٙٚٝ٘ٛٔٗٞٝ٘ٔٔٗٙٚ  reason: not valid java name and contains not printable characters */
    private static String m1355(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63206));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40088));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58956));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََُُُِّٜٜٖٖٖٖٟٟٖٕٚٙ٘ٔٗٚٚ٘ٔٝٛٔ٘ٚٞٓٞٛ  reason: not valid java name and contains not printable characters */
    private static int m1356(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1490812398;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        s.b(m1355("\uf6a0鳭\ue620ﾓ\uf6b4鳽\ue63bﾞ\uf694鳼\ue609ﾇ\uf696鳪\ue629ﾌ\uf695鳎\ue625ﾚ\uf691").intern(), m1355("\uf689鳶\ue61fﾔ\uf68f鳨\ue61aﾖ\uf682鳽\ue623").intern());
        e eVar = this.f2151a;
        if (eVar != null) {
            eVar.H();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        s.b(m1355("\uf6a0鳭\ue620ﾓ\uf6b4鳽\ue63bﾞ\uf694鳼\ue609ﾇ\uf696鳪\ue629ﾌ\uf695鳎\ue625ﾚ\uf691").intern(), m1355("\uf689鳶\ue60bﾚ\uf692鳛\ue639ﾍ\uf694鳽\ue622ﾋ\uf6b6鳴\ue62dﾆ\uf6b2鳱\ue621ﾚ").intern());
        e eVar = this.f2151a;
        if (eVar != null) {
            return eVar.I();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        s.b(m1355("\uf6a0鳭\ue620ﾓ\uf6b4鳽\ue63bﾞ\uf694鳼\ue609ﾇ\uf696鳪\ue629ﾌ\uf695鳎\ue625ﾚ\uf691").intern(), m1355("\uf689鳶\ue60bﾚ\uf692鳎\ue625ﾛ\uf683鳷\ue61fﾋ\uf687鳬\ue629").intern());
        e eVar = this.f2151a;
        if (eVar != null) {
            return eVar.J();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
        e eVar = this.f2151a;
        if (eVar != null) {
            eVar.K();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void a() {
        this.m = new FrameLayout(this.f2324f);
        addView(this.m, new FrameLayout.LayoutParams(-1, -1));
        super.a();
        this.f2325g.setBackgroundColor(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void b() {
        super.b();
        this.f2326h.a((e) this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        s.b(m1355("\uf6a0鳭\ue620ﾓ\uf6b4鳽\ue63bﾞ\uf694鳼\ue609ﾇ\uf696鳪\ue629ﾌ\uf695鳎\ue625ﾚ\uf691").intern(), m1355("\uf689鳶\ue601ﾊ\uf692鳽\ue61aﾖ\uf682鳽\ue623ￓ\uf68b鳭\ue638ﾚ\uf6dc").intern() + z);
        e eVar = this.f2151a;
        if (eVar != null) {
            eVar.d(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void e(int i2) {
        s.b(m1355("\uf6a0鳭\ue620ﾓ\uf6b4鳽\ue63bﾞ\uf694鳼\ue609ﾇ\uf696鳪\ue629ﾌ\uf695鳎\ue625ﾚ\uf691").intern(), m1355("\uf689鳶\ue60fﾗ\uf687鳶\ue62bﾚ\uf6b0鳱\ue628ﾚ\uf689鳋\ue638ﾞ\uf692鳽\ue660ﾌ\uf692鳹\ue638ﾚ\uf6b2鳡\ue63cﾚ\uf6dc").intern() + i2);
        e eVar = this.f2151a;
        if (eVar != null) {
            eVar.e(i2);
        }
    }

    public FrameLayout getVideoFrameLayout() {
        return this.m;
    }

    public void setExpressVideoListenerProxy(e eVar) {
        this.f2151a = eVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(m mVar) {
        if (mVar != null && mVar.a()) {
            double d2 = mVar.d();
            double e2 = mVar.e();
            double f2 = mVar.f();
            double g2 = mVar.g();
            int a2 = (int) ag.a(this.f2324f, (float) d2);
            int a3 = (int) ag.a(this.f2324f, (float) e2);
            int a4 = (int) ag.a(this.f2324f, (float) f2);
            int a5 = (int) ag.a(this.f2324f, (float) g2);
            String intern = m1355("\uf6a3鳠\ue63cﾍ\uf683鳫\ue63fﾩ\uf68f鳽\ue63b").intern();
            s.b(intern, m1355("\uf690鳱\ue628ﾚ\uf689鳏\ue625ﾛ\uf692鳰\ue676").intern() + f2);
            s.b(intern, m1355("\uf690鳱\ue628ﾚ\uf689鳐\ue629ﾖ\uf681鳰\ue638ￅ").intern() + g2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(a4, a5);
            }
            layoutParams.width = a4;
            layoutParams.height = a5;
            layoutParams.topMargin = a3;
            layoutParams.leftMargin = a2;
            this.m.setLayoutParams(layoutParams);
            this.m.removeAllViews();
        }
        super.a(mVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(int i2, i iVar) {
        if (!(i2 == -1 || iVar == null || i2 != 3)) {
            K();
        }
        super.a(i2, iVar);
    }
}
