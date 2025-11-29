package in.srain.cube.views.ptr;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import in.srain.cube.views.ptr.header.MaterialHeader;
import java.util.Objects;
import tencent.p485or.C4210f;
import tencent.p485or.PtrHandler;
import tencent.p485or.PtrUIHandler;
import tencent.p485or.PtrUIHandlerHolder;
import tencent.p485or.PtrUIHandlerHook;
import tencent.p547qr.PtrIndicator;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class PtrFrameLayout extends ViewGroup {

    /* renamed from: v */
    public static int f4885v = 1;

    /* renamed from: a */
    public byte f4886a;

    /* renamed from: b */
    public final String f4887b;

    /* renamed from: c */
    public View f4888c;

    /* renamed from: d */
    public int f4889d;

    /* renamed from: e */
    public int f4890e;

    /* renamed from: f */
    public int f4891f;

    /* renamed from: g */
    public int f4892g;

    /* renamed from: h */
    public boolean f4893h;

    /* renamed from: i */
    public boolean f4894i;

    /* renamed from: j */
    public View f4895j;

    /* renamed from: k */
    public PtrUIHandlerHolder f4896k;

    /* renamed from: l */
    public PtrHandler f4897l;

    /* renamed from: m */
    public RunnableC0786d f4898m;

    /* renamed from: n */
    public int f4899n;

    /* renamed from: o */
    public int f4900o;

    /* renamed from: p */
    public int f4901p;

    /* renamed from: q */
    public MotionEvent f4902q;

    /* renamed from: r */
    public PtrUIHandlerHook f4903r;

    /* renamed from: s */
    public PtrIndicator f4904s;

    /* renamed from: t */
    public boolean f4905t;

    /* renamed from: u */
    public Runnable f4906u;

    /* renamed from: in.srain.cube.views.ptr.PtrFrameLayout$a */
    /* loaded from: classes.dex */
    public class RunnableC0783a implements Runnable {
        public RunnableC0783a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PtrFrameLayout ptrFrameLayout = PtrFrameLayout.this;
            ptrFrameLayout.f4886a = (byte) 4;
            if (!ptrFrameLayout.f4898m.f4909c || !ptrFrameLayout.m9997a()) {
                ptrFrameLayout.m9995c(false);
            }
        }
    }

    /* renamed from: in.srain.cube.views.ptr.PtrFrameLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0784b implements Runnable {
        public RunnableC0784b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = PtrFrameLayout.f4885v;
            PtrFrameLayout.this.m9995c(true);
        }
    }

    /* renamed from: in.srain.cube.views.ptr.PtrFrameLayout$c */
    /* loaded from: classes.dex */
    public static class C0785c extends ViewGroup.MarginLayoutParams {
        public C0785c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0785c(int i, int i2) {
            super(i, i2);
        }

        public C0785c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: in.srain.cube.views.ptr.PtrFrameLayout$d */
    /* loaded from: classes.dex */
    public class RunnableC0786d implements Runnable {

        /* renamed from: a */
        public int f4907a;

        /* renamed from: b */
        public Scroller f4908b;

        /* renamed from: c */
        public boolean f4909c = false;

        /* renamed from: d */
        public int f4910d;

        /* renamed from: e */
        public int f4911e;

        public RunnableC0786d() {
            this.f4908b = new Scroller(PtrFrameLayout.this.getContext());
        }

        /* renamed from: a */
        public final void m9988a() {
            this.f4909c = false;
            this.f4907a = 0;
            PtrFrameLayout.this.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m9987b(int i, int i2) {
            PtrFrameLayout ptrFrameLayout = PtrFrameLayout.this;
            int i3 = ptrFrameLayout.f4904s.f18419e;
            if (!(i3 == i)) {
                this.f4910d = i3;
                this.f4911e = i;
                int i4 = i - i3;
                int i5 = PtrFrameLayout.f4885v;
                ptrFrameLayout.removeCallbacks(this);
                this.f4907a = 0;
                if (!this.f4908b.isFinished()) {
                    this.f4908b.forceFinished(true);
                }
                this.f4908b.startScroll(0, 0, 0, i4, i2);
                PtrFrameLayout.this.post(this);
                this.f4909c = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = !this.f4908b.computeScrollOffset() || this.f4908b.isFinished();
            int currY = this.f4908b.getCurrY();
            int i = currY - this.f4907a;
            int i2 = PtrFrameLayout.f4885v;
            if (!z) {
                this.f4907a = currY;
                PtrFrameLayout.this.m9996b(i);
                PtrFrameLayout.this.post(this);
                return;
            }
            m9988a();
            PtrFrameLayout ptrFrameLayout = PtrFrameLayout.this;
            if (ptrFrameLayout.f4904s.m4473c() && ptrFrameLayout.m9997a()) {
                ptrFrameLayout.m9993e(true);
            }
        }
    }

    public PtrFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean m9997a() {
        return (this.f4901p & 3) > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x006e, code lost:
        if (((r13.f4901p & 4) > 0) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9996b(float r14) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in.srain.cube.views.ptr.PtrFrameLayout.m9996b(float):void");
    }

    /* renamed from: c */
    public final void m9995c(boolean z) {
        PtrUIHandlerHook dVar;
        if (this.f4904s.m4473c() && !z && (dVar = this.f4903r) != null) {
            byte b = dVar.f16592b;
            if (b == 0) {
                dVar.f16592b = (byte) 1;
                ((MaterialHeader.C0788b) dVar).run();
            } else if (b == 2) {
                Runnable runnable = dVar.f16591a;
                if (runnable != null) {
                    runnable.run();
                }
                dVar.f16592b = (byte) 2;
            }
        } else if (this.f4896k.m5279f()) {
            PtrUIHandlerHolder cVar = this.f4896k;
            Objects.requireNonNull(cVar);
            do {
                PtrUIHandler bVar = cVar.f16589a;
                if (bVar != null) {
                    bVar.mo5284a(this);
                }
                cVar = cVar.f16590b;
            } while (cVar != null);
            PtrIndicator aVar = this.f4904s;
            aVar.f18427m = aVar.f18419e;
            m9991g();
            m9990h();
        } else {
            PtrIndicator aVar2 = this.f4904s;
            aVar2.f18427m = aVar2.f18419e;
            m9991g();
            m9990h();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0785c;
    }

    /* renamed from: d */
    public void m9994d() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        if (r0 != 3) goto L31;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in.srain.cube.views.ptr.PtrFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: e */
    public final void m9993e(boolean z) {
        m9989i();
        byte b = this.f4886a;
        boolean z2 = false;
        if (b == 3) {
            if (this.f4893h) {
                PtrIndicator aVar = this.f4904s;
                if (aVar.f18419e > aVar.m4474b()) {
                    z2 = true;
                }
                if (z2 && !z) {
                    this.f4898m.m9987b(this.f4904s.m4474b(), this.f4891f);
                    return;
                }
                return;
            }
            m9991g();
        } else if (b == 4) {
            m9995c(false);
        } else {
            m9991g();
        }
    }

    /* renamed from: f */
    public final void m9992f() {
        MotionEvent motionEvent = this.f4902q;
        if (motionEvent != null) {
            super.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime() + ViewConfiguration.getLongPressTimeout(), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
        }
    }

    /* renamed from: g */
    public final void m9991g() {
        if (!this.f4904s.f18425k) {
            this.f4898m.m9987b(0, this.f4892g);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0785c(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0785c(layoutParams);
    }

    public View getContentView() {
        return this.f4888c;
    }

    public float getDurationToClose() {
        return this.f4891f;
    }

    public long getDurationToCloseHeader() {
        return this.f4892g;
    }

    public int getHeaderHeight() {
        return this.f4900o;
    }

    public View getHeaderView() {
        return this.f4895j;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.f4904s.m4474b();
    }

    public int getOffsetToRefresh() {
        return this.f4904s.f18415a;
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.f4904s.f18423i;
    }

    public float getResistance() {
        return this.f4904s.f18424j;
    }

    /* renamed from: h */
    public final boolean m9990h() {
        byte b = this.f4886a;
        if ((b != 4 && b != 2) || !this.f4904s.m4472d()) {
            return false;
        }
        if (this.f4896k.m5279f()) {
            PtrUIHandlerHolder cVar = this.f4896k;
            Objects.requireNonNull(cVar);
            do {
                PtrUIHandler bVar = cVar.f16589a;
                if (bVar != null) {
                    bVar.mo5283b(this);
                }
                cVar = cVar.f16590b;
            } while (cVar != null);
            this.f4886a = (byte) 1;
            this.f4901p &= -4;
            return true;
        }
        this.f4886a = (byte) 1;
        this.f4901p &= -4;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m9989i() {
        /*
            r4 = this;
            byte r0 = r4.f4886a
            r1 = 0
            r2 = 2
            if (r0 == r2) goto L7
            return r1
        L7:
            tencent.qr.a r0 = r4.f4904s
            int r2 = r0.f18419e
            int r0 = r0.m4474b()
            r3 = 1
            if (r2 <= r0) goto L14
            r0 = r3
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1d
            boolean r0 = r4.m9997a()
            if (r0 != 0) goto L29
        L1d:
            tencent.qr.a r0 = r4.f4904s
            int r2 = r0.f18419e
            int r0 = r0.f18415a
            if (r2 < r0) goto L26
            goto L27
        L26:
            r3 = r1
        L27:
            if (r3 == 0) goto L4e
        L29:
            r0 = 3
            r4.f4886a = r0
            java.lang.System.currentTimeMillis()
            tencent.or.c r0 = r4.f4896k
            boolean r0 = r0.m5279f()
            if (r0 == 0) goto L47
            tencent.or.c r0 = r4.f4896k
            java.util.Objects.requireNonNull(r0)
        L3c:
            tencent.or.b r2 = r0.f16589a
            if (r2 == 0) goto L43
            r2.mo5280e(r4)
        L43:
            tencent.or.c r0 = r0.f16590b
            if (r0 != 0) goto L3c
        L47:
            tencent.or.a r0 = r4.f4897l
            if (r0 == 0) goto L4e
            r0.m5286a(r4)
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: in.srain.cube.views.ptr.PtrFrameLayout.m9989i():boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC0786d dVar = this.f4898m;
        if (dVar != null) {
            dVar.m9988a();
            if (!dVar.f4908b.isFinished()) {
                dVar.f4908b.forceFinished(true);
            }
        }
        Runnable runnable = this.f4906u;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount <= 2) {
            if (childCount == 2) {
                int i = this.f4889d;
                if (i != 0 && this.f4895j == null) {
                    this.f4895j = findViewById(i);
                }
                int i2 = this.f4890e;
                if (i2 != 0 && this.f4888c == null) {
                    this.f4888c = findViewById(i2);
                }
                if (this.f4888c == null || this.f4895j == null) {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    if (childAt instanceof PtrUIHandler) {
                        this.f4895j = childAt;
                        this.f4888c = childAt2;
                    } else if (childAt2 instanceof PtrUIHandler) {
                        this.f4895j = childAt2;
                        this.f4888c = childAt;
                    } else {
                        View view = this.f4888c;
                        if (view == null && this.f4895j == null) {
                            this.f4895j = childAt;
                            this.f4888c = childAt2;
                        } else {
                            View view2 = this.f4895j;
                            if (view2 == null) {
                                if (view == childAt) {
                                    childAt = childAt2;
                                }
                                this.f4895j = childAt;
                            } else {
                                if (view2 == childAt) {
                                    childAt = childAt2;
                                }
                                this.f4888c = childAt;
                            }
                        }
                    }
                }
            } else if (childCount == 1) {
                this.f4888c = getChildAt(0);
            } else {
                TextView textView = new TextView(getContext());
                textView.setClickable(true);
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText("The content view in PtrFrameLayout is empty. Do you forget to specify its id in xml layout file?");
                this.f4888c = textView;
                addView(textView);
            }
            View view3 = this.f4895j;
            if (view3 != null) {
                view3.bringToFront();
            }
            super.onFinishInflate();
            return;
        }
        throw new IllegalStateException("PtrFrameLayout only can host 2 elements");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f4904s.f18419e;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.f4895j;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i6 = marginLayoutParams.leftMargin + paddingLeft;
            int i7 = ((marginLayoutParams.topMargin + paddingTop) + i5) - this.f4900o;
            this.f4895j.layout(i6, i7, this.f4895j.getMeasuredWidth() + i6, this.f4895j.getMeasuredHeight() + i7);
        }
        View view2 = this.f4888c;
        if (view2 != null) {
            if ((this.f4901p & 8) > 0) {
                i5 = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i8 = paddingLeft + marginLayoutParams2.leftMargin;
            int i9 = paddingTop + marginLayoutParams2.topMargin + i5;
            this.f4888c.layout(i8, i9, this.f4888c.getMeasuredWidth() + i8, this.f4888c.getMeasuredHeight() + i9);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View view = this.f4895j;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4895j.getLayoutParams();
            int measuredHeight = this.f4895j.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            this.f4900o = measuredHeight;
            PtrIndicator aVar = this.f4904s;
            aVar.f18421g = measuredHeight;
            aVar.f18415a = (int) (aVar.f18423i * measuredHeight);
        }
        View view2 = this.f4888c;
        if (view2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            view2.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + marginLayoutParams2.topMargin, marginLayoutParams2.height));
        }
    }

    public void setDurationToClose(int i) {
        this.f4891f = i;
    }

    public void setDurationToCloseHeader(int i) {
        this.f4892g = i;
    }

    public void setEnabledNextPtrAtOnce(boolean z) {
        if (z) {
            this.f4901p |= 4;
        } else {
            this.f4901p &= -5;
        }
    }

    public void setHeaderView(View view) {
        View view2 = this.f4895j;
        if (!(view2 == null || view == null || view2 == view)) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new C0785c(-1, -2));
        }
        this.f4895j = view;
        addView(view);
    }

    @Deprecated
    public void setInterceptEventWhileWorking(boolean z) {
    }

    public void setKeepHeaderWhenRefresh(boolean z) {
        this.f4893h = z;
    }

    public void setLoadingMinTime(int i) {
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.f4904s.f18426l = i;
    }

    public void setOffsetToRefresh(int i) {
        PtrIndicator aVar = this.f4904s;
        aVar.f18423i = (aVar.f18421g * 1.0f) / i;
        aVar.f18415a = i;
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.f4901p |= 8;
        } else {
            this.f4901p &= -9;
        }
    }

    public void setPtrHandler(PtrHandler aVar) {
        this.f4897l = aVar;
    }

    public void setPtrIndicator(PtrIndicator aVar) {
        PtrIndicator aVar2 = this.f4904s;
        if (!(aVar2 == null || aVar2 == aVar)) {
            Objects.requireNonNull(aVar);
            aVar.f18419e = aVar2.f18419e;
            aVar.f18420f = aVar2.f18420f;
            aVar.f18421g = aVar2.f18421g;
        }
        this.f4904s = aVar;
    }

    public void setPullToRefresh(boolean z) {
        this.f4894i = z;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        PtrIndicator aVar = this.f4904s;
        aVar.f18423i = f;
        aVar.f18415a = (int) (aVar.f18421g * f);
    }

    public void setRefreshCompleteHook(PtrUIHandlerHook dVar) {
        this.f4903r = dVar;
        dVar.f16591a = new RunnableC0784b();
    }

    public void setResistance(float f) {
        this.f4904s.f18424j = f;
    }

    public PtrFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0785c(getContext(), attributeSet);
    }

    public PtrFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4886a = (byte) 1;
        StringBuilder T = outline.m3646T("ptr-frame-");
        int i2 = f4885v + 1;
        f4885v = i2;
        T.append(i2);
        this.f4887b = T.toString();
        this.f4889d = 0;
        this.f4890e = 0;
        this.f4891f = 200;
        this.f4892g = IjkMediaCodecInfo.RANK_MAX;
        this.f4893h = true;
        this.f4894i = false;
        this.f4896k = new PtrUIHandlerHolder();
        this.f4901p = 0;
        this.f4905t = false;
        this.f4906u = new RunnableC0783a();
        this.f4904s = new PtrIndicator();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4210f.f16597b, 0, 0);
        if (obtainStyledAttributes != null) {
            this.f4889d = obtainStyledAttributes.getResourceId(3, this.f4889d);
            this.f4890e = obtainStyledAttributes.getResourceId(0, this.f4890e);
            PtrIndicator aVar = this.f4904s;
            aVar.f18424j = obtainStyledAttributes.getFloat(7, aVar.f18424j);
            this.f4891f = obtainStyledAttributes.getInt(1, this.f4891f);
            this.f4892g = obtainStyledAttributes.getInt(2, this.f4892g);
            float f = obtainStyledAttributes.getFloat(6, this.f4904s.f18423i);
            PtrIndicator aVar2 = this.f4904s;
            aVar2.f18423i = f;
            aVar2.f18415a = (int) (aVar2.f18421g * f);
            this.f4893h = obtainStyledAttributes.getBoolean(4, this.f4893h);
            this.f4894i = obtainStyledAttributes.getBoolean(5, this.f4894i);
            obtainStyledAttributes.recycle();
        }
        this.f4898m = new RunnableC0786d();
        this.f4899n = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
    }
}
