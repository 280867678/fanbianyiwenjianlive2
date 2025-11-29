package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class NativeExpressVideoView extends NativeExpressView implements e, c.b, c.AbstractC0066c {

    /* renamed from: a  reason: collision with root package name */
    int f2314a = 1;

    /* renamed from: b  reason: collision with root package name */
    boolean f2315b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f2316c = true;

    /* renamed from: d  reason: collision with root package name */
    int f2317d;
    private ExpressVideoView n;
    private a o;
    private long p;
    private long q;

    public NativeExpressVideoView(@g0 Context context, k kVar, AdSlot adSlot, String str) {
        super(context, kVar, adSlot, str);
    }

    private void j() {
        try {
            this.o = new a();
            this.n = new ExpressVideoView(this.f2324f, this.f2329k, this.f2327i);
            this.n.setShouldCheckNetChange(false);
            this.n.setControllerStatusCallBack(new NativeVideoTsView.a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.1
                /* renamed from: ًًٌٌٍٍٍٍٍََََُِّّْٟٕٖٖٕ٘ٔٙٚٞٓٝٓٚٝٓٞٝٓٓ٘ٔ  reason: not valid java name and contains not printable characters */
                private static int m1467(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-2051664200);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًًٌٌٌٍٍَِِّْْْٟٕٕٕٜٕ٘ٙٙٔ٘ٞٛٞٔٙٚٛٓٔٓٚٓٛٗ  reason: not valid java name and contains not printable characters */
                private static String m1468(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 64100));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 3355));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 40582));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.a
                public void a(boolean z, long j2, long j3, long j4, boolean z2) {
                    NativeExpressVideoView.this.o.f3441a = z;
                    NativeExpressVideoView.this.o.f3445e = j2;
                    NativeExpressVideoView.this.o.f3446f = j3;
                    NativeExpressVideoView.this.o.f3447g = j4;
                    NativeExpressVideoView.this.o.f3444d = z2;
                }
            });
            this.n.setVideoAdLoadListener(this);
            this.n.setVideoAdInteractionListener(this);
            boolean equals = m1465("面힕\uab4bﾚ靣힝\uab4dﾠ靦힜").intern().equals(this.f2327i);
            String intern = m1465("靴히\uab45ﾞ靴힐\uab76ﾞ靣").intern();
            if (equals) {
                this.n.setIsAutoPlay(this.f2315b ? this.f2328j.isAutoPlay() : this.f2316c);
            } else if (intern.equals(this.f2327i)) {
                this.n.setIsAutoPlay(true);
            } else {
                this.n.setIsAutoPlay(this.f2316c);
            }
            if (intern.equals(this.f2327i)) {
                this.n.setIsQuiet(true);
            } else {
                this.n.setIsQuiet(n.h().a(this.f2317d));
            }
            this.n.d();
        } catch (Exception unused) {
            this.n = null;
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.n;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    /* renamed from: ًًًًٌٌٌٌٍٍُِِِّّْْْْٕٟٜٜٛٞٛٝٞٓ٘ٞٙٗٚٞٔٛٛٔ  reason: not valid java name and contains not printable characters */
    private static String m1465(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38663));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55288));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43817));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍََِّْٖٟٕٖٕٕٖ٘ٗٛٛٓٛٗ٘ٞٓٞٝٝٓ٘ٛٗٛٚٞٙ  reason: not valid java name and contains not printable characters */
    private static int m1466(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 703049876;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7aﾔ靮히\uab7fﾖ靣힝\uab46").intern());
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab6eﾚ靳ힻ\uab5cﾍ靵힝\uab47ﾋ靗힔\uab48ﾆ靓힑\uab44ﾚ霫힕\uab6aﾊ靵힊\uab4cﾑ靳ퟂ").intern() + this.p);
        return this.p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        if (this.n.getNativeVideoController().w()) {
            return 1;
        }
        return this.f2314a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void a_() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾼ靨힕\uab59ﾓ面힌\uab4c").intern());
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoAdComplete();
        }
        this.f2314a = 5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void b() {
        super.b();
        this.f2326h.a((e) this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void c() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾾ靣ힻ\uab46ﾑ靳힑\uab47ﾊ面\ud7a8\uab45ﾞ靾").intern());
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoAdContinuePlay();
        }
        this.f2314a = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab64ﾊ靳힝\uab7fﾖ靣힝\uab46ￓ靪힍\uab5dﾚ霽").intern() + z);
        ExpressVideoView expressVideoView = this.n;
        if (expressVideoView != null && expressVideoView.getNativeVideoController() != null) {
            this.n.getNativeVideoController().c(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void e(int i2) {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab6aﾗ靦힖\uab4eﾚ靑힑\uab4dﾚ靨\ud7ab\uab5dﾞ靳힝ꬅﾌ靳힙\uab5dﾚ靓힁\uab59ﾚ霽").intern() + i2);
        if (i2 == 1) {
            this.n.a(0L, true, false);
        } else if (i2 == 2 || i2 == 3) {
            this.n.setCanInterruptVideoPlay(true);
            this.n.performClick();
        } else if (i2 == 4) {
            this.n.getNativeVideoController().l();
        } else if (i2 == 5) {
            this.n.a(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.AbstractC0066c
    public void f() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾳ靨힙\uab4d").intern());
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoLoad();
        }
    }

    public a getVideoModel() {
        return this.o;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.n;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void a() {
        this.m = new FrameLayout(this.f2324f);
        this.f2317d = af.d(this.f2329k.J());
        a(this.f2317d);
        j();
        addView(this.m, new FrameLayout.LayoutParams(-1, -1));
        super.a();
        this.f2325g.setBackgroundColor(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void d() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾾ靣\ud7a8\uab48ﾊ靴힝\uab4d").intern());
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoAdPaused();
        }
        this.f2314a = 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void e() {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾾ靣\ud7ab\uab5dﾞ靵힌\uab79ﾓ靦힁").intern());
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoAdStartPlay();
        }
        this.f2314a = 2;
    }

    void a(int i2) {
        int c2 = n.h().c(i2);
        if (3 == c2) {
            this.f2315b = false;
            this.f2316c = false;
        } else if (1 == c2 && u.d(this.f2324f)) {
            this.f2315b = false;
            this.f2316c = true;
        } else if (2 == c2) {
            if (u.e(this.f2324f) || u.d(this.f2324f)) {
                this.f2315b = false;
                this.f2316c = true;
            }
        } else if (4 == c2) {
            this.f2315b = true;
        }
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
            String intern = m1465("靂힀\uab59ﾍ面힋\uab5aﾩ靮힝\uab5e").intern();
            s.b(intern, m1465("靱힑\uab4dﾚ靨\ud7af\uab40ﾛ靳힐ꬓ").intern() + f2);
            s.b(intern, m1465("靱힑\uab4dﾚ靨ힰ\uab4cﾖ靠힐\uab5dￅ").intern() + g2);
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
            this.m.addView(this.n);
            this.n.a(0L, true, false);
            setShowAdInteractionView(false);
        }
        super.a(mVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(int i2, i iVar) {
        if (i2 != -1 && iVar != null) {
            if (i2 == 4 && this.f2327i == m1465("靣힊\uab48ﾈ靘힙\uab4d").intern()) {
                ExpressVideoView expressVideoView = this.n;
                if (expressVideoView != null) {
                    expressVideoView.performClick();
                    return;
                }
                return;
            }
            super.a(i2, iVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.b
    public void a(long j2, long j3) {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab79ﾍ靨힟\uab5bﾚ靴힋\uab7cﾏ靣힙\uab5dﾚ霫힛\uab5cﾍ靵힝\uab47ﾋ霽").intern() + j2 + m1465("霫힜\uab5cﾍ靦힌\uab40ﾐ革ퟂ").intern() + j3);
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onProgressUpdate(j2, j3);
        }
        int i2 = this.f2314a;
        if (!(i2 == 5 || i2 == 3 || j2 <= this.p)) {
            this.f2314a = 2;
        }
        this.p = j2;
        this.q = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c.AbstractC0066c
    public void a(int i2, int i3) {
        s.b(m1465("靉힙\uab5dﾖ靱힝\uab6cﾇ靷힊\uab4cﾌ靴\ud7ae\uab40ﾛ面힗\uab7fﾖ面힏").intern(), m1465("靨힖\uab7fﾖ靣힝\uab46ﾺ靵힊\uab46ﾍ霫힝\uab5bﾍ靨힊\uab6aﾐ靣힝ꬓ").intern() + i2 + m1465("霫힝\uab51ﾋ靵힙\uab6aﾐ靣힝ꬓ").intern() + i3);
        TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener = this.l;
        if (expressVideoAdListener != null) {
            expressVideoAdListener.onVideoError(i2, i3);
        }
        this.p = this.q;
        this.f2314a = 4;
    }
}
