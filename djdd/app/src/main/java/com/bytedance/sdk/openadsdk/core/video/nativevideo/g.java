package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.c.a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.b;
import com.bytedance.sdk.openadsdk.core.widget.d;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;
import java.util.Locale;

/* compiled from: NativeVideoDetailLayout.java */
/* loaded from: classes.dex */
public class g extends h {
    private TextView I;
    private ImageView J;
    private View K;
    private TextView L;
    private TextView M;
    private TextView N;
    private ImageView O;
    private View P;
    private ImageView Q;
    private TextView R;
    private View S;
    private SeekBar T;
    private TextView U;
    private TextView V;
    private ImageView W;
    private boolean aA;
    private ColorStateList ag;
    private float ah;
    private boolean ak;
    private int al;
    private int am;
    private d an;
    private float aq;
    private ColorStateList ar;
    private float as;
    private float au;
    private ColorStateList av;
    private float aw;
    private boolean az;
    private final ai X = new ai(this);
    private boolean Y = false;
    private boolean Z = false;
    private int aa = 0;
    private int ab = 0;
    private int ac = 0;
    private int ad = 0;
    private int ae = 0;
    private final Rect af = new Rect();
    private final Rect ai = new Rect();
    private int aj = 0;
    private boolean ao = false;
    private final View.OnTouchListener ap = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.7

        /* renamed from: b  reason: collision with root package name */
        private float f2525b;

        /* renamed from: ًٌٍٍٍََُُِِِِّْْْٟٜٖٖٜٟٖٞٔٗٛ٘ٞٝٛٓٝٗٛٔٞٚ٘  reason: not valid java name and contains not printable characters */
        private static String m1663(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58296));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23135));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32931));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍَََُُِِِّْْْْْٜٖٟٟٟٜٟٜٜٕٗٚٞ٘ٔٙٔٔٞ  reason: not valid java name and contains not printable characters */
        private static int m1664(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-334384951);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            float x = motionEvent.getX();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                boolean z = true;
                if (actionMasked == 1) {
                    g gVar = g.this;
                    if (Math.abs(this.f2525b - motionEvent.getX()) >= 10.0f) {
                        z = false;
                    }
                    gVar.ao = z;
                } else if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.f2525b = x;
            }
            return false;
        }
    };
    private final Rect at = new Rect();
    private final Rect ax = new Rect();
    private final Rect ay = new Rect();

    public g(Context context, View view, boolean z, EnumSet<b.a> enumSet, k kVar, c cVar, boolean z2) {
        super(context, view, z, enumSet, kVar, cVar, z2);
        this.al = 0;
        this.am = 0;
        this.an = null;
        this.z = StubApp.getOrigApplicationContext(n.a().getApplicationContext());
        c(z2);
        this.f2526a = view;
        this.u = z;
        this.an = new d(this);
        this.an.a(this.u);
        DisplayMetrics displayMetrics = this.z.getResources().getDisplayMetrics();
        this.al = displayMetrics.widthPixels;
        this.am = displayMetrics.heightPixels;
        this.x = enumSet == null ? EnumSet.noneOf(b.a.class) : enumSet;
        this.E = cVar;
        this.y = kVar;
        c(8);
        a(context, this.f2526a);
        a();
        n();
    }

    private void y() {
        DisplayMetrics displayMetrics = this.z.getResources().getDisplayMetrics();
        TextView textView = this.V;
        String intern = m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇖≑ﾞ΄㇊≎ﾠΈ㇊≕ﾐΙㇺ≟ﾊ·㇉≊ﾜΙ㇀≜ﾑ").intern();
        String intern2 = m1649("Ο㇑≦ﾌΘ㇝≐ﾑΑ㇌∈ￊ").intern();
        if (textView != null) {
            this.aq = textView.getTextSize();
            this.V.setTextSize(2, 14.0f);
            this.ar = this.V.getTextColors();
            if (this.ar != null) {
                this.V.setTextColor(z.i(this.z, intern2));
            }
            this.as = this.V.getAlpha();
            this.V.setAlpha(0.85f);
            this.V.setShadowLayer(CropImageView.DEFAULT_ASPECT_RATIO, ag.a(this.z, 0.5f), ag.a(this.z, 0.5f), z.i(this.z, intern));
            ViewGroup.LayoutParams layoutParams = this.V.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.at.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                ag.b(this.V, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.at.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.at.bottom);
            }
        }
        TextView textView2 = this.U;
        if (textView2 != null) {
            this.au = textView2.getTextSize();
            this.U.setTextSize(2, 14.0f);
            this.av = this.U.getTextColors();
            if (this.av != null) {
                this.U.setTextColor(z.i(this.z, intern2));
            }
            this.aw = this.U.getAlpha();
            this.U.setAlpha(0.85f);
            this.U.setShadowLayer(CropImageView.DEFAULT_ASPECT_RATIO, ag.a(this.z, 0.5f), ag.a(this.z, 0.5f), z.i(this.z, intern));
            ViewGroup.LayoutParams layoutParams2 = this.U.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.ax.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Rect rect = this.ax;
                ag.b(this.U, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.ay.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.W;
                Rect rect2 = this.ay;
                ag.b(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.ay.bottom);
            }
        }
        ImageView imageView3 = this.W;
        if (imageView3 != null) {
            imageView3.setImageDrawable(z.c(this.z, m1649("Ο㇑≦ﾌ\u0383㇗≐ﾑ\u0380ㇺ≟ﾊ·㇉≊ﾜΙ㇀≜ﾑ").intern()));
        }
        TextView textView3 = this.M;
        if (textView3 != null) {
            this.ag = textView3.getTextColors();
            if (this.ag != null) {
                this.M.setTextColor(z.i(this.z, intern2));
            }
            this.ah = this.M.getAlpha();
            this.M.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.M.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.ai.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                Rect rect3 = this.ax;
                ag.b(this.M, (int) TypedValue.applyDimension(1, 1.0f, displayMetrics), rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.K;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.aj = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.K.setLayoutParams(layoutParams5);
            this.K.setBackgroundResource(z.d(this.z, m1649("Ο㇑≦ﾌ\u0383㇄≝ﾐΜㇺ≟ﾊ·㇉≊ﾜΙ㇀≜ﾑδ㇑≖ﾏ").intern()));
        }
        b(this.ak, true);
    }

    private void z() {
        TextView textView = this.V;
        String intern = m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇖≑ﾞΏ㇊≎ﾠΈ㇊≕ﾐΙ").intern();
        if (textView != null) {
            textView.setTextSize(0, this.aq);
            ColorStateList colorStateList = this.ar;
            if (colorStateList != null) {
                this.V.setTextColor(colorStateList);
            }
            this.V.setAlpha(this.as);
            this.V.setShadowLayer(ag.a(this.z, 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, z.i(this.z, intern));
            TextView textView2 = this.V;
            Rect rect = this.at;
            ag.b(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.U;
        if (textView3 != null) {
            textView3.setTextSize(0, this.au);
            ColorStateList colorStateList2 = this.av;
            if (colorStateList2 != null) {
                this.U.setTextColor(colorStateList2);
            }
            this.U.setAlpha(this.aw);
            this.U.setShadowLayer(ag.a(this.z, 1.0f), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, z.i(this.z, intern));
            TextView textView4 = this.U;
            Rect rect2 = this.ax;
            ag.b(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            Rect rect3 = this.ay;
            ag.b(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.W;
        if (imageView2 != null) {
            imageView2.setImageDrawable(z.c(this.z, m1649("Ο㇑≦ﾚ΅㇉≘ﾍΌ㇀≦ﾉ\u0382㇁≜ﾐ").intern()));
        }
        TextView textView5 = this.M;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.ag;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.M.setAlpha(this.ah);
            TextView textView6 = this.M;
            Rect rect4 = this.ax;
            ag.b(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.K;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.aj;
            this.K.setLayoutParams(layoutParams);
            this.K.setBackgroundResource(z.d(this.z, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇇≕ﾞΈ㇎≦ﾛΎ㇖≚ﾠΌ㇗≘ﾛ\u0382㇀≗ﾋ").intern()));
        }
        b(this.ak, true);
    }

    /* renamed from: ًًٌٌٌٍٍََََُْْٖٖٟٜٟٕٜٓٛٓٔٚٗ٘ٔٚٛٗٔٙ٘ٗٛٝٚٔ  reason: not valid java name and contains not printable characters */
    private static String m1649(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1003));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12709));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8761));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََُُُِِّْٖٜٕٟٝٔٓٛٝٗ٘ٛٚٔٝٙٞٚٞٙٝٗٔ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static int m1650(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1835043531);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b() {
        this.X.removeMessages(1);
        this.X.sendMessageDelayed(this.X.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void c() {
        this.X.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void d() {
        k kVar;
        ag.f(this.f2529d);
        ag.f(this.f2530e);
        ag.e(this.P);
        if (!(this.f2531f == null || (kVar = this.y) == null || kVar.t() == null || this.y.t().f() == null)) {
            ag.f(this.f2531f);
            e.a(this.z).a(this.y.t().f(), this.f2531f);
        }
        if (this.f2528c.getVisibility() == 0) {
            ag.a(this.f2528c, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void e() {
        a(false, this.u);
        v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void f() {
        ag.e(this.f2529d);
        ag.e(this.P);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void g() {
        this.T.setProgress(0);
        this.T.setSecondaryProgress(0);
        this.o.setProgress(0);
        this.o.setSecondaryProgress(0);
        TextView textView = this.U;
        Context context = this.z;
        String intern = m1649("Ο㇑≦ￏϛㇺ∉ￏ").intern();
        textView.setText(z.b(context, intern));
        this.V.setText(z.b(this.z, intern));
        c(8);
        if (x()) {
            this.f2527b.setVisibility(8);
        }
        ImageView imageView = this.f2531f;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        c(8);
        ag.a(this.S, 8);
        ag.a(this.f2533h, 8);
        ag.a(this.f2534i, 8);
        ag.a(this.f2535j, 8);
        ag.a(this.f2536k, 8);
        ag.a(this.l, 8);
        ag.a(this.m, 8);
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.e.b
    public boolean h() {
        return this.Y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean i() {
        return this.u;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.e.b
    public void j() {
        a(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean k() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public void l() {
        j();
        b(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public boolean m() {
        com.bytedance.sdk.openadsdk.core.widget.e eVar = this.A;
        return eVar != null && eVar.a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void c(int i2) {
        this.w = i2;
        ag.a(this.f2526a, i2);
        if (i2 != 0) {
            this.aA = false;
        } else if (this.az) {
            this.aA = true;
        }
    }

    private void e(boolean z) {
        if (z) {
            y();
        } else {
            z();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(Context context, View view) {
        super.a(context, view);
        this.I = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇇≘ﾜ\u0380").intern()));
        this.J = (ImageView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇆≕ﾐΘ㇀").intern()));
        this.K = view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇑≖ﾏδ㇉≘ﾆ΄㇐≍").intern()));
        this.O = (ImageView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇃≌ﾓ·㇖≚ﾍΎ㇀≗ﾠΉ㇄≚ﾔ").intern()));
        this.L = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇑≐ﾋ·㇀").intern()));
        this.M = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇑≖ﾏδ㇑≐ﾋ·㇀").intern()));
        this.N = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇆≌ﾍΙ㇀≗ﾋδ㇑≐ﾒΎ").intern()));
        this.P = view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇉≖ﾞΏ㇌≗ﾘδ㇗≜ﾋΙ㇜").intern()));
        this.Q = (ImageView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇗≜ﾋΙ㇜").intern()));
        this.R = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇗≜ﾋΙ㇜≦ﾛΎ㇖").intern()));
        this.T = (SeekBar) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇖≜ﾚ\u0380㇇≘ﾍ").intern()));
        this.U = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇑≐ﾒΎㇺ≕ﾚ\u038d㇑≦ﾋ\u0382㇈≜").intern()));
        this.V = (TextView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇑≐ﾒΎㇺ≉ﾓΊ㇜").intern()));
        this.S = view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇄≝ﾠΉ㇊≍ﾋ΄㇈≦ﾓΊ㇜≖ﾊΟ").intern()));
        this.W = (ImageView) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇄≝ﾠ\u038d㇐≕ﾓδ㇖≚ﾍΎ㇀≗").intern()));
        this.f2532g = (ViewStub) view.findViewById(z.e(context, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇄≝ﾠΈ㇊≏ﾚΙ").intern()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b(@h0 ViewGroup viewGroup) {
        View view;
        s.e(m1649("έ㇐≕ﾓθ㇆≋ﾚΎ㇋").intern(), m1649("ί㇀≍ﾞ\u0382㇉∙ﾚΓ㇌≍ﾹΞ㇉≕ﾬΈ㇗≜ﾚ΅ㆋ∗\uffd1υㆋ").intern());
        if (viewGroup != null && (view = this.f2526a) != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.Y = false;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2526a.getLayoutParams();
            marginLayoutParams.width = this.ac;
            marginLayoutParams.height = this.ad;
            marginLayoutParams.leftMargin = this.ab;
            marginLayoutParams.topMargin = this.aa;
            this.f2526a.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(3, this.ae);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                Rect rect = this.af;
                ag.b(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
            }
            a(true);
            this.W.setImageDrawable(z.c(this.z, m1649("Ο㇑≦ﾚ΅㇉≘ﾍΌ㇀≦ﾉ\u0382㇁≜ﾐ").intern()));
            this.T.setThumb(z.c(this.z, m1649("Ο㇑≦ﾌΎ㇀≒ﾠΟ㇍≌ﾒΉㇺ≗ﾐΙ㇈≘ﾓ").intern()));
            this.T.setThumbOffset(0);
            a.a(this.f2526a, true);
            e(this.Y);
            ag.a(this.K, 8);
            if (this.x.contains(b.a.f2494b)) {
                ag.a(this.I, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a() {
        super.a();
        this.an.a(this.f2526a);
        int i2 = 8;
        ag.a(this.J, (this.u || this.x.contains(b.a.f2493a)) ? 8 : 0);
        this.J.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.1
            /* renamed from: ٌٌٌٍٍَََُُُُّّْٖٟٖٟٖٖٖٟٜٗٔٝٓ٘ٛٛٞٝٞٔٛٝٞٛٝ  reason: not valid java name and contains not printable characters */
            private static String m1651(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 16036));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 36726));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 15763));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٍٍََََُُِِِّّّٟٕٜٕٕ٘ٞٙ٘ٞٙٓٛٗٚٞٛٛٗٚ  reason: not valid java name and contains not printable characters */
            private static int m1652(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-1189597237);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.c(gVar, view);
                }
            }
        });
        TextView textView = this.I;
        if (!this.u || this.x.contains(b.a.f2494b)) {
            i2 = 0;
        }
        ag.a(textView, i2);
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.2
            /* renamed from: ًًٌٌٌٌٍََُُِّّّْْٜٟٖٕٕٖٖٟٕٕٜٖٜٟٜٟٝٞٚٚٗٗٔ  reason: not valid java name and contains not printable characters */
            private static String m1653(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 52150));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 24356));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 3028));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍٍٍٍََُُّّْْٕٕٜٟٟٛٗٔٝٗٚٞٓٓ٘ٞٝٛٙٝٝٚٛ  reason: not valid java name and contains not printable characters */
            private static int m1654(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 2043876266;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.d(gVar, view);
                }
            }
        });
        this.O.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.3
            /* renamed from: ًًًٌٌٌٌٌََُُِِِِِّّّْٜٟٜٙٚٗٗٙٛٙٔٝٚٚ٘ٞ٘ٝٓ  reason: not valid java name and contains not printable characters */
            private static String m1655(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 63260));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 40898));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 21320));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍٍَُّّْٟٕٕٜٟٜٜٟٜٕٓٓٗٝٛٛ٘ٓٞٚٗٓٞٙٚٞٔ  reason: not valid java name and contains not printable characters */
            private static int m1656(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-133035338);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.e(gVar, view);
                }
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.4
            /* renamed from: ًًًٌٍَََِّّْْٕٖٜٟٜٕٕٜٞٗ٘ٞٙٗٓٔٙٛٞٚٝٓٝٛٗٛٓ  reason: not valid java name and contains not printable characters */
            private static int m1657(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-536337418);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٍَََُِِِِِِّّّْْٕٟٜٖٜٚٚٔٚٝٝٗ٘ٔٝٓٛٓٚ  reason: not valid java name and contains not printable characters */
            private static String m1658(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 36092));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 36038));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 65493));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                g.this.b(false, true);
                g.this.f();
                g.this.d();
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.f(gVar, view);
                }
            }
        });
        this.W.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.5
            /* renamed from: ًًًًٌٍٍٍٍٍََُّْْْٜٖٖٟٜ٘ٛٞٙٔٔ٘ٗٛٙٝٓٝٛ٘ٝٞٝ  reason: not valid java name and contains not printable characters */
            private static String m1659(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 32686));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 1704));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 52673));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًًًٌٌٌَََُِِِِّّّْْْٟٜٕٖٕٕٕٓٚٗٓٗٗٝٚٓ  reason: not valid java name and contains not printable characters */
            private static int m1660(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-562109518);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.b(gVar, view);
                }
            }
        });
        this.T.setThumbOffset(0);
        this.T.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.g.6
            /* renamed from: ًًًًًٌٍُِّّْْْٜٟٕٖٟٕٜٕٚٙٛٓٗٛٗٔ٘ٚٔٓ٘ٝٗٚٛٝ  reason: not valid java name and contains not printable characters */
            private static String m1661(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 27053));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 32133));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 7587));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍٍَََُُُُُِِِّْْٟٖٕٖٕٕٙٙٗٝٔٙ٘ٔٛ٘ٔٙٞٞٔ  reason: not valid java name and contains not printable characters */
            private static int m1662(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 471603513;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                if (g.this.r()) {
                    g gVar = g.this;
                    gVar.B.a(gVar, i3, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!g.this.Y && g.this.z != null) {
                    seekBar.setThumb(z.c(n.a(), m1661("槙緱᷼ﾌ槈締᷈ﾠ槙緭ᷖﾒ槏線ᷓﾍ槈緶᷐").intern()));
                }
                if (g.this.r()) {
                    seekBar.setThumbOffset(0);
                    g gVar = g.this;
                    gVar.B.b(gVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!g.this.Y && g.this.z != null) {
                    seekBar.setThumb(z.c(n.a(), m1661("槙緱᷼ﾌ槈締᷈ﾠ槙緭ᷖﾒ槏線᷍ﾐ槟編᷂ﾓ").intern()));
                }
                if (g.this.r()) {
                    seekBar.setThumbOffset(0);
                    g gVar = g.this;
                    gVar.B.a(gVar, seekBar.getProgress());
                }
            }
        });
        this.T.setOnTouchListener(this.ap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public boolean b(int i2) {
        SeekBar seekBar = this.T;
        return seekBar != null && i2 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void b(boolean z) {
        TextView textView = this.L;
        if (textView != null) {
            int i2 = 8;
            if (this.u) {
                ag.a(textView, 8);
                return;
            }
            if (z) {
                i2 = 0;
            }
            ag.a(textView, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z) {
        int i2 = h() ? this.am : this.q;
        int i3 = h() ? this.al : this.r;
        if (this.t > 0 && this.s > 0 && i2 > 0) {
            if (!i() && !h() && !this.x.contains(b.a.f2496d)) {
                i3 = this.z.getResources().getDimensionPixelSize(z.h(this.z, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇆≖ﾑΟ㇄≐ﾑΎ㇗≦ﾒΊ㇝≑ﾚ\u0382㇂≑ﾋ").intern()));
            }
            int i4 = this.s;
            int i5 = this.t;
            int i6 = (int) (i5 * ((i2 * 1.0f) / i4));
            if (i6 > i3) {
                i2 = (int) (i4 * ((i3 * 1.0f) / i5));
            } else {
                i3 = i6;
            }
            if (!z && !h()) {
                i2 = this.q;
                i3 = this.r;
            }
            this.f2527b.a(i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(String str) {
        TextView textView = this.L;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(int i2) {
        View view = this.S;
        if (view == null || view.getVisibility() != 0) {
            ag.a(this.o, 0);
            this.T.setProgress(i2);
            this.o.setProgress(i2);
            return;
        }
        ag.a(this.o, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(long j2, long j3) {
        this.U.setText(a.a(j3));
        this.V.setText(a.a(j2));
        this.T.setProgress(a.a(j2, j3));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(long j2) {
        this.V.setText(a.a(j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    @SuppressLint({"ClickableViewAccessibility"})
    public void a(k kVar, WeakReference<Context> weakReference, boolean z) {
        String str;
        String str2;
        k kVar2;
        if (kVar != null) {
            a(this.f2526a, n.a());
            a(false, this.u);
            ag.a(this.f2533h, 0);
            ag.a(this.f2534i, 0);
            ag.a(this.f2535j, 0);
            if (!(this.f2534i == null || (kVar2 = this.y) == null || kVar2.t() == null || this.y.t().f() == null)) {
                e.a(this.z).a(this.y.t().f(), this.f2534i);
            }
            if (!TextUtils.isEmpty(kVar.u())) {
                str = kVar.u();
            } else if (!TextUtils.isEmpty(kVar.D())) {
                str = kVar.D();
            } else {
                str = !TextUtils.isEmpty(kVar.E()) ? kVar.E() : "";
            }
            k kVar3 = this.y;
            if (kVar3 != null && kVar3.w() != null && this.y.w().a() != null) {
                ag.a(this.f2536k, 0);
                ag.a(this.l, 4);
                if (this.f2536k != null) {
                    e.a(this.z).a(this.y.w().a(), this.f2536k);
                    this.f2536k.setOnClickListener(this.F);
                    this.f2536k.setOnTouchListener(this.F);
                }
            } else if (!TextUtils.isEmpty(str)) {
                ag.a(this.f2536k, 4);
                ag.a(this.l, 0);
                TextView textView = this.l;
                if (textView != null) {
                    textView.setText(str.substring(0, 1));
                    this.l.setOnClickListener(this.F);
                    this.l.setOnTouchListener(this.F);
                }
            }
            if (this.m != null && !TextUtils.isEmpty(str)) {
                this.m.setText(str);
            }
            ag.a(this.m, 0);
            ag.a(this.n, 0);
            int v = kVar.v();
            String intern = m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇈≖ﾝ\u0382㇉≜ﾠΌ㇊≦ﾛΎ㇑≘ﾖ·").intern();
            if (v == 2 || v == 3) {
                str2 = z.a(this.z, intern);
            } else if (v == 4) {
                str2 = z.a(this.z, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇁≖ﾈ΅㇉≖ﾞΏㇺ≘ﾏ\u0380").intern());
            } else if (v != 5) {
                str2 = z.a(this.z, intern);
            } else {
                str2 = z.a(this.z, m1649("Ο㇑≦ﾉ\u0382㇁≜ﾐδ㇁≐ﾞ·ㇺ≉ﾗ΄㇋≜").intern());
            }
            TextView textView2 = this.n;
            if (textView2 != null) {
                textView2.setText(str2);
                this.n.setOnClickListener(this.F);
                this.n.setOnTouchListener(this.F);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(@h0 ViewGroup viewGroup) {
        if (viewGroup != null && (this.f2526a.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.Y = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2526a.getLayoutParams();
            this.ab = marginLayoutParams.leftMargin;
            this.aa = marginLayoutParams.topMargin;
            this.ac = marginLayoutParams.width;
            this.ad = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.f2526a.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.ae = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.af.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                ag.b(viewGroup, 0, 0, 0, 0);
            }
            a(true);
            this.W.setImageDrawable(z.c(this.z, m1649("Ο㇑≦ﾌ\u0383㇗≐ﾑ\u0380ㇺ≏ﾖΏ㇀≖").intern()));
            this.T.setThumb(z.c(this.z, m1649("Ο㇑≦ﾌΎ㇀≒ﾠΟ㇍≌ﾒΉㇺ≟ﾊ·㇉≊ﾜΙ㇀≜ﾑδ㇖≜ﾓΎ㇆≍ﾐΙ").intern()));
            this.T.setThumbOffset(0);
            a.a(this.f2526a, false);
            e(this.Y);
            ag.a(this.K, 8);
            if (!this.u) {
                ag.a(this.J, 8);
                ag.a(this.I, 8);
            } else if (this.x.contains(b.a.f2493a)) {
                ag.a(this.J, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        if (message.what == 1) {
            j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z, boolean z2, boolean z3) {
        ag.a(this.S, 0);
        ag.a(this.o, 0);
        int i2 = 8;
        if (this.Y) {
            ag.a(this.K, 0);
            ag.a(this.M, 0);
        } else if (z3) {
            ag.a(this.K, 8);
        }
        ag.a(this.f2528c, (!z || this.f2529d.getVisibility() == 0) ? 8 : 0);
        if (!this.u && !this.Y) {
            if (!this.x.contains(b.a.f2493a) && !z3) {
                ag.a(this.J, 0);
            }
            TextView textView = this.I;
            if (!z3) {
                i2 = 0;
            }
            ag.a(textView, i2);
        }
        ag.a(this.U, 0);
        ag.a(this.V, 0);
        ag.a(this.T, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h
    public void a(boolean z, boolean z2) {
        ag.a(this.S, 8);
        ag.a(this.K, 8);
        ag.a(this.o, z ? 0 : 8);
        ag.a(this.f2528c, 8);
        if (!this.u && !this.Y) {
            ag.a(this.J, 8);
            if (!this.x.contains(b.a.f2494b)) {
                ag.a(this.I, 8);
            }
        } else if (this.x.contains(b.a.f2493a)) {
            ag.a(this.J, 8);
        }
        if (z2) {
            ag.a(this.J, 8);
            ag.a(this.I, 8);
        }
        b(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.h, com.bytedance.sdk.openadsdk.core.widget.d.a
    public void a(View view, boolean z) {
        if (h()) {
            String format = new SimpleDateFormat(m1649("Σ\u31ed∃ﾒΆ").intern(), Locale.getDefault()).format(new Date());
            k kVar = this.y;
            if (kVar != null && !TextUtils.isEmpty(kVar.D())) {
                a(this.y.D());
            }
            this.N.setText(format);
        } else {
            a("");
            this.N.setText("");
        }
        if (!this.C) {
            boolean z2 = false;
            b(this.u && !this.Y);
            if (r()) {
                d dVar = this.B;
                if (this.f2529d.getVisibility() != 0) {
                    z2 = true;
                }
                dVar.a(this, view, true, z2);
            }
        }
    }
}
