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
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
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
public class ViewPager extends ViewGroup {

    /* renamed from: W */
    private static final int f7824W = -1;

    /* renamed from: af */
    private static final int f7826af = 2;

    /* renamed from: au */
    private static final int f7827au = 0;

    /* renamed from: av */
    private static final int f7828av = 1;

    /* renamed from: aw */
    private static final int f7829aw = 2;

    /* renamed from: d */
    public static final int f7831d = 0;

    /* renamed from: e */
    public static final int f7832e = 1;

    /* renamed from: f */
    public static final int f7833f = 2;

    /* renamed from: g */
    private static final String f7834g = "ViewPager";

    /* renamed from: h */
    private static final boolean f7835h = false;

    /* renamed from: i */
    private static final boolean f7836i = false;

    /* renamed from: j */
    private static final int f7837j = 1;

    /* renamed from: k */
    private static final int f7838k = 600;

    /* renamed from: l */
    private static final int f7839l = 25;

    /* renamed from: m */
    private static final int f7840m = 16;

    /* renamed from: n */
    private static final int f7841n = 400;

    /* renamed from: A */
    private int f7844A;

    /* renamed from: B */
    private Drawable f7845B;

    /* renamed from: C */
    private int f7846C;

    /* renamed from: D */
    private int f7847D;

    /* renamed from: G */
    private int f7850G;

    /* renamed from: H */
    private int f7851H;

    /* renamed from: I */
    private boolean f7852I;

    /* renamed from: J */
    private boolean f7853J;

    /* renamed from: K */
    private boolean f7854K;

    /* renamed from: M */
    private boolean f7856M;

    /* renamed from: N */
    private boolean f7857N;

    /* renamed from: O */
    private int f7858O;

    /* renamed from: P */
    private int f7859P;

    /* renamed from: Q */
    private int f7860Q;

    /* renamed from: R */
    private float f7861R;

    /* renamed from: S */
    private float f7862S;

    /* renamed from: T */
    private float f7863T;

    /* renamed from: U */
    private float f7864U;

    /* renamed from: aa */
    private VelocityTracker f7868aa;

    /* renamed from: ab */
    private int f7869ab;

    /* renamed from: ac */
    private int f7870ac;

    /* renamed from: ad */
    private int f7871ad;

    /* renamed from: ae */
    private int f7872ae;

    /* renamed from: ag */
    private boolean f7873ag;

    /* renamed from: ah */
    private long f7874ah;

    /* renamed from: ai */
    private EdgeEffect f7875ai;

    /* renamed from: aj */
    private EdgeEffect f7876aj;

    /* renamed from: am */
    private boolean f7879am;

    /* renamed from: an */
    private int f7880an;

    /* renamed from: ao */
    private List<AbstractC1085d> f7881ao;

    /* renamed from: ap */
    private AbstractC1085d f7882ap;

    /* renamed from: aq */
    private AbstractC1085d f7883aq;

    /* renamed from: ar */
    private List<AbstractC1084c> f7884ar;

    /* renamed from: as */
    private AbstractC1086e f7885as;

    /* renamed from: at */
    private int f7886at;

    /* renamed from: ax */
    private int f7887ax;

    /* renamed from: ay */
    private ArrayList<View> f7888ay;

    /* renamed from: b */
    PagerAdapter f7889b;

    /* renamed from: c */
    int f7890c;

    /* renamed from: o */
    private int f7891o;

    /* renamed from: x */
    private Scroller f7898x;

    /* renamed from: y */
    private boolean f7899y;

    /* renamed from: z */
    private C1087f f7900z;

    /* renamed from: a */
    static final int[] f7825a = {16842931};

    /* renamed from: p */
    private static final Comparator<C1082a> f7842p = new Comparator<C1082a>() { // from class: androidx.viewpager.widget.ViewPager.1
        /* renamed from: a */
        public int compare(C1082a aVar, C1082a aVar2) {
            return aVar.f7914b - aVar2.f7914b;
        }
    };

    /* renamed from: q */
    private static final Interpolator f7843q = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: az */
    private static final C1089h f7830az = new C1089h();

    /* renamed from: r */
    private final ArrayList<C1082a> f7892r = new ArrayList<>();

    /* renamed from: s */
    private final C1082a f7893s = new C1082a();

    /* renamed from: t */
    private final Rect f7894t = new Rect();

    /* renamed from: u */
    private int f7895u = -1;

    /* renamed from: v */
    private Parcelable f7896v = null;

    /* renamed from: w */
    private ClassLoader f7897w = null;

    /* renamed from: E */
    private float f7848E = -3.4028235E38f;

    /* renamed from: F */
    private float f7849F = Float.MAX_VALUE;

    /* renamed from: L */
    private int f7855L = 1;

    /* renamed from: V */
    private int f7865V = -1;

    /* renamed from: ak */
    private boolean f7877ak = true;

    /* renamed from: al */
    private boolean f7878al = false;

    /* renamed from: aA */
    private final Runnable f7866aA = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m31125d();
        }
    };

    /* renamed from: aB */
    private int f7867aB = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    /* loaded from: classes.dex */
    public interface AbstractC1084c {
        /* renamed from: a */
        void mo14485a(@NonNull ViewPager viewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public interface AbstractC1085d {
        /* renamed from: a */
        void mo4096a(int i);

        /* renamed from: a */
        void mo4095a(int i, float f, @AbstractC0059Px int i2);

        /* renamed from: b */
        void mo4082b(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public interface AbstractC1086e {
        /* renamed from: a */
        void mo4045a(@NonNull View view, float f);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C1088g implements AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    public static class C1082a {

        /* renamed from: a */
        Object f7913a;

        /* renamed from: b */
        int f7914b;

        /* renamed from: c */
        boolean f7915c;

        /* renamed from: d */
        float f7916d;

        /* renamed from: e */
        float f7917e;

        C1082a() {
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        m31162a();
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m31162a();
    }

    /* renamed from: a */
    void m31162a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f7898x = new Scroller(context, f7843q);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f7860Q = viewConfiguration.getScaledPagingTouchSlop();
        this.f7869ab = (int) (400.0f * f);
        this.f7870ac = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7875ai = new EdgeEffect(context);
        this.f7876aj = new EdgeEffect(context);
        this.f7871ad = (int) (25.0f * f);
        this.f7872ae = (int) (2.0f * f);
        this.f7858O = (int) (f * 16.0f);
        ViewCompat.m35291a(this, new C1083b());
        if (ViewCompat.m35213i(this) == 0) {
            ViewCompat.m35228e((View) this, 1);
        }
        ViewCompat.m35289a(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.ViewPager.4

            /* renamed from: b */
            private final Rect f7903b = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                WindowInsetsCompat a = ViewCompat.m35290a(view, amVar);
                if (a.m34780g()) {
                    return a;
                }
                Rect rect = this.f7903b;
                rect.left = a.m34790a();
                rect.top = a.m34785b();
                rect.right = a.m34784c();
                rect.bottom = a.m34783d();
                int childCount = ViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat b = ViewCompat.m35244b(ViewPager.this.getChildAt(i), a);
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
        removeCallbacks(this.f7866aA);
        Scroller scroller = this.f7898x;
        if (scroller != null && !scroller.isFinished()) {
            this.f7898x.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    void setScrollState(int i) {
        if (this.f7867aB != i) {
            this.f7867aB = i;
            if (this.f7885as != null) {
                m31132b(i != 0);
            }
            m31120f(i);
        }
    }

    public void setAdapter(@Nullable PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f7889b;
        if (aVar2 != null) {
            aVar2.m31093c((DataSetObserver) null);
            this.f7889b.mo31099a((ViewGroup) this);
            for (int i = 0; i < this.f7892r.size(); i++) {
                C1082a aVar3 = this.f7892r.get(i);
                this.f7889b.mo4052a((ViewGroup) this, aVar3.f7914b, aVar3.f7913a);
            }
            this.f7889b.mo31095b((ViewGroup) this);
            this.f7892r.clear();
            m31116j();
            this.f7890c = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar4 = this.f7889b;
        this.f7889b = aVar;
        this.f7891o = 0;
        if (this.f7889b != null) {
            if (this.f7900z == null) {
                this.f7900z = new C1087f();
            }
            this.f7889b.m31093c(this.f7900z);
            this.f7854K = false;
            boolean z = this.f7877ak;
            this.f7877ak = true;
            this.f7891o = this.f7889b.mo4051b();
            if (this.f7895u >= 0) {
                this.f7889b.mo31103a(this.f7896v, this.f7897w);
                m31152a(this.f7895u, false, true);
                this.f7895u = -1;
                this.f7896v = null;
                this.f7897w = null;
            } else if (!z) {
                m31125d();
            } else {
                requestLayout();
            }
        }
        List<AbstractC1084c> list = this.f7884ar;
        if (!(list == null || list.isEmpty())) {
            int size = this.f7884ar.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f7884ar.get(i2).mo14485a(this, aVar4, aVar);
            }
        }
    }

    /* renamed from: j */
    private void m31116j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f7904a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f7889b;
    }

    /* renamed from: a */
    public void m31145a(@NonNull AbstractC1084c cVar) {
        if (this.f7884ar == null) {
            this.f7884ar = new ArrayList();
        }
        this.f7884ar.add(cVar);
    }

    /* renamed from: b */
    public void m31134b(@NonNull AbstractC1084c cVar) {
        List<AbstractC1084c> list = this.f7884ar;
        if (list != null) {
            list.remove(cVar);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.f7854K = false;
        m31152a(i, !this.f7877ak, false);
    }

    /* renamed from: a */
    public void mo6326a(int i, boolean z) {
        this.f7854K = false;
        m31152a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f7890c;
    }

    /* renamed from: a */
    void m31152a(int i, boolean z, boolean z2) {
        m31151a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m31151a(int i, boolean z, boolean z2, int i2) {
        PagerAdapter aVar = this.f7889b;
        if (aVar == null || aVar.mo4051b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f7890c != i || this.f7892r.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f7889b.mo4051b()) {
                i = this.f7889b.mo4051b() - 1;
            }
            int i3 = this.f7855L;
            int i4 = this.f7890c;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f7892r.size(); i5++) {
                    this.f7892r.get(i5).f7915c = true;
                }
            }
            if (this.f7890c == i) {
                z3 = false;
            }
            if (this.f7877ak) {
                this.f7890c = i;
                if (z3) {
                    m31122e(i);
                }
                requestLayout();
                return;
            }
            m31159a(i);
            m31153a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m31153a(int i, boolean z, int i2, boolean z2) {
        C1082a b = m31138b(i);
        int clientWidth = b != null ? (int) (getClientWidth() * Math.max(this.f7848E, Math.min(b.f7917e, this.f7849F))) : 0;
        if (z) {
            m31155a(clientWidth, 0, i2);
            if (z2) {
                m31122e(i);
                return;
            }
            return;
        }
        if (z2) {
            m31122e(i);
        }
        m31143a(false);
        scrollTo(clientWidth, 0);
        m31124d(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC1085d dVar) {
        this.f7882ap = dVar;
    }

    /* renamed from: a */
    public void m31144a(@NonNull AbstractC1085d dVar) {
        if (this.f7881ao == null) {
            this.f7881ao = new ArrayList();
        }
        this.f7881ao.add(dVar);
    }

    /* renamed from: b */
    public void m31133b(@NonNull AbstractC1085d dVar) {
        List<AbstractC1085d> list = this.f7881ao;
        if (list != null) {
            list.remove(dVar);
        }
    }

    /* renamed from: b */
    public void m31140b() {
        List<AbstractC1085d> list = this.f7881ao;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: a */
    public void m31142a(boolean z, @Nullable AbstractC1086e eVar) {
        m31141a(z, eVar, 2);
    }

    /* renamed from: a */
    public void m31141a(boolean z, @Nullable AbstractC1086e eVar, int i) {
        int i2 = 1;
        boolean z2 = eVar != null;
        boolean z3 = z2 != (this.f7885as != null);
        this.f7885as = eVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i2 = 2;
            }
            this.f7887ax = i2;
            this.f7886at = i;
        } else {
            this.f7887ax = 0;
        }
        if (z3) {
            m31125d();
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f7887ax == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f7888ay.get(i2).getLayoutParams()).f7909f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public AbstractC1085d m31127c(AbstractC1085d dVar) {
        AbstractC1085d dVar2 = this.f7883aq;
        this.f7883aq = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f7855L;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f7834g, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f7855L) {
            this.f7855L = i;
            m31125d();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f7844A;
        this.f7844A = i;
        int width = getWidth();
        m31154a(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f7844A;
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f7845B = drawable;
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
        return super.verifyDrawable(drawable) || drawable == this.f7845B;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f7845B;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m31161a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    void m31156a(int i, int i2) {
        m31155a(i, i2, 0);
    }

    /* renamed from: a */
    void m31155a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f7898x;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f7899y ? this.f7898x.getCurrX() : this.f7898x.getStartX();
            this.f7898x.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int scrollY = getScrollY();
        int i6 = i - i4;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            m31143a(false);
            m31125d();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i8;
        float a = f2 + (m31161a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f * this.f7889b.m31092d(this.f7890c)) + this.f7844A)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f7899y = false;
        this.f7898x.startScroll(i4, scrollY, i6, i7, min);
        ViewCompat.m35217h(this);
    }

    /* renamed from: b */
    C1082a m31136b(int i, int i2) {
        C1082a aVar = new C1082a();
        aVar.f7914b = i;
        aVar.f7913a = this.f7889b.mo4053a((ViewGroup) this, i);
        aVar.f7916d = this.f7889b.m31092d(i);
        if (i2 < 0 || i2 >= this.f7892r.size()) {
            this.f7892r.add(aVar);
        } else {
            this.f7892r.add(i2, aVar);
        }
        return aVar;
    }

    /* renamed from: c */
    void m31131c() {
        int b = this.f7889b.mo4051b();
        this.f7891o = b;
        boolean z = this.f7892r.size() < (this.f7855L * 2) + 1 && this.f7892r.size() < b;
        int i = this.f7890c;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f7892r.size()) {
            C1082a aVar = this.f7892r.get(i2);
            int a = this.f7889b.mo23847a(aVar.f7913a);
            if (a != -1) {
                if (a == -2) {
                    this.f7892r.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f7889b.mo31099a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f7889b.mo4052a((ViewGroup) this, aVar.f7914b, aVar.f7913a);
                    if (this.f7890c == aVar.f7914b) {
                        i = Math.max(0, Math.min(this.f7890c, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (aVar.f7914b != a) {
                    if (aVar.f7914b == this.f7890c) {
                        i = a;
                    }
                    aVar.f7914b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f7889b.mo31095b((ViewGroup) this);
        }
        Collections.sort(this.f7892r, f7842p);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f7904a) {
                    layoutParams.f7906c = 0.0f;
                }
            }
            m31152a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: d */
    void m31125d() {
        m31159a(this.f7890c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        if (r8.f7914b == r17.f7890c) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        r8 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m31159a(int r18) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m31159a(int):void");
    }

    /* renamed from: k */
    private void m31115k() {
        if (this.f7887ax != 0) {
            ArrayList<View> arrayList = this.f7888ay;
            if (arrayList == null) {
                this.f7888ay = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f7888ay.add(getChildAt(i));
            }
            Collections.sort(this.f7888ay, f7830az);
        }
    }

    /* renamed from: a */
    private void m31146a(C1082a aVar, int i, C1082a aVar2) {
        C1082a aVar3;
        C1082a aVar4;
        int b = this.f7889b.mo4051b();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f7844A / clientWidth : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f7914b;
            if (i2 < aVar.f7914b) {
                float f2 = aVar2.f7917e + aVar2.f7916d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f7914b && i4 < this.f7892r.size()) {
                    C1082a aVar5 = this.f7892r.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f7914b || i4 >= this.f7892r.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f7892r.get(i4);
                    }
                    while (i3 < aVar4.f7914b) {
                        f2 += this.f7889b.m31092d(i3) + f;
                        i3++;
                    }
                    aVar4.f7917e = f2;
                    f2 += aVar4.f7916d + f;
                    i3++;
                }
            } else if (i2 > aVar.f7914b) {
                int size = this.f7892r.size() - 1;
                float f3 = aVar2.f7917e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f7914b || size < 0) {
                        break;
                    }
                    C1082a aVar6 = this.f7892r.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f7914b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f7892r.get(size);
                    }
                    while (i2 > aVar3.f7914b) {
                        f3 -= this.f7889b.m31092d(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f7916d + f;
                    aVar3.f7917e = f3;
                }
            }
        }
        int size2 = this.f7892r.size();
        float f4 = aVar.f7917e;
        int i5 = aVar.f7914b - 1;
        this.f7848E = aVar.f7914b == 0 ? aVar.f7917e : -3.4028235E38f;
        int i6 = b - 1;
        this.f7849F = aVar.f7914b == i6 ? (aVar.f7917e + aVar.f7916d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C1082a aVar7 = this.f7892r.get(i7);
            while (i5 > aVar7.f7914b) {
                i5--;
                f4 -= this.f7889b.m31092d(i5) + f;
            }
            f4 -= aVar7.f7916d + f;
            aVar7.f7917e = f4;
            if (aVar7.f7914b == 0) {
                this.f7848E = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f7917e + aVar.f7916d + f;
        int i8 = aVar.f7914b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C1082a aVar8 = this.f7892r.get(i9);
            while (i8 < aVar8.f7914b) {
                i8++;
                f5 += this.f7889b.m31092d(i8) + f;
            }
            if (aVar8.f7914b == i6) {
                this.f7849F = (aVar8.f7916d + f5) - 1.0f;
            }
            aVar8.f7917e = f5;
            f5 += aVar8.f7916d + f;
            i9++;
            i8++;
        }
        this.f7878al = false;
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
        int f7910a;

        /* renamed from: b */
        Parcelable f7911b;

        /* renamed from: c */
        ClassLoader f7912c;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f7910a);
            parcel.writeParcelable(this.f7911b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f7910a + C1493g.f10008d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f7910a = parcel.readInt();
            this.f7911b = parcel.readParcelable(classLoader);
            this.f7912c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f7910a = this.f7890c;
        PagerAdapter aVar = this.f7889b;
        if (aVar != null) {
            savedState.f7911b = aVar.mo31105a();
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
        PagerAdapter aVar = this.f7889b;
        if (aVar != null) {
            aVar.mo31103a(savedState.f7911b, savedState.f7912c);
            m31152a(savedState.f7910a, false, true);
            return;
        }
        this.f7895u = savedState.f7910a;
        this.f7896v = savedState.f7911b;
        this.f7897w = savedState.f7912c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f7904a |= m31128c(view);
        if (!this.f7852I) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f7904a) {
            layoutParams2.f7907d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    private static boolean m31128c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f7852I) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C1082a m31147a(View view) {
        for (int i = 0; i < this.f7892r.size(); i++) {
            C1082a aVar = this.f7892r.get(i);
            if (this.f7889b.mo4054a(view, aVar.f7913a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C1082a m31135b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m31147a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C1082a m31138b(int i) {
        for (int i2 = 0; i2 < this.f7892r.size(); i2++) {
            C1082a aVar = this.f7892r.get(i2);
            if (aVar.f7914b == i) {
                return aVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7877ak = true;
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
        this.f7859P = Math.min(measuredWidth / 10, this.f7858O);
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
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f7904a)) {
                int i7 = layoutParams2.f7905b & 7;
                int i8 = layoutParams2.f7905b & 112;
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
        this.f7850G = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f7851H = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f7852I = true;
        m31125d();
        this.f7852I = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f7904a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f7906c), 1073741824), this.f7851H);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f7844A;
            m31154a(i, i3, i5, i5);
        }
    }

    /* renamed from: a */
    private void m31154a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f7892r.isEmpty()) {
            C1082a b = m31138b(this.f7890c);
            int min = (int) ((b != null ? Math.min(b.f7917e, this.f7849F) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m31143a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f7898x.isFinished()) {
            this.f7898x.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C1082a a;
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
                if (layoutParams.f7904a) {
                    int i14 = layoutParams.f7905b & 7;
                    int i15 = layoutParams.f7905b & 112;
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
                if (!layoutParams2.f7904a && (a = m31147a(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (a.f7917e * f)) + i12;
                    if (layoutParams2.f7907d) {
                        layoutParams2.f7907d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f7906c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - i11) - i9, 1073741824));
                    }
                    childAt2.layout(i19, i11, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + i11);
                }
            }
        }
        this.f7846C = i11;
        this.f7847D = i8 - i9;
        this.f7880an = i10;
        if (this.f7877ak) {
            z2 = false;
            m31153a(this.f7890c, false, 0, false);
        } else {
            z2 = false;
        }
        this.f7877ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f7899y = true;
        if (this.f7898x.isFinished() || !this.f7898x.computeScrollOffset()) {
            m31143a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f7898x.getCurrX();
        int currY = this.f7898x.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m31124d(currX)) {
                this.f7898x.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m35217h(this);
    }

    /* renamed from: d */
    private boolean m31124d(int i) {
        if (this.f7892r.size() != 0) {
            C1082a m = m31113m();
            int clientWidth = getClientWidth();
            int i2 = this.f7844A;
            int i3 = clientWidth + i2;
            float f = clientWidth;
            int i4 = m.f7914b;
            float f2 = ((i / f) - m.f7917e) / (m.f7916d + (i2 / f));
            this.f7879am = false;
            m31158a(i4, f2, (int) (i3 * f2));
            if (this.f7879am) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f7877ak) {
            return false;
        } else {
            this.f7879am = false;
            m31158a(0, 0.0f, 0);
            if (this.f7879am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    @CallSuper
    /* renamed from: a */
    protected void m31158a(int i, float f, int i2) {
        if (this.f7880an > 0) {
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
                if (layoutParams.f7904a) {
                    int i6 = layoutParams.f7905b & 7;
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
        m31137b(i, f, i2);
        if (this.f7885as != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f7904a) {
                    this.f7885as.mo4045a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f7879am = true;
    }

    /* renamed from: b */
    private void m31137b(int i, float f, int i2) {
        AbstractC1085d dVar = this.f7882ap;
        if (dVar != null) {
            dVar.mo4095a(i, f, i2);
        }
        List<AbstractC1085d> list = this.f7881ao;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC1085d dVar2 = this.f7881ao.get(i3);
                if (dVar2 != null) {
                    dVar2.mo4095a(i, f, i2);
                }
            }
        }
        AbstractC1085d dVar3 = this.f7883aq;
        if (dVar3 != null) {
            dVar3.mo4095a(i, f, i2);
        }
    }

    /* renamed from: e */
    private void m31122e(int i) {
        AbstractC1085d dVar = this.f7882ap;
        if (dVar != null) {
            dVar.mo4096a(i);
        }
        List<AbstractC1085d> list = this.f7881ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1085d dVar2 = this.f7881ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo4096a(i);
                }
            }
        }
        AbstractC1085d dVar3 = this.f7883aq;
        if (dVar3 != null) {
            dVar3.mo4096a(i);
        }
    }

    /* renamed from: f */
    private void m31120f(int i) {
        AbstractC1085d dVar = this.f7882ap;
        if (dVar != null) {
            dVar.mo4082b(i);
        }
        List<AbstractC1085d> list = this.f7881ao;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC1085d dVar2 = this.f7881ao.get(i2);
                if (dVar2 != null) {
                    dVar2.mo4082b(i);
                }
            }
        }
        AbstractC1085d dVar3 = this.f7883aq;
        if (dVar3 != null) {
            dVar3.mo4082b(i);
        }
    }

    /* renamed from: a */
    private void m31143a(boolean z) {
        boolean z2 = this.f7867aB == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f7898x.isFinished()) {
                this.f7898x.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f7898x.getCurrX();
                int currY = this.f7898x.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m31124d(currX);
                    }
                }
            }
        }
        this.f7854K = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f7892r.size(); i++) {
            C1082a aVar = this.f7892r.get(i);
            if (aVar.f7915c) {
                aVar.f7915c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m35285a(this, this.f7866aA);
        } else {
            this.f7866aA.run();
        }
    }

    /* renamed from: a */
    private boolean m31160a(float f, float f2) {
        return (f < ((float) this.f7859P) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f7859P)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m31132b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f7886at : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m31114l();
            return false;
        }
        if (action != 0) {
            if (this.f7856M) {
                return true;
            }
            if (this.f7857N) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f7863T = x;
            this.f7861R = x;
            float y = motionEvent.getY();
            this.f7864U = y;
            this.f7862S = y;
            this.f7865V = motionEvent.getPointerId(0);
            this.f7857N = false;
            this.f7899y = true;
            this.f7898x.computeScrollOffset();
            if (this.f7867aB != 2 || Math.abs(this.f7898x.getFinalX() - this.f7898x.getCurrX()) <= this.f7872ae) {
                m31143a(false);
                this.f7856M = false;
            } else {
                this.f7898x.abortAnimation();
                this.f7854K = false;
                m31125d();
                this.f7856M = true;
                m31126c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f7865V;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f7861R;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f7864U);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m31160a(this.f7861R, f) || !mo6325a(this, false, (int) f, (int) x2, (int) y2)) {
                    if (abs > this.f7860Q && abs * 0.5f > abs2) {
                        this.f7856M = true;
                        m31126c(true);
                        setScrollState(1);
                        this.f7861R = i2 > 0 ? this.f7863T + this.f7860Q : this.f7863T - this.f7860Q;
                        this.f7862S = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f7860Q) {
                        this.f7857N = true;
                    }
                    if (this.f7856M && m31130c(x2)) {
                        ViewCompat.m35217h(this);
                    }
                } else {
                    this.f7861R = x2;
                    this.f7862S = y2;
                    this.f7857N = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m31148a(motionEvent);
        }
        if (this.f7868aa == null) {
            this.f7868aa = VelocityTracker.obtain();
        }
        this.f7868aa.addMovement(motionEvent);
        return this.f7856M;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f7873ag) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f7889b) == null || aVar.mo4051b() == 0) {
            return false;
        }
        if (this.f7868aa == null) {
            this.f7868aa = VelocityTracker.obtain();
        }
        this.f7868aa.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f7898x.abortAnimation();
                this.f7854K = false;
                m31125d();
                float x = motionEvent.getX();
                this.f7863T = x;
                this.f7861R = x;
                float y = motionEvent.getY();
                this.f7864U = y;
                this.f7862S = y;
                this.f7865V = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.f7856M) {
                    VelocityTracker velocityTracker = this.f7868aa;
                    velocityTracker.computeCurrentVelocity(1000, this.f7870ac);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.f7865V);
                    this.f7854K = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C1082a m = m31113m();
                    float f = clientWidth;
                    m31151a(m31157a(m.f7914b, ((scrollX / f) - m.f7917e) / (m.f7916d + (this.f7844A / f)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f7865V)) - this.f7863T)), true, true, xVelocity);
                    z = m31114l();
                    break;
                }
                break;
            case 2:
                if (!this.f7856M) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f7865V);
                    if (findPointerIndex == -1) {
                        z = m31114l();
                        break;
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.f7861R);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.f7862S);
                        if (abs > this.f7860Q && abs > abs2) {
                            this.f7856M = true;
                            m31126c(true);
                            float f2 = this.f7863T;
                            this.f7861R = x2 - f2 > 0.0f ? f2 + this.f7860Q : f2 - this.f7860Q;
                            this.f7862S = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f7856M) {
                    z = false | m31130c(motionEvent.getX(motionEvent.findPointerIndex(this.f7865V)));
                    break;
                }
                break;
            case 3:
                if (this.f7856M) {
                    m31153a(this.f7890c, true, 0, false);
                    z = m31114l();
                    break;
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.f7861R = motionEvent.getX(actionIndex);
                this.f7865V = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                m31148a(motionEvent);
                this.f7861R = motionEvent.getX(motionEvent.findPointerIndex(this.f7865V));
                break;
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
        return true;
    }

    /* renamed from: l */
    private boolean m31114l() {
        this.f7865V = -1;
        m31112n();
        this.f7875ai.onRelease();
        this.f7876aj.onRelease();
        return this.f7875ai.isFinished() || this.f7876aj.isFinished();
    }

    /* renamed from: c */
    private void m31126c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: c */
    private boolean m31130c(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f7861R - f;
        this.f7861R = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f7848E * clientWidth;
        float f4 = this.f7849F * clientWidth;
        boolean z3 = false;
        C1082a aVar = this.f7892r.get(0);
        ArrayList<C1082a> arrayList = this.f7892r;
        C1082a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f7914b != 0) {
            f3 = aVar.f7917e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f7914b != this.f7889b.mo4051b() - 1) {
            f4 = aVar2.f7917e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f7875ai.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f7876aj.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f7861R += scrollX - i;
        scrollTo(i, getScrollY());
        m31124d(i);
        return z3;
    }

    /* renamed from: m */
    private C1082a m31113m() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f7844A / clientWidth : 0.0f;
        C1082a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f7892r.size()) {
            C1082a aVar2 = this.f7892r.get(i2);
            if (!z && aVar2.f7914b != (i = i3 + 1)) {
                aVar2 = this.f7893s;
                aVar2.f7917e = f2 + f3 + f;
                aVar2.f7914b = i;
                aVar2.f7916d = this.f7889b.m31092d(aVar2.f7914b);
                i2--;
            }
            f2 = aVar2.f7917e;
            float f4 = aVar2.f7916d + f2 + f;
            if (!z && scrollX < f2) {
                return aVar;
            }
            if (scrollX < f4 || i2 == this.f7892r.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f7914b;
            f3 = aVar2.f7916d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: a */
    private int m31157a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f7871ad || Math.abs(i2) <= this.f7869ab) {
            i += (int) (f + (i >= this.f7890c ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f7892r.size() <= 0) {
            return i;
        }
        ArrayList<C1082a> arrayList = this.f7892r;
        return Math.max(this.f7892r.get(0).f7914b, Math.min(i, arrayList.get(arrayList.size() - 1).f7914b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f7889b) != null && aVar.mo4051b() > 1)) {
            if (!this.f7875ai.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f7848E * width);
                this.f7875ai.setSize(height, width);
                z = false | this.f7875ai.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f7876aj.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f7849F + 1.0f)) * width2);
                this.f7876aj.setSize(height2, width2);
                z |= this.f7876aj.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f7875ai.finish();
            this.f7876aj.finish();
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
        if (this.f7844A > 0 && this.f7845B != null && this.f7892r.size() > 0 && this.f7889b != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f2 = this.f7844A / width2;
            int i = 0;
            C1082a aVar = this.f7892r.get(0);
            float f3 = aVar.f7917e;
            int size = this.f7892r.size();
            int i2 = this.f7892r.get(size - 1).f7914b;
            for (int i3 = aVar.f7914b; i3 < i2; i3++) {
                while (i3 > aVar.f7914b && i < size) {
                    i++;
                    aVar = this.f7892r.get(i);
                }
                if (i3 == aVar.f7914b) {
                    f = (aVar.f7917e + aVar.f7916d) * width2;
                    f3 = aVar.f7917e + aVar.f7916d + f2;
                } else {
                    float d = this.f7889b.m31092d(i3);
                    f = (f3 + d) * width2;
                    f3 += d + f2;
                }
                if (this.f7844A + f > scrollX) {
                    f2 = f2;
                    this.f7845B.setBounds(Math.round(f), this.f7846C, Math.round(this.f7844A + f), this.f7847D);
                    this.f7845B.draw(canvas);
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
    public boolean m31123e() {
        if (this.f7856M) {
            return false;
        }
        this.f7873ag = true;
        setScrollState(1);
        this.f7861R = 0.0f;
        this.f7863T = 0.0f;
        VelocityTracker velocityTracker = this.f7868aa;
        if (velocityTracker == null) {
            this.f7868aa = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f7868aa.addMovement(obtain);
        obtain.recycle();
        this.f7874ah = uptimeMillis;
        return true;
    }

    /* renamed from: f */
    public void m31121f() {
        if (this.f7873ag) {
            if (this.f7889b != null) {
                VelocityTracker velocityTracker = this.f7868aa;
                velocityTracker.computeCurrentVelocity(1000, this.f7870ac);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f7865V);
                this.f7854K = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C1082a m = m31113m();
                m31151a(m31157a(m.f7914b, ((scrollX / clientWidth) - m.f7917e) / m.f7916d, xVelocity, (int) (this.f7861R - this.f7863T)), true, true, xVelocity);
            }
            m31112n();
            this.f7873ag = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: b */
    public void m31139b(float f) {
        ArrayList<C1082a> arrayList;
        if (!this.f7873ag) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.f7889b != null) {
            this.f7861R += f;
            float scrollX = getScrollX() - f;
            float clientWidth = getClientWidth();
            float f2 = this.f7848E * clientWidth;
            float f3 = this.f7849F * clientWidth;
            C1082a aVar = this.f7892r.get(0);
            C1082a aVar2 = this.f7892r.get(arrayList.size() - 1);
            if (aVar.f7914b != 0) {
                f2 = aVar.f7917e * clientWidth;
            }
            if (aVar2.f7914b != this.f7889b.mo4051b() - 1) {
                f3 = aVar2.f7917e * clientWidth;
            }
            if (scrollX < f2) {
                scrollX = f2;
            } else if (scrollX > f3) {
                scrollX = f3;
            }
            int i = (int) scrollX;
            this.f7861R += scrollX - i;
            scrollTo(i, getScrollY());
            m31124d(i);
            MotionEvent obtain = MotionEvent.obtain(this.f7874ah, SystemClock.uptimeMillis(), 2, this.f7861R, 0.0f, 0);
            this.f7868aa.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* renamed from: g */
    public boolean m31119g() {
        return this.f7873ag;
    }

    /* renamed from: a */
    private void m31148a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7865V) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f7861R = motionEvent.getX(i);
            this.f7865V = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f7868aa;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: n */
    private void m31112n() {
        this.f7856M = false;
        this.f7857N = false;
        VelocityTracker velocityTracker = this.f7868aa;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7868aa = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f7853J != z) {
            this.f7853J = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f7889b == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f7848E)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f7849F));
    }

    /* renamed from: a */
    protected boolean mo6325a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && mo6325a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m31149a(keyEvent);
    }

    /* renamed from: a */
    public boolean m31149a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        if (keyEvent.hasModifiers(2)) {
                            return m31118h();
                        }
                        return m31129c(17);
                    case 22:
                        if (keyEvent.hasModifiers(2)) {
                            return m31117i();
                        }
                        return m31129c(66);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return m31129c(2);
            } else {
                if (keyEvent.hasModifiers(1)) {
                    return m31129c(1);
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m31129c(int i) {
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
                    Log.e(f7834g, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 17 || i == 1) {
                z2 = m31118h();
            } else if (i == 66 || i == 2) {
                z2 = m31117i();
            }
        } else if (i == 17) {
            int i2 = m31150a(this.f7894t, findNextFocus).left;
            int i3 = m31150a(this.f7894t, view).left;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m31118h();
            }
        } else if (i == 66) {
            int i4 = m31150a(this.f7894t, findNextFocus).left;
            int i5 = m31150a(this.f7894t, view).left;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m31117i();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m31150a(Rect rect, View view) {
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
    boolean m31118h() {
        int i = this.f7890c;
        if (i <= 0) {
            return false;
        }
        mo6326a(i - 1, true);
        return true;
    }

    /* renamed from: i */
    boolean m31117i() {
        PagerAdapter aVar = this.f7889b;
        if (aVar == null || this.f7890c >= aVar.mo4051b() - 1) {
            return false;
        }
        mo6326a(this.f7890c + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C1082a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m31147a(childAt)) != null && a.f7914b == this.f7890c) {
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
        C1082a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m31147a(childAt)) != null && a.f7914b == this.f7890c) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C1082a a;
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
            if (childAt.getVisibility() == 0 && (a = m31147a(childAt)) != null && a.f7914b == this.f7890c && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1082a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m31147a(childAt)) != null && a.f7914b == this.f7890c && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
    public class C1083b extends AccessibilityDelegateCompat {
        C1083b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m31107a());
            if (accessibilityEvent.getEventType() == 4096 && ViewPager.this.f7889b != null) {
                accessibilityEvent.setItemCount(ViewPager.this.f7889b.mo4051b());
                accessibilityEvent.setFromIndex(ViewPager.this.f7890c);
                accessibilityEvent.setToIndex(ViewPager.this.f7890c);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m35065b((CharSequence) ViewPager.class.getName());
            dVar.m35001l(m31107a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                dVar.m35051d(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                dVar.m35051d(8192);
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
                viewPager.setCurrentItem(viewPager.f7890c - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.f7890c + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m31107a() {
            return ViewPager.this.f7889b != null && ViewPager.this.f7889b.mo4051b() > 1;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    private class C1087f extends DataSetObserver {
        C1087f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m31131c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m31131c();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f7904a;

        /* renamed from: b */
        public int f7905b;

        /* renamed from: c */
        float f7906c = 0.0f;

        /* renamed from: d */
        boolean f7907d;

        /* renamed from: e */
        int f7908e;

        /* renamed from: f */
        int f7909f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f7825a);
            this.f7905b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public static class C1089h implements Comparator<View> {
        C1089h() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f7904a != layoutParams2.f7904a) {
                return layoutParams.f7904a ? 1 : -1;
            }
            return layoutParams.f7908e - layoutParams2.f7908e;
        }
    }
}
