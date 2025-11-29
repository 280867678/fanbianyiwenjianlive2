package androidx.viewpager.widget.view;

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
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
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
public class XViewPager extends ViewGroup {

    /* renamed from: ad */
    private static final int f9317ad = -1;

    /* renamed from: ah */
    private static final int f9318ah = 2;

    /* renamed from: au */
    private static final int f9319au = 0;

    /* renamed from: av */
    private static final int f9320av = 1;

    /* renamed from: aw */
    private static final int f9321aw = 2;

    /* renamed from: p */
    public static final int f9323p = 0;

    /* renamed from: q */
    public static final int f9324q = 1;

    /* renamed from: r */
    public static final int f9325r = 2;

    /* renamed from: s */
    private static final String f9326s = "ViewPager";

    /* renamed from: t */
    private static final boolean f9327t = false;

    /* renamed from: u */
    private static final boolean f9328u = false;

    /* renamed from: v */
    private static final int f9329v = 1;

    /* renamed from: w */
    private static final int f9330w = 600;

    /* renamed from: x */
    private static final int f9331x = 25;

    /* renamed from: y */
    private static final int f9332y = 16;

    /* renamed from: z */
    private static final int f9333z = 400;

    /* renamed from: A */
    private int f9334A;

    /* renamed from: I */
    private Scroller f9340I;

    /* renamed from: J */
    private boolean f9341J;

    /* renamed from: K */
    private C1261f f9342K;

    /* renamed from: L */
    private int f9343L;

    /* renamed from: M */
    private Drawable f9344M;

    /* renamed from: N */
    private int f9345N;

    /* renamed from: O */
    private int f9346O;

    /* renamed from: P */
    private int f9347P;

    /* renamed from: Q */
    private int f9348Q;

    /* renamed from: R */
    private boolean f9349R;

    /* renamed from: S */
    private boolean f9350S;

    /* renamed from: T */
    private boolean f9351T;

    /* renamed from: V */
    private boolean f9353V;

    /* renamed from: W */
    private boolean f9354W;

    /* renamed from: aa */
    private int f9357aa;

    /* renamed from: ab */
    private int f9358ab;

    /* renamed from: ae */
    private VelocityTracker f9360ae;

    /* renamed from: af */
    private int f9361af;

    /* renamed from: ag */
    private int f9362ag;

    /* renamed from: ai */
    private boolean f9363ai;

    /* renamed from: aj */
    private long f9364aj;

    /* renamed from: am */
    private boolean f9367am;

    /* renamed from: an */
    private int f9368an;

    /* renamed from: ao */
    private List<AbstractC1259d> f9369ao;

    /* renamed from: ap */
    private AbstractC1259d f9370ap;

    /* renamed from: aq */
    private AbstractC1259d f9371aq;

    /* renamed from: ar */
    private List<AbstractC1258c> f9372ar;

    /* renamed from: as */
    private AbstractC1260e f9373as;

    /* renamed from: at */
    private int f9374at;

    /* renamed from: ax */
    private int f9375ax;

    /* renamed from: ay */
    private ArrayList<View> f9376ay;

    /* renamed from: c */
    protected PagerAdapter f9378c;

    /* renamed from: d */
    protected int f9379d;

    /* renamed from: g */
    protected int f9382g;

    /* renamed from: h */
    protected float f9383h;

    /* renamed from: i */
    protected float f9384i;

    /* renamed from: j */
    protected float f9385j;

    /* renamed from: k */
    protected float f9386k;

    /* renamed from: l */
    protected int f9387l;

    /* renamed from: m */
    protected int f9388m;

    /* renamed from: n */
    protected EdgeEffect f9389n;

    /* renamed from: o */
    protected EdgeEffect f9390o;

    /* renamed from: a */
    static final int[] f9316a = {16842931};

    /* renamed from: B */
    private static final Comparator<C1256a> f9314B = new Comparator<C1256a>() { // from class: androidx.viewpager.widget.view.XViewPager.1
        /* renamed from: a */
        public int compare(C1256a aVar, C1256a aVar2) {
            return aVar.f9404b - aVar2.f9404b;
        }
    };

    /* renamed from: C */
    private static final Interpolator f9315C = new Interpolator() { // from class: androidx.viewpager.widget.view.XViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: az */
    private static final C1263h f9322az = new C1263h();

    /* renamed from: b */
    protected final ArrayList<C1256a> f9377b = new ArrayList<>();

    /* renamed from: D */
    private final C1256a f9335D = new C1256a();

    /* renamed from: E */
    private final Rect f9336E = new Rect();

    /* renamed from: F */
    private int f9337F = -1;

    /* renamed from: G */
    private Parcelable f9338G = null;

    /* renamed from: H */
    private ClassLoader f9339H = null;

    /* renamed from: e */
    protected float f9380e = -3.4028235E38f;

    /* renamed from: f */
    protected float f9381f = Float.MAX_VALUE;

    /* renamed from: U */
    private int f9352U = 1;

    /* renamed from: ac */
    private int f9359ac = -1;

    /* renamed from: ak */
    private boolean f9365ak = true;

    /* renamed from: al */
    private boolean f9366al = false;

    /* renamed from: aA */
    private final Runnable f9355aA = new Runnable() { // from class: androidx.viewpager.widget.view.XViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            XViewPager.this.setScrollState(0);
            XViewPager.this.m35035d();
        }
    };

    /* renamed from: aB */
    private int f9356aB = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$c */
    /* loaded from: classes.dex */
    public interface AbstractC1258c {
        /* renamed from: a */
        void m35016a(@NonNull XViewPager xViewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$d */
    /* loaded from: classes.dex */
    public interface AbstractC1259d {
        /* renamed from: a */
        void mo35014a(int i);

        /* renamed from: a */
        void mo35013a(int i, float f, int i2);

        /* renamed from: b */
        void mo35012b(int i);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$e */
    /* loaded from: classes.dex */
    public interface AbstractC1260e {
        /* renamed from: a */
        void m35015a(@NonNull View view, float f);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$g */
    /* loaded from: classes.dex */
    public static class C1262g implements AbstractC1259d {
        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1259d
        /* renamed from: a */
        public void mo35014a(int i) {
        }

        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1259d
        /* renamed from: a */
        public void mo35013a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1259d
        /* renamed from: b */
        public void mo35012b(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.viewpager.widget.view.XViewPager$a */
    /* loaded from: classes.dex */
    public static class C1256a {

        /* renamed from: a */
        public Object f9403a;

        /* renamed from: b */
        public int f9404b;

        /* renamed from: c */
        public boolean f9405c;

        /* renamed from: d */
        public float f9406d;

        /* renamed from: e */
        public float f9407e;

        protected C1256a() {
        }
    }

    public XViewPager(@NonNull Context context) {
        super(context);
        m35074a();
    }

    public XViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m35074a();
    }

    /* renamed from: a */
    void m35074a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f9340I = new Scroller(context, f9315C);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f9358ab = viewConfiguration.getScaledPagingTouchSlop();
        this.f9387l = (int) (400.0f * f);
        this.f9361af = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f9389n = new EdgeEffect(context);
        this.f9390o = new EdgeEffect(context);
        this.f9388m = (int) (25.0f * f);
        this.f9362ag = (int) (2.0f * f);
        this.f9357aa = (int) (f * 16.0f);
        ViewCompat.m39058a(this, new C1257b());
        if (ViewCompat.m38975i(this) == 0) {
            ViewCompat.m38990e((View) this, 1);
        }
        ViewCompat.m39054a(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.view.XViewPager.4

            /* renamed from: b */
            private final Rect f9393b = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                WindowInsetsCompat a = ViewCompat.m39056a(view, anVar);
                if (a.m38530g()) {
                    return a;
                }
                Rect rect = this.f9393b;
                rect.left = a.m38542a();
                rect.top = a.m38536b();
                rect.right = a.m38534c();
                rect.bottom = a.m38533d();
                int childCount = XViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat b = ViewCompat.m39006b(XViewPager.this.getChildAt(i), a);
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
        removeCallbacks(this.f9355aA);
        Scroller scroller = this.f9340I;
        if (scroller != null && !scroller.isFinished()) {
            this.f9340I.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    void setScrollState(int i) {
        if (this.f9356aB != i) {
            this.f9356aB = i;
            if (this.f9373as != null) {
                m35042b(i != 0);
            }
            m35030f(i);
        }
    }

    public void setAdapter(@Nullable PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f9378c;
        if (aVar2 != null) {
            aVar2.mo35084a((ViewGroup) this);
            for (int i = 0; i < this.f9377b.size(); i++) {
                C1256a aVar3 = this.f9377b.get(i);
                this.f9378c.mo6276a((ViewGroup) this, aVar3.f9404b, aVar3.f9403a);
            }
            this.f9378c.mo35080b((ViewGroup) this);
            this.f9377b.clear();
            m35026j();
            this.f9379d = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar4 = this.f9378c;
        this.f9378c = aVar;
        this.f9334A = 0;
        if (this.f9378c != null) {
            if (this.f9342K == null) {
                this.f9342K = new C1261f();
            }
            this.f9351T = false;
            boolean z = this.f9365ak;
            this.f9365ak = true;
            this.f9334A = this.f9378c.mo6275b();
            if (this.f9337F >= 0) {
                this.f9378c.mo35088a(this.f9338G, this.f9339H);
                m35063a(this.f9337F, false, true);
                this.f9337F = -1;
                this.f9338G = null;
                this.f9339H = null;
            } else if (!z) {
                m35035d();
            } else {
                requestLayout();
            }
        }
        List<AbstractC1258c> list = this.f9372ar;
        if (!(list == null || list.isEmpty())) {
            int size = this.f9372ar.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f9372ar.get(i2).m35016a(this, aVar4, aVar);
            }
        }
    }

    /* renamed from: j */
    private void m35026j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f9394a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f9378c;
    }

    /* renamed from: a */
    public void m35055a(@NonNull AbstractC1258c cVar) {
        if (this.f9372ar == null) {
            this.f9372ar = new ArrayList();
        }
        this.f9372ar.add(cVar);
    }

    /* renamed from: b */
    public void m35044b(@NonNull AbstractC1258c cVar) {
        List<AbstractC1258c> list = this.f9372ar;
        if (list != null) {
            list.remove(cVar);
        }
    }

    protected int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.f9351T = false;
        m35063a(i, !this.f9365ak, false);
    }

    /* renamed from: a */
    public void m35065a(int i, boolean z) {
        this.f9351T = false;
        m35063a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f9379d;
    }

    /* renamed from: a */
    void m35063a(int i, boolean z, boolean z2) {
        m35062a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m35062a(int i, boolean z, boolean z2, int i2) {
        PagerAdapter aVar = this.f9378c;
        if (aVar == null || aVar.mo6275b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f9379d != i || this.f9377b.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f9378c.mo6275b()) {
                i = this.f9378c.mo6275b() - 1;
            }
            int i3 = this.f9352U;
            int i4 = this.f9379d;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f9377b.size(); i5++) {
                    this.f9377b.get(i5).f9405c = true;
                }
            }
            if (this.f9379d == i) {
                z3 = false;
            }
            if (this.f9365ak) {
                this.f9379d = i;
                if (z3) {
                    m35032e(i);
                }
                requestLayout();
                return;
            }
            m35071a(i);
            m35064a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m35064a(int i, boolean z, int i2, boolean z2) {
        C1256a b = m35048b(i);
        int clientWidth = b != null ? (int) (getClientWidth() * Math.max(this.f9380e, Math.min(b.f9407e, this.f9381f))) : 0;
        if (z) {
            m35067a(clientWidth, 0, i2);
            if (z2) {
                m35032e(i);
                return;
            }
            return;
        }
        if (z2) {
            m35032e(i);
        }
        m35053a(false);
        scrollTo(clientWidth, 0);
        m35039c(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC1259d dVar) {
        this.f9370ap = dVar;
    }

    /* renamed from: a */
    public void m35054a(@NonNull AbstractC1259d dVar) {
        if (this.f9369ao == null) {
            this.f9369ao = new ArrayList();
        }
        this.f9369ao.add(dVar);
    }

    /* renamed from: b */
    public void m35043b(@NonNull AbstractC1259d dVar) {
        List<AbstractC1259d> list = this.f9369ao;
        if (list != null) {
            list.remove(dVar);
        }
    }

    /* renamed from: b */
    public void m35050b() {
        List<AbstractC1259d> list = this.f9369ao;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: a */
    public void m35052a(boolean z, @Nullable AbstractC1260e eVar) {
        m35051a(z, eVar, 2);
    }

    /* renamed from: a */
    public void m35051a(boolean z, @Nullable AbstractC1260e eVar, int i) {
        int i2 = 1;
        boolean z2 = eVar != null;
        boolean z3 = z2 != (this.f9373as != null);
        this.f9373as = eVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.f9375ax = i2;
            this.f9374at = i;
        } else {
            this.f9375ax = 0;
        }
        if (z3) {
            m35035d();
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f9375ax == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f9376ay.get(i2).getLayoutParams()).f9399f;
    }

    /* renamed from: c */
    AbstractC1259d m35037c(AbstractC1259d dVar) {
        AbstractC1259d dVar2 = this.f9371aq;
        this.f9371aq = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f9352U;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f9326s, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f9352U) {
            this.f9352U = i;
            m35035d();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f9343L;
        this.f9343L = i;
        int width = getWidth();
        m35066a(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f9343L;
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f9344M = drawable;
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
        return super.verifyDrawable(drawable) || drawable == this.f9344M;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f9344M;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m35073a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    void m35068a(int i, int i2) {
        m35067a(i, i2, 0);
    }

    /* renamed from: a */
    void m35067a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f9340I;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f9341J ? this.f9340I.getCurrX() : this.f9340I.getStartX();
            this.f9340I.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int scrollY = getScrollY();
        int i6 = i - i4;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            m35053a(false);
            m35035d();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i8;
        float a = f2 + (m35073a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f * this.f9378c.m35077d(this.f9379d)) + this.f9343L)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f9341J = false;
        this.f9340I.startScroll(i4, scrollY, i6, i7, min);
        ViewCompat.m38979h(this);
    }

    /* renamed from: b */
    C1256a m35046b(int i, int i2) {
        C1256a aVar = new C1256a();
        aVar.f9404b = i;
        aVar.f9403a = this.f9378c.mo6277a((ViewGroup) this, i);
        aVar.f9406d = this.f9378c.m35077d(i);
        if (i2 < 0 || i2 >= this.f9377b.size()) {
            this.f9377b.add(aVar);
        } else {
            this.f9377b.add(i2, aVar);
        }
        return aVar;
    }

    /* renamed from: c */
    void m35041c() {
        int b = this.f9378c.mo6275b();
        this.f9334A = b;
        boolean z = this.f9377b.size() < (this.f9352U * 2) + 1 && this.f9377b.size() < b;
        int i = this.f9379d;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f9377b.size()) {
            C1256a aVar = this.f9377b.get(i2);
            int a = this.f9378c.mo26530a(aVar.f9403a);
            if (a != -1) {
                if (a == -2) {
                    this.f9377b.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f9378c.mo35084a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f9378c.mo6276a((ViewGroup) this, aVar.f9404b, aVar.f9403a);
                    if (this.f9379d == aVar.f9404b) {
                        i = Math.max(0, Math.min(this.f9379d, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (aVar.f9404b != a) {
                    if (aVar.f9404b == this.f9379d) {
                        i = a;
                    }
                    aVar.f9404b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f9378c.mo35080b((ViewGroup) this);
        }
        Collections.sort(this.f9377b, f9314B);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f9394a) {
                    layoutParams.f9396c = 0.0f;
                }
            }
            m35063a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: d */
    void m35035d() {
        m35071a(this.f9379d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        if (r8.f9404b == r17.f9379d) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        r8 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m35071a(int r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.view.XViewPager.m35071a(int):void");
    }

    /* renamed from: k */
    private void m35025k() {
        if (this.f9375ax != 0) {
            ArrayList<View> arrayList = this.f9376ay;
            if (arrayList == null) {
                this.f9376ay = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f9376ay.add(getChildAt(i));
            }
            Collections.sort(this.f9376ay, f9322az);
        }
    }

    /* renamed from: a */
    private void m35056a(C1256a aVar, int i, C1256a aVar2) {
        C1256a aVar3;
        C1256a aVar4;
        int b = this.f9378c.mo6275b();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f9343L / clientWidth : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f9404b;
            if (i2 < aVar.f9404b) {
                float f2 = aVar2.f9407e + aVar2.f9406d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f9404b && i4 < this.f9377b.size()) {
                    C1256a aVar5 = this.f9377b.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f9404b || i4 >= this.f9377b.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f9377b.get(i4);
                    }
                    while (i3 < aVar4.f9404b) {
                        f2 += this.f9378c.m35077d(i3) + f;
                        i3++;
                    }
                    aVar4.f9407e = f2;
                    f2 += aVar4.f9406d + f;
                    i3++;
                }
            } else if (i2 > aVar.f9404b) {
                int size = this.f9377b.size() - 1;
                float f3 = aVar2.f9407e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f9404b || size < 0) {
                        break;
                    }
                    C1256a aVar6 = this.f9377b.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f9404b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f9377b.get(size);
                    }
                    while (i2 > aVar3.f9404b) {
                        f3 -= this.f9378c.m35077d(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f9406d + f;
                    aVar3.f9407e = f3;
                }
            }
        }
        int size2 = this.f9377b.size();
        float f4 = aVar.f9407e;
        int i5 = aVar.f9404b - 1;
        this.f9380e = aVar.f9404b == 0 ? aVar.f9407e : -3.4028235E38f;
        int i6 = b - 1;
        this.f9381f = aVar.f9404b == i6 ? (aVar.f9407e + aVar.f9406d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C1256a aVar7 = this.f9377b.get(i7);
            while (i5 > aVar7.f9404b) {
                i5--;
                f4 -= this.f9378c.m35077d(i5) + f;
            }
            f4 -= aVar7.f9406d + f;
            aVar7.f9407e = f4;
            if (aVar7.f9404b == 0) {
                this.f9380e = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f9407e + aVar.f9406d + f;
        int i8 = aVar.f9404b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C1256a aVar8 = this.f9377b.get(i9);
            while (i8 < aVar8.f9404b) {
                i8++;
                f5 += this.f9378c.m35077d(i8) + f;
            }
            if (aVar8.f9404b == i6) {
                this.f9381f = (aVar8.f9406d + f5) - 1.0f;
            }
            aVar8.f9407e = f5;
            f5 += aVar8.f9406d + f;
            i9++;
            i8++;
        }
        this.f9366al = false;
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.view.XViewPager.SavedState.1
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
        int f9400a;

        /* renamed from: b */
        Parcelable f9401b;

        /* renamed from: c */
        ClassLoader f9402c;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f9400a);
            parcel.writeParcelable(this.f9401b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f9400a + C1705g.f11538d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f9400a = parcel.readInt();
            this.f9401b = parcel.readParcelable(classLoader);
            this.f9402c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9400a = this.f9379d;
        PagerAdapter aVar = this.f9378c;
        if (aVar != null) {
            savedState.f9401b = aVar.mo35090a();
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
        PagerAdapter aVar = this.f9378c;
        if (aVar != null) {
            aVar.mo35088a(savedState.f9401b, savedState.f9402c);
            m35063a(savedState.f9400a, false, true);
            return;
        }
        this.f9337F = savedState.f9400a;
        this.f9338G = savedState.f9401b;
        this.f9339H = savedState.f9402c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f9394a |= m35038c(view);
        if (!this.f9349R) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f9394a) {
            layoutParams2.f9397d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    private static boolean m35038c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f9349R) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C1256a m35058a(View view) {
        for (int i = 0; i < this.f9377b.size(); i++) {
            C1256a aVar = this.f9377b.get(i);
            if (this.f9378c.mo6278a(view, aVar.f9403a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C1256a m35045b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m35058a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C1256a m35048b(int i) {
        for (int i2 = 0; i2 < this.f9377b.size(); i2++) {
            C1256a aVar = this.f9377b.get(i2);
            if (aVar.f9404b == i) {
                return aVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9365ak = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f9382g = Math.min(measuredWidth / 10, this.f9357aa);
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
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f9394a)) {
                int i7 = layoutParams2.f9395b & 7;
                int i8 = layoutParams2.f9395b & 112;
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
        this.f9347P = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f9348Q = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f9349R = true;
        m35035d();
        this.f9349R = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f9394a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f9396c), 1073741824), this.f9348Q);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f9343L;
            m35066a(i, i3, i5, i5);
        }
    }

    /* renamed from: a */
    private void m35066a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f9377b.isEmpty()) {
            C1256a b = m35048b(this.f9379d);
            int min = (int) ((b != null ? Math.min(b.f9407e, this.f9381f) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m35053a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f9340I.isFinished()) {
            this.f9340I.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C1256a a;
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
                if (layoutParams.f9394a) {
                    int i14 = layoutParams.f9395b & 7;
                    int i15 = layoutParams.f9395b & 112;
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
                if (!layoutParams2.f9394a && (a = m35058a(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (a.f9407e * f)) + i12;
                    if (layoutParams2.f9397d) {
                        layoutParams2.f9397d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f9396c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - i11) - i9, 1073741824));
                    }
                    childAt2.layout(i19, i11, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + i11);
                }
            }
        }
        this.f9345N = i11;
        this.f9346O = i8 - i9;
        this.f9368an = i10;
        if (this.f9365ak) {
            z2 = false;
            m35064a(this.f9379d, false, 0, false);
        } else {
            z2 = false;
        }
        this.f9365ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f9341J = true;
        if (this.f9340I.isFinished() || !this.f9340I.computeScrollOffset()) {
            m35053a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f9340I.getCurrX();
        int currY = this.f9340I.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m35039c(currX)) {
                this.f9340I.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m38979h(this);
    }

    /* renamed from: c */
    protected boolean m35039c(int i) {
        if (this.f9377b.size() != 0) {
            C1256a m = m35023m();
            int clientWidth = getClientWidth();
            int i2 = this.f9343L;
            int i3 = clientWidth + i2;
            float f = clientWidth;
            int i4 = m.f9404b;
            float f2 = ((i / f) - m.f9407e) / (m.f9406d + (i2 / f));
            this.f9367am = false;
            m35070a(i4, f2, (int) (i3 * f2));
            if (this.f9367am) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f9365ak) {
            return false;
        } else {
            this.f9367am = false;
            m35070a(0, 0.0f, 0);
            if (this.f9367am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    @CallSuper
    /* renamed from: a */
    protected void m35070a(int i, float f, int i2) {
        if (this.f9368an > 0) {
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
                if (layoutParams.f9394a) {
                    int i6 = layoutParams.f9395b & 7;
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
        m35047b(i, f, i2);
        if (this.f9373as != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f9394a) {
                    this.f9373as.m35015a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f9367am = true;
    }

    /* renamed from: b */
    private void m35047b(int i, float f, int i2) {
        AbstractC1259d dVar = this.f9370ap;
        if (dVar != null) {
            dVar.mo35013a(i, f, i2);
        }
        List<AbstractC1259d> list = this.f9369ao;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC1259d dVar2 = this.f9369ao.get(i3);
                if (dVar2 != null) {
                    dVar2.mo35013a(i, f, i2);
                }
            }
        }
        AbstractC1259d dVar3 = this.f9371aq;
        if (dVar3 != null) {
            dVar3.mo35013a(i, f, i2);
        }
    }

    /* renamed from: e */
    private void m35032e(int i) {
        AbstractC1259d dVar = this.f9370ap;
        if (dVar != null) {
            dVar.mo35014a(i);
        }
        List<AbstractC1259d> list = this.f9369ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1259d dVar2 = this.f9369ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo35014a(i);
                }
            }
        }
        AbstractC1259d dVar3 = this.f9371aq;
        if (dVar3 != null) {
            dVar3.mo35014a(i);
        }
    }

    /* renamed from: f */
    private void m35030f(int i) {
        AbstractC1259d dVar = this.f9370ap;
        if (dVar != null) {
            dVar.mo35012b(i);
        }
        List<AbstractC1259d> list = this.f9369ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1259d dVar2 = this.f9369ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo35012b(i);
                }
            }
        }
        AbstractC1259d dVar3 = this.f9371aq;
        if (dVar3 != null) {
            dVar3.mo35012b(i);
        }
    }

    /* renamed from: a */
    private void m35053a(boolean z) {
        boolean z2 = this.f9356aB == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f9340I.isFinished()) {
                this.f9340I.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f9340I.getCurrX();
                int currY = this.f9340I.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m35039c(currX);
                    }
                }
            }
        }
        this.f9351T = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f9377b.size(); i++) {
            C1256a aVar = this.f9377b.get(i);
            if (aVar.f9405c) {
                aVar.f9405c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m39051a(this, this.f9355aA);
        } else {
            this.f9355aA.run();
        }
    }

    /* renamed from: a */
    protected boolean m35072a(float f, float f2) {
        return (f < ((float) this.f9382g) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f9382g)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m35042b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f9374at : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m35024l();
            return false;
        }
        if (action != 0) {
            if (this.f9353V) {
                return true;
            }
            if (this.f9354W) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f9385j = x;
            this.f9383h = x;
            float y = motionEvent.getY();
            this.f9386k = y;
            this.f9384i = y;
            this.f9359ac = motionEvent.getPointerId(0);
            this.f9354W = false;
            this.f9341J = true;
            this.f9340I.computeScrollOffset();
            if (this.f9356aB != 2 || Math.abs(this.f9340I.getFinalX() - this.f9340I.getCurrX()) <= this.f9362ag) {
                m35053a(false);
                this.f9353V = false;
            } else {
                this.f9340I.abortAnimation();
                this.f9351T = false;
                m35035d();
                this.f9353V = true;
                m35036c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f9359ac;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f9383h;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f9386k);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m35072a(this.f9383h, f) || !m35057a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f9358ab && abs * 0.5f > abs2) {
                        this.f9353V = true;
                        m35036c(true);
                        setScrollState(1);
                        this.f9383h = i2 > 0 ? this.f9385j + this.f9358ab : this.f9385j - this.f9358ab;
                        this.f9384i = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f9358ab) {
                        this.f9354W = true;
                    }
                    if (this.f9353V && m35049b(x2)) {
                        ViewCompat.m38979h(this);
                    }
                } else {
                    this.f9383h = x2;
                    this.f9384i = y2;
                    this.f9354W = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m35059a(motionEvent);
        }
        if (this.f9360ae == null) {
            this.f9360ae = VelocityTracker.obtain();
        }
        this.f9360ae.addMovement(motionEvent);
        return this.f9353V;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f9363ai) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f9378c) == null || aVar.mo6275b() == 0) {
            return false;
        }
        if (this.f9360ae == null) {
            this.f9360ae = VelocityTracker.obtain();
        }
        this.f9360ae.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f9340I.abortAnimation();
                this.f9351T = false;
                m35035d();
                float x = motionEvent.getX();
                this.f9385j = x;
                this.f9383h = x;
                float y = motionEvent.getY();
                this.f9386k = y;
                this.f9384i = y;
                this.f9359ac = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.f9353V) {
                    VelocityTracker velocityTracker = this.f9360ae;
                    velocityTracker.computeCurrentVelocity(1000, this.f9361af);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.f9359ac);
                    this.f9351T = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C1256a m = m35023m();
                    float f = clientWidth;
                    m35062a(m35069a(m.f9404b, ((scrollX / f) - m.f9407e) / (m.f9406d + (this.f9343L / f)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f9359ac)) - this.f9385j)), true, true, xVelocity);
                    z = m35024l();
                    break;
                }
                break;
            case 2:
                if (!this.f9353V) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f9359ac);
                    if (findPointerIndex == -1) {
                        z = m35024l();
                        break;
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f9383h);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f9384i);
                        if (abs > this.f9358ab && abs > abs2) {
                            this.f9353V = true;
                            m35036c(true);
                            float f2 = this.f9385j;
                            this.f9383h = x2 - f2 > 0.0f ? f2 + this.f9358ab : f2 - this.f9358ab;
                            this.f9384i = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f9353V) {
                    z = false | m35049b(motionEvent.getX(motionEvent.findPointerIndex(this.f9359ac)));
                    break;
                }
                break;
            case 3:
                if (this.f9353V) {
                    m35064a(this.f9379d, true, 0, false);
                    z = m35024l();
                    break;
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f9383h = motionEvent.getX(actionIndex);
                this.f9359ac = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m35059a(motionEvent);
                this.f9383h = motionEvent.getX(motionEvent.findPointerIndex(this.f9359ac));
                break;
        }
        if (z) {
            ViewCompat.m38979h(this);
        }
        return true;
    }

    /* renamed from: l */
    private boolean m35024l() {
        this.f9359ac = -1;
        m35022n();
        this.f9389n.onRelease();
        this.f9390o.onRelease();
        return this.f9389n.isFinished() || this.f9390o.isFinished();
    }

    /* renamed from: c */
    private void m35036c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: b */
    protected boolean m35049b(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f9383h - f;
        this.f9383h = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f9380e * clientWidth;
        float f4 = this.f9381f * clientWidth;
        boolean z3 = false;
        C1256a aVar = this.f9377b.get(0);
        ArrayList<C1256a> arrayList = this.f9377b;
        C1256a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f9404b != 0) {
            f3 = aVar.f9407e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f9404b != this.f9378c.mo6275b() - 1) {
            f4 = aVar2.f9407e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f9389n.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f9390o.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f9383h += scrollX - i;
        scrollTo(i, getScrollY());
        m35039c(i);
        return z3;
    }

    /* renamed from: m */
    private C1256a m35023m() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f9343L / clientWidth : 0.0f;
        C1256a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f9377b.size()) {
            C1256a aVar2 = this.f9377b.get(i2);
            if (!z && aVar2.f9404b != (i = i3 + 1)) {
                aVar2 = this.f9335D;
                aVar2.f9407e = f2 + f3 + f;
                aVar2.f9404b = i;
                aVar2.f9406d = this.f9378c.m35077d(aVar2.f9404b);
                i2--;
            }
            f2 = aVar2.f9407e;
            float f4 = aVar2.f9406d + f2 + f;
            if (!z && scrollX < f2) {
                return aVar;
            }
            if (scrollX < f4 || i2 == this.f9377b.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f9404b;
            f3 = aVar2.f9406d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: a */
    protected int m35069a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f9388m || Math.abs(i2) <= this.f9387l) {
            i += (int) (f + (i >= this.f9379d ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f9377b.size() <= 0) {
            return i;
        }
        ArrayList<C1256a> arrayList = this.f9377b;
        return Math.max(this.f9377b.get(0).f9404b, Math.min(i, arrayList.get(arrayList.size() - 1).f9404b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f9378c) != null && aVar.mo6275b() > 1)) {
            if (!this.f9389n.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f9380e * width);
                this.f9389n.setSize(height, width);
                z = false | this.f9389n.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f9390o.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f9381f + 1.0f)) * width2);
                this.f9390o.setSize(height2, width2);
                z |= this.f9390o.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f9389n.finish();
            this.f9390o.finish();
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
        if (this.f9343L > 0 && this.f9344M != null && this.f9377b.size() > 0 && this.f9378c != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f2 = this.f9343L / width2;
            int i = 0;
            C1256a aVar = this.f9377b.get(0);
            float f3 = aVar.f9407e;
            int size = this.f9377b.size();
            int i2 = this.f9377b.get(size - 1).f9404b;
            for (int i3 = aVar.f9404b; i3 < i2; i3++) {
                while (i3 > aVar.f9404b && i < size) {
                    i++;
                    aVar = this.f9377b.get(i);
                }
                if (i3 == aVar.f9404b) {
                    f = (aVar.f9407e + aVar.f9406d) * width2;
                    f3 = aVar.f9407e + aVar.f9406d + f2;
                } else {
                    float d = this.f9378c.m35077d(i3);
                    f = (f3 + d) * width2;
                    f3 += d + f2;
                }
                if (this.f9343L + f > scrollX) {
                    f2 = f2;
                    this.f9344M.setBounds(Math.round(f), this.f9345N, Math.round(this.f9343L + f), this.f9346O);
                    this.f9344M.draw(canvas);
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
    public boolean m35033e() {
        if (this.f9353V) {
            return false;
        }
        this.f9363ai = true;
        setScrollState(1);
        this.f9383h = 0.0f;
        this.f9385j = 0.0f;
        VelocityTracker velocityTracker = this.f9360ae;
        if (velocityTracker == null) {
            this.f9360ae = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f9360ae.addMovement(obtain);
        obtain.recycle();
        this.f9364aj = uptimeMillis;
        return true;
    }

    /* renamed from: f */
    public void m35031f() {
        if (this.f9363ai) {
            if (this.f9378c != null) {
                VelocityTracker velocityTracker = this.f9360ae;
                velocityTracker.computeCurrentVelocity(1000, this.f9361af);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f9359ac);
                this.f9351T = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C1256a m = m35023m();
                m35062a(m35069a(m.f9404b, ((scrollX / clientWidth) - m.f9407e) / m.f9406d, xVelocity, (int) (this.f9383h - this.f9385j)), true, true, xVelocity);
            }
            m35022n();
            this.f9363ai = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: c */
    public void m35040c(float f) {
        ArrayList<C1256a> arrayList;
        if (!this.f9363ai) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f9378c != null) {
            this.f9383h += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.f9380e * clientWidth;
            float f3 = this.f9381f * clientWidth;
            C1256a aVar = this.f9377b.get(0);
            C1256a aVar2 = this.f9377b.get(arrayList.size() - 1);
            if (aVar.f9404b != 0) {
                f2 = aVar.f9407e * clientWidth;
            }
            if (aVar2.f9404b != this.f9378c.mo6275b() - 1) {
                f3 = aVar2.f9407e * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.f9383h += scrollX - i;
            scrollTo(i, getScrollY());
            m35039c(i);
            MotionEvent obtain = MotionEvent.obtain(this.f9364aj, SystemClock.uptimeMillis(), 2, this.f9383h, 0.0f, 0);
            this.f9360ae.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public boolean m35029g() {
        return this.f9363ai;
    }

    /* renamed from: a */
    private void m35059a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f9359ac) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f9383h = motionEvent.getX(i);
            this.f9359ac = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f9360ae;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: n */
    private void m35022n() {
        this.f9353V = false;
        this.f9354W = false;
        VelocityTracker velocityTracker = this.f9360ae;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9360ae = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f9350S != z) {
            this.f9350S = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f9378c == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f9380e)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f9381f));
    }

    /* renamed from: a */
    protected boolean m35057a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m35057a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m35060a(keyEvent);
    }

    /* renamed from: a */
    public boolean m35060a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasModifiers(2)) {
                            return m35028h();
                        }
                        return m35034d(17);
                    case 22:
                        if (keyEvent.hasModifiers(2)) {
                            return m35027i();
                        }
                        return m35034d(66);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m35034d(2);
            } else {
                if (keyEvent.hasModifiers(1)) {
                    return m35034d(1);
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m35034d(int i) {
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
                    Log.e(f9326s, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 17 || i == 1) {
                z2 = m35028h();
            } else if (i == 66 || i == 2) {
                z2 = m35027i();
            }
        } else if (i == 17) {
            int i2 = m35061a(this.f9336E, findNextFocus).left;
            int i3 = m35061a(this.f9336E, view).left;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m35028h();
            }
        } else if (i == 66) {
            int i4 = m35061a(this.f9336E, findNextFocus).left;
            int i5 = m35061a(this.f9336E, view).left;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m35027i();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m35061a(Rect rect, View view) {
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
    boolean m35028h() {
        int i = this.f9379d;
        if (i <= 0) {
            return false;
        }
        m35065a(i - 1, true);
        return true;
    }

    /* renamed from: i */
    boolean m35027i() {
        PagerAdapter aVar = this.f9378c;
        if (aVar == null || this.f9379d >= aVar.mo6275b() - 1) {
            return false;
        }
        m35065a(this.f9379d + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1256a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m35058a(childAt)) != null && a.f9404b == this.f9379d) {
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
        C1256a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m35058a(childAt)) != null && a.f9404b == this.f9379d) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1256a a;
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
            if (childAt.getVisibility() == 0 && (a = m35058a(childAt)) != null && a.f9404b == this.f9379d && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1256a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m35058a(childAt)) != null && a.f9404b == this.f9379d && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
    /* renamed from: androidx.viewpager.widget.view.XViewPager$b */
    /* loaded from: classes.dex */
    public class C1257b extends AccessibilityDelegateCompat {
        C1257b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m35017a());
            if (accessibilityEvent.getEventType() == 4096 && XViewPager.this.f9378c != null) {
                accessibilityEvent.setItemCount(XViewPager.this.f9378c.mo6275b());
                accessibilityEvent.setFromIndex(XViewPager.this.f9379d);
                accessibilityEvent.setToIndex(XViewPager.this.f9379d);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m38822b((CharSequence) ViewPager.class.getName());
            dVar.m38759l(m35017a());
            if (XViewPager.this.canScrollHorizontally(1)) {
                dVar.m38808d(4096);
            }
            if (XViewPager.this.canScrollHorizontally(-1)) {
                dVar.m38808d(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !XViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                XViewPager xViewPager = XViewPager.this;
                xViewPager.setCurrentItem(xViewPager.f9379d - 1);
                return true;
            } else if (!XViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                XViewPager xViewPager2 = XViewPager.this;
                xViewPager2.setCurrentItem(xViewPager2.f9379d + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m35017a() {
            return XViewPager.this.f9378c != null && XViewPager.this.f9378c.mo6275b() > 1;
        }
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$f */
    /* loaded from: classes.dex */
    private class C1261f extends DataSetObserver {
        C1261f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            XViewPager.this.m35041c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            XViewPager.this.m35041c();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f9394a;

        /* renamed from: b */
        public int f9395b;

        /* renamed from: c */
        float f9396c = 0.0f;

        /* renamed from: d */
        boolean f9397d;

        /* renamed from: e */
        int f9398e;

        /* renamed from: f */
        int f9399f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XViewPager.f9316a);
            this.f9395b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.view.XViewPager$h */
    /* loaded from: classes.dex */
    public static class C1263h implements Comparator<View> {
        C1263h() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f9394a != layoutParams2.f9394a) {
                return layoutParams.f9394a ? 1 : -1;
            }
            return layoutParams.f9398e - layoutParams2.f9398e;
        }
    }
}
