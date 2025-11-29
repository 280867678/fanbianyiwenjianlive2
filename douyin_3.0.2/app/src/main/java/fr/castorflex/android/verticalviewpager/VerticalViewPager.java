package fr.castorflex.android.verticalviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import android.widget.Scroller;
import androidx.core.p030os.ParcelableCompat;
import androidx.core.p030os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.KeyEventCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.view.p031a.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1493g;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class VerticalViewPager extends ViewGroup {

    /* renamed from: W */
    private static final int f31677W = -1;

    /* renamed from: a */
    public static final int f31678a = 0;

    /* renamed from: af */
    private static final int f31679af = 2;

    /* renamed from: at */
    private static final int f31680at = 0;

    /* renamed from: au */
    private static final int f31681au = 1;

    /* renamed from: av */
    private static final int f31682av = 2;

    /* renamed from: b */
    public static final int f31684b = 1;

    /* renamed from: c */
    public static final int f31685c = 2;

    /* renamed from: d */
    private static final String f31686d = "ViewPager";

    /* renamed from: e */
    private static final boolean f31687e = false;

    /* renamed from: f */
    private static final boolean f31688f = false;

    /* renamed from: g */
    private static final int f31689g = 1;

    /* renamed from: h */
    private static final int f31690h = 600;

    /* renamed from: i */
    private static final int f31691i = 25;

    /* renamed from: j */
    private static final int f31692j = 16;

    /* renamed from: k */
    private static final int f31693k = 400;

    /* renamed from: A */
    private Drawable f31697A;

    /* renamed from: B */
    private int f31698B;

    /* renamed from: C */
    private int f31699C;

    /* renamed from: F */
    private int f31702F;

    /* renamed from: G */
    private int f31703G;

    /* renamed from: H */
    private boolean f31704H;

    /* renamed from: I */
    private boolean f31705I;

    /* renamed from: J */
    private boolean f31706J;

    /* renamed from: L */
    private boolean f31708L;

    /* renamed from: M */
    private boolean f31709M;

    /* renamed from: N */
    private boolean f31710N;

    /* renamed from: O */
    private int f31711O;

    /* renamed from: P */
    private int f31712P;

    /* renamed from: Q */
    private int f31713Q;

    /* renamed from: R */
    private float f31714R;

    /* renamed from: S */
    private float f31715S;

    /* renamed from: T */
    private float f31716T;

    /* renamed from: U */
    private float f31717U;

    /* renamed from: aa */
    private VelocityTracker f31720aa;

    /* renamed from: ab */
    private int f31721ab;

    /* renamed from: ac */
    private int f31722ac;

    /* renamed from: ad */
    private int f31723ad;

    /* renamed from: ae */
    private int f31724ae;

    /* renamed from: ag */
    private boolean f31725ag;

    /* renamed from: ah */
    private long f31726ah;

    /* renamed from: ai */
    private EdgeEffectCompat f31727ai;

    /* renamed from: aj */
    private EdgeEffectCompat f31728aj;

    /* renamed from: am */
    private boolean f31731am;

    /* renamed from: an */
    private int f31732an;

    /* renamed from: ao */
    private ViewPager.AbstractC1085d f31733ao;

    /* renamed from: ap */
    private ViewPager.AbstractC1085d f31734ap;

    /* renamed from: aq */
    private AbstractC5920d f31735aq;

    /* renamed from: ar */
    private ViewPager.AbstractC1086e f31736ar;

    /* renamed from: as */
    private Method f31737as;

    /* renamed from: aw */
    private int f31738aw;

    /* renamed from: ax */
    private ArrayList<View> f31739ax;

    /* renamed from: m */
    private int f31741m;

    /* renamed from: s */
    private PagerAdapter f31745s;

    /* renamed from: t */
    private int f31746t;

    /* renamed from: x */
    private Scroller f31750x;

    /* renamed from: y */
    private C5921e f31751y;

    /* renamed from: z */
    private int f31752z;

    /* renamed from: l */
    private static final int[] f31694l = {16842931};

    /* renamed from: n */
    private static final Comparator<C5918b> f31695n = new Comparator<C5918b>() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.1
        /* renamed from: a */
        public int compare(C5918b bVar, C5918b bVar2) {
            return bVar.f31764b - bVar2.f31764b;
        }
    };

    /* renamed from: o */
    private static final Interpolator f31696o = new Interpolator() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: ay */
    private static final C5922f f31683ay = new C5922f();

    /* renamed from: p */
    private final ArrayList<C5918b> f31742p = new ArrayList<>();

    /* renamed from: q */
    private final C5918b f31743q = new C5918b();

    /* renamed from: r */
    private final Rect f31744r = new Rect();

    /* renamed from: u */
    private int f31747u = -1;

    /* renamed from: v */
    private Parcelable f31748v = null;

    /* renamed from: w */
    private ClassLoader f31749w = null;

    /* renamed from: D */
    private float f31700D = -3.4028235E38f;

    /* renamed from: E */
    private float f31701E = Float.MAX_VALUE;

    /* renamed from: K */
    private int f31707K = 1;

    /* renamed from: V */
    private int f31718V = -1;

    /* renamed from: ak */
    private boolean f31729ak = true;

    /* renamed from: al */
    private boolean f31730al = false;

    /* renamed from: az */
    private final Runnable f31740az = new Runnable() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.setScrollState(0);
            VerticalViewPager.this.m3984c();
        }
    };

    /* renamed from: aA */
    private int f31719aA = 0;

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$a */
    /* loaded from: classes2.dex */
    interface AbstractC5917a {
    }

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$d */
    /* loaded from: classes2.dex */
    interface AbstractC5920d {
        /* renamed from: a */
        void m3962a(PagerAdapter aVar, PagerAdapter aVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$b */
    /* loaded from: classes2.dex */
    public static class C5918b {

        /* renamed from: a */
        Object f31763a;

        /* renamed from: b */
        int f31764b;

        /* renamed from: c */
        boolean f31765c;

        /* renamed from: d */
        float f31766d;

        /* renamed from: e */
        float f31767e;

        C5918b() {
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        m4015a();
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4015a();
    }

    /* renamed from: a */
    void m4015a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f31750x = new Scroller(context, f31696o);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f31713Q = ViewConfigurationCompat.m34861a(viewConfiguration);
        this.f31721ab = (int) (400.0f * f);
        this.f31722ac = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f31727ai = new EdgeEffectCompat(context);
        this.f31728aj = new EdgeEffectCompat(context);
        this.f31723ad = (int) (25.0f * f);
        this.f31724ae = (int) (2.0f * f);
        this.f31711O = (int) (f * 16.0f);
        ViewCompat.m35291a(this, new C5919c());
        if (ViewCompat.m35213i(this) == 0) {
            ViewCompat.m35228e((View) this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f31740az);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f31719aA != i) {
            this.f31719aA = i;
            if (this.f31736ar != null) {
                m3985b(i != 0);
            }
            ViewPager.AbstractC1085d dVar = this.f31733ao;
            if (dVar != null) {
                dVar.mo4082b(i);
            }
        }
    }

    public void setAdapter(PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f31745s;
        if (aVar2 != null) {
            aVar2.m31098b(this.f31751y);
            this.f31745s.mo31099a((ViewGroup) this);
            for (int i = 0; i < this.f31742p.size(); i++) {
                C5918b bVar = this.f31742p.get(i);
                this.f31745s.mo4052a((ViewGroup) this, bVar.f31764b, bVar.f31763a);
            }
            this.f31745s.mo31095b((ViewGroup) this);
            this.f31742p.clear();
            m3972j();
            this.f31746t = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar3 = this.f31745s;
        this.f31745s = aVar;
        this.f31741m = 0;
        if (this.f31745s != null) {
            if (this.f31751y == null) {
                this.f31751y = new C5921e();
            }
            this.f31745s.m31104a((DataSetObserver) this.f31751y);
            this.f31706J = false;
            boolean z = this.f31729ak;
            this.f31729ak = true;
            this.f31741m = this.f31745s.mo4051b();
            if (this.f31747u >= 0) {
                this.f31745s.mo31103a(this.f31748v, this.f31749w);
                m4004a(this.f31747u, false, true);
                this.f31747u = -1;
                this.f31748v = null;
                this.f31749w = null;
            } else if (!z) {
                m3984c();
            } else {
                requestLayout();
            }
        }
        AbstractC5920d dVar = this.f31735aq;
        if (!(dVar == null || aVar3 == aVar)) {
            dVar.m3962a(aVar3, aVar);
        }
    }

    /* renamed from: j */
    private void m3972j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f31754a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public PagerAdapter getAdapter() {
        return this.f31745s;
    }

    void setOnAdapterChangeListener(AbstractC5920d dVar) {
        this.f31735aq = dVar;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setCurrentItem(int i) {
        this.f31706J = false;
        m4004a(i, !this.f31729ak, false);
    }

    /* renamed from: a */
    public void m4006a(int i, boolean z) {
        this.f31706J = false;
        m4004a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f31746t;
    }

    /* renamed from: a */
    void m4004a(int i, boolean z, boolean z2) {
        m4003a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m4003a(int i, boolean z, boolean z2, int i2) {
        ViewPager.AbstractC1085d dVar;
        ViewPager.AbstractC1085d dVar2;
        PagerAdapter aVar = this.f31745s;
        if (aVar == null || aVar.mo4051b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f31746t != i || this.f31742p.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f31745s.mo4051b()) {
                i = this.f31745s.mo4051b() - 1;
            }
            int i3 = this.f31707K;
            int i4 = this.f31746t;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f31742p.size(); i5++) {
                    this.f31742p.get(i5).f31765c = true;
                }
            }
            if (this.f31746t == i) {
                z3 = false;
            }
            if (this.f31729ak) {
                this.f31746t = i;
                if (z3 && (dVar2 = this.f31733ao) != null) {
                    dVar2.mo4096a(i);
                }
                if (z3 && (dVar = this.f31734ap) != null) {
                    dVar.mo4096a(i);
                }
                requestLayout();
                return;
            }
            m4012a(i);
            m4005a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m4005a(int i, boolean z, int i2, boolean z2) {
        ViewPager.AbstractC1085d dVar;
        ViewPager.AbstractC1085d dVar2;
        ViewPager.AbstractC1085d dVar3;
        ViewPager.AbstractC1085d dVar4;
        C5918b b = m3989b(i);
        int clientHeight = b != null ? (int) (getClientHeight() * Math.max(this.f31700D, Math.min(b.f31767e, this.f31701E))) : 0;
        if (z) {
            m4008a(0, clientHeight, i2);
            if (z2 && (dVar4 = this.f31733ao) != null) {
                dVar4.mo4096a(i);
            }
            if (z2 && (dVar3 = this.f31734ap) != null) {
                dVar3.mo4096a(i);
                return;
            }
            return;
        }
        if (z2 && (dVar2 = this.f31733ao) != null) {
            dVar2.mo4096a(i);
        }
        if (z2 && (dVar = this.f31734ap) != null) {
            dVar.mo4096a(i);
        }
        m3993a(false);
        scrollTo(0, clientHeight);
        m3977e(clientHeight);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1085d dVar) {
        this.f31733ao = dVar;
    }

    /* renamed from: a */
    public void m3992a(boolean z, ViewPager.AbstractC1086e eVar) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i = 1;
            boolean z2 = eVar != null;
            boolean z3 = z2 != (this.f31736ar != null);
            this.f31736ar = eVar;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i = 2;
                }
                this.f31738aw = i;
            } else {
                this.f31738aw = 0;
            }
            if (z3) {
                m3984c();
            }
        }
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.f31737as == null) {
                try {
                    this.f31737as = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e(f31686d, "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.f31737as.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e(f31686d, "Error changing children drawing order", e2);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f31738aw == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f31739ax.get(i2).getLayoutParams()).f31759f;
    }

    /* renamed from: a */
    ViewPager.AbstractC1085d m3997a(ViewPager.AbstractC1085d dVar) {
        ViewPager.AbstractC1085d dVar2 = this.f31734ap;
        this.f31734ap = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f31707K;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f31686d, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f31707K) {
            this.f31707K = i;
            m3984c();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f31752z;
        this.f31752z = i;
        int height = getHeight();
        m4007a(height, height, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f31752z;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f31697A = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f31697A;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f31697A;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m4014a(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    void m4009a(int i, int i2) {
        m4008a(i, i2, 0);
    }

    /* renamed from: a */
    void m4008a(int i, int i2, int i3) {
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
            m3993a(false);
            m3984c();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i7 = clientHeight / 2;
        float f = clientHeight;
        float f2 = i7;
        float a = f2 + (m4014a(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i5) / ((f * this.f31745s.m31092d(this.f31746t)) + this.f31752z)) + 1.0f) * 100.0f);
        }
        this.f31750x.startScroll(scrollX, scrollY, i5, i6, Math.min(i4, 600));
        ViewCompat.m35217h(this);
    }

    /* renamed from: b */
    C5918b m3988b(int i, int i2) {
        C5918b bVar = new C5918b();
        bVar.f31764b = i;
        bVar.f31763a = this.f31745s.mo4053a((ViewGroup) this, i);
        bVar.f31766d = this.f31745s.m31092d(i);
        if (i2 < 0 || i2 >= this.f31742p.size()) {
            this.f31742p.add(bVar);
        } else {
            this.f31742p.add(i2, bVar);
        }
        return bVar;
    }

    /* renamed from: b */
    void m3991b() {
        int b = this.f31745s.mo4051b();
        this.f31741m = b;
        boolean z = this.f31742p.size() < (this.f31707K * 2) + 1 && this.f31742p.size() < b;
        int i = this.f31746t;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f31742p.size()) {
            C5918b bVar = this.f31742p.get(i2);
            int a = this.f31745s.mo23847a(bVar.f31763a);
            if (a != -1) {
                if (a == -2) {
                    this.f31742p.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f31745s.mo31099a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f31745s.mo4052a((ViewGroup) this, bVar.f31764b, bVar.f31763a);
                    if (this.f31746t == bVar.f31764b) {
                        i = Math.max(0, Math.min(this.f31746t, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (bVar.f31764b != a) {
                    if (bVar.f31764b == this.f31746t) {
                        i = a;
                    }
                    bVar.f31764b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f31745s.mo31095b((ViewGroup) this);
        }
        Collections.sort(this.f31742p, f31695n);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f31754a) {
                    layoutParams.f31756c = 0.0f;
                }
            }
            m4004a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: c */
    void m3984c() {
        m4012a(this.f31746t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        if (r9.f31764b == r17.f31746t) goto L_0x0075;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m4012a(int r18) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.m4012a(int):void");
    }

    /* renamed from: k */
    private void m3971k() {
        if (this.f31738aw != 0) {
            ArrayList<View> arrayList = this.f31739ax;
            if (arrayList == null) {
                this.f31739ax = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f31739ax.add(getChildAt(i));
            }
            Collections.sort(this.f31739ax, f31683ay);
        }
    }

    /* renamed from: a */
    private void m3996a(C5918b bVar, int i, C5918b bVar2) {
        C5918b bVar3;
        C5918b bVar4;
        int b = this.f31745s.mo4051b();
        int clientHeight = getClientHeight();
        float f = clientHeight > 0 ? this.f31752z / clientHeight : 0.0f;
        if (bVar2 != null) {
            int i2 = bVar2.f31764b;
            if (i2 < bVar.f31764b) {
                float f2 = bVar2.f31767e + bVar2.f31766d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= bVar.f31764b && i4 < this.f31742p.size()) {
                    C5918b bVar5 = this.f31742p.get(i4);
                    while (true) {
                        bVar4 = bVar5;
                        if (i3 <= bVar4.f31764b || i4 >= this.f31742p.size() - 1) {
                            break;
                        }
                        i4++;
                        bVar5 = this.f31742p.get(i4);
                    }
                    while (i3 < bVar4.f31764b) {
                        f2 += this.f31745s.m31092d(i3) + f;
                        i3++;
                    }
                    bVar4.f31767e = f2;
                    f2 += bVar4.f31766d + f;
                    i3++;
                }
            } else if (i2 > bVar.f31764b) {
                int size = this.f31742p.size() - 1;
                float f3 = bVar2.f31767e;
                while (true) {
                    i2--;
                    if (i2 < bVar.f31764b || size < 0) {
                        break;
                    }
                    C5918b bVar6 = this.f31742p.get(size);
                    while (true) {
                        bVar3 = bVar6;
                        if (i2 >= bVar3.f31764b || size <= 0) {
                            break;
                        }
                        size--;
                        bVar6 = this.f31742p.get(size);
                    }
                    while (i2 > bVar3.f31764b) {
                        f3 -= this.f31745s.m31092d(i2) + f;
                        i2--;
                    }
                    f3 -= bVar3.f31766d + f;
                    bVar3.f31767e = f3;
                }
            }
        }
        int size2 = this.f31742p.size();
        float f4 = bVar.f31767e;
        int i5 = bVar.f31764b - 1;
        this.f31700D = bVar.f31764b == 0 ? bVar.f31767e : -3.4028235E38f;
        int i6 = b - 1;
        this.f31701E = bVar.f31764b == i6 ? (bVar.f31767e + bVar.f31766d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C5918b bVar7 = this.f31742p.get(i7);
            while (i5 > bVar7.f31764b) {
                i5--;
                f4 -= this.f31745s.m31092d(i5) + f;
            }
            f4 -= bVar7.f31766d + f;
            bVar7.f31767e = f4;
            if (bVar7.f31764b == 0) {
                this.f31700D = f4;
            }
            i7--;
            i5--;
        }
        float f5 = bVar.f31767e + bVar.f31766d + f;
        int i8 = bVar.f31764b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C5918b bVar8 = this.f31742p.get(i9);
            while (i8 < bVar8.f31764b) {
                i8++;
                f5 += this.f31745s.m31092d(i8) + f;
            }
            if (bVar8.f31764b == i6) {
                this.f31701E = (bVar8.f31766d + f5) - 1.0f;
            }
            bVar8.f31767e = f5;
            f5 += bVar8.f31766d + f;
            i9++;
            i8++;
        }
        this.f31730al = false;
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.m35487a(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.SavedState.1
            /* renamed from: b */
            public SavedState mo3966a(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: b */
            public SavedState[] mo3967a(int i) {
                return new SavedState[i];
            }
        });

        /* renamed from: a */
        int f31760a;

        /* renamed from: b */
        Parcelable f31761b;

        /* renamed from: c */
        ClassLoader f31762c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f31760a);
            parcel.writeParcelable(this.f31761b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f31760a + C1493g.f10008d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f31760a = parcel.readInt();
            this.f31761b = parcel.readParcelable(classLoader);
            this.f31762c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f31760a = this.f31746t;
        PagerAdapter aVar = this.f31745s;
        if (aVar != null) {
            savedState.f31761b = aVar.mo31105a();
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
        PagerAdapter aVar = this.f31745s;
        if (aVar != null) {
            aVar.mo31103a(savedState.f31761b, savedState.f31762c);
            m4004a(savedState.f31760a, false, true);
            return;
        }
        this.f31747u = savedState.f31760a;
        this.f31748v = savedState.f31761b;
        this.f31749w = savedState.f31762c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f31754a |= view instanceof AbstractC5917a;
        if (!this.f31704H) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f31754a) {
            layoutParams2.f31757d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f31704H) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C5918b m3999a(View view) {
        for (int i = 0; i < this.f31742p.size(); i++) {
            C5918b bVar = this.f31742p.get(i);
            if (this.f31745s.mo4054a(view, bVar.f31763a)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C5918b m3987b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m3999a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C5918b m3989b(int i) {
        for (int i2 = 0; i2 < this.f31742p.size(); i2++) {
            C5918b bVar = this.f31742p.get(i2);
            if (bVar.f31764b == i) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f31729ak = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.f31712P = Math.min(measuredHeight / 10, this.f31711O);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z = true;
            int i6 = 1073741824;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f31754a)) {
                int i7 = layoutParams2.f31755b & 7;
                int i8 = layoutParams2.f31755b & 112;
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
                    i3 = measuredWidth;
                } else if (layoutParams2.width != -1) {
                    i3 = layoutParams2.width;
                    i9 = 1073741824;
                } else {
                    i3 = measuredWidth;
                    i9 = 1073741824;
                }
                if (layoutParams2.height != -2) {
                    i4 = layoutParams2.height != -1 ? layoutParams2.height : paddingTop;
                } else {
                    i4 = paddingTop;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, i9), View.MeasureSpec.makeMeasureSpec(i4, i6));
                if (z2) {
                    paddingTop -= childAt.getMeasuredHeight();
                } else if (z) {
                    measuredWidth -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        this.f31702F = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        this.f31703G = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.f31704H = true;
        m3984c();
        this.f31704H = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f31754a)) {
                childAt2.measure(this.f31702F, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * layoutParams.f31756c), 1073741824));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.f31752z;
            m4007a(i2, i4, i5, i5);
        }
    }

    /* renamed from: a */
    private void m4007a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f31742p.isEmpty()) {
            C5918b b = m3989b(this.f31746t);
            int min = (int) ((b != null ? Math.min(b.f31767e, this.f31701E) : 0.0f) * ((i - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                m3993a(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
        scrollTo(getScrollX(), scrollY);
        if (!this.f31750x.isFinished()) {
            this.f31750x.startScroll(0, scrollY, 0, (int) (m3989b(this.f31746t).f31767e * i), this.f31750x.getDuration() - this.f31750x.timePassed());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C5918b a;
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
                if (layoutParams.f31754a) {
                    int i13 = layoutParams.f31755b & 7;
                    int i14 = layoutParams.f31755b & 112;
                    if (i13 == 1) {
                        i5 = Math.max((i7 - childAt.getMeasuredWidth()) / 2, i11);
                    } else if (i13 == 3) {
                        i11 = childAt.getMeasuredWidth() + i11;
                        i5 = i11;
                    } else if (i13 != 5) {
                        i5 = i11;
                    } else {
                        i5 = (i7 - i9) - childAt.getMeasuredWidth();
                        i9 += childAt.getMeasuredWidth();
                    }
                    if (i14 == 16) {
                        i6 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else if (i14 == 48) {
                        paddingTop = childAt.getMeasuredHeight() + paddingTop;
                        i6 = paddingTop;
                    } else if (i14 != 80) {
                        i6 = paddingTop;
                    } else {
                        i6 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                        paddingBottom += childAt.getMeasuredHeight();
                    }
                    int i15 = i6 + scrollY;
                    childAt.layout(i5, i15, childAt.getMeasuredWidth() + i5, i15 + childAt.getMeasuredHeight());
                    i10++;
                }
            }
        }
        int i16 = (i8 - paddingTop) - paddingBottom;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt2 = getChildAt(i17);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f31754a && (a = m3999a(childAt2)) != null) {
                    float f = i16;
                    int i18 = ((int) (a.f31767e * f)) + paddingTop;
                    if (layoutParams2.f31757d) {
                        layoutParams2.f31757d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((i7 - i11) - i9, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f31756c), 1073741824));
                    }
                    childAt2.layout(i11, i18, childAt2.getMeasuredWidth() + i11, childAt2.getMeasuredHeight() + i18);
                }
            }
        }
        this.f31698B = i11;
        this.f31699C = i7 - i9;
        this.f31732an = i10;
        if (this.f31729ak) {
            z2 = false;
            m4005a(this.f31746t, false, 0, false);
        } else {
            z2 = false;
        }
        this.f31729ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f31750x.isFinished() || !this.f31750x.computeScrollOffset()) {
            m3993a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f31750x.getCurrX();
        int currY = this.f31750x.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m3977e(currY)) {
                this.f31750x.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.m35217h(this);
    }

    /* renamed from: e */
    private boolean m3977e(int i) {
        if (this.f31742p.size() == 0) {
            this.f31731am = false;
            m4011a(0, 0.0f, 0);
            if (this.f31731am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C5918b l = m3970l();
        int clientHeight = getClientHeight();
        int i2 = this.f31752z;
        int i3 = clientHeight + i2;
        float f = clientHeight;
        int i4 = l.f31764b;
        float f2 = ((i / f) - l.f31767e) / (l.f31766d + (i2 / f));
        this.f31731am = false;
        m4011a(i4, f2, (int) (i3 * f2));
        if (this.f31731am) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: a */
    protected void m4011a(int i, float f, int i2) {
        if (this.f31732an > 0) {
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
                if (layoutParams.f31754a) {
                    int i6 = layoutParams.f31755b & 112;
                    if (i6 == 16) {
                        i4 = Math.max((height - childAt.getMeasuredHeight()) / 2, i4);
                        i4 = i4;
                    } else if (i6 == 48) {
                        i4 = childAt.getHeight() + i4;
                    } else if (i6 != 80) {
                        i4 = i4;
                    } else {
                        i4 = (height - i3) - childAt.getMeasuredHeight();
                        i3 += childAt.getMeasuredHeight();
                        i4 = i4;
                    }
                    int top2 = (i4 + scrollY) - childAt.getTop();
                    if (top2 != 0) {
                        childAt.offsetTopAndBottom(top2);
                    }
                }
            }
        }
        ViewPager.AbstractC1085d dVar = this.f31733ao;
        if (dVar != null) {
            dVar.mo4095a(i, f, i2);
        }
        ViewPager.AbstractC1085d dVar2 = this.f31734ap;
        if (dVar2 != null) {
            dVar2.mo4095a(i, f, i2);
        }
        if (this.f31736ar != null) {
            int scrollY2 = getScrollY();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f31754a) {
                    this.f31736ar.mo4045a(childAt2, (childAt2.getTop() - scrollY2) / getClientHeight());
                }
            }
        }
        this.f31731am = true;
    }

    /* renamed from: a */
    private void m3993a(boolean z) {
        boolean z2 = this.f31719aA == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f31750x.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f31750x.getCurrX();
            int currY = this.f31750x.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.f31706J = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f31742p.size(); i++) {
            C5918b bVar = this.f31742p.get(i);
            if (bVar.f31765c) {
                bVar.f31765c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m35285a(this, this.f31740az);
        } else {
            this.f31740az.run();
        }
    }

    /* renamed from: a */
    private boolean m4013a(float f, float f2) {
        return (f < ((float) this.f31712P) && f2 > 0.0f) || (f > ((float) (getHeight() - this.f31712P)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m3985b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.m35307a(getChildAt(i), z ? 2 : 0, (Paint) null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.f31708L = false;
            this.f31709M = false;
            this.f31718V = -1;
            VelocityTracker velocityTracker = this.f31720aa;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f31720aa = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f31708L) {
                return true;
            }
            if (this.f31709M) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f31716T = x;
            this.f31714R = x;
            float y = motionEvent.getY();
            this.f31717U = y;
            this.f31715S = y;
            this.f31718V = MotionEventCompat.m34648b(motionEvent, 0);
            this.f31709M = false;
            this.f31750x.computeScrollOffset();
            if (this.f31719aA != 2 || Math.abs(this.f31750x.getFinalY() - this.f31750x.getCurrY()) <= this.f31724ae) {
                m3993a(false);
                this.f31708L = false;
            } else {
                this.f31750x.abortAnimation();
                this.f31706J = false;
                m3984c();
                this.f31708L = true;
                m3981c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f31718V;
            if (i != -1) {
                int a = MotionEventCompat.m34651a(motionEvent, i);
                float d = MotionEventCompat.m34644d(motionEvent, a);
                float f = d - this.f31715S;
                float abs = Math.abs(f);
                float c = MotionEventCompat.m34646c(motionEvent, a);
                float abs2 = Math.abs(c - this.f31716T);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m4013a(this.f31715S, f) || !m3998a(this, false, (int) f, (int) c, (int) d)) {
                    if (abs > this.f31713Q && abs * 0.5f > abs2) {
                        this.f31708L = true;
                        m3981c(true);
                        setScrollState(1);
                        this.f31715S = i2 > 0 ? this.f31717U + this.f31713Q : this.f31717U - this.f31713Q;
                        this.f31714R = c;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f31713Q) {
                        this.f31709M = true;
                    }
                    if (this.f31708L && m3983c(d)) {
                        ViewCompat.m35217h(this);
                    }
                } else {
                    this.f31714R = c;
                    this.f31715S = d;
                    this.f31709M = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m4000a(motionEvent);
        }
        if (this.f31720aa == null) {
            this.f31720aa = VelocityTracker.obtain();
        }
        this.f31720aa.addMovement(motionEvent);
        return this.f31708L;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f31725ag) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f31745s) == null || aVar.mo4051b() == 0) {
            return false;
        }
        if (this.f31720aa == null) {
            this.f31720aa = VelocityTracker.obtain();
        }
        this.f31720aa.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f31750x.abortAnimation();
                this.f31706J = false;
                m3984c();
                float x = motionEvent.getX();
                this.f31716T = x;
                this.f31714R = x;
                float y = motionEvent.getY();
                this.f31717U = y;
                this.f31715S = y;
                this.f31718V = MotionEventCompat.m34648b(motionEvent, 0);
                break;
            case 1:
                if (this.f31708L) {
                    VelocityTracker velocityTracker = this.f31720aa;
                    velocityTracker.computeCurrentVelocity(1000, this.f31722ac);
                    int b = (int) VelocityTrackerCompat.m34862b(velocityTracker, this.f31718V);
                    this.f31706J = true;
                    int clientHeight = getClientHeight();
                    int scrollY = getScrollY();
                    C5918b l = m3970l();
                    m4003a(m4010a(l.f31764b, ((scrollY / clientHeight) - l.f31767e) / l.f31766d, b, (int) (MotionEventCompat.m34644d(motionEvent, MotionEventCompat.m34651a(motionEvent, this.f31718V)) - this.f31717U)), true, true, b);
                    this.f31718V = -1;
                    m3969m();
                    z = this.f31727ai.m34476c() | this.f31728aj.m34476c();
                    break;
                }
                break;
            case 2:
                if (!this.f31708L) {
                    int a = MotionEventCompat.m34651a(motionEvent, this.f31718V);
                    float d = MotionEventCompat.m34644d(motionEvent, a);
                    float abs = Math.abs(d - this.f31715S);
                    float c = MotionEventCompat.m34646c(motionEvent, a);
                    float abs2 = Math.abs(c - this.f31714R);
                    if (abs > this.f31713Q && abs > abs2) {
                        this.f31708L = true;
                        m3981c(true);
                        float f = this.f31717U;
                        this.f31715S = d - f > 0.0f ? f + this.f31713Q : f - this.f31713Q;
                        this.f31714R = c;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.f31708L) {
                    z = false | m3983c(MotionEventCompat.m34644d(motionEvent, MotionEventCompat.m34651a(motionEvent, this.f31718V)));
                    break;
                }
                break;
            case 3:
                if (this.f31708L) {
                    m4005a(this.f31746t, true, 0, false);
                    this.f31718V = -1;
                    m3969m();
                    z = this.f31727ai.m34476c() | this.f31728aj.m34476c();
                    break;
                }
                break;
            case 5:
                int b2 = MotionEventCompat.m34649b(motionEvent);
                this.f31715S = MotionEventCompat.m34644d(motionEvent, b2);
                this.f31718V = MotionEventCompat.m34648b(motionEvent, b2);
                break;
            case 6:
                m4000a(motionEvent);
                this.f31715S = MotionEventCompat.m34644d(motionEvent, MotionEventCompat.m34651a(motionEvent, this.f31718V));
                break;
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
        return true;
    }

    /* renamed from: c */
    private void m3981c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: c */
    private boolean m3983c(float f) {
        boolean z;
        float f2 = this.f31715S - f;
        this.f31715S = f;
        float scrollY = getScrollY() + f2;
        float clientHeight = getClientHeight();
        float f3 = this.f31700D * clientHeight;
        float f4 = this.f31701E * clientHeight;
        boolean z2 = false;
        C5918b bVar = this.f31742p.get(0);
        ArrayList<C5918b> arrayList = this.f31742p;
        boolean z3 = true;
        C5918b bVar2 = arrayList.get(arrayList.size() - 1);
        if (bVar.f31764b != 0) {
            f3 = bVar.f31767e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (bVar2.f31764b != this.f31745s.mo4051b() - 1) {
            f4 = bVar2.f31767e * clientHeight;
            z3 = false;
        }
        if (scrollY < f3) {
            if (z) {
                z2 = this.f31727ai.m34483a(Math.abs(f3 - scrollY) / clientHeight);
            }
            scrollY = f3;
        } else if (scrollY > f4) {
            if (z3) {
                z2 = this.f31728aj.m34483a(Math.abs(scrollY - f4) / clientHeight);
            }
            scrollY = f4;
        }
        int i = (int) scrollY;
        this.f31714R += scrollY - i;
        scrollTo(getScrollX(), i);
        m3977e(i);
        return z2;
    }

    /* renamed from: l */
    private C5918b m3970l() {
        int i;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f = clientHeight > 0 ? this.f31752z / clientHeight : 0.0f;
        C5918b bVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f31742p.size()) {
            C5918b bVar2 = this.f31742p.get(i2);
            if (!z && bVar2.f31764b != (i = i3 + 1)) {
                bVar2 = this.f31743q;
                bVar2.f31767e = f2 + f3 + f;
                bVar2.f31764b = i;
                bVar2.f31766d = this.f31745s.m31092d(bVar2.f31764b);
                i2--;
            }
            f2 = bVar2.f31767e;
            float f4 = bVar2.f31766d + f2 + f;
            if (!z && scrollY < f2) {
                return bVar;
            }
            if (scrollY < f4 || i2 == this.f31742p.size() - 1) {
                return bVar2;
            }
            i3 = bVar2.f31764b;
            f3 = bVar2.f31766d;
            i2++;
            bVar = bVar2;
            z = false;
        }
        return bVar;
    }

    /* renamed from: a */
    private int m4010a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f31723ad || Math.abs(i2) <= this.f31721ab) {
            i = (int) (i + f + (i >= this.f31746t ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f31742p.size() <= 0) {
            return i;
        }
        ArrayList<C5918b> arrayList = this.f31742p;
        return Math.max(this.f31742p.get(0).f31764b, Math.min(i, arrayList.get(arrayList.size() - 1).f31764b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int a = ViewCompat.m35319a(this);
        boolean z = false;
        if (a == 0 || (a == 1 && (aVar = this.f31745s) != null && aVar.mo4051b() > 1)) {
            if (!this.f31727ai.m34484a()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.f31700D * height);
                this.f31727ai.m34480a(width, height);
                z = false | this.f31727ai.m34479a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f31728aj.m34484a()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.f31701E + 1.0f)) * height2);
                this.f31728aj.m34480a(width2, height2);
                z |= this.f31728aj.m34479a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f31727ai.m34477b();
            this.f31728aj.m34477b();
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height;
        float f;
        super.onDraw(canvas);
        if (this.f31752z > 0 && this.f31697A != null && this.f31742p.size() > 0 && this.f31745s != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f2 = this.f31752z / height2;
            int i = 0;
            C5918b bVar = this.f31742p.get(0);
            float f3 = bVar.f31767e;
            int size = this.f31742p.size();
            int i2 = this.f31742p.get(size - 1).f31764b;
            for (int i3 = bVar.f31764b; i3 < i2; i3++) {
                while (i3 > bVar.f31764b && i < size) {
                    i++;
                    bVar = this.f31742p.get(i);
                }
                if (i3 == bVar.f31764b) {
                    f = (bVar.f31767e + bVar.f31766d) * height2;
                    f3 = bVar.f31767e + bVar.f31766d + f2;
                } else {
                    float d = this.f31745s.m31092d(i3);
                    f = (f3 + d) * height2;
                    f3 += d + f2;
                }
                int i4 = this.f31752z;
                if (i4 + f > scrollY) {
                    f2 = f2;
                    this.f31697A.setBounds(this.f31698B, (int) f, this.f31699C, (int) (i4 + f + 0.5f));
                    this.f31697A.draw(canvas);
                } else {
                    f2 = f2;
                }
                if (f > scrollY + height) {
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public boolean m3980d() {
        if (this.f31708L) {
            return false;
        }
        this.f31725ag = true;
        setScrollState(1);
        this.f31715S = 0.0f;
        this.f31717U = 0.0f;
        VelocityTracker velocityTracker = this.f31720aa;
        if (velocityTracker == null) {
            this.f31720aa = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f31720aa.addMovement(obtain);
        obtain.recycle();
        this.f31726ah = uptimeMillis;
        return true;
    }

    /* renamed from: e */
    public void m3978e() {
        if (this.f31725ag) {
            VelocityTracker velocityTracker = this.f31720aa;
            velocityTracker.computeCurrentVelocity(1000, this.f31722ac);
            int b = (int) VelocityTrackerCompat.m34862b(velocityTracker, this.f31718V);
            this.f31706J = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            C5918b l = m3970l();
            m4003a(m4010a(l.f31764b, ((scrollY / clientHeight) - l.f31767e) / l.f31766d, b, (int) (this.f31715S - this.f31717U)), true, true, b);
            m3969m();
            this.f31725ag = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: b */
    public void m3990b(float f) {
        ArrayList<C5918b> arrayList;
        if (this.f31725ag) {
            this.f31715S += f;
            float scrollY = getScrollY() - f;
            float clientHeight = getClientHeight();
            float f2 = this.f31700D * clientHeight;
            float f3 = this.f31701E * clientHeight;
            C5918b bVar = this.f31742p.get(0);
            C5918b bVar2 = this.f31742p.get(arrayList.size() - 1);
            if (bVar.f31764b != 0) {
                f2 = bVar.f31767e * clientHeight;
            }
            if (bVar2.f31764b != this.f31745s.mo4051b() - 1) {
                f3 = bVar2.f31767e * clientHeight;
            }
            if (scrollY < f2) {
                scrollY = f2;
            } else if (scrollY > f3) {
                scrollY = f3;
            }
            int i = (int) scrollY;
            this.f31715S += scrollY - i;
            scrollTo(getScrollX(), i);
            m3977e(i);
            MotionEvent obtain = MotionEvent.obtain(this.f31726ah, SystemClock.uptimeMillis(), 2, 0.0f, this.f31715S, 0);
            this.f31720aa.addMovement(obtain);
            obtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: f */
    public boolean m3976f() {
        return this.f31725ag;
    }

    /* renamed from: a */
    private void m4000a(MotionEvent motionEvent) {
        int b = MotionEventCompat.m34649b(motionEvent);
        if (MotionEventCompat.m34648b(motionEvent, b) == this.f31718V) {
            int i = b == 0 ? 1 : 0;
            this.f31715S = MotionEventCompat.m34644d(motionEvent, i);
            this.f31718V = MotionEventCompat.m34648b(motionEvent, i);
            VelocityTracker velocityTracker = this.f31720aa;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: m */
    private void m3969m() {
        this.f31708L = false;
        this.f31709M = false;
        VelocityTracker velocityTracker = this.f31720aa;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f31720aa = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f31705I != z) {
            this.f31705I = z;
        }
    }

    /* renamed from: c */
    public boolean m3982c(int i) {
        if (this.f31745s == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i < 0 ? scrollY > ((int) (((float) clientHeight) * this.f31700D)) : i > 0 && scrollY < ((int) (((float) clientHeight) * this.f31701E));
    }

    /* renamed from: a */
    protected boolean m3998a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i3 + scrollY;
                if (i5 >= childAt.getTop() && i5 < childAt.getBottom() && (i4 = i2 + scrollX) >= childAt.getLeft() && i4 < childAt.getRight() && m3998a(childAt, true, i, i4 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.m35250b(view, -i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m4001a(keyEvent);
    }

    /* renamed from: a */
    public boolean m4001a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        return m3979d(17);
                    case 22:
                        return m3979d(66);
                }
            } else if (Build.VERSION.SDK_INT >= 11) {
                if (KeyEventCompat.hasNoModifiers(keyEvent)) {
                    return m3979d(2);
                }
                if (KeyEventCompat.hasModifiers(keyEvent, 1)) {
                    return m3979d(1);
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m3979d(int i) {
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
                    Log.e(f31686d, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 33 || i == 1) {
                z2 = m3975g();
            } else if (i == 130 || i == 2) {
                z2 = m3974h();
            }
        } else if (i == 33) {
            int i2 = m4002a(this.f31744r, findNextFocus).top;
            int i3 = m4002a(this.f31744r, view).top;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m3975g();
            }
        } else if (i == 130) {
            int i4 = m4002a(this.f31744r, findNextFocus).bottom;
            int i5 = m4002a(this.f31744r, view).bottom;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m3974h();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m4002a(Rect rect, View view) {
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

    /* renamed from: g */
    boolean m3975g() {
        int i = this.f31746t;
        if (i <= 0) {
            return false;
        }
        m4006a(i - 1, true);
        return true;
    }

    /* renamed from: h */
    boolean m3974h() {
        PagerAdapter aVar = this.f31745s;
        if (aVar == null || this.f31746t >= aVar.mo4051b() - 1) {
            return false;
        }
        m4006a(this.f31746t + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C5918b a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m3999a(childAt)) != null && a.f31764b == this.f31746t) {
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
        C5918b a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m3999a(childAt)) != null && a.f31764b == this.f31746t) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C5918b a;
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
            if (childAt.getVisibility() == 0 && (a = m3999a(childAt)) != null && a.f31764b == this.f31746t && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C5918b a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m3999a(childAt)) != null && a.f31764b == this.f31746t && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$c */
    /* loaded from: classes2.dex */
    public class C5919c extends AccessibilityDelegateCompat {
        C5919c() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            AccessibilityRecordCompat b = AccessibilityRecordCompat.m34939b();
            b.m34924e(m3963a());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.f31745s != null) {
                b.m34949a(VerticalViewPager.this.f31745s.mo4051b());
                b.m34932c(VerticalViewPager.this.f31746t);
                b.m34928d(VerticalViewPager.this.f31746t);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m35065b((CharSequence) ViewPager.class.getName());
            dVar.m35001l(m3963a());
            if (VerticalViewPager.this.m3982c(1)) {
                dVar.m35051d(4096);
            }
            if (VerticalViewPager.this.m3982c(-1)) {
                dVar.m35051d(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !VerticalViewPager.this.m3982c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.f31746t - 1);
                return true;
            } else if (!VerticalViewPager.this.m3982c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.f31746t + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m3963a() {
            return VerticalViewPager.this.f31745s != null && VerticalViewPager.this.f31745s.mo4051b() > 1;
        }
    }

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$e */
    /* loaded from: classes2.dex */
    private class C5921e extends DataSetObserver {
        private C5921e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalViewPager.this.m3991b();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalViewPager.this.m3991b();
        }
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f31754a;

        /* renamed from: b */
        public int f31755b;

        /* renamed from: c */
        float f31756c = 0.0f;

        /* renamed from: d */
        boolean f31757d;

        /* renamed from: e */
        int f31758e;

        /* renamed from: f */
        int f31759f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.f31694l);
            this.f31755b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$f */
    /* loaded from: classes2.dex */
    public static class C5922f implements Comparator<View> {
        C5922f() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f31754a != layoutParams2.f31754a) {
                return layoutParams.f31754a ? 1 : -1;
            }
            return layoutParams.f31758e - layoutParams2.f31758e;
        }
    }
}
