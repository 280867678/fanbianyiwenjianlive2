package com.slzhibo.library.ui.view.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p001v4.p003os.ParcelableCompat;
import android.support.p001v4.p003os.ParcelableCompatCreatorCallbacks;
import android.support.p001v4.view.AccessibilityDelegateCompat;
import android.support.p001v4.view.MotionEventCompat;
import android.support.p001v4.view.PagerAdapter;
import android.support.p001v4.view.VelocityTrackerCompat;
import android.support.p001v4.view.ViewCompat;
import android.support.p001v4.view.ViewConfigurationCompat;
import android.support.p001v4.view.ViewPager;
import android.support.p001v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.p001v4.view.accessibility.AccessibilityRecordCompat;
import android.support.p001v4.widget.EdgeEffectCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import io.agora.rtc.Constants;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager */
/* loaded from: classes2.dex */
public class VerticalViewPager extends ViewGroup {

    /* renamed from: f0 */
    public static final int[] f8210f0 = {16842931};

    /* renamed from: g0 */
    public static final Comparator<C2861d> f8211g0 = new C2858a();

    /* renamed from: h0 */
    public static final Interpolator f8212h0 = new animationInterpolatorC2859b();

    /* renamed from: i0 */
    public static final C2865h f8213i0 = new C2865h();

    /* renamed from: A */
    public int f8214A;

    /* renamed from: B */
    public int f8215B;

    /* renamed from: C */
    public float f8216C;

    /* renamed from: D */
    public float f8217D;

    /* renamed from: E */
    public float f8218E;

    /* renamed from: F */
    public float f8219F;

    /* renamed from: G */
    public int f8220G;

    /* renamed from: H */
    public VelocityTracker f8221H;

    /* renamed from: I */
    public int f8222I;

    /* renamed from: J */
    public int f8223J;

    /* renamed from: K */
    public int f8224K;

    /* renamed from: L */
    public int f8225L;

    /* renamed from: M */
    public boolean f8226M;

    /* renamed from: N */
    public EdgeEffectCompat f8227N;

    /* renamed from: O */
    public EdgeEffectCompat f8228O;

    /* renamed from: P */
    public boolean f8229P;

    /* renamed from: Q */
    public boolean f8230Q;

    /* renamed from: R */
    public int f8231R;

    /* renamed from: S */
    public ViewPager.OnPageChangeListener f8232S;

    /* renamed from: T */
    public ViewPager.OnPageChangeListener f8233T;

    /* renamed from: U */
    public AbstractC2863f f8234U;

    /* renamed from: V */
    public ViewPager.PageTransformer f8235V;

    /* renamed from: W */
    public Method f8236W;

    /* renamed from: a0 */
    public int f8237a0;

    /* renamed from: b */
    public int f8238b;

    /* renamed from: b0 */
    public ArrayList<View> f8239b0;

    /* renamed from: c */
    public final ArrayList<C2861d> f8240c;

    /* renamed from: c0 */
    public final Runnable f8241c0;

    /* renamed from: d */
    public final C2861d f8242d;

    /* renamed from: d0 */
    public int f8243d0;

    /* renamed from: e */
    public final Rect f8244e;

    /* renamed from: e0 */
    public int[] f8245e0;

    /* renamed from: f */
    public PagerAdapter f8246f;

    /* renamed from: g */
    public int f8247g;

    /* renamed from: h */
    public int f8248h;

    /* renamed from: i */
    public Parcelable f8249i;

    /* renamed from: j */
    public ClassLoader f8250j;

    /* renamed from: k */
    public Scroller f8251k;

    /* renamed from: l */
    public C2864g f8252l;

    /* renamed from: m */
    public int f8253m;

    /* renamed from: n */
    public Drawable f8254n;

    /* renamed from: o */
    public int f8255o;

    /* renamed from: p */
    public int f8256p;

    /* renamed from: q */
    public float f8257q;

    /* renamed from: r */
    public float f8258r;

    /* renamed from: s */
    public int f8259s;

    /* renamed from: t */
    public boolean f8260t;

    /* renamed from: u */
    public boolean f8261u;

    /* renamed from: v */
    public boolean f8262v;

    /* renamed from: w */
    public int f8263w;

    /* renamed from: x */
    public boolean f8264x;

    /* renamed from: y */
    public boolean f8265y;

    /* renamed from: z */
    public int f8266z;

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$SavedState */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new C2857a());

        /* renamed from: b */
        public int f8273b;

        /* renamed from: c */
        public Parcelable f8274c;

        /* renamed from: d */
        public ClassLoader f8275d;

        /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$SavedState$a */
        /* loaded from: classes2.dex */
        public static class C2857a implements ParcelableCompatCreatorCallbacks<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.support.p001v4.p003os.ParcelableCompatCreatorCallbacks
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.support.p001v4.p003os.ParcelableCompatCreatorCallbacks
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f8273b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8273b);
            parcel.writeParcelable(this.f8274c, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.f8273b = parcel.readInt();
            this.f8274c = parcel.readParcelable(classLoader);
            this.f8275d = classLoader;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$a */
    /* loaded from: classes2.dex */
    public static class C2858a implements Comparator<C2861d> {
        /* renamed from: a */
        public int compare(C2861d dVar, C2861d dVar2) {
            return dVar.f8278b - dVar2.f8278b;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$b  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static class animationInterpolatorC2859b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$c */
    /* loaded from: classes2.dex */
    public class RunnableC2860c implements Runnable {
        public RunnableC2860c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.setScrollState(0);
            VerticalViewPager.this.m14248g();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$d */
    /* loaded from: classes2.dex */
    public static class C2861d {

        /* renamed from: a */
        public Object f8277a;

        /* renamed from: b */
        public int f8278b;

        /* renamed from: c */
        public boolean f8279c;

        /* renamed from: d */
        public float f8280d;

        /* renamed from: e */
        public float f8281e;
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$e */
    /* loaded from: classes2.dex */
    public class C2862e extends AccessibilityDelegateCompat {
        public C2862e() {
        }

        public final boolean canScroll() {
            return VerticalViewPager.this.f8246f != null && VerticalViewPager.this.f8246f.getCount() > 1;
        }

        @Override // android.support.p001v4.view.AccessibilityDelegateCompat
        @SuppressLint({"WrongConstant"})
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            AccessibilityRecordCompat obtain = AccessibilityRecordCompat.obtain();
            obtain.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.f8246f != null) {
                obtain.setItemCount(VerticalViewPager.this.f8246f.getCount());
                obtain.setFromIndex(VerticalViewPager.this.f8247g);
                obtain.setToIndex(VerticalViewPager.this.f8247g);
            }
        }

        @Override // android.support.p001v4.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(ViewPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(canScroll());
            if (VerticalViewPager.this.m14255c(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (VerticalViewPager.this.m14255c(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        @Override // android.support.p001v4.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !VerticalViewPager.this.m14255c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.f8247g - 1);
                return true;
            } else if (!VerticalViewPager.this.m14255c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.f8247g + 1);
                return true;
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$f */
    /* loaded from: classes2.dex */
    public interface AbstractC2863f {
        /* renamed from: a */
        void m14243a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$g */
    /* loaded from: classes2.dex */
    public class C2864g extends DataSetObserver {
        public C2864g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalViewPager.this.m14283a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalViewPager.this.m14283a();
        }

        public /* synthetic */ C2864g(VerticalViewPager verticalViewPager, C2858a aVar) {
            this();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$h */
    /* loaded from: classes2.dex */
    public static class C2865h implements Comparator<View> {
        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f8267a;
            if (z != layoutParams2.f8267a) {
                return z ? 1 : -1;
            }
            return layoutParams.f8271e - layoutParams2.f8271e;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        this.f8240c = new ArrayList<>();
        this.f8242d = new C2861d();
        this.f8244e = new Rect();
        this.f8248h = -1;
        this.f8249i = null;
        this.f8250j = null;
        this.f8257q = -3.4028235E38f;
        this.f8258r = Float.MAX_VALUE;
        this.f8263w = 1;
        this.f8220G = -1;
        this.f8229P = true;
        this.f8241c0 = new RunnableC2860c();
        this.f8243d0 = 0;
        this.f8245e0 = new int[2];
        m14253d();
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f8243d0 != i) {
            this.f8243d0 = i;
            if (this.f8235V != null) {
                m14257b(i != 0);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = this.f8232S;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrollStateChanged(i);
            }
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f8261u != z) {
            this.f8261u = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C2861d b;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (b = m14259b(childAt)) != null && b.f8278b == this.f8247g) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if (((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C2861d b;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = m14259b(childAt)) != null && b.f8278b == this.f8247g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f8267a |= false;
        if (!this.f8260t) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f8267a) {
            layoutParams2.f8270d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    public final void m14254c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f8251k.isFinished() || !this.f8251k.computeScrollOffset()) {
            m14263a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f8251k.getCurrX();
        int currY = this.f8251k.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m14252d(currY)) {
                this.f8251k.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* renamed from: d */
    public void m14253d() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f8251k = new Scroller(context, f8212h0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f8215B = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.f8222I = (int) (400.0f * f);
        this.f8223J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8227N = new EdgeEffectCompat(context);
        this.f8228O = new EdgeEffectCompat(context);
        this.f8224K = (int) (25.0f * f);
        this.f8225L = (int) (2.0f * f);
        this.f8266z = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new C2862e());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m14270a(keyEvent);
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C2861d b;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = m14259b(childAt)) != null && b.f8278b == this.f8247g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f8246f) != null && pagerAdapter.getCount() > 1)) {
            if (!this.f8227N.isFinished()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.f8257q * height);
                this.f8227N.setSize(width, height);
                z = false | this.f8227N.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f8228O.isFinished()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.f8258r + 1.0f)) * height2);
                this.f8228O.setSize(width2, height2);
                z |= this.f8228O.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f8227N.finish();
            this.f8228O.finish();
        }
        if (z) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f8254n;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        if (r10 == r11) goto L_0x0071;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m14250e(int i) {
        C2861d dVar;
        int i2;
        String str;
        C2861d dVar2;
        C2861d b;
        int i3 = this.f8247g;
        if (i3 != i) {
            i2 = i3 < i ? Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED : 33;
            dVar = m14260b(this.f8247g);
            this.f8247g = i;
        } else {
            i2 = 2;
            dVar = null;
        }
        if (this.f8246f == null) {
            m14246i();
        } else if (this.f8262v) {
            m14246i();
        } else if (getWindowToken() != null) {
            this.f8246f.startUpdate((ViewGroup) this);
            int i4 = this.f8263w;
            int max = Math.max(0, this.f8247g - i4);
            int count = this.f8246f.getCount();
            int min = Math.min(count - 1, this.f8247g + i4);
            if (count == this.f8238b) {
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f8240c.size()) {
                        break;
                    }
                    dVar2 = this.f8240c.get(i5);
                    int i6 = dVar2.f8278b;
                    int i7 = this.f8247g;
                    if (i6 < i7) {
                        i5++;
                    }
                }
                dVar2 = null;
                if (dVar2 == null && count > 0) {
                    dVar2 = m14277a(this.f8247g, i5);
                }
                if (dVar2 != null) {
                    int i8 = i5 - 1;
                    C2861d dVar3 = i8 >= 0 ? this.f8240c.get(i8) : null;
                    int clientHeight = getClientHeight();
                    float paddingLeft = clientHeight <= 0 ? 0.0f : (getPaddingLeft() / clientHeight) + (2.0f - dVar2.f8280d);
                    int i9 = i8;
                    int i10 = i5;
                    float f = 0.0f;
                    for (int i11 = this.f8247g - 1; i11 >= 0; i11--) {
                        if (f < paddingLeft || i11 >= max) {
                            if (dVar3 == null || i11 != dVar3.f8278b) {
                                f += m14277a(i11, i9 + 1).f8280d;
                                i10++;
                                if (i9 >= 0) {
                                    dVar3 = this.f8240c.get(i9);
                                }
                                dVar3 = null;
                            } else {
                                f += dVar3.f8280d;
                                i9--;
                                if (i9 >= 0) {
                                    dVar3 = this.f8240c.get(i9);
                                }
                                dVar3 = null;
                            }
                        } else if (dVar3 == null) {
                            break;
                        } else if (i11 == dVar3.f8278b && !dVar3.f8279c) {
                            this.f8240c.remove(i9);
                            this.f8246f.destroyItem((ViewGroup) this, i11, dVar3.f8277a);
                            i9--;
                            i10--;
                            if (i9 >= 0) {
                                dVar3 = this.f8240c.get(i9);
                            }
                            dVar3 = null;
                        }
                    }
                    float f2 = dVar2.f8280d;
                    int i12 = i10 + 1;
                    if (f2 < 2.0f) {
                        C2861d dVar4 = i12 < this.f8240c.size() ? this.f8240c.get(i12) : null;
                        float paddingRight = clientHeight <= 0 ? 0.0f : (getPaddingRight() / clientHeight) + 2.0f;
                        int i13 = this.f8247g;
                        while (true) {
                            i13++;
                            if (i13 >= count) {
                                break;
                            } else if (f2 < paddingRight || i13 <= min) {
                                if (dVar4 == null || i13 != dVar4.f8278b) {
                                    C2861d a = m14277a(i13, i12);
                                    i12++;
                                    f2 += a.f8280d;
                                    dVar4 = i12 < this.f8240c.size() ? this.f8240c.get(i12) : null;
                                } else {
                                    f2 += dVar4.f8280d;
                                    i12++;
                                    if (i12 < this.f8240c.size()) {
                                        dVar4 = this.f8240c.get(i12);
                                    }
                                }
                            } else if (dVar4 == null) {
                                break;
                            } else if (i13 == dVar4.f8278b && !dVar4.f8279c) {
                                this.f8240c.remove(i12);
                                this.f8246f.destroyItem((ViewGroup) this, i13, dVar4.f8277a);
                                if (i12 < this.f8240c.size()) {
                                    dVar4 = this.f8240c.get(i12);
                                }
                            }
                        }
                    }
                    m14266a(dVar2, i10, dVar);
                }
                this.f8246f.setPrimaryItem((ViewGroup) this, this.f8247g, dVar2 != null ? dVar2.f8277a : null);
                this.f8246f.finishUpdate((ViewGroup) this);
                int childCount = getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = getChildAt(i14);
                    LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                    layoutParams.f8272f = i14;
                    if (!layoutParams.f8267a && layoutParams.f8269c == 0.0f && (b = m14259b(childAt)) != null) {
                        layoutParams.f8269c = b.f8280d;
                        layoutParams.f8271e = b.f8278b;
                    }
                }
                m14246i();
                if (hasFocus()) {
                    View findFocus = findFocus();
                    C2861d a2 = findFocus != null ? m14268a(findFocus) : null;
                    if (a2 == null || a2.f8278b != this.f8247g) {
                        for (int i15 = 0; i15 < getChildCount(); i15++) {
                            View childAt2 = getChildAt(i15);
                            C2861d b2 = m14259b(childAt2);
                            if (b2 != null && b2.f8278b == this.f8247g && childAt2.requestFocus(i2)) {
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                str = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                str = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f8238b + ", found: " + count + " Pager id: " + str + " Pager class: " + getClass() + " Problematic adapter: " + this.f8246f.getClass());
        }
    }

    /* renamed from: f */
    public boolean m14249f() {
        int i = this.f8247g;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    /* renamed from: g */
    public void m14248g() {
        m14250e(this.f8247g);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.f8246f;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f8237a0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f8239b0.get(i2).getLayoutParams()).f8272f;
    }

    public int getCurrentItem() {
        return this.f8247g;
    }

    public int getOffscreenPageLimit() {
        return this.f8263w;
    }

    public int getPageMargin() {
        return this.f8253m;
    }

    /* renamed from: h */
    public final void m14247h() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f8267a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: i */
    public final void m14246i() {
        if (this.f8237a0 != 0) {
            ArrayList<View> arrayList = this.f8239b0;
            if (arrayList == null) {
                this.f8239b0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f8239b0.add(getChildAt(i));
            }
            Collections.sort(this.f8239b0, f8213i0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8229P = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f8241c0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int height;
        float f;
        super.onDraw(canvas);
        if (this.f8253m > 0 && this.f8254n != null && this.f8240c.size() > 0 && this.f8246f != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f2 = this.f8253m / height2;
            int i = 0;
            C2861d dVar = this.f8240c.get(0);
            float f3 = dVar.f8281e;
            int size = this.f8240c.size();
            int i2 = this.f8240c.get(size - 1).f8278b;
            for (int i3 = dVar.f8278b; i3 < i2; i3++) {
                while (i3 > dVar.f8278b && i < size) {
                    i++;
                    dVar = this.f8240c.get(i);
                }
                if (i3 == dVar.f8278b) {
                    float f4 = dVar.f8281e;
                    float f5 = dVar.f8280d;
                    f = (f4 + f5) * height2;
                    f3 = f4 + f5 + f2;
                } else {
                    float pageWidth = this.f8246f.getPageWidth(i3);
                    f = (f3 + pageWidth) * height2;
                    f3 += pageWidth + f2;
                }
                int i4 = this.f8253m;
                if (i4 + f > scrollY) {
                    f2 = f2;
                    this.f8254n.setBounds(this.f8255o, (int) f, this.f8256p, (int) (i4 + f + 0.5f));
                    this.f8254n.draw(canvas);
                } else {
                    f2 = f2;
                }
                if (f > scrollY + height) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.f8264x = false;
            this.f8265y = false;
            this.f8220G = -1;
            VelocityTracker velocityTracker = this.f8221H;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f8221H = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f8264x) {
                return true;
            }
            if (this.f8265y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f8218E = x;
            this.f8216C = x;
            float y = motionEvent.getY();
            this.f8219F = y;
            this.f8217D = y;
            this.f8220G = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f8265y = false;
            this.f8251k.computeScrollOffset();
            if (this.f8243d0 != 2 || Math.abs(this.f8251k.getFinalY() - this.f8251k.getCurrY()) <= this.f8225L) {
                m14263a(false);
                this.f8264x = false;
            } else {
                this.f8251k.abortAnimation();
                this.f8262v = false;
                m14248g();
                this.f8264x = true;
                m14254c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f8220G;
            if (i != -1) {
                int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
                float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                float f = y2 - this.f8217D;
                float abs = Math.abs(f);
                float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                float abs2 = Math.abs(x2 - this.f8218E);
                if (f == 0.0f || m14281a(this.f8217D, f) || !m14267a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f8215B && abs * 0.5f > abs2) {
                        this.f8264x = true;
                        m14254c(true);
                        setScrollState(1);
                        this.f8217D = f > 0.0f ? this.f8219F + this.f8215B : this.f8219F - this.f8215B;
                        this.f8216C = x2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f8215B) {
                        this.f8265y = true;
                    }
                    if (this.f8264x && m14261b(y2)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                } else {
                    this.f8216C = x2;
                    this.f8217D = y2;
                    this.f8265y = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m14269a(motionEvent);
        }
        if (this.f8221H == null) {
            this.f8221H = VelocityTracker.obtain();
        }
        this.f8221H.addMovement(motionEvent);
        return this.f8264x;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C2861d b;
        int i5;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int i9 = paddingRight;
        int i10 = 0;
        int i11 = paddingLeft;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f8267a) {
                    int i13 = layoutParams.f8268b;
                    int i14 = i13 & 7;
                    int i15 = i13 & 112;
                    if (i14 == 1) {
                        i5 = Math.max((i7 - childAt.getMeasuredWidth()) / 2, i11);
                    } else if (i14 == 3) {
                        i11 = childAt.getMeasuredWidth() + i11;
                        i5 = i11;
                    } else if (i14 != 5) {
                        i5 = i11;
                    } else {
                        i5 = (i7 - i9) - childAt.getMeasuredWidth();
                        i9 += childAt.getMeasuredWidth();
                    }
                    if (i15 == 16) {
                        i6 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else if (i15 == 48) {
                        paddingTop = childAt.getMeasuredHeight() + paddingTop;
                        i6 = paddingTop;
                    } else if (i15 != 80) {
                        i6 = paddingTop;
                    } else {
                        i6 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                        paddingBottom += childAt.getMeasuredHeight();
                    }
                    int i16 = i6 + scrollY;
                    childAt.layout(i5, i16, childAt.getMeasuredWidth() + i5, i16 + childAt.getMeasuredHeight());
                    i10++;
                }
            }
        }
        int i17 = (i8 - paddingTop) - paddingBottom;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f8267a && (b = m14259b(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (b.f8281e * f)) + paddingTop;
                    if (layoutParams2.f8270d) {
                        layoutParams2.f8270d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((i7 - i11) - i9, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f8269c), AntiCollisionHashMap.MAXIMUM_CAPACITY));
                    }
                    childAt2.layout(i11, i19, childAt2.getMeasuredWidth() + i11, childAt2.getMeasuredHeight() + i19);
                }
            }
        }
        this.f8255o = i11;
        this.f8256p = i7 - i9;
        this.f8231R = i10;
        if (this.f8229P) {
            z2 = false;
            m14274a(this.f8247g, false, 0, false);
        } else {
            z2 = false;
        }
        this.f8229P = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.f8214A = Math.min(measuredHeight / 10, this.f8266z);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z = true;
            int i6 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f8267a)) {
                int i7 = layoutParams2.f8268b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                boolean z2 = i9 == 48 || i9 == 80;
                if (!(i8 == 3 || i8 == 5)) {
                    z = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z2) {
                    i10 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
                } else if (z) {
                    i6 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
                    i3 = ((ViewGroup.LayoutParams) layoutParams2).width;
                    if (i3 == -2) {
                        if (i3 == -1) {
                            i3 = measuredWidth;
                        }
                        i10 = AntiCollisionHashMap.MAXIMUM_CAPACITY;
                    } else {
                        i3 = measuredWidth;
                    }
                    i4 = ((ViewGroup.LayoutParams) layoutParams2).height;
                    if (i4 != -2) {
                        i4 = paddingTop;
                    } else if (i4 == -1) {
                        i4 = paddingTop;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, i10), View.MeasureSpec.makeMeasureSpec(i4, i6));
                    if (!z2) {
                        paddingTop -= childAt.getMeasuredHeight();
                    } else if (z) {
                        measuredWidth -= childAt.getMeasuredWidth();
                    }
                }
                i6 = Integer.MIN_VALUE;
                i3 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i3 == -2) {
                }
                i4 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i4 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, i10), View.MeasureSpec.makeMeasureSpec(i4, i6));
                if (!z2) {
                }
            }
            i5++;
        }
        this.f8259s = View.MeasureSpec.makeMeasureSpec(measuredWidth, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        View.MeasureSpec.makeMeasureSpec(paddingTop, AntiCollisionHashMap.MAXIMUM_CAPACITY);
        this.f8260t = true;
        m14248g();
        this.f8260t = false;
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f8267a)) {
                childAt2.measure(this.f8259s, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * layoutParams.f8269c), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C2861d b;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i3 = 0;
            i2 = 1;
        } else {
            i3 = childCount - 1;
            i2 = -1;
        }
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (b = m14259b(childAt)) != null && b.f8278b == this.f8247g && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.f8246f;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.f8274c, savedState.f8275d);
            m14273a(savedState.f8273b, false, true);
            return;
        }
        this.f8248h = savedState.f8273b;
        this.f8249i = savedState.f8274c;
        this.f8250j = savedState.f8275d;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8273b = this.f8247g;
        PagerAdapter pagerAdapter = this.f8246f;
        if (pagerAdapter != null) {
            savedState.f8274c = pagerAdapter.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.f8253m;
            m14275a(i2, i4, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        boolean z;
        boolean z2;
        if (this.f8226M) {
            return true;
        }
        boolean z3 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f8246f) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.f8221H == null) {
            this.f8221H = VelocityTracker.obtain();
        }
        this.f8221H.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f8251k.abortAnimation();
            this.f8262v = false;
            m14248g();
            float x = motionEvent.getX();
            this.f8218E = x;
            this.f8216C = x;
            float y = motionEvent.getY();
            this.f8219F = y;
            this.f8217D = y;
            this.f8220G = MotionEventCompat.getPointerId(motionEvent, 0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f8264x) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f8220G);
                    float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float abs = Math.abs(y2 - this.f8217D);
                    float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(x2 - this.f8216C);
                    if (abs > this.f8215B && abs > abs2) {
                        this.f8264x = true;
                        m14254c(true);
                        float f = this.f8219F;
                        this.f8217D = y2 - f > 0.0f ? f + this.f8215B : f - this.f8215B;
                        this.f8216C = x2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.f8264x) {
                    z3 = false | m14261b(MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f8220G)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    this.f8217D = MotionEventCompat.getY(motionEvent, actionIndex);
                    this.f8220G = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                } else if (action == 6) {
                    m14269a(motionEvent);
                    this.f8217D = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f8220G));
                }
            } else if (this.f8264x) {
                m14274a(this.f8247g, true, 0, false);
                this.f8220G = -1;
                m14262b();
                z = this.f8227N.onRelease();
                z2 = this.f8228O.onRelease();
                z3 = z | z2;
            }
        } else if (this.f8264x) {
            VelocityTracker velocityTracker = this.f8221H;
            velocityTracker.computeCurrentVelocity(1000, this.f8223J);
            int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.f8220G);
            this.f8262v = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            C2861d c = m14256c();
            m14272a(m14278a(c.f8278b, ((scrollY / clientHeight) - c.f8281e) / c.f8280d, yVelocity, (int) (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f8220G)) - this.f8219F)), true, true, yVelocity);
            this.f8220G = -1;
            m14262b();
            z = this.f8227N.onRelease();
            z2 = this.f8228O.onRelease();
            z3 = z | z2;
        }
        if (z3) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f8260t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f8246f;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.f8252l);
            this.f8246f.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.f8240c.size(); i++) {
                C2861d dVar = this.f8240c.get(i);
                this.f8246f.destroyItem((ViewGroup) this, dVar.f8278b, dVar.f8277a);
            }
            this.f8246f.finishUpdate((ViewGroup) this);
            this.f8240c.clear();
            m14247h();
            this.f8247g = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f8246f;
        this.f8246f = pagerAdapter;
        this.f8238b = 0;
        if (this.f8246f != null) {
            if (this.f8252l == null) {
                this.f8252l = new C2864g(this, null);
            }
            this.f8246f.registerDataSetObserver(this.f8252l);
            this.f8262v = false;
            boolean z = this.f8229P;
            this.f8229P = true;
            this.f8238b = this.f8246f.getCount();
            if (this.f8248h >= 0) {
                this.f8246f.restoreState(this.f8249i, this.f8250j);
                m14273a(this.f8248h, false, true);
                this.f8248h = -1;
                this.f8249i = null;
                this.f8250j = null;
            } else if (!z) {
                m14248g();
            } else {
                requestLayout();
            }
        }
        AbstractC2863f fVar = this.f8234U;
        if (!(fVar == null || pagerAdapter3 == pagerAdapter)) {
            fVar.m14243a(pagerAdapter3, pagerAdapter);
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.f8236W == null) {
                try {
                    this.f8236W = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e(ViewPager.TAG, "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.f8236W.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e(ViewPager.TAG, "Error changing children drawing order", e2);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.f8262v = false;
        m14273a(i, !this.f8229P, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(ViewPager.TAG, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f8263w) {
            this.f8263w = i;
            m14248g();
        }
    }

    public void setOnAdapterChangeListener(AbstractC2863f fVar) {
        this.f8234U = fVar;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f8232S = onPageChangeListener;
    }

    public void setPageMargin(int i) {
        int i2 = this.f8253m;
        this.f8253m = i;
        int height = getHeight();
        m14275a(height, height, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f8254n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z, ViewPager.PageTransformer pageTransformer) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i = 1;
            boolean z2 = pageTransformer != null;
            boolean z3 = z2 != (this.f8235V != null);
            this.f8235V = pageTransformer;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i = 2;
                }
                this.f8237a0 = i;
            } else {
                this.f8237a0 = 0;
            }
            if (z3) {
                m14248g();
            }
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8254n;
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.VerticalViewPager$LayoutParams */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f8267a;

        /* renamed from: b */
        public int f8268b;

        /* renamed from: c */
        public float f8269c = 0.0f;

        /* renamed from: d */
        public boolean f8270d;

        /* renamed from: e */
        public int f8271e;

        /* renamed from: f */
        public int f8272f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.f8210f0);
            this.f8268b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public C2861d m14259b(View view) {
        for (int i = 0; i < this.f8240c.size(); i++) {
            C2861d dVar = this.f8240c.get(i);
            if (this.f8246f.isViewFromObject(view, dVar.f8277a)) {
                return dVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: a */
    public void m14273a(int i, boolean z, boolean z2) {
        m14272a(i, z, z2, 0);
    }

    /* renamed from: c */
    public final C2861d m14256c() {
        int i;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f = clientHeight > 0 ? this.f8253m / clientHeight : 0.0f;
        C2861d dVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f8240c.size()) {
            C2861d dVar2 = this.f8240c.get(i2);
            if (!z && dVar2.f8278b != (i = i3 + 1)) {
                dVar2 = this.f8242d;
                dVar2.f8281e = f2 + f3 + f;
                dVar2.f8278b = i;
                dVar2.f8280d = this.f8246f.getPageWidth(dVar2.f8278b);
                i2--;
            }
            f2 = dVar2.f8281e;
            float f4 = dVar2.f8280d + f2 + f;
            if (!z && scrollY < f2) {
                return dVar;
            }
            if (scrollY < f4 || i2 == this.f8240c.size() - 1) {
                return dVar2;
            }
            i3 = dVar2.f8278b;
            f3 = dVar2.f8280d;
            i2++;
            dVar = dVar2;
            z = false;
        }
        return dVar;
    }

    public void setCurrentItem(int i, boolean z) {
        this.f8262v = false;
        m14273a(i, z, false);
    }

    /* renamed from: a */
    public void m14272a(int i, boolean z, boolean z2, int i2) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        PagerAdapter pagerAdapter = this.f8246f;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f8247g != i || this.f8240c.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f8246f.getCount()) {
                i = this.f8246f.getCount() - 1;
            }
            int i3 = this.f8263w;
            int i4 = this.f8247g;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f8240c.size(); i5++) {
                    this.f8240c.get(i5).f8279c = true;
                }
            }
            if (this.f8247g == i) {
                z3 = false;
            }
            if (this.f8229P) {
                this.f8247g = i;
                if (z3 && (onPageChangeListener2 = this.f8232S) != null) {
                    onPageChangeListener2.onPageSelected(i);
                }
                if (z3 && (onPageChangeListener = this.f8233T) != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                requestLayout();
                return;
            }
            m14250e(i);
            m14274a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: b */
    public C2861d m14260b(int i) {
        for (int i2 = 0; i2 < this.f8240c.size(); i2++) {
            C2861d dVar = this.f8240c.get(i2);
            if (dVar.f8278b == i) {
                return dVar;
            }
        }
        return null;
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    /* renamed from: b */
    public final void m14257b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.setLayerType(getChildAt(i), z ? 2 : 0, null);
        }
    }

    /* renamed from: b */
    public final boolean m14261b(float f) {
        boolean z;
        float f2 = this.f8217D - f;
        this.f8217D = f;
        float scrollY = getScrollY() + f2;
        float clientHeight = getClientHeight();
        float f3 = this.f8257q * clientHeight;
        float f4 = this.f8258r * clientHeight;
        boolean z2 = false;
        C2861d dVar = this.f8240c.get(0);
        ArrayList<C2861d> arrayList = this.f8240c;
        boolean z3 = true;
        C2861d dVar2 = arrayList.get(arrayList.size() - 1);
        if (dVar.f8278b != 0) {
            f3 = dVar.f8281e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (dVar2.f8278b != this.f8246f.getCount() - 1) {
            f4 = dVar2.f8281e * clientHeight;
            z3 = false;
        }
        if (scrollY < f3) {
            if (z) {
                z2 = this.f8227N.onPull(Math.abs(f3 - scrollY) / clientHeight);
            }
            scrollY = f3;
        } else if (scrollY > f4) {
            if (z3) {
                z2 = this.f8228O.onPull(Math.abs(scrollY - f4) / clientHeight);
            }
            scrollY = f4;
        }
        int i = (int) scrollY;
        this.f8216C += scrollY - i;
        scrollTo(getScrollX(), i);
        m14252d(i);
        return z2;
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8240c = new ArrayList<>();
        this.f8242d = new C2861d();
        this.f8244e = new Rect();
        this.f8248h = -1;
        this.f8249i = null;
        this.f8250j = null;
        this.f8257q = -3.4028235E38f;
        this.f8258r = Float.MAX_VALUE;
        this.f8263w = 1;
        this.f8220G = -1;
        this.f8229P = true;
        this.f8241c0 = new RunnableC2860c();
        this.f8243d0 = 0;
        this.f8245e0 = new int[2];
        m14253d();
    }

    /* renamed from: c */
    public boolean m14255c(int i) {
        if (this.f8246f == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i < 0 ? scrollY > ((int) (((float) clientHeight) * this.f8257q)) : i > 0 && scrollY < ((int) (((float) clientHeight) * this.f8258r));
    }

    /* renamed from: d */
    public final boolean m14252d(int i) {
        if (this.f8240c.size() == 0) {
            this.f8230Q = false;
            m14279a(0, 0.0f, 0);
            if (this.f8230Q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C2861d c = m14256c();
        int clientHeight = getClientHeight();
        int i2 = this.f8253m;
        int i3 = clientHeight + i2;
        float f = clientHeight;
        int i4 = c.f8278b;
        float f2 = ((i / f) - c.f8281e) / (c.f8280d + (i2 / f));
        this.f8230Q = false;
        m14279a(i4, f2, (int) (i3 * f2));
        if (this.f8230Q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: a */
    public final void m14274a(int i, boolean z, int i2, boolean z2) {
        ViewPager.OnPageChangeListener onPageChangeListener;
        ViewPager.OnPageChangeListener onPageChangeListener2;
        ViewPager.OnPageChangeListener onPageChangeListener3;
        ViewPager.OnPageChangeListener onPageChangeListener4;
        C2861d b = m14260b(i);
        int clientHeight = b != null ? (int) (getClientHeight() * Math.max(this.f8257q, Math.min(b.f8281e, this.f8258r))) : 0;
        if (z) {
            m14276a(0, clientHeight, i2);
            if (z2 && (onPageChangeListener4 = this.f8232S) != null) {
                onPageChangeListener4.onPageSelected(i);
            }
            if (z2 && (onPageChangeListener3 = this.f8233T) != null) {
                onPageChangeListener3.onPageSelected(i);
                return;
            }
            return;
        }
        if (z2 && (onPageChangeListener2 = this.f8232S) != null) {
            onPageChangeListener2.onPageSelected(i);
        }
        if (z2 && (onPageChangeListener = this.f8233T) != null) {
            onPageChangeListener.onPageSelected(i);
        }
        m14263a(false);
        scrollTo(0, clientHeight);
        m14252d(clientHeight);
    }

    /* renamed from: b */
    public final void m14262b() {
        this.f8264x = false;
        this.f8265y = false;
        VelocityTracker velocityTracker = this.f8221H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8221H = null;
        }
    }

    /* renamed from: a */
    public float m14282a(float f) {
        double d;
        Double.isNaN(f - 0.5f);
        return (float) Math.sin((float) (d * 0.4712389167638204d));
    }

    /* renamed from: a */
    public void m14276a(int i, int i2, int i3) {
        int i4;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i5 = i - scrollX;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m14263a(false);
            m14248g();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i7 = clientHeight / 2;
        float f = clientHeight;
        float f2 = i7;
        float a = f2 + (m14282a(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i5) / ((f * this.f8246f.getPageWidth(this.f8247g)) + this.f8253m)) + 1.0f) * 100.0f);
        }
        this.f8251k.startScroll(scrollX, scrollY, i5, i6, Math.min(i4, 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* renamed from: a */
    public C2861d m14277a(int i, int i2) {
        C2861d dVar = new C2861d();
        dVar.f8278b = i;
        dVar.f8277a = this.f8246f.instantiateItem((ViewGroup) this, i);
        dVar.f8280d = this.f8246f.getPageWidth(i);
        if (i2 < 0 || i2 >= this.f8240c.size()) {
            this.f8240c.add(dVar);
        } else {
            this.f8240c.add(i2, dVar);
        }
        return dVar;
    }

    /* renamed from: a */
    public void m14283a() {
        int count = this.f8246f.getCount();
        this.f8238b = count;
        boolean z = this.f8240c.size() < (this.f8263w * 2) + 1 && this.f8240c.size() < count;
        int i = this.f8247g;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f8240c.size()) {
            C2861d dVar = this.f8240c.get(i2);
            int itemPosition = this.f8246f.getItemPosition(dVar.f8277a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f8240c.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f8246f.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f8246f.destroyItem((ViewGroup) this, dVar.f8278b, dVar.f8277a);
                    int i3 = this.f8247g;
                    if (i3 == dVar.f8278b) {
                        i = Math.max(0, Math.min(i3, count - 1));
                    }
                } else {
                    int i4 = dVar.f8278b;
                    if (i4 != itemPosition) {
                        if (i4 == this.f8247g) {
                            i = itemPosition;
                        }
                        dVar.f8278b = itemPosition;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f8246f.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f8240c, f8211g0);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i5).getLayoutParams();
                if (!layoutParams.f8267a) {
                    layoutParams.f8269c = 0.0f;
                }
            }
            m14273a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: e */
    public boolean m14251e() {
        PagerAdapter pagerAdapter = this.f8246f;
        if (pagerAdapter == null || this.f8247g >= pagerAdapter.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.f8247g + 1, true);
        return true;
    }

    /* renamed from: a */
    public final void m14266a(C2861d dVar, int i, C2861d dVar2) {
        int i2;
        int i3;
        C2861d dVar3;
        C2861d dVar4;
        int count = this.f8246f.getCount();
        int clientHeight = getClientHeight();
        float f = clientHeight > 0 ? this.f8253m / clientHeight : 0.0f;
        if (dVar2 != null) {
            int i4 = dVar2.f8278b;
            int i5 = dVar.f8278b;
            if (i4 < i5) {
                int i6 = 0;
                float f2 = dVar2.f8281e + dVar2.f8280d + f;
                while (true) {
                    i4++;
                    if (i4 > dVar.f8278b || i6 >= this.f8240c.size()) {
                        break;
                    }
                    C2861d dVar5 = this.f8240c.get(i6);
                    while (true) {
                        dVar4 = dVar5;
                        if (i4 <= dVar4.f8278b || i6 >= this.f8240c.size() - 1) {
                            break;
                        }
                        i6++;
                        dVar5 = this.f8240c.get(i6);
                    }
                    while (i4 < dVar4.f8278b) {
                        f2 += this.f8246f.getPageWidth(i4) + f;
                        i4++;
                    }
                    dVar4.f8281e = f2;
                    f2 += dVar4.f8280d + f;
                }
            } else if (i4 > i5) {
                int size = this.f8240c.size() - 1;
                float f3 = dVar2.f8281e;
                while (true) {
                    i4--;
                    if (i4 < dVar.f8278b || size < 0) {
                        break;
                    }
                    C2861d dVar6 = this.f8240c.get(size);
                    while (true) {
                        dVar3 = dVar6;
                        if (i4 >= dVar3.f8278b || size <= 0) {
                            break;
                        }
                        size--;
                        dVar6 = this.f8240c.get(size);
                    }
                    while (i4 > dVar3.f8278b) {
                        f3 -= this.f8246f.getPageWidth(i4) + f;
                        i4--;
                    }
                    f3 -= dVar3.f8280d + f;
                    dVar3.f8281e = f3;
                }
            }
        }
        int size2 = this.f8240c.size();
        float f4 = dVar.f8281e;
        int i7 = dVar.f8278b;
        int i8 = i7 - 1;
        this.f8257q = i7 == 0 ? f4 : -3.4028235E38f;
        int i9 = count - 1;
        this.f8258r = dVar.f8278b == i9 ? (dVar.f8281e + dVar.f8280d) - 1.0f : Float.MAX_VALUE;
        int i10 = i - 1;
        while (i10 >= 0) {
            C2861d dVar7 = this.f8240c.get(i10);
            while (true) {
                i3 = dVar7.f8278b;
                if (i8 <= i3) {
                    break;
                }
                i8--;
                f4 -= this.f8246f.getPageWidth(i8) + f;
            }
            f4 -= dVar7.f8280d + f;
            dVar7.f8281e = f4;
            if (i3 == 0) {
                this.f8257q = f4;
            }
            i10--;
            i8--;
        }
        float f5 = dVar.f8281e + dVar.f8280d + f;
        int i11 = dVar.f8278b + 1;
        int i12 = i + 1;
        while (i12 < size2) {
            C2861d dVar8 = this.f8240c.get(i12);
            while (true) {
                i2 = dVar8.f8278b;
                if (i11 >= i2) {
                    break;
                }
                i11++;
                f5 += this.f8246f.getPageWidth(i11) + f;
            }
            if (i2 == i9) {
                this.f8258r = (dVar8.f8280d + f5) - 1.0f;
            }
            dVar8.f8281e = f5;
            f5 += dVar8.f8280d + f;
            i12++;
            i11++;
        }
    }

    /* renamed from: a */
    public C2861d m14268a(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m14259b(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: a */
    public final void m14275a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f8240c.isEmpty()) {
            C2861d b = m14260b(this.f8247g);
            int min = (int) ((b != null ? Math.min(b.f8281e, this.f8258r) : 0.0f) * ((i - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                m14263a(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
        scrollTo(getScrollX(), scrollY);
        if (!this.f8251k.isFinished()) {
            this.f8251k.startScroll(0, scrollY, 0, (int) (m14260b(this.f8247g).f8281e * i), this.f8251k.getDuration() - this.f8251k.timePassed());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m14279a(int i, float f, int i2) {
        int top;
        if (this.f8231R > 0) {
            int scrollY = getScrollY();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int height = getHeight();
            int childCount = getChildCount();
            int i3 = paddingBottom;
            int i4 = paddingTop;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f8267a) {
                    int i6 = layoutParams.f8268b & 112;
                    if (i6 != 16) {
                        if (i6 == 48) {
                            i4 = childAt.getHeight() + i4;
                        } else if (i6 != 80) {
                            i4 = i4;
                        } else {
                            i4 = (height - i3) - childAt.getMeasuredHeight();
                            i3 += childAt.getMeasuredHeight();
                        }
                        top = (i4 + scrollY) - childAt.getTop();
                        if (top != 0) {
                            childAt.offsetTopAndBottom(top);
                        }
                    } else {
                        i4 = Math.max((height - childAt.getMeasuredHeight()) / 2, i4);
                    }
                    i4 = i4;
                    top = (i4 + scrollY) - childAt.getTop();
                    if (top != 0) {
                    }
                }
            }
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f8232S;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        ViewPager.OnPageChangeListener onPageChangeListener2 = this.f8233T;
        if (onPageChangeListener2 != null) {
            onPageChangeListener2.onPageScrolled(i, f, i2);
        }
        if (this.f8235V != null) {
            int scrollY2 = getScrollY();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f8267a) {
                    this.f8235V.transformPage(childAt2, (childAt2.getTop() - scrollY2) / getClientHeight());
                }
            }
        }
        this.f8230Q = true;
    }

    /* renamed from: a */
    public final void m14263a(boolean z) {
        boolean z2 = this.f8243d0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f8251k.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f8251k.getCurrX();
            int currY = this.f8251k.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.f8262v = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f8240c.size(); i++) {
            C2861d dVar = this.f8240c.get(i);
            if (dVar.f8279c) {
                dVar.f8279c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.postOnAnimation(this, this.f8241c0);
        } else {
            this.f8241c0.run();
        }
    }

    /* renamed from: a */
    public final boolean m14281a(float f, float f2) {
        return (f < ((float) this.f8214A) && f2 > 0.0f) || (f > ((float) (getHeight() - this.f8214A)) && f2 < 0.0f);
    }

    /* renamed from: a */
    public final int m14278a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f8224K || Math.abs(i2) <= this.f8222I) {
            i = (int) (i + f + (i >= this.f8247g ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f8240c.size() <= 0) {
            return i;
        }
        ArrayList<C2861d> arrayList = this.f8240c;
        return Math.max(this.f8240c.get(0).f8278b, Math.min(i, arrayList.get(arrayList.size() - 1).f8278b));
    }

    /* renamed from: a */
    public final void m14269a(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f8220G) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f8217D = MotionEventCompat.getY(motionEvent, i);
            this.f8220G = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.f8221H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: a */
    public boolean m14267a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if ((childAt instanceof LYControlWindowView) && childAt.getVisibility() == 0) {
                    childAt.getLocationOnScreen(this.f8245e0);
                    int[] iArr = this.f8245e0;
                    int i5 = iArr[0];
                    int i6 = iArr[1];
                    int measuredWidth = childAt.getMeasuredWidth() + i5;
                    int measuredHeight = childAt.getMeasuredHeight() + i6;
                    if (i3 >= i6 && i3 <= measuredHeight && i2 >= i5 && i2 <= measuredWidth) {
                        return true;
                    }
                }
                int i7 = i3 + scrollY;
                if (i7 >= childAt.getTop() && i7 < childAt.getBottom() && (i4 = i2 + scrollX) >= childAt.getLeft() && i4 < childAt.getRight() && m14267a(childAt, true, i, i4 - childAt.getLeft(), i7 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.canScrollVertically(view, -i);
    }

    /* renamed from: a */
    public boolean m14270a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return m14280a(17);
            }
            if (keyCode == 22) {
                return m14280a(66);
            }
            if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (keyEvent.hasNoModifiers()) {
                    return m14280a(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m14280a(1);
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m14280a(int i) {
        boolean z;
        View findFocus = findFocus();
        boolean z2 = false;
        View view = null;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    } else if (parent == this) {
                        z = true;
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(ViewPager.TAG, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 33 || i == 1) {
                z2 = m14249f();
            } else if (i == 130 || i == 2) {
                z2 = m14251e();
            }
        } else if (i == 33) {
            int i2 = m14271a(this.f8244e, findNextFocus).top;
            int i3 = m14271a(this.f8244e, view).top;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m14249f();
            }
        } else if (i == 130) {
            int i4 = m14271a(this.f8244e, findNextFocus).bottom;
            int i5 = m14271a(this.f8244e, view).bottom;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m14251e();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    public final Rect m14271a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
