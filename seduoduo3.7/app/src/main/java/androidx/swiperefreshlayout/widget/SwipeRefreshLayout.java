package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ListViewCompat;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {

    /* renamed from: a */
    public static final String f5873a = "SwipeRefreshLayout";

    /* renamed from: b */
    public static final int[] f5874b = {16842766};

    /* renamed from: A */
    public int f5875A;

    /* renamed from: B */
    public int f5876B;

    /* renamed from: C */
    public int f5877C;

    /* renamed from: D */
    public CircularProgressDrawable f5878D;

    /* renamed from: E */
    public Animation f5879E;

    /* renamed from: F */
    public Animation f5880F;

    /* renamed from: G */
    public Animation f5881G;

    /* renamed from: H */
    public Animation f5882H;

    /* renamed from: I */
    public Animation f5883I;

    /* renamed from: J */
    public boolean f5884J;

    /* renamed from: K */
    public int f5885K;

    /* renamed from: L */
    public boolean f5886L;

    /* renamed from: M */
    public OnChildScrollUpCallback f5887M;

    /* renamed from: N */
    public Animation.AnimationListener f5888N;

    /* renamed from: O */
    public final Animation f5889O;

    /* renamed from: P */
    public final Animation f5890P;

    /* renamed from: c */
    public View f5891c;

    /* renamed from: d */
    public OnRefreshListener f5892d;

    /* renamed from: e */
    public boolean f5893e;

    /* renamed from: f */
    public int f5894f;

    /* renamed from: g */
    public float f5895g;

    /* renamed from: h */
    public float f5896h;

    /* renamed from: i */
    public final NestedScrollingParentHelper f5897i;

    /* renamed from: j */
    public final NestedScrollingChildHelper f5898j;

    /* renamed from: k */
    public final int[] f5899k;

    /* renamed from: l */
    public final int[] f5900l;

    /* renamed from: m */
    public boolean f5901m;

    /* renamed from: n */
    public int f5902n;

    /* renamed from: o */
    public int f5903o;

    /* renamed from: p */
    public float f5904p;

    /* renamed from: q */
    public float f5905q;

    /* renamed from: r */
    public boolean f5906r;

    /* renamed from: s */
    public int f5907s;

    /* renamed from: t */
    public boolean f5908t;

    /* renamed from: u */
    public boolean f5909u;

    /* renamed from: v */
    public final DecelerateInterpolator f5910v;

    /* renamed from: w */
    public CircleImageView f5911w;

    /* renamed from: x */
    public int f5912x;

    /* renamed from: y */
    public int f5913y;

    /* renamed from: z */
    public float f5914z;

    /* loaded from: classes.dex */
    public interface OnChildScrollUpCallback {
        /* renamed from: a */
        boolean m36660a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    /* loaded from: classes.dex */
    public interface OnRefreshListener {
        /* renamed from: a */
        void mo10727a();
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    private void setColorViewAlpha(int i) {
        this.f5911w.getBackground().setAlpha(i);
        this.f5878D.setAlpha(i);
    }

    /* renamed from: a */
    public final void m36672a(boolean z, boolean z2) {
        if (this.f5893e != z) {
            this.f5884J = z2;
            m36667c();
            this.f5893e = z;
            if (this.f5893e) {
                m36676a(this.f5903o, this.f5888N);
            } else {
                m36674a(this.f5888N);
            }
        }
    }

    /* renamed from: b */
    public final void m36671b() {
        this.f5911w = new CircleImageView(getContext(), -328966);
        this.f5878D = new CircularProgressDrawable(getContext());
        this.f5878D.m36713a(1);
        this.f5911w.setImageDrawable(this.f5878D);
        this.f5911w.setVisibility(8);
        addView(this.f5911w);
    }

    /* renamed from: c */
    public final void m36667c() {
        if (this.f5891c == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f5911w)) {
                    this.f5891c = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public void m36664d() {
        this.f5911w.clearAnimation();
        this.f5878D.stop();
        this.f5911w.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f5908t) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f5875A - this.f5903o);
        }
        this.f5903o = this.f5911w.getTop();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f5898j.m39703a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f5898j.m39704a(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f5898j.m39698a(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f5898j.m39700a(i, i2, i3, i4, iArr);
    }

    /* renamed from: e */
    public final void m36662e() {
        this.f5882H = m36677a(this.f5878D.getAlpha(), 255);
    }

    /* renamed from: f */
    public final void m36661f() {
        this.f5881G = m36677a(this.f5878D.getAlpha(), 76);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f5912x;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f5897i.m39687a();
    }

    public int getProgressCircleDiameter() {
        return this.f5885K;
    }

    public int getProgressViewEndOffset() {
        return this.f5876B;
    }

    public int getProgressViewStartOffset() {
        return this.f5875A;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f5898j.m39694b();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f5898j.m39691c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m36664d();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m36667c();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5909u && actionMasked == 0) {
            this.f5909u = false;
        }
        if (!isEnabled() || this.f5909u || m36679a() || this.f5893e || this.f5901m) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f5907s;
                    if (i == -1) {
                        Log.e(f5873a, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m36663d(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m36675a(motionEvent);
                    }
                }
            }
            this.f5906r = false;
            this.f5907s = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f5875A - this.f5911w.getTop());
            this.f5907s = motionEvent.getPointerId(0);
            this.f5906r = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f5907s);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f5905q = motionEvent.getY(findPointerIndex2);
        }
        return this.f5906r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f5891c == null) {
                m36667c();
            }
            View view = this.f5891c;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f5911w.getMeasuredWidth();
                int measuredHeight2 = this.f5911w.getMeasuredHeight();
                int i5 = measuredWidth / 2;
                int i6 = measuredWidth2 / 2;
                int i7 = this.f5903o;
                this.f5911w.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f5891c == null) {
            m36667c();
        }
        View view = this.f5891c;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            this.f5911w.measure(View.MeasureSpec.makeMeasureSpec(this.f5885K, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(this.f5885K, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
            this.f5912x = -1;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) == this.f5911w) {
                    this.f5912x = i3;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f5896h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f5896h = 0.0f;
                } else {
                    this.f5896h = f - f2;
                    iArr[1] = i2;
                }
                m36670b(this.f5896h);
            }
        }
        if (this.f5886L && i2 > 0 && this.f5896h == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f5911w.setVisibility(8);
        }
        int[] iArr2 = this.f5899k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        dispatchNestedScroll(i, i2, i3, i4, this.f5900l);
        if (i4 + this.f5900l[1] < 0 && !m36679a()) {
            this.f5896h += Math.abs(i5);
            m36670b(this.f5896h);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f5897i.m39684a(view, view2, i);
        startNestedScroll(i & 2);
        this.f5896h = 0.0f;
        this.f5901m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f5909u && !this.f5893e && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.f5897i.m39686a(view);
        this.f5901m = false;
        float f = this.f5896h;
        if (f > 0.0f) {
            m36678a(f);
            this.f5896h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5909u && actionMasked == 0) {
            this.f5909u = false;
        }
        if (!isEnabled() || this.f5909u || m36679a() || this.f5893e || this.f5901m) {
            return false;
        }
        if (actionMasked == 0) {
            this.f5907s = motionEvent.getPointerId(0);
            this.f5906r = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f5907s);
            if (findPointerIndex < 0) {
                Log.e(f5873a, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f5906r) {
                this.f5906r = false;
                m36678a((motionEvent.getY(findPointerIndex) - this.f5904p) * 0.5f);
            }
            this.f5907s = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f5907s);
            if (findPointerIndex2 < 0) {
                Log.e(f5873a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            m36663d(y);
            if (this.f5906r) {
                float f = (y - this.f5904p) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m36670b(f);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f5873a, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f5907s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m36675a(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f5891c instanceof AbsListView)) {
            View view = this.f5891c;
            if (view == null || ViewCompat.m39665L(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public void setAnimationProgress(float f) {
        this.f5911w.setScaleX(f);
        this.f5911w.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        m36667c();
        this.f5878D.m36711a(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.m40149a(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f5895g = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m36664d();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f5898j.m39695a(z);
    }

    public void setOnChildScrollUpCallback(@Nullable OnChildScrollUpCallback onChildScrollUpCallback) {
        this.f5887M = onChildScrollUpCallback;
    }

    public void setOnRefreshListener(@Nullable OnRefreshListener onRefreshListener) {
        this.f5892d = onRefreshListener;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i) {
        this.f5911w.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i) {
        setProgressBackgroundColorSchemeColor(ContextCompat.m40149a(getContext(), i));
    }

    public void setRefreshing(boolean z) {
        int i;
        if (!z || this.f5893e == z) {
            m36672a(z, false);
            return;
        }
        this.f5893e = z;
        if (!this.f5886L) {
            i = this.f5876B + this.f5875A;
        } else {
            i = this.f5876B;
        }
        setTargetOffsetTopAndBottom(i - this.f5903o);
        this.f5884J = false;
        m36668b(this.f5888N);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f5885K = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f5885K = (int) (displayMetrics.density * 40.0f);
            }
            this.f5911w.setImageDrawable(null);
            this.f5878D.m36713a(i);
            this.f5911w.setImageDrawable(this.f5878D);
        }
    }

    public void setSlingshotDistance(@AbstractC0070Px int i) {
        this.f5877C = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        this.f5911w.bringToFront();
        ViewCompat.m39609e(this.f5911w, i);
        this.f5903o = this.f5911w.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f5898j.m39690c(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f5898j.m39689d();
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5893e = false;
        this.f5895g = -1.0f;
        this.f5899k = new int[2];
        this.f5900l = new int[2];
        this.f5907s = -1;
        this.f5912x = -1;
        this.f5888N = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnRefreshListener onRefreshListener;
                SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                if (swipeRefreshLayout.f5893e) {
                    swipeRefreshLayout.f5878D.setAlpha(255);
                    SwipeRefreshLayout.this.f5878D.start();
                    SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                    if (swipeRefreshLayout2.f5884J && (onRefreshListener = swipeRefreshLayout2.f5892d) != null) {
                        onRefreshListener.mo10727a();
                    }
                    SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                    swipeRefreshLayout3.f5903o = swipeRefreshLayout3.f5911w.getTop();
                    return;
                }
                swipeRefreshLayout.m36664d();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.f5889O = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.6
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int i;
                SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                if (!swipeRefreshLayout.f5886L) {
                    i = swipeRefreshLayout.f5876B - Math.abs(swipeRefreshLayout.f5875A);
                } else {
                    i = swipeRefreshLayout.f5876B;
                }
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                int i2 = swipeRefreshLayout2.f5913y;
                SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i2 + ((int) ((i - i2) * f))) - swipeRefreshLayout2.f5911w.getTop());
                SwipeRefreshLayout.this.f5878D.m36719a(1.0f - f);
            }
        };
        this.f5890P = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.7
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.m36666c(f);
            }
        };
        this.f5894f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f5902n = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f5910v = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f5885K = (int) (displayMetrics.density * 40.0f);
        m36671b();
        setChildrenDrawingOrderEnabled(true);
        this.f5876B = (int) (displayMetrics.density * 64.0f);
        this.f5895g = this.f5876B;
        this.f5897i = new NestedScrollingParentHelper(this);
        this.f5898j = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i = -this.f5885K;
        this.f5903o = i;
        this.f5875A = i;
        m36666c(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5874b);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    public void m36666c(float f) {
        int i = this.f5913y;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f5875A - i) * f))) - this.f5911w.getTop());
    }

    /* renamed from: b */
    public final void m36668b(Animation.AnimationListener animationListener) {
        this.f5911w.setVisibility(0);
        this.f5878D.setAlpha(255);
        this.f5879E = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(f);
            }
        };
        this.f5879E.setDuration(this.f5902n);
        if (animationListener != null) {
            this.f5911w.m36722a(animationListener);
        }
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(this.f5879E);
    }

    /* renamed from: a */
    public void m36674a(Animation.AnimationListener animationListener) {
        this.f5880F = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.f5880F.setDuration(150L);
        this.f5911w.m36722a(animationListener);
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(this.f5880F);
    }

    /* renamed from: c */
    public final void m36665c(int i, Animation.AnimationListener animationListener) {
        this.f5913y = i;
        this.f5914z = this.f5911w.getScaleX();
        this.f5883I = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                float f2 = swipeRefreshLayout.f5914z;
                swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
                SwipeRefreshLayout.this.m36666c(f);
            }
        };
        this.f5883I.setDuration(150L);
        if (animationListener != null) {
            this.f5911w.m36722a(animationListener);
        }
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(this.f5883I);
    }

    /* renamed from: d */
    public final void m36663d(float f) {
        float f2 = this.f5905q;
        int i = this.f5894f;
        if (f - f2 > i && !this.f5906r) {
            this.f5904p = f2 + i;
            this.f5906r = true;
            this.f5878D.setAlpha(76);
        }
    }

    /* renamed from: a */
    public final Animation m36677a(final int i, final int i2) {
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.f5878D;
                int i3 = i;
                circularProgressDrawable.setAlpha((int) (i3 + ((i2 - i3) * f)));
            }
        };
        animation.setDuration(300L);
        this.f5911w.m36722a(null);
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(animation);
        return animation;
    }

    /* renamed from: b */
    public final void m36670b(float f) {
        this.f5878D.m36712a(true);
        float min = Math.min(1.0f, Math.abs(f / this.f5895g));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f5895g;
        int i = this.f5877C;
        if (i <= 0) {
            i = this.f5886L ? this.f5876B - this.f5875A : this.f5876B;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f5875A + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f5911w.getVisibility() != 0) {
            this.f5911w.setVisibility(0);
        }
        if (!this.f5908t) {
            this.f5911w.setScaleX(1.0f);
            this.f5911w.setScaleY(1.0f);
        }
        if (this.f5908t) {
            setAnimationProgress(Math.min(1.0f, f / this.f5895g));
        }
        if (f < this.f5895g) {
            if (this.f5878D.getAlpha() > 76 && !m36673a(this.f5881G)) {
                m36661f();
            }
        } else if (this.f5878D.getAlpha() < 255 && !m36673a(this.f5882H)) {
            m36662e();
        }
        this.f5878D.m36718a(0.0f, Math.min(0.8f, max * 0.8f));
        this.f5878D.m36719a(Math.min(1.0f, max));
        this.f5878D.m36710b((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f5903o);
    }

    /* renamed from: a */
    public boolean m36679a() {
        OnChildScrollUpCallback onChildScrollUpCallback = this.f5887M;
        if (onChildScrollUpCallback != null) {
            return onChildScrollUpCallback.m36660a(this, this.f5891c);
        }
        View view = this.f5891c;
        if (view instanceof ListView) {
            return ListViewCompat.m39252a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    /* renamed from: a */
    public final boolean m36673a(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: a */
    public final void m36678a(float f) {
        if (f > this.f5895g) {
            m36672a(true, true);
            return;
        }
        this.f5893e = false;
        this.f5878D.m36718a(0.0f, 0.0f);
        Animation.AnimationListener animationListener = null;
        if (!this.f5908t) {
            animationListener = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                    if (!swipeRefreshLayout.f5908t) {
                        swipeRefreshLayout.m36674a((Animation.AnimationListener) null);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            };
        }
        m36669b(this.f5903o, animationListener);
        this.f5878D.m36712a(false);
    }

    /* renamed from: a */
    public final void m36676a(int i, Animation.AnimationListener animationListener) {
        this.f5913y = i;
        this.f5889O.reset();
        this.f5889O.setDuration(200L);
        this.f5889O.setInterpolator(this.f5910v);
        if (animationListener != null) {
            this.f5911w.m36722a(animationListener);
        }
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(this.f5889O);
    }

    /* renamed from: a */
    public final void m36675a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5907s) {
            this.f5907s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: b */
    public final void m36669b(int i, Animation.AnimationListener animationListener) {
        if (this.f5908t) {
            m36665c(i, animationListener);
            return;
        }
        this.f5913y = i;
        this.f5890P.reset();
        this.f5890P.setDuration(200L);
        this.f5890P.setInterpolator(this.f5910v);
        if (animationListener != null) {
            this.f5911w.m36722a(animationListener);
        }
        this.f5911w.clearAnimation();
        this.f5911w.startAnimation(this.f5890P);
    }
}
