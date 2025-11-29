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
import android.os.SystemClock;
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
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.alipay.sdk.util.C1705g;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: W */
    private static final int f9210W = -1;

    /* renamed from: af */
    private static final int f9212af = 2;

    /* renamed from: au */
    private static final int f9213au = 0;

    /* renamed from: av */
    private static final int f9214av = 1;

    /* renamed from: aw */
    private static final int f9215aw = 2;

    /* renamed from: d */
    public static final int f9217d = 0;

    /* renamed from: e */
    public static final int f9218e = 1;

    /* renamed from: f */
    public static final int f9219f = 2;

    /* renamed from: g */
    private static final String f9220g = "ViewPager";

    /* renamed from: h */
    private static final boolean f9221h = false;

    /* renamed from: i */
    private static final boolean f9222i = false;

    /* renamed from: j */
    private static final int f9223j = 1;

    /* renamed from: k */
    private static final int f9224k = 600;

    /* renamed from: l */
    private static final int f9225l = 25;

    /* renamed from: m */
    private static final int f9226m = 16;

    /* renamed from: n */
    private static final int f9227n = 400;

    /* renamed from: A */
    private int f9230A;

    /* renamed from: B */
    private Drawable f9231B;

    /* renamed from: C */
    private int f9232C;

    /* renamed from: D */
    private int f9233D;

    /* renamed from: G */
    private int f9236G;

    /* renamed from: H */
    private int f9237H;

    /* renamed from: I */
    private boolean f9238I;

    /* renamed from: J */
    private boolean f9239J;

    /* renamed from: K */
    private boolean f9240K;

    /* renamed from: M */
    private boolean f9242M;

    /* renamed from: N */
    private boolean f9243N;

    /* renamed from: O */
    private int f9244O;

    /* renamed from: P */
    private int f9245P;

    /* renamed from: Q */
    private int f9246Q;

    /* renamed from: R */
    private float f9247R;

    /* renamed from: S */
    private float f9248S;

    /* renamed from: T */
    private float f9249T;

    /* renamed from: U */
    private float f9250U;

    /* renamed from: aa */
    private VelocityTracker f9254aa;

    /* renamed from: ab */
    private int f9255ab;

    /* renamed from: ac */
    private int f9256ac;

    /* renamed from: ad */
    private int f9257ad;

    /* renamed from: ae */
    private int f9258ae;

    /* renamed from: ag */
    private boolean f9259ag;

    /* renamed from: ah */
    private long f9260ah;

    /* renamed from: ai */
    private EdgeEffect f9261ai;

    /* renamed from: aj */
    private EdgeEffect f9262aj;

    /* renamed from: am */
    private boolean f9265am;

    /* renamed from: an */
    private int f9266an;

    /* renamed from: ao */
    private List<AbstractC1246d> f9267ao;

    /* renamed from: ap */
    private AbstractC1246d f9268ap;

    /* renamed from: aq */
    private AbstractC1246d f9269aq;

    /* renamed from: ar */
    private List<AbstractC1245c> f9270ar;

    /* renamed from: as */
    private AbstractC1247e f9271as;

    /* renamed from: at */
    private int f9272at;

    /* renamed from: ax */
    private int f9273ax;

    /* renamed from: ay */
    private ArrayList<View> f9274ay;

    /* renamed from: b */
    PagerAdapter f9275b;

    /* renamed from: c */
    int f9276c;

    /* renamed from: o */
    private int f9277o;

    /* renamed from: x */
    private Scroller f9284x;

    /* renamed from: y */
    private boolean f9285y;

    /* renamed from: z */
    private C1248f f9286z;

    /* renamed from: a */
    static final int[] f9211a = {16842931};

    /* renamed from: p */
    private static final Comparator<C1243a> f9228p = new Comparator<C1243a>() { // from class: androidx.viewpager.widget.ViewPager.1
        /* renamed from: a */
        public int compare(C1243a aVar, C1243a aVar2) {
            return aVar.f9300b - aVar2.f9300b;
        }
    };

    /* renamed from: q */
    private static final Interpolator f9229q = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: az */
    private static final C1250h f9216az = new C1250h();

    /* renamed from: r */
    private final ArrayList<C1243a> f9278r = new ArrayList<>();

    /* renamed from: s */
    private final C1243a f9279s = new C1243a();

    /* renamed from: t */
    private final Rect f9280t = new Rect();

    /* renamed from: u */
    private int f9281u = -1;

    /* renamed from: v */
    private Parcelable f9282v = null;

    /* renamed from: w */
    private ClassLoader f9283w = null;

    /* renamed from: E */
    private float f9234E = -3.4028235E38f;

    /* renamed from: F */
    private float f9235F = Float.MAX_VALUE;

    /* renamed from: L */
    private int f9241L = 1;

    /* renamed from: V */
    private int f9251V = -1;

    /* renamed from: ak */
    private boolean f9263ak = true;

    /* renamed from: al */
    private boolean f9264al = false;

    /* renamed from: aA */
    private final Runnable f9252aA = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m35111d();
        }
    };

    /* renamed from: aB */
    private int f9253aB = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    /* loaded from: classes.dex */
    public interface AbstractC1245c {
        /* renamed from: a */
        void mo17070a(@NonNull ViewPager viewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public interface AbstractC1246d {
        /* renamed from: a */
        void mo6019a(int i);

        /* renamed from: a */
        void mo6018a(int i, float f, @AbstractC0059Px int i2);

        /* renamed from: b */
        void mo6017b(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public interface AbstractC1247e {
        /* renamed from: a */
        void m35092a(@NonNull View view, float f);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C1249g implements AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    public static class C1243a {

        /* renamed from: a */
        Object f9299a;

        /* renamed from: b */
        int f9300b;

        /* renamed from: c */
        boolean f9301c;

        /* renamed from: d */
        float f9302d;

        /* renamed from: e */
        float f9303e;

        C1243a() {
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        m35148a();
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m35148a();
    }

    /* renamed from: a */
    void m35148a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f9284x = new Scroller(context, f9229q);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f9246Q = viewConfiguration.getScaledPagingTouchSlop();
        this.f9255ab = (int) (400.0f * f);
        this.f9256ac = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f9261ai = new EdgeEffect(context);
        this.f9262aj = new EdgeEffect(context);
        this.f9257ad = (int) (25.0f * f);
        this.f9258ae = (int) (2.0f * f);
        this.f9244O = (int) (f * 16.0f);
        ViewCompat.m39058a(this, new C1244b());
        if (ViewCompat.m38975i(this) == 0) {
            ViewCompat.m38990e((View) this, 1);
        }
        ViewCompat.m39054a(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.ViewPager.4

            /* renamed from: b */
            private final Rect f9289b = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                WindowInsetsCompat a = ViewCompat.m39056a(view, anVar);
                if (a.m38530g()) {
                    return a;
                }
                Rect rect = this.f9289b;
                rect.left = a.m38542a();
                rect.top = a.m38536b();
                rect.right = a.m38534c();
                rect.bottom = a.m38533d();
                int childCount = ViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat b = ViewCompat.m39006b(ViewPager.this.getChildAt(i), a);
                    rect.left = Math.min(b.m38542a(), rect.left);
                    rect.top = Math.min(b.m38536b(), rect.top);
                    rect.right = Math.min(b.m38534c(), rect.right);
                    rect.bottom = Math.min(b.m38533d(), rect.bottom);
                }
                return a.m38541a(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f9252aA);
        Scroller scroller = this.f9284x;
        if (scroller != null && !scroller.isFinished()) {
            this.f9284x.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    void setScrollState(int i) {
        if (this.f9253aB != i) {
            this.f9253aB = i;
            if (this.f9271as != null) {
                m35118b(i != 0);
            }
            m35106f(i);
        }
    }

    public void setAdapter(@Nullable PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f9275b;
        if (aVar2 != null) {
            aVar2.m35078c((DataSetObserver) null);
            this.f9275b.mo35084a((ViewGroup) this);
            for (int i = 0; i < this.f9278r.size(); i++) {
                C1243a aVar3 = this.f9278r.get(i);
                this.f9275b.mo6276a((ViewGroup) this, aVar3.f9300b, aVar3.f9299a);
            }
            this.f9275b.mo35080b((ViewGroup) this);
            this.f9278r.clear();
            m35102j();
            this.f9276c = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar4 = this.f9275b;
        this.f9275b = aVar;
        this.f9277o = 0;
        if (this.f9275b != null) {
            if (this.f9286z == null) {
                this.f9286z = new C1248f();
            }
            this.f9275b.m35078c(this.f9286z);
            this.f9240K = false;
            boolean z = this.f9263ak;
            this.f9263ak = true;
            this.f9277o = this.f9275b.mo6275b();
            if (this.f9281u >= 0) {
                this.f9275b.mo35088a(this.f9282v, this.f9283w);
                m35138a(this.f9281u, false, true);
                this.f9281u = -1;
                this.f9282v = null;
                this.f9283w = null;
            } else if (!z) {
                m35111d();
            } else {
                requestLayout();
            }
        }
        List<AbstractC1245c> list = this.f9270ar;
        if (!(list == null || list.isEmpty())) {
            int size = this.f9270ar.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f9270ar.get(i2).mo17070a(this, aVar4, aVar);
            }
        }
    }

    /* renamed from: j */
    private void m35102j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f9290a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f9275b;
    }

    /* renamed from: a */
    public void m35131a(@NonNull AbstractC1245c cVar) {
        if (this.f9270ar == null) {
            this.f9270ar = new ArrayList();
        }
        this.f9270ar.add(cVar);
    }

    /* renamed from: b */
    public void m35120b(@NonNull AbstractC1245c cVar) {
        List<AbstractC1245c> list = this.f9270ar;
        if (list != null) {
            list.remove(cVar);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.f9240K = false;
        m35138a(i, !this.f9263ak, false);
    }

    /* renamed from: a */
    public void mo6375a(int i, boolean z) {
        this.f9240K = false;
        m35138a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f9276c;
    }

    /* renamed from: a */
    void m35138a(int i, boolean z, boolean z2) {
        m35137a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m35137a(int i, boolean z, boolean z2, int i2) {
        PagerAdapter aVar = this.f9275b;
        if (aVar == null || aVar.mo6275b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f9276c != i || this.f9278r.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f9275b.mo6275b()) {
                i = this.f9275b.mo6275b() - 1;
            }
            int i3 = this.f9241L;
            int i4 = this.f9276c;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f9278r.size(); i5++) {
                    this.f9278r.get(i5).f9301c = true;
                }
            }
            if (this.f9276c == i) {
                z3 = false;
            }
            if (this.f9263ak) {
                this.f9276c = i;
                if (z3) {
                    m35108e(i);
                }
                requestLayout();
                return;
            }
            m35145a(i);
            m35139a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m35139a(int i, boolean z, int i2, boolean z2) {
        C1243a b = m35124b(i);
        int clientWidth = b != null ? (int) (getClientWidth() * Math.max(this.f9234E, Math.min(b.f9303e, this.f9235F))) : 0;
        if (z) {
            m35141a(clientWidth, 0, i2);
            if (z2) {
                m35108e(i);
                return;
            }
            return;
        }
        if (z2) {
            m35108e(i);
        }
        m35129a(false);
        scrollTo(clientWidth, 0);
        m35110d(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC1246d dVar) {
        this.f9268ap = dVar;
    }

    /* renamed from: a */
    public void m35130a(@NonNull AbstractC1246d dVar) {
        if (this.f9267ao == null) {
            this.f9267ao = new ArrayList();
        }
        this.f9267ao.add(dVar);
    }

    /* renamed from: b */
    public void m35119b(@NonNull AbstractC1246d dVar) {
        List<AbstractC1246d> list = this.f9267ao;
        if (list != null) {
            list.remove(dVar);
        }
    }

    /* renamed from: b */
    public void m35126b() {
        List<AbstractC1246d> list = this.f9267ao;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: a */
    public void m35128a(boolean z, @Nullable AbstractC1247e eVar) {
        m35127a(z, eVar, 2);
    }

    /* renamed from: a */
    public void m35127a(boolean z, @Nullable AbstractC1247e eVar, int i) {
        int i2 = 1;
        boolean z2 = eVar != null;
        boolean z3 = z2 != (this.f9271as != null);
        this.f9271as = eVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.f9273ax = i2;
            this.f9272at = i;
        } else {
            this.f9273ax = 0;
        }
        if (z3) {
            m35111d();
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f9273ax == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f9274ay.get(i2).getLayoutParams()).f9295f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public AbstractC1246d m35113c(AbstractC1246d dVar) {
        AbstractC1246d dVar2 = this.f9269aq;
        this.f9269aq = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f9241L;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f9220g, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f9241L) {
            this.f9241L = i;
            m35111d();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f9230A;
        this.f9230A = i;
        int width = getWidth();
        m35140a(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f9230A;
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f9231B = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(@DrawableRes int i) {
        setPageMarginDrawable(ContextCompat.m39737a(getContext(), i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f9231B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9231B;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m35147a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    void m35142a(int i, int i2) {
        m35141a(i, i2, 0);
    }

    /* renamed from: a */
    void m35141a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f9284x;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f9285y ? this.f9284x.getCurrX() : this.f9284x.getStartX();
            this.f9284x.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int scrollY = getScrollY();
        int i6 = i - i4;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            m35129a(false);
            m35111d();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i8;
        float a = f2 + (m35147a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f * this.f9275b.m35077d(this.f9276c)) + this.f9230A)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f9285y = false;
        this.f9284x.startScroll(i4, scrollY, i6, i7, min);
        ViewCompat.m38979h(this);
    }

    /* renamed from: b */
    C1243a m35122b(int i, int i2) {
        C1243a aVar = new C1243a();
        aVar.f9300b = i;
        aVar.f9299a = this.f9275b.mo6277a((ViewGroup) this, i);
        aVar.f9302d = this.f9275b.m35077d(i);
        if (i2 < 0 || i2 >= this.f9278r.size()) {
            this.f9278r.add(aVar);
        } else {
            this.f9278r.add(i2, aVar);
        }
        return aVar;
    }

    /* renamed from: c */
    void m35117c() {
        int b = this.f9275b.mo6275b();
        this.f9277o = b;
        boolean z = this.f9278r.size() < (this.f9241L * 2) + 1 && this.f9278r.size() < b;
        int i = this.f9276c;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f9278r.size()) {
            C1243a aVar = this.f9278r.get(i2);
            int a = this.f9275b.mo26530a(aVar.f9299a);
            if (a != -1) {
                if (a == -2) {
                    this.f9278r.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f9275b.mo35084a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f9275b.mo6276a((ViewGroup) this, aVar.f9300b, aVar.f9299a);
                    if (this.f9276c == aVar.f9300b) {
                        i = Math.max(0, Math.min(this.f9276c, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (aVar.f9300b != a) {
                    if (aVar.f9300b == this.f9276c) {
                        i = a;
                    }
                    aVar.f9300b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f9275b.mo35080b((ViewGroup) this);
        }
        Collections.sort(this.f9278r, f9228p);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f9290a) {
                    layoutParams.f9292c = 0.0f;
                }
            }
            m35138a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: d */
    void m35111d() {
        m35145a(this.f9276c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        if (r8.f9300b == r17.f9276c) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        r8 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m35145a(int r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m35145a(int):void");
    }

    /* renamed from: k */
    private void m35101k() {
        if (this.f9273ax != 0) {
            ArrayList<View> arrayList = this.f9274ay;
            if (arrayList == null) {
                this.f9274ay = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f9274ay.add(getChildAt(i));
            }
            Collections.sort(this.f9274ay, f9216az);
        }
    }

    /* renamed from: a */
    private void m35132a(C1243a aVar, int i, C1243a aVar2) {
        C1243a aVar3;
        C1243a aVar4;
        int b = this.f9275b.mo6275b();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f9230A / clientWidth : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f9300b;
            if (i2 < aVar.f9300b) {
                float f2 = aVar2.f9303e + aVar2.f9302d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f9300b && i4 < this.f9278r.size()) {
                    C1243a aVar5 = this.f9278r.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f9300b || i4 >= this.f9278r.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f9278r.get(i4);
                    }
                    while (i3 < aVar4.f9300b) {
                        f2 += this.f9275b.m35077d(i3) + f;
                        i3++;
                    }
                    aVar4.f9303e = f2;
                    f2 += aVar4.f9302d + f;
                    i3++;
                }
            } else if (i2 > aVar.f9300b) {
                int size = this.f9278r.size() - 1;
                float f3 = aVar2.f9303e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f9300b || size < 0) {
                        break;
                    }
                    C1243a aVar6 = this.f9278r.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f9300b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f9278r.get(size);
                    }
                    while (i2 > aVar3.f9300b) {
                        f3 -= this.f9275b.m35077d(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f9302d + f;
                    aVar3.f9303e = f3;
                }
            }
        }
        int size2 = this.f9278r.size();
        float f4 = aVar.f9303e;
        int i5 = aVar.f9300b - 1;
        this.f9234E = aVar.f9300b == 0 ? aVar.f9303e : -3.4028235E38f;
        int i6 = b - 1;
        this.f9235F = aVar.f9300b == i6 ? (aVar.f9303e + aVar.f9302d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C1243a aVar7 = this.f9278r.get(i7);
            while (i5 > aVar7.f9300b) {
                i5--;
                f4 -= this.f9275b.m35077d(i5) + f;
            }
            f4 -= aVar7.f9302d + f;
            aVar7.f9303e = f4;
            if (aVar7.f9300b == 0) {
                this.f9234E = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f9303e + aVar.f9302d + f;
        int i8 = aVar.f9300b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C1243a aVar8 = this.f9278r.get(i9);
            while (i8 < aVar8.f9300b) {
                i8++;
                f5 += this.f9275b.m35077d(i8) + f;
            }
            if (aVar8.f9300b == i6) {
                this.f9235F = (aVar8.f9302d + f5) - 1.0f;
            }
            aVar8.f9303e = f5;
            f5 += aVar8.f9302d + f;
            i9++;
            i8++;
        }
        this.f9264al = false;
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.ViewPager.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f9296a;

        /* renamed from: b */
        Parcelable f9297b;

        /* renamed from: c */
        ClassLoader f9298c;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f9296a);
            parcel.writeParcelable(this.f9297b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f9296a + C1705g.f11538d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f9296a = parcel.readInt();
            this.f9297b = parcel.readParcelable(classLoader);
            this.f9298c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9296a = this.f9276c;
        PagerAdapter aVar = this.f9275b;
        if (aVar != null) {
            savedState.f9297b = aVar.mo35090a();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter aVar = this.f9275b;
        if (aVar != null) {
            aVar.mo35088a(savedState.f9297b, savedState.f9298c);
            m35138a(savedState.f9296a, false, true);
            return;
        }
        this.f9281u = savedState.f9296a;
        this.f9282v = savedState.f9297b;
        this.f9283w = savedState.f9298c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f9290a |= m35114c(view);
        if (!this.f9238I) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f9290a) {
            layoutParams2.f9293d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    private static boolean m35114c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f9238I) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C1243a m35133a(View view) {
        for (int i = 0; i < this.f9278r.size(); i++) {
            C1243a aVar = this.f9278r.get(i);
            if (this.f9275b.mo6278a(view, aVar.f9299a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C1243a m35121b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m35133a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C1243a m35124b(int i) {
        for (int i2 = 0; i2 < this.f9278r.size(); i2++) {
            C1243a aVar = this.f9278r.get(i2);
            if (aVar.f9300b == i) {
                return aVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9263ak = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f9245P = Math.min(measuredWidth / 10, this.f9244O);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f9290a)) {
                int i7 = layoutParams2.f9291b & 7;
                int i8 = layoutParams2.f9291b & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (!(i7 == 3 || i7 == 5)) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i9 = 1073741824;
                    i6 = Integer.MIN_VALUE;
                } else {
                    i6 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                if (layoutParams2.width == -2) {
                    i3 = paddingLeft;
                } else if (layoutParams2.width != -1) {
                    i3 = layoutParams2.width;
                    i9 = 1073741824;
                } else {
                    i3 = paddingLeft;
                    i9 = 1073741824;
                }
                if (layoutParams2.height != -2) {
                    i4 = layoutParams2.height != -1 ? layoutParams2.height : measuredHeight;
                } else {
                    i4 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, i9), View.MeasureSpec.makeMeasureSpec(i4, i6));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        this.f9236G = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f9237H = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f9238I = true;
        m35111d();
        this.f9238I = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f9290a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f9292c), 1073741824), this.f9237H);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f9230A;
            m35140a(i, i3, i5, i5);
        }
    }

    /* renamed from: a */
    private void m35140a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f9278r.isEmpty()) {
            C1243a b = m35124b(this.f9276c);
            int min = (int) ((b != null ? Math.min(b.f9303e, this.f9235F) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m35129a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f9284x.isFinished()) {
            this.f9284x.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C1243a a;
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
                if (layoutParams.f9290a) {
                    int i14 = layoutParams.f9291b & 7;
                    int i15 = layoutParams.f9291b & 112;
                    if (i14 == 1) {
                        i5 = Math.max((i7 - childAt.getMeasuredWidth()) / 2, i12);
                    } else if (i14 == 3) {
                        i12 = childAt.getMeasuredWidth() + i12;
                        i5 = i12;
                    } else if (i14 != 5) {
                        i5 = i12;
                    } else {
                        i5 = (i7 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i15 == 16) {
                        i6 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, i11);
                    } else if (i15 == 48) {
                        i11 = childAt.getMeasuredHeight() + i11;
                        i6 = i11;
                    } else if (i15 != 80) {
                        i6 = i11;
                    } else {
                        i6 = (i8 - i9) - childAt.getMeasuredHeight();
                        i9 += childAt.getMeasuredHeight();
                    }
                    int i16 = i5 + scrollX;
                    childAt.layout(i16, i6, childAt.getMeasuredWidth() + i16, i6 + childAt.getMeasuredHeight());
                    i10++;
                }
            }
        }
        int i17 = (i7 - i12) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f9290a && (a = m35133a(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (a.f9303e * f)) + i12;
                    if (layoutParams2.f9293d) {
                        layoutParams2.f9293d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f9292c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - i11) - i9, 1073741824));
                    }
                    childAt2.layout(i19, i11, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + i11);
                }
            }
        }
        this.f9232C = i11;
        this.f9233D = i8 - i9;
        this.f9266an = i10;
        if (this.f9263ak) {
            z2 = false;
            m35139a(this.f9276c, false, 0, false);
        } else {
            z2 = false;
        }
        this.f9263ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f9285y = true;
        if (this.f9284x.isFinished() || !this.f9284x.computeScrollOffset()) {
            m35129a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f9284x.getCurrX();
        int currY = this.f9284x.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m35110d(currX)) {
                this.f9284x.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m38979h(this);
    }

    /* renamed from: d */
    private boolean m35110d(int i) {
        if (this.f9278r.size() != 0) {
            C1243a m = m35099m();
            int clientWidth = getClientWidth();
            int i2 = this.f9230A;
            int i3 = clientWidth + i2;
            float f = clientWidth;
            int i4 = m.f9300b;
            float f2 = ((i / f) - m.f9303e) / (m.f9302d + (i2 / f));
            this.f9265am = false;
            m35144a(i4, f2, (int) (i3 * f2));
            if (this.f9265am) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f9263ak) {
            return false;
        } else {
            this.f9265am = false;
            m35144a(0, 0.0f, 0);
            if (this.f9265am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    @CallSuper
    /* renamed from: a */
    protected void m35144a(int i, float f, int i2) {
        if (this.f9266an > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            int i3 = paddingRight;
            int i4 = paddingLeft;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f9290a) {
                    int i6 = layoutParams.f9291b & 7;
                    if (i6 == 1) {
                        i4 = Math.max((width - childAt.getMeasuredWidth()) / 2, i4);
                        i4 = i4;
                    } else if (i6 == 3) {
                        i4 = childAt.getWidth() + i4;
                    } else if (i6 != 5) {
                        i4 = i4;
                    } else {
                        i4 = (width - i3) - childAt.getMeasuredWidth();
                        i3 += childAt.getMeasuredWidth();
                        i4 = i4;
                    }
                    int left = (i4 + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                }
            }
        }
        m35123b(i, f, i2);
        if (this.f9271as != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f9290a) {
                    this.f9271as.m35092a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f9265am = true;
    }

    /* renamed from: b */
    private void m35123b(int i, float f, int i2) {
        AbstractC1246d dVar = this.f9268ap;
        if (dVar != null) {
            dVar.mo6018a(i, f, i2);
        }
        List<AbstractC1246d> list = this.f9267ao;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC1246d dVar2 = this.f9267ao.get(i3);
                if (dVar2 != null) {
                    dVar2.mo6018a(i, f, i2);
                }
            }
        }
        AbstractC1246d dVar3 = this.f9269aq;
        if (dVar3 != null) {
            dVar3.mo6018a(i, f, i2);
        }
    }

    /* renamed from: e */
    private void m35108e(int i) {
        AbstractC1246d dVar = this.f9268ap;
        if (dVar != null) {
            dVar.mo6019a(i);
        }
        List<AbstractC1246d> list = this.f9267ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1246d dVar2 = this.f9267ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo6019a(i);
                }
            }
        }
        AbstractC1246d dVar3 = this.f9269aq;
        if (dVar3 != null) {
            dVar3.mo6019a(i);
        }
    }

    /* renamed from: f */
    private void m35106f(int i) {
        AbstractC1246d dVar = this.f9268ap;
        if (dVar != null) {
            dVar.mo6017b(i);
        }
        List<AbstractC1246d> list = this.f9267ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1246d dVar2 = this.f9267ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo6017b(i);
                }
            }
        }
        AbstractC1246d dVar3 = this.f9269aq;
        if (dVar3 != null) {
            dVar3.mo6017b(i);
        }
    }

    /* renamed from: a */
    private void m35129a(boolean z) {
        boolean z2 = this.f9253aB == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f9284x.isFinished()) {
                this.f9284x.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f9284x.getCurrX();
                int currY = this.f9284x.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m35110d(currX);
                    }
                }
            }
        }
        this.f9240K = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f9278r.size(); i++) {
            C1243a aVar = this.f9278r.get(i);
            if (aVar.f9301c) {
                aVar.f9301c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m39051a(this, this.f9252aA);
        } else {
            this.f9252aA.run();
        }
    }

    /* renamed from: a */
    private boolean m35146a(float f, float f2) {
        return (f < ((float) this.f9245P) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f9245P)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m35118b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f9272at : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m35100l();
            return false;
        }
        if (action != 0) {
            if (this.f9242M) {
                return true;
            }
            if (this.f9243N) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f9249T = x;
            this.f9247R = x;
            float y = motionEvent.getY();
            this.f9250U = y;
            this.f9248S = y;
            this.f9251V = motionEvent.getPointerId(0);
            this.f9243N = false;
            this.f9285y = true;
            this.f9284x.computeScrollOffset();
            if (this.f9253aB != 2 || Math.abs(this.f9284x.getFinalX() - this.f9284x.getCurrX()) <= this.f9258ae) {
                m35129a(false);
                this.f9242M = false;
            } else {
                this.f9284x.abortAnimation();
                this.f9240K = false;
                m35111d();
                this.f9242M = true;
                m35112c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f9251V;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f9247R;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f9250U);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m35146a(this.f9247R, f) || !mo6374a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f9246Q && abs * 0.5f > abs2) {
                        this.f9242M = true;
                        m35112c(true);
                        setScrollState(1);
                        this.f9247R = i2 > 0 ? this.f9249T + this.f9246Q : this.f9249T - this.f9246Q;
                        this.f9248S = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f9246Q) {
                        this.f9243N = true;
                    }
                    if (this.f9242M && m35116c(x2)) {
                        ViewCompat.m38979h(this);
                    }
                } else {
                    this.f9247R = x2;
                    this.f9248S = y2;
                    this.f9243N = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m35134a(motionEvent);
        }
        if (this.f9254aa == null) {
            this.f9254aa = VelocityTracker.obtain();
        }
        this.f9254aa.addMovement(motionEvent);
        return this.f9242M;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f9259ag) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f9275b) == null || aVar.mo6275b() == 0) {
            return false;
        }
        if (this.f9254aa == null) {
            this.f9254aa = VelocityTracker.obtain();
        }
        this.f9254aa.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f9284x.abortAnimation();
                this.f9240K = false;
                m35111d();
                float x = motionEvent.getX();
                this.f9249T = x;
                this.f9247R = x;
                float y = motionEvent.getY();
                this.f9250U = y;
                this.f9248S = y;
                this.f9251V = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.f9242M) {
                    VelocityTracker velocityTracker = this.f9254aa;
                    velocityTracker.computeCurrentVelocity(1000, this.f9256ac);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.f9251V);
                    this.f9240K = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C1243a m = m35099m();
                    float f = clientWidth;
                    m35137a(m35143a(m.f9300b, ((scrollX / f) - m.f9303e) / (m.f9302d + (this.f9230A / f)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f9251V)) - this.f9249T)), true, true, xVelocity);
                    z = m35100l();
                    break;
                }
                break;
            case 2:
                if (!this.f9242M) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f9251V);
                    if (findPointerIndex == -1) {
                        z = m35100l();
                        break;
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f9247R);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f9248S);
                        if (abs > this.f9246Q && abs > abs2) {
                            this.f9242M = true;
                            m35112c(true);
                            float f2 = this.f9249T;
                            this.f9247R = x2 - f2 > 0.0f ? f2 + this.f9246Q : f2 - this.f9246Q;
                            this.f9248S = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f9242M) {
                    z = false | m35116c(motionEvent.getX(motionEvent.findPointerIndex(this.f9251V)));
                    break;
                }
                break;
            case 3:
                if (this.f9242M) {
                    m35139a(this.f9276c, true, 0, false);
                    z = m35100l();
                    break;
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f9247R = motionEvent.getX(actionIndex);
                this.f9251V = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m35134a(motionEvent);
                this.f9247R = motionEvent.getX(motionEvent.findPointerIndex(this.f9251V));
                break;
        }
        if (z) {
            ViewCompat.m38979h(this);
        }
        return true;
    }

    /* renamed from: l */
    private boolean m35100l() {
        this.f9251V = -1;
        m35098n();
        this.f9261ai.onRelease();
        this.f9262aj.onRelease();
        return this.f9261ai.isFinished() || this.f9262aj.isFinished();
    }

    /* renamed from: c */
    private void m35112c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: c */
    private boolean m35116c(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f9247R - f;
        this.f9247R = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f9234E * clientWidth;
        float f4 = this.f9235F * clientWidth;
        boolean z3 = false;
        C1243a aVar = this.f9278r.get(0);
        ArrayList<C1243a> arrayList = this.f9278r;
        C1243a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f9300b != 0) {
            f3 = aVar.f9303e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f9300b != this.f9275b.mo6275b() - 1) {
            f4 = aVar2.f9303e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f9261ai.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f9262aj.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f9247R += scrollX - i;
        scrollTo(i, getScrollY());
        m35110d(i);
        return z3;
    }

    /* renamed from: m */
    private C1243a m35099m() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f9230A / clientWidth : 0.0f;
        C1243a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f9278r.size()) {
            C1243a aVar2 = this.f9278r.get(i2);
            if (!z && aVar2.f9300b != (i = i3 + 1)) {
                aVar2 = this.f9279s;
                aVar2.f9303e = f2 + f3 + f;
                aVar2.f9300b = i;
                aVar2.f9302d = this.f9275b.m35077d(aVar2.f9300b);
                i2--;
            }
            f2 = aVar2.f9303e;
            float f4 = aVar2.f9302d + f2 + f;
            if (!z && scrollX < f2) {
                return aVar;
            }
            if (scrollX < f4 || i2 == this.f9278r.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f9300b;
            f3 = aVar2.f9302d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: a */
    private int m35143a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f9257ad || Math.abs(i2) <= this.f9255ab) {
            i += (int) (f + (i >= this.f9276c ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f9278r.size() <= 0) {
            return i;
        }
        ArrayList<C1243a> arrayList = this.f9278r;
        return Math.max(this.f9278r.get(0).f9300b, Math.min(i, arrayList.get(arrayList.size() - 1).f9300b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f9275b) != null && aVar.mo6275b() > 1)) {
            if (!this.f9261ai.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f9234E * width);
                this.f9261ai.setSize(height, width);
                z = false | this.f9261ai.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f9262aj.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f9235F + 1.0f)) * width2);
                this.f9262aj.setSize(height2, width2);
                z |= this.f9262aj.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f9261ai.finish();
            this.f9262aj.finish();
        }
        if (z) {
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        float f;
        super.onDraw(canvas);
        if (this.f9230A > 0 && this.f9231B != null && this.f9278r.size() > 0 && this.f9275b != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f2 = this.f9230A / width2;
            int i = 0;
            C1243a aVar = this.f9278r.get(0);
            float f3 = aVar.f9303e;
            int size = this.f9278r.size();
            int i2 = this.f9278r.get(size - 1).f9300b;
            for (int i3 = aVar.f9300b; i3 < i2; i3++) {
                while (i3 > aVar.f9300b && i < size) {
                    i++;
                    aVar = this.f9278r.get(i);
                }
                if (i3 == aVar.f9300b) {
                    f = (aVar.f9303e + aVar.f9302d) * width2;
                    f3 = aVar.f9303e + aVar.f9302d + f2;
                } else {
                    float d = this.f9275b.m35077d(i3);
                    f = (f3 + d) * width2;
                    f3 += d + f2;
                }
                if (this.f9230A + f > scrollX) {
                    f2 = f2;
                    this.f9231B.setBounds(Math.round(f), this.f9232C, Math.round(this.f9230A + f), this.f9233D);
                    this.f9231B.draw(canvas);
                } else {
                    f2 = f2;
                }
                if (f > scrollX + width) {
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public boolean m35109e() {
        if (this.f9242M) {
            return false;
        }
        this.f9259ag = true;
        setScrollState(1);
        this.f9247R = 0.0f;
        this.f9249T = 0.0f;
        VelocityTracker velocityTracker = this.f9254aa;
        if (velocityTracker == null) {
            this.f9254aa = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f9254aa.addMovement(obtain);
        obtain.recycle();
        this.f9260ah = uptimeMillis;
        return true;
    }

    /* renamed from: f */
    public void m35107f() {
        if (this.f9259ag) {
            if (this.f9275b != null) {
                VelocityTracker velocityTracker = this.f9254aa;
                velocityTracker.computeCurrentVelocity(1000, this.f9256ac);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f9251V);
                this.f9240K = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C1243a m = m35099m();
                m35137a(m35143a(m.f9300b, ((scrollX / clientWidth) - m.f9303e) / m.f9302d, xVelocity, (int) (this.f9247R - this.f9249T)), true, true, xVelocity);
            }
            m35098n();
            this.f9259ag = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: b */
    public void m35125b(float f) {
        ArrayList<C1243a> arrayList;
        if (!this.f9259ag) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f9275b != null) {
            this.f9247R += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.f9234E * clientWidth;
            float f3 = this.f9235F * clientWidth;
            C1243a aVar = this.f9278r.get(0);
            C1243a aVar2 = this.f9278r.get(arrayList.size() - 1);
            if (aVar.f9300b != 0) {
                f2 = aVar.f9303e * clientWidth;
            }
            if (aVar2.f9300b != this.f9275b.mo6275b() - 1) {
                f3 = aVar2.f9303e * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.f9247R += scrollX - i;
            scrollTo(i, getScrollY());
            m35110d(i);
            MotionEvent obtain = MotionEvent.obtain(this.f9260ah, SystemClock.uptimeMillis(), 2, this.f9247R, 0.0f, 0);
            this.f9254aa.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public boolean m35105g() {
        return this.f9259ag;
    }

    /* renamed from: a */
    private void m35134a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f9251V) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f9247R = motionEvent.getX(i);
            this.f9251V = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f9254aa;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: n */
    private void m35098n() {
        this.f9242M = false;
        this.f9243N = false;
        VelocityTracker velocityTracker = this.f9254aa;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9254aa = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f9239J != z) {
            this.f9239J = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f9275b == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f9234E)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f9235F));
    }

    /* renamed from: a */
    protected boolean mo6374a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && mo6374a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m35135a(keyEvent);
    }

    /* renamed from: a */
    public boolean m35135a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasModifiers(2)) {
                            return m35104h();
                        }
                        return m35115c(17);
                    case 22:
                        if (keyEvent.hasModifiers(2)) {
                            return m35103i();
                        }
                        return m35115c(66);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m35115c(2);
            } else {
                if (keyEvent.hasModifiers(1)) {
                    return m35115c(1);
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m35115c(int i) {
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
                    Log.e(f9220g, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 17 || i == 1) {
                z2 = m35104h();
            } else if (i == 66 || i == 2) {
                z2 = m35103i();
            }
        } else if (i == 17) {
            int i2 = m35136a(this.f9280t, findNextFocus).left;
            int i3 = m35136a(this.f9280t, view).left;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m35104h();
            }
        } else if (i == 66) {
            int i4 = m35136a(this.f9280t, findNextFocus).left;
            int i5 = m35136a(this.f9280t, view).left;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m35103i();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m35136a(Rect rect, View view) {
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

    /* renamed from: h */
    boolean m35104h() {
        int i = this.f9276c;
        if (i <= 0) {
            return false;
        }
        mo6375a(i - 1, true);
        return true;
    }

    /* renamed from: i */
    boolean m35103i() {
        PagerAdapter aVar = this.f9275b;
        if (aVar == null || this.f9276c >= aVar.mo6275b() - 1) {
            return false;
        }
        mo6375a(this.f9276c + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1243a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m35133a(childAt)) != null && a.f9300b == this.f9276c) {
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
        C1243a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m35133a(childAt)) != null && a.f9300b == this.f9276c) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1243a a;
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
            if (childAt.getVisibility() == 0 && (a = m35133a(childAt)) != null && a.f9300b == this.f9276c && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1243a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m35133a(childAt)) != null && a.f9300b == this.f9276c && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    /* loaded from: classes.dex */
    public class C1244b extends AccessibilityDelegateCompat {
        C1244b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m35093a());
            if (accessibilityEvent.getEventType() == 4096 && ViewPager.this.f9275b != null) {
                accessibilityEvent.setItemCount(ViewPager.this.f9275b.mo6275b());
                accessibilityEvent.setFromIndex(ViewPager.this.f9276c);
                accessibilityEvent.setToIndex(ViewPager.this.f9276c);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m38822b((CharSequence) ViewPager.class.getName());
            dVar.m38759l(m35093a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                dVar.m38808d(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                dVar.m38808d(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f9276c - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f9276c + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m35093a() {
            return ViewPager.this.f9275b != null && ViewPager.this.f9275b.mo6275b() > 1;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    private class C1248f extends DataSetObserver {
        C1248f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m35117c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m35117c();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f9290a;

        /* renamed from: b */
        public int f9291b;

        /* renamed from: c */
        float f9292c = 0.0f;

        /* renamed from: d */
        boolean f9293d;

        /* renamed from: e */
        int f9294e;

        /* renamed from: f */
        int f9295f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f9211a);
            this.f9291b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public static class C1250h implements Comparator<View> {
        C1250h() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f9290a != layoutParams2.f9290a) {
                return layoutParams.f9290a ? 1 : -1;
            }
            return layoutParams.f9294e - layoutParams2.f9294e;
        }
    }
}
