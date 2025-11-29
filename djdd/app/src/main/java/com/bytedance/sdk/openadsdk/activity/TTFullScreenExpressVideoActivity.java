package com.bytedance.sdk.openadsdk.activity;

import a.b.a.g0;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.fullrewardexpress.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.b;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.c;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity implements TTNativeExpressAd.ExpressAdInteractionListener, e {
    FullRewardExpressView aA;
    FrameLayout aB;
    long aC;
    a aD;
    Handler aF;
    String aE = m955("뢛䖏䖧ﾓ뢎䖙䖹ﾚ뢘䖔䖔ﾖ뢓䖎䖮ﾍ뢎䖎䖢ﾋ뢔䖛䖧ﾠ뢜䖞").intern();
    boolean aG = false;
    boolean aH = false;

    private void N() {
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.setShowSkip(false);
            this.f1564a.setShowSound(false);
            this.f1564a.setShowCountDown(false);
            this.f1564a.setShowDislike(false);
        }
        ag.a(this.f1565b, 4);
        ag.a(this.aq, 8);
    }

    /* renamed from: ٍََُِّّّْٟٜٜٕٜٕٟٜٔٚٚٞٗٙٔٞٝٚٙٚٛ٘ٛٓٔٝٔٗٗ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m955(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47357));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17914));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17867));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٍُّّّّّْْْٖٖٟٕٕٟٚٚ٘ٔ٘ٞٓٓٛٚ٘ٚٛٔٙٝ  reason: not valid java name and contains not printable characters */
    private static int m956(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 965167551;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity
    protected void G() {
        k kVar = this.p;
        if (kVar == null) {
            finish();
            return;
        }
        kVar.b(2);
        super.G();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        TopProxyLayout topProxyLayout = this.f1564a;
        if (topProxyLayout != null) {
            topProxyLayout.a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        return this.aC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        if (this.aG) {
            return 4;
        }
        if (this.aH) {
            return 5;
        }
        if (q()) {
            return 1;
        }
        if (o()) {
            return 2;
        }
        if (p()) {
        }
        return 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected boolean a(long j2, boolean z) {
        HashMap hashMap;
        if (this.z == null) {
            this.z = new c(this.f1566c, this.aB, this.p);
        }
        String str = null;
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap = new HashMap();
            hashMap.put(m955("뢏䖓䖿ﾠ뢎䖙䖮ﾑ뢘").intern(), this.ab);
        } else {
            hashMap = null;
        }
        this.z.a(hashMap);
        this.z.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1
            /* renamed from: ًًًًًٌَِِِٕٖٜٜٟٖٕٖٕٖٜٚٚٔٔٞٚٔٓ٘ٚ٘ٔٓٚٝٔٙٗٞ  reason: not valid java name and contains not printable characters */
            private static String m957(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 3018));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 6812));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 37078));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌُِْْٜٖٟٟٟٜٟٜٖٖٔٔ٘ٞٙٚٓٝٔٔٝٙ٘ٞ٘ٞٝٙٓٞٙٔ٘  reason: not valid java name and contains not printable characters */
            private static int m958(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1526296126;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, int i2) {
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                tTFullScreenExpressVideoActivity.aH = true;
                tTFullScreenExpressVideoActivity.M();
                if (TTFullScreenExpressVideoActivity.this.L()) {
                    TTFullScreenExpressVideoActivity.this.n();
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j3, int i2) {
                if (!TTFullScreenExpressVideoActivity.this.o()) {
                    com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = TTFullScreenExpressVideoActivity.this.z;
                    if (cVar != null) {
                        cVar.l();
                    }
                    s.e(m957("ஞ\u1ac8邐ﾊ\u0ba6\u1af0邅ﾜஸ\u1af9邳ﾑஏ\u1ae4邦ﾍய\u1aef邥ﾩண\u1af8邳ﾐ\u0b8b\u1aff邢ﾖ\u0bbc\u1af5邢ﾆ").intern(), m957("\u0ba5\u1af2邓ﾍஸ\u1af3邤쿾㯋⪝ꃗ쿾㯋⪝ꃗ").intern());
                    if (TTFullScreenExpressVideoActivity.this.L()) {
                        TTFullScreenExpressVideoActivity.this.n();
                    } else {
                        TTFullScreenExpressVideoActivity.this.finish();
                    }
                    TTFullScreenExpressVideoActivity.this.aG = true;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                s.b(m957("ஞ\u1ac8邐ﾊ\u0ba6\u1af0邅ﾜஸ\u1af9邳ﾑஏ\u1ae4邦ﾍய\u1aef邥ﾩண\u1af8邳ﾐ\u0b8b\u1aff邢ﾖ\u0bbc\u1af5邢ﾆ").intern(), m957("\u0ba5\u1af2邂ﾖ\u0ba7\u1af9邙ﾊா⪝ꃗ쿾㯋⪝ꃗ쿾㯋").intern());
                if (TTFullScreenExpressVideoActivity.this.L()) {
                    TTFullScreenExpressVideoActivity.this.n();
                } else {
                    TTFullScreenExpressVideoActivity.this.finish();
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m957("\u0bbc\u1afe邢ﾋக\u1aef邽ﾖ\u0bba\u1ac3邢ﾆ\u0bba\u1af9").intern(), 0);
                TTFullScreenExpressVideoActivity.this.a(m957("\u0bac\u1ae9邺ﾓஹ\u1aff邤ﾚய\u1af2邉ﾖத\u1ae8邳ﾍஹ\u1ae8邿ﾋண\u1afd邺ﾠ\u0bab\u1af8").intern(), hashMap2);
                com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = TTFullScreenExpressVideoActivity.this.z;
                if (cVar != null) {
                    cVar.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, long j4) {
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                tTFullScreenExpressVideoActivity.aC = j3;
                double C = tTFullScreenExpressVideoActivity.C();
                double d2 = j3 / 1000;
                Double.isNaN(d2);
                tTFullScreenExpressVideoActivity.M = (int) (C - d2);
                if (TTFullScreenExpressVideoActivity.this.M <= 0) {
                    s.b(m957("ஞ\u1ac8邐ﾊ\u0ba6\u1af0邅ﾜஸ\u1af9邳ﾑஏ\u1ae4邦ﾍய\u1aef邥ﾩண\u1af8邳ﾐ\u0b8b\u1aff邢ﾖ\u0bbc\u1af5邢ﾆ").intern(), m957("\u0ba5\u1af2邆ﾍ\u0ba5\u1afb邤ﾚஹ\u1aef邃ﾏம\u1afd邢ﾚ㯋⪝ꃗ쿾㯋⪝ꃗ쿾").intern());
                    if (TTFullScreenExpressVideoActivity.this.L()) {
                        TTFullScreenExpressVideoActivity.this.n();
                    } else {
                        TTFullScreenExpressVideoActivity.this.finish();
                    }
                }
            }
        });
        if (this.p.t() != null) {
            str = this.p.t().g();
        }
        String str2 = this.u;
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists() && file.length() > 0) {
                str = this.u;
                this.w = true;
            }
        }
        s.e(m955("뢊䖀䖡").intern(), m955("뢋䖓䖯ﾚ뢒䖯䖹ﾓ룇").intern() + str);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
        if (cVar == null) {
            return false;
        }
        boolean a2 = cVar.a(str, this.p.G(), this.aB.getWidth(), this.aB.getHeight(), null, this.p.J(), j2, this.L);
        if (a2 && !z) {
            d.a(this.f1566c, this.p, m955("뢛䖏䖧ﾓ뢎䖙䖹ﾚ뢘䖔䖔ﾖ뢓䖎䖮ﾍ뢎䖎䖢ﾋ뢔䖛䖧ﾠ뢜䖞").intern(), hashMap);
            F();
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void b(String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void c() {
        super.c();
        int d2 = af.d(this.p.J());
        boolean z = true;
        boolean z2 = this.p.K() == 15;
        float a2 = a((Activity) this);
        float b2 = b((Activity) this);
        if (a2 <= b2) {
            z = false;
        }
        if (z2 != z) {
            float f2 = a2 + b2;
            b2 = f2 - b2;
            a2 = f2 - b2;
        }
        if (ag.b((Activity) this)) {
            int b3 = ag.b(this, ag.h(this));
            if (z2) {
                a2 -= b3;
            } else {
                b2 -= b3;
            }
        }
        s.e(m955("뢩䖮䖍ﾊ뢑䖖䖘ﾜ뢏䖟䖮ﾑ뢸䖂䖻ﾍ뢘䖉䖸ﾩ뢔䖞䖮ﾐ뢼䖙䖿ﾖ뢋䖓䖿ﾆ").intern(), m955("뢎䖙䖹ﾚ뢘䖔䗫ﾗ뢘䖓䖬ﾗ뢉䗀").intern() + a2 + m955("룑䗚䖼ﾖ뢙䖎䖣ￅ").intern() + b2);
        this.aA = new FullRewardExpressView(this, this.p, new AdSlot.Builder().setCodeId(String.valueOf(d2)).setExpressViewAcceptedSize(b2, a2).build(), this.aE);
        this.aA.setExpressVideoListenerProxy(this);
        this.aA.setExpressInteractionListener(this);
        a(this.aA, this.p);
        this.aB = this.aA.getVideoFrameLayout();
        this.l.addView(this.aA, new FrameLayout.LayoutParams(-1, -1));
        this.aA.g();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        TopProxyLayout topProxyLayout;
        if (this.L != z && (topProxyLayout = this.f1564a) != null) {
            topProxyLayout.b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void e(int i2) {
        if (i2 != 1) {
            String intern = m955("뢒䖔䖛ﾞ뢈䖉䖮\uffdf뢉䖒䖹ﾐ뢊䗚䖎ﾇ뢞䖟䖻ﾋ뢔䖕䖥\uffdf룇").intern();
            String intern2 = m955("뢩䖮䖍ﾊ뢑䖖䖘ﾜ뢏䖟䖮ﾑ뢸䖂䖻ﾍ뢘䖉䖸ﾩ뢔䖞䖮ﾐ뢼䖙䖿ﾖ뢋䖓䖿ﾆ").intern();
            if (i2 == 2) {
                try {
                    if (o()) {
                        this.z.h();
                    }
                } catch (Throwable th) {
                    s.e(intern2, intern + th.getMessage());
                }
            } else if (i2 == 3) {
                try {
                    if (p()) {
                        this.z.j();
                    }
                } catch (Throwable th2) {
                    s.e(intern2, intern + th2.getMessage());
                }
            } else if (i2 == 4) {
                com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.z;
                if (cVar != null) {
                    cVar.k();
                    this.z = null;
                }
            } else if (i2 == 5 && !o() && !p()) {
                a(0L, false);
            }
        } else if (!o() && !p()) {
            a(0L, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdClicked(View view, int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdShow(View view, int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Handler handler = this.aF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        FullRewardExpressView fullRewardExpressView = this.aA;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.i();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderFail(View view, String str, int i2) {
        if (this.aF == null) {
            this.aF = new Handler(Looper.getMainLooper());
        }
        s.b(m955("뢩䖮䖍ﾊ뢑䖖䖘ﾜ뢏䖟䖮ﾑ뢸䖂䖻ﾍ뢘䖉䖸ﾩ뢔䖞䖮ﾐ뢼䖙䖿ﾖ뢋䖓䖿ﾆ").intern(), m955("뢒䖔䖙ﾚ뢓䖞䖮ﾍ뢻䖛䖢ﾓ裼痻痊ﾜ뢒䖞䖮ￅ").intern() + i2);
        this.aF.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.2
            /* renamed from: ٌٌٍٍٍَُِِِِْْْٖٖٖٕٖٖٖٜٟٖٓٓٝٝ٘ٔٚٔٗٝٗٗ٘ٓٔٝ  reason: not valid java name and contains not printable characters */
            private static int m959(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-1818032514);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍٍٍََُُِّْْٟٕٖٖٕٕٖٟٕٝٛٝٙٞٝٙ٘ٓٞٓٔٔٝٞ  reason: not valid java name and contains not printable characters */
            private static String m960(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 56063));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 47329));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 9102));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                TTFullScreenExpressVideoActivity.this.n();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderSuccess(View view, float f2, float f3) {
        if ((this.p.c() != 1 || !this.p.l()) && !a(this.t, false)) {
            n();
            HashMap hashMap = new HashMap();
            hashMap.put(m955("뢋䖘䖿ﾋ뢢䖉䖠ﾖ뢍䖥䖿ﾆ뢍䖟").intern(), 1);
            a(this.aE, hashMap);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        N();
        ag.a((Activity) this);
        FullRewardExpressView fullRewardExpressView = this.aA;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.h();
        }
    }

    protected void a(@g0 NativeExpressView nativeExpressView, @g0 k kVar) {
        if (nativeExpressView != null && this.p != null) {
            this.aD = a(kVar);
            a aVar = this.aD;
            if (aVar != null) {
                aVar.b();
                if (nativeExpressView.getContext() != null && (nativeExpressView.getContext() instanceof Activity)) {
                    this.aD.a((Activity) nativeExpressView.getContext());
                }
            }
            d.a(kVar);
            EmptyView a2 = a((ViewGroup) nativeExpressView);
            if (a2 == null) {
                a2 = new EmptyView(this.f1566c, nativeExpressView);
                nativeExpressView.addView(a2);
            }
            a aVar2 = this.aD;
            if (aVar2 != null) {
                aVar2.a(a2);
            }
            a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.3
                /* renamed from: ًٌٍَُُِِِِّّٕٖٖٜٟٕٟٟٟٟٞٙٞٝٞٙ٘ٔٓٙٙ٘ٙٙٔٙٔٝ  reason: not valid java name and contains not printable characters */
                private static int m961(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-67955314);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٌٍٍٍٍٍََُِِّّْٖٖٚٓٙٚٛٚٗٙٝٗٞٚ٘ٚٞٛٛٝٓ  reason: not valid java name and contains not printable characters */
                private static String m962(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 33752));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 38334));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 17791));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(boolean z) {
                    a aVar3 = TTFullScreenExpressVideoActivity.this.aD;
                    if (aVar3 == null) {
                        return;
                    }
                    if (z) {
                        if (aVar3 != null) {
                            aVar3.b();
                        }
                    } else if (aVar3 != null) {
                        aVar3.c();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void b() {
                    a aVar3 = TTFullScreenExpressVideoActivity.this.aD;
                    if (aVar3 != null) {
                        aVar3.d();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a() {
                    a aVar3 = TTFullScreenExpressVideoActivity.this.aD;
                    if (aVar3 != null) {
                        aVar3.a();
                    }
                }
            });
            Context context = this.f1566c;
            String str = this.aE;
            com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(context, kVar, str, af.a(str)) { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.4
                /* renamed from: ًًٌٌٍَُُِِِّّّْٕٟٜٟٖٜٖٜٚ٘ٞٝٛٓٗ٘ٓٚٝ٘ٔٔٙ٘ٚ  reason: not valid java name and contains not printable characters */
                private static int m963(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1820886679);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٌٌٍَُِِٜٕٟٕٜٟٟ٘ٓ٘ٓٝٔٚٝٚٔ٘ٝ٘ٛٝٚٚٔٙٔٚٗٗٗٙ  reason: not valid java name and contains not printable characters */
                private static String m964(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 24220));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 50561));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 32951));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
                public void a(View view, int i2, int i3, int i4, int i5) {
                    super.a(view, i2, i3, i4, i5);
                    TTFullScreenExpressVideoActivity.this.a(view, i2, i3, i4, i5);
                }
            };
            cVar.a(nativeExpressView);
            cVar.a(this.aD);
            boolean isEmpty = TextUtils.isEmpty(this.ab);
            String intern = m955("뢏䖓䖿ﾠ뢎䖙䖮ﾑ뢘").intern();
            if (!isEmpty) {
                HashMap hashMap = new HashMap();
                hashMap.put(intern, this.ab);
                cVar.a(hashMap);
            }
            this.aA.setClickListener(cVar);
            Context context2 = this.f1566c;
            String str2 = this.aE;
            b bVar = new b(context2, kVar, str2, af.a(str2)) { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.5
                /* renamed from: ًٌٍٍَِّّّّّّْْٖٕٟٜٕٟٗٛٓ٘ٓٓٔٞٗٙٗٙٛٗٚٞٛٔٛٞ  reason: not valid java name and contains not printable characters */
                private static int m965(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1649463779;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٍٍٍٍٍَُُِّْٜٖٕٜٟٖٕٟٟٚٓٚٝٝٚٙٙٔٙٚٚٚ٘ٚ  reason: not valid java name and contains not printable characters */
                private static String m966(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 47306));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 17107));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 55506));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.a.a, com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
                public void a(View view, int i2, int i3, int i4, int i5) {
                    super.a(view, i2, i3, i4, i5);
                    TTFullScreenExpressVideoActivity.this.a(view, i2, i3, i4, i5);
                }
            };
            bVar.a(nativeExpressView);
            bVar.a(this.aD);
            if (!TextUtils.isEmpty(this.ab)) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(intern, this.ab);
                bVar.a(hashMap2);
            }
            this.aA.setClickCreativeListener(bVar);
            a2.setNeedCheckingShow(false);
        }
    }

    private a a(k kVar) {
        if (kVar.v() == 4) {
            return com.bytedance.sdk.openadsdk.downloadnew.a.a(this.f1566c, kVar, this.aE);
        }
        return null;
    }

    private EmptyView a(ViewGroup viewGroup) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
