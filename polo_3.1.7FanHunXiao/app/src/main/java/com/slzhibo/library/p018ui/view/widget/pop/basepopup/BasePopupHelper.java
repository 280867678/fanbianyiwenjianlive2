package com.slzhibo.library.p018ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.fastjson.asm.Label;
import com.slzhibo.library.R$id;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import java.util.Map;
import java.util.WeakHashMap;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupEvent;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupFlag;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupSDK;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.C5938e;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.ClearMemoryObject;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.PopupWindowProxy;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.PopupBlurOption;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper */
/* loaded from: classes2.dex */
public final class BasePopupHelper implements C5951a.AbstractC5954c, BasePopupFlag, ClearMemoryObject {

    /* renamed from: f0 */
    public static final int f9039f0 = R$id.base_popup_content_root;

    /* renamed from: g0 */
    public static int f9040g0;

    /* renamed from: E */
    public PopupBlurOption f9045E;

    /* renamed from: H */
    public View f9048H;

    /* renamed from: I */
    public EditText f9049I;

    /* renamed from: J */
    public C5951a.AbstractC5954c f9050J;

    /* renamed from: K */
    public C5951a.AbstractC5954c f9051K;

    /* renamed from: L */
    public BasePopupWindow.AbstractC2949c f9052L;

    /* renamed from: N */
    public ViewGroup.MarginLayoutParams f9054N;

    /* renamed from: O */
    public int f9055O;

    /* renamed from: P */
    public int f9056P;

    /* renamed from: Q */
    public int f9057Q;

    /* renamed from: R */
    public int f9058R;

    /* renamed from: S */
    public int f9059S;

    /* renamed from: T */
    public View f9060T;

    /* renamed from: U */
    public C2944f f9061U;

    /* renamed from: V */
    public ViewTreeObserver.OnGlobalLayoutListener f9062V;

    /* renamed from: W */
    public ViewTreeObserver$OnPreDrawListenerC2945g f9063W;

    /* renamed from: X */
    public View f9064X;

    /* renamed from: a0 */
    public int f9067a0;

    /* renamed from: b */
    public BasePopupWindow f9068b;

    /* renamed from: c0 */
    public int f9071c0;

    /* renamed from: h */
    public Animation f9078h;

    /* renamed from: i */
    public Animator f9079i;

    /* renamed from: j */
    public Animation f9080j;

    /* renamed from: k */
    public Animator f9081k;

    /* renamed from: n */
    public long f9084n;

    /* renamed from: o */
    public long f9085o;

    /* renamed from: p */
    public int f9086p;

    /* renamed from: q */
    public BasePopupWindow.AbstractC2952f f9087q;

    /* renamed from: r */
    public BasePopupWindow.AbstractC2950d f9088r;

    /* renamed from: s */
    public BasePopupWindow.AbstractC2953g f9089s;

    /* renamed from: t */
    public BasePopupWindow.GravityMode f9090t;

    /* renamed from: u */
    public BasePopupWindow.GravityMode f9091u;

    /* renamed from: w */
    public int f9093w;

    /* renamed from: x */
    public int f9094x;

    /* renamed from: y */
    public int f9095y;

    /* renamed from: z */
    public int f9096z;

    /* renamed from: d */
    public Animation f9072d = new C2939a(this, 0.0f, 1.0f);

    /* renamed from: e */
    public Animation f9074e = new C2940b(this, 1.0f, 0.0f);

    /* renamed from: f */
    public int f9076f = f9039f0;

    /* renamed from: g */
    public int f9077g = 151912637;

    /* renamed from: v */
    public int f9092v = 0;

    /* renamed from: A */
    public int f9041A = 0;

    /* renamed from: B */
    public int f9042B = 0;

    /* renamed from: C */
    public int f9043C = 0;

    /* renamed from: F */
    public Drawable f9046F = new ColorDrawable(BasePopupWindow.f9114k);

    /* renamed from: G */
    public int f9047G = 48;

    /* renamed from: M */
    public int f9053M = 16;

    /* renamed from: b0 */
    public int f9069b0 = 805306368;

    /* renamed from: d0 */
    public int f9073d0 = Label.FORWARD_REFERENCE_TYPE_SHORT;

    /* renamed from: e0 */
    public Runnable f9075e0 = new RunnableC2943e();

    /* renamed from: D */
    public Rect f9044D = new Rect();

    /* renamed from: Y */
    public Rect f9065Y = new Rect();

    /* renamed from: Z */
    public Rect f9066Z = new Rect();

    /* renamed from: c */
    public WeakHashMap<Object, BasePopupEvent.AbstractC5935a> f9070c = new WeakHashMap<>();

    /* renamed from: l */
    public Animation f9082l = this.f9072d;

    /* renamed from: m */
    public Animation f9083m = this.f9074e;

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$ShowMode */
    /* loaded from: classes2.dex */
    public enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$a */
    /* loaded from: classes2.dex */
    public class C2939a extends AlphaAnimation {
        public C2939a(BasePopupHelper basePopupHelper, float f, float f2) {
            super(f, f2);
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$b */
    /* loaded from: classes2.dex */
    public class C2940b extends AlphaAnimation {
        public C2940b(BasePopupHelper basePopupHelper, float f, float f2) {
            super(f, f2);
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$c */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC2941c implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC2941c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BasePopupHelper.this.f9068b.f9123j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.m13623f(basePopupHelper.f9068b.f9123j.getWidth(), BasePopupHelper.this.f9068b.f9123j.getHeight());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$d */
    /* loaded from: classes2.dex */
    public class C2942d implements C5951a.AbstractC5954c {
        public C2942d() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a.AbstractC5954c
        /* renamed from: a */
        public void mo1693a(Rect rect, boolean z) {
            BasePopupHelper.this.mo1693a(rect, z);
            if (!BasePopupHelper.this.f9068b.m13556e()) {
                PopupUiUtils.m1681b(BasePopupHelper.this.f9068b.m13574b().getWindow().getDecorView(), BasePopupHelper.this.f9062V);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$e */
    /* loaded from: classes2.dex */
    public class RunnableC2943e implements Runnable {
        public RunnableC2943e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.f9077g &= -8388609;
            BasePopupWindow basePopupWindow = basePopupHelper.f9068b;
            if (basePopupWindow != null) {
                basePopupWindow.m13529q();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$f */
    /* loaded from: classes2.dex */
    public static class C2944f {

        /* renamed from: a */
        public View f9100a;

        /* renamed from: b */
        public boolean f9101b;

        public C2944f(View view, boolean z) {
            this.f9100a = view;
            this.f9101b = z;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper$g */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnPreDrawListenerC2945g implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: b */
        public View f9102b;

        /* renamed from: c */
        public boolean f9103c;

        /* renamed from: d */
        public float f9104d;

        /* renamed from: e */
        public float f9105e;

        /* renamed from: f */
        public int f9106f;

        /* renamed from: g */
        public int f9107g;

        /* renamed from: h */
        public int f9108h;

        /* renamed from: i */
        public boolean f9109i;

        /* renamed from: j */
        public boolean f9110j;

        /* renamed from: k */
        public Rect f9111k = new Rect();

        /* renamed from: l */
        public Rect f9112l = new Rect();

        public ViewTreeObserver$OnPreDrawListenerC2945g(View view) {
            this.f9102b = view;
        }

        /* renamed from: b */
        public void m13598b() {
            View view = this.f9102b;
            if (view != null && this.f9103c) {
                try {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                } catch (Exception unused) {
                }
                this.f9103c = false;
            }
        }

        /* renamed from: c */
        public void m13597c() {
            View view = this.f9102b;
            if (view != null) {
                float x = view.getX();
                float y = this.f9102b.getY();
                int width = this.f9102b.getWidth();
                int height = this.f9102b.getHeight();
                int visibility = this.f9102b.getVisibility();
                boolean isShown = this.f9102b.isShown();
                this.f9110j = !(x == this.f9104d && y == this.f9105e && width == this.f9106f && height == this.f9107g && visibility == this.f9108h) && this.f9103c;
                if (!this.f9110j) {
                    this.f9102b.getGlobalVisibleRect(this.f9112l);
                    if (!this.f9112l.equals(this.f9111k)) {
                        this.f9111k.set(this.f9112l);
                        if (!m13600a(this.f9102b, this.f9109i, isShown)) {
                            this.f9110j = true;
                        }
                    }
                }
                this.f9104d = x;
                this.f9105e = y;
                this.f9106f = width;
                this.f9107g = height;
                this.f9108h = visibility;
                this.f9109i = isShown;
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.f9102b == null) {
                return true;
            }
            m13597c();
            if (this.f9110j) {
                BasePopupHelper.this.m13642b(this.f9102b, false);
            }
            return true;
        }

        /* renamed from: a */
        public void m13601a() {
            View view = this.f9102b;
            if (view != null && !this.f9103c) {
                view.getGlobalVisibleRect(this.f9111k);
                m13597c();
                this.f9102b.getViewTreeObserver().addOnPreDrawListener(this);
                this.f9103c = true;
            }
        }

        /* renamed from: a */
        public final boolean m13600a(View view, boolean z, boolean z2) {
            if (!z || z2) {
                if (!z && z2 && !BasePopupHelper.this.f9068b.m13556e()) {
                    BasePopupHelper.this.f9068b.mo13569b(view, false);
                    return true;
                }
            } else if (BasePopupHelper.this.f9068b.m13556e()) {
                BasePopupHelper.this.m13640b(false);
                return true;
            }
            return false;
        }
    }

    public BasePopupHelper(BasePopupWindow basePopupWindow) {
        ShowMode showMode = ShowMode.SCREEN;
        BasePopupWindow.GravityMode gravityMode = BasePopupWindow.GravityMode.RELATIVE_TO_ANCHOR;
        this.f9090t = gravityMode;
        this.f9091u = gravityMode;
        this.f9068b = basePopupWindow;
    }

    /* renamed from: A */
    public boolean m13687A() {
        return (this.f9077g & 4) != 0;
    }

    /* renamed from: B */
    public boolean m13686B() {
        return (this.f9077g & 16) != 0;
    }

    /* renamed from: C */
    public boolean m13685C() {
        return (this.f9077g & 4096) != 0;
    }

    /* renamed from: D */
    public boolean m13684D() {
        return (this.f9077g & 1) != 0;
    }

    /* renamed from: E */
    public boolean m13683E() {
        return (this.f9077g & 2) != 0;
    }

    /* renamed from: F */
    public boolean m13682F() {
        return (this.f9077g & 32) != 0;
    }

    /* renamed from: G */
    public boolean m13681G() {
        return (this.f9077g & 8) != 0;
    }

    /* renamed from: H */
    public boolean m13680H() {
        return (this.f9077g & 128) != 0;
    }

    /* renamed from: I */
    public boolean m13679I() {
        return (this.f9077g & 16777216) != 0;
    }

    /* renamed from: J */
    public boolean m13678J() {
        return (this.f9077g & 512) != 0;
    }

    /* renamed from: K */
    public void m13677K() {
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null) {
            basePopupWindow.m13531p();
        }
        BasePopupWindow.AbstractC2953g gVar = this.f9089s;
        if (gVar != null) {
            gVar.m13521a();
        }
    }

    /* renamed from: L */
    public boolean m13676L() {
        return this.f9068b.m13552f();
    }

    /* renamed from: M */
    public void m13675M() {
        int i = Build.VERSION.SDK_INT;
        if (i == 21 || i == 22) {
            f9040g0--;
            f9040g0 = Math.max(0, f9040g0);
        }
        if (m13602z()) {
            C5951a.m1697a(this.f9068b.m13574b());
        }
        ViewTreeObserver$OnPreDrawListenerC2945g gVar = this.f9063W;
        if (gVar != null) {
            gVar.m13598b();
        }
    }

    /* renamed from: N */
    public boolean m13674N() {
        return this.f9068b.m13533o();
    }

    /* renamed from: O */
    public void m13673O() {
        m13671Q();
        if ((this.f9077g & 4194304) == 0) {
            if (this.f9078h == null || this.f9079i == null) {
                this.f9068b.f9123j.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC2941c());
            } else {
                m13623f(this.f9068b.f9123j.getWidth(), this.f9068b.f9123j.getHeight());
            }
            int i = Build.VERSION.SDK_INT;
            if (i == 21 || i == 22) {
                f9040g0++;
            }
        }
    }

    /* renamed from: P */
    public void m13672P() {
        C2944f fVar = this.f9061U;
        if (fVar != null) {
            View view = fVar.f9100a;
            if (view == null) {
                view = null;
            }
            m13657a(view, this.f9061U.f9101b);
        }
    }

    /* renamed from: Q */
    public final void m13671Q() {
        if (this.f9062V == null) {
            this.f9062V = C5951a.m1696a(this.f9068b.m13574b(), new C2942d());
        }
        PopupUiUtils.m1684a(this.f9068b.m13574b().getWindow().getDecorView(), this.f9062V);
        View view = this.f9064X;
        if (view != null) {
            if (this.f9063W == null) {
                this.f9063W = new ViewTreeObserver$OnPreDrawListenerC2945g(view);
            }
            if (!this.f9063W.f9103c) {
                this.f9063W.m13601a();
            }
        }
    }

    /* renamed from: R */
    public void m13670R() {
        PopupUiUtils.m1688a(this.f9065Y, this.f9068b.m13574b());
    }

    /* renamed from: a */
    public BasePopupHelper m13655a(ShowMode showMode) {
        return this;
    }

    /* renamed from: a */
    public void m13650a(Object obj, BasePopupEvent.AbstractC5935a aVar) {
        this.f9070c.put(obj, aVar);
    }

    /* renamed from: b */
    public Animator m13645b(int i, int i2) {
        if (this.f9081k == null) {
            this.f9081k = this.f9068b.m13564c(i, i2);
            Animator animator = this.f9081k;
            if (animator != null) {
                this.f9085o = PopupUtils.m1677a(animator, 0L);
                m13652a(this.f9045E);
            }
        }
        return this.f9081k;
    }

    /* renamed from: c */
    public Animation m13637c(int i, int i2) {
        if (this.f9078h == null) {
            this.f9078h = this.f9068b.m13559d(i, i2);
            Animation animation = this.f9078h;
            if (animation != null) {
                this.f9084n = PopupUtils.m1671a(animation, 0L);
                m13652a(this.f9045E);
            }
        }
        return this.f9078h;
    }

    /* renamed from: d */
    public Animator m13630d(int i, int i2) {
        if (this.f9079i == null) {
            this.f9079i = this.f9068b.m13554e(i, i2);
            Animator animator = this.f9079i;
            if (animator != null) {
                this.f9084n = PopupUtils.m1677a(animator, 0L);
                m13652a(this.f9045E);
            }
        }
        return this.f9079i;
    }

    /* renamed from: e */
    public void m13626e(int i, int i2) {
        if (m13667a(i, i2) == null) {
            m13645b(i, i2);
        }
        Animation animation = this.f9080j;
        if (animation != null) {
            animation.cancel();
            this.f9068b.f9123j.startAnimation(this.f9080j);
            BasePopupWindow.AbstractC2952f fVar = this.f9087q;
            if (fVar != null) {
                fVar.m13522b();
            }
            m13666a(8388608, true);
            return;
        }
        Animator animator = this.f9081k;
        if (animator != null) {
            animator.setTarget(this.f9068b.m13561d());
            this.f9081k.cancel();
            this.f9081k.start();
            BasePopupWindow.AbstractC2952f fVar2 = this.f9087q;
            if (fVar2 != null) {
                fVar2.m13522b();
            }
            m13666a(8388608, true);
        }
    }

    /* renamed from: f */
    public void m13623f(int i, int i2) {
        if (m13637c(i, i2) == null) {
            m13630d(i, i2);
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        m13661a(obtain);
        Animation animation = this.f9078h;
        if (animation != null) {
            animation.cancel();
            this.f9068b.f9123j.startAnimation(this.f9078h);
            return;
        }
        Animator animator = this.f9079i;
        if (animator != null) {
            animator.setTarget(this.f9068b.m13561d());
            this.f9079i.cancel();
            this.f9079i.start();
        }
    }

    /* renamed from: g */
    public int m13621g() {
        m13664a(this.f9066Z);
        Rect rect = this.f9066Z;
        if (rect.left > 0) {
            return 3;
        }
        if (rect.top > 0) {
            return 48;
        }
        if (rect.right > 0) {
            return 5;
        }
        return rect.bottom > 0 ? 80 : 0;
    }

    @NonNull
    /* renamed from: h */
    public ViewGroup.MarginLayoutParams m13620h() {
        if (this.f9054N == null) {
            int i = this.f9041A;
            if (i == 0) {
                i = -1;
            }
            int i2 = this.f9042B;
            if (i2 == 0) {
                i2 = -2;
            }
            this.f9054N = new ViewGroup.MarginLayoutParams(i, i2);
        }
        if (this.f9054N.width > 0) {
            if (this.f9057Q > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = this.f9054N;
                marginLayoutParams.width = Math.max(marginLayoutParams.width, this.f9057Q);
            }
            if (this.f9055O > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = this.f9054N;
                marginLayoutParams2.width = Math.min(marginLayoutParams2.width, this.f9055O);
            }
        }
        if (this.f9054N.height > 0) {
            if (this.f9058R > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = this.f9054N;
                marginLayoutParams3.height = Math.max(marginLayoutParams3.height, this.f9058R);
            }
            if (this.f9056P > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = this.f9054N;
                marginLayoutParams4.height = Math.min(marginLayoutParams4.height, this.f9056P);
            }
        }
        return this.f9054N;
    }

    /* renamed from: i */
    public int m13619i() {
        return this.f9056P;
    }

    /* renamed from: j */
    public int m13618j() {
        return this.f9055O;
    }

    /* renamed from: k */
    public int m13617k() {
        return this.f9058R;
    }

    /* renamed from: l */
    public int m13616l() {
        return this.f9057Q;
    }

    /* renamed from: m */
    public int m13615m() {
        return PopupUiUtils.m1689a(this.f9065Y);
    }

    /* renamed from: n */
    public int m13614n() {
        return Math.min(this.f9065Y.width(), this.f9065Y.height());
    }

    /* renamed from: o */
    public int m13613o() {
        return this.f9093w;
    }

    /* renamed from: p */
    public int m13612p() {
        return this.f9094x;
    }

    /* renamed from: q */
    public Drawable m13611q() {
        return this.f9046F;
    }

    /* renamed from: r */
    public int m13610r() {
        return Gravity.getAbsoluteGravity(this.f9092v, this.f9043C);
    }

    /* renamed from: s */
    public int m13609s() {
        return f9040g0;
    }

    /* renamed from: t */
    public int m13608t() {
        return this.f9053M;
    }

    /* renamed from: u */
    public boolean m13607u() {
        if (!m13678J()) {
            return false;
        }
        C2944f fVar = this.f9061U;
        return (fVar == null || !fVar.f9101b) && (this.f9077g & 67108864) != 0;
    }

    /* renamed from: v */
    public boolean m13606v() {
        if (!m13678J()) {
            return false;
        }
        C2944f fVar = this.f9061U;
        return (fVar == null || !fVar.f9101b) && (this.f9077g & 33554432) != 0;
    }

    /* renamed from: w */
    public boolean m13605w() {
        return (this.f9077g & 2048) != 0;
    }

    /* renamed from: x */
    public boolean m13604x() {
        PopupBlurOption cVar = this.f9045E;
        return cVar != null && cVar.m1702g();
    }

    /* renamed from: y */
    public boolean m13603y() {
        return (this.f9077g & 256) != 0;
    }

    /* renamed from: z */
    public boolean m13602z() {
        return (this.f9077g & 1024) != 0;
    }

    /* renamed from: a */
    public void m13651a(Object obj) {
        this.f9070c.remove(obj);
    }

    /* renamed from: a */
    public void m13661a(Message message) {
        if (message != null && message.what >= 0) {
            for (Map.Entry<Object, BasePopupEvent.AbstractC5935a> entry : this.f9070c.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().mo1794a(message);
                }
            }
        }
    }

    /* renamed from: a */
    public View m13665a(Context context, int i) {
        try {
            View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            if (layoutParams != null) {
                m13656a(layoutParams);
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    this.f9054N = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    this.f9054N = new ViewGroup.MarginLayoutParams(layoutParams);
                }
                if (!(this.f9041A == 0 || this.f9054N.width == this.f9041A)) {
                    this.f9054N.width = this.f9041A;
                }
                if (!(this.f9042B == 0 || this.f9054N.height == this.f9042B)) {
                    this.f9054N.height = this.f9042B;
                }
            }
            return inflate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public BasePopupHelper m13646b(int i) {
        if (!m13682F()) {
            this.f9071c0 = i;
        } else {
            this.f9073d0 = i;
            this.f9071c0 = i;
        }
        return this;
    }

    /* renamed from: c */
    public BasePopupHelper m13638c(int i) {
        if (!m13681G()) {
            this.f9067a0 = i;
        } else {
            this.f9069b0 = i;
            this.f9067a0 = i;
        }
        return this;
    }

    /* renamed from: d */
    public BasePopupHelper m13631d(int i) {
        if (i != 0) {
            m13620h().height = i;
        }
        return this;
    }

    /* renamed from: d */
    public Rect m13632d() {
        return this.f9044D;
    }

    /* renamed from: d */
    public BasePopupHelper m13629d(boolean z) {
        if (!z && PopupUiUtils.m1691a(this.f9068b.m13574b())) {
            Log.e("BasePopupWindow", "setOverlayStatusbar: 全屏Activity下没有StatusBar，此处不能设置为false");
            z = true;
        }
        m13666a(8, z);
        if (!z) {
            this.f9067a0 = this.f9069b0;
            this.f9069b0 = 0;
        } else {
            this.f9069b0 = this.f9067a0;
        }
        return this;
    }

    /* renamed from: b */
    public BasePopupHelper m13643b(View view) {
        if (view == null) {
            ViewTreeObserver$OnPreDrawListenerC2945g gVar = this.f9063W;
            if (gVar != null) {
                gVar.m13598b();
                this.f9063W = null;
            }
            this.f9064X = null;
            return this;
        }
        this.f9064X = view;
        return this;
    }

    /* renamed from: c */
    public BasePopupHelper m13633c(boolean z) {
        m13666a(32, z);
        if (!z) {
            this.f9071c0 = this.f9073d0;
            this.f9073d0 = 0;
        } else {
            this.f9073d0 = this.f9071c0;
        }
        return this;
    }

    /* renamed from: f */
    public BasePopupHelper m13622f(boolean z) {
        m13666a(512, z);
        return this;
    }

    /* renamed from: c */
    public int m13639c() {
        if (m13605w() && this.f9047G == 0) {
            this.f9047G = 48;
        }
        return this.f9047G;
    }

    /* renamed from: f */
    public PopupBlurOption m13624f() {
        return this.f9045E;
    }

    /* renamed from: b */
    public boolean m13644b(MotionEvent motionEvent) {
        return this.f9068b.m13571b(motionEvent);
    }

    /* renamed from: b */
    public void m13640b(boolean z) {
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null && basePopupWindow.m13582a(this.f9087q) && this.f9068b.f9123j != null) {
            if (!z || (this.f9077g & 8388608) == 0) {
                Message a = BasePopupEvent.m1822a(2);
                if (z) {
                    m13626e(this.f9068b.f9123j.getWidth(), this.f9068b.f9123j.getHeight());
                    a.arg1 = 1;
                    this.f9068b.f9123j.removeCallbacks(this.f9075e0);
                    this.f9068b.f9123j.postDelayed(this.f9075e0, Math.max(this.f9085o, 0L));
                } else {
                    a.arg1 = 0;
                    this.f9068b.m13529q();
                }
                C5938e.m1812b(this.f9068b);
                m13661a(a);
            }
        }
    }

    /* renamed from: e */
    public BasePopupHelper m13627e(int i) {
        if (i != 0) {
            m13620h().width = i;
        }
        return this;
    }

    /* renamed from: c */
    public BasePopupHelper m13635c(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(f9039f0);
        }
        this.f9076f = view.getId();
        return this;
    }

    /* renamed from: e */
    public BasePopupHelper m13625e(boolean z) {
        m13666a(2048, z);
        if (!z) {
            m13668a(0);
        }
        return this;
    }

    /* renamed from: a */
    public void m13656a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && this.f9092v == 0) {
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                this.f9092v = ((LinearLayout.LayoutParams) layoutParams).gravity;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                this.f9092v = ((FrameLayout.LayoutParams) layoutParams).gravity;
            }
        }
    }

    /* renamed from: e */
    public View m13628e() {
        return this.f9048H;
    }

    /* renamed from: c */
    public boolean m13636c(MotionEvent motionEvent) {
        return this.f9068b.m13563c(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    @android.support.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.View m13634c(java.lang.Object r2) {
        /*
            boolean r0 = r2 instanceof android.app.Dialog
            r1 = 0
            if (r0 == 0) goto L_0x000e
            android.app.Dialog r2 = (android.app.Dialog) r2
            android.view.Window r2 = r2.getWindow()
        L_0x000b:
            r0 = r2
            r2 = r1
            goto L_0x004c
        L_0x000e:
            boolean r0 = r2 instanceof android.support.p001v4.app.DialogFragment
            if (r0 == 0) goto L_0x0028
            android.support.v4.app.DialogFragment r2 = (android.support.p001v4.app.DialogFragment) r2
            android.app.Dialog r0 = r2.getDialog()
            if (r0 != 0) goto L_0x001f
            android.view.View r2 = r2.getView()
            goto L_0x0032
        L_0x001f:
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            goto L_0x000b
        L_0x0028:
            boolean r0 = r2 instanceof android.support.p001v4.app.Fragment
            if (r0 == 0) goto L_0x0034
            android.support.v4.app.Fragment r2 = (android.support.p001v4.app.Fragment) r2
            android.view.View r2 = r2.getView()
        L_0x0032:
            r0 = r1
            goto L_0x004c
        L_0x0034:
            boolean r0 = r2 instanceof android.content.Context
            if (r0 == 0) goto L_0x004a
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUtils.m1675a(r2)
            if (r2 != 0) goto L_0x0042
            r2 = r1
            goto L_0x0032
        L_0x0042:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r0)
            goto L_0x0032
        L_0x004a:
            r2 = r1
            r0 = r2
        L_0x004c:
            if (r2 == 0) goto L_0x004f
            return r2
        L_0x004f:
            if (r0 != 0) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            android.view.View r1 = r0.getDecorView()
        L_0x0056:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper.m13634c(java.lang.Object):android.view.View");
    }

    /* renamed from: a */
    public Animation m13667a(int i, int i2) {
        if (this.f9080j == null) {
            this.f9080j = this.f9068b.m13572b(i, i2);
            Animation animation = this.f9080j;
            if (animation != null) {
                this.f9085o = PopupUtils.m1671a(animation, 0L);
                m13652a(this.f9045E);
            }
        }
        return this.f9080j;
    }

    /* renamed from: a */
    public void m13652a(PopupBlurOption cVar) {
        this.f9045E = cVar;
        if (cVar != null) {
            if (cVar.m1708b() <= 0) {
                long j = this.f9084n;
                if (j > 0) {
                    cVar.m1711a(j);
                }
            }
            if (cVar.m1706c() <= 0) {
                long j2 = this.f9085o;
                if (j2 > 0) {
                    cVar.m1707b(j2);
                }
            }
        }
    }

    /* renamed from: b */
    public void m13647b() {
        Animation animation = this.f9080j;
        if (animation != null) {
            animation.cancel();
        }
        Animator animator = this.f9081k;
        if (animator != null) {
            animator.cancel();
        }
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null) {
            C5951a.m1697a(basePopupWindow.m13574b());
        }
        Runnable runnable = this.f9075e0;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public BasePopupHelper m13654a(BasePopupWindow.GravityMode gravityMode, int i) {
        m13653a(gravityMode, gravityMode);
        this.f9092v = i;
        return this;
    }

    /* renamed from: b */
    public void m13642b(View view, boolean z) {
        if (this.f9068b.m13556e() && this.f9068b.f9122i != null) {
            m13657a(view, z);
            this.f9068b.f9121h.update();
        }
    }

    /* renamed from: a */
    public BasePopupHelper m13653a(BasePopupWindow.GravityMode gravityMode, BasePopupWindow.GravityMode gravityMode2) {
        this.f9090t = gravityMode;
        this.f9091u = gravityMode2;
        return this;
    }

    @Nullable
    /* renamed from: b */
    public static Activity m13641b(Object obj) {
        return m13649a(obj, true);
    }

    /* renamed from: a */
    public BasePopupHelper m13658a(View view) {
        if (view == null) {
            return this;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f9044D.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
        return this;
    }

    /* renamed from: a */
    public void m13664a(Rect rect) {
        if (rect != null) {
            if (Build.VERSION.SDK_INT < 28) {
                rect.setEmpty();
                return;
            }
            try {
                DisplayCutout displayCutout = this.f9068b.m13574b().getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout == null) {
                    rect.setEmpty();
                } else {
                    rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
            } catch (Exception e) {
                PopupLog.m13482a(e);
            }
        }
    }

    /* renamed from: a */
    public BasePopupHelper m13662a(Drawable drawable) {
        this.f9046F = drawable;
        return this;
    }

    /* renamed from: a */
    public BasePopupHelper m13668a(int i) {
        this.f9047G = i;
        return this;
    }

    /* renamed from: a */
    public void m13657a(View view, boolean z) {
        C2944f fVar = this.f9061U;
        if (fVar == null) {
            this.f9061U = new C2944f(view, z);
        } else {
            fVar.f9100a = view;
            fVar.f9101b = z;
        }
        if (z) {
            m13655a(ShowMode.POSITION);
        } else {
            m13655a(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        m13658a(view);
        m13669a();
    }

    /* renamed from: a */
    public final void m13669a() {
        PopupWindowProxy jVar;
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null && (jVar = basePopupWindow.f9121h) != null) {
            jVar.setSoftInputMode(this.f9053M);
            this.f9068b.f9121h.setAnimationStyle(this.f9086p);
            this.f9068b.f9121h.setTouchable((this.f9077g & 134217728) != 0);
        }
    }

    /* renamed from: a */
    public void m13666a(int i, boolean z) {
        if (!z) {
            this.f9077g = (i ^ (-1)) & this.f9077g;
            return;
        }
        this.f9077g |= i;
        if (i == 256) {
            this.f9077g |= 512;
        }
    }

    /* renamed from: a */
    public boolean m13660a(KeyEvent keyEvent) {
        BasePopupWindow.AbstractC2949c cVar = this.f9052L;
        if (cVar == null || !cVar.m13526a(keyEvent)) {
            return this.f9068b.m13589a(keyEvent);
        }
        return true;
    }

    /* renamed from: a */
    public void m13663a(@NonNull Rect rect, @NonNull Rect rect2) {
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null) {
            basePopupWindow.m13591a(rect, rect2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a.AbstractC5954c
    /* renamed from: a */
    public void mo1693a(Rect rect, boolean z) {
        C5951a.AbstractC5954c cVar = this.f9050J;
        if (cVar != null) {
            cVar.mo1693a(rect, z);
        }
        C5951a.AbstractC5954c cVar2 = this.f9051K;
        if (cVar2 != null) {
            cVar2.mo1693a(rect, z);
        }
    }

    /* renamed from: a */
    public void m13659a(MotionEvent motionEvent) {
        BasePopupWindow basePopupWindow = this.f9068b;
        if (basePopupWindow != null) {
            basePopupWindow.m13588a(motionEvent);
        }
    }

    @Nullable
    /* renamed from: a */
    public static Activity m13649a(Object obj, boolean z) {
        Activity activity;
        if (obj instanceof Context) {
            activity = PopupUtils.m1675a((Context) obj);
        } else if (obj instanceof Fragment) {
            activity = ((Fragment) obj).getActivity();
        } else {
            activity = obj instanceof Dialog ? PopupUtils.m1675a(((Dialog) obj).getContext()) : null;
        }
        return (activity != null || !z) ? activity : BasePopupSDK.m1815d().m1821a();
    }

    /* renamed from: a */
    public void m13648a(boolean z) {
        View view;
        BasePopupWindow basePopupWindow = this.f9068b;
        if (!(basePopupWindow == null || (view = basePopupWindow.f9123j) == null)) {
            view.removeCallbacks(this.f9075e0);
        }
        WeakHashMap<Object, BasePopupEvent.AbstractC5935a> weakHashMap = this.f9070c;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        Animation animation = this.f9078h;
        if (animation != null) {
            animation.cancel();
            this.f9078h.setAnimationListener(null);
        }
        Animation animation2 = this.f9080j;
        if (animation2 != null) {
            animation2.cancel();
            this.f9080j.setAnimationListener(null);
        }
        Animator animator = this.f9079i;
        if (animator != null) {
            animator.cancel();
            this.f9079i.removeAllListeners();
        }
        Animator animator2 = this.f9081k;
        if (animator2 != null) {
            animator2.cancel();
            this.f9081k.removeAllListeners();
        }
        PopupBlurOption cVar = this.f9045E;
        if (cVar != null) {
            cVar.m1712a();
        }
        C2944f fVar = this.f9061U;
        if (fVar != null) {
            fVar.f9100a = null;
        }
        if (this.f9062V != null) {
            PopupUiUtils.m1681b(this.f9068b.m13574b().getWindow().getDecorView(), this.f9062V);
        }
        ViewTreeObserver$OnPreDrawListenerC2945g gVar = this.f9063W;
        if (gVar != null) {
            gVar.m13598b();
        }
        this.f9075e0 = null;
        this.f9078h = null;
        this.f9080j = null;
        this.f9079i = null;
        this.f9081k = null;
        this.f9070c = null;
        this.f9068b = null;
        this.f9089s = null;
        this.f9087q = null;
        this.f9088r = null;
        this.f9045E = null;
        this.f9046F = null;
        this.f9048H = null;
        this.f9049I = null;
        this.f9050J = null;
        this.f9061U = null;
        this.f9063W = null;
        this.f9064X = null;
        this.f9062V = null;
        this.f9051K = null;
        this.f9052L = null;
        this.f9060T = null;
    }
}
