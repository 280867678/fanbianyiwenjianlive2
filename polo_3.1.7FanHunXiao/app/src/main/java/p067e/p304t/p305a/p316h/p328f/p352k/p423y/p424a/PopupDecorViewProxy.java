package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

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
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupHelper;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupEvent;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;

/* renamed from: e.t.a.h.f.k.y.a.h */
/* loaded from: classes2.dex */
public final class PopupDecorViewProxy extends ViewGroup implements C5951a.AbstractC5954c, BasePopupEvent.AbstractC5935a, ClearMemoryObject {

    /* renamed from: b */
    public PopupMaskLayout f19912b;

    /* renamed from: c */
    public BasePopupHelper f19913c;

    /* renamed from: d */
    public View f19914d;

    /* renamed from: e */
    public Rect f19915e;

    /* renamed from: f */
    public Rect f19916f;

    /* renamed from: g */
    public Rect f19917g;

    /* renamed from: h */
    public Rect f19918h;

    /* renamed from: i */
    public Rect f19919i;

    /* renamed from: j */
    public int f19920j;

    /* renamed from: k */
    public int f19921k;

    /* renamed from: l */
    public int f19922l;

    /* renamed from: m */
    public int f19923m;

    /* renamed from: n */
    public int[] f19924n;

    /* renamed from: o */
    public Rect f19925o;

    /* renamed from: p */
    public View.OnClickListener f19926p;

    /* renamed from: q */
    public boolean f19927q;

    /* renamed from: r */
    public Rect f19928r;

    /* renamed from: s */
    public boolean f19929s;

    /* compiled from: PopupDecorViewProxy.java */
    /* renamed from: e.t.a.h.f.k.y.a.h$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5939a implements View.OnClickListener {
        public View$OnClickListenerC5939a(PopupDecorViewProxy hVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* compiled from: PopupDecorViewProxy.java */
    /* renamed from: e.t.a.h.f.k.y.a.h$b */
    /* loaded from: classes2.dex */
    public class RunnableC5940b implements Runnable {
        public RunnableC5940b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupDecorViewProxy.this.m1807a();
        }
    }

    public PopupDecorViewProxy(Context context) {
        super(context);
        this.f19915e = new Rect();
        this.f19916f = new Rect();
        this.f19917g = new Rect();
        this.f19918h = new Rect();
        this.f19919i = new Rect();
        this.f19924n = new int[2];
        this.f19925o = new Rect();
        this.f19926p = new View$OnClickListenerC5939a(this);
        this.f19927q = true;
        this.f19929s = false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    public final void m1801a(BasePopupHelper basePopupHelper) {
        this.f19913c = basePopupHelper;
        this.f19913c.m13650a(this, this);
        BasePopupHelper basePopupHelper2 = this.f19913c;
        basePopupHelper2.f9050J = this;
        setClipChildren(basePopupHelper2.m13686B());
        this.f19912b = new PopupMaskLayout(getContext(), this.f19913c);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.f19912b, -1, new ViewGroup.LayoutParams(-1, -1));
    }

    /* renamed from: b */
    public final int m1799b(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        BasePopupHelper basePopupHelper = this.f19913c;
        if ((i2 & basePopupHelper.f9073d0) == 0) {
            int m = basePopupHelper.m13615m();
            int n = this.f19913c.m13614n();
            if (m == 3 || m == 5) {
                size -= n;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null && basePopupHelper.m13660a(keyEvent)) {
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
        } else if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.f19913c == null) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            PopupLog.m13476c("PopupDecorViewProxy", "dispatchKeyEvent: >>> onBackPressed");
            return this.f19913c.m13676L();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f19920j > 0 || this.f19921k > 0 || this.f19922l > 0 || this.f19923m > 0) {
            if (this.f19912b == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.f19917g.contains(x, y) && !this.f19919i.contains(x, y)) {
                return this.f19912b.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout iVar = this.f19912b;
        if (iVar != null) {
            iVar.m1789b(-2L);
        }
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null) {
            basePopupHelper.m13677K();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new RunnableC5940b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1800a(true);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null && basePopupHelper.m13644b(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLocationOnScreen(this.f19924n);
        m1805a(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.f19912b) {
                measureChild(childAt, m1799b(i, Label.FORWARD_REFERENCE_TYPE_SHORT), m1806a(i2, Label.FORWARD_REFERENCE_TYPE_SHORT));
            } else {
                m1804a(childAt, m1799b(i, Label.FORWARD_REFERENCE_TYPE_WIDE), m1806a(i2, Label.FORWARD_REFERENCE_TYPE_WIDE));
            }
        }
        setMeasuredDimension(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null && basePopupHelper.m13636c(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.f19913c != null) {
                PopupLog.m13476c("PopupDecorViewProxy", "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.f19913c.m13674N();
            }
        } else if (this.f19913c != null) {
            PopupLog.m13476c("PopupDecorViewProxy", "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.f19913c.m13674N();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        BasePopupWindow basePopupWindow;
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null && (basePopupWindow = basePopupHelper.f9068b) != null) {
            basePopupWindow.m13585a(this, z);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: a */
    public void m1803a(View view, WindowManager.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("contentView不能为空");
        } else if (view.getParent() == null) {
            int childCount = getChildCount();
            if (childCount >= 2) {
                removeViewsInLayout(1, childCount - 1);
            }
            this.f19914d = view;
            view.setOnClickListener(this.f19926p);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            View findViewById = view.findViewById(this.f19913c.f9076f);
            if (findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new FrameLayout.LayoutParams(this.f19913c.m13620h());
                } else {
                    layoutParams3.width = this.f19913c.m13620h().width;
                    layoutParams3.height = this.f19913c.m13620h().height;
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.leftMargin = this.f19913c.m13620h().leftMargin;
                        marginLayoutParams.topMargin = this.f19913c.m13620h().topMargin;
                        marginLayoutParams.rightMargin = this.f19913c.m13620h().rightMargin;
                        marginLayoutParams.bottomMargin = this.f19913c.m13620h().bottomMargin;
                    }
                }
                View view2 = (View) findViewById.getParent();
                if (PopupUiUtils.m1686a(view2)) {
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
                    PopupUiUtils.m1678d(findViewById);
                }
                if (this.f19913c.m13602z()) {
                    View view3 = this.f19913c.f9049I;
                    if (view3 == null) {
                        view3 = findViewById.findFocus();
                    }
                    if (view3 != null) {
                        findViewById = view3;
                    }
                    C5951a.m1694a(findViewById, 350L);
                }
            }
            layoutParams2.width = this.f19913c.m13620h().width;
            layoutParams2.height = this.f19913c.m13620h().height;
            this.f19920j = this.f19913c.m13620h().leftMargin;
            this.f19921k = this.f19913c.m13620h().topMargin;
            this.f19922l = this.f19913c.m13620h().rightMargin;
            this.f19923m = this.f19913c.m13620h().bottomMargin;
            this.f19913c.m13670R();
            if (layoutParams2.width > 0) {
                layoutParams2.width += this.f19920j + this.f19922l;
            }
            if (layoutParams2.height > 0) {
                layoutParams2.height += this.f19921k + this.f19923m;
            }
            addView(view, layoutParams2);
        }
    }

    public PopupDecorViewProxy(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        this.f19927q = PopupUiUtils.m1690a(context);
        m1801a(basePopupHelper);
    }

    /* renamed from: a */
    public final int m1806a(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if ((this.f19913c.f9069b0 & i2) == 0 && this.f19927q) {
            size -= PopupUiUtils.m1680c();
        }
        BasePopupHelper basePopupHelper = this.f19913c;
        if ((i2 & basePopupHelper.f9073d0) == 0) {
            int m = basePopupHelper.m13615m();
            int n = this.f19913c.m13614n();
            if (m == 48 || m == 80) {
                size -= n;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    /* renamed from: a */
    public final void m1804a(View view, int i, int i2) {
        int i3;
        int i4;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int r = this.f19913c.m13610r();
            int m = this.f19913c.m13615m();
            int n = this.f19913c.m13614n();
            if (this.f19913c.m13678J()) {
                Rect d = this.f19913c.m13632d();
                int i5 = d.left;
                int i6 = d.top;
                int i7 = d.right;
                i7 = size - i7;
                int i8 = size2 - d.bottom;
                i4 = mode;
                i3 = mode2;
                if (this.f19913c.f9090t == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i5 = size - i5;
                }
                if (this.f19913c.f9091u == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i6 = size2 - d.top;
                    i8 = d.bottom;
                }
                if ((this.f19913c.f9073d0 & Label.FORWARD_REFERENCE_TYPE_WIDE) == 0) {
                    if (m == 3) {
                        i5 -= n;
                    } else if (m == 5) {
                        i7 -= n;
                    } else if (m == 48) {
                        i6 -= n;
                    } else if (m == 80) {
                        i8 -= n;
                    }
                }
                int i9 = r & 7;
                if (i9 == 3) {
                    if (layoutParams.width == -1) {
                        size = i5;
                    }
                    if (this.f19913c.m13685C()) {
                        size = Math.min(size, i5);
                    }
                } else if (i9 == 5) {
                    if (layoutParams.width == -1) {
                        size = i7;
                    }
                    if (this.f19913c.m13685C()) {
                        size = Math.min(size, i7);
                    }
                }
                int i10 = r & 112;
                if (i10 == 48) {
                    if (layoutParams.height == -1) {
                        size2 = i6;
                    }
                    if (this.f19913c.m13685C()) {
                        size2 = Math.min(size2, i6);
                    }
                } else if (i10 == 80) {
                    if (layoutParams.height == -1) {
                        size2 = i8;
                    }
                    if (this.f19913c.m13685C()) {
                        size2 = Math.min(size2, i8);
                    }
                }
            } else {
                i4 = mode;
                i3 = mode2;
            }
            boolean v = this.f19913c.m13606v();
            i3 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            if (v) {
                size = this.f19913c.m13632d().width();
                i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f19913c.m13607u()) {
                size2 = this.f19913c.m13632d().height();
                i3 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f19913c.m13616l() > 0 && size < this.f19913c.m13616l()) {
                size = this.f19913c.m13616l();
                i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f19913c.m13618j() > 0 && size > this.f19913c.m13618j()) {
                size = this.f19913c.m13618j();
                i4 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f19913c.m13617k() > 0 && size2 < this.f19913c.m13617k()) {
                size2 = this.f19913c.m13617k();
                i3 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            }
            if (this.f19913c.m13619i() > 0 && size2 > this.f19913c.m13619i()) {
                size2 = this.f19913c.m13619i();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, i4), View.MeasureSpec.makeMeasureSpec(size2, i3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0366  */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1805a(int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.PopupDecorViewProxy.m1805a(int, int, int, int):void");
    }

    /* renamed from: a */
    public void m1807a() {
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null) {
            basePopupHelper.m13672P();
        }
        PopupMaskLayout iVar = this.f19912b;
        if (iVar != null) {
            iVar.m1790b();
        }
        requestLayout();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupEvent.AbstractC5935a
    /* renamed from: a */
    public void mo1794a(Message message) {
        Rect rect;
        if (message.what == 3 && (rect = this.f19928r) != null) {
            mo1693a(rect, this.f19929s);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a.AbstractC5954c
    /* renamed from: a */
    public void mo1693a(Rect rect, boolean z) {
        int i;
        if (!this.f19913c.m13683E() || this.f19913c.m13681G()) {
            int i2 = 0;
            if (((this.f19913c.f9077g & 1048576) != 0) || (PopupUiUtils.m1683b() != 2 && (this.f19913c.m13608t() == 32 || this.f19913c.m13608t() == 16))) {
                if (this.f19928r == null) {
                    this.f19928r = new Rect();
                }
                this.f19928r.set(rect);
                this.f19929s = z;
                BasePopupHelper basePopupHelper = this.f19913c;
                View view = basePopupHelper.f9060T;
                if (!((basePopupHelper.f9077g & 65536) == 0 || (i = basePopupHelper.f9059S) == 0)) {
                    view = this.f19914d.findViewById(i);
                }
                if ((this.f19913c.f9077g & 131072) != 0 || view == null) {
                    view = this.f19914d;
                }
                boolean z2 = (this.f19913c.f9077g & 524288) != 0;
                view.getLocationOnScreen(this.f19924n);
                int height = this.f19924n[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i3 = rect.top;
                    int i4 = i3 - height;
                    if (height > i3 || (this.f19913c.f9077g & 262144) == 0 || !this.f19925o.isEmpty()) {
                        i2 = (!this.f19913c.m13678J() || (PopupUiUtils.m1687a(this.f19915e, this.f19916f) & 112) != 48) ? i4 : i4 - this.f19913c.m13632d().height();
                    }
                }
                if (z2) {
                    m1802a(this.f19914d, z, i2);
                } else {
                    View view2 = this.f19914d;
                    view2.setTranslationY(z ? view2.getTranslationY() + i2 : 0.0f);
                }
                if (z) {
                    this.f19925o.set(rect);
                } else {
                    this.f19925o.setEmpty();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m1802a(View view, boolean z, int i) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy(i).setDuration(300L).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    /* renamed from: a */
    public void m1800a(boolean z) {
        BasePopupHelper basePopupHelper = this.f19913c;
        if (basePopupHelper != null) {
            basePopupHelper.f9050J = null;
            basePopupHelper.m13651a((Object) this);
        }
        PopupMaskLayout iVar = this.f19912b;
        if (iVar != null) {
            iVar.m1791a(z);
        }
        View view = this.f19914d;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.f19913c = null;
        this.f19914d = null;
    }
}
