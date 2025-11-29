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
import androidx.core.p033os.ParcelableCompat;
import androidx.core.p033os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.KeyEventCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.view.p034a.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1705g;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class VerticalViewPager extends ViewGroup {

    /* renamed from: W */
    private static final int f35189W = -1;

    /* renamed from: a */
    public static final int f35190a = 0;

    /* renamed from: af */
    private static final int f35191af = 2;

    /* renamed from: at */
    private static final int f35192at = 0;

    /* renamed from: au */
    private static final int f35193au = 1;

    /* renamed from: av */
    private static final int f35194av = 2;

    /* renamed from: b */
    public static final int f35196b = 1;

    /* renamed from: c */
    public static final int f35197c = 2;

    /* renamed from: d */
    private static final String f35198d = "ViewPager";

    /* renamed from: e */
    private static final boolean f35199e = false;

    /* renamed from: f */
    private static final boolean f35200f = false;

    /* renamed from: g */
    private static final int f35201g = 1;

    /* renamed from: h */
    private static final int f35202h = 600;

    /* renamed from: i */
    private static final int f35203i = 25;

    /* renamed from: j */
    private static final int f35204j = 16;

    /* renamed from: k */
    private static final int f35205k = 400;

    /* renamed from: A */
    private Drawable f35209A;

    /* renamed from: B */
    private int f35210B;

    /* renamed from: C */
    private int f35211C;

    /* renamed from: F */
    private int f35214F;

    /* renamed from: G */
    private int f35215G;

    /* renamed from: H */
    private boolean f35216H;

    /* renamed from: I */
    private boolean f35217I;

    /* renamed from: J */
    private boolean f35218J;

    /* renamed from: L */
    private boolean f35220L;

    /* renamed from: M */
    private boolean f35221M;

    /* renamed from: N */
    private boolean f35222N;

    /* renamed from: O */
    private int f35223O;

    /* renamed from: P */
    private int f35224P;

    /* renamed from: Q */
    private int f35225Q;

    /* renamed from: R */
    private float f35226R;

    /* renamed from: S */
    private float f35227S;

    /* renamed from: T */
    private float f35228T;

    /* renamed from: U */
    private float f35229U;

    /* renamed from: aa */
    private VelocityTracker f35232aa;

    /* renamed from: ab */
    private int f35233ab;

    /* renamed from: ac */
    private int f35234ac;

    /* renamed from: ad */
    private int f35235ad;

    /* renamed from: ae */
    private int f35236ae;

    /* renamed from: ag */
    private boolean f35237ag;

    /* renamed from: ah */
    private long f35238ah;

    /* renamed from: ai */
    private EdgeEffectCompat f35239ai;

    /* renamed from: aj */
    private EdgeEffectCompat f35240aj;

    /* renamed from: am */
    private boolean f35243am;

    /* renamed from: an */
    private int f35244an;

    /* renamed from: ao */
    private ViewPager.AbstractC1246d f35245ao;

    /* renamed from: ap */
    private ViewPager.AbstractC1246d f35246ap;

    /* renamed from: aq */
    private AbstractC6985d f35247aq;

    /* renamed from: ar */
    private ViewPager.AbstractC1247e f35248ar;

    /* renamed from: as */
    private Method f35249as;

    /* renamed from: aw */
    private int f35250aw;

    /* renamed from: ax */
    private ArrayList<View> f35251ax;

    /* renamed from: m */
    private int f35253m;

    /* renamed from: s */
    private PagerAdapter f35257s;

    /* renamed from: t */
    private int f35258t;

    /* renamed from: x */
    private Scroller f35262x;

    /* renamed from: y */
    private C6986e f35263y;

    /* renamed from: z */
    private int f35264z;

    /* renamed from: l */
    private static final int[] f35206l = {16842931};

    /* renamed from: n */
    private static final Comparator<C6983b> f35207n = new Comparator<C6983b>() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.1
        /* renamed from: a */
        public int compare(C6983b bVar, C6983b bVar2) {
            return bVar.f35276b - bVar2.f35276b;
        }
    };

    /* renamed from: o */
    private static final Interpolator f35208o = new Interpolator() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: ay */
    private static final C6987f f35195ay = new C6987f();

    /* renamed from: p */
    private final ArrayList<C6983b> f35254p = new ArrayList<>();

    /* renamed from: q */
    private final C6983b f35255q = new C6983b();

    /* renamed from: r */
    private final Rect f35256r = new Rect();

    /* renamed from: u */
    private int f35259u = -1;

    /* renamed from: v */
    private Parcelable f35260v = null;

    /* renamed from: w */
    private ClassLoader f35261w = null;

    /* renamed from: D */
    private float f35212D = -3.4028235E38f;

    /* renamed from: E */
    private float f35213E = Float.MAX_VALUE;

    /* renamed from: K */
    private int f35219K = 1;

    /* renamed from: V */
    private int f35230V = -1;

    /* renamed from: ak */
    private boolean f35241ak = true;

    /* renamed from: al */
    private boolean f35242al = false;

    /* renamed from: az */
    private final Runnable f35252az = new Runnable() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.setScrollState(0);
            VerticalViewPager.this.m3988c();
        }
    };

    /* renamed from: aA */
    private int f35231aA = 0;

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$a */
    /* loaded from: classes2.dex */
    interface AbstractC6982a {
    }

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$d */
    /* loaded from: classes2.dex */
    interface AbstractC6985d {
        /* renamed from: a */
        void m3966a(PagerAdapter aVar, PagerAdapter aVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$b */
    /* loaded from: classes2.dex */
    public static class C6983b {

        /* renamed from: a */
        Object f35275a;

        /* renamed from: b */
        int f35276b;

        /* renamed from: c */
        boolean f35277c;

        /* renamed from: d */
        float f35278d;

        /* renamed from: e */
        float f35279e;

        C6983b() {
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        m4019a();
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4019a();
    }

    /* renamed from: a */
    void m4019a() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f35262x = new Scroller(context, f35208o);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f35225Q = ViewConfigurationCompat.m38613a(viewConfiguration);
        this.f35233ab = (int) (400.0f * f);
        this.f35234ac = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f35239ai = new EdgeEffectCompat(context);
        this.f35240aj = new EdgeEffectCompat(context);
        this.f35235ad = (int) (25.0f * f);
        this.f35236ae = (int) (2.0f * f);
        this.f35223O = (int) (f * 16.0f);
        ViewCompat.m39058a(this, new C6984c());
        if (ViewCompat.m38975i(this) == 0) {
            ViewCompat.m38990e((View) this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f35252az);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f35231aA != i) {
            this.f35231aA = i;
            if (this.f35248ar != null) {
                m3989b(i != 0);
            }
            ViewPager.AbstractC1246d dVar = this.f35245ao;
            if (dVar != null) {
                dVar.mo6017b(i);
            }
        }
    }

    public void setAdapter(PagerAdapter aVar) {
        PagerAdapter aVar2 = this.f35257s;
        if (aVar2 != null) {
            aVar2.m35083b(this.f35263y);
            this.f35257s.mo35084a((ViewGroup) this);
            for (int i = 0; i < this.f35254p.size(); i++) {
                C6983b bVar = this.f35254p.get(i);
                this.f35257s.mo6276a((ViewGroup) this, bVar.f35276b, bVar.f35275a);
            }
            this.f35257s.mo35080b((ViewGroup) this);
            this.f35254p.clear();
            m3976j();
            this.f35258t = 0;
            scrollTo(0, 0);
        }
        PagerAdapter aVar3 = this.f35257s;
        this.f35257s = aVar;
        this.f35253m = 0;
        if (this.f35257s != null) {
            if (this.f35263y == null) {
                this.f35263y = new C6986e();
            }
            this.f35257s.m35089a((DataSetObserver) this.f35263y);
            this.f35218J = false;
            boolean z = this.f35241ak;
            this.f35241ak = true;
            this.f35253m = this.f35257s.mo6275b();
            if (this.f35259u >= 0) {
                this.f35257s.mo35088a(this.f35260v, this.f35261w);
                m4008a(this.f35259u, false, true);
                this.f35259u = -1;
                this.f35260v = null;
                this.f35261w = null;
            } else if (!z) {
                m3988c();
            } else {
                requestLayout();
            }
        }
        AbstractC6985d dVar = this.f35247aq;
        if (!(dVar == null || aVar3 == aVar)) {
            dVar.m3966a(aVar3, aVar);
        }
    }

    /* renamed from: j */
    private void m3976j() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f35266a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public PagerAdapter getAdapter() {
        return this.f35257s;
    }

    void setOnAdapterChangeListener(AbstractC6985d dVar) {
        this.f35247aq = dVar;
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    public void setCurrentItem(int i) {
        this.f35218J = false;
        m4008a(i, !this.f35241ak, false);
    }

    /* renamed from: a */
    public void m4010a(int i, boolean z) {
        this.f35218J = false;
        m4008a(i, z, false);
    }

    public int getCurrentItem() {
        return this.f35258t;
    }

    /* renamed from: a */
    void m4008a(int i, boolean z, boolean z2) {
        m4007a(i, z, z2, 0);
    }

    /* renamed from: a */
    void m4007a(int i, boolean z, boolean z2, int i2) {
        ViewPager.AbstractC1246d dVar;
        ViewPager.AbstractC1246d dVar2;
        PagerAdapter aVar = this.f35257s;
        if (aVar == null || aVar.mo6275b() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f35258t != i || this.f35254p.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= this.f35257s.mo6275b()) {
                i = this.f35257s.mo6275b() - 1;
            }
            int i3 = this.f35219K;
            int i4 = this.f35258t;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f35254p.size(); i5++) {
                    this.f35254p.get(i5).f35277c = true;
                }
            }
            if (this.f35258t == i) {
                z3 = false;
            }
            if (this.f35241ak) {
                this.f35258t = i;
                if (z3 && (dVar2 = this.f35245ao) != null) {
                    dVar2.mo6019a(i);
                }
                if (z3 && (dVar = this.f35246ap) != null) {
                    dVar.mo6019a(i);
                }
                requestLayout();
                return;
            }
            m4016a(i);
            m4009a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m4009a(int i, boolean z, int i2, boolean z2) {
        ViewPager.AbstractC1246d dVar;
        ViewPager.AbstractC1246d dVar2;
        ViewPager.AbstractC1246d dVar3;
        ViewPager.AbstractC1246d dVar4;
        C6983b b = m3993b(i);
        int clientHeight = b != null ? (int) (getClientHeight() * Math.max(this.f35212D, Math.min(b.f35279e, this.f35213E))) : 0;
        if (z) {
            m4012a(0, clientHeight, i2);
            if (z2 && (dVar4 = this.f35245ao) != null) {
                dVar4.mo6019a(i);
            }
            if (z2 && (dVar3 = this.f35246ap) != null) {
                dVar3.mo6019a(i);
                return;
            }
            return;
        }
        if (z2 && (dVar2 = this.f35245ao) != null) {
            dVar2.mo6019a(i);
        }
        if (z2 && (dVar = this.f35246ap) != null) {
            dVar.mo6019a(i);
        }
        m3997a(false);
        scrollTo(0, clientHeight);
        m3981e(clientHeight);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1246d dVar) {
        this.f35245ao = dVar;
    }

    /* renamed from: a */
    public void m3996a(boolean z, ViewPager.AbstractC1247e eVar) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i = 1;
            boolean z2 = eVar != null;
            boolean z3 = z2 != (this.f35248ar != null);
            this.f35248ar = eVar;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i = 2;
                }
                this.f35250aw = i;
            } else {
                this.f35250aw = 0;
            }
            if (z3) {
                m3988c();
            }
        }
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.f35249as == null) {
                try {
                    this.f35249as = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e(f35198d, "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.f35249as.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e(f35198d, "Error changing children drawing order", e2);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f35250aw == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.f35251ax.get(i2).getLayoutParams()).f35271f;
    }

    /* renamed from: a */
    ViewPager.AbstractC1246d m4001a(ViewPager.AbstractC1246d dVar) {
        ViewPager.AbstractC1246d dVar2 = this.f35246ap;
        this.f35246ap = dVar;
        return dVar2;
    }

    public int getOffscreenPageLimit() {
        return this.f35219K;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w(f35198d, "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f35219K) {
            this.f35219K = i;
            m3988c();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f35264z;
        this.f35264z = i;
        int height = getHeight();
        m4011a(height, height, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f35264z;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f35209A = drawable;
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
        return super.verifyDrawable(drawable) || drawable == this.f35209A;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f35209A;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    float m4018a(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    void m4013a(int i, int i2) {
        m4012a(i, i2, 0);
    }

    /* renamed from: a */
    void m4012a(int i, int i2, int i3) {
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
            m3997a(false);
            m3988c();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i7 = clientHeight / 2;
        float f = clientHeight;
        float f2 = i7;
        float a = f2 + (m4018a(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i5) / ((f * this.f35257s.m35077d(this.f35258t)) + this.f35264z)) + 1.0f) * 100.0f);
        }
        this.f35262x.startScroll(scrollX, scrollY, i5, i6, Math.min(i4, 600));
        ViewCompat.m38979h(this);
    }

    /* renamed from: b */
    C6983b m3992b(int i, int i2) {
        C6983b bVar = new C6983b();
        bVar.f35276b = i;
        bVar.f35275a = this.f35257s.mo6277a((ViewGroup) this, i);
        bVar.f35278d = this.f35257s.m35077d(i);
        if (i2 < 0 || i2 >= this.f35254p.size()) {
            this.f35254p.add(bVar);
        } else {
            this.f35254p.add(i2, bVar);
        }
        return bVar;
    }

    /* renamed from: b */
    void m3995b() {
        int b = this.f35257s.mo6275b();
        this.f35253m = b;
        boolean z = this.f35254p.size() < (this.f35219K * 2) + 1 && this.f35254p.size() < b;
        int i = this.f35258t;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f35254p.size()) {
            C6983b bVar = this.f35254p.get(i2);
            int a = this.f35257s.mo26530a(bVar.f35275a);
            if (a != -1) {
                if (a == -2) {
                    this.f35254p.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f35257s.mo35084a((ViewGroup) this);
                        z2 = true;
                    }
                    this.f35257s.mo6276a((ViewGroup) this, bVar.f35276b, bVar.f35275a);
                    if (this.f35258t == bVar.f35276b) {
                        i = Math.max(0, Math.min(this.f35258t, b - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (bVar.f35276b != a) {
                    if (bVar.f35276b == this.f35258t) {
                        i = a;
                    }
                    bVar.f35276b = a;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f35257s.mo35080b((ViewGroup) this);
        }
        Collections.sort(this.f35254p, f35207n);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.f35266a) {
                    layoutParams.f35268c = 0.0f;
                }
            }
            m4008a(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: c */
    void m3988c() {
        m4016a(this.f35258t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        if (r9.f35276b == r17.f35258t) goto L_0x0075;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m4016a(int r18) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.m4016a(int):void");
    }

    /* renamed from: k */
    private void m3975k() {
        if (this.f35250aw != 0) {
            ArrayList<View> arrayList = this.f35251ax;
            if (arrayList == null) {
                this.f35251ax = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f35251ax.add(getChildAt(i));
            }
            Collections.sort(this.f35251ax, f35195ay);
        }
    }

    /* renamed from: a */
    private void m4000a(C6983b bVar, int i, C6983b bVar2) {
        C6983b bVar3;
        C6983b bVar4;
        int b = this.f35257s.mo6275b();
        int clientHeight = getClientHeight();
        float f = clientHeight > 0 ? this.f35264z / clientHeight : 0.0f;
        if (bVar2 != null) {
            int i2 = bVar2.f35276b;
            if (i2 < bVar.f35276b) {
                float f2 = bVar2.f35279e + bVar2.f35278d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= bVar.f35276b && i4 < this.f35254p.size()) {
                    C6983b bVar5 = this.f35254p.get(i4);
                    while (true) {
                        bVar4 = bVar5;
                        if (i3 <= bVar4.f35276b || i4 >= this.f35254p.size() - 1) {
                            break;
                        }
                        i4++;
                        bVar5 = this.f35254p.get(i4);
                    }
                    while (i3 < bVar4.f35276b) {
                        f2 += this.f35257s.m35077d(i3) + f;
                        i3++;
                    }
                    bVar4.f35279e = f2;
                    f2 += bVar4.f35278d + f;
                    i3++;
                }
            } else if (i2 > bVar.f35276b) {
                int size = this.f35254p.size() - 1;
                float f3 = bVar2.f35279e;
                while (true) {
                    i2--;
                    if (i2 < bVar.f35276b || size < 0) {
                        break;
                    }
                    C6983b bVar6 = this.f35254p.get(size);
                    while (true) {
                        bVar3 = bVar6;
                        if (i2 >= bVar3.f35276b || size <= 0) {
                            break;
                        }
                        size--;
                        bVar6 = this.f35254p.get(size);
                    }
                    while (i2 > bVar3.f35276b) {
                        f3 -= this.f35257s.m35077d(i2) + f;
                        i2--;
                    }
                    f3 -= bVar3.f35278d + f;
                    bVar3.f35279e = f3;
                }
            }
        }
        int size2 = this.f35254p.size();
        float f4 = bVar.f35279e;
        int i5 = bVar.f35276b - 1;
        this.f35212D = bVar.f35276b == 0 ? bVar.f35279e : -3.4028235E38f;
        int i6 = b - 1;
        this.f35213E = bVar.f35276b == i6 ? (bVar.f35279e + bVar.f35278d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C6983b bVar7 = this.f35254p.get(i7);
            while (i5 > bVar7.f35276b) {
                i5--;
                f4 -= this.f35257s.m35077d(i5) + f;
            }
            f4 -= bVar7.f35278d + f;
            bVar7.f35279e = f4;
            if (bVar7.f35276b == 0) {
                this.f35212D = f4;
            }
            i7--;
            i5--;
        }
        float f5 = bVar.f35279e + bVar.f35278d + f;
        int i8 = bVar.f35276b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C6983b bVar8 = this.f35254p.get(i9);
            while (i8 < bVar8.f35276b) {
                i8++;
                f5 += this.f35257s.m35077d(i8) + f;
            }
            if (bVar8.f35276b == i6) {
                this.f35213E = (bVar8.f35278d + f5) - 1.0f;
            }
            bVar8.f35279e = f5;
            f5 += bVar8.f35278d + f;
            i9++;
            i8++;
        }
        this.f35242al = false;
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.m39259a(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: fr.castorflex.android.verticalviewpager.VerticalViewPager.SavedState.1
            /* renamed from: b */
            public SavedState mo3970a(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: b */
            public SavedState[] mo3971a(int i) {
                return new SavedState[i];
            }
        });

        /* renamed from: a */
        int f35272a;

        /* renamed from: b */
        Parcelable f35273b;

        /* renamed from: c */
        ClassLoader f35274c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f35272a);
            parcel.writeParcelable(this.f35273b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f35272a + C1705g.f11538d;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f35272a = parcel.readInt();
            this.f35273b = parcel.readParcelable(classLoader);
            this.f35274c = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f35272a = this.f35258t;
        PagerAdapter aVar = this.f35257s;
        if (aVar != null) {
            savedState.f35273b = aVar.mo35090a();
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
        PagerAdapter aVar = this.f35257s;
        if (aVar != null) {
            aVar.mo35088a(savedState.f35273b, savedState.f35274c);
            m4008a(savedState.f35272a, false, true);
            return;
        }
        this.f35259u = savedState.f35272a;
        this.f35260v = savedState.f35273b;
        this.f35261w = savedState.f35274c;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f35266a |= view instanceof AbstractC6982a;
        if (!this.f35216H) {
            super.addView(view, i, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f35266a) {
            layoutParams2.f35269d = true;
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f35216H) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C6983b m4003a(View view) {
        for (int i = 0; i < this.f35254p.size(); i++) {
            C6983b bVar = this.f35254p.get(i);
            if (this.f35257s.mo6278a(view, bVar.f35275a)) {
                return bVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C6983b m3991b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m4003a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: b */
    C6983b m3993b(int i) {
        for (int i2 = 0; i2 < this.f35254p.size(); i2++) {
            C6983b bVar = this.f35254p.get(i2);
            if (bVar.f35276b == i) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f35241ak = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredHeight = getMeasuredHeight();
        this.f35224P = Math.min(measuredHeight / 10, this.f35223O);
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
            if (!(childAt.getVisibility() == 8 || (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams2.f35266a)) {
                int i7 = layoutParams2.f35267b & 7;
                int i8 = layoutParams2.f35267b & 112;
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
        this.f35214F = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        this.f35215G = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.f35216H = true;
        m3988c();
        this.f35216H = false;
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f35266a)) {
                childAt2.measure(this.f35214F, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * layoutParams.f35268c), 1073741824));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i5 = this.f35264z;
            m4011a(i2, i4, i5, i5);
        }
    }

    /* renamed from: a */
    private void m4011a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f35254p.isEmpty()) {
            C6983b b = m3993b(this.f35258t);
            int min = (int) ((b != null ? Math.min(b.f35279e, this.f35213E) : 0.0f) * ((i - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                m3997a(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3));
        scrollTo(getScrollX(), scrollY);
        if (!this.f35262x.isFinished()) {
            this.f35262x.startScroll(0, scrollY, 0, (int) (m3993b(this.f35258t).f35279e * i), this.f35262x.getDuration() - this.f35262x.timePassed());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C6983b a;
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
                if (layoutParams.f35266a) {
                    int i13 = layoutParams.f35267b & 7;
                    int i14 = layoutParams.f35267b & 112;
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
                if (!layoutParams2.f35266a && (a = m4003a(childAt2)) != null) {
                    float f = i16;
                    int i18 = ((int) (a.f35279e * f)) + paddingTop;
                    if (layoutParams2.f35269d) {
                        layoutParams2.f35269d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((i7 - i11) - i9, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f35268c), 1073741824));
                    }
                    childAt2.layout(i11, i18, childAt2.getMeasuredWidth() + i11, childAt2.getMeasuredHeight() + i18);
                }
            }
        }
        this.f35210B = i11;
        this.f35211C = i7 - i9;
        this.f35244an = i10;
        if (this.f35241ak) {
            z2 = false;
            m4009a(this.f35258t, false, 0, false);
        } else {
            z2 = false;
        }
        this.f35241ak = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f35262x.isFinished() || !this.f35262x.computeScrollOffset()) {
            m3997a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f35262x.getCurrX();
        int currY = this.f35262x.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!m3981e(currY)) {
                this.f35262x.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.m38979h(this);
    }

    /* renamed from: e */
    private boolean m3981e(int i) {
        if (this.f35254p.size() == 0) {
            this.f35243am = false;
            m4015a(0, 0.0f, 0);
            if (this.f35243am) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C6983b l = m3974l();
        int clientHeight = getClientHeight();
        int i2 = this.f35264z;
        int i3 = clientHeight + i2;
        float f = clientHeight;
        int i4 = l.f35276b;
        float f2 = ((i / f) - l.f35279e) / (l.f35278d + (i2 / f));
        this.f35243am = false;
        m4015a(i4, f2, (int) (i3 * f2));
        if (this.f35243am) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: a */
    protected void m4015a(int i, float f, int i2) {
        if (this.f35244an > 0) {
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
                if (layoutParams.f35266a) {
                    int i6 = layoutParams.f35267b & 112;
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
        ViewPager.AbstractC1246d dVar = this.f35245ao;
        if (dVar != null) {
            dVar.mo6018a(i, f, i2);
        }
        ViewPager.AbstractC1246d dVar2 = this.f35246ap;
        if (dVar2 != null) {
            dVar2.mo6018a(i, f, i2);
        }
        if (this.f35248ar != null) {
            int scrollY2 = getScrollY();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((LayoutParams) childAt2.getLayoutParams()).f35266a) {
                    this.f35248ar.m35092a(childAt2, (childAt2.getTop() - scrollY2) / getClientHeight());
                }
            }
        }
        this.f35243am = true;
    }

    /* renamed from: a */
    private void m3997a(boolean z) {
        boolean z2 = this.f35231aA == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f35262x.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f35262x.getCurrX();
            int currY = this.f35262x.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.f35218J = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f35254p.size(); i++) {
            C6983b bVar = this.f35254p.get(i);
            if (bVar.f35277c) {
                bVar.f35277c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m39051a(this, this.f35252az);
        } else {
            this.f35252az.run();
        }
    }

    /* renamed from: a */
    private boolean m4017a(float f, float f2) {
        return (f < ((float) this.f35224P) && f2 > 0.0f) || (f > ((float) (getHeight() - this.f35224P)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private void m3989b(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.m39075a(getChildAt(i), z ? 2 : 0, (Paint) null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.f35220L = false;
            this.f35221M = false;
            this.f35230V = -1;
            VelocityTracker velocityTracker = this.f35232aa;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f35232aa = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f35220L) {
                return true;
            }
            if (this.f35221M) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f35228T = x;
            this.f35226R = x;
            float y = motionEvent.getY();
            this.f35229U = y;
            this.f35227S = y;
            this.f35230V = MotionEventCompat.m38352b(motionEvent, 0);
            this.f35221M = false;
            this.f35262x.computeScrollOffset();
            if (this.f35231aA != 2 || Math.abs(this.f35262x.getFinalY() - this.f35262x.getCurrY()) <= this.f35236ae) {
                m3997a(false);
                this.f35220L = false;
            } else {
                this.f35262x.abortAnimation();
                this.f35218J = false;
                m3988c();
                this.f35220L = true;
                m3985c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f35230V;
            if (i != -1) {
                int a = MotionEventCompat.m38355a(motionEvent, i);
                float d = MotionEventCompat.m38348d(motionEvent, a);
                float f = d - this.f35227S;
                float abs = Math.abs(f);
                float c = MotionEventCompat.m38350c(motionEvent, a);
                float abs2 = Math.abs(c - this.f35228T);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 == 0 || m4017a(this.f35227S, f) || !m4002a(this, false, (int) f, (int) c, (int) d)) {
                    if (abs > this.f35225Q && abs * 0.5f > abs2) {
                        this.f35220L = true;
                        m3985c(true);
                        setScrollState(1);
                        this.f35227S = i2 > 0 ? this.f35229U + this.f35225Q : this.f35229U - this.f35225Q;
                        this.f35226R = c;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.f35225Q) {
                        this.f35221M = true;
                    }
                    if (this.f35220L && m3987c(d)) {
                        ViewCompat.m38979h(this);
                    }
                } else {
                    this.f35226R = c;
                    this.f35227S = d;
                    this.f35221M = true;
                    return false;
                }
            }
        } else if (action == 6) {
            m4004a(motionEvent);
        }
        if (this.f35232aa == null) {
            this.f35232aa = VelocityTracker.obtain();
        }
        this.f35232aa.addMovement(motionEvent);
        return this.f35220L;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter aVar;
        if (this.f35237ag) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f35257s) == null || aVar.mo6275b() == 0) {
            return false;
        }
        if (this.f35232aa == null) {
            this.f35232aa = VelocityTracker.obtain();
        }
        this.f35232aa.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.f35262x.abortAnimation();
                this.f35218J = false;
                m3988c();
                float x = motionEvent.getX();
                this.f35228T = x;
                this.f35226R = x;
                float y = motionEvent.getY();
                this.f35229U = y;
                this.f35227S = y;
                this.f35230V = MotionEventCompat.m38352b(motionEvent, 0);
                break;
            case 1:
                if (this.f35220L) {
                    VelocityTracker velocityTracker = this.f35232aa;
                    velocityTracker.computeCurrentVelocity(1000, this.f35234ac);
                    int b = (int) VelocityTrackerCompat.m38614b(velocityTracker, this.f35230V);
                    this.f35218J = true;
                    int clientHeight = getClientHeight();
                    int scrollY = getScrollY();
                    C6983b l = m3974l();
                    m4007a(m4014a(l.f35276b, ((scrollY / clientHeight) - l.f35279e) / l.f35278d, b, (int) (MotionEventCompat.m38348d(motionEvent, MotionEventCompat.m38355a(motionEvent, this.f35230V)) - this.f35229U)), true, true, b);
                    this.f35230V = -1;
                    m3973m();
                    z = this.f35239ai.m38180c() | this.f35240aj.m38180c();
                    break;
                }
                break;
            case 2:
                if (!this.f35220L) {
                    int a = MotionEventCompat.m38355a(motionEvent, this.f35230V);
                    float d = MotionEventCompat.m38348d(motionEvent, a);
                    float abs = Math.abs(d - this.f35227S);
                    float c = MotionEventCompat.m38350c(motionEvent, a);
                    float abs2 = Math.abs(c - this.f35226R);
                    if (abs > this.f35225Q && abs > abs2) {
                        this.f35220L = true;
                        m3985c(true);
                        float f = this.f35229U;
                        this.f35227S = d - f > 0.0f ? f + this.f35225Q : f - this.f35225Q;
                        this.f35226R = c;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.f35220L) {
                    z = false | m3987c(MotionEventCompat.m38348d(motionEvent, MotionEventCompat.m38355a(motionEvent, this.f35230V)));
                    break;
                }
                break;
            case 3:
                if (this.f35220L) {
                    m4009a(this.f35258t, true, 0, false);
                    this.f35230V = -1;
                    m3973m();
                    z = this.f35239ai.m38180c() | this.f35240aj.m38180c();
                    break;
                }
                break;
            case 5:
                int b2 = MotionEventCompat.m38353b(motionEvent);
                this.f35227S = MotionEventCompat.m38348d(motionEvent, b2);
                this.f35230V = MotionEventCompat.m38352b(motionEvent, b2);
                break;
            case 6:
                m4004a(motionEvent);
                this.f35227S = MotionEventCompat.m38348d(motionEvent, MotionEventCompat.m38355a(motionEvent, this.f35230V));
                break;
        }
        if (z) {
            ViewCompat.m38979h(this);
        }
        return true;
    }

    /* renamed from: c */
    private void m3985c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: c */
    private boolean m3987c(float f) {
        boolean z;
        float f2 = this.f35227S - f;
        this.f35227S = f;
        float scrollY = getScrollY() + f2;
        float clientHeight = getClientHeight();
        float f3 = this.f35212D * clientHeight;
        float f4 = this.f35213E * clientHeight;
        boolean z2 = false;
        C6983b bVar = this.f35254p.get(0);
        ArrayList<C6983b> arrayList = this.f35254p;
        boolean z3 = true;
        C6983b bVar2 = arrayList.get(arrayList.size() - 1);
        if (bVar.f35276b != 0) {
            f3 = bVar.f35279e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (bVar2.f35276b != this.f35257s.mo6275b() - 1) {
            f4 = bVar2.f35279e * clientHeight;
            z3 = false;
        }
        if (scrollY < f3) {
            if (z) {
                z2 = this.f35239ai.m38187a(Math.abs(f3 - scrollY) / clientHeight);
            }
            scrollY = f3;
        } else if (scrollY > f4) {
            if (z3) {
                z2 = this.f35240aj.m38187a(Math.abs(scrollY - f4) / clientHeight);
            }
            scrollY = f4;
        }
        int i = (int) scrollY;
        this.f35226R += scrollY - i;
        scrollTo(getScrollX(), i);
        m3981e(i);
        return z2;
    }

    /* renamed from: l */
    private C6983b m3974l() {
        int i;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f = clientHeight > 0 ? this.f35264z / clientHeight : 0.0f;
        C6983b bVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f35254p.size()) {
            C6983b bVar2 = this.f35254p.get(i2);
            if (!z && bVar2.f35276b != (i = i3 + 1)) {
                bVar2 = this.f35255q;
                bVar2.f35279e = f2 + f3 + f;
                bVar2.f35276b = i;
                bVar2.f35278d = this.f35257s.m35077d(bVar2.f35276b);
                i2--;
            }
            f2 = bVar2.f35279e;
            float f4 = bVar2.f35278d + f2 + f;
            if (!z && scrollY < f2) {
                return bVar;
            }
            if (scrollY < f4 || i2 == this.f35254p.size() - 1) {
                return bVar2;
            }
            i3 = bVar2.f35276b;
            f3 = bVar2.f35278d;
            i2++;
            bVar = bVar2;
            z = false;
        }
        return bVar;
    }

    /* renamed from: a */
    private int m4014a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f35235ad || Math.abs(i2) <= this.f35233ab) {
            i = (int) (i + f + (i >= this.f35258t ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f35254p.size() <= 0) {
            return i;
        }
        ArrayList<C6983b> arrayList = this.f35254p;
        return Math.max(this.f35254p.get(0).f35276b, Math.min(i, arrayList.get(arrayList.size() - 1).f35276b));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter aVar;
        super.draw(canvas);
        int a = ViewCompat.m39087a(this);
        boolean z = false;
        if (a == 0 || (a == 1 && (aVar = this.f35257s) != null && aVar.mo6275b() > 1)) {
            if (!this.f35239ai.m38188a()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.f35212D * height);
                this.f35239ai.m38184a(width, height);
                z = false | this.f35239ai.m38183a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f35240aj.m38188a()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.f35213E + 1.0f)) * height2);
                this.f35240aj.m38184a(width2, height2);
                z |= this.f35240aj.m38183a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f35239ai.m38181b();
            this.f35240aj.m38181b();
        }
        if (z) {
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height;
        float f;
        super.onDraw(canvas);
        if (this.f35264z > 0 && this.f35209A != null && this.f35254p.size() > 0 && this.f35257s != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f2 = this.f35264z / height2;
            int i = 0;
            C6983b bVar = this.f35254p.get(0);
            float f3 = bVar.f35279e;
            int size = this.f35254p.size();
            int i2 = this.f35254p.get(size - 1).f35276b;
            for (int i3 = bVar.f35276b; i3 < i2; i3++) {
                while (i3 > bVar.f35276b && i < size) {
                    i++;
                    bVar = this.f35254p.get(i);
                }
                if (i3 == bVar.f35276b) {
                    f = (bVar.f35279e + bVar.f35278d) * height2;
                    f3 = bVar.f35279e + bVar.f35278d + f2;
                } else {
                    float d = this.f35257s.m35077d(i3);
                    f = (f3 + d) * height2;
                    f3 += d + f2;
                }
                int i4 = this.f35264z;
                if (i4 + f > scrollY) {
                    f2 = f2;
                    this.f35209A.setBounds(this.f35210B, (int) f, this.f35211C, (int) (i4 + f + 0.5f));
                    this.f35209A.draw(canvas);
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
    public boolean m3984d() {
        if (this.f35220L) {
            return false;
        }
        this.f35237ag = true;
        setScrollState(1);
        this.f35227S = 0.0f;
        this.f35229U = 0.0f;
        VelocityTracker velocityTracker = this.f35232aa;
        if (velocityTracker == null) {
            this.f35232aa = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f35232aa.addMovement(obtain);
        obtain.recycle();
        this.f35238ah = uptimeMillis;
        return true;
    }

    /* renamed from: e */
    public void m3982e() {
        if (this.f35237ag) {
            VelocityTracker velocityTracker = this.f35232aa;
            velocityTracker.computeCurrentVelocity(1000, this.f35234ac);
            int b = (int) VelocityTrackerCompat.m38614b(velocityTracker, this.f35230V);
            this.f35218J = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            C6983b l = m3974l();
            m4007a(m4014a(l.f35276b, ((scrollY / clientHeight) - l.f35279e) / l.f35278d, b, (int) (this.f35227S - this.f35229U)), true, true, b);
            m3973m();
            this.f35237ag = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: b */
    public void m3994b(float f) {
        ArrayList<C6983b> arrayList;
        if (this.f35237ag) {
            this.f35227S += f;
            float scrollY = getScrollY() - f;
            float clientHeight = getClientHeight();
            float f2 = this.f35212D * clientHeight;
            float f3 = this.f35213E * clientHeight;
            C6983b bVar = this.f35254p.get(0);
            C6983b bVar2 = this.f35254p.get(arrayList.size() - 1);
            if (bVar.f35276b != 0) {
                f2 = bVar.f35279e * clientHeight;
            }
            if (bVar2.f35276b != this.f35257s.mo6275b() - 1) {
                f3 = bVar2.f35279e * clientHeight;
            }
            if (scrollY < f2) {
                scrollY = f2;
            } else if (scrollY > f3) {
                scrollY = f3;
            }
            int i = (int) scrollY;
            this.f35227S += scrollY - i;
            scrollTo(getScrollX(), i);
            m3981e(i);
            MotionEvent obtain = MotionEvent.obtain(this.f35238ah, SystemClock.uptimeMillis(), 2, 0.0f, this.f35227S, 0);
            this.f35232aa.addMovement(obtain);
            obtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    /* renamed from: f */
    public boolean m3980f() {
        return this.f35237ag;
    }

    /* renamed from: a */
    private void m4004a(MotionEvent motionEvent) {
        int b = MotionEventCompat.m38353b(motionEvent);
        if (MotionEventCompat.m38352b(motionEvent, b) == this.f35230V) {
            int i = b == 0 ? 1 : 0;
            this.f35227S = MotionEventCompat.m38348d(motionEvent, i);
            this.f35230V = MotionEventCompat.m38352b(motionEvent, i);
            VelocityTracker velocityTracker = this.f35232aa;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: m */
    private void m3973m() {
        this.f35220L = false;
        this.f35221M = false;
        VelocityTracker velocityTracker = this.f35232aa;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f35232aa = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f35217I != z) {
            this.f35217I = z;
        }
    }

    /* renamed from: c */
    public boolean m3986c(int i) {
        if (this.f35257s == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i < 0 ? scrollY > ((int) (((float) clientHeight) * this.f35212D)) : i > 0 && scrollY < ((int) (((float) clientHeight) * this.f35213E));
    }

    /* renamed from: a */
    protected boolean m4002a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i3 + scrollY;
                if (i5 >= childAt.getTop() && i5 < childAt.getBottom() && (i4 = i2 + scrollX) >= childAt.getLeft() && i4 < childAt.getRight() && m4002a(childAt, true, i, i4 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.m39012b(view, -i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m4005a(keyEvent);
    }

    /* renamed from: a */
    public boolean m4005a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        return m3983d(17);
                    case 22:
                        return m3983d(66);
                }
            } else if (Build.VERSION.SDK_INT >= 11) {
                if (KeyEventCompat.hasNoModifiers(keyEvent)) {
                    return m3983d(2);
                }
                if (KeyEventCompat.hasModifiers(keyEvent, 1)) {
                    return m3983d(1);
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m3983d(int i) {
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
                    Log.e(f35198d, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 33 || i == 1) {
                z2 = m3979g();
            } else if (i == 130 || i == 2) {
                z2 = m3978h();
            }
        } else if (i == 33) {
            int i2 = m4006a(this.f35256r, findNextFocus).top;
            int i3 = m4006a(this.f35256r, view).top;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m3979g();
            }
        } else if (i == 130) {
            int i4 = m4006a(this.f35256r, findNextFocus).bottom;
            int i5 = m4006a(this.f35256r, view).bottom;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = m3978h();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m4006a(Rect rect, View view) {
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
    boolean m3979g() {
        int i = this.f35258t;
        if (i <= 0) {
            return false;
        }
        m4010a(i - 1, true);
        return true;
    }

    /* renamed from: h */
    boolean m3978h() {
        PagerAdapter aVar = this.f35257s;
        if (aVar == null || this.f35258t >= aVar.mo6275b() - 1) {
            return false;
        }
        m4010a(this.f35258t + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C6983b a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m4003a(childAt)) != null && a.f35276b == this.f35258t) {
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
        C6983b a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m4003a(childAt)) != null && a.f35276b == this.f35258t) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C6983b a;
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
            if (childAt.getVisibility() == 0 && (a = m4003a(childAt)) != null && a.f35276b == this.f35258t && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C6983b a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m4003a(childAt)) != null && a.f35276b == this.f35258t && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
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
    public class C6984c extends AccessibilityDelegateCompat {
        C6984c() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            AccessibilityRecordCompat b = AccessibilityRecordCompat.m38694b();
            b.m38679e(m3967a());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.f35257s != null) {
                b.m38704a(VerticalViewPager.this.f35257s.mo6275b());
                b.m38687c(VerticalViewPager.this.f35258t);
                b.m38683d(VerticalViewPager.this.f35258t);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.m38822b((CharSequence) ViewPager.class.getName());
            dVar.m38759l(m3967a());
            if (VerticalViewPager.this.m3986c(1)) {
                dVar.m38808d(4096);
            }
            if (VerticalViewPager.this.m3986c(-1)) {
                dVar.m38808d(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !VerticalViewPager.this.m3986c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.f35258t - 1);
                return true;
            } else if (!VerticalViewPager.this.m3986c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.f35258t + 1);
                return true;
            }
        }

        /* renamed from: a */
        private boolean m3967a() {
            return VerticalViewPager.this.f35257s != null && VerticalViewPager.this.f35257s.mo6275b() > 1;
        }
    }

    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$e */
    /* loaded from: classes2.dex */
    private class C6986e extends DataSetObserver {
        private C6986e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalViewPager.this.m3995b();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalViewPager.this.m3995b();
        }
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f35266a;

        /* renamed from: b */
        public int f35267b;

        /* renamed from: c */
        float f35268c = 0.0f;

        /* renamed from: d */
        boolean f35269d;

        /* renamed from: e */
        int f35270e;

        /* renamed from: f */
        int f35271f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.f35206l);
            this.f35267b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: fr.castorflex.android.verticalviewpager.VerticalViewPager$f */
    /* loaded from: classes2.dex */
    public static class C6987f implements Comparator<View> {
        C6987f() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.f35266a != layoutParams2.f35266a) {
                return layoutParams.f35266a ? 1 : -1;
            }
            return layoutParams.f35270e - layoutParams2.f35270e;
        }
    }
}
