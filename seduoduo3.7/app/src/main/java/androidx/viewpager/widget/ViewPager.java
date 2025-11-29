package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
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
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: a */
    public static final int[] f6362a = {16842931};

    /* renamed from: b */
    public static final Comparator<ItemInfo> f6363b = new Comparator<ItemInfo>() { // from class: androidx.viewpager.widget.ViewPager.1
        /* renamed from: a */
        public int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.f6424b - itemInfo2.f6424b;
        }
    };

    /* renamed from: c */
    public static final Interpolator f6364c = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: d */
    public static final ViewPositionComparator f6365d = new ViewPositionComparator();

    /* renamed from: A */
    public boolean f6366A;

    /* renamed from: C */
    public boolean f6368C;

    /* renamed from: D */
    public boolean f6369D;

    /* renamed from: E */
    public int f6370E;

    /* renamed from: F */
    public int f6371F;

    /* renamed from: G */
    public int f6372G;

    /* renamed from: H */
    public float f6373H;

    /* renamed from: I */
    public float f6374I;

    /* renamed from: J */
    public float f6375J;

    /* renamed from: K */
    public float f6376K;

    /* renamed from: M */
    public VelocityTracker f6378M;

    /* renamed from: N */
    public int f6379N;

    /* renamed from: O */
    public int f6380O;

    /* renamed from: P */
    public int f6381P;

    /* renamed from: Q */
    public int f6382Q;

    /* renamed from: R */
    public boolean f6383R;

    /* renamed from: S */
    public EdgeEffect f6384S;

    /* renamed from: T */
    public EdgeEffect f6385T;

    /* renamed from: W */
    public boolean f6388W;

    /* renamed from: aa */
    public int f6389aa;

    /* renamed from: ba */
    public List<OnPageChangeListener> f6390ba;

    /* renamed from: ca */
    public OnPageChangeListener f6391ca;

    /* renamed from: da */
    public OnPageChangeListener f6392da;

    /* renamed from: e */
    public int f6393e;

    /* renamed from: ea */
    public List<OnAdapterChangeListener> f6394ea;

    /* renamed from: fa */
    public PageTransformer f6396fa;

    /* renamed from: ga */
    public int f6398ga;

    /* renamed from: ha */
    public int f6400ha;

    /* renamed from: i */
    public PagerAdapter f6401i;

    /* renamed from: ia */
    public ArrayList<View> f6402ia;

    /* renamed from: j */
    public int f6403j;

    /* renamed from: n */
    public Scroller f6409n;

    /* renamed from: o */
    public boolean f6410o;

    /* renamed from: p */
    public PagerObserver f6411p;

    /* renamed from: q */
    public int f6412q;

    /* renamed from: r */
    public Drawable f6413r;

    /* renamed from: s */
    public int f6414s;

    /* renamed from: t */
    public int f6415t;

    /* renamed from: w */
    public int f6418w;

    /* renamed from: x */
    public int f6419x;

    /* renamed from: y */
    public boolean f6420y;

    /* renamed from: z */
    public boolean f6421z;

    /* renamed from: f */
    public final ArrayList<ItemInfo> f6395f = new ArrayList<>();

    /* renamed from: g */
    public final ItemInfo f6397g = new ItemInfo();

    /* renamed from: h */
    public final Rect f6399h = new Rect();

    /* renamed from: k */
    public int f6405k = -1;

    /* renamed from: l */
    public Parcelable f6407l = null;

    /* renamed from: m */
    public ClassLoader f6408m = null;

    /* renamed from: u */
    public float f6416u = -3.4028235E38f;

    /* renamed from: v */
    public float f6417v = Float.MAX_VALUE;

    /* renamed from: B */
    public int f6367B = 1;

    /* renamed from: L */
    public int f6377L = -1;

    /* renamed from: U */
    public boolean f6386U = true;

    /* renamed from: V */
    public boolean f6387V = false;

    /* renamed from: ja */
    public final Runnable f6404ja = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m36226g();
        }
    };

    /* renamed from: ka */
    public int f6406ka = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ItemInfo {

        /* renamed from: a */
        public Object f6423a;

        /* renamed from: b */
        public int f6424b;

        /* renamed from: c */
        public boolean f6425c;

        /* renamed from: d */
        public float f6426d;

        /* renamed from: e */
        public float f6427e;
    }

    /* loaded from: classes.dex */
    public interface OnAdapterChangeListener {
        /* renamed from: a */
        void mo19784a(@NonNull ViewPager viewPager, @Nullable PagerAdapter pagerAdapter, @Nullable PagerAdapter pagerAdapter2);
    }

    /* loaded from: classes.dex */
    public interface OnPageChangeListener {
        /* renamed from: a */
        void mo3499a(int i);

        /* renamed from: a */
        void mo3498a(int i, float f, @AbstractC0070Px int i2);

        /* renamed from: b */
        void mo3497b(int i);
    }

    /* loaded from: classes.dex */
    public interface PageTransformer {
        /* renamed from: a */
        void mo31440a(@NonNull View view, float f);
    }

    /* loaded from: classes.dex */
    private class PagerObserver extends DataSetObserver {
        public PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m36266a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m36266a();
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.ViewPager.SavedState.1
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
        public int f6434c;

        /* renamed from: d */
        public Parcelable f6435d;

        /* renamed from: e */
        public ClassLoader f6436e;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f6434c + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f6434c);
            parcel.writeParcelable(this.f6435d, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.f6434c = parcel.readInt();
            this.f6435d = parcel.readParcelable(classLoader);
            this.f6436e = classLoader;
        }
    }

    /* loaded from: classes.dex */
    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3499a(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: a */
        public void mo3498a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* renamed from: b */
        public void mo3497b(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ViewPositionComparator implements Comparator<View> {
        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f6428a;
            if (z != layoutParams2.f6428a) {
                return z ? 1 : -1;
            }
            return layoutParams.f6432e - layoutParams2.f6432e;
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        m36232d();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f6421z != z) {
            this.f6421z = z;
        }
    }

    /* renamed from: a */
    public void m36248a(@NonNull OnAdapterChangeListener onAdapterChangeListener) {
        if (this.f6394ea == null) {
            this.f6394ea = new ArrayList();
        }
        this.f6394ea.add(onAdapterChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        ItemInfo b;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (b = m36241b(childAt)) != null && b.f6424b == this.f6403j) {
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
        ItemInfo b;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = m36241b(childAt)) != null && b.f6424b == this.f6403j) {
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
        layoutParams2.f6428a |= m36235c(view);
        if (!this.f6420y) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f6428a) {
            layoutParams2.f6431d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: b */
    public void m36240b(@NonNull OnAdapterChangeListener onAdapterChangeListener) {
        List<OnAdapterChangeListener> list = this.f6394ea;
        if (list != null) {
            list.remove(onAdapterChangeListener);
        }
    }

    /* renamed from: c */
    public OnPageChangeListener m36234c(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.f6392da;
        this.f6392da = onPageChangeListener;
        return onPageChangeListener2;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f6401i == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f6416u)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f6417v));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f6410o = true;
        if (this.f6409n.isFinished() || !this.f6409n.computeScrollOffset()) {
            m36246a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f6409n.getCurrX();
        int currY = this.f6409n.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m36229e(currX)) {
                this.f6409n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m39662O(this);
    }

    /* renamed from: d */
    public void m36232d() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f6409n = new Scroller(context, f6364c);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f6372G = viewConfiguration.getScaledPagingTouchSlop();
        this.f6379N = (int) (400.0f * f);
        this.f6380O = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6384S = new EdgeEffect(context);
        this.f6385T = new EdgeEffect(context);
        this.f6381P = (int) (25.0f * f);
        this.f6382Q = (int) (2.0f * f);
        this.f6370E = (int) (f * 16.0f);
        ViewCompat.m39642a(this, new MyAccessibilityDelegate());
        if (ViewCompat.m39593p(this) == 0) {
            ViewCompat.m39602h(this, 1);
        }
        ViewCompat.m39640a(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.ViewPager.4

            /* renamed from: a */
            public final Rect f6422a = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo19878a(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat b = ViewCompat.m39621b(view, windowInsetsCompat);
                if (b.m39479l()) {
                    return b;
                }
                Rect rect = this.f6422a;
                rect.left = b.m39483h();
                rect.top = b.m39481j();
                rect.right = b.m39482i();
                rect.bottom = b.m39484g();
                int childCount = ViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat a = ViewCompat.m39638a(ViewPager.this.getChildAt(i), b);
                    rect.left = Math.min(a.m39483h(), rect.left);
                    rect.top = Math.min(a.m39481j(), rect.top);
                    rect.right = Math.min(a.m39482i(), rect.right);
                    rect.bottom = Math.min(a.m39484g(), rect.bottom);
                }
                return b.m39490b(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m36253a(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo b;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (b = m36241b(childAt)) != null && b.f6424b == this.f6403j && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f6401i) != null && pagerAdapter.mo8677a() > 1)) {
            if (!this.f6384S.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f6416u * width);
                this.f6384S.setSize(height, width);
                z = false | this.f6384S.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f6385T.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f6417v + 1.0f)) * width2);
                this.f6385T.setSize(height2, width2);
                z |= this.f6385T.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f6384S.finish();
            this.f6385T.finish();
        }
        if (z) {
            ViewCompat.m39662O(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f6413r;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: e */
    public final boolean m36229e(int i) {
        if (this.f6395f.size() != 0) {
            ItemInfo c = m36237c();
            int clientWidth = getClientWidth();
            int i2 = this.f6412q;
            int i3 = clientWidth + i2;
            float f = clientWidth;
            int i4 = c.f6424b;
            float f2 = ((i / f) - c.f6427e) / (c.f6426d + (i2 / f));
            this.f6388W = false;
            m36242b(i4, f2, (int) (i3 * f2));
            if (this.f6388W) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f6386U) {
            return false;
        } else {
            this.f6388W = false;
            m36242b(0, 0.0f, 0);
            if (this.f6388W) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        if (r9 == r10) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        r8 = null;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m36227f(int r18) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m36227f(int):void");
    }

    /* renamed from: g */
    public void m36226g() {
        m36227f(this.f6403j);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f6401i;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f6400ha == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f6402ia.get(i2).getLayoutParams()).f6433f;
    }

    public int getCurrentItem() {
        return this.f6403j;
    }

    public int getOffscreenPageLimit() {
        return this.f6367B;
    }

    public int getPageMargin() {
        return this.f6412q;
    }

    /* renamed from: h */
    public final void m36225h() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f6428a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: i */
    public final boolean m36224i() {
        this.f6377L = -1;
        m36245b();
        this.f6384S.onRelease();
        this.f6385T.onRelease();
        return this.f6384S.isFinished() || this.f6385T.isFinished();
    }

    /* renamed from: j */
    public final void m36223j() {
        if (this.f6400ha != 0) {
            ArrayList<View> arrayList = this.f6402ia;
            if (arrayList == null) {
                this.f6402ia = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f6402ia.add(getChildAt(i));
            }
            Collections.sort(this.f6402ia, f6365d);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6386U = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f6404ja);
        Scroller scroller = this.f6409n;
        if (scroller != null && !scroller.isFinished()) {
            this.f6409n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f6412q > 0 && this.f6413r != null && this.f6395f.size() > 0 && this.f6401i != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f3 = this.f6412q / width2;
            int i = 0;
            ItemInfo itemInfo = this.f6395f.get(0);
            float f4 = itemInfo.f6427e;
            int size = this.f6395f.size();
            int i2 = itemInfo.f6424b;
            int i3 = this.f6395f.get(size - 1).f6424b;
            while (i2 < i3) {
                while (i2 > itemInfo.f6424b && i < size) {
                    i++;
                    itemInfo = this.f6395f.get(i);
                }
                if (i2 == itemInfo.f6424b) {
                    float f5 = itemInfo.f6427e;
                    float f6 = itemInfo.f6426d;
                    f = (f5 + f6) * width2;
                    f4 = f5 + f6 + f3;
                } else {
                    float d = this.f6401i.m36271d(i2);
                    f = (f4 + d) * width2;
                    f4 += d + f3;
                }
                if (this.f6412q + f > scrollX) {
                    f2 = f3;
                    this.f6413r.setBounds(Math.round(f), this.f6414s, Math.round(this.f6412q + f), this.f6415t);
                    this.f6413r.draw(canvas);
                } else {
                    f2 = f3;
                }
                if (f <= scrollX + width) {
                    i2++;
                    f3 = f2;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m36224i();
            return false;
        }
        if (action != 0) {
            if (this.f6368C) {
                return true;
            }
            if (this.f6369D) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f6375J = x;
            this.f6373H = x;
            float y = motionEvent.getY();
            this.f6376K = y;
            this.f6374I = y;
            this.f6377L = motionEvent.getPointerId(0);
            this.f6369D = false;
            this.f6410o = true;
            this.f6409n.computeScrollOffset();
            if (this.f6406ka != 2 || Math.abs(this.f6409n.getFinalX() - this.f6409n.getCurrX()) <= this.f6382Q) {
                m36246a(false);
                this.f6368C = false;
            } else {
                this.f6409n.abortAnimation();
                this.f6366A = false;
                m36226g();
                this.f6368C = true;
                m36233c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f6377L;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f6373H;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f6376K);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m36264a(this.f6373H, f) || !m36250a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f6372G && abs * 0.5f > abs2) {
                        this.f6368C = true;
                        m36233c(true);
                        setScrollState(1);
                        this.f6373H = i2 > 0 ? this.f6375J + this.f6372G : this.f6375J - this.f6372G;
                        this.f6374I = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f6372G) {
                        this.f6369D = true;
                    }
                    if (this.f6368C && m36244b(x2)) {
                        ViewCompat.m39662O(this);
                    }
                } else {
                    this.f6373H = x2;
                    this.f6374I = y2;
                    this.f6369D = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m36252a(motionEvent);
        }
        if (this.f6378M == null) {
            this.f6378M = VelocityTracker.obtain();
        }
        this.f6378M.addMovement(motionEvent);
        return this.f6368C;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ItemInfo b;
        int i5;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = paddingBottom;
        int i10 = 0;
        int i11 = paddingTop;
        int i12 = paddingLeft;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f6428a) {
                    int i14 = layoutParams.f6429b;
                    int i15 = i14 & 7;
                    int i16 = i14 & 112;
                    if (i15 == 1) {
                        i5 = Math.max((i7 - childAt.getMeasuredWidth()) / 2, i12);
                    } else if (i15 == 3) {
                        i12 = childAt.getMeasuredWidth() + i12;
                        i5 = i12;
                    } else if (i15 != 5) {
                        i5 = i12;
                    } else {
                        i5 = (i7 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i16 == 16) {
                        i6 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, i11);
                    } else if (i16 == 48) {
                        i11 = childAt.getMeasuredHeight() + i11;
                        i6 = i11;
                    } else if (i16 != 80) {
                        i6 = i11;
                    } else {
                        i6 = (i8 - i9) - childAt.getMeasuredHeight();
                        i9 += childAt.getMeasuredHeight();
                    }
                    int i17 = i5 + scrollX;
                    childAt.layout(i17, i6, childAt.getMeasuredWidth() + i17, i6 + childAt.getMeasuredHeight());
                    i10++;
                }
            }
        }
        int i18 = (i7 - i12) - paddingRight;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f6428a && (b = m36241b(childAt2)) != null) {
                    float f = i18;
                    int i20 = ((int) (b.f6427e * f)) + i12;
                    if (layoutParams2.f6431d) {
                        layoutParams2.f6431d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f6430c), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec((i8 - i11) - i9, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
                    }
                    childAt2.layout(i20, i11, childAt2.getMeasuredWidth() + i20, childAt2.getMeasuredHeight() + i11);
                }
            }
        }
        this.f6414s = i11;
        this.f6415t = i8 - i9;
        this.f6389aa = i10;
        if (this.f6386U) {
            z2 = false;
            m36257a(this.f6403j, false, 0, false);
        } else {
            z2 = false;
        }
        this.f6386U = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        ItemInfo b;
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
            if (childAt.getVisibility() == 0 && (b = m36241b(childAt)) != null && b.f6424b == this.f6403j && childAt.requestFocus(i, rect)) {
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
        super.onRestoreInstanceState(savedState.m39150a());
        PagerAdapter pagerAdapter = this.f6401i;
        if (pagerAdapter != null) {
            pagerAdapter.mo36283a(savedState.f6435d, savedState.f6436e);
            m36256a(savedState.f6434c, false, true);
            return;
        }
        this.f6405k = savedState.f6434c;
        this.f6407l = savedState.f6435d;
        this.f6408m = savedState.f6436e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6434c = this.f6403j;
        PagerAdapter pagerAdapter = this.f6401i;
        if (pagerAdapter != null) {
            savedState.f6435d = pagerAdapter.mo36278b();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f6412q;
            m36258a(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        if (this.f6383R) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f6401i) == null || pagerAdapter.mo8677a() == 0) {
            return false;
        }
        if (this.f6378M == null) {
            this.f6378M = VelocityTracker.obtain();
        }
        this.f6378M.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f6409n.abortAnimation();
            this.f6366A = false;
            m36226g();
            float x = motionEvent.getX();
            this.f6375J = x;
            this.f6373H = x;
            float y = motionEvent.getY();
            this.f6376K = y;
            this.f6374I = y;
            this.f6377L = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f6368C) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f6377L);
                    if (findPointerIndex == -1) {
                        z = m36224i();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f6373H);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f6374I);
                        if (abs > this.f6372G && abs > abs2) {
                            this.f6368C = true;
                            m36233c(true);
                            float f = this.f6375J;
                            this.f6373H = x2 - f > 0.0f ? f + this.f6372G : f - this.f6372G;
                            this.f6374I = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f6368C) {
                    z = false | m36244b(motionEvent.getX(motionEvent.findPointerIndex(this.f6377L)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.f6373H = motionEvent.getX(actionIndex);
                    this.f6377L = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    m36252a(motionEvent);
                    this.f6373H = motionEvent.getX(motionEvent.findPointerIndex(this.f6377L));
                }
            } else if (this.f6368C) {
                m36257a(this.f6403j, true, 0, false);
                z = m36224i();
            }
        } else if (this.f6368C) {
            VelocityTracker velocityTracker = this.f6378M;
            velocityTracker.computeCurrentVelocity(1000, this.f6380O);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f6377L);
            this.f6366A = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ItemInfo c = m36237c();
            float f2 = clientWidth;
            m36255a(m36261a(c.f6424b, ((scrollX / f2) - c.f6427e) / (c.f6426d + (this.f6412q / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f6377L)) - this.f6375J)), true, true, xVelocity);
            z = m36224i();
        }
        if (z) {
            ViewCompat.m39662O(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f6420y) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(@Nullable PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f6401i;
        if (pagerAdapter2 != null) {
            pagerAdapter2.m36277b((DataSetObserver) null);
            this.f6401i.mo36274b((ViewGroup) this);
            for (int i = 0; i < this.f6395f.size(); i++) {
                ItemInfo itemInfo = this.f6395f.get(i);
                this.f6401i.mo8666a((ViewGroup) this, itemInfo.f6424b, itemInfo.f6423a);
            }
            this.f6401i.mo36279a((ViewGroup) this);
            this.f6395f.clear();
            m36225h();
            this.f6403j = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f6401i;
        this.f6401i = pagerAdapter;
        this.f6393e = 0;
        if (this.f6401i != null) {
            if (this.f6411p == null) {
                this.f6411p = new PagerObserver();
            }
            this.f6401i.m36277b(this.f6411p);
            this.f6366A = false;
            boolean z = this.f6386U;
            this.f6386U = true;
            this.f6393e = this.f6401i.mo8677a();
            if (this.f6405k >= 0) {
                this.f6401i.mo36283a(this.f6407l, this.f6408m);
                m36256a(this.f6405k, false, true);
                this.f6405k = -1;
                this.f6407l = null;
                this.f6408m = null;
            } else if (!z) {
                m36226g();
            } else {
                requestLayout();
            }
        }
        List<OnAdapterChangeListener> list = this.f6394ea;
        if (!(list == null || list.isEmpty())) {
            int size = this.f6394ea.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f6394ea.get(i2).mo19784a(this, pagerAdapter3, pagerAdapter);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.f6366A = false;
        m36256a(i, !this.f6386U, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f6367B) {
            this.f6367B = i;
            m36226g();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.f6391ca = onPageChangeListener;
    }

    public void setPageMargin(int i) {
        int i2 = this.f6412q;
        this.f6412q = i;
        int width = getWidth();
        m36258a(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f6413r = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.f6406ka != i) {
            this.f6406ka = i;
            if (this.f6396fa != null) {
                m36238b(i != 0);
            }
            m36236c(i);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6413r;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f6428a;

        /* renamed from: b */
        public int f6429b;

        /* renamed from: c */
        public float f6430c = 0.0f;

        /* renamed from: d */
        public boolean f6431d;

        /* renamed from: e */
        public int f6432e;

        /* renamed from: f */
        public int f6433f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f6362a);
            this.f6429b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: c */
    public static boolean m36235c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    /* renamed from: b */
    public void m36239b(@NonNull OnPageChangeListener onPageChangeListener) {
        List<OnPageChangeListener> list = this.f6390ba;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    /* renamed from: a */
    public void mo31484a(int i, boolean z) {
        this.f6366A = false;
        m36256a(i, z, false);
    }

    /* renamed from: b */
    public ItemInfo m36241b(View view) {
        for (int i = 0; i < this.f6395f.size(); i++) {
            ItemInfo itemInfo = this.f6395f.get(i);
            if (this.f6401i.mo8668a(view, itemInfo.f6423a)) {
                return itemInfo;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final void m36236c(int i) {
        OnPageChangeListener onPageChangeListener = this.f6391ca;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo3499a(i);
        }
        List<OnPageChangeListener> list = this.f6390ba;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = this.f6390ba.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo3499a(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f6392da;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo3499a(i);
        }
    }

    public void setPageMarginDrawable(@DrawableRes int i) {
        setPageMarginDrawable(ContextCompat.m40140c(getContext(), i));
    }

    /* renamed from: a */
    public void m36256a(int i, boolean z, boolean z2) {
        m36255a(i, z, z2, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        public MyAccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo19505a(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m39409b((CharSequence) ViewPager.class.getName());
            accessibilityNodeInfoCompat.m39365m(m36221b());
            if (ViewPager.this.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.m39432a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.m39432a(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: b */
        public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
            PagerAdapter pagerAdapter;
            super.mo20675b(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m36221b());
            if (accessibilityEvent.getEventType() == 4096 && (pagerAdapter = ViewPager.this.f6401i) != null) {
                accessibilityEvent.setItemCount(pagerAdapter.mo8677a());
                accessibilityEvent.setFromIndex(ViewPager.this.f6403j);
                accessibilityEvent.setToIndex(ViewPager.this.f6403j);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo19877a(View view, int i, Bundle bundle) {
            if (super.mo19877a(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f6403j - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f6403j + 1);
                return true;
            }
        }

        /* renamed from: b */
        public final boolean m36221b() {
            PagerAdapter pagerAdapter = ViewPager.this.f6401i;
            return pagerAdapter != null && pagerAdapter.mo8677a() > 1;
        }
    }

    /* renamed from: a */
    public void m36255a(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.f6401i;
        if (pagerAdapter == null || pagerAdapter.mo8677a() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f6403j != i || this.f6395f.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f6401i.mo8677a()) {
                i = this.f6401i.mo8677a() - 1;
            }
            int i3 = this.f6367B;
            int i4 = this.f6403j;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f6395f.size(); i5++) {
                    this.f6395f.get(i5).f6425c = true;
                }
            }
            if (this.f6403j == i) {
                z3 = false;
            }
            if (this.f6386U) {
                this.f6403j = i;
                if (z3) {
                    m36243b(i);
                }
                requestLayout();
                return;
            }
            m36227f(i);
            m36257a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    @androidx.annotation.CallSuper
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m36242b(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f6389aa
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6d
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r4
            r4 = r3
            r3 = 0
        L1d:
            if (r3 >= r6) goto L6d
            android.view.View r8 = r12.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.f6428a
            if (r10 != 0) goto L2e
            goto L6a
        L2e:
            int r9 = r9.f6429b
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L3c
            r9 = r4
            goto L5e
        L3c:
            int r9 = r5 - r7
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r7 = r7 + r10
            goto L5b
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r4
            goto L5e
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r4)
        L5b:
            r11 = r9
            r9 = r4
            r4 = r11
        L5e:
            int r4 = r4 + r0
            int r10 = r8.getLeft()
            int r4 = r4 - r10
            if (r4 == 0) goto L69
            r8.offsetLeftAndRight(r4)
        L69:
            r4 = r9
        L6a:
            int r3 = r3 + 1
            goto L1d
        L6d:
            r12.m36262a(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$PageTransformer r13 = r12.f6396fa
            if (r13 == 0) goto La1
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7c:
            if (r1 >= r14) goto La1
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = (androidx.viewpager.widget.ViewPager.LayoutParams) r0
            boolean r0 = r0.f6428a
            if (r0 == 0) goto L8d
            goto L9e
        L8d:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$PageTransformer r3 = r12.f6396fa
            r3.mo31440a(r15, r0)
        L9e:
            int r1 = r1 + 1
            goto L7c
        La1:
            r12.f6388W = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m36242b(int, float, int):void");
    }

    /* renamed from: c */
    public final void m36233c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: c */
    public final ItemInfo m36237c() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f6412q / clientWidth : 0.0f;
        ItemInfo itemInfo = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f6395f.size()) {
            ItemInfo itemInfo2 = this.f6395f.get(i2);
            if (!z && itemInfo2.f6424b != (i = i3 + 1)) {
                itemInfo2 = this.f6397g;
                itemInfo2.f6427e = f2 + f3 + f;
                itemInfo2.f6424b = i;
                itemInfo2.f6426d = this.f6401i.m36271d(itemInfo2.f6424b);
                i2--;
            }
            f2 = itemInfo2.f6427e;
            float f4 = itemInfo2.f6426d + f2 + f;
            if (!z && scrollX < f2) {
                return itemInfo;
            }
            if (scrollX < f4 || i2 == this.f6395f.size() - 1) {
                return itemInfo2;
            }
            i3 = itemInfo2.f6424b;
            f3 = itemInfo2.f6426d;
            i2++;
            itemInfo = itemInfo2;
            z = false;
        }
        return itemInfo;
    }

    /* renamed from: e */
    public boolean m36230e() {
        int i = this.f6403j;
        if (i <= 0) {
            return false;
        }
        mo31484a(i - 1, true);
        return true;
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m36232d();
    }

    /* renamed from: d */
    public ItemInfo m36231d(int i) {
        for (int i2 = 0; i2 < this.f6395f.size(); i2++) {
            ItemInfo itemInfo = this.f6395f.get(i2);
            if (itemInfo.f6424b == i) {
                return itemInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m36257a(int i, boolean z, int i2, boolean z2) {
        ItemInfo d = m36231d(i);
        int clientWidth = d != null ? (int) (getClientWidth() * Math.max(this.f6416u, Math.min(d.f6427e, this.f6417v))) : 0;
        if (z) {
            m36259a(clientWidth, 0, i2);
            if (z2) {
                m36243b(i);
                return;
            }
            return;
        }
        if (z2) {
            m36243b(i);
        }
        m36246a(false);
        scrollTo(clientWidth, 0);
        m36229e(clientWidth);
    }

    /* renamed from: b */
    public final void m36243b(int i) {
        OnPageChangeListener onPageChangeListener = this.f6391ca;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo3497b(i);
        }
        List<OnPageChangeListener> list = this.f6390ba;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = this.f6390ba.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo3497b(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f6392da;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo3497b(i);
        }
    }

    /* renamed from: a */
    public void m36247a(@NonNull OnPageChangeListener onPageChangeListener) {
        if (this.f6390ba == null) {
            this.f6390ba = new ArrayList();
        }
        this.f6390ba.add(onPageChangeListener);
    }

    /* renamed from: a */
    public float m36265a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    public void m36259a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f6409n;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f6410o ? this.f6409n.getCurrX() : this.f6409n.getStartX();
            this.f6409n.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int i6 = i4;
        int scrollY = getScrollY();
        int i7 = i - i6;
        int i8 = i2 - scrollY;
        if (i7 == 0 && i8 == 0) {
            m36246a(false);
            m36226g();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i9 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i9;
        float a = f2 + (m36265a(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i7) / ((f * this.f6401i.m36271d(this.f6403j)) + this.f6412q)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, (int) IjkMediaCodecInfo.RANK_LAST_CHANCE);
        this.f6410o = false;
        this.f6409n.startScroll(i6, scrollY, i7, i8, min);
        ViewCompat.m39662O(this);
    }

    /* renamed from: b */
    public final void m36238b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f6398ga : 0, null);
        }
    }

    /* renamed from: b */
    public final boolean m36244b(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f6373H - f;
        this.f6373H = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f6416u * clientWidth;
        float f4 = this.f6417v * clientWidth;
        boolean z3 = false;
        ItemInfo itemInfo = this.f6395f.get(0);
        ArrayList<ItemInfo> arrayList = this.f6395f;
        ItemInfo itemInfo2 = arrayList.get(arrayList.size() - 1);
        if (itemInfo.f6424b != 0) {
            f3 = itemInfo.f6427e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (itemInfo2.f6424b != this.f6401i.mo8677a() - 1) {
            f4 = itemInfo2.f6427e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f6384S.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f6385T.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f6373H += scrollX - i;
        scrollTo(i, getScrollY());
        m36229e(i);
        return z3;
    }

    /* renamed from: b */
    public final void m36245b() {
        this.f6368C = false;
        this.f6369D = false;
        VelocityTracker velocityTracker = this.f6378M;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6378M = null;
        }
    }

    /* renamed from: a */
    public ItemInfo m36260a(int i, int i2) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.f6424b = i;
        itemInfo.f6423a = this.f6401i.mo8667a((ViewGroup) this, i);
        itemInfo.f6426d = this.f6401i.m36271d(i);
        if (i2 < 0 || i2 >= this.f6395f.size()) {
            this.f6395f.add(itemInfo);
        } else {
            this.f6395f.add(i2, itemInfo);
        }
        return itemInfo;
    }

    /* renamed from: a */
    public void m36266a() {
        int a = this.f6401i.mo8677a();
        this.f6393e = a;
        boolean z = this.f6395f.size() < (this.f6367B * 2) + 1 && this.f6395f.size() < a;
        int i = this.f6403j;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f6395f.size()) {
            ItemInfo itemInfo = this.f6395f.get(i2);
            int a2 = this.f6401i.mo8665a(itemInfo.f6423a);
            if (a2 != -1) {
                if (a2 == -2) {
                    this.f6395f.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f6401i.mo36274b((ViewGroup) this);
                        z2 = true;
                    }
                    this.f6401i.mo8666a((ViewGroup) this, itemInfo.f6424b, itemInfo.f6423a);
                    int i3 = this.f6403j;
                    if (i3 == itemInfo.f6424b) {
                        i = Math.max(0, Math.min(i3, a - 1));
                    }
                } else {
                    int i4 = itemInfo.f6424b;
                    if (i4 != a2) {
                        if (i4 == this.f6403j) {
                            i = a2;
                        }
                        itemInfo.f6424b = a2;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f6401i.mo36279a((ViewGroup) this);
        }
        Collections.sort(this.f6395f, f6363b);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i5).getLayoutParams();
                if (!layoutParams.f6428a) {
                    layoutParams.f6430c = 0.0f;
                }
            }
            m36256a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: f */
    public boolean m36228f() {
        PagerAdapter pagerAdapter = this.f6401i;
        if (pagerAdapter == null || this.f6403j >= pagerAdapter.mo8677a() - 1) {
            return false;
        }
        mo31484a(this.f6403j + 1, true);
        return true;
    }

    /* renamed from: a */
    public final void m36249a(ItemInfo itemInfo, int i, ItemInfo itemInfo2) {
        int i2;
        int i3;
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        int a = this.f6401i.mo8677a();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f6412q / clientWidth : 0.0f;
        if (itemInfo2 != null) {
            int i4 = itemInfo2.f6424b;
            int i5 = itemInfo.f6424b;
            if (i4 < i5) {
                float f2 = itemInfo2.f6427e + itemInfo2.f6426d + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= itemInfo.f6424b && i7 < this.f6395f.size()) {
                    ItemInfo itemInfo5 = this.f6395f.get(i7);
                    while (true) {
                        itemInfo4 = itemInfo5;
                        if (i6 <= itemInfo4.f6424b || i7 >= this.f6395f.size() - 1) {
                            break;
                        }
                        i7++;
                        itemInfo5 = this.f6395f.get(i7);
                    }
                    while (i6 < itemInfo4.f6424b) {
                        f2 += this.f6401i.m36271d(i6) + f;
                        i6++;
                    }
                    itemInfo4.f6427e = f2;
                    f2 += itemInfo4.f6426d + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f6395f.size() - 1;
                float f3 = itemInfo2.f6427e;
                while (true) {
                    i4--;
                    if (i4 < itemInfo.f6424b || size < 0) {
                        break;
                    }
                    ItemInfo itemInfo6 = this.f6395f.get(size);
                    while (true) {
                        itemInfo3 = itemInfo6;
                        if (i4 >= itemInfo3.f6424b || size <= 0) {
                            break;
                        }
                        size--;
                        itemInfo6 = this.f6395f.get(size);
                    }
                    while (i4 > itemInfo3.f6424b) {
                        f3 -= this.f6401i.m36271d(i4) + f;
                        i4--;
                    }
                    f3 -= itemInfo3.f6426d + f;
                    itemInfo3.f6427e = f3;
                }
            }
        }
        int size2 = this.f6395f.size();
        float f4 = itemInfo.f6427e;
        int i8 = itemInfo.f6424b;
        int i9 = i8 - 1;
        this.f6416u = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = a - 1;
        this.f6417v = itemInfo.f6424b == i10 ? (itemInfo.f6427e + itemInfo.f6426d) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            ItemInfo itemInfo7 = this.f6395f.get(i11);
            while (true) {
                i3 = itemInfo7.f6424b;
                if (i9 <= i3) {
                    break;
                }
                i9--;
                f4 -= this.f6401i.m36271d(i9) + f;
            }
            f4 -= itemInfo7.f6426d + f;
            itemInfo7.f6427e = f4;
            if (i3 == 0) {
                this.f6416u = f4;
            }
            i11--;
            i9--;
        }
        float f5 = itemInfo.f6427e + itemInfo.f6426d + f;
        int i12 = itemInfo.f6424b + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            ItemInfo itemInfo8 = this.f6395f.get(i13);
            while (true) {
                i2 = itemInfo8.f6424b;
                if (i12 >= i2) {
                    break;
                }
                i12++;
                f5 += this.f6401i.m36271d(i12) + f;
            }
            if (i2 == i10) {
                this.f6417v = (itemInfo8.f6426d + f5) - 1.0f;
            }
            itemInfo8.f6427e = f5;
            f5 += itemInfo8.f6426d + f;
            i13++;
            i12++;
        }
        this.f6387V = false;
    }

    /* renamed from: a */
    public ItemInfo m36251a(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m36241b(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: a */
    public final void m36258a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f6395f.isEmpty()) {
            ItemInfo d = m36231d(this.f6403j);
            int min = (int) ((d != null ? Math.min(d.f6427e, this.f6417v) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m36246a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f6409n.isFinished()) {
            this.f6409n.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    /* renamed from: a */
    public final void m36262a(int i, float f, int i2) {
        OnPageChangeListener onPageChangeListener = this.f6391ca;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo3498a(i, f, i2);
        }
        List<OnPageChangeListener> list = this.f6390ba;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                OnPageChangeListener onPageChangeListener2 = this.f6390ba.get(i3);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo3498a(i, f, i2);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f6392da;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo3498a(i, f, i2);
        }
    }

    /* renamed from: a */
    public final void m36246a(boolean z) {
        boolean z2 = this.f6406ka == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f6409n.isFinished()) {
                this.f6409n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f6409n.getCurrX();
                int currY = this.f6409n.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m36229e(currX);
                    }
                }
            }
        }
        this.f6366A = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f6395f.size(); i++) {
            ItemInfo itemInfo = this.f6395f.get(i);
            if (itemInfo.f6425c) {
                itemInfo.f6425c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m39631a(this, this.f6404ja);
        } else {
            this.f6404ja.run();
        }
    }

    /* renamed from: a */
    public final boolean m36264a(float f, float f2) {
        return (f < ((float) this.f6371F) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f6371F)) && f2 < 0.0f);
    }

    /* renamed from: a */
    public final int m36261a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f6381P || Math.abs(i2) <= this.f6379N) {
            i += (int) (f + (i >= this.f6403j ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f6395f.size() <= 0) {
            return i;
        }
        ArrayList<ItemInfo> arrayList = this.f6395f;
        return Math.max(this.f6395f.get(0).f6424b, Math.min(i, arrayList.get(arrayList.size() - 1).f6424b));
    }

    /* renamed from: a */
    public final void m36252a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6377L) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f6373H = motionEvent.getX(i);
            this.f6377L = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f6378M;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: a */
    public boolean m36250a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m36250a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    /* renamed from: a */
    public boolean m36253a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return m36263a(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return m36263a(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return m36228f();
                } else {
                    return m36263a(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                return m36230e();
            } else {
                return m36263a(17);
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m36263a(int i) {
        boolean requestFocus;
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
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus != null && findNextFocus != view) {
            if (i == 17) {
                int i2 = m36254a(this.f6399h, findNextFocus).left;
                int i3 = m36254a(this.f6399h, view).left;
                if (view == null || i2 < i3) {
                    requestFocus = findNextFocus.requestFocus();
                } else {
                    requestFocus = m36230e();
                }
            } else if (i == 66) {
                int i4 = m36254a(this.f6399h, findNextFocus).left;
                int i5 = m36254a(this.f6399h, view).left;
                if (view == null || i4 > i5) {
                    requestFocus = findNextFocus.requestFocus();
                } else {
                    requestFocus = m36228f();
                }
            }
            z2 = requestFocus;
        } else if (i == 17 || i == 1) {
            z2 = m36230e();
        } else if (i == 66 || i == 2) {
            z2 = m36228f();
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    public final Rect m36254a(Rect rect, View view) {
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
