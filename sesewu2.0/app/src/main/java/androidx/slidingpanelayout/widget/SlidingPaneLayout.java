package androidx.slidingpanelayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p613t0.AbsSavedState;
import tencent.p644u0.C5549e;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: a */
    public int f1126a;

    /* renamed from: b */
    public int f1127b;

    /* renamed from: c */
    public Drawable f1128c;

    /* renamed from: d */
    public Drawable f1129d;

    /* renamed from: e */
    public final int f1130e;

    /* renamed from: f */
    public boolean f1131f;

    /* renamed from: g */
    public View f1132g;

    /* renamed from: h */
    public float f1133h;

    /* renamed from: i */
    public float f1134i;

    /* renamed from: j */
    public int f1135j;

    /* renamed from: k */
    public boolean f1136k;

    /* renamed from: l */
    public int f1137l;

    /* renamed from: m */
    public float f1138m;

    /* renamed from: n */
    public float f1139n;

    /* renamed from: o */
    public AbstractC0205e f1140o;

    /* renamed from: p */
    public final C5549e f1141p;

    /* renamed from: q */
    public boolean f1142q;

    /* renamed from: r */
    public boolean f1143r;

    /* renamed from: s */
    public final Rect f1144s;

    /* renamed from: t */
    public final ArrayList<RunnableC0202b> f1145t;

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    /* loaded from: classes.dex */
    public class C0201a extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final Rect f1146d = new Rect();

        public C0201a() {
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: c */
        public void mo3216c(View view, AccessibilityEvent accessibilityEvent) {
            this.f15228a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(bVar.f16854a);
            this.f15228a.onInitializeAccessibilityNodeInfo(view, obtain);
            Rect rect = this.f1146d;
            obtain.getBoundsInParent(rect);
            bVar.f16854a.setBoundsInParent(rect);
            obtain.getBoundsInScreen(rect);
            bVar.f16854a.setBoundsInScreen(rect);
            bVar.f16854a.setVisibleToUser(obtain.isVisibleToUser());
            bVar.f16854a.setPackageName(obtain.getPackageName());
            bVar.f16854a.setClassName(obtain.getClassName());
            bVar.f16854a.setContentDescription(obtain.getContentDescription());
            bVar.f16854a.setEnabled(obtain.isEnabled());
            bVar.f16854a.setClickable(obtain.isClickable());
            bVar.f16854a.setFocusable(obtain.isFocusable());
            bVar.f16854a.setFocused(obtain.isFocused());
            bVar.f16854a.setAccessibilityFocused(obtain.isAccessibilityFocused());
            bVar.f16854a.setSelected(obtain.isSelected());
            bVar.f16854a.setLongClickable(obtain.isLongClickable());
            bVar.f16854a.addAction(obtain.getActions());
            bVar.f16854a.setMovementGranularities(obtain.getMovementGranularities());
            obtain.recycle();
            bVar.f16854a.setClassName(SlidingPaneLayout.class.getName());
            bVar.f16856c = -1;
            bVar.f16854a.setSource(view);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            ViewParent parentForAccessibility = view.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                bVar.m5039u((View) parentForAccessibility);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!SlidingPaneLayout.this.m12144c(childAt) && childAt.getVisibility() == 0) {
                    childAt.setImportantForAccessibility(1);
                    bVar.f16854a.addChild(childAt);
                }
            }
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: f */
        public boolean mo6605f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!SlidingPaneLayout.this.m12144c(view)) {
                return this.f15228a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0202b implements Runnable {

        /* renamed from: a */
        public final View f1147a;

        public RunnableC0202b(View view) {
            this.f1147a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1147a.getParent() == SlidingPaneLayout.this) {
                this.f1147a.setLayerType(0, null);
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                View view = this.f1147a;
                Objects.requireNonNull(slidingPaneLayout);
                Paint paint = ((C0204d) view.getLayoutParams()).f1152d;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.setLayerPaint(paint);
            }
            SlidingPaneLayout.this.f1145t.remove(this);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    /* loaded from: classes.dex */
    public class C0203c extends C5549e.AbstractC5552c {
        public C0203c() {
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: a */
        public int mo3167a(View view, int i, int i2) {
            C0204d dVar = (C0204d) SlidingPaneLayout.this.f1132g.getLayoutParams();
            if (SlidingPaneLayout.this.m12143d()) {
                int width = SlidingPaneLayout.this.getWidth() - (SlidingPaneLayout.this.f1132g.getWidth() + (SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f1135j);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f1135j + paddingLeft);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: b */
        public int mo3166b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: c */
        public int mo3165c(View view) {
            return SlidingPaneLayout.this.f1135j;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: e */
        public void mo3163e(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.f1141p.m3191c(slidingPaneLayout.f1132g, i2);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: h */
        public void mo3160h(View view, int i) {
            SlidingPaneLayout.this.m12140g();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: i */
        public void mo3159i(int i) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f1141p.f20956a != 0) {
                return;
            }
            if (slidingPaneLayout.f1133h == 0.0f) {
                slidingPaneLayout.m12138i(slidingPaneLayout.f1132g);
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                View view = slidingPaneLayout2.f1132g;
                AbstractC0205e eVar = slidingPaneLayout2.f1140o;
                if (eVar != null) {
                    eVar.m12135c(view);
                }
                slidingPaneLayout2.sendAccessibilityEvent(32);
                SlidingPaneLayout.this.f1142q = false;
                return;
            }
            View view2 = slidingPaneLayout.f1132g;
            AbstractC0205e eVar2 = slidingPaneLayout.f1140o;
            if (eVar2 != null) {
                eVar2.m12136b(view2);
            }
            slidingPaneLayout.sendAccessibilityEvent(32);
            SlidingPaneLayout.this.f1142q = true;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: j */
        public void mo3158j(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f1132g == null) {
                slidingPaneLayout.f1133h = 0.0f;
            } else {
                boolean d = slidingPaneLayout.m12143d();
                C0204d dVar = (C0204d) slidingPaneLayout.f1132g.getLayoutParams();
                int width = slidingPaneLayout.f1132g.getWidth();
                if (d) {
                    i = (slidingPaneLayout.getWidth() - i) - width;
                }
                float paddingRight = (i - ((d ? slidingPaneLayout.getPaddingRight() : slidingPaneLayout.getPaddingLeft()) + (d ? ((ViewGroup.MarginLayoutParams) dVar).rightMargin : ((ViewGroup.MarginLayoutParams) dVar).leftMargin))) / slidingPaneLayout.f1135j;
                slidingPaneLayout.f1133h = paddingRight;
                if (slidingPaneLayout.f1137l != 0) {
                    slidingPaneLayout.m12141f(paddingRight);
                }
                if (dVar.f1151c) {
                    slidingPaneLayout.m12145b(slidingPaneLayout.f1132g, slidingPaneLayout.f1133h, slidingPaneLayout.f1126a);
                }
                View view2 = slidingPaneLayout.f1132g;
                AbstractC0205e eVar = slidingPaneLayout.f1140o;
                if (eVar != null) {
                    eVar.m12137a(view2, slidingPaneLayout.f1133h);
                }
            }
            SlidingPaneLayout.this.invalidate();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: k */
        public void mo3157k(View view, float f, float f2) {
            int i;
            C0204d dVar = (C0204d) view.getLayoutParams();
            if (SlidingPaneLayout.this.m12143d()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f1133h > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f1135j;
                }
                i = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f1132g.getWidth();
            } else {
                i = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && SlidingPaneLayout.this.f1133h > 0.5f)) {
                    i += SlidingPaneLayout.this.f1135j;
                }
            }
            SlidingPaneLayout.this.f1141p.m3170x(i, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: l */
        public boolean mo3156l(View view, int i) {
            if (SlidingPaneLayout.this.f1136k) {
                return false;
            }
            return ((C0204d) view.getLayoutParams()).f1150b;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC0205e {
        /* renamed from: a */
        void m12137a(View view, float f);

        /* renamed from: b */
        void m12136b(View view);

        /* renamed from: c */
        void m12135c(View view);
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f */
    /* loaded from: classes.dex */
    public static class C0206f extends AbsSavedState {
        public static final Parcelable.Creator<C0206f> CREATOR = new C0207a();

        /* renamed from: c */
        public boolean f1153c;

        /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f$a */
        /* loaded from: classes.dex */
        public static class C0207a implements Parcelable.ClassLoaderCreator<C0206f> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0206f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0206f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0206f[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0206f(parcel, null);
            }
        }

        public C0206f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f1153c ? 1 : 0);
        }

        public C0206f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, null);
            this.f1153c = parcel.readInt() != 0;
        }
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final boolean m12146a(int i) {
        if (!this.f1143r && !m12139h(0.0f)) {
            return false;
        }
        this.f1142q = false;
        return true;
    }

    /* renamed from: b */
    public final void m12145b(View view, float f, int i) {
        C0204d dVar = (C0204d) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & 16777215);
            if (dVar.f1152d == null) {
                dVar.f1152d = new Paint();
            }
            dVar.f1152d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, dVar.f1152d);
            }
            Paint paint = ((C0204d) view.getLayoutParams()).f1152d;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.setLayerPaint(paint);
        } else if (view.getLayerType() != 0) {
            Paint paint2 = dVar.f1152d;
            if (paint2 != null) {
                paint2.setColorFilter(null);
            }
            RunnableC0202b bVar = new RunnableC0202b(view);
            this.f1145t.add(bVar);
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            postOnAnimation(bVar);
        }
    }

    /* renamed from: c */
    public boolean m12144c(View view) {
        if (view == null) {
            return false;
        }
        return this.f1131f && ((C0204d) view.getLayoutParams()).f1151c && this.f1133h > 0.0f;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0204d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f1141p.m3184j(true)) {
            return;
        }
        if (!this.f1131f) {
            this.f1141p.m3193a();
            return;
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        postInvalidateOnAnimation();
    }

    /* renamed from: d */
    public boolean m12143d() {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int i2;
        super.draw(canvas);
        if (m12143d()) {
            drawable = this.f1129d;
        } else {
            drawable = this.f1128c;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (m12143d()) {
                i2 = childAt.getRight();
                i = intrinsicWidth + i2;
            } else {
                int left = childAt.getLeft();
                i2 = left - intrinsicWidth;
                i = left;
            }
            drawable.setBounds(i2, top, i, bottom);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        C0204d dVar = (C0204d) view.getLayoutParams();
        int save = canvas.save();
        if (this.f1131f && !dVar.f1150b && this.f1132g != null) {
            canvas.getClipBounds(this.f1144s);
            if (m12143d()) {
                Rect rect = this.f1144s;
                rect.left = Math.max(rect.left, this.f1132g.getRight());
            } else {
                Rect rect2 = this.f1144s;
                rect2.right = Math.min(rect2.right, this.f1132g.getLeft());
            }
            canvas.clipRect(this.f1144s);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    public final boolean m12142e(int i) {
        if (!this.f1143r && !m12139h(1.0f)) {
            return false;
        }
        this.f1142q = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12141f(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.m12143d()
            android.view.View r1 = r9.f1132g
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$d r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.C0204d) r1
            boolean r2 = r1.f1151c
            r3 = 0
            if (r2 == 0) goto L1c
            if (r0 == 0) goto L16
            int r1 = r1.rightMargin
            goto L18
        L16:
            int r1 = r1.leftMargin
        L18:
            if (r1 > 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = r3
        L1d:
            int r2 = r9.getChildCount()
        L21:
            if (r3 >= r2) goto L57
            android.view.View r4 = r9.getChildAt(r3)
            android.view.View r5 = r9.f1132g
            if (r4 != r5) goto L2c
            goto L54
        L2c:
            float r5 = r9.f1134i
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.f1137l
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.f1134i = r10
            float r8 = r6 - r10
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            int r5 = r5 - r7
            if (r0 == 0) goto L42
            int r5 = -r5
        L42:
            r4.offsetLeftAndRight(r5)
            if (r1 == 0) goto L54
            float r5 = r9.f1134i
            if (r0 == 0) goto L4d
            float r5 = r5 - r6
            goto L4f
        L4d:
            float r5 = r6 - r5
        L4f:
            int r6 = r9.f1127b
            r9.m12145b(r4, r5, r6)
        L54:
            int r3 = r3 + 1
            goto L21
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.m12141f(float):void");
    }

    /* renamed from: g */
    public void m12140g() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0204d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0204d((ViewGroup.MarginLayoutParams) layoutParams) : new C0204d(layoutParams);
    }

    public int getCoveredFadeColor() {
        return this.f1127b;
    }

    public int getParallaxDistance() {
        return this.f1137l;
    }

    public int getSliderFadeColor() {
        return this.f1126a;
    }

    /* renamed from: h */
    public boolean m12139h(float f) {
        int i;
        if (!this.f1131f) {
            return false;
        }
        boolean d = m12143d();
        C0204d dVar = (C0204d) this.f1132g.getLayoutParams();
        if (d) {
            int paddingRight = getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
            int width = this.f1132g.getWidth();
            i = (int) (getWidth() - (((f * this.f1135j) + paddingRight) + width));
        } else {
            i = (int) ((f * this.f1135j) + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin);
        }
        C5549e eVar = this.f1141p;
        View view = this.f1132g;
        if (!eVar.m3168z(view, i, view.getTop())) {
            return false;
        }
        m12140g();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        postInvalidateOnAnimation();
        return true;
    }

    /* renamed from: i */
    public void m12138i(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        boolean z;
        View view2 = view;
        boolean d = m12143d();
        int width = d ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = d ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view.isOpaque()) {
            i4 = 0;
            i3 = 0;
            i2 = 0;
            i = 0;
        } else {
            i4 = view.getLeft();
            i3 = view.getRight();
            i2 = view.getTop();
            i = view.getBottom();
        }
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount && (childAt = getChildAt(i5)) != view2) {
            if (childAt.getVisibility() == 8) {
                z = d;
            } else {
                z = d;
                childAt.setVisibility((Math.max(d ? paddingLeft : width, childAt.getLeft()) < i4 || Math.max(paddingTop, childAt.getTop()) < i2 || Math.min(d ? width : paddingLeft, childAt.getRight()) > i3 || Math.min(height, childAt.getBottom()) > i) ? 0 : 4);
            }
            i5++;
            view2 = view;
            d = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1143r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1143r = true;
        int size = this.f1145t.size();
        for (int i = 0; i < size; i++) {
            this.f1145t.get(i).run();
        }
        this.f1145t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f1131f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f1142q = !this.f1141p.m3177q(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f1131f || (this.f1136k && actionMasked != 0)) {
            this.f1141p.m3192b();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f1141p.m3192b();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f1136k = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f1138m = x;
                this.f1139n = y;
                if (this.f1141p.m3177q(this.f1132g, (int) x, (int) y) && m12144c(this.f1132g)) {
                    z = true;
                    return this.f1141p.m3169y(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f1138m);
                float abs2 = Math.abs(y2 - this.f1139n);
                C5549e eVar = this.f1141p;
                if (abs > eVar.f20957b && abs2 > abs) {
                    eVar.m3192b();
                    this.f1136k = true;
                    return false;
                }
            }
            z = false;
            if (this.f1141p.m3169y(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean d = m12143d();
        if (d) {
            this.f1141p.f20971p = 2;
        } else {
            this.f1141p.f20971p = 1;
        }
        int i10 = i3 - i;
        int paddingRight = d ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = d ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f1143r) {
            this.f1133h = (!this.f1131f || !this.f1142q) ? 0.0f : 1.0f;
        }
        int i11 = paddingRight;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0204d dVar = (C0204d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (dVar.f1150b) {
                    int i13 = i10 - paddingLeft;
                    int min = (Math.min(paddingRight, i13 - this.f1130e) - i11) - (((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    this.f1135j = min;
                    int i14 = d ? ((ViewGroup.MarginLayoutParams) dVar).rightMargin : ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                    dVar.f1151c = (measuredWidth / 2) + ((i11 + i14) + min) > i13;
                    int i15 = (int) (min * this.f1133h);
                    i6 = i14 + i15 + i11;
                    this.f1133h = i15 / min;
                    i5 = 0;
                } else if (!this.f1131f || (i9 = this.f1137l) == 0) {
                    i6 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f1133h) * i9);
                    i6 = paddingRight;
                }
                if (d) {
                    i7 = (i10 - i6) + i5;
                    i8 = i7 - measuredWidth;
                } else {
                    i8 = i6 - i5;
                    i7 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i7, childAt.getMeasuredHeight() + paddingTop);
                paddingRight = childAt.getWidth() + paddingRight;
                i11 = i6;
            }
        }
        if (this.f1143r) {
            if (this.f1131f) {
                if (this.f1137l != 0) {
                    m12141f(this.f1133h);
                }
                if (((C0204d) this.f1132g.getLayoutParams()).f1151c) {
                    m12145b(this.f1132g, this.f1133h, this.f1126a);
                }
            } else {
                for (int i16 = 0; i16 < childCount; i16++) {
                    m12145b(getChildAt(i16), 0.0f, this.f1126a);
                }
            }
            m12138i(this.f1132g);
        }
        this.f1143r = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r21, int r22) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0206f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0206f fVar = (C0206f) parcelable;
        super.onRestoreInstanceState(fVar.f20428a);
        if (fVar.f1153c) {
            m12142e(0);
        } else {
            m12146a(0);
        }
        this.f1142q = fVar.f1153c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z;
        C0206f fVar = new C0206f(super.onSaveInstanceState());
        boolean z2 = this.f1131f;
        if (z2) {
            z = !z2 || this.f1133h == 1.0f;
        } else {
            z = this.f1142q;
        }
        fVar.f1153c = z;
        return fVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f1143r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f1131f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f1141p.m3176r(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f1138m = x;
            this.f1139n = y;
        } else if (actionMasked == 1 && m12144c(this.f1132g)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.f1138m;
            float f2 = y2 - this.f1139n;
            C5549e eVar = this.f1141p;
            int i = eVar.f20957b;
            if ((f2 * f2) + (f * f) < i * i && eVar.m3177q(this.f1132g, (int) x2, (int) y2)) {
                m12146a(0);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f1131f) {
            this.f1142q = view == this.f1132g;
        }
    }

    public void setCoveredFadeColor(int i) {
        this.f1127b = i;
    }

    public void setPanelSlideListener(AbstractC0205e eVar) {
        this.f1140o = eVar;
    }

    public void setParallaxDistance(int i) {
        this.f1137l = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f1128c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f1129d = drawable;
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setShadowDrawableLeft(context.getDrawable(i));
    }

    public void setShadowResourceRight(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setShadowDrawableRight(context.getDrawable(i));
    }

    public void setSliderFadeColor(int i) {
        this.f1126a = i;
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    /* loaded from: classes.dex */
    public static class C0204d extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        public static final int[] f1148e = {16843137};

        /* renamed from: a */
        public float f1149a;

        /* renamed from: b */
        public boolean f1150b;

        /* renamed from: c */
        public boolean f1151c;

        /* renamed from: d */
        public Paint f1152d;

        public C0204d() {
            super(-1, -1);
            this.f1149a = 0.0f;
        }

        public C0204d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1149a = 0.0f;
        }

        public C0204d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1149a = 0.0f;
        }

        public C0204d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1149a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1148e);
            this.f1149a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0204d(getContext(), attributeSet);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1126a = -858993460;
        this.f1143r = true;
        this.f1144s = new Rect();
        this.f1145t = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f1130e = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.m6522q(this, new C0201a());
        setImportantForAccessibility(1);
        C5549e k = C5549e.m3183k(this, 0.5f, new C0203c());
        this.f1141p = k;
        k.f20969n = f * 400.0f;
    }
}
