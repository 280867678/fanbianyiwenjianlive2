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
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.fullrewardexpress.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.g;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity implements TTNativeExpressAd.ExpressAdInteractionListener, e {
    FullRewardExpressView aA;
    FrameLayout aB;
    long aC;
    a aD;
    Handler aF;
    String aE = m1006("㘹벧겍ﾞ㘹벦겟ﾛ㘔벴겓ﾛ㘮벭").intern();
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

    /* renamed from: ًًٌٍٍَََُِِِّّّّْْْٜٟٕٕٖٖٖ٘ٚٞٛٗٙٗٗٔٔٓٓٚٔ  reason: not valid java name and contains not printable characters */
    private static int m1005(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2070885745);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍٍَََُِِِِّْْٕٕٖٕٟٜٜٕٕٜٞٛٛ٘ٞٔٔٓٞٚٙٓٙ  reason: not valid java name and contains not printable characters */
    private static String m1006(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13899));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48322));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44282));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity
    public void G() {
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
        s.e(m1006("㘟벖겨ﾚ㘼벣겈ﾛ㘎벺겊ﾍ㘮벱겉ﾩ㘢벦겟ﾐ㘊벡겎ﾖ㘽벫겎ﾆ").intern(), m1006("㘤벬경ﾚ㘿벁겏ﾍ㘹벧겔ﾋ㘛벮겛ﾆ㘟벫겗ﾚ㙫벯견ﾖ㘯벧겕ﾼ㘾벰겈ﾚ㘥벶곀").intern() + this.aC);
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

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected boolean a(long j2, boolean z) {
        HashMap hashMap;
        if (this.z == null) {
            this.z = new g(this.f1566c, this.aB, this.p);
        }
        String str = null;
        if (!TextUtils.isEmpty(this.ab)) {
            hashMap = new HashMap();
            hashMap.put(m1006("㘹벫겎ﾠ㘸벡겟ﾑ㘮").intern(), this.ab);
        } else {
            hashMap = null;
        }
        this.z.a(hashMap);
        this.z.a(new c.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            /* renamed from: ًًٌٌٌٍٍٍَََََُُّّّْْٜٕٜٜٖٝٗٗٛٗ٘ٓٓٙٓٛٚٓٛٓ  reason: not valid java name and contains not printable characters */
            private static int m1007(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 654437905;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٌٍٍَُُِِِّّْْٟٜٖٕٖٕٙ٘ٞٙٛٛ٘ٓ٘ٙٔٔٛٓٗٔ  reason: not valid java name and contains not printable characters */
            private static String m1008(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36515));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 32572));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49991));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, int i2) {
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                tTRewardExpressVideoActivity.aH = true;
                tTRewardExpressVideoActivity.M();
                TTRewardExpressVideoActivity.this.n();
                TTRewardExpressVideoActivity.this.aJ = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.L();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void b(long j3, int i2) {
                if (b.b()) {
                    TTRewardExpressVideoActivity.this.d(m1008("軌罒쌑ﾖ軇罙쌨ﾺ軑罎쌨ﾍ").intern());
                } else {
                    TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = TTRewardExpressVideoActivity.this.aK;
                    if (rewardAdInteractionListener != null) {
                        rewardAdInteractionListener.onVideoError();
                    }
                }
                if (!TTRewardExpressVideoActivity.this.o()) {
                    c cVar = TTRewardExpressVideoActivity.this.z;
                    if (cVar != null) {
                        cVar.l();
                    }
                    TTRewardExpressVideoActivity.this.n();
                    TTRewardExpressVideoActivity.this.aG = true;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a() {
                TTRewardExpressVideoActivity.this.n();
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m1008("軕罞쌳ﾋ軼罏쌬ﾖ軓罣쌳ﾆ軓罙").intern(), 0);
                TTRewardExpressVideoActivity.this.a(m1008("軑罙쌰ﾞ軑罘쌢ﾛ軼罊쌮ﾛ軆罓").intern(), hashMap2);
                c cVar = TTRewardExpressVideoActivity.this.z;
                if (cVar != null) {
                    cVar.l();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a
            public void a(long j3, long j4) {
                c cVar;
                TTRewardExpressVideoActivity.this.aC = j3;
                int i2 = n.h().p(String.valueOf(TTRewardExpressVideoActivity.this.P)).f2221g;
                if (j4 > 0 && ((float) (100 * j3)) / Float.valueOf((float) j4).floatValue() >= i2) {
                    TTRewardExpressVideoActivity.this.L();
                }
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                double C = tTRewardExpressVideoActivity.C();
                double d2 = j3 / 1000;
                Double.isNaN(d2);
                tTRewardExpressVideoActivity.M = (int) (C - d2);
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity2.M <= 0) {
                    tTRewardExpressVideoActivity2.n();
                }
                if (TTRewardExpressVideoActivity.this.W.get() && (cVar = TTRewardExpressVideoActivity.this.z) != null && cVar.t() != null && TTRewardExpressVideoActivity.this.z.t().g()) {
                    TTRewardExpressVideoActivity.this.z.h();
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
        s.e(m1006("㘼벸겐").intern(), m1006("㘽벫겞ﾚ㘤벗겈ﾓ㙱").intern() + str);
        c cVar = this.z;
        if (cVar == null) {
            return false;
        }
        boolean a2 = cVar.a(str, this.p.G(), this.aB.getWidth(), this.aB.getHeight(), null, this.p.J(), j2, this.L);
        if (a2 && !z) {
            d.a(this.f1566c, this.p, m1006("㘹벧겍ﾞ㘹벦겟ﾛ㘔벴겓ﾛ㘮벭").intern(), hashMap);
            F();
            ((TTRewardVideoActivity) this).aI = (int) (System.currentTimeMillis() / 1000);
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
            String intern = m1006("㘤벬겪ﾞ㘾벱겟\uffdf㘿벪겈ﾐ㘼볢겿ﾇ㘨벧겊ﾋ㘢벭겔\uffdf㙱").intern();
            String intern2 = m1006("㘟벖겨ﾚ㘼벣겈ﾛ㘎벺겊ﾍ㘮벱겉ﾩ㘢벦겟ﾐ㘊벡겎ﾖ㘽벫겎ﾆ").intern();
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
                c cVar = this.z;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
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
        this.aF.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.2
            /* renamed from: ًًًًًٌٌٌٌٌٌٍَُُِّّْٖٜٖٖٞٚٗٚٚ٘ٛٛ٘ٚٝٗٚٓٓٔٛ  reason: not valid java name and contains not printable characters */
            private static int m1009(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 1517274019;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٍََُُُّّْْٕٜٜٜٟٜٚٞٙٝٚٚٙٛٛٝٚٙٝٞٞٞٓٙ  reason: not valid java name and contains not printable characters */
            private static String m1010(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 64686));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 40685));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 40771));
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
                TTRewardExpressVideoActivity.this.n();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderSuccess(View view, float f2, float f3) {
        if ((this.p.c() != 1 || !this.p.l()) && !a(this.t, false)) {
            n();
            HashMap hashMap = new HashMap();
            hashMap.put(m1006("㘽베겎ﾋ㘔벱겑ﾖ㘻벝겎ﾆ㘻벧").intern(), 1);
            a(this.aE, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onResume() {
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
            a2.setCallback(new EmptyView.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.3
                /* renamed from: ًًٌٍٍَِِّْْْٜٖٟٟٕٜٕٞٛٙٝٓٗٔٚٗ٘ٛٙٗٙٔٛٗٗٞٚ٘  reason: not valid java name and contains not printable characters */
                private static String m1011(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 23994));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 7460));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 21733));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٌٌٍٍٍََُُُِْٟٜٕٟٟٖٕٟٜٕٟٟٟٚٞٝٝٝ٘ٓٞٚٝٛ  reason: not valid java name and contains not printable characters */
                private static int m1012(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-376558549);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(View view) {
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a(boolean z) {
                    a aVar3 = TTRewardExpressVideoActivity.this.aD;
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
                    a aVar3 = TTRewardExpressVideoActivity.this.aD;
                    if (aVar3 != null) {
                        aVar3.d();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.EmptyView.a
                public void a() {
                    a aVar3 = TTRewardExpressVideoActivity.this.aD;
                    if (aVar3 != null) {
                        aVar3.a();
                    }
                }
            });
            Context context = this.f1566c;
            String str = this.aE;
            com.bytedance.sdk.openadsdk.core.nativeexpress.c cVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.c(context, kVar, str, af.a(str)) { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.4
                /* renamed from: ٌٌََََُِِِّّْْٜٜٕٕٖٕٜٔٗٛٗٓٝٝٛٙٛٞ٘٘ٙٞٞٓٔٙ  reason: not valid java name and contains not printable characters */
                private static String m1013(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 460));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 14501));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 12251));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًٌٍٍََُُُِّّْْْٖٜٜٟٟٜٖٕٟٖٓ٘ٙ٘ٗٓٛٙٛٔٙٔٙ  reason: not valid java name and contains not printable characters */
                private static int m1014(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 727791081;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.core.a.b, com.bytedance.sdk.openadsdk.core.a.c
                public void a(View view, int i2, int i3, int i4, int i5) {
                    super.a(view, i2, i3, i4, i5);
                    TTRewardExpressVideoActivity.this.a(view, i2, i3, i4, i5);
                }
            };
            cVar.a(nativeExpressView);
            cVar.a(this.aD);
            boolean isEmpty = TextUtils.isEmpty(this.ab);
            String intern = m1006("㘹벫겎ﾠ㘸벡겟ﾑ㘮").intern();
            if (!isEmpty) {
                HashMap hashMap = new HashMap();
                hashMap.put(intern, this.ab);
                cVar.a(hashMap);
            }
            this.aA.setClickListener(cVar);
            Context context2 = this.f1566c;
            String str2 = this.aE;
            com.bytedance.sdk.openadsdk.core.nativeexpress.b bVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.b(context2, kVar, str2, af.a(str2)) { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.5
                /* renamed from: ًًًٌٌٍٍَََُُُِّٖٖٕٕٕٕٛٝٔٝٗ٘ٝٗٚٞٞٙٔٝٔٞٙٔٚ  reason: not valid java name and contains not printable characters */
                private static int m1015(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 749210840;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٌٌَََُّّّْٜٟٕٜٖٕٜٕٖٚٔٔٛٔٚٞٔٙٛٙٛٚٓ٘ٚٓٔ  reason: not valid java name and contains not printable characters */
                private static String m1016(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 48986));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 64253));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 53667));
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
                    TTRewardExpressVideoActivity.this.a(view, i2, i3, i4, i5);
                }
            };
            bVar.a(nativeExpressView);
            if (!TextUtils.isEmpty(this.ab)) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(intern, this.ab);
                bVar.a(hashMap2);
            }
            bVar.a(this.aD);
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
