package e.t.a.h.f.k.y.a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import e.t.a.h.f.k.y.a.a;
import e.t.a.h.f.k.y.c.a;

/* compiled from: PopupDecorViewProxy.java */
/* loaded from: classes2.dex */
public final class h extends ViewGroup implements a.c, a.AbstractC0158a, f {

    /* renamed from: b  reason: collision with root package name */
    public i f13751b;

    /* renamed from: c  reason: collision with root package name */
    public BasePopupHelper f13752c;

    /* renamed from: d  reason: collision with root package name */
    public View f13753d;

    /* renamed from: e  reason: collision with root package name */
    public Rect f13754e;

    /* renamed from: f  reason: collision with root package name */
    public Rect f13755f;

    /* renamed from: g  reason: collision with root package name */
    public Rect f13756g;

    /* renamed from: h  reason: collision with root package name */
    public Rect f13757h;

    /* renamed from: i  reason: collision with root package name */
    public Rect f13758i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int[] n;
    public Rect o;
    public View.OnClickListener p;
    public boolean q;
    public Rect r;
    public boolean s;

    /* compiled from: PopupDecorViewProxy.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a(h hVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* compiled from: PopupDecorViewProxy.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.a();
        }
    }

    public h(Context context) {
        super(context);
        this.f13754e = new Rect();
        this.f13755f = new Rect();
        this.f13756g = new Rect();
        this.f13757h = new Rect();
        this.f13758i = new Rect();
        this.n = new int[2];
        this.o = new Rect();
        this.p = new a(this);
        this.q = true;
        this.s = false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(BasePopupHelper basePopupHelper) {
        this.f13752c = basePopupHelper;
        this.f13752c.a(this, this);
        BasePopupHelper basePopupHelper2 = this.f13752c;
        basePopupHelper2.J = this;
        setClipChildren(basePopupHelper2.B());
        this.f13751b = new i(getContext(), this.f13752c);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.f13751b, -1, new ViewGroup.LayoutParams(-1, -1));
    }

    public final int b(int i2, int i3) {
        if ((805306368 & i3) == 0) {
            return i2;
        }
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        BasePopupHelper basePopupHelper = this.f13752c;
        if ((i3 & basePopupHelper.d0) == 0) {
            int m = basePopupHelper.m();
            int n = this.f13752c.n();
            if (m == 3 || m == 5) {
                size -= n;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null && basePopupHelper.a(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.f13752c == null) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            PopupLog.c("PopupDecorViewProxy", "dispatchKeyEvent: >>> onBackPressed");
            return this.f13752c.L();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.j > 0 || this.k > 0 || this.l > 0 || this.m > 0) {
            if (this.f13751b == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.f13756g.contains(x, y) && !this.f13758i.contains(x, y)) {
                return this.f13751b.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i iVar = this.f13751b;
        if (iVar != null) {
            iVar.b(-2L);
        }
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null) {
            basePopupHelper.K();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null && basePopupHelper.b(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        getLocationOnScreen(this.n);
        a(i2, i3, i4, i5);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt == this.f13751b) {
                measureChild(childAt, b(i2, Label.FORWARD_REFERENCE_TYPE_SHORT), a(i3, Label.FORWARD_REFERENCE_TYPE_SHORT));
            } else {
                a(childAt, b(i2, Label.FORWARD_REFERENCE_TYPE_WIDE), a(i3, Label.FORWARD_REFERENCE_TYPE_WIDE));
            }
        }
        setMeasuredDimension(i2, i3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null && basePopupHelper.c(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.f13752c != null) {
                PopupLog.c("PopupDecorViewProxy", "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.f13752c.N();
            }
        } else if (this.f13752c != null) {
            PopupLog.c("PopupDecorViewProxy", "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.f13752c.N();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        BasePopupWindow basePopupWindow;
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null && (basePopupWindow = basePopupHelper.f5443b) != null) {
            basePopupWindow.a(this, z);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public void a(View view, WindowManager.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("contentView不能为空");
        } else if (view.getParent() == null) {
            int childCount = getChildCount();
            if (childCount >= 2) {
                removeViewsInLayout(1, childCount - 1);
            }
            this.f13753d = view;
            view.setOnClickListener(this.p);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            View findViewById = view.findViewById(this.f13752c.f5447f);
            if (findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new FrameLayout.LayoutParams(this.f13752c.h());
                } else {
                    layoutParams3.width = this.f13752c.h().width;
                    layoutParams3.height = this.f13752c.h().height;
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.leftMargin = this.f13752c.h().leftMargin;
                        marginLayoutParams.topMargin = this.f13752c.h().topMargin;
                        marginLayoutParams.rightMargin = this.f13752c.h().rightMargin;
                        marginLayoutParams.bottomMargin = this.f13752c.h().bottomMargin;
                    }
                }
                View view2 = (View) findViewById.getParent();
                if (e.t.a.h.f.k.y.c.b.a(view2)) {
                    ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                    if (layoutParams4 == null) {
                        layoutParams4 = new ViewGroup.LayoutParams(layoutParams3);
                    } else {
                        layoutParams4.height = -1;
                        layoutParams4.width = -1;
                    }
                    view2.setLayoutParams(layoutParams4);
                }
                findViewById.setLayoutParams(layoutParams3);
                if (findViewById.isFocusable()) {
                    if (findViewById instanceof ViewGroup) {
                        ((ViewGroup) findViewById).setDescendantFocusability(262144);
                    }
                    e.t.a.h.f.k.y.c.b.d(findViewById);
                }
                if (this.f13752c.z()) {
                    View view3 = this.f13752c.I;
                    if (view3 == null) {
                        view3 = findViewById.findFocus();
                    }
                    if (view3 != null) {
                        findViewById = view3;
                    }
                    e.t.a.h.f.k.y.c.a.a(findViewById, 350L);
                }
            }
            layoutParams2.width = this.f13752c.h().width;
            layoutParams2.height = this.f13752c.h().height;
            this.j = this.f13752c.h().leftMargin;
            this.k = this.f13752c.h().topMargin;
            this.l = this.f13752c.h().rightMargin;
            this.m = this.f13752c.h().bottomMargin;
            this.f13752c.R();
            if (layoutParams2.width > 0) {
                layoutParams2.width += this.j + this.l;
            }
            if (layoutParams2.height > 0) {
                layoutParams2.height += this.k + this.m;
            }
            addView(view, layoutParams2);
        }
    }

    public h(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        this.q = e.t.a.h.f.k.y.c.b.a(context);
        a(basePopupHelper);
    }

    public final int a(int i2, int i3) {
        if ((805306368 & i3) == 0) {
            return i2;
        }
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if ((this.f13752c.b0 & i3) == 0 && this.q) {
            size -= e.t.a.h.f.k.y.c.b.c();
        }
        BasePopupHelper basePopupHelper = this.f13752c;
        if ((i3 & basePopupHelper.d0) == 0) {
            int m = basePopupHelper.m();
            int n = this.f13752c.n();
            if (m == 48 || m == 80) {
                size -= n;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    public final void a(View view, int i2, int i3) {
        int i4;
        int i5;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int r = this.f13752c.r();
            int m = this.f13752c.m();
            int n = this.f13752c.n();
            if (this.f13752c.J()) {
                Rect d2 = this.f13752c.d();
                int i6 = d2.left;
                int i7 = d2.top;
                int i8 = d2.right;
                i8 = size - i8;
                int i9 = size2 - d2.bottom;
                i5 = mode;
                i4 = mode2;
                if (this.f13752c.t == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i6 = size - i6;
                }
                if (this.f13752c.u == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i7 = size2 - d2.top;
                    i9 = d2.bottom;
                }
                if ((this.f13752c.d0 & Label.FORWARD_REFERENCE_TYPE_WIDE) == 0) {
                    if (m == 3) {
                        i6 -= n;
                    } else if (m == 5) {
                        i8 -= n;
                    } else if (m == 48) {
                        i7 -= n;
                    } else if (m == 80) {
                        i9 -= n;
                    }
                }
                int i10 = r & 7;
                if (i10 == 3) {
                    if (layoutParams.width == -1) {
                        size = i6;
                    }
                    if (this.f13752c.C()) {
                        size = Math.min(size, i6);
                    }
                } else if (i10 == 5) {
                    if (layoutParams.width == -1) {
                        size = i8;
                    }
                    if (this.f13752c.C()) {
                        size = Math.min(size, i8);
                    }
                }
                int i11 = r & 112;
                if (i11 == 48) {
                    if (layoutParams.height == -1) {
                        size2 = i7;
                    }
                    if (this.f13752c.C()) {
                        size2 = Math.min(size2, i7);
                    }
                } else if (i11 == 80) {
                    if (layoutParams.height == -1) {
                        size2 = i9;
                    }
                    if (this.f13752c.C()) {
                        size2 = Math.min(size2, i9);
                    }
                }
            } else {
                i5 = mode;
                i4 = mode2;
            }
            boolean v = this.f13752c.v();
            i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            if (v) {
                size = this.f13752c.d().width();
                i5 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f13752c.u()) {
                size2 = this.f13752c.d().height();
                i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f13752c.l() > 0 && size < this.f13752c.l()) {
                size = this.f13752c.l();
                i5 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f13752c.j() > 0 && size > this.f13752c.j()) {
                size = this.f13752c.j();
                i5 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f13752c.k() > 0 && size2 < this.f13752c.k()) {
                size2 = this.f13752c.k();
                i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f13752c.i() > 0 && size2 > this.f13752c.i()) {
                size2 = this.f13752c.i();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, i5), View.MeasureSpec.makeMeasureSpec(size2, i4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0366  */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.h.f.k.y.a.h.a(int, int, int, int):void");
    }

    public void a() {
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null) {
            basePopupHelper.P();
        }
        i iVar = this.f13751b;
        if (iVar != null) {
            iVar.b();
        }
        requestLayout();
    }

    @Override // e.t.a.h.f.k.y.a.a.AbstractC0158a
    public void a(Message message) {
        Rect rect;
        if (message.what == 3 && (rect = this.r) != null) {
            a(rect, this.s);
        }
    }

    @Override // e.t.a.h.f.k.y.c.a.c
    public void a(Rect rect, boolean z) {
        int i2;
        if (!this.f13752c.E() || this.f13752c.G()) {
            int i3 = 0;
            if (((this.f13752c.f5448g & 1048576) != 0) || (e.t.a.h.f.k.y.c.b.b() != 2 && (this.f13752c.t() == 32 || this.f13752c.t() == 16))) {
                if (this.r == null) {
                    this.r = new Rect();
                }
                this.r.set(rect);
                this.s = z;
                BasePopupHelper basePopupHelper = this.f13752c;
                View view = basePopupHelper.T;
                if (!((basePopupHelper.f5448g & 65536) == 0 || (i2 = basePopupHelper.S) == 0)) {
                    view = this.f13753d.findViewById(i2);
                }
                if ((this.f13752c.f5448g & 131072) != 0 || view == null) {
                    view = this.f13753d;
                }
                boolean z2 = (this.f13752c.f5448g & 524288) != 0;
                view.getLocationOnScreen(this.n);
                int height = this.n[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i4 = rect.top;
                    int i5 = i4 - height;
                    if (height > i4 || (this.f13752c.f5448g & 262144) == 0 || !this.o.isEmpty()) {
                        i3 = (!this.f13752c.J() || (e.t.a.h.f.k.y.c.b.a(this.f13754e, this.f13755f) & 112) != 48) ? i5 : i5 - this.f13752c.d().height();
                    }
                }
                if (z2) {
                    a(this.f13753d, z, i3);
                } else {
                    View view2 = this.f13753d;
                    view2.setTranslationY(z ? view2.getTranslationY() + i3 : 0.0f);
                }
                if (z) {
                    this.o.set(rect);
                } else {
                    this.o.setEmpty();
                }
            }
        }
    }

    public final void a(View view, boolean z, int i2) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy(i2).setDuration(300L).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    public void a(boolean z) {
        BasePopupHelper basePopupHelper = this.f13752c;
        if (basePopupHelper != null) {
            basePopupHelper.J = null;
            basePopupHelper.a((Object) this);
        }
        i iVar = this.f13751b;
        if (iVar != null) {
            iVar.a(z);
        }
        View view = this.f13753d;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.f13752c = null;
        this.f13753d = null;
    }
}
