package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public static final int f22361a = C3162R.C3169style.Widget_Design_BottomSheet_Modal;

    /* renamed from: A */
    public int f22362A;

    /* renamed from: B */
    public float f22363B;

    /* renamed from: C */
    public int f22364C;

    /* renamed from: D */
    public float f22365D;

    /* renamed from: E */
    public boolean f22366E;

    /* renamed from: F */
    public boolean f22367F;

    /* renamed from: G */
    public boolean f22368G;

    /* renamed from: H */
    public int f22369H;
    @Nullable

    /* renamed from: I */
    public ViewDragHelper f22370I;

    /* renamed from: J */
    public boolean f22371J;

    /* renamed from: K */
    public int f22372K;

    /* renamed from: L */
    public boolean f22373L;

    /* renamed from: M */
    public int f22374M;

    /* renamed from: N */
    public int f22375N;

    /* renamed from: O */
    public int f22376O;
    @Nullable

    /* renamed from: P */
    public WeakReference<V> f22377P;
    @Nullable

    /* renamed from: Q */
    public WeakReference<View> f22378Q;
    @NonNull

    /* renamed from: R */
    public final ArrayList<BottomSheetCallback> f22379R;
    @Nullable

    /* renamed from: S */
    public VelocityTracker f22380S;

    /* renamed from: T */
    public int f22381T;

    /* renamed from: U */
    public int f22382U;

    /* renamed from: V */
    public boolean f22383V;
    @Nullable

    /* renamed from: W */
    public Map<View, Integer> f22384W;

    /* renamed from: X */
    public int f22385X;

    /* renamed from: Y */
    public final ViewDragHelper.Callback f22386Y;

    /* renamed from: b */
    public int f22387b;

    /* renamed from: c */
    public boolean f22388c;

    /* renamed from: d */
    public boolean f22389d;

    /* renamed from: e */
    public float f22390e;

    /* renamed from: f */
    public int f22391f;

    /* renamed from: g */
    public boolean f22392g;

    /* renamed from: h */
    public int f22393h;

    /* renamed from: i */
    public int f22394i;

    /* renamed from: j */
    public boolean f22395j;

    /* renamed from: k */
    public MaterialShapeDrawable f22396k;

    /* renamed from: l */
    public int f22397l;

    /* renamed from: m */
    public int f22398m;

    /* renamed from: n */
    public boolean f22399n;

    /* renamed from: o */
    public boolean f22400o;

    /* renamed from: p */
    public boolean f22401p;

    /* renamed from: q */
    public boolean f22402q;

    /* renamed from: r */
    public boolean f22403r;

    /* renamed from: s */
    public int f22404s;

    /* renamed from: t */
    public int f22405t;

    /* renamed from: u */
    public ShapeAppearanceModel f22406u;

    /* renamed from: v */
    public boolean f22407v;

    /* renamed from: w */
    public BottomSheetBehavior<V>.SettleRunnable f22408w;
    @Nullable

    /* renamed from: x */
    public ValueAnimator f22409x;

    /* renamed from: y */
    public int f22410y;

    /* renamed from: z */
    public int f22411z;

    /* loaded from: classes.dex */
    public static abstract class BottomSheetCallback {
        /* renamed from: a */
        public abstract void mo21422a(@NonNull View view, float f);

        /* renamed from: a */
        public abstract void mo21421a(@NonNull View view, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SaveFlags {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class SettleRunnable implements Runnable {

        /* renamed from: a */
        public final View f22423a;

        /* renamed from: b */
        public boolean f22424b;

        /* renamed from: c */
        public int f22425c;

        public SettleRunnable(View view, int i) {
            this.f22423a = view;
            this.f22425c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper viewDragHelper = BottomSheetBehavior.this.f22370I;
            if (viewDragHelper == null || !viewDragHelper.m39077a(true)) {
                BottomSheetBehavior.this.m21461h(this.f22425c);
            } else {
                ViewCompat.m39631a(this.f22423a, this);
            }
            this.f22424b = false;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    public BottomSheetBehavior() {
        this.f22387b = 0;
        this.f22388c = true;
        this.f22389d = false;
        this.f22397l = -1;
        this.f22408w = null;
        this.f22363B = 0.5f;
        this.f22365D = -1.0f;
        this.f22368G = true;
        this.f22369H = 4;
        this.f22379R = new ArrayList<>();
        this.f22385X = -1;
        this.f22386Y = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public void mo21449a(@NonNull View view, int i, int i2, int i3, int i4) {
                BottomSheetBehavior.this.m21492b(i2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public boolean mo21447b(@NonNull View view, int i) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i2 = bottomSheetBehavior.f22369H;
                if (i2 == 1 || bottomSheetBehavior.f22383V) {
                    return false;
                }
                if (i2 == 3 && bottomSheetBehavior.f22381T == i) {
                    WeakReference<View> weakReference = bottomSheetBehavior.f22378Q;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = BottomSheetBehavior.this.f22377P;
                return weakReference2 != null && weakReference2.get() == view;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: c */
            public void mo21445c(int i) {
                if (i == 1 && BottomSheetBehavior.this.f22368G) {
                    BottomSheetBehavior.this.m21461h(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public void mo21451a(@NonNull View view, float f, float f2) {
                int i;
                int i2 = 4;
                if (f2 < 0.0f) {
                    if (BottomSheetBehavior.this.f22388c) {
                        i = BottomSheetBehavior.this.f22411z;
                    } else {
                        int top = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                        int i3 = bottomSheetBehavior.f22362A;
                        if (top > i3) {
                            i = i3;
                            i2 = 6;
                        } else {
                            i = bottomSheetBehavior.m21470f();
                        }
                    }
                    i2 = 3;
                } else {
                    BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior2.f22366E || !bottomSheetBehavior2.m21509a(view, f2)) {
                        if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                            int top2 = view.getTop();
                            if (!BottomSheetBehavior.this.f22388c) {
                                BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                                int i4 = bottomSheetBehavior3.f22362A;
                                if (top2 < i4) {
                                    if (top2 < Math.abs(top2 - bottomSheetBehavior3.f22364C)) {
                                        i = BottomSheetBehavior.this.m21470f();
                                        i2 = 3;
                                    } else {
                                        i = BottomSheetBehavior.this.f22362A;
                                    }
                                } else if (Math.abs(top2 - i4) < Math.abs(top2 - BottomSheetBehavior.this.f22364C)) {
                                    i = BottomSheetBehavior.this.f22362A;
                                } else {
                                    i = BottomSheetBehavior.this.f22364C;
                                }
                                i2 = 6;
                            } else if (Math.abs(top2 - BottomSheetBehavior.this.f22411z) < Math.abs(top2 - BottomSheetBehavior.this.f22364C)) {
                                i = BottomSheetBehavior.this.f22411z;
                                i2 = 3;
                            } else {
                                i = BottomSheetBehavior.this.f22364C;
                            }
                        } else if (BottomSheetBehavior.this.f22388c) {
                            i = BottomSheetBehavior.this.f22364C;
                        } else {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - BottomSheetBehavior.this.f22362A) < Math.abs(top3 - BottomSheetBehavior.this.f22364C)) {
                                i = BottomSheetBehavior.this.f22362A;
                                i2 = 6;
                            } else {
                                i = BottomSheetBehavior.this.f22364C;
                            }
                        }
                    } else if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m21444c(view)) {
                        if (BottomSheetBehavior.this.f22388c) {
                            i = BottomSheetBehavior.this.f22411z;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.m21470f()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f22362A)) {
                            i = BottomSheetBehavior.this.m21470f();
                        } else {
                            i = BottomSheetBehavior.this.f22362A;
                            i2 = 6;
                        }
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.f22376O;
                        i2 = 5;
                    }
                }
                BottomSheetBehavior.this.m21506a(view, i2, i, true);
            }

            /* renamed from: c */
            public final boolean m21444c(@NonNull View view) {
                int top = view.getTop();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return top > (bottomSheetBehavior.f22376O + bottomSheetBehavior.m21470f()) / 2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public int mo21446b(@NonNull View view, int i, int i2) {
                int f = BottomSheetBehavior.this.m21470f();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return MathUtils.m39902a(i, f, bottomSheetBehavior.f22366E ? bottomSheetBehavior.f22376O : bottomSheetBehavior.f22364C);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public int mo21448b(@NonNull View view) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f22366E) {
                    return bottomSheetBehavior.f22376O;
                }
                return bottomSheetBehavior.f22364C;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public int mo21450a(@NonNull View view, int i, int i2) {
                return view.getLeft();
            }
        };
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21501a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
    }

    /* renamed from: j */
    public boolean m21456j() {
        return this.f22399n;
    }

    /* renamed from: k */
    public boolean m21454k() {
        return this.f22366E;
    }

    /* renamed from: l */
    public final void m21453l() {
        this.f22381T = -1;
        VelocityTracker velocityTracker = this.f22380S;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f22380S = null;
        }
    }

    /* renamed from: m */
    public final void m21452m() {
        V v;
        WeakReference<V> weakReference = this.f22377P;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewCompat.m39606f(v, SKWinNTUtils.MEM_RESET);
            ViewCompat.m39606f(v, 262144);
            ViewCompat.m39606f(v, SKWinNTUtils.MEM_TOP_DOWN);
            int i = this.f22385X;
            if (i != -1) {
                ViewCompat.m39606f(v, i);
            }
            int i2 = 6;
            if (!this.f22388c && this.f22369H != 6) {
                this.f22385X = m21507a((BottomSheetBehavior<V>) v, C3162R.string.bottomsheet_action_expand_halfway, 6);
            }
            if (this.f22366E && this.f22369H != 5) {
                m21505a((BottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3738u, 5);
            }
            int i3 = this.f22369H;
            if (i3 == 3) {
                if (this.f22388c) {
                    i2 = 4;
                }
                m21505a((BottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3737t, i2);
            } else if (i3 == 4) {
                if (this.f22388c) {
                    i2 = 3;
                }
                m21505a((BottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3736s, i2);
            } else if (i3 == 6) {
                m21505a((BottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3737t, 4);
                m21505a((BottomSheetBehavior<V>) v, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3736s, 3);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @NonNull
    /* renamed from: d */
    public Parcelable mo21477d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
        return new SavedState(super.mo21477d(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    /* renamed from: e */
    public void m21473e(int i) {
        m21513a(i, false);
    }

    /* renamed from: f */
    public int m21470f() {
        if (this.f22388c) {
            return this.f22411z;
        }
        return Math.max(this.f22410y, this.f22403r ? 0 : this.f22405t);
    }

    /* renamed from: g */
    public final void m21463g(boolean z) {
        V v;
        if (this.f22377P != null) {
            m21493b();
            if (this.f22369H == 4 && (v = this.f22377P.get()) != null) {
                if (z) {
                    m21458i(this.f22369H);
                } else {
                    v.requestLayout();
                }
            }
        }
    }

    /* renamed from: h */
    public int m21462h() {
        return this.f22369H;
    }

    /* renamed from: i */
    public final void m21458i(final int i) {
        final V v = this.f22377P.get();
        if (v != null) {
            ViewParent parent = v.getParent();
            if (parent == null || !parent.isLayoutRequested() || !ViewCompat.m39667J(v)) {
                m21508a((View) v, i);
            } else {
                v.post(new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.2
                    @Override // java.lang.Runnable
                    public void run() {
                        BottomSheetBehavior.this.m21508a(v, i);
                    }
                });
            }
        }
    }

    /* renamed from: j */
    public final void m21455j(int i) {
        ValueAnimator valueAnimator;
        if (i != 2) {
            boolean z = i == 3;
            if (this.f22407v != z) {
                this.f22407v = z;
                if (this.f22396k != null && (valueAnimator = this.f22409x) != null) {
                    if (valueAnimator.isRunning()) {
                        this.f22409x.reverse();
                        return;
                    }
                    float f = z ? 0.0f : 1.0f;
                    this.f22409x.setFloatValues(1.0f - f, f);
                    this.f22409x.start();
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo19367b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f22369H == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.f22370I;
        if (viewDragHelper != null) {
            viewDragHelper.m39084a(motionEvent);
        }
        if (actionMasked == 0) {
            m21453l();
        }
        if (this.f22380S == null) {
            this.f22380S = VelocityTracker.obtain();
        }
        this.f22380S.addMovement(motionEvent);
        if (this.f22370I != null && actionMasked == 2 && !this.f22371J && Math.abs(this.f22382U - motionEvent.getY()) > this.f22370I.m39056f()) {
            this.f22370I.m39082a(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f22371J;
    }

    /* renamed from: c */
    public void m21484c(int i) {
        if (i >= 0) {
            this.f22410y = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    /* renamed from: d */
    public void m21478d(@AbstractC0070Px int i) {
        this.f22397l = i;
    }

    /* renamed from: e */
    public void m21471e(boolean z) {
        this.f22367F = z;
    }

    /* renamed from: h */
    public void m21461h(int i) {
        V v;
        if (this.f22369H != i) {
            this.f22369H = i;
            WeakReference<V> weakReference = this.f22377P;
            if (!(weakReference == null || (v = weakReference.get()) == null)) {
                if (i == 3) {
                    m21467f(true);
                } else if (i == 6 || i == 5 || i == 4) {
                    m21467f(false);
                }
                m21455j(i);
                for (int i2 = 0; i2 < this.f22379R.size(); i2++) {
                    this.f22379R.get(i2).mo21421a((View) v, i);
                }
                m21452m();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21504a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo21504a(coordinatorLayout, (CoordinatorLayout) v, savedState.m39150a());
        m21498a(savedState);
        int i = savedState.f22418c;
        if (i == 1 || i == 2) {
            this.f22369H = 4;
        } else {
            this.f22369H = i;
        }
    }

    /* renamed from: d */
    public void m21475d(boolean z) {
        if (this.f22366E != z) {
            this.f22366E = z;
            if (!z && this.f22369H == 5) {
                m21465g(4);
            }
            m21452m();
        }
    }

    /* renamed from: e */
    public final void m21474e() {
        this.f22409x = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f22409x.setDuration(500L);
        this.f22409x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (BottomSheetBehavior.this.f22396k != null) {
                    BottomSheetBehavior.this.f22396k.m20178c(floatValue);
                }
            }
        });
    }

    /* renamed from: f */
    public void m21469f(int i) {
        this.f22387b = i;
    }

    /* renamed from: c */
    public void m21480c(boolean z) {
        this.f22399n = z;
    }

    /* renamed from: f */
    public final void m21467f(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.f22377P;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z) {
                    if (this.f22384W == null) {
                        this.f22384W = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.f22377P.get()) {
                        if (z) {
                            if (Build.VERSION.SDK_INT >= 16) {
                                this.f22384W.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            if (this.f22389d) {
                                ViewCompat.m39602h(childAt, 4);
                            }
                        } else if (this.f22389d && (map = this.f22384W) != null && map.containsKey(childAt)) {
                            ViewCompat.m39602h(childAt, this.f22384W.get(childAt).intValue());
                        }
                    }
                }
                if (!z) {
                    this.f22384W = null;
                } else if (this.f22389d) {
                    this.f22377P.get().sendAccessibilityEvent(8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }
        };

        /* renamed from: c */
        public final int f22418c;

        /* renamed from: d */
        public int f22419d;

        /* renamed from: e */
        public boolean f22420e;

        /* renamed from: f */
        public boolean f22421f;

        /* renamed from: g */
        public boolean f22422g;

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22418c = parcel.readInt();
            this.f22419d = parcel.readInt();
            boolean z = false;
            this.f22420e = parcel.readInt() == 1;
            this.f22421f = parcel.readInt() == 1;
            this.f22422g = parcel.readInt() == 1 ? true : z;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f22418c);
            parcel.writeInt(this.f22419d);
            parcel.writeInt(this.f22420e ? 1 : 0);
            parcel.writeInt(this.f22421f ? 1 : 0);
            parcel.writeInt(this.f22422g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f22418c = bottomSheetBehavior.f22369H;
            this.f22419d = bottomSheetBehavior.f22391f;
            this.f22420e = bottomSheetBehavior.f22388c;
            this.f22421f = bottomSheetBehavior.f22366E;
            this.f22422g = bottomSheetBehavior.f22367F;
        }
    }

    /* renamed from: c */
    public final void m21485c() {
        this.f22362A = (int) (this.f22376O * (1.0f - this.f22363B));
    }

    /* renamed from: c */
    public final void m21483c(@NonNull View view) {
        final boolean z = Build.VERSION.SDK_INT >= 29 && !m21456j() && !this.f22392g;
        if (this.f22400o || this.f22401p || this.f22402q || z) {
            ViewUtils.m20478a(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.4
                @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
                /* renamed from: a */
                public WindowInsetsCompat mo20422a(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                    BottomSheetBehavior.this.f22405t = windowInsetsCompat.m39481j();
                    boolean e = ViewUtils.m20474e(view2);
                    int paddingBottom = view2.getPaddingBottom();
                    int paddingLeft = view2.getPaddingLeft();
                    int paddingRight = view2.getPaddingRight();
                    if (BottomSheetBehavior.this.f22400o) {
                        BottomSheetBehavior.this.f22404s = windowInsetsCompat.m39484g();
                        paddingBottom = relativePadding.f23123d + BottomSheetBehavior.this.f22404s;
                    }
                    if (BottomSheetBehavior.this.f22401p) {
                        paddingLeft = (e ? relativePadding.f23122c : relativePadding.f23120a) + windowInsetsCompat.m39483h();
                    }
                    if (BottomSheetBehavior.this.f22402q) {
                        paddingRight = (e ? relativePadding.f23120a : relativePadding.f23122c) + windowInsetsCompat.m39482i();
                    }
                    view2.setPadding(paddingLeft, view2.getPaddingTop(), paddingRight, paddingBottom);
                    if (z) {
                        BottomSheetBehavior.this.f22398m = windowInsetsCompat.m39486e().f3266e;
                    }
                    if (BottomSheetBehavior.this.f22400o || z) {
                        BottomSheetBehavior.this.m21463g(false);
                    }
                    return windowInsetsCompat;
                }
            });
        }
    }

    /* renamed from: i */
    public final float m21459i() {
        VelocityTracker velocityTracker = this.f22380S;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f22390e);
        return this.f22380S.getYVelocity(this.f22381T);
    }

    /* renamed from: g */
    public void m21465g(int i) {
        if (i != this.f22369H) {
            if (this.f22377P != null) {
                m21458i(i);
            } else if (i == 4 || i == 3 || i == 6 || (this.f22366E && i == 5)) {
                this.f22369H = i;
            }
        }
    }

    /* renamed from: d */
    public final int m21479d() {
        int i;
        if (this.f22392g) {
            return Math.min(Math.max(this.f22393h, this.f22376O - ((this.f22375N * 9) / 16)), this.f22374M) + this.f22404s;
        }
        if (this.f22399n || this.f22400o || (i = this.f22398m) <= 0) {
            return this.f22391f + this.f22404s;
        }
        return Math.max(this.f22391f, i + this.f22394i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo19381a(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
        super.mo19381a(layoutParams);
        this.f22377P = null;
        this.f22370I = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21516a() {
        super.mo21516a();
        this.f22377P = null;
        this.f22370I = null;
    }

    /* renamed from: g */
    public MaterialShapeDrawable m21466g() {
        return this.f22396k;
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.f22387b = 0;
        this.f22388c = true;
        this.f22389d = false;
        this.f22397l = -1;
        this.f22408w = null;
        this.f22363B = 0.5f;
        this.f22365D = -1.0f;
        this.f22368G = true;
        this.f22369H = 4;
        this.f22379R = new ArrayList<>();
        this.f22385X = -1;
        this.f22386Y = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public void mo21449a(@NonNull View view, int i2, int i22, int i3, int i4) {
                BottomSheetBehavior.this.m21492b(i22);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public boolean mo21447b(@NonNull View view, int i2) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i22 = bottomSheetBehavior.f22369H;
                if (i22 == 1 || bottomSheetBehavior.f22383V) {
                    return false;
                }
                if (i22 == 3 && bottomSheetBehavior.f22381T == i2) {
                    WeakReference<View> weakReference = bottomSheetBehavior.f22378Q;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = BottomSheetBehavior.this.f22377P;
                return weakReference2 != null && weakReference2.get() == view;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: c */
            public void mo21445c(int i2) {
                if (i2 == 1 && BottomSheetBehavior.this.f22368G) {
                    BottomSheetBehavior.this.m21461h(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public void mo21451a(@NonNull View view, float f, float f2) {
                int i2;
                int i22 = 4;
                if (f2 < 0.0f) {
                    if (BottomSheetBehavior.this.f22388c) {
                        i2 = BottomSheetBehavior.this.f22411z;
                    } else {
                        int top = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                        int i3 = bottomSheetBehavior.f22362A;
                        if (top > i3) {
                            i2 = i3;
                            i22 = 6;
                        } else {
                            i2 = bottomSheetBehavior.m21470f();
                        }
                    }
                    i22 = 3;
                } else {
                    BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior2.f22366E || !bottomSheetBehavior2.m21509a(view, f2)) {
                        if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                            int top2 = view.getTop();
                            if (!BottomSheetBehavior.this.f22388c) {
                                BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                                int i4 = bottomSheetBehavior3.f22362A;
                                if (top2 < i4) {
                                    if (top2 < Math.abs(top2 - bottomSheetBehavior3.f22364C)) {
                                        i2 = BottomSheetBehavior.this.m21470f();
                                        i22 = 3;
                                    } else {
                                        i2 = BottomSheetBehavior.this.f22362A;
                                    }
                                } else if (Math.abs(top2 - i4) < Math.abs(top2 - BottomSheetBehavior.this.f22364C)) {
                                    i2 = BottomSheetBehavior.this.f22362A;
                                } else {
                                    i2 = BottomSheetBehavior.this.f22364C;
                                }
                                i22 = 6;
                            } else if (Math.abs(top2 - BottomSheetBehavior.this.f22411z) < Math.abs(top2 - BottomSheetBehavior.this.f22364C)) {
                                i2 = BottomSheetBehavior.this.f22411z;
                                i22 = 3;
                            } else {
                                i2 = BottomSheetBehavior.this.f22364C;
                            }
                        } else if (BottomSheetBehavior.this.f22388c) {
                            i2 = BottomSheetBehavior.this.f22364C;
                        } else {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - BottomSheetBehavior.this.f22362A) < Math.abs(top3 - BottomSheetBehavior.this.f22364C)) {
                                i2 = BottomSheetBehavior.this.f22362A;
                                i22 = 6;
                            } else {
                                i2 = BottomSheetBehavior.this.f22364C;
                            }
                        }
                    } else if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m21444c(view)) {
                        if (BottomSheetBehavior.this.f22388c) {
                            i2 = BottomSheetBehavior.this.f22411z;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.m21470f()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f22362A)) {
                            i2 = BottomSheetBehavior.this.m21470f();
                        } else {
                            i2 = BottomSheetBehavior.this.f22362A;
                            i22 = 6;
                        }
                        i22 = 3;
                    } else {
                        i2 = BottomSheetBehavior.this.f22376O;
                        i22 = 5;
                    }
                }
                BottomSheetBehavior.this.m21506a(view, i22, i2, true);
            }

            /* renamed from: c */
            public final boolean m21444c(@NonNull View view) {
                int top = view.getTop();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return top > (bottomSheetBehavior.f22376O + bottomSheetBehavior.m21470f()) / 2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public int mo21446b(@NonNull View view, int i2, int i22) {
                int f = BottomSheetBehavior.this.m21470f();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return MathUtils.m39902a(i2, f, bottomSheetBehavior.f22366E ? bottomSheetBehavior.f22376O : bottomSheetBehavior.f22364C);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: b */
            public int mo21448b(@NonNull View view) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f22366E) {
                    return bottomSheetBehavior.f22376O;
                }
                return bottomSheetBehavior.f22364C;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* renamed from: a */
            public int mo21450a(@NonNull View view, int i2, int i22) {
                return view.getLeft();
            }
        };
        this.f22394i = context.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.BottomSheetBehavior_Layout);
        this.f22395j = obtainStyledAttributes.hasValue(C3162R.styleable.BottomSheetBehavior_Layout_shapeAppearance);
        boolean hasValue = obtainStyledAttributes.hasValue(C3162R.styleable.BottomSheetBehavior_Layout_backgroundTint);
        if (hasValue) {
            m21511a(context, attributeSet, hasValue, MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.BottomSheetBehavior_Layout_backgroundTint));
        } else {
            m21512a(context, attributeSet, hasValue);
        }
        m21474e();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f22365D = obtainStyledAttributes.getDimension(C3162R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        }
        if (obtainStyledAttributes.hasValue(C3162R.styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            m21478d(obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(C3162R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (peekValue == null || (i = peekValue.data) != -1) {
            m21473e(obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            m21473e(i);
        }
        m21475d(obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        m21480c(obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        m21486b(obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m21471e(obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        m21494a(obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        m21469f(obtainStyledAttributes.getInt(C3162R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        m21515a(obtainStyledAttributes.getFloat(C3162R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(C3162R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (peekValue2 == null || peekValue2.type != 16) {
            m21484c(obtainStyledAttributes.getDimensionPixelOffset(C3162R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        } else {
            m21484c(peekValue2.data);
        }
        this.f22400o = obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f22401p = obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f22402q = obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f22403r = obtainStyledAttributes.getBoolean(C3162R.styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        obtainStyledAttributes.recycle();
        this.f22390e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull final V v, int i) {
        MaterialShapeDrawable materialShapeDrawable;
        if (ViewCompat.m39594o(coordinatorLayout) && !ViewCompat.m39594o(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.f22377P == null) {
            this.f22393h = coordinatorLayout.getResources().getDimensionPixelSize(C3162R.dimen.design_bottom_sheet_peek_height_min);
            m21483c(v);
            this.f22377P = new WeakReference<>(v);
            if (this.f22395j && (materialShapeDrawable = this.f22396k) != null) {
                ViewCompat.m39644a(v, materialShapeDrawable);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.f22396k;
            if (materialShapeDrawable2 != null) {
                float f = this.f22365D;
                if (f == -1.0f) {
                    f = ViewCompat.m39596m(v);
                }
                materialShapeDrawable2.m20185b(f);
                this.f22407v = this.f22369H == 3;
                this.f22396k.m20178c(this.f22407v ? 0.0f : 1.0f);
            }
            m21452m();
            if (ViewCompat.m39593p(v) == 0) {
                ViewCompat.m39602h(v, 1);
            }
            int measuredWidth = v.getMeasuredWidth();
            int i2 = this.f22397l;
            if (measuredWidth > i2 && i2 != -1) {
                final ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                layoutParams.width = this.f22397l;
                v.post(new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.1
                    @Override // java.lang.Runnable
                    public void run() {
                        v.setLayoutParams(layoutParams);
                    }
                });
            }
        }
        if (this.f22370I == null) {
            this.f22370I = ViewDragHelper.m39078a(coordinatorLayout, this.f22386Y);
        }
        int top = v.getTop();
        coordinatorLayout.m40408d(v, i);
        this.f22375N = coordinatorLayout.getWidth();
        this.f22376O = coordinatorLayout.getHeight();
        this.f22374M = v.getHeight();
        int i3 = this.f22376O;
        int i4 = i3 - this.f22374M;
        int i5 = this.f22405t;
        if (i4 < i5) {
            if (this.f22403r) {
                this.f22374M = i3;
            } else {
                this.f22374M = i3 - i5;
            }
        }
        this.f22411z = Math.max(0, this.f22376O - this.f22374M);
        m21485c();
        m21493b();
        int i6 = this.f22369H;
        if (i6 == 3) {
            ViewCompat.m39609e(v, m21470f());
        } else if (i6 == 6) {
            ViewCompat.m39609e(v, this.f22362A);
        } else if (!this.f22366E || i6 != 5) {
            int i7 = this.f22369H;
            if (i7 == 4) {
                ViewCompat.m39609e(v, this.f22364C);
            } else if (i7 == 1 || i7 == 2) {
                ViewCompat.m39609e(v, top - v.getTop());
            }
        } else {
            ViewCompat.m39609e(v, this.f22376O);
        }
        this.f22378Q = new WeakReference<>(m21510a(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo21490b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.f22372K = 0;
        this.f22373L = false;
        return (i & 2) != 0;
    }

    /* renamed from: b */
    public void m21486b(boolean z) {
        if (this.f22388c != z) {
            this.f22388c = z;
            if (this.f22377P != null) {
                m21493b();
            }
            m21461h((!this.f22388c || this.f22369H != 6) ? this.f22369H : 3);
            m21452m();
        }
    }

    /* renamed from: b */
    public void m21489b(@NonNull BottomSheetCallback bottomSheetCallback) {
        this.f22379R.remove(bottomSheetCallback);
    }

    /* renamed from: b */
    public final void m21493b() {
        int d = m21479d();
        if (this.f22388c) {
            this.f22364C = Math.max(this.f22376O - d, this.f22411z);
        } else {
            this.f22364C = this.f22376O - d;
        }
    }

    /* renamed from: b */
    public void m21492b(int i) {
        float f;
        float f2;
        V v = this.f22377P.get();
        if (!(v == null || this.f22379R.isEmpty())) {
            int i2 = this.f22364C;
            if (i > i2 || i2 == m21470f()) {
                int i3 = this.f22364C;
                f = i3 - i;
                f2 = this.f22376O - i3;
            } else {
                int i4 = this.f22364C;
                f = i4 - i;
                f2 = i4 - m21470f();
            }
            float f3 = f / f2;
            for (int i5 = 0; i5 < this.f22379R.size(); i5++) {
                this.f22379R.get(i5).mo21422a(v, f3);
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public static <V extends View> BottomSheetBehavior<V> m21491b(@NonNull V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior d = ((CoordinatorLayout.LayoutParams) layoutParams).m40371d();
            if (d instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) d;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19873a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        if (!v.isShown() || !this.f22368G) {
            this.f22371J = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m21453l();
        }
        if (this.f22380S == null) {
            this.f22380S = VelocityTracker.obtain();
        }
        this.f22380S.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f22382U = (int) motionEvent.getY();
            if (this.f22369H != 2) {
                WeakReference<View> weakReference = this.f22378Q;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m40433a(view2, x, this.f22382U)) {
                    this.f22381T = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f22383V = true;
                }
            }
            this.f22371J = this.f22381T == -1 && !coordinatorLayout.m40433a(v, x, this.f22382U);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f22383V = false;
            this.f22381T = -1;
            if (this.f22371J) {
                this.f22371J = false;
                return false;
            }
        }
        if (!this.f22371J && (viewDragHelper = this.f22370I) != null && viewDragHelper.m39063c(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f22378Q;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.f22371J && this.f22369H != 1 && !coordinatorLayout.m40433a(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.f22370I != null && Math.abs(((float) this.f22382U) - motionEvent.getY()) > ((float) this.f22370I.m39056f());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21500a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference<View> weakReference = this.f22378Q;
            if (view == (weakReference != null ? weakReference.get() : null)) {
                int top = v.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < m21470f()) {
                        iArr[1] = top - m21470f();
                        ViewCompat.m39609e(v, -iArr[1]);
                        m21461h(3);
                    } else if (this.f22368G) {
                        iArr[1] = i2;
                        ViewCompat.m39609e(v, -i2);
                        m21461h(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                    int i5 = this.f22364C;
                    if (i4 > i5 && !this.f22366E) {
                        iArr[1] = top - i5;
                        ViewCompat.m39609e(v, -iArr[1]);
                        m21461h(4);
                    } else if (this.f22368G) {
                        iArr[1] = i2;
                        ViewCompat.m39609e(v, -i2);
                        m21461h(1);
                    } else {
                        return;
                    }
                }
                m21492b(v.getTop());
                this.f22372K = i2;
                this.f22373L = true;
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21502a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == m21470f()) {
            m21461h(3);
            return;
        }
        WeakReference<View> weakReference = this.f22378Q;
        if (weakReference != null && view == weakReference.get() && this.f22373L) {
            if (this.f22372K > 0) {
                if (this.f22388c) {
                    i2 = this.f22411z;
                } else {
                    int top = v.getTop();
                    int i4 = this.f22362A;
                    if (top > i4) {
                        i2 = i4;
                        i3 = 6;
                    } else {
                        i2 = m21470f();
                    }
                }
                m21506a((View) v, i3, i2, false);
                this.f22373L = false;
            }
            if (this.f22366E && m21509a(v, m21459i())) {
                i2 = this.f22376O;
                i3 = 5;
            } else if (this.f22372K == 0) {
                int top2 = v.getTop();
                if (!this.f22388c) {
                    int i5 = this.f22362A;
                    if (top2 < i5) {
                        if (top2 < Math.abs(top2 - this.f22364C)) {
                            i2 = m21470f();
                        } else {
                            i2 = this.f22362A;
                        }
                    } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.f22364C)) {
                        i2 = this.f22362A;
                    } else {
                        i2 = this.f22364C;
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.f22411z) < Math.abs(top2 - this.f22364C)) {
                    i2 = this.f22411z;
                } else {
                    i2 = this.f22364C;
                    i3 = 4;
                }
            } else {
                if (this.f22388c) {
                    i2 = this.f22364C;
                } else {
                    int top3 = v.getTop();
                    if (Math.abs(top3 - this.f22362A) < Math.abs(top3 - this.f22364C)) {
                        i2 = this.f22362A;
                        i3 = 6;
                    } else {
                        i2 = this.f22364C;
                    }
                }
                i3 = 4;
            }
            m21506a((View) v, i3, i2, false);
            this.f22373L = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo21503a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        WeakReference<View> weakReference = this.f22378Q;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.f22369H != 3 || super.mo21503a(coordinatorLayout, (CoordinatorLayout) v, view, f, f2);
    }

    /* renamed from: a */
    public final void m21513a(int i, boolean z) {
        boolean z2 = true;
        if (i == -1) {
            if (!this.f22392g) {
                this.f22392g = true;
            }
            z2 = false;
        } else {
            if (this.f22392g || this.f22391f != i) {
                this.f22392g = false;
                this.f22391f = Math.max(0, i);
            }
            z2 = false;
        }
        if (z2) {
            m21463g(z);
        }
    }

    /* renamed from: a */
    public void m21515a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f22363B = f;
        if (this.f22377P != null) {
            m21485c();
        }
    }

    /* renamed from: a */
    public void m21494a(boolean z) {
        this.f22368G = z;
    }

    /* renamed from: a */
    public void m21499a(@NonNull BottomSheetCallback bottomSheetCallback) {
        if (!this.f22379R.contains(bottomSheetCallback)) {
            this.f22379R.add(bottomSheetCallback);
        }
    }

    /* renamed from: a */
    public final void m21498a(@NonNull SavedState savedState) {
        int i = this.f22387b;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f22391f = savedState.f22419d;
            }
            int i2 = this.f22387b;
            if (i2 == -1 || (i2 & 2) == 2) {
                this.f22388c = savedState.f22420e;
            }
            int i3 = this.f22387b;
            if (i3 == -1 || (i3 & 4) == 4) {
                this.f22366E = savedState.f22421f;
            }
            int i4 = this.f22387b;
            if (i4 == -1 || (i4 & 8) == 8) {
                this.f22367F = savedState.f22422g;
            }
        }
    }

    /* renamed from: a */
    public boolean m21509a(@NonNull View view, float f) {
        if (this.f22367F) {
            return true;
        }
        if (view.getTop() < this.f22364C) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f22364C)) / ((float) m21479d()) > 0.5f;
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: a */
    public View m21510a(View view) {
        if (ViewCompat.m39665L(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View a = m21510a(viewGroup.getChildAt(i));
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m21512a(@NonNull Context context, AttributeSet attributeSet, boolean z) {
        m21511a(context, attributeSet, z, (ColorStateList) null);
    }

    /* renamed from: a */
    public final void m21511a(@NonNull Context context, AttributeSet attributeSet, boolean z, @Nullable ColorStateList colorStateList) {
        if (this.f22395j) {
            this.f22406u = ShapeAppearanceModel.m20131a(context, attributeSet, C3162R.attr.bottomSheetStyle, f22361a).m20111a();
            this.f22396k = new MaterialShapeDrawable(this.f22406u);
            this.f22396k.m20202a(context);
            if (!z || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f22396k.setTint(typedValue.data);
                return;
            }
            this.f22396k.m20200a(colorStateList);
        }
    }

    /* renamed from: a */
    public void m21508a(@NonNull View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f22364C;
        } else if (i == 6) {
            int i4 = this.f22362A;
            if (!this.f22388c || i4 > (i3 = this.f22411z)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = m21470f();
        } else if (!this.f22366E || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f22376O;
        }
        m21506a(view, i, i2, false);
    }

    /* renamed from: a */
    public void m21506a(View view, int i, int i2, boolean z) {
        ViewDragHelper viewDragHelper = this.f22370I;
        if (viewDragHelper != null && (!z ? viewDragHelper.m39067b(view, view.getLeft(), i2) : viewDragHelper.m39057e(view.getLeft(), i2))) {
            m21461h(2);
            m21455j(i);
            if (this.f22408w == null) {
                this.f22408w = new SettleRunnable(view, i);
            }
            if (!this.f22408w.f22424b) {
                BottomSheetBehavior<V>.SettleRunnable settleRunnable = this.f22408w;
                settleRunnable.f22425c = i;
                ViewCompat.m39631a(view, settleRunnable);
                this.f22408w.f22424b = true;
                return;
            }
            this.f22408w.f22425c = i;
            return;
        }
        m21461h(i);
    }

    /* renamed from: a */
    public final void m21505a(V v, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i) {
        ViewCompat.m39635a(v, accessibilityActionCompat, null, m21514a(i));
    }

    /* renamed from: a */
    public final int m21507a(V v, @StringRes int i, int i2) {
        return ViewCompat.m39632a(v, v.getResources().getString(i), m21514a(i2));
    }

    /* renamed from: a */
    public final AccessibilityViewCommand m21514a(final int i) {
        return new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* renamed from: a */
            public boolean mo21443a(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                BottomSheetBehavior.this.m21465g(i);
                return true;
            }
        };
    }
}
