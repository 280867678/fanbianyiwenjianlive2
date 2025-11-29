package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public static final int f1159a = 1;

    /* renamed from: b */
    public static final int f1160b = 2;

    /* renamed from: c */
    public static final int f1161c = 3;

    /* renamed from: d */
    public static final int f1162d = 4;

    /* renamed from: e */
    public static final int f1163e = 5;

    /* renamed from: f */
    public static final int f1164f = -1;

    /* renamed from: q */
    private static final float f1165q = 0.5f;

    /* renamed from: r */
    private static final float f1166r = 0.1f;

    /* renamed from: A */
    private AbstractC0375a f1167A;

    /* renamed from: B */
    private VelocityTracker f1168B;

    /* renamed from: C */
    private int f1169C;

    /* renamed from: g */
    int f1171g;

    /* renamed from: h */
    int f1172h;

    /* renamed from: i */
    boolean f1173i;

    /* renamed from: k */
    ViewDragHelper f1175k;

    /* renamed from: l */
    int f1176l;

    /* renamed from: m */
    WeakReference<V> f1177m;

    /* renamed from: n */
    WeakReference<View> f1178n;

    /* renamed from: o */
    int f1179o;

    /* renamed from: p */
    boolean f1180p;

    /* renamed from: s */
    private float f1181s;

    /* renamed from: t */
    private int f1182t;

    /* renamed from: u */
    private boolean f1183u;

    /* renamed from: v */
    private int f1184v;

    /* renamed from: w */
    private boolean f1185w;

    /* renamed from: x */
    private boolean f1186x;

    /* renamed from: y */
    private int f1187y;

    /* renamed from: z */
    private boolean f1188z;

    /* renamed from: j */
    int f1174j = 4;

    /* renamed from: D */
    private final ViewDragHelper.Callback f1170D = new ViewDragHelper.Callback() { // from class: android.support.design.widget.BottomSheetBehavior.2
        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            View view2;
            if (BottomSheetBehavior.this.f1174j != 1 && !BottomSheetBehavior.this.f1180p) {
                return (BottomSheetBehavior.this.f1174j != 3 || BottomSheetBehavior.this.f1179o != i || (view2 = BottomSheetBehavior.this.f1178n.get()) == null || !view2.canScrollVertically(-1)) && BottomSheetBehavior.this.f1177m != null && BottomSheetBehavior.this.f1177m.get() == view;
            }
            return false;
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m71534d(i2);
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (i == 1) {
                BottomSheetBehavior.this.m71536c(1);
            }
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            int i;
            int i2;
            int i3 = 3;
            if (f2 < 0.0f) {
                i = BottomSheetBehavior.this.f1171g;
            } else if (!BottomSheetBehavior.this.f1173i || !BottomSheetBehavior.this.m71544a(view, f2)) {
                if (f2 == 0.0f) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f1171g) < Math.abs(top2 - BottomSheetBehavior.this.f1172h)) {
                        i = BottomSheetBehavior.this.f1171g;
                    } else {
                        i2 = BottomSheetBehavior.this.f1172h;
                    }
                } else {
                    i2 = BottomSheetBehavior.this.f1172h;
                }
                i = i2;
                i3 = 4;
            } else {
                i = BottomSheetBehavior.this.f1176l;
                i3 = 5;
            }
            if (BottomSheetBehavior.this.f1175k.settleCapturedViewAt(view.getLeft(), i)) {
                BottomSheetBehavior.this.m71536c(2);
                ViewCompat.postOnAnimation(view, new RunnableC0376b(view, i3));
                return;
            }
            BottomSheetBehavior.this.m71536c(i3);
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            return MathUtils.clamp(i, BottomSheetBehavior.this.f1171g, BottomSheetBehavior.this.f1173i ? BottomSheetBehavior.this.f1176l : BottomSheetBehavior.this.f1172h);
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            int i;
            int i2;
            if (BottomSheetBehavior.this.f1173i) {
                i = BottomSheetBehavior.this.f1176l;
                i2 = BottomSheetBehavior.this.f1171g;
            } else {
                i = BottomSheetBehavior.this.f1172h;
                i2 = BottomSheetBehavior.this.f1171g;
            }
            return i - i2;
        }
    };

    /* renamed from: android.support.design.widget.BottomSheetBehavior$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0375a {
        /* renamed from: a */
        public abstract void mo71524a(@AbstractC0208af View view, float f);

        /* renamed from: a */
        public abstract void mo71523a(@AbstractC0208af View view, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.BottomSheetBehavior$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC0377c {
    }

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.BottomSheetBehavior_Layout);
        TypedValue peekValue = obtainStyledAttributes.peekValue(C0318R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (peekValue == null || peekValue.data != -1) {
            m71547a(obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            m71547a(peekValue.data);
        }
        m71542a(obtainStyledAttributes.getBoolean(C0318R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        m71538b(obtainStyledAttributes.getBoolean(C0318R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        obtainStyledAttributes.recycle();
        this.f1181s = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public Parcelable mo71452b(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.mo71452b(coordinatorLayout, v), this.f1174j);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo71459a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo71459a(coordinatorLayout, (CoordinatorLayout) v, savedState.getSuperState());
        if (savedState.f1193a == 1 || savedState.f1193a == 2) {
            this.f1174j = 4;
        } else {
            this.f1174j = savedState.f1193a;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo35614a(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top2 = v.getTop();
        coordinatorLayout.m71495a(v, i);
        this.f1176l = coordinatorLayout.getHeight();
        if (this.f1183u) {
            if (this.f1184v == 0) {
                this.f1184v = coordinatorLayout.getResources().getDimensionPixelSize(C0318R.dimen.design_bottom_sheet_peek_height_min);
            }
            i2 = Math.max(this.f1184v, this.f1176l - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            i2 = this.f1182t;
        }
        this.f1171g = Math.max(0, this.f1176l - v.getHeight());
        this.f1172h = Math.max(this.f1176l - i2, this.f1171g);
        int i3 = this.f1174j;
        if (i3 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.f1171g);
        } else if (!this.f1173i || i3 != 5) {
            int i4 = this.f1174j;
            if (i4 == 4) {
                ViewCompat.offsetTopAndBottom(v, this.f1172h);
            } else if (i4 == 1 || i4 == 2) {
                ViewCompat.offsetTopAndBottom(v, top2 - v.getTop());
            }
        } else {
            ViewCompat.offsetTopAndBottom(v, this.f1176l);
        }
        if (this.f1175k == null) {
            this.f1175k = ViewDragHelper.create(coordinatorLayout, this.f1170D);
        }
        this.f1177m = new WeakReference<>(v);
        this.f1178n = new WeakReference<>(m71545a(v));
        return true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo71342a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            this.f1186x = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m71532g();
        }
        if (this.f1168B == null) {
            this.f1168B = VelocityTracker.obtain();
        }
        this.f1168B.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f1169C = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.f1178n;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null && coordinatorLayout.m71494a(view, x, this.f1169C)) {
                this.f1179o = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.f1180p = true;
            }
            this.f1186x = this.f1179o == -1 && !coordinatorLayout.m71494a(v, x, this.f1169C);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1180p = false;
            this.f1179o = -1;
            if (this.f1186x) {
                this.f1186x = false;
                return false;
            }
        }
        if (!this.f1186x && this.f1175k.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        View view2 = this.f1178n.get();
        return actionMasked == 2 && view2 != null && !this.f1186x && this.f1174j != 1 && !coordinatorLayout.m71494a(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) && Math.abs(((float) this.f1169C) - motionEvent.getY()) > ((float) this.f1175k.getTouchSlop());
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo42040b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1174j == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f1175k;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            m71532g();
        }
        if (this.f1168B == null) {
            this.f1168B = VelocityTracker.obtain();
        }
        this.f1168B.addMovement(motionEvent);
        if (actionMasked == 2 && !this.f1186x && Math.abs(this.f1169C - motionEvent.getY()) > this.f1175k.getTouchSlop()) {
            this.f1175k.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f1186x;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo71454a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.f1187y = 0;
        this.f1188z = false;
        return (i & 2) != 0;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo71455a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        if (view == this.f1178n.get()) {
            int top2 = v.getTop();
            int i3 = top2 - i2;
            if (i2 > 0) {
                int i4 = this.f1171g;
                if (i3 < i4) {
                    iArr[1] = top2 - i4;
                    ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                    m71536c(3);
                } else {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    m71536c(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i5 = this.f1172h;
                if (i3 <= i5 || this.f1173i) {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    m71536c(1);
                } else {
                    iArr[1] = top2 - i5;
                    ViewCompat.offsetTopAndBottom(v, -iArr[1]);
                    m71536c(4);
                }
            }
            m71534d(v.getTop());
            this.f1187y = i2;
            this.f1188z = true;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: c */
    public void mo71448c(CoordinatorLayout coordinatorLayout, V v, View view) {
        int i;
        int i2 = 3;
        if (v.getTop() == this.f1171g) {
            m71536c(3);
            return;
        }
        WeakReference<View> weakReference = this.f1178n;
        if (weakReference != null && view == weakReference.get() && this.f1188z) {
            if (this.f1187y > 0) {
                i = this.f1171g;
            } else if (!this.f1173i || !m71544a(v, m71531h())) {
                if (this.f1187y == 0) {
                    int top2 = v.getTop();
                    if (Math.abs(top2 - this.f1171g) < Math.abs(top2 - this.f1172h)) {
                        i = this.f1171g;
                    } else {
                        i = this.f1172h;
                    }
                } else {
                    i = this.f1172h;
                }
                i2 = 4;
            } else {
                i = this.f1176l;
                i2 = 5;
            }
            if (this.f1175k.smoothSlideViewTo(v, v.getLeft(), i)) {
                m71536c(2);
                ViewCompat.postOnAnimation(v, new RunnableC0376b(v, i2));
            } else {
                m71536c(i2);
            }
            this.f1188z = false;
        }
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo35613a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        return view == this.f1178n.get() && (this.f1174j != 3 || super.mo35613a(coordinatorLayout, (CoordinatorLayout) v, view, f, f2));
    }

    /* renamed from: a */
    public final void m71547a(int i) {
        WeakReference<V> weakReference;
        V v;
        boolean z = true;
        if (i == -1) {
            if (!this.f1183u) {
                this.f1183u = true;
            }
            z = false;
        } else {
            if (this.f1183u || this.f1182t != i) {
                this.f1183u = false;
                this.f1182t = Math.max(0, i);
                this.f1172h = this.f1176l - i;
            }
            z = false;
        }
        if (z && this.f1174j == 4 && (weakReference = this.f1177m) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    /* renamed from: a */
    public final int m71548a() {
        if (this.f1183u) {
            return -1;
        }
        return this.f1182t;
    }

    /* renamed from: a */
    public void m71542a(boolean z) {
        this.f1173i = z;
    }

    /* renamed from: b */
    public boolean m71541b() {
        return this.f1173i;
    }

    /* renamed from: b */
    public void m71538b(boolean z) {
        this.f1185w = z;
    }

    /* renamed from: c */
    public boolean m71537c() {
        return this.f1185w;
    }

    /* renamed from: a */
    public void m71546a(AbstractC0375a aVar) {
        this.f1167A = aVar;
    }

    /* renamed from: b */
    public final void m71540b(final int i) {
        if (i != this.f1174j) {
            WeakReference<V> weakReference = this.f1177m;
            if (weakReference != null) {
                final V v = weakReference.get();
                if (v != null) {
                    ViewParent parent = v.getParent();
                    if (parent == null || !parent.isLayoutRequested() || !ViewCompat.isAttachedToWindow(v)) {
                        m71543a((View) v, i);
                    } else {
                        v.post(new Runnable() { // from class: android.support.design.widget.BottomSheetBehavior.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BottomSheetBehavior.this.m71543a(v, i);
                            }
                        });
                    }
                }
            } else if (i == 4 || i == 3 || (this.f1173i && i == 5)) {
                this.f1174j = i;
            }
        }
    }

    /* renamed from: d */
    public final int m71535d() {
        return this.f1174j;
    }

    /* renamed from: c */
    void m71536c(int i) {
        AbstractC0375a aVar;
        if (this.f1174j != i) {
            this.f1174j = i;
            V v = this.f1177m.get();
            if (v != null && (aVar = this.f1167A) != null) {
                aVar.mo71523a((View) v, i);
            }
        }
    }

    /* renamed from: g */
    private void m71532g() {
        this.f1179o = -1;
        VelocityTracker velocityTracker = this.f1168B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1168B = null;
        }
    }

    /* renamed from: a */
    boolean m71544a(View view, float f) {
        if (this.f1185w) {
            return true;
        }
        return view.getTop() >= this.f1172h && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f1172h)) / ((float) this.f1182t) > 0.5f;
    }

    @AbstractC0225au
    /* renamed from: a */
    View m71545a(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View a = m71545a(viewGroup.getChildAt(i));
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: h */
    private float m71531h() {
        this.f1168B.computeCurrentVelocity(1000, this.f1181s);
        return this.f1168B.getYVelocity(this.f1179o);
    }

    /* renamed from: a */
    void m71543a(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.f1172h;
        } else if (i == 3) {
            i2 = this.f1171g;
        } else if (!this.f1173i || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f1176l;
        }
        if (this.f1175k.smoothSlideViewTo(view, view.getLeft(), i2)) {
            m71536c(2);
            ViewCompat.postOnAnimation(view, new RunnableC0376b(view, i));
            return;
        }
        m71536c(i);
    }

    /* renamed from: d */
    void m71534d(int i) {
        AbstractC0375a aVar;
        V v = this.f1177m.get();
        if (v != null && (aVar = this.f1167A) != null) {
            int i2 = this.f1172h;
            if (i > i2) {
                aVar.mo71524a(v, (i2 - i) / (this.f1176l - i2));
            } else {
                aVar.mo71524a(v, (i2 - i) / (i2 - this.f1171g));
            }
        }
    }

    @AbstractC0225au
    /* renamed from: e */
    int m71533e() {
        return this.f1184v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.BottomSheetBehavior$b */
    /* loaded from: classes3.dex */
    public class RunnableC0376b implements Runnable {

        /* renamed from: b */
        private final View f1195b;

        /* renamed from: c */
        private final int f1196c;

        RunnableC0376b(View view, int i) {
            this.f1195b = view;
            this.f1196c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BottomSheetBehavior.this.f1175k == null || !BottomSheetBehavior.this.f1175k.continueSettling(true)) {
                BottomSheetBehavior.this.m71536c(this.f1196c);
            } else {
                ViewCompat.postOnAnimation(this.f1195b, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.BottomSheetBehavior.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        final int f1193a;

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1193a = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.f1193a = i;
        }

        @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1193a);
        }
    }

    /* renamed from: b */
    public static <V extends View> BottomSheetBehavior<V> m71539b(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0393e) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) layoutParams).m71427b();
            if (b instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) b;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
