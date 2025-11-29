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
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1493g;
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
    private static final int f7931ad = -1;

    /* renamed from: ah */
    private static final int f7932ah = 2;

    /* renamed from: au */
    private static final int f7933au = 0;

    /* renamed from: av */
    private static final int f7934av = 1;

    /* renamed from: aw */
    private static final int f7935aw = 2;

    /* renamed from: p */
    public static final int f7937p = 0;

    /* renamed from: q */
    public static final int f7938q = 1;

    /* renamed from: r */
    public static final int f7939r = 2;

    /* renamed from: s */
    private static final String f7940s = "ViewPager";

    /* renamed from: t */
    private static final boolean f7941t = false;

    /* renamed from: u */
    private static final boolean f7942u = false;

    /* renamed from: v */
    private static final int f7943v = 1;

    /* renamed from: w */
    private static final int f7944w = 600;

    /* renamed from: x */
    private static final int f7945x = 25;

    /* renamed from: y */
    private static final int f7946y = 16;

    /* renamed from: z */
    private static final int f7947z = 400;

    /* renamed from: A */
    private int f7948A;

    /* renamed from: I */
    private Scroller f7954I;

    /* renamed from: J */
    private boolean f7955J;

    /* renamed from: K */
    private C1100f f7956K;

    /* renamed from: L */
    private int f7957L;

    /* renamed from: M */
    private Drawable f7958M;

    /* renamed from: N */
    private int f7959N;

    /* renamed from: O */
    private int f7960O;

    /* renamed from: P */
    private int f7961P;

    /* renamed from: Q */
    private int f7962Q;

    /* renamed from: R */
    private boolean f7963R;

    /* renamed from: S */
    private boolean f7964S;

    /* renamed from: T */
    private boolean f7965T;

    /* renamed from: V */
    private boolean f7967V;

    /* renamed from: W */
    private boolean f7968W;

    /* renamed from: aa */
    private int f7971aa;

    /* renamed from: ab */
    private int f7972ab;

    /* renamed from: ae */
    private VelocityTracker f7974ae;

    /* renamed from: af */
    private int f7975af;

    /* renamed from: ag */
    private int f7976ag;

    /* renamed from: ai */
    private boolean f7977ai;

    /* renamed from: aj */
    private long f7978aj;

    /* renamed from: am */
    private boolean f7981am;

    /* renamed from: an */
    private int f7982an;

    /* renamed from: ao */
    private List<AbstractC1098d> f7983ao;

    /* renamed from: ap */
    private AbstractC1098d f7984ap;

    /* renamed from: aq */
    private AbstractC1098d f7985aq;

    /* renamed from: ar */
    private List<AbstractC1097c> f7986ar;

    /* renamed from: as */
    private AbstractC1099e f7987as;

    /* renamed from: at */
    private int f7988at;

    /* renamed from: ax */
    private int f7989ax;

    /* renamed from: ay */
    private ArrayList<View> f7990ay;

    /* renamed from: c */
    protected PagerAdapter f7992c;

    /* renamed from: d */
    protected int f7993d;

    /* renamed from: g */
    protected int f7996g;

    /* renamed from: h */
    protected float f7997h;

    /* renamed from: i */
    protected float f7998i;

    /* renamed from: j */
    protected float f7999j;

    /* renamed from: k */
    protected float f8000k;

    /* renamed from: l */
    protected int f8001l;

    /* renamed from: m */
    protected int f8002m;

    /* renamed from: n */
    protected EdgeEffect f8003n;

    /* renamed from: o */
    protected EdgeEffect f8004o;

    /* renamed from: a */
    static final int[] f7930a = {16842931};

    /* renamed from: B */
    private static final Comparator<C1095a> f7928B = new Comparator<C1095a>() { // from class: androidx.viewpager.widget.view.XViewPager.1
        /* renamed from: a */
        public int compare(C1095a aVar, C1095a aVar2) {
            return aVar.f8018b - aVar2.f8018b;
        }
    };

    /* renamed from: C */
    private static final Interpolator f7929C = new Interpolator() { // from class: androidx.viewpager.widget.view.XViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: az */
    private static final C1102h f7936az = new C1102h();

    /* renamed from: b */
    protected final ArrayList<C1095a> f7991b = new ArrayList<>();

    /* renamed from: D */
    private final C1095a f7949D = new C1095a();

    /* renamed from: E */
    private final Rect f7950E = new Rect();

    /* renamed from: F */
    private int f7951F = -1;

    /* renamed from: G */
    private Parcelable f7952G = null;

    /* renamed from: H */
    private ClassLoader f7953H = null;

    /* renamed from: e */
    protected float f7994e = -3.4028235E38f;

    /* renamed from: f */
    protected float f7995f = Float.MAX_VALUE;

    /* renamed from: U */
    private int f7966U = 1;

    /* renamed from: ac */
    private int f7973ac = -1;

    /* renamed from: ak */
    private boolean f7979ak = true;

    /* renamed from: al */
    private boolean f7980al = false;

    /* renamed from: aA */
    private final Runnable f7969aA = new Runnable() { // from class: androidx.viewpager.widget.view.XViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            XViewPager.this.setScrollState(0);
            XViewPager.this.m31050d();
        }
    };

    /* renamed from: aB */
    private int f7970aB = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$c */
    /* loaded from: classes.dex */
    public interface AbstractC1097c {
        /* renamed from: a */
        void m31031a(@NonNull XViewPager xViewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$d */
    /* loaded from: classes.dex */
    public interface AbstractC1098d {
        /* renamed from: a */
        void mo31029a(int i);

        /* renamed from: a */
        void mo31028a(int i, float f, int i2);

        /* renamed from: b */
        void mo31027b(int i);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$e */
    /* loaded from: classes.dex */
    public interface AbstractC1099e {
        /* renamed from: a */
        void m31030a(@NonNull View view, float f);
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$g */
    /* loaded from: classes.dex */
    public static class C1101g implements AbstractC1098d {
        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1098d
        /* renamed from: a */
        public void mo31029a(int i) {
        }

        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1098d
        /* renamed from: a */
        public void mo31028a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.view.XViewPager.AbstractC1098d
        /* renamed from: b */
        public void mo31027b(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.viewpager.widget.view.XViewPager$a */
    /* loaded from: classes.dex */
    public static class C1095a {

        /* renamed from: a */
        public Object f8017a;

        /* renamed from: b */
        public int f8018b;

        /* renamed from: c */
        public boolean f8019c;

        /* renamed from: d */
        public float f8020d;

        /* renamed from: e */
        public float f8021e;

        protected C1095a() {
        }
    }

    public XViewPager(@NonNull Context context) {
        super(context);
        m31089a();
    }

    public XViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m31089a();
    }

    /* renamed from: a */
    void m31089a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f7954I = new Scroller(context, f7929C);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f7972ab = viewConfiguration.getScaledPagingTouchSlop();
        this.f8001l = (int) (400.0f * f);
        this.f7975af = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8003n = new EdgeEffect(context);
        this.f8004o = new EdgeEffect(context);
        this.f8002m = (int) (25.0f * f);
        this.f7976ag = (int) (2.0f * f);
        this.f7971aa = (int) (f * 16.0f);
        ViewCompat.m35291a(this, new C1096b());
        if (ViewCompat.m35213i(this) == 0) {
            ViewCompat.m35228e((View) this, 1);
        }
        ViewCompat.m35289a(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.view.XViewPager.4

            /* renamed from: b */
            private final Rect f8007b = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                WindowInsetsCompat a = ViewCompat.m35290a(view, amVar);
                if (a.m34780g()) {
                    return a;
                }
                Rect rect = this.f8007b;
                rect.left = a.m34790a();
                rect.top = a.m34785b();
                rect.right = a.m34784c();
                rect.bottom = a.m34783d();
                int childCount = XViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat b = ViewCompat.m35244b(XViewPager.this.getChildAt(i), a);
                    rect.left = Math.min(b.m34790a(), rect.left);
                    rect.top = Math.min(b.m34785b(), rect.top);
                    rect.right = Math.min(b.m34784c(), rect.right);
                    rect.bottom = Math.min(b.m34783d(), rect.bottom);
                }
                return a.m34789a(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f7969aA);
        Scroller scroller = this.f7954I;
        if (scroller != null && !scroller.isFinished()) {
            this.f7954I.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    void setScrollState(int i) {
        if (this.f7970aB != i) {
            this.f7970aB = i;
            if (this.f7987as != null) {
                m31057b(i != 0);
            }
            m31045f(i);
        }
    }

    public void setAdapter(@Nullable PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f7992c;
        if (aVar2 != null) {
            aVar2.mo31099a((ViewGroup) this);
            for (int i = 0; i < this.f7991b.size(); i++) {
                C1095a aVar3 = this.f7991b.get(i);
                this.f7992c.mo4052a((ViewGroup) this, aVar3.f8018b, aVar3.f8017a);
            }
            this.f7992c.mo31095b((ViewGroup) this);
            this.f7991b.clear();
            m31041j();
            this.f7993d = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar4 = this.f7992c;
        this.f7992c = aVar;
        this.f7948A = 0;
        if (this.f7992c != null) {
            if (this.f7956K == null) {
                this.f7956K = new C1100f();
            }
            this.f7965T = false;
            boolean z = this.f7979ak;
            this.f7979ak = true;
            this.f7948A = this.f7992c.mo4051b();
            if (this.f7951F >= 0) {
                this.f7992c.mo31103a(this.f7952G, this.f7953H);
                m31078a(this.f7951F, false, true);
                this.f7951F = -1;
                this.f7952G = null;
                this.f7953H = null;
            } else if (!z) {
                m31050d();
            } else {
                requestLayout();
            }
        }
        List<AbstractC1097c> list = this.f7986ar;
        if (!(list == null || list.isEmpty())) {
            int size = this.f7986ar.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f7986ar.get(i2).m31031a(this, aVar4, aVar);
            }
        }
    }

    /* renamed from: j */
    private void m31041j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f8008a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f7992c;
    }

    /* renamed from: a */
    public void m31070a(@NonNull AbstractC1097c cVar) {
        if (this.f7986ar == null) {
            this.f7986ar = new ArrayList();
        }
        this.f7986ar.add(cVar);
    }

    /* renamed from: b */
    public void m31059b(@NonNull AbstractC1097c cVar) {
        List<AbstractC1097c> list = this.f7986ar;
        if (list != null) {
            list.remove(cVar);
        }
    }

    protected int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.f7965T = false;
        m31078a(i, !this.f7979ak, false);
    }

    /* renamed from: a */
    public void m31080a(int i, boolean z) {
        this.f7965T = false;
        m31078a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f7993d;
    }

    /* renamed from: a */
    void m31078a(int i, boolean z, boolean z2) {
        m31077a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m31077a(int i, boolean z, boolean z2, int i2) {
        PagerAdapter aVar = this.f7992c;
        if (aVar == null || aVar.mo4051b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f7993d != i || this.f7991b.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f7992c.mo4051b()) {
                i = this.f7992c.mo4051b() - 1;
            }
            int i3 = this.f7966U;
            int i4 = this.f7993d;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f7991b.size(); i5++) {
                    this.f7991b.get(i5).f8019c = true;
                }
            }
            if (this.f7993d == i) {
                z3 = false;
            }
            if (this.f7979ak) {
                this.f7993d = i;
                if (z3) {
                    m31047e(i);
                }
                requestLayout();
                return;
            }
            m31086a(i);
            m31079a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m31079a(int i, boolean z, int i2, boolean z2) {
        C1095a b = m31063b(i);
        int clientWidth = b != null ? (int) (getClientWidth() * Math.max(this.f7994e, Math.min(b.f8021e, this.f7995f))) : 0;
        if (z) {
            m31082a(clientWidth, 0, i2);
            if (z2) {
                m31047e(i);
                return;
            }
            return;
        }
        if (z2) {
            m31047e(i);
        }
        m31068a(false);
        scrollTo(clientWidth, 0);
        m31054c(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC1098d dVar) {
        this.f7984ap = dVar;
    }

    /* renamed from: a */
    public void m31069a(@NonNull AbstractC1098d dVar) {
        if (this.f7983ao == null) {
            this.f7983ao = new ArrayList();
        }
        this.f7983ao.add(dVar);
    }

    /* renamed from: b */
    public void m31058b(@NonNull AbstractC1098d dVar) {
        List<AbstractC1098d> list = this.f7983ao;
        if (list != null) {
            list.remove(dVar);
        }
    }

    /* renamed from: b */
    public void m31065b() {
        List<AbstractC1098d> list = this.f7983ao;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: a */
    public void m31067a(boolean z, @Nullable AbstractC1099e eVar) {
        m31066a(z, eVar, 2);
    }

    /* renamed from: a */
    public void m31066a(boolean z, @Nullable AbstractC1099e eVar, int i) {
        int i2 = 1;
        boolean z2 = eVar != null;
        boolean z3 = z2 != (this.f7987as != null);
        this.f7987as = eVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.f7989ax = i2;
            this.f7988at = i;
        } else {
            this.f7989ax = 0;
        }
        if (z3) {
            m31050d();
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f7989ax == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f7990ay.get(i2).getLayoutParams()).f8013f;
    }

    /* renamed from: c */
    AbstractC1098d m31052c(AbstractC1098d dVar) {
        AbstractC1098d dVar2 = this.f7985aq;
        this.f7985aq = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f7966U;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f7940s, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f7966U) {
            this.f7966U = i;
            m31050d();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f7957L;
        this.f7957L = i;
        int width = getWidth();
        m31081a(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f7957L;
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f7958M = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(@DrawableRes int i) {
        setPageMarginDrawable(ContextCompat.m35941a(getContext(), i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7958M;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7958M;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m31088a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    void m31083a(int i, int i2) {
        m31082a(i, i2, 0);
    }

    /* renamed from: a */
    void m31082a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f7954I;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f7955J ? this.f7954I.getCurrX() : this.f7954I.getStartX();
            this.f7954I.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int scrollY = getScrollY();
        int i6 = i - i4;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            m31068a(false);
            m31050d();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i8;
        float a = f2 + (m31088a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f * this.f7992c.m31092d(this.f7993d)) + this.f7957L)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f7955J = false;
        this.f7954I.startScroll(i4, scrollY, i6, i7, min);
        ViewCompat.m35217h(this);
    }

    /* renamed from: b */
    C1095a m31061b(int i, int i2) {
        C1095a aVar = new C1095a();
        aVar.f8018b = i;
        aVar.f8017a = this.f7992c.mo4053a((ViewGroup) this, i);
        aVar.f8020d = this.f7992c.m31092d(i);
        if (i2 < 0 || i2 >= this.f7991b.size()) {
            this.f7991b.add(aVar);
        } else {
            this.f7991b.add(i2, aVar);
        }
        return aVar;
    }

    /* renamed from: c */
    void m31056c() {
        int b = this.f7992c.mo4051b();
        this.f7948A = b;
        boolean z = this.f7991b.size() < (this.f7966U * 2) + 1 && this.f7991b.size() < b;
        int i = this.f7993d;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f7991b.size()) {
            C1095a aVar = this.f7991b.get(i2);
            int a = this.f7992c.mo23847a(aVar.f8017a);
            if (a != -1) {
                if (a == -2) {
                    this.f7991b.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f7992c.mo31099a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f7992c.mo4052a((ViewGroup) this, aVar.f8018b, aVar.f8017a);
                    if (this.f7993d == aVar.f8018b) {
                        i = Math.max(0, Math.min(this.f7993d, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (aVar.f8018b != a) {
                    if (aVar.f8018b == this.f7993d) {
                        i = a;
                    }
                    aVar.f8018b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f7992c.mo31095b((ViewGroup) this);
        }
        Collections.sort(this.f7991b, f7928B);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f8008a) {
                    layoutParams.f8010c = 0.0f;
                }
            }
            m31078a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: d */
    void m31050d() {
        m31086a(this.f7993d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        if (r8.f8018b == r17.f7993d) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        r8 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m31086a(int r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.view.XViewPager.m31086a(int):void");
    }

    /* renamed from: k */
    private void m31040k() {
        if (this.f7989ax != 0) {
            ArrayList<View> arrayList = this.f7990ay;
            if (arrayList == null) {
                this.f7990ay = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f7990ay.add(getChildAt(i));
            }
            Collections.sort(this.f7990ay, f7936az);
        }
    }

    /* renamed from: a */
    private void m31071a(C1095a aVar, int i, C1095a aVar2) {
        C1095a aVar3;
        C1095a aVar4;
        int b = this.f7992c.mo4051b();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f7957L / clientWidth : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f8018b;
            if (i2 < aVar.f8018b) {
                float f2 = aVar2.f8021e + aVar2.f8020d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f8018b && i4 < this.f7991b.size()) {
                    C1095a aVar5 = this.f7991b.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f8018b || i4 >= this.f7991b.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f7991b.get(i4);
                    }
                    while (i3 < aVar4.f8018b) {
                        f2 += this.f7992c.m31092d(i3) + f;
                        i3++;
                    }
                    aVar4.f8021e = f2;
                    f2 += aVar4.f8020d + f;
                    i3++;
                }
            } else if (i2 > aVar.f8018b) {
                int size = this.f7991b.size() - 1;
                float f3 = aVar2.f8021e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f8018b || size < 0) {
                        break;
                    }
                    C1095a aVar6 = this.f7991b.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f8018b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f7991b.get(size);
                    }
                    while (i2 > aVar3.f8018b) {
                        f3 -= this.f7992c.m31092d(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f8020d + f;
                    aVar3.f8021e = f3;
                }
            }
        }
        int size2 = this.f7991b.size();
        float f4 = aVar.f8021e;
        int i5 = aVar.f8018b - 1;
        this.f7994e = aVar.f8018b == 0 ? aVar.f8021e : -3.4028235E38f;
        int i6 = b - 1;
        this.f7995f = aVar.f8018b == i6 ? (aVar.f8021e + aVar.f8020d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C1095a aVar7 = this.f7991b.get(i7);
            while (i5 > aVar7.f8018b) {
                i5--;
                f4 -= this.f7992c.m31092d(i5) + f;
            }
            f4 -= aVar7.f8020d + f;
            aVar7.f8021e = f4;
            if (aVar7.f8018b == 0) {
                this.f7994e = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f8021e + aVar.f8020d + f;
        int i8 = aVar.f8018b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C1095a aVar8 = this.f7991b.get(i9);
            while (i8 < aVar8.f8018b) {
                i8++;
                f5 += this.f7992c.m31092d(i8) + f;
            }
            if (aVar8.f8018b == i6) {
                this.f7995f = (aVar8.f8020d + f5) - 1.0f;
            }
            aVar8.f8021e = f5;
            f5 += aVar8.f8020d + f;
            i9++;
            i8++;
        }
        this.f7980al = false;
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
        int f8014a;

        /* renamed from: b */
        Parcelable f8015b;

        /* renamed from: c */
        ClassLoader f8016c;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8014a);
            parcel.writeParcelable(this.f8015b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f8014a + C1493g.f10008d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f8014a = parcel.readInt();
            this.f8015b = parcel.readParcelable(classLoader);
            this.f8016c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8014a = this.f7993d;
        PagerAdapter aVar = this.f7992c;
        if (aVar != null) {
            savedState.f8015b = aVar.mo31105a();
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
        PagerAdapter aVar = this.f7992c;
        if (aVar != null) {
            aVar.mo31103a(savedState.f8015b, savedState.f8016c);
            m31078a(savedState.f8014a, false, true);
            return;
        }
        this.f7951F = savedState.f8014a;
        this.f7952G = savedState.f8015b;
        this.f7953H = savedState.f8016c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f8008a |= m31053c(view);
        if (!this.f7963R) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f8008a) {
            layoutParams2.f8011d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    private static boolean m31053c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f7963R) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C1095a m31073a(View view) {
        for (int i = 0; i < this.f7991b.size(); i++) {
            C1095a aVar = this.f7991b.get(i);
            if (this.f7992c.mo4054a(view, aVar.f8017a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C1095a m31060b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m31073a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C1095a m31063b(int i) {
        for (int i2 = 0; i2 < this.f7991b.size(); i2++) {
            C1095a aVar = this.f7991b.get(i2);
            if (aVar.f8018b == i) {
                return aVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7979ak = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f7996g = Math.min(measuredWidth / 10, this.f7971aa);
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
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f8008a)) {
                int i7 = layoutParams2.f8009b & 7;
                int i8 = layoutParams2.f8009b & 112;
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
        this.f7961P = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f7962Q = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f7963R = true;
        m31050d();
        this.f7963R = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f8008a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f8010c), 1073741824), this.f7962Q);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f7957L;
            m31081a(i, i3, i5, i5);
        }
    }

    /* renamed from: a */
    private void m31081a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f7991b.isEmpty()) {
            C1095a b = m31063b(this.f7993d);
            int min = (int) ((b != null ? Math.min(b.f8021e, this.f7995f) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m31068a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f7954I.isFinished()) {
            this.f7954I.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C1095a a;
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
                if (layoutParams.f8008a) {
                    int i14 = layoutParams.f8009b & 7;
                    int i15 = layoutParams.f8009b & 112;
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
                if (!layoutParams2.f8008a && (a = m31073a(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (a.f8021e * f)) + i12;
                    if (layoutParams2.f8011d) {
                        layoutParams2.f8011d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f8010c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - i11) - i9, 1073741824));
                    }
                    childAt2.layout(i19, i11, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + i11);
                }
            }
        }
        this.f7959N = i11;
        this.f7960O = i8 - i9;
        this.f7982an = i10;
        if (this.f7979ak) {
            z2 = false;
            m31079a(this.f7993d, false, 0, false);
        } else {
            z2 = false;
        }
        this.f7979ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f7955J = true;
        if (this.f7954I.isFinished() || !this.f7954I.computeScrollOffset()) {
            m31068a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f7954I.getCurrX();
        int currY = this.f7954I.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m31054c(currX)) {
                this.f7954I.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m35217h(this);
    }

    /* renamed from: c */
    protected boolean m31054c(int i) {
        if (this.f7991b.size() != 0) {
            C1095a m = m31038m();
            int clientWidth = getClientWidth();
            int i2 = this.f7957L;
            int i3 = clientWidth + i2;
            float f = clientWidth;
            int i4 = m.f8018b;
            float f2 = ((i / f) - m.f8021e) / (m.f8020d + (i2 / f));
            this.f7981am = false;
            m31085a(i4, f2, (int) (i3 * f2));
            if (this.f7981am) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f7979ak) {
            return false;
        } else {
            this.f7981am = false;
            m31085a(0, 0.0f, 0);
            if (this.f7981am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    @CallSuper
    /* renamed from: a */
    protected void m31085a(int i, float f, int i2) {
        if (this.f7982an > 0) {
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
                if (layoutParams.f8008a) {
                    int i6 = layoutParams.f8009b & 7;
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
        m31062b(i, f, i2);
        if (this.f7987as != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f8008a) {
                    this.f7987as.m31030a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f7981am = true;
    }

    /* renamed from: b */
    private void m31062b(int i, float f, int i2) {
        AbstractC1098d dVar = this.f7984ap;
        if (dVar != null) {
            dVar.mo31028a(i, f, i2);
        }
        List<AbstractC1098d> list = this.f7983ao;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC1098d dVar2 = this.f7983ao.get(i3);
                if (dVar2 != null) {
                    dVar2.mo31028a(i, f, i2);
                }
            }
        }
        AbstractC1098d dVar3 = this.f7985aq;
        if (dVar3 != null) {
            dVar3.mo31028a(i, f, i2);
        }
    }

    /* renamed from: e */
    private void m31047e(int i) {
        AbstractC1098d dVar = this.f7984ap;
        if (dVar != null) {
            dVar.mo31029a(i);
        }
        List<AbstractC1098d> list = this.f7983ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1098d dVar2 = this.f7983ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo31029a(i);
                }
            }
        }
        AbstractC1098d dVar3 = this.f7985aq;
        if (dVar3 != null) {
            dVar3.mo31029a(i);
        }
    }

    /* renamed from: f */
    private void m31045f(int i) {
        AbstractC1098d dVar = this.f7984ap;
        if (dVar != null) {
            dVar.mo31027b(i);
        }
        List<AbstractC1098d> list = this.f7983ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1098d dVar2 = this.f7983ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo31027b(i);
                }
            }
        }
        AbstractC1098d dVar3 = this.f7985aq;
        if (dVar3 != null) {
            dVar3.mo31027b(i);
        }
    }

    /* renamed from: a */
    private void m31068a(boolean z) {
        boolean z2 = this.f7970aB == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f7954I.isFinished()) {
                this.f7954I.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f7954I.getCurrX();
                int currY = this.f7954I.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m31054c(currX);
                    }
                }
            }
        }
        this.f7965T = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f7991b.size(); i++) {
            C1095a aVar = this.f7991b.get(i);
            if (aVar.f8019c) {
                aVar.f8019c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m35285a(this, this.f7969aA);
        } else {
            this.f7969aA.run();
        }
    }

    /* renamed from: a */
    protected boolean m31087a(float f, float f2) {
        return (f < ((float) this.f7996g) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f7996g)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m31057b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f7988at : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m31039l();
            return false;
        }
        if (action != 0) {
            if (this.f7967V) {
                return true;
            }
            if (this.f7968W) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f7999j = x;
            this.f7997h = x;
            float y = motionEvent.getY();
            this.f8000k = y;
            this.f7998i = y;
            this.f7973ac = motionEvent.getPointerId(0);
            this.f7968W = false;
            this.f7955J = true;
            this.f7954I.computeScrollOffset();
            if (this.f7970aB != 2 || Math.abs(this.f7954I.getFinalX() - this.f7954I.getCurrX()) <= this.f7976ag) {
                m31068a(false);
                this.f7967V = false;
            } else {
                this.f7954I.abortAnimation();
                this.f7965T = false;
                m31050d();
                this.f7967V = true;
                m31051c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f7973ac;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f7997h;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f8000k);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m31087a(this.f7997h, f) || !m31072a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f7972ab && abs * 0.5f > abs2) {
                        this.f7967V = true;
                        m31051c(true);
                        setScrollState(1);
                        this.f7997h = i2 > 0 ? this.f7999j + this.f7972ab : this.f7999j - this.f7972ab;
                        this.f7998i = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f7972ab) {
                        this.f7968W = true;
                    }
                    if (this.f7967V && m31064b(x2)) {
                        ViewCompat.m35217h(this);
                    }
                } else {
                    this.f7997h = x2;
                    this.f7998i = y2;
                    this.f7968W = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m31074a(motionEvent);
        }
        if (this.f7974ae == null) {
            this.f7974ae = VelocityTracker.obtain();
        }
        this.f7974ae.addMovement(motionEvent);
        return this.f7967V;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f7977ai) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f7992c) == null || aVar.mo4051b() == 0) {
            return false;
        }
        if (this.f7974ae == null) {
            this.f7974ae = VelocityTracker.obtain();
        }
        this.f7974ae.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f7954I.abortAnimation();
                this.f7965T = false;
                m31050d();
                float x = motionEvent.getX();
                this.f7999j = x;
                this.f7997h = x;
                float y = motionEvent.getY();
                this.f8000k = y;
                this.f7998i = y;
                this.f7973ac = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.f7967V) {
                    VelocityTracker velocityTracker = this.f7974ae;
                    velocityTracker.computeCurrentVelocity(1000, this.f7975af);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.f7973ac);
                    this.f7965T = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C1095a m = m31038m();
                    float f = clientWidth;
                    m31077a(m31084a(m.f8018b, ((scrollX / f) - m.f8021e) / (m.f8020d + (this.f7957L / f)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f7973ac)) - this.f7999j)), true, true, xVelocity);
                    z = m31039l();
                    break;
                }
                break;
            case 2:
                if (!this.f7967V) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f7973ac);
                    if (findPointerIndex == -1) {
                        z = m31039l();
                        break;
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f7997h);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f7998i);
                        if (abs > this.f7972ab && abs > abs2) {
                            this.f7967V = true;
                            m31051c(true);
                            float f2 = this.f7999j;
                            this.f7997h = x2 - f2 > 0.0f ? f2 + this.f7972ab : f2 - this.f7972ab;
                            this.f7998i = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f7967V) {
                    z = false | m31064b(motionEvent.getX(motionEvent.findPointerIndex(this.f7973ac)));
                    break;
                }
                break;
            case 3:
                if (this.f7967V) {
                    m31079a(this.f7993d, true, 0, false);
                    z = m31039l();
                    break;
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f7997h = motionEvent.getX(actionIndex);
                this.f7973ac = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m31074a(motionEvent);
                this.f7997h = motionEvent.getX(motionEvent.findPointerIndex(this.f7973ac));
                break;
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
        return true;
    }

    /* renamed from: l */
    private boolean m31039l() {
        this.f7973ac = -1;
        m31037n();
        this.f8003n.onRelease();
        this.f8004o.onRelease();
        return this.f8003n.isFinished() || this.f8004o.isFinished();
    }

    /* renamed from: c */
    private void m31051c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: b */
    protected boolean m31064b(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f7997h - f;
        this.f7997h = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f7994e * clientWidth;
        float f4 = this.f7995f * clientWidth;
        boolean z3 = false;
        C1095a aVar = this.f7991b.get(0);
        ArrayList<C1095a> arrayList = this.f7991b;
        C1095a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f8018b != 0) {
            f3 = aVar.f8021e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f8018b != this.f7992c.mo4051b() - 1) {
            f4 = aVar2.f8021e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f8003n.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f8004o.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f7997h += scrollX - i;
        scrollTo(i, getScrollY());
        m31054c(i);
        return z3;
    }

    /* renamed from: m */
    private C1095a m31038m() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f7957L / clientWidth : 0.0f;
        C1095a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f7991b.size()) {
            C1095a aVar2 = this.f7991b.get(i2);
            if (!z && aVar2.f8018b != (i = i3 + 1)) {
                aVar2 = this.f7949D;
                aVar2.f8021e = f2 + f3 + f;
                aVar2.f8018b = i;
                aVar2.f8020d = this.f7992c.m31092d(aVar2.f8018b);
                i2--;
            }
            f2 = aVar2.f8021e;
            float f4 = aVar2.f8020d + f2 + f;
            if (!z && scrollX < f2) {
                return aVar;
            }
            if (scrollX < f4 || i2 == this.f7991b.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f8018b;
            f3 = aVar2.f8020d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: a */
    protected int m31084a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f8002m || Math.abs(i2) <= this.f8001l) {
            i += (int) (f + (i >= this.f7993d ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f7991b.size() <= 0) {
            return i;
        }
        ArrayList<C1095a> arrayList = this.f7991b;
        return Math.max(this.f7991b.get(0).f8018b, Math.min(i, arrayList.get(arrayList.size() - 1).f8018b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f7992c) != null && aVar.mo4051b() > 1)) {
            if (!this.f8003n.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f7994e * width);
                this.f8003n.setSize(height, width);
                z = false | this.f8003n.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f8004o.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f7995f + 1.0f)) * width2);
                this.f8004o.setSize(height2, width2);
                z |= this.f8004o.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f8003n.finish();
            this.f8004o.finish();
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        float f;
        super.onDraw(canvas);
        if (this.f7957L > 0 && this.f7958M != null && this.f7991b.size() > 0 && this.f7992c != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f2 = this.f7957L / width2;
            int i = 0;
            C1095a aVar = this.f7991b.get(0);
            float f3 = aVar.f8021e;
            int size = this.f7991b.size();
            int i2 = this.f7991b.get(size - 1).f8018b;
            for (int i3 = aVar.f8018b; i3 < i2; i3++) {
                while (i3 > aVar.f8018b && i < size) {
                    i++;
                    aVar = this.f7991b.get(i);
                }
                if (i3 == aVar.f8018b) {
                    f = (aVar.f8021e + aVar.f8020d) * width2;
                    f3 = aVar.f8021e + aVar.f8020d + f2;
                } else {
                    float d = this.f7992c.m31092d(i3);
                    f = (f3 + d) * width2;
                    f3 += d + f2;
                }
                if (this.f7957L + f > scrollX) {
                    f2 = f2;
                    this.f7958M.setBounds(Math.round(f), this.f7959N, Math.round(this.f7957L + f), this.f7960O);
                    this.f7958M.draw(canvas);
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
    public boolean m31048e() {
        if (this.f7967V) {
            return false;
        }
        this.f7977ai = true;
        setScrollState(1);
        this.f7997h = 0.0f;
        this.f7999j = 0.0f;
        VelocityTracker velocityTracker = this.f7974ae;
        if (velocityTracker == null) {
            this.f7974ae = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f7974ae.addMovement(obtain);
        obtain.recycle();
        this.f7978aj = uptimeMillis;
        return true;
    }

    /* renamed from: f */
    public void m31046f() {
        if (this.f7977ai) {
            if (this.f7992c != null) {
                VelocityTracker velocityTracker = this.f7974ae;
                velocityTracker.computeCurrentVelocity(1000, this.f7975af);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f7973ac);
                this.f7965T = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C1095a m = m31038m();
                m31077a(m31084a(m.f8018b, ((scrollX / clientWidth) - m.f8021e) / m.f8020d, xVelocity, (int) (this.f7997h - this.f7999j)), true, true, xVelocity);
            }
            m31037n();
            this.f7977ai = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: c */
    public void m31055c(float f) {
        ArrayList<C1095a> arrayList;
        if (!this.f7977ai) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f7992c != null) {
            this.f7997h += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.f7994e * clientWidth;
            float f3 = this.f7995f * clientWidth;
            C1095a aVar = this.f7991b.get(0);
            C1095a aVar2 = this.f7991b.get(arrayList.size() - 1);
            if (aVar.f8018b != 0) {
                f2 = aVar.f8021e * clientWidth;
            }
            if (aVar2.f8018b != this.f7992c.mo4051b() - 1) {
                f3 = aVar2.f8021e * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.f7997h += scrollX - i;
            scrollTo(i, getScrollY());
            m31054c(i);
            MotionEvent obtain = MotionEvent.obtain(this.f7978aj, SystemClock.uptimeMillis(), 2, this.f7997h, 0.0f, 0);
            this.f7974ae.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public boolean m31044g() {
        return this.f7977ai;
    }

    /* renamed from: a */
    private void m31074a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7973ac) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f7997h = motionEvent.getX(i);
            this.f7973ac = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f7974ae;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: n */
    private void m31037n() {
        this.f7967V = false;
        this.f7968W = false;
        VelocityTracker velocityTracker = this.f7974ae;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7974ae = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f7964S != z) {
            this.f7964S = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f7992c == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f7994e)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f7995f));
    }

    /* renamed from: a */
    protected boolean m31072a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m31072a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m31075a(keyEvent);
    }

    /* renamed from: a */
    public boolean m31075a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasModifiers(2)) {
                            return m31043h();
                        }
                        return m31049d(17);
                    case 22:
                        if (keyEvent.hasModifiers(2)) {
                            return m31042i();
                        }
                        return m31049d(66);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m31049d(2);
            } else {
                if (keyEvent.hasModifiers(1)) {
                    return m31049d(1);
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m31049d(int i) {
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
                    Log.e(f7940s, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 17 || i == 1) {
                z2 = m31043h();
            } else if (i == 66 || i == 2) {
                z2 = m31042i();
            }
        } else if (i == 17) {
            int i2 = m31076a(this.f7950E, findNextFocus).left;
            int i3 = m31076a(this.f7950E, view).left;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m31043h();
            }
        } else if (i == 66) {
            int i4 = m31076a(this.f7950E, findNextFocus).left;
            int i5 = m31076a(this.f7950E, view).left;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m31042i();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m31076a(Rect rect, View view) {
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
    boolean m31043h() {
        int i = this.f7993d;
        if (i <= 0) {
            return false;
        }
        m31080a(i - 1, true);
        return true;
    }

    /* renamed from: i */
    boolean m31042i() {
        PagerAdapter aVar = this.f7992c;
        if (aVar == null || this.f7993d >= aVar.mo4051b() - 1) {
            return false;
        }
        m31080a(this.f7993d + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1095a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m31073a(childAt)) != null && a.f8018b == this.f7993d) {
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
        C1095a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m31073a(childAt)) != null && a.f8018b == this.f7993d) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1095a a;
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
            if (childAt.getVisibility() == 0 && (a = m31073a(childAt)) != null && a.f8018b == this.f7993d && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1095a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m31073a(childAt)) != null && a.f8018b == this.f7993d && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
    public class C1096b extends AccessibilityDelegateCompat {
        C1096b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m31032a());
            if (accessibilityEvent.getEventType() == 4096 && XViewPager.this.f7992c != null) {
                accessibilityEvent.setItemCount(XViewPager.this.f7992c.mo4051b());
                accessibilityEvent.setFromIndex(XViewPager.this.f7993d);
                accessibilityEvent.setToIndex(XViewPager.this.f7993d);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m35065b((CharSequence) ViewPager.class.getName());
            dVar.m35001l(m31032a());
            if (XViewPager.this.canScrollHorizontally(1)) {
                dVar.m35051d(4096);
            }
            if (XViewPager.this.canScrollHorizontally(-1)) {
                dVar.m35051d(8192);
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
                xViewPager.setCurrentItem(xViewPager.f7993d - 1);
                return true;
            } else if (!XViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                XViewPager xViewPager2 = XViewPager.this;
                xViewPager2.setCurrentItem(xViewPager2.f7993d + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m31032a() {
            return XViewPager.this.f7992c != null && XViewPager.this.f7992c.mo4051b() > 1;
        }
    }

    /* renamed from: androidx.viewpager.widget.view.XViewPager$f */
    /* loaded from: classes.dex */
    private class C1100f extends DataSetObserver {
        C1100f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            XViewPager.this.m31056c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            XViewPager.this.m31056c();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f8008a;

        /* renamed from: b */
        public int f8009b;

        /* renamed from: c */
        float f8010c = 0.0f;

        /* renamed from: d */
        boolean f8011d;

        /* renamed from: e */
        int f8012e;

        /* renamed from: f */
        int f8013f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XViewPager.f7930a);
            this.f8009b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.view.XViewPager$h */
    /* loaded from: classes.dex */
    public static class C1102h implements Comparator<View> {
        C1102h() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f8008a != layoutParams2.f8008a) {
                return layoutParams.f8008a ? 1 : -1;
            }
            return layoutParams.f8012e - layoutParams2.f8012e;
        }
    }
}
