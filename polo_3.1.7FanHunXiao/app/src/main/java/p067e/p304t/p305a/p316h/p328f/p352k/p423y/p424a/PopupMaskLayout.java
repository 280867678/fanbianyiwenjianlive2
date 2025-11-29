package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.p018ui.view.widget.pop.blur.BlurImageView;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupEvent;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUtils;

/* renamed from: e.t.a.h.f.k.y.a.i */
/* loaded from: classes2.dex */
public class PopupMaskLayout extends FrameLayout implements BasePopupEvent.AbstractC5935a, ClearMemoryObject {

    /* renamed from: b */
    public BlurImageView f19931b;

    /* renamed from: c */
    public C5942b f19932c;

    /* renamed from: d */
    public BasePopupHelper f19933d;

    /* renamed from: e */
    public int[] f19934e;

    /* compiled from: PopupMaskLayout.java */
    /* renamed from: e.t.a.h.f.k.y.a.i$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5941a implements View.OnClickListener {
        public View$OnClickListenerC5941a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PopupMaskLayout.this.f19933d.m13684D()) {
                PopupMaskLayout.this.f19933d.m13674N();
            }
        }
    }

    public PopupMaskLayout(Context context) {
        super(context);
        this.f19934e = null;
    }

    /* renamed from: b */
    public void m1790b() {
        BlurImageView blurImageView = this.f19931b;
        if (blurImageView != null) {
            blurImageView.m13496d();
        }
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1782e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f19933d;
        if (basePopupHelper != null && basePopupHelper.m13683E()) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (!this.f19933d.m13681G()) {
                obtain.offsetLocation(0.0f, PopupUiUtils.m1680c());
            }
            this.f19933d.m13659a(obtain);
            obtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1785b();
            this.f19932c = null;
        }
        BlurImageView blurImageView = this.f19931b;
        if (blurImageView != null) {
            blurImageView.m13515a();
            this.f19931b = null;
        }
        BasePopupHelper basePopupHelper = this.f19933d;
        if (basePopupHelper != null) {
            basePopupHelper.m13651a((Object) this);
            this.f19933d = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        BasePopupHelper basePopupHelper;
        if (this.f19934e == null && (basePopupHelper = this.f19933d) != null && basePopupHelper.m13604x() && this.f19931b != null) {
            this.f19934e = new int[2];
            getLocationOnScreen(this.f19934e);
            this.f19931b.m13514a(this.f19934e[0]);
            this.f19931b.m13504b(this.f19934e[1]);
            this.f19931b.m13507a(this.f19933d.m13624f());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* compiled from: PopupMaskLayout.java */
    /* renamed from: e.t.a.h.f.k.y.a.i$b */
    /* loaded from: classes2.dex */
    public final class C5942b implements ClearMemoryObject {

        /* renamed from: b */
        public View f19936b;

        /* renamed from: c */
        public BasePopupHelper f19937c;

        public C5942b(View view, BasePopupHelper basePopupHelper) {
            this.f19936b = view;
            this.f19937c = basePopupHelper;
        }

        /* renamed from: a */
        public void m1788a() {
            View view = this.f19936b;
            if (view != null) {
                PopupMaskLayout iVar = PopupMaskLayout.this;
                iVar.addViewInLayout(view, -1, iVar.generateDefaultLayoutParams());
            }
        }

        /* renamed from: b */
        public void m1785b() {
            View view = this.f19936b;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).m1811a();
                this.f19936b = null;
                return;
            }
            this.f19936b = null;
        }

        /* renamed from: c */
        public void m1784c() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.f19937c;
            if (basePopupHelper != null && basePopupHelper.m13680H() && (view = this.f19936b) != null) {
                if ((view instanceof PopupBackgroundView) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.f19937c;
                    if (basePopupHelper2.f9083m != null) {
                        if (basePopupHelper2.m13679I()) {
                            BasePopupHelper basePopupHelper3 = this.f19937c;
                            long j = basePopupHelper3.f9085o;
                            if (j > 0 && (animation = basePopupHelper3.f9083m) == basePopupHelper3.f9074e) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.f19936b.startAnimation(this.f19937c.f9083m);
                    }
                }
            }
        }

        /* renamed from: d */
        public void m1783d() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.f19937c;
            if (basePopupHelper != null && basePopupHelper.m13680H() && (view = this.f19936b) != null) {
                if ((view instanceof PopupBackgroundView) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.f19937c;
                    if (basePopupHelper2.f9082l != null) {
                        if (basePopupHelper2.m13679I()) {
                            BasePopupHelper basePopupHelper3 = this.f19937c;
                            long j = basePopupHelper3.f9084n;
                            if (j > 0 && (animation = basePopupHelper3.f9082l) == basePopupHelper3.f9072d) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.f19936b.startAnimation(this.f19937c.f9082l);
                    }
                }
            }
        }

        /* renamed from: e */
        public void m1782e() {
            View view = this.f19936b;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).m1809b();
            }
        }

        /* renamed from: a */
        public void m1787a(int i, int i2, int i3, int i4) {
            View view = this.f19936b;
            if (view != null) {
                view.layout(i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void m1786a(boolean z) {
            if (z) {
                this.f19936b = null;
                this.f19937c = null;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public PopupMaskLayout(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        m1795a(context, basePopupHelper);
        setOnClickListener(new View$OnClickListenerC5941a());
    }

    /* renamed from: a */
    public final void m1795a(Context context, BasePopupHelper basePopupHelper) {
        this.f19933d = basePopupHelper;
        this.f19934e = null;
        setLayoutAnimation(null);
        if (basePopupHelper == null) {
            setBackgroundColor(0);
            return;
        }
        basePopupHelper.m13650a(this, this);
        if (basePopupHelper.m13604x()) {
            this.f19931b = new BlurImageView(context);
            addViewInLayout(this.f19931b, -1, generateDefaultLayoutParams());
        }
        if (basePopupHelper.m13628e() != null) {
            this.f19932c = new C5942b(basePopupHelper.m13628e(), basePopupHelper);
        } else if (!PopupUtils.m1673a(basePopupHelper.m13611q())) {
            this.f19932c = new C5942b(PopupBackgroundView.m1808b(context, basePopupHelper), basePopupHelper);
        }
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1788a();
        }
    }

    /* renamed from: b */
    public void m1789b(long j) {
        BlurImageView blurImageView = this.f19931b;
        if (blurImageView != null) {
            blurImageView.m13503b(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r4 != 8388613) goto L_0x0026;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1797a(int r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            int r0 = r6.getLeft()
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r4 = r7 & 7
            r5 = 3
            if (r4 == r5) goto L_0x0025
            r5 = 5
            if (r4 == r5) goto L_0x0023
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r5) goto L_0x0025
            r8 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r8) goto L_0x0023
            goto L_0x0026
        L_0x0023:
            r2 = r10
            goto L_0x0026
        L_0x0025:
            r0 = r8
        L_0x0026:
            r7 = r7 & 112(0x70, float:1.57E-43)
            r8 = 48
            if (r7 == r8) goto L_0x0033
            r8 = 80
            if (r7 == r8) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            r3 = r11
            goto L_0x0034
        L_0x0033:
            r1 = r9
        L_0x0034:
            e.t.a.h.f.k.y.a.i$b r7 = r6.f19932c
            if (r7 == 0) goto L_0x003b
            r7.m1787a(r0, r1, r2, r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.PopupMaskLayout.m1797a(int, int, int, int, int):void");
    }

    /* renamed from: a */
    public void m1796a(long j) {
        BlurImageView blurImageView = this.f19931b;
        if (blurImageView != null) {
            blurImageView.m13513a(j);
        }
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1784c();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupEvent.AbstractC5935a
    /* renamed from: a */
    public void mo1794a(Message message) {
        int i = message.what;
        if (i == 1) {
            m1798a();
        } else if (i == 2) {
            m1796a(message.arg1 == 1 ? -2L : 0L);
        }
    }

    /* renamed from: a */
    public void m1791a(boolean z) {
        BlurImageView blurImageView = this.f19931b;
        if (blurImageView != null) {
            blurImageView.m13515a();
        }
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1786a(z);
        }
        if (z) {
            this.f19933d = null;
            this.f19932c = null;
            this.f19931b = null;
        }
    }

    /* renamed from: a */
    public void m1798a() {
        C5942b bVar = this.f19932c;
        if (bVar != null) {
            bVar.m1783d();
        }
    }
}
