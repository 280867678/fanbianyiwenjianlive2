package razerdp.basepopup;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import razerdp.basepopup.BasePopupWindow;
import razerdp.util.C21696b;
import razerdp.util.C21697c;
import razerdp.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PopupDecorViewProxy extends ViewGroup implements AbstractC21659h {

    /* renamed from: a */
    private static final String f67197a = "PopupDecorViewProxy";

    /* renamed from: j */
    private static int f67198j;

    /* renamed from: b */
    private PopupMaskLayout f67199b;

    /* renamed from: c */
    private BasePopupHelper f67200c;

    /* renamed from: d */
    private View f67201d;

    /* renamed from: e */
    private Rect f67202e;

    /* renamed from: f */
    private int f67203f;

    /* renamed from: g */
    private int f67204g;

    /* renamed from: h */
    private int f67205h;

    /* renamed from: i */
    private int f67206i;

    /* renamed from: k */
    private RunnableC21642a f67207k;

    /* renamed from: l */
    private WindowManagerC21671p f67208l;

    /* renamed from: m */
    private C21643b f67209m;

    /* renamed from: n */
    private Rect f67210n;

    /* renamed from: o */
    private int f67211o;

    /* renamed from: p */
    private int f67212p;

    /* renamed from: q */
    private ValueAnimator f67213q;

    /* renamed from: r */
    private boolean f67214r;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private PopupDecorViewProxy(Context context) {
        this(context, null);
    }

    private PopupDecorViewProxy(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupDecorViewProxy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f67202e = new Rect();
        this.f67209m = new C21643b();
        this.f67210n = new Rect();
    }

    /* renamed from: a */
    public static PopupDecorViewProxy m711a(Context context, WindowManagerC21671p pVar, BasePopupHelper basePopupHelper) {
        PopupDecorViewProxy popupDecorViewProxy = new PopupDecorViewProxy(context);
        popupDecorViewProxy.m704a(basePopupHelper, pVar);
        return popupDecorViewProxy;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: a */
    private void m704a(BasePopupHelper basePopupHelper, WindowManagerC21671p pVar) {
        this.f67208l = pVar;
        this.f67200c = basePopupHelper;
        this.f67200c.m789a((AbstractC21659h) this);
        setClipChildren(this.f67200c.m821K());
        this.f67199b = PopupMaskLayout.m689a(getContext(), this.f67200c);
        this.f67209m.f67226e = 0;
        if (!this.f67200c.m738u()) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            addViewInLayout(this.f67199b, -1, new ViewGroup.LayoutParams(-1, -1));
            this.f67199b.setOnTouchListener(new View.OnTouchListener() { // from class: razerdp.basepopup.PopupDecorViewProxy.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        return PopupDecorViewProxy.this.f67200c.m739t();
                    }
                    if (action != 1 || !PopupDecorViewProxy.this.f67200c.m739t()) {
                        return false;
                    }
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (PopupDecorViewProxy.this.f67201d != null) {
                        View findViewById = PopupDecorViewProxy.this.f67201d.findViewById(PopupDecorViewProxy.this.f67200c.m817O());
                        if (findViewById == null) {
                            PopupDecorViewProxy.this.f67201d.getGlobalVisibleRect(PopupDecorViewProxy.this.f67202e);
                        } else {
                            findViewById.getGlobalVisibleRect(PopupDecorViewProxy.this.f67202e);
                        }
                    }
                    if (PopupDecorViewProxy.this.f67202e.contains(x, y)) {
                        return false;
                    }
                    PopupDecorViewProxy.this.f67200c.onOutSideTouch();
                    return false;
                }
            });
            return;
        }
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        Activity a = C21697c.m472a(getContext(), 15);
        if (a != null) {
            m712a(a);
            m707a(a.getWindow());
        }
    }

    /* renamed from: a */
    private void m712a(Activity activity) {
        if (!(activity == null || activity.getWindow() == null)) {
            View decorView = activity.getWindow().getDecorView();
            if (decorView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) decorView;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof PopupMaskLayout) {
                        viewGroup.removeViewInLayout(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m707a(Window window) {
        View decorView = window == null ? null : window.getDecorView();
        if (!(decorView instanceof ViewGroup)) {
            PopupMaskLayout popupMaskLayout = this.f67199b;
            if (popupMaskLayout != null) {
                popupMaskLayout.onDetachedFromWindow();
                this.f67199b = null;
                return;
            }
            return;
        }
        ((ViewGroup) decorView).addView(this.f67199b, -1, -1);
    }

    /* renamed from: a */
    public void m708a(View view, WindowManager.LayoutParams layoutParams) {
        View childAt;
        if (view != null) {
            if (getChildCount() == 2) {
                removeViewsInLayout(1, 1);
            }
            this.f67201d = view;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            if (this.f67200c.m820L() == null) {
                View a = m710a(view);
                if (a != null) {
                    if (!this.f67200c.m766e()) {
                        if (layoutParams2.width <= 0) {
                            layoutParams2.width = a.getMeasuredWidth() <= 0 ? this.f67200c.m762f() : a.getMeasuredWidth();
                        }
                        if (layoutParams2.height <= 0) {
                            layoutParams2.height = a.getMeasuredHeight() <= 0 ? this.f67200c.m759g() : a.getMeasuredHeight();
                        }
                    } else {
                        layoutParams2.width = this.f67200c.m762f();
                        layoutParams2.height = this.f67200c.m759g();
                    }
                }
            } else {
                if ((view instanceof ViewGroup) && (childAt = ((ViewGroup) view).getChildAt(0)) != null) {
                    childAt.setLayoutParams(new FrameLayout.LayoutParams(this.f67200c.m820L()));
                }
                layoutParams2.width = this.f67200c.m762f();
                layoutParams2.height = this.f67200c.m759g();
                this.f67203f = this.f67200c.m820L().leftMargin;
                this.f67204g = this.f67200c.m820L().topMargin;
                this.f67205h = this.f67200c.m820L().rightMargin;
                this.f67206i = this.f67200c.m820L().bottomMargin;
            }
            addView(view, layoutParams2);
            return;
        }
        throw new NullPointerException("contentView不能为空");
    }

    /* renamed from: a */
    private View m710a(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return view;
        }
        String simpleName = viewGroup.getClass().getSimpleName();
        while (!m705a(simpleName)) {
            view2 = viewGroup.getChildAt(0);
            simpleName = view2.getClass().getSimpleName();
            if (!(view2 instanceof ViewGroup)) {
                break;
            }
            viewGroup = (ViewGroup) view2;
        }
        return view2;
    }

    /* renamed from: a */
    private boolean m705a(String str) {
        return !TextUtils.equals(str, "PopupDecorView") && !TextUtils.equals(str, "PopupViewContainer") && !TextUtils.equals(str, "PopupBackgroundView");
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f67209m.f67226e &= -2;
        this.f67209m.f67226e &= -17;
        PopupLog.m444a("onMeasure", Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getSize(i2)));
        if (!this.f67200c.m738u()) {
            m714a(i, i2);
        } else {
            m700b(i, i2);
        }
    }

    /* renamed from: a */
    private void m714a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (getResources().getConfiguration().orientation == 2) {
            if (size < size2) {
                i = View.MeasureSpec.makeMeasureSpec(size2, mode2);
                i2 = View.MeasureSpec.makeMeasureSpec(size, mode);
            }
        } else if (size > size2) {
            i = View.MeasureSpec.makeMeasureSpec(size2, mode2);
            i2 = View.MeasureSpec.makeMeasureSpec(size, mode);
        }
        PopupLog.m444a("measureWithIntercept", Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getSize(i2)));
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.f67199b) {
                measureChild(childAt, View.MeasureSpec.makeMeasureSpec(m715a(), 1073741824), View.MeasureSpec.makeMeasureSpec(m701b(), 1073741824));
            } else {
                m709a(childAt, i, i2);
            }
        }
        setMeasuredDimension(m715a(), m701b());
    }

    /* renamed from: b */
    private void m700b(int i, int i2) {
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            View view = this.f67201d;
            if (childAt == view) {
                m709a(view, i, i2);
            } else {
                measureChild(childAt, i, i2);
            }
            i3 = Math.max(i3, childAt.getMeasuredWidth());
            i5 = Math.max(i5, childAt.getMeasuredHeight());
            i4 = combineMeasuredStates(i4, childAt.getMeasuredState());
        }
        setMeasuredDimension(resolveSizeAndState(i3, i, i4), resolveSizeAndState(i5, i2, i4 << 16));
    }

    /* renamed from: a */
    private void m709a(View view, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int a;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            boolean z = false;
            int childMeasureSpec = getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int m = this.f67200c.m746m();
            boolean z2 = this.f67200c.m748l() == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
            if (this.f67200c.m830B() && this.f67200c.m750k()) {
                z = true;
            }
            if (z && size > (a = C21697c.m474a(size, this.f67200c.m811U(), size)) && !this.f67200c.m809W()) {
                C21643b bVar = this.f67209m;
                bVar.f67226e = 1 | bVar.f67226e;
                size = a;
            }
            if (this.f67200c.m811U() > 0 && size2 < this.f67200c.m811U()) {
                size = this.f67200c.m811U();
            }
            if (this.f67200c.m814R() > 0 && size > this.f67200c.m814R()) {
                size = this.f67200c.m814R();
            }
            if (z) {
                if ((m & 112) != 48) {
                    if (z2) {
                        i3 = this.f67200c.m733z() + this.f67200c.m735x();
                    } else {
                        i3 = m701b() - (this.f67200c.m733z() + this.f67200c.m735x());
                    }
                    if (this.f67200c.m742q() && ((this.f67200c.m810V() > 0 && i3 < this.f67200c.m810V()) || i3 <= (size2 >> 2))) {
                        if (z2) {
                            i3 = this.f67200c.m733z() + this.f67200c.m735x();
                        } else {
                            i3 = this.f67200c.m733z();
                        }
                    }
                } else {
                    if (z2) {
                        i3 = m701b() - this.f67200c.m733z();
                    } else {
                        i3 = this.f67200c.m733z();
                    }
                    if (this.f67200c.m742q() && ((this.f67200c.m810V() > 0 && i3 < this.f67200c.m810V()) || i3 <= (size2 >> 2))) {
                        if (z2) {
                            i6 = m701b();
                            i5 = this.f67200c.m733z();
                        } else {
                            i6 = m701b();
                            i5 = this.f67200c.m733z() + this.f67200c.m735x();
                        }
                        i3 = i6 - i5;
                    }
                }
                int i7 = (i3 - this.f67204g) - this.f67206i;
                if (i7 <= 0) {
                    Log.e(f67197a, "BasePopup 可用展示空间小于或等于0，高度将按原测量值设定，不进行调整适配");
                    this.f67209m.f67226e |= 16;
                    i4 = size2;
                } else {
                    i4 = C21697c.m474a(i7, this.f67200c.m810V(), i7);
                }
                if (size2 > i4 && !this.f67200c.m809W()) {
                    this.f67209m.f67226e |= 16;
                    size2 = i4;
                }
            }
            if (this.f67200c.m810V() > 0 && size2 < this.f67200c.m810V()) {
                size2 = this.f67200c.m810V();
            }
            if (this.f67200c.m813S() > 0 && size2 > this.f67200c.m813S()) {
                size2 = this.f67200c.m813S();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        PopupLog.m444a("onLayout", Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        if (!this.f67200c.m738u()) {
            m699b(i, i2, i3, i4);
        } else {
            m713a(i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    private void m713a(int i, int i2, int i3, int i4) {
        if ((this.f67209m.f67226e & 256) != 0 && (getLayoutParams() instanceof WindowManager.LayoutParams)) {
            this.f67208l.updateViewLayout(this, getLayoutParams());
        }
        int childCount = getChildCount();
        if (childCount > 0) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(i, i2, i3, i4);
                if (childAt == this.f67201d && this.f67199b != null && this.f67200c.m824H() && this.f67200c.m823I() != 0) {
                    if (getLayoutParams() instanceof WindowManager.LayoutParams) {
                        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) getLayoutParams();
                        i += layoutParams.x;
                        i2 += layoutParams.y;
                        i3 += layoutParams.x;
                        i4 += layoutParams.y;
                    }
                    this.f67199b.m691a(this.f67200c.m823I(), i, i2, i3, i4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fe A[SYNTHETIC] */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m699b(int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: razerdp.basepopup.PopupDecorViewProxy.m699b(int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0217  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m706a(android.view.WindowManager.LayoutParams r10) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: razerdp.basepopup.PopupDecorViewProxy.m706a(android.view.WindowManager$LayoutParams):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout popupMaskLayout = this.f67199b;
        if (popupMaskLayout != null) {
            popupMaskLayout.m690a(-2L);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f67200c;
        if (basePopupHelper != null) {
            return basePopupHelper.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.f67200c;
        if (basePopupHelper != null && basePopupHelper.onDispatchKeyEvent(keyEvent)) {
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
        } else if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.f67200c == null) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            PopupLog.m444a(f67197a, "dispatchKeyEvent: >>> onBackPressed");
            return this.f67200c.onBackPressed();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.f67200c;
        if (basePopupHelper != null && basePopupHelper.onTouchEvent(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.f67200c != null) {
                PopupLog.m444a(f67197a, "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.f67200c.onOutSideTouch();
            }
        } else if (this.f67200c != null) {
            PopupLog.m444a(f67197a, "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.f67200c.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    int m715a() {
        int d = C21696b.m483d(getContext());
        PopupLog.m446a((Object) ("autoSize  width = " + d));
        return d;
    }

    /* renamed from: b */
    int m701b() {
        int c = C21696b.m484c(getContext());
        PopupLog.m446a((Object) ("autoSize  height = " + c));
        return c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        PopupMaskLayout popupMaskLayout;
        super.onDetachedFromWindow();
        if (!(!this.f67200c.m738u() || (popupMaskLayout = this.f67199b) == null || popupMaskLayout.getParent() == null)) {
            ((ViewGroup) this.f67199b.getParent()).removeViewInLayout(this.f67199b);
        }
        this.f67200c.m789a((AbstractC21659h) null);
        RunnableC21642a aVar = this.f67207k;
        if (aVar != null) {
            removeCallbacks(aVar);
            this.f67207k = null;
        }
    }

    /* renamed from: c */
    public void m697c() {
        BasePopupHelper basePopupHelper = this.f67200c;
        if (basePopupHelper != null) {
            basePopupHelper.mo635Z();
        }
        PopupMaskLayout popupMaskLayout = this.f67199b;
        if (popupMaskLayout != null) {
            popupMaskLayout.m692a();
        }
        if (isLayoutRequested()) {
            requestLayout();
        }
    }

    /* renamed from: d */
    private void m695d() {
        RunnableC21642a aVar = this.f67207k;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
    }

    /* renamed from: a */
    private void m702a(boolean z) {
        if (this.f67207k == null) {
            this.f67207k = new RunnableC21642a(z);
        } else {
            m695d();
        }
        this.f67207k.f67220b = z;
        postDelayed(this.f67207k, 32L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: razerdp.basepopup.PopupDecorViewProxy$a */
    /* loaded from: classes.dex */
    public final class RunnableC21642a implements Runnable {

        /* renamed from: b */
        private boolean f67220b;

        /* renamed from: c */
        private boolean f67221c;

        RunnableC21642a(boolean z) {
            this.f67220b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PopupDecorViewProxy.this.f67200c != null && !this.f67221c) {
                if (this.f67220b) {
                    PopupDecorViewProxy.this.f67200c.onAnchorTop();
                } else {
                    PopupDecorViewProxy.this.f67200c.onAnchorBottom();
                }
                this.f67221c = true;
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() { // from class: razerdp.basepopup.PopupDecorViewProxy.2
            @Override // java.lang.Runnable
            public void run() {
                PopupDecorViewProxy.this.m697c();
            }
        });
    }

    @Override // razerdp.basepopup.AbstractC21659h
    /* renamed from: a */
    public void mo641a(int i, int i2, boolean z, boolean z2) {
        View findFocus;
        int i3;
        int a;
        if (C21696b.m482e(getContext()) != 2) {
            if ((this.f67200c.m816P() == 32 || this.f67200c.m816P() == 16) && (findFocus = findFocus()) != null && this.f67214r != z) {
                findFocus.getGlobalVisibleRect(this.f67210n);
                final ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (this.f67200c.m738u()) {
                    i3 = layoutParams instanceof WindowManager.LayoutParams ? ((WindowManager.LayoutParams) layoutParams).y : this.f67201d.getTop();
                } else {
                    i3 = 0;
                }
                if (!z2) {
                    i3 -= C21696b.m481f(getContext());
                }
                if (!z || i <= 0) {
                    this.f67211o = 0;
                } else {
                    int bottom = (this.f67201d.getBottom() + i3) - i;
                    if (bottom > 0 && this.f67210n.top + i3 >= bottom) {
                        this.f67211o = bottom;
                    } else if (this.f67210n.bottom > i) {
                        this.f67211o = this.f67210n.bottom - i;
                    }
                }
                if (!(this.f67200c.m818N() == null || (a = this.f67200c.m818N().mo840a(i2, z, this.f67211o)) == 0)) {
                    this.f67211o = a;
                }
                if (this.f67200c.m738u()) {
                    ValueAnimator valueAnimator = this.f67213q;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    int[] iArr = new int[2];
                    iArr[0] = i3;
                    iArr[1] = z ? i3 - this.f67211o : this.f67212p;
                    this.f67213q = ValueAnimator.ofInt(iArr);
                    this.f67213q.setDuration(300L);
                    this.f67213q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: razerdp.basepopup.PopupDecorViewProxy.3
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            ViewGroup.LayoutParams layoutParams2 = layoutParams;
                            if (layoutParams2 instanceof WindowManager.LayoutParams) {
                                ((WindowManager.LayoutParams) layoutParams2).y = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                                PopupDecorViewProxy.this.f67208l.m553a((View) PopupDecorViewProxy.this, layoutParams);
                            }
                        }
                    });
                    this.f67213q.start();
                } else {
                    this.f67201d.animate().cancel();
                    this.f67201d.animate().translationY(-this.f67211o).setDuration(300L).start();
                    PopupLog.m444a("onKeyboardChange", Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(this.f67211o));
                }
                this.f67214r = z;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.basepopup.PopupDecorViewProxy$b */
    /* loaded from: classes.dex */
    public static class C21643b {

        /* renamed from: a */
        static final int f67222a = 0;

        /* renamed from: b */
        static final int f67223b = 1;

        /* renamed from: c */
        static final int f67224c = 16;

        /* renamed from: d */
        static final int f67225d = 256;

        /* renamed from: e */
        int f67226e;

        C21643b() {
        }
    }
}
