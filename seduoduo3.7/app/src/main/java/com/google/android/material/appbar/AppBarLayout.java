package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {

    /* renamed from: a */
    public static final int f22155a = C3162R.C3169style.Widget_Design_AppBarLayout;

    /* renamed from: b */
    public int f22156b;

    /* renamed from: c */
    public int f22157c;

    /* renamed from: d */
    public int f22158d;

    /* renamed from: e */
    public int f22159e;

    /* renamed from: f */
    public boolean f22160f;

    /* renamed from: g */
    public int f22161g;
    @Nullable

    /* renamed from: h */
    public WindowInsetsCompat f22162h;

    /* renamed from: i */
    public List<BaseOnOffsetChangedListener> f22163i;

    /* renamed from: j */
    public boolean f22164j;

    /* renamed from: k */
    public boolean f22165k;

    /* renamed from: l */
    public boolean f22166l;

    /* renamed from: m */
    public boolean f22167m;
    @IdRes

    /* renamed from: n */
    public int f22168n;
    @Nullable

    /* renamed from: o */
    public WeakReference<View> f22169o;
    @Nullable

    /* renamed from: p */
    public ValueAnimator f22170p;

    /* renamed from: q */
    public int[] f22171q;
    @Nullable

    /* renamed from: r */
    public Drawable f22172r;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* renamed from: k */
        public int f22174k;

        /* renamed from: l */
        public int f22175l;

        /* renamed from: m */
        public ValueAnimator f22176m;

        /* renamed from: n */
        public int f22177n = -1;

        /* renamed from: o */
        public boolean f22178o;

        /* renamed from: p */
        public float f22179p;
        @Nullable

        /* renamed from: q */
        public WeakReference<View> f22180q;

        /* renamed from: r */
        public BaseDragCallback f22181r;

        /* loaded from: classes.dex */
        public static abstract class BaseDragCallback<T extends AppBarLayout> {
            /* renamed from: a */
            public abstract boolean m21746a(@NonNull T t);
        }

        public BaseBehavior() {
        }

        /* renamed from: a */
        public static boolean m21774a(int i, int i2) {
            return (i & i2) == i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ int mo21712b(@NonNull View view) {
            return m21753b((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: c */
        public /* bridge */ /* synthetic */ int mo21709c(@NonNull View view) {
            return m21750c((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Parcelable mo21477d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
            return m21755b(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ void mo21706e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
            m21772a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo21715a(View view) {
            return m21757a((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo21490b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, View view3, int i, int i2) {
            return m21760a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, view3, i, i2);
        }

        /* renamed from: c */
        public int m21750c(@NonNull T t) {
            return t.getTotalScrollRange();
        }

        /* renamed from: d */
        public final void m21748d(CoordinatorLayout coordinatorLayout, @NonNull T t) {
            int d = mo21707d();
            int b = m21752b((BaseBehavior<T>) t, d);
            if (b >= 0) {
                View childAt = t.getChildAt(b);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int a = layoutParams.m21745a();
                if ((a & 17) == 17) {
                    int i = -childAt.getTop();
                    int i2 = -childAt.getBottom();
                    if (b == t.getChildCount() - 1) {
                        i2 += t.getTopInset();
                    }
                    if (m21774a(a, 2)) {
                        i2 += ViewCompat.m39590s(childAt);
                    } else if (m21774a(a, 5)) {
                        int s = ViewCompat.m39590s(childAt) + i2;
                        if (d < s) {
                            i = s;
                        } else {
                            i2 = s;
                        }
                    }
                    if (m21774a(a, 32)) {
                        i += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        i2 -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    if (d < (i2 + i) / 2) {
                        i = i2;
                    }
                    m21770a(coordinatorLayout, (CoordinatorLayout) t, MathUtils.m39902a(i, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: e */
        public final void m21747e(CoordinatorLayout coordinatorLayout, @NonNull T t) {
            ViewCompat.m39606f(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3730m.m39348a());
            ViewCompat.m39606f(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n.m39348a());
            View a = m21773a(coordinatorLayout);
            if (a != null && t.getTotalScrollRange() != 0 && (((CoordinatorLayout.LayoutParams) a.getLayoutParams()).m40371d() instanceof ScrollingViewBehavior)) {
                m21764a(coordinatorLayout, (CoordinatorLayout) t, a);
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
            return m21771a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ int mo21711b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i, int i2, int i3) {
            return m21768a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3);
        }

        /* renamed from: c */
        public final int m21749c(@NonNull T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator b = layoutParams.m21744b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (b != null) {
                    int a = layoutParams.m21745a();
                    if ((a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((a & 2) != 0) {
                            i2 -= ViewCompat.m39590s(childAt);
                        }
                    }
                    if (ViewCompat.m39594o(childAt)) {
                        i2 -= t.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* loaded from: classes.dex */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.SavedState.1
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
                    return new SavedState(parcel, null);
                }
            };

            /* renamed from: c */
            public int f22190c;

            /* renamed from: d */
            public float f22191d;

            /* renamed from: e */
            public boolean f22192e;

            public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f22190c = parcel.readInt();
                this.f22191d = parcel.readFloat();
                this.f22192e = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(@NonNull Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f22190c);
                parcel.writeFloat(this.f22191d);
                parcel.writeByte(this.f22192e ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo21704a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i, int i2, int i3, int i4) {
            return m21767a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3, i4);
        }

        /* renamed from: b */
        public final boolean m21754b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, @NonNull View view) {
            return t.m21781d() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo21500a(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i, int i2, int[] iArr, int i3) {
            m21761a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, iArr, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo21501a(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            m21762a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, i3, i4, i5, iArr);
        }

        /* renamed from: b */
        public final int m21752b(@NonNull T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m21774a(layoutParams.m21745a(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo21504a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, Parcelable parcelable) {
            m21765a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), parcelable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo21502a(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i) {
            m21763a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i);
        }

        /* renamed from: a */
        public boolean m21760a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, @NonNull View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m21779f() || m21754b(coordinatorLayout, (CoordinatorLayout) t, view));
            if (z && (valueAnimator = this.f22176m) != null) {
                valueAnimator.cancel();
            }
            this.f22180q = null;
            this.f22175l = i2;
            return z;
        }

        /* renamed from: a */
        public void m21761a(CoordinatorLayout coordinatorLayout, @NonNull T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int i5;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i6 = -t.getTotalScrollRange();
                    i4 = t.getDownNestedPreScrollRange() + i6;
                    i5 = i6;
                } else {
                    i5 = -t.getUpNestedPreScrollRange();
                    i4 = 0;
                }
                if (i5 != i4) {
                    iArr[1] = m21713a(coordinatorLayout, (CoordinatorLayout) t, i2, i5, i4);
                }
            }
            if (t.m21779f()) {
                t.m21783b(t.m21786b(view));
            }
        }

        /* renamed from: b */
        public int m21753b(@NonNull T t) {
            return -t.getDownNestedScrollRange();
        }

        /* renamed from: b */
        public Parcelable m21755b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t) {
            Parcelable d = super.mo21477d(coordinatorLayout, (CoordinatorLayout) t);
            int b = m21689b();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + b;
                if (childAt.getTop() + b <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(d);
                    savedState.f22190c = i;
                    if (bottom == ViewCompat.m39590s(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    savedState.f22192e = z;
                    savedState.f22191d = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return d;
        }

        /* renamed from: c */
        public final boolean m21751c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t) {
            List<View> c = coordinatorLayout.m40414c(t);
            int size = c.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior d = ((CoordinatorLayout.LayoutParams) c.get(i).getLayoutParams()).m40371d();
                if (d instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) d).m21700c() != 0;
                }
            }
            return false;
        }

        /* renamed from: a */
        public void m21762a(CoordinatorLayout coordinatorLayout, @NonNull T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = m21713a(coordinatorLayout, (CoordinatorLayout) t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                m21747e(coordinatorLayout, (CoordinatorLayout) t);
            }
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: d */
        public int mo21707d() {
            return m21689b() + this.f22174k;
        }

        /* renamed from: a */
        public void m21763a(CoordinatorLayout coordinatorLayout, @NonNull T t, View view, int i) {
            if (this.f22175l == 0 || i == 1) {
                m21748d(coordinatorLayout, (CoordinatorLayout) t);
                if (t.m21779f()) {
                    t.m21783b(t.m21786b(view));
                }
            }
            this.f22180q = new WeakReference<>(view);
        }

        /* renamed from: a */
        public final void m21770a(CoordinatorLayout coordinatorLayout, @NonNull T t, int i, float f) {
            int i2;
            int abs = Math.abs(mo21707d() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / t.getHeight()) + 1.0f) * 150.0f);
            }
            m21769a(coordinatorLayout, (CoordinatorLayout) t, i, i2);
        }

        /* renamed from: a */
        public final void m21769a(final CoordinatorLayout coordinatorLayout, final T t, int i, int i2) {
            int d = mo21707d();
            if (d == i) {
                ValueAnimator valueAnimator = this.f22176m;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f22176m.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f22176m;
            if (valueAnimator2 == null) {
                this.f22176m = new ValueAnimator();
                this.f22176m.setInterpolator(AnimationUtils.f22136e);
                this.f22176m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator3) {
                        BaseBehavior.this.m21708c(coordinatorLayout, (CoordinatorLayout) t, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f22176m.setDuration(Math.min(i2, (int) IjkMediaCodecInfo.RANK_LAST_CHANCE));
            this.f22176m.setIntValues(d, i);
            this.f22176m.start();
        }

        /* renamed from: a */
        public boolean m21767a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) t.getLayoutParams())).height != -2) {
                return super.mo21704a(coordinatorLayout, (CoordinatorLayout) t, i, i2, i3, i4);
            }
            coordinatorLayout.m40432a(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* renamed from: a */
        public boolean m21771a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, int i) {
            int i2;
            boolean a = super.mo19398a(coordinatorLayout, (CoordinatorLayout) t, i);
            int pendingAction = t.getPendingAction();
            int i3 = this.f22177n;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f22178o) {
                    i2 = ViewCompat.m39590s(childAt) + t.getTopInset();
                } else {
                    i2 = Math.round(childAt.getHeight() * this.f22179p);
                }
                m21708c(coordinatorLayout, (CoordinatorLayout) t, i4 + i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m21770a(coordinatorLayout, (CoordinatorLayout) t, i5, 0.0f);
                    } else {
                        m21708c(coordinatorLayout, (CoordinatorLayout) t, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m21770a(coordinatorLayout, (CoordinatorLayout) t, 0, 0.0f);
                    } else {
                        m21708c(coordinatorLayout, (CoordinatorLayout) t, 0);
                    }
                }
            }
            t.m21778g();
            this.f22177n = -1;
            m21690a(MathUtils.m39902a(m21689b(), -t.getTotalScrollRange(), 0));
            m21766a(coordinatorLayout, (CoordinatorLayout) t, m21689b(), 0, true);
            t.m21796a(m21689b());
            m21747e(coordinatorLayout, (CoordinatorLayout) t);
            return a;
        }

        /* renamed from: a */
        public final void m21764a(final CoordinatorLayout coordinatorLayout, @NonNull final T t, @NonNull final View view) {
            if (mo21707d() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                m21759a(coordinatorLayout, (CoordinatorLayout) t, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3730m, false);
            }
            if (mo21707d() == 0) {
                return;
            }
            if (view.canScrollVertically(-1)) {
                final int i = -t.getDownNestedPreScrollRange();
                if (i != 0) {
                    ViewCompat.m39635a(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n, null, new AccessibilityViewCommand() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                        /* renamed from: a */
                        public boolean mo21443a(@NonNull View view2, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                            BaseBehavior.this.m21761a(coordinatorLayout, (CoordinatorLayout) t, view, 0, i, new int[]{0, 0}, 1);
                            return true;
                        }
                    });
                    return;
                }
                return;
            }
            m21759a(coordinatorLayout, (CoordinatorLayout) t, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n, true);
        }

        /* renamed from: a */
        public final void m21759a(CoordinatorLayout coordinatorLayout, @NonNull final T t, @NonNull AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, final boolean z) {
            ViewCompat.m39635a(coordinatorLayout, accessibilityActionCompat, null, new AccessibilityViewCommand() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.3
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                /* renamed from: a */
                public boolean mo21443a(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                    t.setExpanded(z);
                    return true;
                }
            });
        }

        /* renamed from: a */
        public boolean m21757a(T t) {
            BaseDragCallback baseDragCallback = this.f22181r;
            if (baseDragCallback != null) {
                return baseDragCallback.m21746a(t);
            }
            WeakReference<View> weakReference = this.f22180q;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* renamed from: a */
        public void m21772a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t) {
            m21748d(coordinatorLayout, (CoordinatorLayout) t);
            if (t.m21779f()) {
                t.m21783b(t.m21786b(m21773a(coordinatorLayout)));
            }
        }

        /* renamed from: a */
        public int m21768a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, int i, int i2, int i3) {
            int d = mo21707d();
            int i4 = 0;
            if (i2 == 0 || d < i2 || d > i3) {
                this.f22174k = 0;
            } else {
                int a = MathUtils.m39902a(i, i2, i3);
                if (d != a) {
                    int c = t.m21787b() ? m21749c((BaseBehavior<T>) t, a) : a;
                    boolean a2 = m21690a(c);
                    i4 = d - a;
                    this.f22174k = a - c;
                    if (!a2 && t.m21787b()) {
                        coordinatorLayout.m40434a(t);
                    }
                    t.m21796a(m21689b());
                    m21766a(coordinatorLayout, (CoordinatorLayout) t, a, a < d ? -1 : 1, false);
                }
            }
            m21747e(coordinatorLayout, (CoordinatorLayout) t);
            return i4;
        }

        /* renamed from: a */
        public final void m21766a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, int i, int i2, boolean z) {
            View a = m21756a(t, i);
            if (a != null) {
                int a2 = ((LayoutParams) a.getLayoutParams()).m21745a();
                boolean z2 = false;
                if ((a2 & 1) != 0) {
                    int s = ViewCompat.m39590s(a);
                    if (i2 <= 0 || (a2 & 12) == 0 ? !((a2 & 2) == 0 || (-i) < (a.getBottom() - s) - t.getTopInset()) : (-i) >= (a.getBottom() - s) - t.getTopInset()) {
                        z2 = true;
                    }
                }
                if (t.m21779f()) {
                    z2 = t.m21786b(m21773a(coordinatorLayout));
                }
                boolean b = t.m21783b(z2);
                if (z || (b && m21751c(coordinatorLayout, (CoordinatorLayout) t))) {
                    t.jumpDrawablesToCurrentState();
                }
            }
        }

        @Nullable
        /* renamed from: a */
        public static View m21756a(@NonNull AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        @Nullable
        /* renamed from: a */
        public final View m21773a(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof NestedScrollingChild) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m21765a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull T t, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                SavedState savedState = (SavedState) parcelable;
                super.mo21504a(coordinatorLayout, (CoordinatorLayout) t, savedState.m39150a());
                this.f22177n = savedState.f22190c;
                this.f22179p = savedState.f22191d;
                this.f22178o = savedState.f22192e;
                return;
            }
            super.mo21504a(coordinatorLayout, (CoordinatorLayout) t, parcelable);
            this.f22177n = -1;
        }
    }

    /* loaded from: classes.dex */
    public interface BaseOnOffsetChangedListener<T extends AppBarLayout> {
        /* renamed from: a */
        void mo8481a(T t, int i);
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {

        /* loaded from: classes.dex */
        public static abstract class DragCallback extends BaseBehavior.BaseDragCallback<AppBarLayout> {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes.dex */
    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<AppBarLayout> {
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo19395b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            m21742a(view, view2);
            m21739b(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: c */
        public void mo21738c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.m39606f(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3730m.m39348a());
                ViewCompat.m39606f(coordinatorLayout, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n.m39348a());
            }
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.ScrollingViewBehavior_Layout);
            m21699c(obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo19369a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo21741a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z) {
            AppBarLayout a = mo21703a(coordinatorLayout.m40420b(view));
            if (a != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f22236d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    a.m21789a(false, !z);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: b */
        public float mo21701b(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int a = m21740a(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + a > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (a / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: c */
        public int mo21698c(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.mo21698c(view);
        }

        /* renamed from: b */
        public final void m21739b(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m21779f()) {
                    appBarLayout.m21783b(appBarLayout.m21786b(view));
                }
            }
        }

        /* renamed from: a */
        public final void m21742a(@NonNull View view, @NonNull View view2) {
            CoordinatorLayout.Behavior d = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).m40371d();
            if (d instanceof BaseBehavior) {
                ViewCompat.m39609e(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) d).f22174k) + m21697d()) - m21705a(view2));
            }
        }

        /* renamed from: a */
        public static int m21740a(@NonNull AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior d = ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams()).m40371d();
            if (d instanceof BaseBehavior) {
                return ((BaseBehavior) d).mo21707d();
            }
            return 0;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        @Nullable
        /* renamed from: a */
        public AppBarLayout mo21703a(@NonNull List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }
    }

    public AppBarLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m21793a(@Nullable BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        if (this.f22163i == null) {
            this.f22163i = new ArrayList();
        }
        if (baseOnOffsetChangedListener != null && !this.f22163i.contains(baseOnOffsetChangedListener)) {
            this.f22163i.add(baseOnOffsetChangedListener);
        }
    }

    /* renamed from: b */
    public void m21785b(@Nullable BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        List<BaseOnOffsetChangedListener> list = this.f22163i;
        if (list != null && baseOnOffsetChangedListener != null) {
            list.remove(baseOnOffsetChangedListener);
        }
    }

    /* renamed from: c */
    public final boolean m21782c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).m21743c()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public boolean m21781d() {
        return getTotalScrollRange() != 0;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (m21777h()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f22156b);
            this.f22172r.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f22172r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public final void m21780e() {
        this.f22157c = -1;
        this.f22158d = -1;
        this.f22159e = -1;
    }

    /* renamed from: f */
    public boolean m21779f() {
        return this.f22167m;
    }

    /* renamed from: g */
    public void m21778g() {
        this.f22161g = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    public int getDownNestedPreScrollRange() {
        int i;
        int s;
        int i2 = this.f22158d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = layoutParams.f22193a;
            if ((i4 & 5) == 5) {
                int i5 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if ((i4 & 8) != 0) {
                    s = ViewCompat.m39590s(childAt);
                } else if ((i4 & 2) != 0) {
                    s = measuredHeight - ViewCompat.m39590s(childAt);
                } else {
                    i = i5 + measuredHeight;
                    if (childCount == 0 && ViewCompat.m39594o(childAt)) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
                i = i5 + s;
                if (childCount == 0) {
                    i = Math.min(i, measuredHeight - getTopInset());
                }
                i3 += i;
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f22158d = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i = this.f22159e;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
            int i4 = layoutParams.f22193a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m39590s(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f22159e = max;
        return max;
    }

    @IdRes
    public int getLiftOnScrollTargetViewId() {
        return this.f22168n;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int s = ViewCompat.m39590s(this);
        if (s == 0) {
            int childCount = getChildCount();
            s = childCount >= 1 ? ViewCompat.m39590s(getChildAt(childCount - 1)) : 0;
            if (s == 0) {
                return getHeight() / 3;
            }
        }
        return (s * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f22161g;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.f22172r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @VisibleForTesting
    public final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f22162h;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.m39481j();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f22157c;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = layoutParams.f22193a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
            if (i2 == 0 && ViewCompat.m39594o(childAt)) {
                i3 -= getTopInset();
            }
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m39590s(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f22157c = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* renamed from: h */
    public final boolean m21777h() {
        return this.f22172r != null && getTopInset() > 0;
    }

    /* renamed from: i */
    public final boolean m21776i() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return childAt.getVisibility() != 8 && !ViewCompat.m39594o(childAt);
    }

    /* renamed from: j */
    public final void m21775j() {
        setWillNotDraw(!m21777h());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20143a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f22171q == null) {
            this.f22171q = new int[4];
        }
        int[] iArr = this.f22171q;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.f22165k ? C3162R.attr.state_liftable : -C3162R.attr.state_liftable;
        iArr[1] = (!this.f22165k || !this.f22166l) ? -C3162R.attr.state_lifted : C3162R.attr.state_lifted;
        iArr[2] = this.f22165k ? C3162R.attr.state_collapsible : -C3162R.attr.state_collapsible;
        iArr[3] = (!this.f22165k || !this.f22166l) ? -C3162R.attr.state_collapsed : C3162R.attr.state_collapsed;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m21797a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (ViewCompat.m39594o(this) && m21776i()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.m39609e(getChildAt(childCount), topInset);
            }
        }
        m21780e();
        boolean z2 = false;
        this.f22160f = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            } else if (((LayoutParams) getChildAt(i5).getLayoutParams()).m21744b() != null) {
                this.f22160f = true;
                break;
            } else {
                i5++;
            }
        }
        Drawable drawable = this.f22172r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f22164j) {
            if (this.f22167m || m21782c()) {
                z2 = true;
            }
            m21790a(z2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && ViewCompat.m39594o(this) && m21776i()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = MathUtils.m39902a(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m21780e();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        MaterialShapeUtils.m20142a(this, f);
    }

    public void setExpanded(boolean z) {
        m21789a(z, ViewCompat.m39666K(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.f22167m = z;
    }

    public void setLiftOnScrollTargetViewId(@IdRes int i) {
        this.f22168n = i;
        m21797a();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f22172r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f22172r = drawable3;
            Drawable drawable4 = this.f22172r;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f22172r.setState(getDrawableState());
                }
                DrawableCompat.m39968a(this.f22172r, ViewCompat.m39591r(this));
                this.f22172r.setVisible(getVisibility() == 0, false);
                this.f22172r.setCallback(this);
            }
            m21775j();
            ViewCompat.m39662O(this);
        }
    }

    public void setStatusBarForegroundColor(@ColorInt int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(@DrawableRes int i) {
        setStatusBarForeground(AppCompatResources.m42475c(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m21680a(this, f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f22172r;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22172r;
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.appBarLayoutStyle);
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22155a), attributeSet, i);
        this.f22157c = -1;
        this.f22158d = -1;
        this.f22159e = -1;
        this.f22161g = 0;
        Context context2 = getContext();
        setOrientation(1);
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m21681a(this);
            ViewUtilsLollipop.m21679a(this, attributeSet, i, f22155a);
        }
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.AppBarLayout, i, f22155a, new int[0]);
        ViewCompat.m39644a(this, c.getDrawable(C3162R.styleable.AppBarLayout_android_background));
        if (getBackground() instanceof ColorDrawable) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m20200a(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            materialShapeDrawable.m20202a(context2);
            ViewCompat.m39644a(this, materialShapeDrawable);
        }
        if (c.hasValue(C3162R.styleable.AppBarLayout_expanded)) {
            m21788a(c.getBoolean(C3162R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && c.hasValue(C3162R.styleable.AppBarLayout_elevation)) {
            ViewUtilsLollipop.m21680a(this, c.getDimensionPixelSize(C3162R.styleable.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (c.hasValue(C3162R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(c.getBoolean(C3162R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (c.hasValue(C3162R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(c.getBoolean(C3162R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        this.f22167m = c.getBoolean(C3162R.styleable.AppBarLayout_liftOnScroll, false);
        this.f22168n = c.getResourceId(C3162R.styleable.AppBarLayout_liftOnScrollTargetViewId, -1);
        setStatusBarForeground(c.getDrawable(C3162R.styleable.AppBarLayout_statusBarForeground));
        c.recycle();
        ViewCompat.m39640a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.AppBarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo19878a(View view, WindowInsetsCompat windowInsetsCompat) {
                return AppBarLayout.this.m21794a(windowInsetsCompat);
            }
        });
    }

    /* renamed from: b */
    public void m21784b(OnOffsetChangedListener onOffsetChangedListener) {
        m21785b((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    /* renamed from: b */
    public boolean m21787b() {
        return this.f22160f;
    }

    /* renamed from: a */
    public void m21792a(OnOffsetChangedListener onOffsetChangedListener) {
        m21793a((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    /* renamed from: b */
    public boolean m21783b(boolean z) {
        if (this.f22166l == z) {
            return false;
        }
        this.f22166l = z;
        refreshDrawableState();
        if (!this.f22167m || !(getBackground() instanceof MaterialShapeDrawable)) {
            return true;
        }
        m21791a((MaterialShapeDrawable) getBackground(), z);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: a */
    public void m21789a(boolean z, boolean z2) {
        m21788a(z, z2, true);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Build.VERSION.SDK_INT >= 19 && (layoutParams instanceof LinearLayout.LayoutParams)) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: a */
    public final void m21788a(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f22161g = i2 | i;
        requestLayout();
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public int f22193a;

        /* renamed from: b */
        public Interpolator f22194b;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22193a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.AppBarLayout_Layout);
            this.f22193a = obtainStyledAttributes.getInt(C3162R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (obtainStyledAttributes.hasValue(C3162R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f22194b = android.view.animation.AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(C3162R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public int m21745a() {
            return this.f22193a;
        }

        /* renamed from: b */
        public Interpolator m21744b() {
            return this.f22194b;
        }

        /* renamed from: c */
        public boolean m21743c() {
            int i = this.f22193a;
            return (i & 1) == 1 && (i & 10) != 0;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f22193a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22193a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f22193a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22193a = 1;
        }
    }

    /* renamed from: a */
    public void m21796a(int i) {
        this.f22156b = i;
        if (!willNotDraw()) {
            ViewCompat.m39662O(this);
        }
        List<BaseOnOffsetChangedListener> list = this.f22163i;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = this.f22163i.get(i2);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.mo8481a(this, i);
                }
            }
        }
    }

    /* renamed from: b */
    public boolean m21786b(@Nullable View view) {
        View a = m21795a(view);
        if (a != null) {
            view = a;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    /* renamed from: a */
    public final boolean m21790a(boolean z) {
        if (this.f22165k == z) {
            return false;
        }
        this.f22165k = z;
        refreshDrawableState();
        return true;
    }

    /* renamed from: a */
    public final void m21791a(@NonNull final MaterialShapeDrawable materialShapeDrawable, boolean z) {
        float dimension = getResources().getDimension(C3162R.dimen.design_appbar_elevation);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f22170p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f22170p = ValueAnimator.ofFloat(f, dimension);
        this.f22170p.setDuration(getResources().getInteger(C3162R.integer.app_bar_elevation_anim_duration));
        this.f22170p.setInterpolator(AnimationUtils.f22132a);
        this.f22170p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AppBarLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator2) {
                materialShapeDrawable.m20185b(((Float) valueAnimator2.getAnimatedValue()).floatValue());
            }
        });
        this.f22170p.start();
    }

    @Nullable
    /* renamed from: a */
    public final View m21795a(@Nullable View view) {
        int i;
        if (this.f22169o == null && (i = this.f22168n) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f22168n);
            }
            if (findViewById != null) {
                this.f22169o = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f22169o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: a */
    public final void m21797a() {
        WeakReference<View> weakReference = this.f22169o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f22169o = null;
    }

    /* renamed from: a */
    public WindowInsetsCompat m21794a(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m39594o(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.m39792a(this.f22162h, windowInsetsCompat2)) {
            this.f22162h = windowInsetsCompat2;
            m21775j();
            requestLayout();
        }
        return windowInsetsCompat;
    }
}
