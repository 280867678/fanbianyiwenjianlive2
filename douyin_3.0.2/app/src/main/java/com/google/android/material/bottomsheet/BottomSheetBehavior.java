package com.google.android.material.bottomsheet;

import android.content.Context;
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
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p026f.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.p034a.ViewDragHelper;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3846R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public static final int f21930a = 1;

    /* renamed from: b */
    public static final int f21931b = 2;

    /* renamed from: c */
    public static final int f21932c = 3;

    /* renamed from: d */
    public static final int f21933d = 4;

    /* renamed from: e */
    public static final int f21934e = 5;

    /* renamed from: f */
    public static final int f21935f = 6;

    /* renamed from: g */
    public static final int f21936g = -1;

    /* renamed from: s */
    private static final float f21937s = 0.5f;

    /* renamed from: t */
    private static final float f21938t = 0.1f;

    /* renamed from: A */
    private boolean f21939A;

    /* renamed from: B */
    private boolean f21940B;

    /* renamed from: C */
    private int f21941C;

    /* renamed from: D */
    private boolean f21942D;

    /* renamed from: E */
    private AbstractC3883a f21943E;

    /* renamed from: F */
    private VelocityTracker f21944F;

    /* renamed from: G */
    private int f21945G;

    /* renamed from: H */
    private Map<View, Integer> f21946H;

    /* renamed from: h */
    int f21948h;

    /* renamed from: i */
    int f21949i;

    /* renamed from: j */
    int f21950j;

    /* renamed from: k */
    boolean f21951k;

    /* renamed from: m */
    ViewDragHelper f21953m;

    /* renamed from: n */
    int f21954n;

    /* renamed from: o */
    WeakReference<V> f21955o;

    /* renamed from: p */
    WeakReference<View> f21956p;

    /* renamed from: q */
    int f21957q;

    /* renamed from: r */
    boolean f21958r;

    /* renamed from: v */
    private float f21960v;

    /* renamed from: w */
    private int f21961w;

    /* renamed from: x */
    private boolean f21962x;

    /* renamed from: y */
    private int f21963y;

    /* renamed from: z */
    private int f21964z;

    /* renamed from: u */
    private boolean f21959u = true;

    /* renamed from: l */
    int f21952l = 4;

    /* renamed from: I */
    private final ViewDragHelper.AbstractC0530a f21947I = new ViewDragHelper.AbstractC0530a() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.2
        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public boolean mo10401b(@NonNull View view, int i) {
            View view2;
            if (BottomSheetBehavior.this.f21952l != 1 && !BottomSheetBehavior.this.f21958r) {
                return (BottomSheetBehavior.this.f21952l != 3 || BottomSheetBehavior.this.f21957q != i || (view2 = BottomSheetBehavior.this.f21956p.get()) == null || !view2.canScrollVertically(-1)) && BottomSheetBehavior.this.f21955o != null && BottomSheetBehavior.this.f21955o.get() == view;
            }
            return false;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10402a(@NonNull View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m15266d(i2);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15256a(int i) {
            if (i == 1) {
                BottomSheetBehavior.this.m15270c(1);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10404a(@NonNull View view, float f, float f2) {
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                if (BottomSheetBehavior.this.f21959u) {
                    i = BottomSheetBehavior.this.f21948h;
                    i2 = 3;
                } else if (view.getTop() > BottomSheetBehavior.this.f21949i) {
                    i = BottomSheetBehavior.this.f21949i;
                    i2 = 6;
                } else {
                    i = 0;
                    i2 = 3;
                }
            } else if (BottomSheetBehavior.this.f21951k && BottomSheetBehavior.this.m15282a(view, f2) && (view.getTop() > BottomSheetBehavior.this.f21950j || Math.abs(f) < Math.abs(f2))) {
                i = BottomSheetBehavior.this.f21954n;
                i2 = 5;
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (BottomSheetBehavior.this.f21959u) {
                    if (Math.abs(top2 - BottomSheetBehavior.this.f21948h) < Math.abs(top2 - BottomSheetBehavior.this.f21950j)) {
                        i = BottomSheetBehavior.this.f21948h;
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.f21950j;
                    }
                } else if (top2 < BottomSheetBehavior.this.f21949i) {
                    if (top2 < Math.abs(top2 - BottomSheetBehavior.this.f21950j)) {
                        i = 0;
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.f21949i;
                        i2 = 6;
                    }
                } else if (Math.abs(top2 - BottomSheetBehavior.this.f21949i) < Math.abs(top2 - BottomSheetBehavior.this.f21950j)) {
                    i = BottomSheetBehavior.this.f21949i;
                    i2 = 6;
                } else {
                    i = BottomSheetBehavior.this.f21950j;
                }
            } else {
                i = BottomSheetBehavior.this.f21950j;
            }
            if (BottomSheetBehavior.this.f21953m.m34375a(view.getLeft(), i)) {
                BottomSheetBehavior.this.m15270c(2);
                ViewCompat.m35285a(view, new RunnableC3884b(view, i2));
                return;
            }
            BottomSheetBehavior.this.m15270c(i2);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public int mo10413b(@NonNull View view, int i, int i2) {
            return MathUtils.m35774a(i, BottomSheetBehavior.this.m15257k(), BottomSheetBehavior.this.f21951k ? BottomSheetBehavior.this.f21954n : BottomSheetBehavior.this.f21950j);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10403a(@NonNull View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public int mo10414b(@NonNull View view) {
            if (BottomSheetBehavior.this.f21951k) {
                return BottomSheetBehavior.this.f21954n;
            }
            return BottomSheetBehavior.this.f21950j;
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3883a {
        /* renamed from: a */
        public abstract void mo15249a(@NonNull View view, float f);

        /* renamed from: a */
        public abstract void mo15248a(@NonNull View view, int i);
    }

    public BottomSheetBehavior() {
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.BottomSheetBehavior_Layout);
        TypedValue peekValue = obtainStyledAttributes.peekValue(C3846R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (peekValue == null || peekValue.data != -1) {
            m15283a(obtainStyledAttributes.getDimensionPixelSize(C3846R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        } else {
            m15283a(peekValue.data);
        }
        m15272b(obtainStyledAttributes.getBoolean(C3846R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        m15277a(obtainStyledAttributes.getBoolean(C3846R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m15268c(obtainStyledAttributes.getBoolean(C3846R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        obtainStyledAttributes.recycle();
        this.f21960v = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: d */
    public Parcelable mo15265d(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.mo15265d(coordinatorLayout, v), this.f21952l);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo15280a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo15280a(coordinatorLayout, (CoordinatorLayout) v, savedState.getSuperState());
        if (savedState.f21969a == 1 || savedState.f21969a == 2) {
            this.f21952l = 4;
        } else {
            this.f21952l = savedState.f21969a;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6159a(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.m35329U(coordinatorLayout) && !ViewCompat.m35329U(v)) {
            v.setFitsSystemWindows(true);
        }
        int top2 = v.getTop();
        coordinatorLayout.m36580b(v, i);
        this.f21954n = coordinatorLayout.getHeight();
        if (this.f21962x) {
            if (this.f21963y == 0) {
                this.f21963y = coordinatorLayout.getResources().getDimensionPixelSize(C3846R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.f21964z = Math.max(this.f21963y, this.f21954n - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.f21964z = this.f21961w;
        }
        this.f21948h = Math.max(0, this.f21954n - v.getHeight());
        this.f21949i = this.f21954n / 2;
        m15260h();
        int i2 = this.f21952l;
        if (i2 == 3) {
            ViewCompat.m35195n((View) v, m15257k());
        } else if (i2 == 6) {
            ViewCompat.m35195n((View) v, this.f21949i);
        } else if (!this.f21951k || i2 != 5) {
            int i3 = this.f21952l;
            if (i3 == 4) {
                ViewCompat.m35195n((View) v, this.f21950j);
            } else if (i3 == 1 || i3 == 2) {
                ViewCompat.m35195n((View) v, top2 - v.getTop());
            }
        } else {
            ViewCompat.m35195n((View) v, this.f21954n);
        }
        if (this.f21953m == null) {
            this.f21953m = ViewDragHelper.m34365a(coordinatorLayout, this.f21947I);
        }
        this.f21955o = new WeakReference<>(v);
        this.f21956p = new WeakReference<>(m15274b(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo14587a(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, android.view.MotionEvent r11) {
        /*
            r8 = this;
            boolean r0 = r10.isShown()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x000b
            r8.f21940B = r2
            return r1
        L_0x000b:
            int r0 = r11.getActionMasked()
            if (r0 != 0) goto L_0x0014
            r8.m15259i()
        L_0x0014:
            android.view.VelocityTracker r3 = r8.f21944F
            if (r3 != 0) goto L_0x001e
            android.view.VelocityTracker r3 = android.view.VelocityTracker.obtain()
            r8.f21944F = r3
        L_0x001e:
            android.view.VelocityTracker r3 = r8.f21944F
            r3.addMovement(r11)
            r3 = 3
            r4 = 0
            r5 = -1
            if (r0 == r3) goto L_0x006c
            switch(r0) {
                case 0: goto L_0x002c;
                case 1: goto L_0x006c;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x0077
        L_0x002c:
            float r3 = r11.getX()
            int r3 = (int) r3
            float r6 = r11.getY()
            int r6 = (int) r6
            r8.f21945G = r6
            java.lang.ref.WeakReference<android.view.View> r6 = r8.f21956p
            if (r6 == 0) goto L_0x0043
            java.lang.Object r6 = r6.get()
            android.view.View r6 = (android.view.View) r6
            goto L_0x0044
        L_0x0043:
            r6 = r4
        L_0x0044:
            if (r6 == 0) goto L_0x005a
            int r7 = r8.f21945G
            boolean r6 = r9.m36597a(r6, r3, r7)
            if (r6 == 0) goto L_0x005a
            int r6 = r11.getActionIndex()
            int r6 = r11.getPointerId(r6)
            r8.f21957q = r6
            r8.f21958r = r2
        L_0x005a:
            int r6 = r8.f21957q
            if (r6 != r5) goto L_0x0068
            int r5 = r8.f21945G
            boolean r10 = r9.m36597a(r10, r3, r5)
            if (r10 != 0) goto L_0x0068
            r10 = 1
            goto L_0x0069
        L_0x0068:
            r10 = 0
        L_0x0069:
            r8.f21940B = r10
            goto L_0x0077
        L_0x006c:
            r8.f21958r = r1
            r8.f21957q = r5
            boolean r10 = r8.f21940B
            if (r10 == 0) goto L_0x0077
            r8.f21940B = r1
            return r1
        L_0x0077:
            boolean r10 = r8.f21940B
            if (r10 != 0) goto L_0x0086
            androidx.customview.a.c r10 = r8.f21953m
            if (r10 == 0) goto L_0x0086
            boolean r10 = r10.m34372a(r11)
            if (r10 == 0) goto L_0x0086
            return r2
        L_0x0086:
            java.lang.ref.WeakReference<android.view.View> r10 = r8.f21956p
            if (r10 == 0) goto L_0x0091
            java.lang.Object r10 = r10.get()
            r4 = r10
            android.view.View r4 = (android.view.View) r4
        L_0x0091:
            r10 = 2
            if (r0 != r10) goto L_0x00ca
            if (r4 == 0) goto L_0x00ca
            boolean r10 = r8.f21940B
            if (r10 != 0) goto L_0x00ca
            int r10 = r8.f21952l
            if (r10 == r2) goto L_0x00ca
            float r10 = r11.getX()
            int r10 = (int) r10
            float r0 = r11.getY()
            int r0 = (int) r0
            boolean r9 = r9.m36597a(r4, r10, r0)
            if (r9 != 0) goto L_0x00ca
            androidx.customview.a.c r9 = r8.f21953m
            if (r9 == 0) goto L_0x00ca
            int r9 = r8.f21945G
            float r9 = (float) r9
            float r10 = r11.getY()
            float r9 = r9 - r10
            float r9 = java.lang.Math.abs(r9)
            androidx.customview.a.c r10 = r8.f21953m
            int r10 = r10.m34342f()
            float r10 = (float) r10
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x00ca
            r1 = 1
        L_0x00ca:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo14587a(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo14311b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f21952l == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper cVar = this.f21953m;
        if (cVar != null) {
            cVar.m34356b(motionEvent);
        }
        if (actionMasked == 0) {
            m15259i();
        }
        if (this.f21944F == null) {
            this.f21944F = VelocityTracker.obtain();
        }
        this.f21944F.addMovement(motionEvent);
        if (actionMasked == 2 && !this.f21940B && Math.abs(this.f21945G - motionEvent.getY()) > this.f21953m.m34342f()) {
            this.f21953m.m34370a(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f21940B;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6187a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.f21941C = 0;
        this.f21942D = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo6188a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 != 1 && view == this.f21956p.get()) {
            int top2 = v.getTop();
            int i4 = top2 - i2;
            if (i2 > 0) {
                if (i4 < m15257k()) {
                    iArr[1] = top2 - m15257k();
                    ViewCompat.m35195n((View) v, -iArr[1]);
                    m15270c(3);
                } else {
                    iArr[1] = i2;
                    ViewCompat.m35195n((View) v, -i2);
                    m15270c(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i5 = this.f21950j;
                if (i4 <= i5 || this.f21951k) {
                    iArr[1] = i2;
                    ViewCompat.m35195n((View) v, -i2);
                    m15270c(1);
                } else {
                    iArr[1] = top2 - i5;
                    ViewCompat.m35195n((View) v, -iArr[1]);
                    m15270c(4);
                }
            }
            m15266d(v.getTop());
            this.f21941C = i2;
            this.f21942D = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo6189a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == m15257k()) {
            m15270c(3);
        } else if (view == this.f21956p.get() && this.f21942D) {
            if (this.f21941C > 0) {
                i2 = m15257k();
            } else if (this.f21951k && m15282a(v, m15258j())) {
                i2 = this.f21954n;
                i3 = 5;
            } else if (this.f21941C == 0) {
                int top2 = v.getTop();
                if (!this.f21959u) {
                    int i4 = this.f21949i;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.f21950j)) {
                            i2 = 0;
                        } else {
                            i2 = this.f21949i;
                            i3 = 6;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.f21950j)) {
                        i2 = this.f21949i;
                        i3 = 6;
                    } else {
                        i2 = this.f21950j;
                        i3 = 4;
                    }
                } else if (Math.abs(top2 - this.f21948h) < Math.abs(top2 - this.f21950j)) {
                    i2 = this.f21948h;
                } else {
                    i2 = this.f21950j;
                    i3 = 4;
                }
            } else {
                i2 = this.f21950j;
                i3 = 4;
            }
            if (this.f21953m.m34369a((View) v, v.getLeft(), i2)) {
                m15270c(2);
                ViewCompat.m35285a(v, new RunnableC3884b(v, i3));
            } else {
                m15270c(i3);
            }
            this.f21942D = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6157a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        return view == this.f21956p.get() && (this.f21952l != 3 || super.mo6157a(coordinatorLayout, (CoordinatorLayout) v, view, f, f2));
    }

    /* renamed from: b */
    public boolean m15276b() {
        return this.f21959u;
    }

    /* renamed from: a */
    public void m15277a(boolean z) {
        if (this.f21959u != z) {
            this.f21959u = z;
            if (this.f21955o != null) {
                m15260h();
            }
            m15270c((!this.f21959u || this.f21952l != 6) ? this.f21952l : 3);
        }
    }

    /* renamed from: a */
    public final void m15283a(int i) {
        WeakReference<V> weakReference;
        V v;
        boolean z = true;
        if (i == -1) {
            if (!this.f21962x) {
                this.f21962x = true;
            }
            z = false;
        } else {
            if (this.f21962x || this.f21961w != i) {
                this.f21962x = false;
                this.f21961w = Math.max(0, i);
                this.f21950j = this.f21954n - i;
            }
            z = false;
        }
        if (z && this.f21952l == 4 && (weakReference = this.f21955o) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    /* renamed from: c */
    public final int m15271c() {
        if (this.f21962x) {
            return -1;
        }
        return this.f21961w;
    }

    /* renamed from: b */
    public void m15272b(boolean z) {
        this.f21951k = z;
    }

    /* renamed from: d */
    public boolean m15267d() {
        return this.f21951k;
    }

    /* renamed from: c */
    public void m15268c(boolean z) {
        this.f21939A = z;
    }

    /* renamed from: e */
    public boolean m15263e() {
        return this.f21939A;
    }

    /* renamed from: a */
    public void m15279a(AbstractC3883a aVar) {
        this.f21943E = aVar;
    }

    /* renamed from: b */
    public final void m15275b(final int i) {
        if (i != this.f21952l) {
            WeakReference<V> weakReference = this.f21955o;
            if (weakReference != null) {
                final V v = weakReference.get();
                if (v != null) {
                    ViewParent parent = v.getParent();
                    if (parent == null || !parent.isLayoutRequested() || !ViewCompat.m35270ai(v)) {
                        m15281a((View) v, i);
                    } else {
                        v.post(new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BottomSheetBehavior.this.m15281a(v, i);
                            }
                        });
                    }
                }
            } else if (i == 4 || i == 3 || i == 6 || (this.f21951k && i == 5)) {
                this.f21952l = i;
            }
        }
    }

    /* renamed from: f */
    public final int m15262f() {
        return this.f21952l;
    }

    /* renamed from: c */
    void m15270c(int i) {
        AbstractC3883a aVar;
        if (this.f21952l != i) {
            this.f21952l = i;
            if (i == 6 || i == 3) {
                m15264d(true);
            } else if (i == 5 || i == 4) {
                m15264d(false);
            }
            V v = this.f21955o.get();
            if (v != null && (aVar = this.f21943E) != null) {
                aVar.mo15248a((View) v, i);
            }
        }
    }

    /* renamed from: h */
    private void m15260h() {
        if (this.f21959u) {
            this.f21950j = Math.max(this.f21954n - this.f21964z, this.f21948h);
        } else {
            this.f21950j = this.f21954n - this.f21964z;
        }
    }

    /* renamed from: i */
    private void m15259i() {
        this.f21957q = -1;
        VelocityTracker velocityTracker = this.f21944F;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21944F = null;
        }
    }

    /* renamed from: a */
    boolean m15282a(View view, float f) {
        if (this.f21939A) {
            return true;
        }
        return view.getTop() >= this.f21950j && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f21950j)) / ((float) this.f21961w) > 0.5f;
    }

    @VisibleForTesting
    /* renamed from: b */
    View m15274b(View view) {
        if (ViewCompat.m35278aa(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View b = m15274b(viewGroup.getChildAt(i));
            if (b != null) {
                return b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private float m15258j() {
        VelocityTracker velocityTracker = this.f21944F;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f21960v);
        return this.f21944F.getYVelocity(this.f21957q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public int m15257k() {
        if (this.f21959u) {
            return this.f21948h;
        }
        return 0;
    }

    /* renamed from: a */
    void m15281a(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f21950j;
        } else if (i == 6) {
            int i4 = this.f21949i;
            if (!this.f21959u || i4 > (i3 = this.f21948h)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = m15257k();
        } else if (!this.f21951k || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f21954n;
        }
        if (this.f21953m.m34369a(view, view.getLeft(), i2)) {
            m15270c(2);
            ViewCompat.m35285a(view, new RunnableC3884b(view, i));
            return;
        }
        m15270c(i);
    }

    /* renamed from: d */
    void m15266d(int i) {
        AbstractC3883a aVar;
        V v = this.f21955o.get();
        if (v != null && (aVar = this.f21943E) != null) {
            int i2 = this.f21950j;
            if (i > i2) {
                aVar.mo15249a(v, (i2 - i) / (this.f21954n - i2));
            } else {
                aVar.mo15249a(v, (i2 - i) / (i2 - m15257k()));
            }
        }
    }

    @VisibleForTesting
    /* renamed from: g */
    int m15261g() {
        return this.f21963y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public class RunnableC3884b implements Runnable {

        /* renamed from: b */
        private final View f21971b;

        /* renamed from: c */
        private final int f21972c;

        RunnableC3884b(View view, int i) {
            this.f21971b = view;
            this.f21972c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BottomSheetBehavior.this.f21953m == null || !BottomSheetBehavior.this.f21953m.m34364a(true)) {
                BottomSheetBehavior.this.m15270c(this.f21972c);
            } else {
                ViewCompat.m35285a(this.f21971b, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.SavedState.1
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
        final int f21969a;

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21969a = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.f21969a = i;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f21969a);
        }
    }

    /* renamed from: c */
    public static <V extends View> BottomSheetBehavior<V> m15269c(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0324c) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) layoutParams).m36538b();
            if (b instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) b;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* renamed from: d */
    private void m15264d(boolean z) {
        WeakReference<V> weakReference = this.f21955o;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z) {
                    if (this.f21946H == null) {
                        this.f21946H = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.f21955o.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.f21946H;
                            if (map != null && map.containsKey(childAt)) {
                                ViewCompat.m35228e(childAt, this.f21946H.get(childAt).intValue());
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 16) {
                                this.f21946H.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            ViewCompat.m35228e(childAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.f21946H = null;
                }
            }
        }
    }
}
