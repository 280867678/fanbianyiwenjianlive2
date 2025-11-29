package com.bytedance.sdk.openadsdk.component.banner;

import a.b.a.g0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.dislike.b;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BannerView.java */
/* loaded from: classes.dex */
public class d extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1775a;

    /* renamed from: b  reason: collision with root package name */
    private c f1776b;

    /* renamed from: c  reason: collision with root package name */
    private c f1777c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f1778d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f1779e;

    /* renamed from: f  reason: collision with root package name */
    private b f1780f;

    /* renamed from: g  reason: collision with root package name */
    private int f1781g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1782h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1783i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1784j = false;

    public d(@g0 Context context) {
        super(context);
        this.f1775a = context;
        g();
    }

    private void g() {
        this.f1776b = new c(this.f1775a);
        addView(this.f1776b, new FrameLayout.LayoutParams(-1, -1));
        i();
        h();
    }

    private void h() {
        if (!this.f1784j) {
            this.f1784j = true;
            this.f1778d = new ImageView(this.f1775a);
            this.f1778d.setImageResource(z.d(n.a(), m1154("見졎䮩ﾛ益졉䮚ﾖ凞졟䮩ﾖ精졕䮘").intern()));
            this.f1778d.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f1778d.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.banner.d.1
                /* renamed from: ًًًٌٍٍٍٍََُِِِِّّْْٟٟٖٖٗٚٝٔٞٝٙٓٝٙٚٗٚٞٚٓٗ  reason: not valid java name and contains not printable characters */
                private static int m1155(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1333184207;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٍٍَََُِِِِّْْٜٟٟٕٖٕٖٟٛٛٞٙٝٚٞٗ٘ٔٔٞٔٗٞٔٛٞ  reason: not valid java name and contains not printable characters */
                private static String m1156(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 62782));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 56436));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 54461));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (d.this.f1780f != null) {
                        d.this.f1780f.showDislikeDialog();
                    }
                }
            });
            int a2 = (int) ag.a(this.f1775a, 15.0f);
            int a3 = (int) ag.a(this.f1775a, 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a2, a2);
            layoutParams.gravity = 8388661;
            layoutParams.topMargin = a3;
            layoutParams.rightMargin = a3;
            addView(this.f1778d, layoutParams);
            ag.a(this.f1778d, a2, a2, a2, a2);
        }
    }

    private void i() {
        if (!this.f1783i) {
            this.f1783i = true;
            this.f1779e = new ImageView(this.f1775a);
            this.f1779e.setImageResource(z.d(n.a(), m1154("見졎䮩ﾞ祥졥䮚ﾐ神졕䮩ﾌ﨓졛䮚ﾓ").intern()));
            this.f1779e.setScaleType(ImageView.ScaleType.FIT_XY);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(20, 20);
            layoutParams.gravity = 8388693;
            addView(this.f1779e, layoutParams);
        }
    }

    private void j() {
        ImageView imageView = this.f1779e;
        if (imageView != null) {
            bringChildToFront(imageView);
        }
        ImageView imageView2 = this.f1778d;
        if (imageView2 != null) {
            bringChildToFront(imageView2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        c cVar = this.f1776b;
        this.f1776b = this.f1777c;
        this.f1777c = cVar;
        this.f1777c.b();
    }

    /* renamed from: ًًٍَُُُُِِِْْْٟٕٟٕٖٕٕٜٖٖٚٔٙٔٗٛٓٚٝٔٗٚٓٛٗٔ  reason: not valid java name and contains not printable characters */
    private static int m1153(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2123988070;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٌَُُِِّّّْْْْْْْْْٕٜٟٖٗٞٔٚٚٓٚ٘ٙٞ٘ٛ  reason: not valid java name and contains not printable characters */
    private static String m1154(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64126));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51258));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19446));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        j();
    }

    public c c() {
        return this.f1777c;
    }

    public View d() {
        return this.f1778d;
    }

    public void e() {
        if (!this.f1782h) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(a(this.f1776b)).with(b(this.f1777c));
            animatorSet.setDuration(this.f1781g).start();
            this.f1777c.setVisibility(0);
            this.f1782h = true;
        }
    }

    public boolean f() {
        c cVar = this.f1777c;
        return (cVar == null || cVar.a() == null) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1783i = false;
        this.f1784j = false;
    }

    public c b() {
        return this.f1776b;
    }

    private ObjectAnimator b(final c cVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cVar, m1154("見졈䮗ﾑ嗀졖䮗ﾋ益졕䮘ﾧ").intern(), getWidth(), CropImageView.DEFAULT_ASPECT_RATIO);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.component.banner.d.2
            /* renamed from: ًًًٌٌٌٌٍٍَُُُِِِّْٟٕٜٕٟٟٖٕٟٕٝٓٓٙٚٙٗٚٓٛٔٓ  reason: not valid java name and contains not printable characters */
            private static String m1157(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19644));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 36588));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 35416));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍَُُِِِِّْْْْٕٕٟٟٖٟٜٜٟٞٓٗٙٓٗٛٓٙٗٙٝ٘ٚٞٓ  reason: not valid java name and contains not printable characters */
            private static int m1158(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1132800134);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                d.this.f1782h = false;
                d.this.k();
                c cVar2 = cVar;
                if (cVar2 != null) {
                    d.this.a(cVar2.a());
                }
                s.b(m1157("䳨躸訚ﾞ䳒躂訽ﾍ䳽躈").intern(), m1157("䳯躠訑ﾻ䳹軌訝ﾱ䳸").intern());
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                s.b(m1157("䳨躸訚ﾞ䳒躂訽ﾍ䳽躈").intern(), m1157("䳯躠訑ﾻ䳹軌訋ﾫ䳽躾訌").intern());
            }
        });
        return ofFloat;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        j();
    }

    public void a() {
        this.f1777c = new c(this.f1775a);
        this.f1777c.setVisibility(8);
        addView(this.f1777c, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2) {
        super.addView(view, i2);
        j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        this.f1780f = bVar;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, int i3) {
        super.addView(view, i2, i3);
        j();
    }

    public void a(int i2) {
        this.f1781g = i2;
    }

    private ObjectAnimator a(c cVar) {
        return ObjectAnimator.ofFloat(cVar, m1154("見졈䮗ﾑ嗀졖䮗ﾋ益졕䮘ﾧ").intern(), CropImageView.DEFAULT_ASPECT_RATIO, -getWidth());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(k kVar) {
        b bVar = this.f1780f;
        if (bVar != null && kVar != null) {
            bVar.a(kVar);
        }
    }
}
