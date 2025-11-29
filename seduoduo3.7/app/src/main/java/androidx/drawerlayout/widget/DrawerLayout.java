package androidx.drawerlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: a */
    public static final int[] f3910a = {16843828};

    /* renamed from: b */
    public static final int[] f3911b = {16842931};

    /* renamed from: c */
    public static final boolean f3912c;

    /* renamed from: d */
    public static final boolean f3913d;

    /* renamed from: A */
    public float f3914A;

    /* renamed from: B */
    public Drawable f3915B;

    /* renamed from: C */
    public Drawable f3916C;

    /* renamed from: D */
    public Drawable f3917D;

    /* renamed from: E */
    public CharSequence f3918E;

    /* renamed from: F */
    public CharSequence f3919F;

    /* renamed from: G */
    public Object f3920G;

    /* renamed from: H */
    public boolean f3921H;

    /* renamed from: I */
    public Drawable f3922I;

    /* renamed from: J */
    public Drawable f3923J;

    /* renamed from: K */
    public Drawable f3924K;

    /* renamed from: L */
    public Drawable f3925L;

    /* renamed from: M */
    public final ArrayList<View> f3926M;

    /* renamed from: N */
    public Rect f3927N;

    /* renamed from: O */
    public Matrix f3928O;

    /* renamed from: e */
    public final ChildAccessibilityDelegate f3929e;

    /* renamed from: f */
    public float f3930f;

    /* renamed from: g */
    public int f3931g;

    /* renamed from: h */
    public int f3932h;

    /* renamed from: i */
    public float f3933i;

    /* renamed from: j */
    public Paint f3934j;

    /* renamed from: k */
    public final ViewDragHelper f3935k;

    /* renamed from: l */
    public final ViewDragHelper f3936l;

    /* renamed from: m */
    public final ViewDragCallback f3937m;

    /* renamed from: n */
    public final ViewDragCallback f3938n;

    /* renamed from: o */
    public int f3939o;

    /* renamed from: p */
    public boolean f3940p;

    /* renamed from: q */
    public boolean f3941q;

    /* renamed from: r */
    public int f3942r;

    /* renamed from: s */
    public int f3943s;

    /* renamed from: t */
    public int f3944t;

    /* renamed from: u */
    public int f3945u;

    /* renamed from: v */
    public boolean f3946v;

    /* renamed from: w */
    public boolean f3947w;
    @Nullable

    /* renamed from: x */
    public DrawerListener f3948x;

    /* renamed from: y */
    public List<DrawerListener> f3949y;

    /* renamed from: z */
    public float f3950z;

    /* loaded from: classes.dex */
    static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo19505a(view, accessibilityNodeInfoCompat);
            if (!DrawerLayout.m39009h(view)) {
                accessibilityNodeInfoCompat.m39387f((View) null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface DrawerListener {
        /* renamed from: a */
        void mo38276a(int i);

        /* renamed from: a */
        void mo38275a(@NonNull View view);

        /* renamed from: a */
        void mo38274a(@NonNull View view, float f);

        /* renamed from: b */
        void mo38272b(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static abstract class SimpleDrawerListener implements DrawerListener {
        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* renamed from: a */
        public void mo38276a(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* renamed from: a */
        public void mo38275a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* renamed from: a */
        public void mo38274a(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* renamed from: b */
        public void mo38272b(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ViewDragCallback extends ViewDragHelper.Callback {

        /* renamed from: a */
        public final int f3961a;

        /* renamed from: b */
        public ViewDragHelper f3962b;

        /* renamed from: c */
        public final Runnable f3963c = new Runnable() { // from class: androidx.drawerlayout.widget.DrawerLayout.ViewDragCallback.1
            @Override // java.lang.Runnable
            public void run() {
                ViewDragCallback.this.m38998b();
            }
        };

        public ViewDragCallback(int i) {
            this.f3961a = i;
        }

        /* renamed from: a */
        public void m38999a(ViewDragHelper viewDragHelper) {
            this.f3962b = viewDragHelper;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public boolean mo38997b(int i) {
            return false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public boolean mo21447b(View view, int i) {
            return DrawerLayout.this.m39005k(view) && DrawerLayout.this.m39040a(view, this.f3961a) && DrawerLayout.this.m39020d(view) == 0;
        }

        /* renamed from: c */
        public void m38995c() {
            DrawerLayout.this.removeCallbacks(this.f3963c);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21449a(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.m39040a(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m39024c(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: c */
        public void mo21445c(int i) {
            DrawerLayout.this.m39046a(this.f3961a, i, this.f3962b.m39062d());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public void mo38996b(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f3963c, 160L);
        }

        /* renamed from: b */
        public void m38998b() {
            View view;
            int i;
            int e = this.f3962b.m39059e();
            int i2 = 0;
            boolean z = this.f3961a == 3;
            if (z) {
                view = DrawerLayout.this.m39034b(3);
                if (view != null) {
                    i2 = -view.getWidth();
                }
                i = i2 + e;
            } else {
                view = DrawerLayout.this.m39034b(5);
                i = DrawerLayout.this.getWidth() - e;
            }
            if (view == null) {
                return;
            }
            if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.m39020d(view) == 0) {
                this.f3962b.m39067b(view, i, view.getTop());
                ((LayoutParams) view.getLayoutParams()).f3954c = true;
                DrawerLayout.this.invalidate();
                m39000a();
                DrawerLayout.this.m39050a();
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21597a(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f3954c = false;
            m39000a();
        }

        /* renamed from: a */
        public final void m39000a() {
            int i = 3;
            if (this.f3961a == 3) {
                i = 5;
            }
            View b = DrawerLayout.this.m39034b(i);
            if (b != null) {
                DrawerLayout.this.m39042a(b);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21451a(View view, float f, float f2) {
            int i;
            float f3 = DrawerLayout.this.m39014f(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m39040a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && f3 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f3962b.m39057e(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public int mo21446b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo36770a(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = DrawerLayout.this.m39034b(3);
            } else {
                view = DrawerLayout.this.m39034b(5);
            }
            if (view != null && DrawerLayout.this.m39020d(view) == 0) {
                this.f3962b.m39082a(view, i2);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21599a(View view) {
            if (DrawerLayout.this.m39005k(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21450a(View view, int i, int i2) {
            if (DrawerLayout.this.m39040a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }
    }

    static {
        boolean z = true;
        f3912c = Build.VERSION.SDK_INT >= 19;
        if (Build.VERSION.SDK_INT < 21) {
            z = false;
        }
        f3913d = z;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m39037a(Object obj, boolean z) {
        this.f3920G = obj;
        this.f3921H = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!m39005k(childAt)) {
                    this.f3926M.add(childAt);
                } else if (m39006j(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.f3926M.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.f3926M.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.f3926M.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m39027c() != null || m39005k(view)) {
            ViewCompat.m39602h(view, 4);
        } else {
            ViewCompat.m39602h(view, 1);
        }
        if (!f3912c) {
            ViewCompat.m39642a(view, this.f3929e);
        }
    }

    /* renamed from: b */
    public void m39028b(@NonNull DrawerListener drawerListener) {
        List<DrawerListener> list;
        if (drawerListener != null && (list = this.f3949y) != null) {
            list.remove(drawerListener);
        }
    }

    /* renamed from: c */
    public int m39026c(int i) {
        int r = ViewCompat.m39591r(this);
        if (i == 3) {
            int i2 = this.f3942r;
            if (i2 != 3) {
                return i2;
            }
            int i3 = r == 0 ? this.f3944t : this.f3945u;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.f3943s;
            if (i4 != 3) {
                return i4;
            }
            int i5 = r == 0 ? this.f3945u : this.f3944t;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.f3944t;
            if (i6 != 3) {
                return i6;
            }
            int i7 = r == 0 ? this.f3942r : this.f3943s;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.f3945u;
            if (i8 != 3) {
                return i8;
            }
            int i9 = r == 0 ? this.f3943s : this.f3942r;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((LayoutParams) getChildAt(i).getLayoutParams()).f3953b);
        }
        this.f3933i = f;
        boolean a = this.f3935k.m39077a(true);
        boolean a2 = this.f3936l.m39077a(true);
        if (a || a2) {
            ViewCompat.m39662O(this);
        }
    }

    /* renamed from: d */
    public int m39020d(@NonNull View view) {
        if (m39005k(view)) {
            return m39026c(((LayoutParams) view.getLayoutParams()).f3952a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f3933i <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m39049a(x, y, childAt) && !m39007i(childAt) && m39043a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean i2 = m39007i(view);
        int width = getWidth();
        int save = canvas.save();
        int i3 = 0;
        if (i2) {
            int childCount = getChildCount();
            i = width;
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != view && childAt.getVisibility() == 0 && m39011g(childAt) && m39005k(childAt) && childAt.getHeight() >= height) {
                    if (m39040a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i4) {
                            i4 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < i) {
                            i = left;
                        }
                    }
                }
            }
            canvas.clipRect(i4, 0, i, getHeight());
            i3 = i4;
        } else {
            i = width;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.f3933i;
        if (f > 0.0f && i2) {
            int i6 = this.f3932h;
            this.f3934j.setColor((i6 & 16777215) | (((int) ((((-16777216) & i6) >>> 24) * f)) << 24));
            canvas.drawRect(i3, 0.0f, i, getHeight(), this.f3934j);
        } else if (this.f3916C != null && m39040a(view, 3)) {
            int intrinsicWidth = this.f3916C.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f3935k.m39059e(), 1.0f));
            this.f3916C.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f3916C.setAlpha((int) (max * 255.0f));
            this.f3916C.draw(canvas);
        } else if (this.f3917D != null && m39040a(view, 5)) {
            int intrinsicWidth2 = this.f3917D.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f3936l.m39059e(), 1.0f));
            this.f3917D.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f3917D.setAlpha((int) (max2 * 255.0f));
            this.f3917D.draw(canvas);
        }
        return drawChild;
    }

    /* renamed from: e */
    public int m39017e(View view) {
        return GravityCompat.m39734a(((LayoutParams) view.getLayoutParams()).f3952a, ViewCompat.m39591r(this));
    }

    /* renamed from: f */
    public float m39014f(View view) {
        return ((LayoutParams) view.getLayoutParams()).f3953b;
    }

    /* renamed from: g */
    public final Drawable m39013g() {
        int r = ViewCompat.m39591r(this);
        if (r == 0) {
            Drawable drawable = this.f3922I;
            if (drawable != null) {
                m39044a(drawable, r);
                return this.f3922I;
            }
        } else {
            Drawable drawable2 = this.f3923J;
            if (drawable2 != null) {
                m39044a(drawable2, r);
                return this.f3923J;
            }
        }
        return this.f3924K;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (f3913d) {
            return this.f3930f;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3915B;
    }

    /* renamed from: h */
    public final Drawable m39010h() {
        int r = ViewCompat.m39591r(this);
        if (r == 0) {
            Drawable drawable = this.f3923J;
            if (drawable != null) {
                m39044a(drawable, r);
                return this.f3923J;
            }
        } else {
            Drawable drawable2 = this.f3922I;
            if (drawable2 != null) {
                m39044a(drawable2, r);
                return this.f3922I;
            }
        }
        return this.f3925L;
    }

    /* renamed from: i */
    public final void m39008i() {
        if (!f3913d) {
            this.f3916C = m39013g();
            this.f3917D = m39010h();
        }
    }

    /* renamed from: j */
    public boolean m39006j(@NonNull View view) {
        if (m39005k(view)) {
            return (((LayoutParams) view.getLayoutParams()).f3955d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: k */
    public boolean m39005k(View view) {
        int a = GravityCompat.m39734a(((LayoutParams) view.getLayoutParams()).f3952a, ViewCompat.m39591r(view));
        return ((a & 3) == 0 && (a & 5) == 0) ? false : true;
    }

    /* renamed from: l */
    public boolean m39004l(@NonNull View view) {
        if (m39005k(view)) {
            return ((LayoutParams) view.getLayoutParams()).f3953b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: m */
    public void m39003m(@NonNull View view) {
        m39029b(view, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3941q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3941q = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (this.f3921H && this.f3915B != null) {
            int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.f3920G) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
            if (systemWindowInsetTop > 0) {
                this.f3915B.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.f3915B.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.widget.ViewDragHelper r1 = r6.f3935k
            boolean r1 = r1.m39063c(r7)
            androidx.customview.widget.ViewDragHelper r2 = r6.f3936l
            boolean r2 = r2.m39063c(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L38
        L1e:
            androidx.customview.widget.ViewDragHelper r7 = r6.f3935k
            boolean r7 = r7.m39088a(r4)
            if (r7 == 0) goto L38
            androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback r7 = r6.f3937m
            r7.m38995c()
            androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback r7 = r6.f3938n
            r7.m38995c()
            goto L38
        L31:
            r6.m39036a(r2)
            r6.f3946v = r3
            r6.f3947w = r3
        L38:
            r7 = 0
            goto L64
        L3a:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f3950z = r0
            r6.f3914A = r7
            float r4 = r6.f3933i
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5f
            androidx.customview.widget.ViewDragHelper r4 = r6.f3935k
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.m39072b(r0, r7)
            if (r7 == 0) goto L5f
            boolean r7 = r6.m39007i(r7)
            if (r7 == 0) goto L5f
            r7 = 1
            goto L60
        L5f:
            r7 = 0
        L60:
            r6.f3946v = r3
            r6.f3947w = r3
        L64:
            if (r1 != 0) goto L74
            if (r7 != 0) goto L74
            boolean r7 = r6.m39019e()
            if (r7 != 0) goto L74
            boolean r7 = r6.f3947w
            if (r7 == 0) goto L73
            goto L74
        L73:
            r2 = 0
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m39016f()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View d = m39022d();
        if (d != null && m39020d(d) == 0) {
            m39035b();
        }
        return d != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        this.f3940p = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m39007i(childAt)) {
                    int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i9, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i9, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m39040a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f3953b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i7 - i6) / f3;
                        i5 = i7 - ((int) (layoutParams.f3953b * f3));
                    }
                    boolean z2 = f != layoutParams.f3953b;
                    int i10 = layoutParams.f3952a & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i14 > i11 - i15) {
                                i12 = (i11 - i15) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z2) {
                        m39024c(childAt, f);
                    }
                    int i18 = layoutParams.f3953b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
        }
        this.f3940p = false;
        this.f3941q = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode != Integer.MIN_VALUE && mode == 0) {
                    size = 300;
                }
                if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.f3920G != null && ViewCompat.m39594o(this);
        int r = ViewCompat.m39591r(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int a = GravityCompat.m39734a(layoutParams.f3952a, r);
                    if (ViewCompat.m39594o(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f3920G;
                            if (a == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (a == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f3920G;
                        if (a == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (a == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m39007i(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
                } else if (m39005k(childAt)) {
                    if (f3913d) {
                        float m = ViewCompat.m39596m(childAt);
                        float f = this.f3930f;
                        if (m != f) {
                            ViewCompat.m39654a(childAt, f);
                        }
                    }
                    int e = m39017e(childAt) & 7;
                    boolean z4 = e == 3;
                    if ((!z4 || !z2) && (z4 || !z3)) {
                        if (z4) {
                            z2 = true;
                        } else {
                            z3 = true;
                        }
                        childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f3931g + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                        i4++;
                        i3 = 0;
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m39018e(e) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            i4++;
            i3 = 0;
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View b;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        int i = savedState.f3956c;
        if (!(i == 0 || (b = m39034b(i)) == null)) {
            m39003m(b);
        }
        int i2 = savedState.f3957d;
        if (i2 != 3) {
            m39047a(i2, 3);
        }
        int i3 = savedState.f3958e;
        if (i3 != 3) {
            m39047a(i3, 5);
        }
        int i4 = savedState.f3959f;
        if (i4 != 3) {
            m39047a(i4, 8388611);
        }
        int i5 = savedState.f3960g;
        if (i5 != 3) {
            m39047a(i5, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m39008i();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = true;
            boolean z2 = layoutParams.f3955d == 1;
            if (layoutParams.f3955d != 2) {
                z = false;
            }
            if (z2 || z) {
                savedState.f3956c = layoutParams.f3952a;
                break;
            }
        }
        savedState.f3957d = this.f3942r;
        savedState.f3958e = this.f3943s;
        savedState.f3959f = this.f3944t;
        savedState.f3960g = this.f3945u;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View c;
        this.f3935k.m39084a(motionEvent);
        this.f3936l.m39084a(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f3950z = x;
            this.f3914A = y;
            this.f3946v = false;
            this.f3947w = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            View b = this.f3935k.m39072b((int) x2, (int) y2);
            if (b != null && m39007i(b)) {
                float f = x2 - this.f3950z;
                float f2 = y2 - this.f3914A;
                int f3 = this.f3935k.m39056f();
                if (!((f * f) + (f2 * f2) >= f3 * f3 || (c = m39027c()) == null || m39020d(c) == 2)) {
                    z = false;
                    m39036a(z);
                    this.f3946v = false;
                }
            }
            z = true;
            m39036a(z);
            this.f3946v = false;
        } else if (action == 3) {
            m39036a(true);
            this.f3946v = false;
            this.f3947w = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f3946v = z;
        if (z) {
            m39036a(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f3940p) {
            super.requestLayout();
        }
    }

    public void setDrawerElevation(float f) {
        this.f3930f = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m39005k(childAt)) {
                ViewCompat.m39654a(childAt, this.f3930f);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(DrawerListener drawerListener) {
        DrawerListener drawerListener2 = this.f3948x;
        if (drawerListener2 != null) {
            m39028b(drawerListener2);
        }
        if (drawerListener != null) {
            m39038a(drawerListener);
        }
        this.f3948x = drawerListener;
    }

    public void setDrawerLockMode(int i) {
        m39047a(i, 3);
        m39047a(i, 5);
    }

    public void setScrimColor(@ColorInt int i) {
        this.f3932h = i;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f3915B = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        this.f3915B = new ColorDrawable(i);
        invalidate();
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public boolean m39015f(int i) {
        View b = m39034b(i);
        if (b != null) {
            return m39004l(b);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3929e = new ChildAccessibilityDelegate();
        this.f3932h = -1728053248;
        this.f3934j = new Paint();
        this.f3941q = true;
        this.f3942r = 3;
        this.f3943s = 3;
        this.f3944t = 3;
        this.f3945u = 3;
        this.f3922I = null;
        this.f3923J = null;
        this.f3924K = null;
        this.f3925L = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f3931g = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        this.f3937m = new ViewDragCallback(3);
        this.f3938n = new ViewDragCallback(5);
        this.f3935k = ViewDragHelper.m39079a(this, 1.0f, this.f3937m);
        this.f3935k.m39053g(1);
        this.f3935k.m39075b(f2);
        this.f3937m.m38999a(this.f3935k);
        this.f3936l = ViewDragHelper.m39079a(this, 1.0f, this.f3938n);
        this.f3936l.m39053g(2);
        this.f3936l.m39075b(f2);
        this.f3938n.m38999a(this.f3936l);
        setFocusableInTouchMode(true);
        ViewCompat.m39602h(this, 1);
        ViewCompat.m39642a(this, new AccessibilityDelegate());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.m39594o(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.drawerlayout.widget.DrawerLayout.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        ((DrawerLayout) view).m39037a(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
                setSystemUiVisibility(1280);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f3910a);
                try {
                    this.f3915B = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.f3915B = null;
            }
        }
        this.f3930f = f * 10.0f;
        this.f3926M = new ArrayList<>();
    }

    /* renamed from: e */
    public static String m39018e(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: b */
    public final MotionEvent m39032b(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f3928O == null) {
                this.f3928O = new Matrix();
            }
            matrix.invert(this.f3928O);
            obtain.transform(this.f3928O);
        }
        return obtain;
    }

    public void setStatusBarBackground(int i) {
        this.f3915B = i != 0 ? ContextCompat.m40140c(getContext(), i) : null;
        invalidate();
    }

    /* renamed from: e */
    public final boolean m39019e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f3954c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m39016f() {
        return m39022d() != null;
    }

    /* renamed from: i */
    public boolean m39007i(View view) {
        return ((LayoutParams) view.getLayoutParams()).f3952a == 0;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f3952a;

        /* renamed from: b */
        public float f3953b;

        /* renamed from: c */
        public boolean f3954c;

        /* renamed from: d */
        public int f3955d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3952a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f3911b);
            this.f3952a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f3952a = 0;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f3952a = 0;
            this.f3952a = layoutParams.f3952a;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3952a = 0;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3952a = 0;
        }
    }

    /* renamed from: a */
    public void m39038a(@NonNull DrawerListener drawerListener) {
        if (drawerListener != null) {
            if (this.f3949y == null) {
                this.f3949y = new ArrayList();
            }
            this.f3949y.add(drawerListener);
        }
    }

    @Nullable
    /* renamed from: d */
    public CharSequence m39021d(int i) {
        int a = GravityCompat.m39734a(i, ViewCompat.m39591r(this));
        if (a == 3) {
            return this.f3918E;
        }
        if (a == 5) {
            return this.f3919F;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.drawerlayout.widget.DrawerLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public int f3956c;

        /* renamed from: d */
        public int f3957d;

        /* renamed from: e */
        public int f3958e;

        /* renamed from: f */
        public int f3959f;

        /* renamed from: g */
        public int f3960g;

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3956c = 0;
            this.f3956c = parcel.readInt();
            this.f3957d = parcel.readInt();
            this.f3958e = parcel.readInt();
            this.f3959f = parcel.readInt();
            this.f3960g = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3956c);
            parcel.writeInt(this.f3957d);
            parcel.writeInt(this.f3958e);
            parcel.writeInt(this.f3959f);
            parcel.writeInt(this.f3960g);
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.f3956c = 0;
        }
    }

    /* renamed from: a */
    public void m39047a(int i, int i2) {
        View b;
        int a = GravityCompat.m39734a(i2, ViewCompat.m39591r(this));
        if (i2 == 3) {
            this.f3942r = i;
        } else if (i2 == 5) {
            this.f3943s = i;
        } else if (i2 == 8388611) {
            this.f3944t = i;
        } else if (i2 == 8388613) {
            this.f3945u = i;
        }
        if (i != 0) {
            (a == 3 ? this.f3935k : this.f3936l).m39076b();
        }
        if (i == 1) {
            View b2 = m39034b(a);
            if (b2 != null) {
                m39042a(b2);
            }
        } else if (i == 2 && (b = m39034b(a)) != null) {
            m39003m(b);
        }
    }

    /* renamed from: g */
    public static boolean m39011g(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: h */
    public static boolean m39009h(View view) {
        return (ViewCompat.m39593p(view) == 4 || ViewCompat.m39593p(view) == 2) ? false : true;
    }

    /* renamed from: d */
    public View m39022d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m39005k(childAt) && m39004l(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m39025c(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f3955d & 1) == 0) {
            layoutParams.f3955d = 1;
            List<DrawerListener> list = this.f3949y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3949y.get(size).mo38275a(view);
                }
            }
            m39023c(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: g */
    public void m39012g(int i) {
        m39033b(i, true);
    }

    /* renamed from: b */
    public void m39031b(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f3955d & 1) == 1) {
            layoutParams.f3955d = 0;
            List<DrawerListener> list = this.f3949y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3949y.get(size).mo38272b(view);
                }
            }
            m39023c(view, false);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    /* loaded from: classes.dex */
    class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final Rect f3951d = new Rect();

        public AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (DrawerLayout.f3912c) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
            } else {
                AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m39421a(accessibilityNodeInfoCompat);
                super.mo19505a(view, a);
                accessibilityNodeInfoCompat.m39383g(view);
                ViewParent y = ViewCompat.m39584y(view);
                if (y instanceof View) {
                    accessibilityNodeInfoCompat.m39387f((View) y);
                }
                m39001a(accessibilityNodeInfoCompat, a);
                a.m39435A();
                m39002a(accessibilityNodeInfoCompat, (ViewGroup) view);
            }
            accessibilityNodeInfoCompat.m39409b((CharSequence) DrawerLayout.class.getName());
            accessibilityNodeInfoCompat.m39377h(false);
            accessibilityNodeInfoCompat.m39374i(false);
            accessibilityNodeInfoCompat.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3718a);
            accessibilityNodeInfoCompat.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3719b);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: b */
        public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
            super.mo20675b(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo37187a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo37187a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View d = DrawerLayout.this.m39022d();
            if (d == null) {
                return true;
            }
            CharSequence d2 = DrawerLayout.this.m39021d(DrawerLayout.this.m39017e(d));
            if (d2 == null) {
                return true;
            }
            text.add(d2);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo36773a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f3912c || DrawerLayout.m39009h(view)) {
                return super.mo36773a(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        public final void m39002a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m39009h(childAt)) {
                    accessibilityNodeInfoCompat.m39426a(childAt);
                }
            }
        }

        /* renamed from: a */
        public final void m39001a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f3951d;
            accessibilityNodeInfoCompat2.m39429a(rect);
            accessibilityNodeInfoCompat.m39404c(rect);
            accessibilityNodeInfoCompat2.m39413b(rect);
            accessibilityNodeInfoCompat.m39397d(rect);
            accessibilityNodeInfoCompat.m39359p(accessibilityNodeInfoCompat2.m39350y());
            accessibilityNodeInfoCompat.m39386f(accessibilityNodeInfoCompat2.m39376i());
            accessibilityNodeInfoCompat.m39409b(accessibilityNodeInfoCompat2.m39393e());
            accessibilityNodeInfoCompat.m39401c(accessibilityNodeInfoCompat2.m39388f());
            accessibilityNodeInfoCompat.m39381g(accessibilityNodeInfoCompat2.m39358q());
            accessibilityNodeInfoCompat.m39389e(accessibilityNodeInfoCompat2.m39360p());
            accessibilityNodeInfoCompat.m39377h(accessibilityNodeInfoCompat2.m39357r());
            accessibilityNodeInfoCompat.m39374i(accessibilityNodeInfoCompat2.m39356s());
            accessibilityNodeInfoCompat.m39416a(accessibilityNodeInfoCompat2.m39366m());
            accessibilityNodeInfoCompat.m39363n(accessibilityNodeInfoCompat2.m39352w());
            accessibilityNodeInfoCompat.m39369k(accessibilityNodeInfoCompat2.m39355t());
            accessibilityNodeInfoCompat.m39432a(accessibilityNodeInfoCompat2.m39406c());
        }
    }

    /* renamed from: c */
    public final void m39023c(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m39005k(childAt)) && (!z || childAt != view)) {
                ViewCompat.m39602h(childAt, 4);
            } else {
                ViewCompat.m39602h(childAt, 1);
            }
        }
    }

    /* renamed from: a */
    public final boolean m39049a(float f, float f2, View view) {
        if (this.f3927N == null) {
            this.f3927N = new Rect();
        }
        view.getHitRect(this.f3927N);
        return this.f3927N.contains((int) f, (int) f2);
    }

    /* renamed from: b */
    public void m39030b(View view, float f) {
        float f2 = m39014f(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (f2 * width));
        if (!m39040a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m39024c(view, f);
    }

    /* renamed from: a */
    public final boolean m39043a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent b = m39032b(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(b);
            b.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    /* renamed from: c */
    public void m39024c(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f != layoutParams.f3953b) {
            layoutParams.f3953b = f;
            m39041a(view, f);
        }
    }

    /* renamed from: b */
    public View m39034b(int i) {
        int a = GravityCompat.m39734a(i, ViewCompat.m39591r(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m39017e(childAt) & 7) == a) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    public View m39027c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f3955d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m39035b() {
        m39036a(false);
    }

    /* renamed from: a */
    public void m39046a(int i, int i2, View view) {
        int g = this.f3935k.m39054g();
        int g2 = this.f3936l.m39054g();
        int i3 = 2;
        if (g == 1 || g2 == 1) {
            i3 = 1;
        } else if (!(g == 2 || g2 == 2)) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f = ((LayoutParams) view.getLayoutParams()).f3953b;
            if (f == 0.0f) {
                m39031b(view);
            } else if (f == 1.0f) {
                m39025c(view);
            }
        }
        if (i3 != this.f3939o) {
            this.f3939o = i3;
            List<DrawerListener> list = this.f3949y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3949y.get(size).mo38276a(i3);
                }
            }
        }
    }

    /* renamed from: b */
    public void m39029b(@NonNull View view, boolean z) {
        if (m39005k(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f3941q) {
                layoutParams.f3953b = 1.0f;
                layoutParams.f3955d = 1;
                m39023c(view, true);
            } else if (z) {
                layoutParams.f3955d |= 2;
                if (m39040a(view, 3)) {
                    this.f3935k.m39067b(view, 0, view.getTop());
                } else {
                    this.f3936l.m39067b(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                m39030b(view, 1.0f);
                m39046a(layoutParams.f3952a, 0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: a */
    public void m39041a(View view, float f) {
        List<DrawerListener> list = this.f3949y;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3949y.get(size).mo38274a(view, f);
            }
        }
    }

    /* renamed from: a */
    public boolean m39040a(View view, int i) {
        return (m39017e(view) & i) == i;
    }

    /* renamed from: a */
    public final boolean m39044a(Drawable drawable, int i) {
        if (drawable == null || !DrawableCompat.m39956f(drawable)) {
            return false;
        }
        DrawableCompat.m39968a(drawable, i);
        return true;
    }

    /* renamed from: a */
    public void m39036a(boolean z) {
        boolean z2;
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m39005k(childAt) && (!z || layoutParams.f3954c)) {
                int width = childAt.getWidth();
                if (m39040a(childAt, 3)) {
                    z2 = this.f3935k.m39067b(childAt, -width, childAt.getTop());
                } else {
                    z2 = this.f3936l.m39067b(childAt, getWidth(), childAt.getTop());
                }
                z3 |= z2;
                layoutParams.f3954c = false;
            }
        }
        this.f3937m.m38995c();
        this.f3938n.m38995c();
        if (z3) {
            invalidate();
        }
    }

    /* renamed from: b */
    public void m39033b(int i, boolean z) {
        View b = m39034b(i);
        if (b != null) {
            m39029b(b, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m39018e(i));
    }

    /* renamed from: a */
    public void m39042a(@NonNull View view) {
        m39039a(view, true);
    }

    /* renamed from: a */
    public void m39039a(@NonNull View view, boolean z) {
        if (m39005k(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f3941q) {
                layoutParams.f3953b = 0.0f;
                layoutParams.f3955d = 0;
            } else if (z) {
                layoutParams.f3955d |= 4;
                if (m39040a(view, 3)) {
                    this.f3935k.m39067b(view, -view.getWidth(), view.getTop());
                } else {
                    this.f3936l.m39067b(view, getWidth(), view.getTop());
                }
            } else {
                m39030b(view, 0.0f);
                m39046a(layoutParams.f3952a, 0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: a */
    public void m39048a(int i) {
        m39045a(i, true);
    }

    /* renamed from: a */
    public void m39045a(int i, boolean z) {
        View b = m39034b(i);
        if (b != null) {
            m39039a(b, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m39018e(i));
    }

    /* renamed from: a */
    public void m39050a() {
        if (!this.f3947w) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f3947w = true;
        }
    }
}
