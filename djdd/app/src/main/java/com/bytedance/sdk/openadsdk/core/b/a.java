package com.bytedance.sdk.openadsdk.core.b;

import a.b.a.g0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BannerExpressView.java */
/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1940a;

    /* renamed from: b  reason: collision with root package name */
    private NativeExpressView f1941b;

    /* renamed from: c  reason: collision with root package name */
    private NativeExpressView f1942c;

    /* renamed from: d  reason: collision with root package name */
    private k f1943d;

    /* renamed from: e  reason: collision with root package name */
    private AdSlot f1944e;

    /* renamed from: f  reason: collision with root package name */
    private TTNativeExpressAd.ExpressAdInteractionListener f1945f;

    /* renamed from: g  reason: collision with root package name */
    private int f1946g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1947h;

    /* renamed from: i  reason: collision with root package name */
    private String f1948i = m1259("ࠣꦅ슝ﾑࠤꦖ슬ﾞࠥ").intern();

    public a(@g0 Context context, k kVar, AdSlot adSlot) {
        super(context);
        this.f1940a = context;
        this.f1943d = kVar;
        this.f1944e = adSlot;
        g();
    }

    private void g() {
        this.f1941b = new NativeExpressView(this.f1940a, this.f1943d, this.f1944e, this.f1948i);
        addView(this.f1941b, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!this.f1947h) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(a(this.f1941b)).with(b(this.f1942c));
            animatorSet.setDuration(this.f1946g).start();
            this.f1942c.setVisibility(0);
            this.f1947h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        NativeExpressView nativeExpressView = this.f1941b;
        this.f1941b = this.f1942c;
        this.f1942c = nativeExpressView;
        NativeExpressView nativeExpressView2 = this.f1942c;
        if (nativeExpressView2 != null) {
            removeView(nativeExpressView2);
            this.f1942c.i();
            this.f1942c = null;
        }
    }

    /* renamed from: ًٌٍٍَُِّّّّّّْْٕٟٟٕٟٟٕٖٖٚٗٞٚٚٚٙٛٛٚٓٞٗٛٚٗ  reason: not valid java name and contains not printable characters */
    private static String m1259(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2113));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43492));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49907));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍٍُُُّّّْٟٕٖٜٖٜٜٟٖٝ٘ٛٓٗ٘ٝٛٙٔٙٝٚٗٙٞٔٔ٘  reason: not valid java name and contains not printable characters */
    private static int m1260(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 542893676;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public NativeExpressView d() {
        return this.f1942c;
    }

    public void e() {
        NativeExpressView nativeExpressView = this.f1942c;
        if (nativeExpressView != null) {
            nativeExpressView.g();
        }
    }

    public boolean f() {
        return this.f1942c != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void b() {
        NativeExpressView nativeExpressView = this.f1941b;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.f1941b.i();
            this.f1941b = null;
        }
        NativeExpressView nativeExpressView2 = this.f1942c;
        if (nativeExpressView2 != null) {
            removeView(nativeExpressView2);
            this.f1942c.i();
            this.f1942c = null;
        }
    }

    public NativeExpressView c() {
        return this.f1941b;
    }

    public void a(k kVar, AdSlot adSlot) {
        this.f1942c = new NativeExpressView(this.f1940a, kVar, adSlot, this.f1948i);
        this.f1942c.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.b.a.1
            /* renamed from: ًًًٌٍٍٍَِِّّّْٟٕٕٕٟٖٜٚٔٚٛٔٞٝٙٚٗ٘ٙٗٚٛٚٞ٘ٗ  reason: not valid java name and contains not printable characters */
            private static int m1261(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1894748494);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍٍَُُُٖٜٟٕٟٖٕٜٖٗٝٔٚٗٓٗٔٞٝٙٗٗٞٞٝ٘ٛٓٙٗ  reason: not valid java name and contains not printable characters */
            private static String m1262(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44636));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 7587));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 10016));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i2) {
                if (a.this.f1945f != null) {
                    a.this.f1945f.onAdClicked(a.this, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f2, float f3) {
                a.this.a(f2, f3);
                a.this.h();
            }
        });
        this.f1942c.setVisibility(8);
        addView(this.f1942c, new ViewGroup.LayoutParams(-1, -1));
    }

    public void a(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.f1945f = expressAdInteractionListener;
        this.f1941b.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.b.a.2
            /* renamed from: ًًٌٌٌٌَََُُُُُِِّْْْٟٟٕٖٕٟٖٖٚٔٓٞٙٓٛٝٚ٘ٞٗ  reason: not valid java name and contains not printable characters */
            private static String m1263(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28630));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 22270));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 52624));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍَََََُُِْْٖٖٕٕٖٖٜٟٖٕٙ٘ٚٞٙ٘ٚٛٛٓ٘ٙٙٗٛٔ  reason: not valid java name and contains not printable characters */
            private static int m1264(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2040203567);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i2) {
                if (a.this.f1945f != null) {
                    a.this.f1945f.onAdClicked(a.this, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str, int i2) {
                if (a.this.f1945f != null) {
                    a.this.f1945f.onRenderFail(a.this, str, i2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f2, float f3) {
                a.this.a(f2, f3);
                if (a.this.f1945f != null) {
                    a.this.f1945f.onRenderSuccess(a.this, f2, f3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f2, float f3) {
        int a2 = (int) ag.a(this.f1940a, f2);
        int a3 = (int) ag.a(this.f1940a, f3);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(a2, a3);
        }
        layoutParams.width = a2;
        layoutParams.height = a3;
        setLayoutParams(layoutParams);
    }

    private ObjectAnimator b(NativeExpressView nativeExpressView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nativeExpressView, m1259("࠵ꦖ슒ﾑ࠲ꦈ슒ﾋࠨꦋ슝ﾧ").intern(), getWidth(), CropImageView.DEFAULT_ASPECT_RATIO);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.core.b.a.3
            /* renamed from: ًًًًًٌٌٌٍََُِّّّّْٟٜٟٜٜٟ٘ٝٚٙ٘ٗٝٝٓٝٝٝ٘ٙٝٛ  reason: not valid java name and contains not printable characters */
            private static int m1265(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1331922891;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌََُُِِِِّْْْْْْٕٟٖٖٟٜٕٕ٘ٝٔٚٛٔٔٝٚٚٙٝٓٗٝ  reason: not valid java name and contains not printable characters */
            private static String m1266(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 39318));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 7040));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13228));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f1947h = false;
                a.this.i();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return ofFloat;
    }

    public void a() {
        NativeExpressView nativeExpressView = this.f1941b;
        if (nativeExpressView != null) {
            nativeExpressView.g();
        }
    }

    public void a(int i2) {
        this.f1946g = i2;
    }

    private ObjectAnimator a(NativeExpressView nativeExpressView) {
        return ObjectAnimator.ofFloat(nativeExpressView, m1259("࠵ꦖ슒ﾑ࠲ꦈ슒ﾋࠨꦋ슝ﾧ").intern(), CropImageView.DEFAULT_ASPECT_RATIO, -getWidth());
    }
}
