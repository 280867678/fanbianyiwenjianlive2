package com.wasai.apk.view.viewpager;

import android.annotation.SuppressLint;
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
import android.support.design.widget.AppBarLayout;
import android.support.p025v4.p029c.ParcelableCompat;
import android.support.p025v4.p029c.ParcelableCompatCreatorCallbacks;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.AccessibilityDelegateCompat;
import android.support.p025v4.view.MotionEventCompat;
import android.support.p025v4.view.OnApplyWindowInsetsListener;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.VelocityTrackerCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPager;
import android.support.p025v4.view.WindowInsetsCompat;
import android.support.p025v4.view.p034a.AccessibilityEventCompat;
import android.support.p025v4.view.p034a.AccessibilityNodeInfoCompat;
import android.support.p025v4.view.p034a.AccessibilityRecordCompat;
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
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMImageElem;
import com.wasai.apk.C4605a;
import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes2.dex */
public class YViewPager extends ViewPager {

    /* renamed from: A */
    private int f23491A;

    /* renamed from: D */
    private int f23494D;

    /* renamed from: E */
    private int f23495E;

    /* renamed from: F */
    private boolean f23496F;

    /* renamed from: G */
    private boolean f23497G;

    /* renamed from: H */
    private boolean f23498H;

    /* renamed from: J */
    private boolean f23500J;

    /* renamed from: K */
    private boolean f23501K;

    /* renamed from: L */
    private int f23502L;

    /* renamed from: M */
    private int f23503M;

    /* renamed from: N */
    private int f23504N;

    /* renamed from: O */
    private float f23505O;

    /* renamed from: P */
    private float f23506P;

    /* renamed from: Q */
    private float f23507Q;

    /* renamed from: R */
    private float f23508R;

    /* renamed from: T */
    private VelocityTracker f23510T;

    /* renamed from: U */
    private int f23511U;

    /* renamed from: V */
    private int f23512V;

    /* renamed from: W */
    private int f23513W;

    /* renamed from: aa */
    private int f23514aa;

    /* renamed from: ab */
    private boolean f23515ab;

    /* renamed from: ac */
    private long f23516ac;

    /* renamed from: ad */
    private EdgeEffect f23517ad;

    /* renamed from: ae */
    private EdgeEffect f23518ae;

    /* renamed from: af */
    private EdgeEffect f23519af;

    /* renamed from: ag */
    private EdgeEffect f23520ag;

    /* renamed from: aj */
    private boolean f23523aj;

    /* renamed from: ak */
    private int f23524ak;

    /* renamed from: al */
    private List<ViewPager.AbstractC0467f> f23525al;

    /* renamed from: am */
    private ViewPager.AbstractC0467f f23526am;

    /* renamed from: an */
    private ViewPager.AbstractC0467f f23527an;

    /* renamed from: ao */
    private List<ViewPager.AbstractC0466e> f23528ao;

    /* renamed from: ap */
    private ViewPager.AbstractC0468g f23529ap;

    /* renamed from: aq */
    private Method f23530aq;

    /* renamed from: ar */
    private int f23531ar;

    /* renamed from: as */
    private ArrayList<View> f23532as;

    /* renamed from: b */
    private int f23536b;

    /* renamed from: c */
    private int f23537c;

    /* renamed from: n */
    private PagerAdapter f23546n;

    /* renamed from: o */
    private int f23547o;

    /* renamed from: s */
    private Scroller f23551s;

    /* renamed from: t */
    private boolean f23552t;

    /* renamed from: u */
    private C6153c f23553u;

    /* renamed from: v */
    private int f23554v;

    /* renamed from: w */
    private Drawable f23555w;

    /* renamed from: x */
    private int f23556x;

    /* renamed from: y */
    private int f23557y;

    /* renamed from: z */
    private int f23558z;

    /* renamed from: a */
    private static final int[] f23487a = {16842931};

    /* renamed from: i */
    private static final Comparator<C6151a> f23489i = new Comparator<C6151a>() { // from class: com.wasai.apk.view.viewpager.YViewPager.1
        /* renamed from: a */
        public int compare(C6151a aVar, C6151a aVar2) {
            return aVar.f23563b - aVar2.f23563b;
        }
    };

    /* renamed from: j */
    private static final Interpolator f23490j = new Interpolator() { // from class: com.wasai.apk.view.viewpager.YViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: at */
    private static final C6156e f23488at = new C6156e();

    /* renamed from: d */
    private int f23538d = 100;

    /* renamed from: e */
    private boolean f23539e = false;

    /* renamed from: f */
    private int f23540f = GLMapStaticValue.ANIMATION_MOVE_TIME;

    /* renamed from: g */
    private boolean f23541g = false;

    /* renamed from: h */
    private int f23542h = 0;

    /* renamed from: k */
    private final ArrayList<C6151a> f23543k = new ArrayList<>();

    /* renamed from: l */
    private final C6151a f23544l = new C6151a();

    /* renamed from: m */
    private final Rect f23545m = new Rect();

    /* renamed from: p */
    private int f23548p = -1;

    /* renamed from: q */
    private Parcelable f23549q = null;

    /* renamed from: r */
    private ClassLoader f23550r = null;

    /* renamed from: B */
    private float f23492B = -3.4028235E38f;

    /* renamed from: C */
    private float f23493C = Float.MAX_VALUE;

    /* renamed from: I */
    private int f23499I = 1;

    /* renamed from: S */
    private int f23509S = -1;

    /* renamed from: ah */
    private boolean f23521ah = true;

    /* renamed from: ai */
    private boolean f23522ai = false;

    /* renamed from: au */
    private final Runnable f23533au = new Runnable() { // from class: com.wasai.apk.view.viewpager.YViewPager.3
        @Override // java.lang.Runnable
        public void run() {
            YViewPager.this.setScrollState(0);
            if (YViewPager.this.f23541g) {
                YViewPager.this.m3397b();
            } else {
                YViewPager.this.m3420a();
            }
        }
    };

    /* renamed from: av */
    private int f23534av = 0;

    /* renamed from: aw */
    private int f23535aw = Filter.MAX;

    /* renamed from: c */
    static int m3376c(ViewPager.C0464c cVar) {
        return 0;
    }

    /* renamed from: a */
    float m3406a(ViewPager.C0464c cVar) {
        return 1.0f;
    }

    /* renamed from: b */
    boolean m3386b(ViewPager.C0464c cVar) {
        return true;
    }

    /* renamed from: d */
    int m3370d(ViewPager.C0464c cVar) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.viewpager.YViewPager$a */
    /* loaded from: classes2.dex */
    public static class C6151a {

        /* renamed from: a */
        Object f23562a;

        /* renamed from: b */
        int f23563b;

        /* renamed from: c */
        boolean f23564c;

        /* renamed from: d */
        float f23565d;

        /* renamed from: e */
        float f23566e;

        C6151a() {
        }

        public String toString() {
            return "ItemInfo{object=" + this.f23562a + ", position=" + this.f23563b + ", scrolling=" + this.f23564c + ", widthFactor=" + this.f23565d + ", offset=" + this.f23566e + '}';
        }
    }

    public YViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3408a(context, attributeSet);
        initViewPager();
    }

    /* renamed from: a */
    private void m3408a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4605a.C4606a.YViewPager);
        int i = obtainStyledAttributes.getInt(1, 0);
        this.f23539e = obtainStyledAttributes.getBoolean(0, false);
        this.f23542h = this.f23540f / 2;
        if (i == 1) {
            this.f23541g = false;
        } else if (i == 0) {
            this.f23541g = true;
        }
        obtainStyledAttributes.recycle();
    }

    void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(NTLMConstants.FLAG_TARGET_TYPE_SHARE);
        setFocusable(true);
        Context context = getContext();
        this.f23551s = new Scroller(context, f23490j);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f23504N = viewConfiguration.getScaledPagingTouchSlop() / 2;
        this.f23511U = (int) (400.0f * f);
        this.f23512V = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f23517ad = new EdgeEffect(context);
        this.f23518ae = new EdgeEffect(context);
        this.f23519af = new EdgeEffect(context);
        this.f23520ag = new EdgeEffect(context);
        this.f23513W = (int) (25.0f * f);
        this.f23514aa = (int) (2.0f * f);
        this.f23502L = (int) (f * 16.0f);
        ViewCompat.m23690a(this, new C6152b());
        if (ViewCompat.m23673e(this) == 0) {
            ViewCompat.m23676c(this, 1);
        }
        ViewCompat.m23689a(this, new OnApplyWindowInsetsListener() { // from class: com.wasai.apk.view.viewpager.YViewPager.4

            /* renamed from: b */
            private final Rect f23561b = new Rect();

            @Override // android.support.p025v4.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo3359a(View view, WindowInsetsCompat adVar) {
                WindowInsetsCompat a = ViewCompat.m23691a(view, adVar);
                if (a.m23765e()) {
                    return a;
                }
                Rect rect = this.f23561b;
                rect.left = a.m23772a();
                rect.top = a.m23768b();
                rect.right = a.m23767c();
                rect.bottom = a.m23766d();
                int childCount = YViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat b = ViewCompat.m23680b(YViewPager.this.getChildAt(i), a);
                    rect.left = Math.min(b.m23772a(), rect.left);
                    rect.top = Math.min(b.m23768b(), rect.top);
                    rect.right = Math.min(b.m23767c(), rect.right);
                    rect.bottom = Math.min(b.m23766d(), rect.bottom);
                }
                return a.m23771a(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f23533au);
        Scroller scroller = this.f23551s;
        if (scroller != null && !scroller.isFinished()) {
            this.f23551s.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f23534av != i) {
            this.f23534av = i;
            if (this.f23529ap != null) {
                m3373c(i != 0);
            }
            m3362g(i);
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setAdapter(PagerAdapter qVar) {
        Log.d("YViewPager", "setAdapter() in");
        PagerAdapter qVar2 = this.f23546n;
        if (qVar2 != null) {
            try {
                qVar2.getClass().getMethod("setViewPagerObserver", new Class[0]).invoke(this.f23546n, new Object[0]);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            this.f23546n.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.f23543k.size(); i++) {
                C6151a aVar = this.f23543k.get(i);
                this.f23546n.destroyItem((ViewGroup) this, aVar.f23563b, aVar.f23562a);
            }
            this.f23546n.finishUpdate((ViewGroup) this);
            this.f23543k.clear();
            m3379c();
            this.f23547o = this.f23539e ? getAdapterCount() / 2 : 0;
            Log.d("YViewPager", "setAdapter() mCurItem1=>" + this.f23547o);
            scrollTo(0, 0);
        }
        PagerAdapter qVar3 = this.f23546n;
        this.f23546n = qVar;
        this.f23536b = 0;
        if (this.f23546n != null) {
            if (this.f23553u == null) {
                this.f23553u = new C6153c();
            }
            try {
                this.f23546n.getClass().getMethod("setViewPagerObserver", new Class[0]).invoke(this.f23546n, this.f23553u);
            } catch (IllegalAccessException e4) {
                e4.printStackTrace();
            } catch (NoSuchMethodException e5) {
                e5.printStackTrace();
            } catch (InvocationTargetException e6) {
                e6.printStackTrace();
            }
            this.f23498H = false;
            boolean z = this.f23521ah;
            this.f23521ah = true;
            this.f23536b = getAdapterCount();
            this.f23547o = this.f23539e ? getAdapterCount() / 2 : 0;
            Log.d("YViewPager", "setAdapter() mCurItem2=>" + this.f23547o);
            if (this.f23548p >= 0) {
                this.f23546n.restoreState(this.f23549q, this.f23550r);
                if (this.f23541g) {
                    m3388b(this.f23548p, false, true);
                } else {
                    m3410a(this.f23548p, false, true);
                }
                this.f23548p = -1;
                this.f23549q = null;
                this.f23550r = null;
            } else if (z) {
                requestLayout();
            } else if (this.f23541g) {
                m3397b();
            } else {
                m3420a();
            }
        }
        List<ViewPager.AbstractC0466e> list = this.f23528ao;
        if (!(list == null || list.isEmpty())) {
            int size = this.f23528ao.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f23528ao.get(i2).mo23830a(this, qVar3, qVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAdapterCount() {
        if (this.f23539e) {
            return this.f23540f;
        }
        return this.f23546n.getCount();
    }

    /* renamed from: c */
    private void m3379c() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((ViewPager.C0464c) getChildAt(i).getLayoutParams()).f2400a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public PagerAdapter getAdapter() {
        return this.f23546n;
    }

    @Override // android.support.p025v4.view.ViewPager
    public void addOnAdapterChangeListener(ViewPager.AbstractC0466e eVar) {
        if (this.f23528ao == null) {
            this.f23528ao = new ArrayList();
        }
        this.f23528ao.add(eVar);
    }

    @Override // android.support.p025v4.view.ViewPager
    public void removeOnAdapterChangeListener(ViewPager.AbstractC0466e eVar) {
        List<ViewPager.AbstractC0466e> list = this.f23528ao;
        if (list != null) {
            list.remove(eVar);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setCurrentItem(int i) {
        this.f23498H = false;
        if (i >= this.f23546n.getCount()) {
            throw new IllegalArgumentException("adapter's count is" + this.f23546n.getCount() + ",but you set the positionis:" + i + ",it bigger than the max count");
        } else if (i < 0) {
            throw new IllegalArgumentException("you set the positionis:" + i + ",it less than 0");
        } else if (this.f23541g) {
            m3388b(i, !this.f23521ah, false);
        } else {
            m3410a(i, !this.f23521ah, false);
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setCurrentItem(int i, boolean z) {
        this.f23498H = false;
        if (i >= this.f23546n.getCount()) {
            throw new IllegalArgumentException("adapter's count is:" + this.f23546n.getCount() + ",but you set the positionis:" + i + ",it bigger than the max count");
        } else if (i >= 0) {
            int i2 = this.f23542h;
            if (i2 == 0) {
                if (this.f23539e) {
                    i = getAdapterCount() / 2;
                }
            } else if (this.f23539e) {
                i += i2;
            }
            if (this.f23541g) {
                m3388b(i, z, false);
            } else {
                m3410a(i, z, false);
            }
        } else {
            throw new IllegalArgumentException("you set the positionis:" + i + ",it less than 0");
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public int getCurrentItem() {
        return this.f23539e ? this.f23547o % this.f23546n.getCount() : this.f23547o;
    }

    /* renamed from: a */
    void m3410a(int i, boolean z, boolean z2) {
        m3409a(i, z, z2, 0);
    }

    /* renamed from: b */
    void m3388b(int i, boolean z, boolean z2) {
        m3387b(i, z, z2, 0);
    }

    /* renamed from: a */
    void m3409a(int i, boolean z, boolean z2, int i2) {
        if (this.f23546n == null || getAdapterCount() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f23547o != i || this.f23543k.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= getAdapterCount()) {
                i = getAdapterCount() - 1;
            }
            int i3 = this.f23499I;
            int i4 = this.f23547o;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f23543k.size(); i5++) {
                    this.f23543k.get(i5).f23564c = true;
                }
            }
            if (this.f23547o == i) {
                z3 = false;
            }
            if (this.f23521ah) {
                this.f23547o = i;
                if (z3) {
                    m3364f(i);
                }
                requestLayout();
                return;
            }
            m3417a(i);
            m3411a(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: b */
    void m3387b(int i, boolean z, boolean z2, int i2) {
        if (this.f23546n == null || getAdapterCount() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f23547o != i || this.f23543k.size() == 0) {
            boolean z3 = true;
            if (i < 0) {
                i = 0;
            } else if (i >= getAdapterCount()) {
                i = getAdapterCount() - 1;
            }
            int i3 = this.f23499I;
            int i4 = this.f23547o;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f23543k.size(); i5++) {
                    this.f23543k.get(i5).f23564c = true;
                }
            }
            if (this.f23547o == i) {
                z3 = false;
            }
            if (this.f23521ah) {
                this.f23547o = i;
                if (z3) {
                    m3364f(i);
                }
                requestLayout();
                return;
            }
            m3394b(i);
            m3389b(i, z, i2, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: a */
    private void m3411a(int i, boolean z, int i2, boolean z2) {
        C6151a c = m3378c(i);
        int clientWidth = c != null ? (int) (getClientWidth() * Math.max(this.f23492B, Math.min(c.f23566e, this.f23493C))) : 0;
        if (z) {
            m3413a(clientWidth, 0, i2);
            if (z2) {
                m3364f(i);
                return;
            }
            return;
        }
        if (z2) {
            m3364f(i);
        }
        m3398a(false);
        scrollTo(clientWidth, 0);
        m3371d(clientWidth);
    }

    /* renamed from: b */
    private void m3389b(int i, boolean z, int i2, boolean z2) {
        int i3;
        C6151a c = m3378c(i);
        if (c != null) {
            i3 = (int) (getClientHeight() * Math.max(this.f23492B, Math.min(c.f23566e, this.f23493C)));
            this.f23537c = i3;
        } else {
            i3 = 0;
        }
        if (z) {
            m3391b(0, i3, i2);
            if (z2) {
                m3364f(i);
                return;
            }
            return;
        }
        if (z2) {
            m3364f(i);
        }
        m3380b(false);
        scrollTo(0, i3);
        m3366e(i3);
    }

    @Override // android.support.p025v4.view.ViewPager
    @Deprecated
    public void setOnPageChangeListener(ViewPager.AbstractC0467f fVar) {
        this.f23526am = fVar;
    }

    @Override // android.support.p025v4.view.ViewPager
    public void addOnPageChangeListener(ViewPager.AbstractC0467f fVar) {
        if (this.f23525al == null) {
            this.f23525al = new ArrayList();
        }
        this.f23525al.add(fVar);
    }

    @Override // android.support.p025v4.view.ViewPager
    public void removeOnPageChangeListener(ViewPager.AbstractC0467f fVar) {
        List<ViewPager.AbstractC0467f> list = this.f23525al;
        if (list != null) {
            list.remove(fVar);
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public void clearOnPageChangeListeners() {
        List<ViewPager.AbstractC0467f> list = this.f23525al;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setPageTransformer(boolean z, ViewPager.AbstractC0468g gVar) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i = 1;
            boolean z2 = gVar != null;
            boolean z3 = z2 != (this.f23529ap != null);
            this.f23529ap = gVar;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i = 2;
                }
                this.f23531ar = i;
            } else {
                this.f23531ar = 0;
            }
            if (!this.f23541g && z3) {
                m3420a();
            } else if (this.f23541g && z3) {
                m3397b();
            }
        }
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.f23530aq == null) {
                try {
                    this.f23530aq = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e) {
                    Log.e("YViewPager", "Can't find setChildrenDrawingOrderEnabled", e);
                }
            }
            try {
                this.f23530aq.invoke(this, Boolean.valueOf(z));
            } catch (Exception e2) {
                Log.e("YViewPager", "Error changing children drawing order", e2);
            }
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f23531ar == 2) {
            i2 = (i - 1) - i2;
        }
        return m3370d((ViewPager.C0464c) this.f23532as.get(i2).getLayoutParams());
    }

    ViewPager.AbstractC0467f setInternalPageChangeListener(ViewPager.AbstractC0467f fVar) {
        ViewPager.AbstractC0467f fVar2 = this.f23527an;
        this.f23527an = fVar;
        return fVar2;
    }

    @Override // android.support.p025v4.view.ViewPager
    public int getOffscreenPageLimit() {
        return this.f23499I;
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("YViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f23499I) {
            this.f23499I = i;
            if (this.f23541g) {
                m3397b();
            } else {
                m3420a();
            }
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setPageMargin(int i) {
        int i2 = this.f23554v;
        this.f23554v = i;
        int width = getWidth();
        if (this.f23541g) {
            m3390b(getHeight(), getHeight(), i, i2);
        } else {
            m3412a(width, width, i, i2);
        }
        requestLayout();
    }

    @Override // android.support.p025v4.view.ViewPager
    public int getPageMargin() {
        return this.f23554v;
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setPageMarginDrawable(Drawable drawable) {
        this.f23555w = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    @Override // android.support.p025v4.view.ViewPager
    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f23555w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f23555w;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    void m3413a(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f23551s;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f23552t ? this.f23551s.getCurrX() : this.f23551s.getStartX();
            this.f23551s.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollX();
        }
        int scrollY = getScrollY();
        int i6 = i - i4;
        int i7 = i2 - scrollY;
        if (i6 == 0 && i7 == 0) {
            m3398a(false);
            m3420a();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i8 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i8;
        float distanceInfluenceForSnapDuration = f2 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(distanceInfluenceForSnapDuration / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f * this.f23546n.getPageWidth(this.f23547o)) + this.f23554v)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f23552t = false;
        this.f23551s.startScroll(i4, scrollY, i6, i7, min);
        ViewCompat.m23675d(this);
    }

    /* renamed from: b */
    void m3391b(int i, int i2, int i3) {
        int i4;
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f23551s;
        if (scroller != null && !scroller.isFinished()) {
            i4 = this.f23552t ? this.f23551s.getCurrY() : this.f23551s.getStartY();
            this.f23551s.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i4 = getScrollY();
        }
        int scrollX = getScrollX();
        int i6 = i - scrollX;
        int i7 = i2 - i4;
        if (i6 == 0 && i7 == 0) {
            m3380b(false);
            m3397b();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i8 = clientHeight / 2;
        float f = clientHeight;
        float f2 = i8;
        float distanceInfluenceForSnapDuration = f2 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(distanceInfluenceForSnapDuration / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i7) / ((f * this.f23546n.getPageWidth(this.f23547o)) + this.f23554v)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i5, 600);
        this.f23552t = false;
        this.f23551s.startScroll(scrollX, i4, i6, i7, min);
        ViewCompat.m23675d(this);
    }

    /* renamed from: a */
    C6151a m3414a(int i, int i2) {
        int count = i % this.f23546n.getCount();
        Log.d("YViewPager", "addNewItem newPos=>" + count + ",position=>" + i);
        if (count == 0) {
            this.f23542h = i;
            Log.d("YViewPager", "addNewItem mCurrentStartPos=>" + this.f23542h);
        }
        C6151a aVar = new C6151a();
        aVar.f23563b = i;
        aVar.f23562a = this.f23546n.instantiateItem((ViewGroup) this, count);
        aVar.f23565d = this.f23546n.getPageWidth(count);
        if (i2 < 0 || i2 >= this.f23543k.size()) {
            this.f23543k.add(aVar);
        } else {
            this.f23543k.add(i2, aVar);
        }
        return aVar;
    }

    void dataSetChanged() {
        int adapterCount = getAdapterCount();
        this.f23536b = adapterCount;
        boolean z = this.f23543k.size() < (this.f23499I * 2) + 1 && this.f23543k.size() < adapterCount;
        int i = this.f23547o;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f23543k.size()) {
            C6151a aVar = this.f23543k.get(i2);
            int itemPosition = this.f23546n.getItemPosition(aVar.f23562a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f23543k.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f23546n.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f23546n.destroyItem((ViewGroup) this, aVar.f23563b, aVar.f23562a);
                    if (this.f23547o == aVar.f23563b) {
                        i = Math.max(0, Math.min(this.f23547o, adapterCount - 1));
                        z = true;
                    } else {
                        z = true;
                    }
                } else if (aVar.f23563b != itemPosition) {
                    if (aVar.f23563b == this.f23547o) {
                        i = itemPosition;
                    }
                    aVar.f23563b = itemPosition;
                    z = true;
                }
            }
            i2++;
        }
        if (z2) {
            this.f23546n.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f23543k, f23489i);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                ViewPager.C0464c cVar = (ViewPager.C0464c) getChildAt(i3).getLayoutParams();
                if (!cVar.f2400a) {
                    m3405a(cVar, "widthFactor", Float.valueOf(0.0f));
                }
            }
            if (this.f23541g) {
                m3388b(i, false, true);
            } else {
                m3410a(i, false, true);
            }
            requestLayout();
        }
    }

    /* renamed from: a */
    void m3420a() {
        m3417a(this.f23547o);
    }

    /* renamed from: b */
    void m3397b() {
        m3394b(this.f23547o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
        if (r8.f23563b == r17.f23547o) goto L_0x0070;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m3417a(int r18) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.view.viewpager.YViewPager.m3417a(int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
        if (r8.f23563b == r17.f23547o) goto L_0x0070;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m3394b(int r18) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wasai.apk.view.viewpager.YViewPager.m3394b(int):void");
    }

    /* renamed from: d */
    private void m3372d() {
        if (this.f23531ar != 0) {
            ArrayList<View> arrayList = this.f23532as;
            if (arrayList == null) {
                this.f23532as = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f23532as.add(getChildAt(i));
            }
            Collections.sort(this.f23532as, f23488at);
        }
    }

    /* renamed from: a */
    private void m3401a(C6151a aVar, int i, C6151a aVar2) {
        C6151a aVar3;
        C6151a aVar4;
        int adapterCount = getAdapterCount();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f23554v / clientWidth : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f23563b;
            if (i2 < aVar.f23563b) {
                float f2 = aVar2.f23566e + aVar2.f23565d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f23563b && i4 < this.f23543k.size()) {
                    C6151a aVar5 = this.f23543k.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f23563b || i4 >= this.f23543k.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f23543k.get(i4);
                    }
                    while (i3 < aVar4.f23563b) {
                        f2 += this.f23546n.getPageWidth(i3) + f;
                        i3++;
                    }
                    aVar4.f23566e = f2;
                    f2 += aVar4.f23565d + f;
                    i3++;
                }
            } else if (i2 > aVar.f23563b) {
                int size = this.f23543k.size() - 1;
                float f3 = aVar2.f23566e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f23563b || size < 0) {
                        break;
                    }
                    C6151a aVar6 = this.f23543k.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f23563b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f23543k.get(size);
                    }
                    while (i2 > aVar3.f23563b) {
                        f3 -= this.f23546n.getPageWidth(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f23565d + f;
                    aVar3.f23566e = f3;
                }
            }
        }
        int size2 = this.f23543k.size();
        float f4 = aVar.f23566e;
        int i5 = aVar.f23563b - 1;
        this.f23492B = aVar.f23563b == 0 ? aVar.f23566e : -3.4028235E38f;
        int i6 = adapterCount - 1;
        this.f23493C = aVar.f23563b == i6 ? (aVar.f23566e + aVar.f23565d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C6151a aVar7 = this.f23543k.get(i7);
            while (i5 > aVar7.f23563b) {
                i5--;
                f4 -= this.f23546n.getPageWidth(i5) + f;
            }
            f4 -= aVar7.f23565d + f;
            aVar7.f23566e = f4;
            if (aVar7.f23563b == 0) {
                this.f23492B = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f23566e + aVar.f23565d + f;
        int i8 = aVar.f23563b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C6151a aVar8 = this.f23543k.get(i9);
            while (i8 < aVar8.f23563b) {
                i8++;
                f5 += this.f23546n.getPageWidth(i8) + f;
            }
            if (aVar8.f23563b == i6) {
                this.f23493C = (aVar8.f23565d + f5) - 1.0f;
            }
            aVar8.f23566e = f5;
            f5 += aVar8.f23565d + f;
            i9++;
            i8++;
        }
        this.f23522ai = false;
    }

    /* renamed from: b */
    private void m3382b(C6151a aVar, int i, C6151a aVar2) {
        C6151a aVar3;
        C6151a aVar4;
        int adapterCount = getAdapterCount();
        int clientHeight = getClientHeight();
        float f = clientHeight > 0 ? this.f23554v / clientHeight : 0.0f;
        if (aVar2 != null) {
            int i2 = aVar2.f23563b;
            if (i2 < aVar.f23563b) {
                float f2 = aVar2.f23566e + aVar2.f23565d + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= aVar.f23563b && i4 < this.f23543k.size()) {
                    C6151a aVar5 = this.f23543k.get(i4);
                    while (true) {
                        aVar4 = aVar5;
                        if (i3 <= aVar4.f23563b || i4 >= this.f23543k.size() - 1) {
                            break;
                        }
                        i4++;
                        aVar5 = this.f23543k.get(i4);
                    }
                    while (i3 < aVar4.f23563b) {
                        f2 += this.f23546n.getPageWidth(i3) + f;
                        i3++;
                    }
                    aVar4.f23566e = f2;
                    f2 += aVar4.f23565d + f;
                    i3++;
                }
            } else if (i2 > aVar.f23563b) {
                int size = this.f23543k.size() - 1;
                float f3 = aVar2.f23566e;
                while (true) {
                    i2--;
                    if (i2 < aVar.f23563b || size < 0) {
                        break;
                    }
                    C6151a aVar6 = this.f23543k.get(size);
                    while (true) {
                        aVar3 = aVar6;
                        if (i2 >= aVar3.f23563b || size <= 0) {
                            break;
                        }
                        size--;
                        aVar6 = this.f23543k.get(size);
                    }
                    while (i2 > aVar3.f23563b) {
                        f3 -= this.f23546n.getPageWidth(i2) + f;
                        i2--;
                    }
                    f3 -= aVar3.f23565d + f;
                    aVar3.f23566e = f3;
                }
            }
        }
        int size2 = this.f23543k.size();
        float f4 = aVar.f23566e;
        int i5 = aVar.f23563b - 1;
        this.f23492B = aVar.f23563b == 0 ? aVar.f23566e : -3.4028235E38f;
        int i6 = adapterCount - 1;
        this.f23493C = aVar.f23563b == i6 ? (aVar.f23566e + aVar.f23565d) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            C6151a aVar7 = this.f23543k.get(i7);
            while (i5 > aVar7.f23563b) {
                i5--;
                f4 -= this.f23546n.getPageWidth(i5) + f;
            }
            f4 -= aVar7.f23565d + f;
            aVar7.f23566e = f4;
            if (aVar7.f23563b == 0) {
                this.f23492B = f4;
            }
            i7--;
            i5--;
        }
        float f5 = aVar.f23566e + aVar.f23565d + f;
        int i8 = aVar.f23563b + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            C6151a aVar8 = this.f23543k.get(i9);
            while (i8 < aVar8.f23563b) {
                i8++;
                f5 += this.f23546n.getPageWidth(i8) + f;
            }
            if (aVar8.f23563b == i6) {
                this.f23493C = (aVar8.f23565d + f5) - 1.0f;
            }
            aVar8.f23566e = f5;
            f5 += aVar8.f23565d + f;
            i9++;
            i8++;
        }
        this.f23522ai = false;
    }

    /* renamed from: com.wasai.apk.view.viewpager.YViewPager$d */
    /* loaded from: classes2.dex */
    public static class C6154d extends AbsSavedState {
        public static final Parcelable.Creator<C6154d> CREATOR = ParcelableCompat.m24477a(new ParcelableCompatCreatorCallbacks<C6154d>() { // from class: com.wasai.apk.view.viewpager.YViewPager.d.1
            /* renamed from: b */
            public C6154d mo3353a(Parcel parcel, ClassLoader classLoader) {
                return new C6154d(parcel, classLoader);
            }

            /* renamed from: b */
            public C6154d[] mo3354a(int i) {
                return new C6154d[i];
            }
        });

        /* renamed from: a */
        int f23569a;

        /* renamed from: b */
        Parcelable f23570b;

        /* renamed from: c */
        ClassLoader f23571c;

        public C6154d(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f23569a);
            parcel.writeParcelable(this.f23570b, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f23569a + "}";
        }

        C6154d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f23569a = parcel.readInt();
            this.f23570b = parcel.readParcelable(classLoader);
            this.f23571c = classLoader;
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public Parcelable onSaveInstanceState() {
        C6154d dVar = new C6154d(super.onSaveInstanceState());
        dVar.f23569a = this.f23547o;
        PagerAdapter qVar = this.f23546n;
        if (qVar != null) {
            dVar.f23570b = qVar.saveState();
        }
        return dVar;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C6154d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C6154d dVar = (C6154d) parcelable;
        super.onRestoreInstanceState(dVar.m23825a());
        PagerAdapter qVar = this.f23546n;
        if (qVar != null) {
            qVar.restoreState(dVar.f23570b, dVar.f23571c);
            if (this.f23541g) {
                m3388b(dVar.f23569a, false, true);
            } else {
                m3410a(dVar.f23569a, false, true);
            }
        } else {
            this.f23548p = dVar.f23569a;
            this.f23549q = dVar.f23570b;
            this.f23550r = dVar.f23571c;
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        ViewPager.C0464c cVar = (ViewPager.C0464c) layoutParams;
        cVar.f2400a |= m3375c(view);
        if (!this.f23496F) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            super.addView(view, i, layoutParams);
        } else if (cVar == null || !cVar.f2400a) {
            addViewInLayout(view, i, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* renamed from: c */
    private static boolean m3375c(View view) {
        return view.getClass().getAnnotation(ViewPager.AbstractC0462a.class) != null;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f23496F) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: a */
    C6151a m3403a(View view) {
        for (int i = 0; i < this.f23543k.size(); i++) {
            C6151a aVar = this.f23543k.get(i);
            if (this.f23546n.isViewFromObject(view, aVar.f23562a)) {
                return aVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    C6151a m3384b(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return m3403a(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: c */
    C6151a m3378c(int i) {
        for (int i2 = 0; i2 < this.f23543k.size(); i2++) {
            C6151a aVar = this.f23543k.get(i2);
            if (aVar.f23563b == i) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f23521ah = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        ViewPager.C0464c cVar;
        int i3;
        int i4;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f23503M = Math.min(measuredWidth / 10, this.f23502L);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z2 = true;
            int i6 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || (cVar = (ViewPager.C0464c) childAt.getLayoutParams()) == null || !cVar.f2400a)) {
                int i7 = cVar.f2401b & 7;
                int i8 = cVar.f2401b & 112;
                boolean z3 = i8 == 48 || i8 == 80;
                if (!(i7 == 3 || i7 == 5)) {
                    z2 = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z3) {
                    i9 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
                    i6 = Integer.MIN_VALUE;
                } else {
                    i6 = z2 ? NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE : Integer.MIN_VALUE;
                }
                if (cVar.width == -2) {
                    i3 = paddingLeft;
                } else if (cVar.width != -1) {
                    i3 = cVar.width;
                    i9 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
                } else {
                    i3 = paddingLeft;
                    i9 = NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE;
                }
                if (cVar.height != -2) {
                    i4 = cVar.height != -1 ? cVar.height : measuredHeight;
                } else {
                    i4 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, i9), View.MeasureSpec.makeMeasureSpec(i4, i6));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        this.f23494D = View.MeasureSpec.makeMeasureSpec(paddingLeft, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        this.f23495E = View.MeasureSpec.makeMeasureSpec(measuredHeight, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        this.f23496F = true;
        if (this.f23541g) {
            m3397b();
            z = 0;
        } else {
            m3420a();
            z = 0;
        }
        this.f23496F = z;
        int childCount2 = getChildCount();
        for (int i10 = z; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8) {
                ViewPager.C0464c cVar2 = (ViewPager.C0464c) childAt2.getLayoutParams();
                if (!this.f23541g && (cVar2 == null || !cVar2.f2400a)) {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * m3406a(cVar2)), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), this.f23495E);
                } else if (this.f23541g && (cVar2 == null || !cVar2.f2400a)) {
                    childAt2.measure(this.f23494D, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * m3406a(cVar2)), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
                }
            }
        }
    }

    /* renamed from: a */
    void m3405a(ViewPager.C0464c cVar, String str, Object obj) {
        try {
            Field field = cVar.getClass().getField(str);
            field.setAccessible(true);
            field.set(cVar, obj);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f23541g && i2 != i4) {
            int i5 = this.f23554v;
            m3390b(i2, i4, i5, i5);
        } else if (!this.f23541g && i != i3) {
            int i6 = this.f23554v;
            m3412a(i, i3, i6, i6);
        }
    }

    /* renamed from: a */
    private void m3412a(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f23543k.isEmpty()) {
            C6151a c = m3378c(this.f23547o);
            int min = (int) ((c != null ? Math.min(c.f23566e, this.f23493C) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                m3398a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.f23551s.isFinished()) {
            this.f23551s.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
        }
    }

    /* renamed from: b */
    private void m3390b(int i, int i2, int i3, int i4) {
        if (i2 <= 0 || this.f23543k.isEmpty()) {
            C6151a c = m3378c(this.f23547o);
            int min = (int) ((c != null ? Math.min(c.f23566e, this.f23493C) : 0.0f) * ((i - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                m3380b(false);
                scrollTo(getScrollX(), min);
            }
        } else if (!this.f23551s.isFinished()) {
            this.f23551s.setFinalY(getCurrentItem() * getClientHeight());
        } else {
            scrollTo(getScrollX(), (int) ((getScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - getPaddingTop()) - getPaddingBottom()) + i3)));
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean z2;
        C6151a a;
        int i7;
        int i8;
        int i9;
        int i10;
        int childCount = getChildCount();
        int i11 = i3 - i;
        int i12 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i13 = paddingBottom;
        int i14 = 0;
        int i15 = paddingTop;
        int i16 = paddingLeft;
        int i17 = 0;
        while (true) {
            i5 = 8;
            if (i17 >= childCount) {
                break;
            }
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                ViewPager.C0464c cVar = (ViewPager.C0464c) childAt.getLayoutParams();
                if (cVar.f2400a) {
                    int i18 = cVar.f2401b & 7;
                    int i19 = cVar.f2401b & 112;
                    if (i18 == 1) {
                        i9 = Math.max((i11 - childAt.getMeasuredWidth()) / 2, i16);
                    } else if (i18 == 3) {
                        i16 = childAt.getMeasuredWidth() + i16;
                        i9 = i16;
                    } else if (i18 != 5) {
                        i9 = i16;
                    } else {
                        i9 = (i11 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i19 == 16) {
                        i10 = Math.max((i12 - childAt.getMeasuredHeight()) / 2, i15);
                    } else if (i19 == 48) {
                        i15 = childAt.getMeasuredHeight() + i15;
                        i10 = i15;
                    } else if (i19 != 80) {
                        i10 = i15;
                    } else {
                        i10 = (i12 - i13) - childAt.getMeasuredHeight();
                        i13 += childAt.getMeasuredHeight();
                    }
                    if (this.f23541g) {
                        i10 += scrollY;
                    } else {
                        i9 += scrollX;
                    }
                    childAt.layout(i9, i10, childAt.getMeasuredWidth() + i9, i10 + childAt.getMeasuredHeight());
                    i14++;
                }
            }
            i17++;
        }
        int i20 = (i11 - i16) - paddingRight;
        int i21 = (i12 - i15) - i13;
        int i22 = 0;
        while (i22 < childCount) {
            View childAt2 = getChildAt(i22);
            if (childAt2.getVisibility() != i5) {
                ViewPager.C0464c cVar2 = (ViewPager.C0464c) childAt2.getLayoutParams();
                if (cVar2.f2400a || (a = m3403a(childAt2)) == null) {
                    childCount = childCount;
                    i20 = i20;
                    paddingRight = paddingRight;
                    i14 = i14;
                } else {
                    float f = i20;
                    childCount = childCount;
                    int i23 = (int) (a.f23566e * f);
                    i20 = i20;
                    i14 = i14;
                    int i24 = (int) (i21 * a.f23566e);
                    int i25 = !this.f23541g ? i23 + i16 : i16;
                    int i26 = !this.f23541g ? i15 : i24 + i15;
                    if (m3386b(cVar2)) {
                        paddingRight = paddingRight;
                        m3405a(cVar2, "needsMeasure", (Object) false);
                        if (!this.f23541g) {
                            i8 = View.MeasureSpec.makeMeasureSpec((int) (f * m3406a(cVar2)), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                            i7 = View.MeasureSpec.makeMeasureSpec(i21, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                        } else {
                            i8 = View.MeasureSpec.makeMeasureSpec((int) (i11 * m3406a(cVar2)), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                            i7 = View.MeasureSpec.makeMeasureSpec((i21 - i15) - i13, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                        }
                        childAt2.measure(i8, i7);
                    } else {
                        paddingRight = paddingRight;
                    }
                    Log.v("YViewPager", "Positioning #" + i22 + " " + childAt2 + " f=" + a.f23562a + ":" + i25 + "," + i26 + " " + childAt2.getMeasuredWidth() + "x" + childAt2.getMeasuredHeight());
                    childAt2.layout(i25, i26, childAt2.getMeasuredWidth() + i25, childAt2.getMeasuredHeight() + i26);
                }
            } else {
                childCount = childCount;
                i20 = i20;
                paddingRight = paddingRight;
                i14 = i14;
            }
            i22++;
            i5 = 8;
        }
        if (!this.f23541g) {
            this.f23556x = i15;
            this.f23557y = i12 - i13;
            i6 = i14;
        } else {
            this.f23558z = i16;
            this.f23491A = i11 - paddingRight;
            i6 = i14;
        }
        this.f23524ak = i6;
        if (!this.f23541g || !this.f23521ah) {
            z2 = false;
            if (!this.f23541g && this.f23521ah) {
                m3411a(this.f23547o, false, 0, false);
            }
        } else {
            z2 = false;
            m3389b(this.f23547o, false, 0, false);
        }
        this.f23521ah = z2;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void computeScroll() {
        this.f23552t = true;
        if (!this.f23551s.isFinished() && this.f23551s.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f23551s.getCurrX();
            int currY = this.f23551s.getCurrY();
            if (!(scrollY == currY && scrollX == currX)) {
                scrollTo(currX, currY);
                if (!this.f23541g && !m3371d(currX)) {
                    this.f23551s.abortAnimation();
                    scrollTo(0, currY);
                } else if (this.f23541g && m3366e(currY)) {
                    this.f23551s.abortAnimation();
                    m3391b(currX, this.f23537c, this.f23538d);
                }
            }
            ViewCompat.m23675d(this);
        } else if (this.f23541g) {
            m3380b(true);
        } else {
            m3398a(true);
        }
    }

    /* renamed from: d */
    private boolean m3371d(int i) {
        if (this.f23543k.size() != 0) {
            C6151a f = m3365f();
            int clientWidth = getClientWidth();
            int i2 = this.f23554v;
            int i3 = clientWidth + i2;
            float f2 = clientWidth;
            int i4 = f.f23563b;
            float f3 = ((i / f2) - f.f23566e) / (f.f23565d + (i2 / f2));
            this.f23523aj = false;
            m3416a(i4, f3, (int) (i3 * f3));
            if (this.f23523aj) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f23521ah) {
            return false;
        } else {
            this.f23523aj = false;
            m3416a(0, 0.0f, 0);
            if (this.f23523aj) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    public void setDirection(int i) {
        if (i == 1 && this.f23541g) {
            this.f23541g = false;
        } else if (i == 0 && !this.f23541g) {
            this.f23541g = true;
        }
        requestLayout();
    }

    /* renamed from: e */
    private boolean m3366e(int i) {
        if (this.f23543k.size() != 0) {
            C6151a g = m3363g();
            int clientHeight = getClientHeight();
            int i2 = this.f23554v;
            int i3 = clientHeight + i2;
            float f = clientHeight;
            int i4 = g.f23563b;
            float f2 = ((i / f) - g.f23566e) / (g.f23565d + (i2 / f));
            this.f23523aj = false;
            m3393b(i4, f2, (int) (i3 * f2));
            if (this.f23523aj) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f23521ah) {
            return false;
        } else {
            this.f23523aj = false;
            m3393b(0, 0.0f, 0);
            if (this.f23523aj) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    /* renamed from: a */
    protected void m3416a(int i, float f, int i2) {
        if (this.f23524ak > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            int i3 = paddingRight;
            int i4 = paddingLeft;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                ViewPager.C0464c cVar = (ViewPager.C0464c) childAt.getLayoutParams();
                if (cVar.f2400a) {
                    int i6 = cVar.f2401b & 7;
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
        m3377c(i, f, i2);
        if (this.f23529ap != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((ViewPager.C0464c) childAt2.getLayoutParams()).f2400a) {
                    this.f23529ap.mo4507a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f23523aj = true;
    }

    /* renamed from: b */
    protected void m3393b(int i, float f, int i2) {
        if (this.f23524ak > 0) {
            int scrollY = getScrollY();
            int paddingTop = getPaddingTop();
            getPaddingBottom();
            int height = getHeight();
            int childCount = getChildCount();
            int i3 = paddingTop;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                ViewPager.C0464c cVar = (ViewPager.C0464c) childAt.getLayoutParams();
                if (cVar.f2400a) {
                    int i5 = cVar.f2401b & 112;
                    if (i5 == 16) {
                        i3 = Math.max((height - childAt.getMeasuredHeight()) / 2, i3);
                        i3 = i3;
                    } else if (i5 == 48) {
                        i3 = childAt.getHeight() + i3;
                    } else if (i5 != 80) {
                        i3 = i3;
                    } else {
                        i3 = (height - i3) - childAt.getMeasuredHeight();
                        i3 += childAt.getMeasuredHeight();
                    }
                    int top = (i3 + scrollY) - childAt.getTop();
                    if (top != 0) {
                        childAt.offsetTopAndBottom(top);
                    }
                }
            }
        }
        m3377c(i, f, i2);
        if (this.f23529ap != null) {
            int scrollY2 = getScrollY();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((ViewPager.C0464c) childAt2.getLayoutParams()).f2400a) {
                    this.f23529ap.mo4507a(childAt2, (childAt2.getTop() - scrollY2) / getClientHeight());
                }
            }
        }
        this.f23523aj = true;
    }

    /* renamed from: c */
    private void m3377c(int i, float f, int i2) {
        if (this.f23539e) {
            i %= this.f23546n.getCount();
        }
        ViewPager.AbstractC0467f fVar = this.f23526am;
        if (fVar != null) {
            fVar.onPageScrolled(i, f, i2);
        }
        List<ViewPager.AbstractC0467f> list = this.f23525al;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ViewPager.AbstractC0467f fVar2 = this.f23525al.get(i3);
                if (fVar2 != null) {
                    fVar2.onPageScrolled(i, f, i2);
                }
            }
        }
        ViewPager.AbstractC0467f fVar3 = this.f23527an;
        if (fVar3 != null) {
            fVar3.onPageScrolled(i, f, i2);
        }
    }

    /* renamed from: f */
    private void m3364f(int i) {
        if (this.f23539e) {
            i %= this.f23546n.getCount();
        }
        ViewPager.AbstractC0467f fVar = this.f23526am;
        if (fVar != null) {
            fVar.onPageSelected(i);
        }
        List<ViewPager.AbstractC0467f> list = this.f23525al;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.AbstractC0467f fVar2 = this.f23525al.get(i2);
                if (fVar2 != null) {
                    fVar2.onPageSelected(i);
                }
            }
        }
        ViewPager.AbstractC0467f fVar3 = this.f23527an;
        if (fVar3 != null) {
            fVar3.onPageSelected(i);
        }
    }

    /* renamed from: g */
    private void m3362g(int i) {
        ViewPager.AbstractC0467f fVar = this.f23526am;
        if (fVar != null) {
            fVar.onPageScrollStateChanged(i);
        }
        List<ViewPager.AbstractC0467f> list = this.f23525al;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewPager.AbstractC0467f fVar2 = this.f23525al.get(i2);
                if (fVar2 != null) {
                    fVar2.onPageScrollStateChanged(i);
                }
            }
        }
        ViewPager.AbstractC0467f fVar3 = this.f23527an;
        if (fVar3 != null) {
            fVar3.onPageScrollStateChanged(i);
        }
    }

    /* renamed from: a */
    private void m3398a(boolean z) {
        boolean z2 = this.f23534av == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f23551s.isFinished()) {
                this.f23551s.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f23551s.getCurrX();
                int currY = this.f23551s.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m3371d(currX);
                    }
                }
            }
        }
        this.f23498H = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f23543k.size(); i++) {
            C6151a aVar = this.f23543k.get(i);
            if (aVar.f23564c) {
                aVar.f23564c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m23686a(this, this.f23533au);
        } else {
            this.f23533au.run();
        }
    }

    /* renamed from: b */
    private void m3380b(boolean z) {
        boolean z2 = this.f23534av == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f23551s.isFinished()) {
                this.f23551s.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f23551s.getCurrX();
                int currY = this.f23551s.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currY != scrollY) {
                        m3366e(currY);
                    }
                }
            }
        }
        this.f23498H = false;
        boolean z3 = z2;
        for (int i = 0; i < this.f23543k.size(); i++) {
            C6151a aVar = this.f23543k.get(i);
            if (aVar.f23564c) {
                aVar.f23564c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.m23686a(this, this.f23533au);
        } else {
            this.f23533au.run();
        }
    }

    /* renamed from: a */
    private boolean m3418a(float f, float f2) {
        return (f < ((float) this.f23503M) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f23503M)) && f2 < 0.0f);
    }

    /* renamed from: b */
    private boolean m3395b(float f, float f2) {
        return (f < ((float) this.f23503M) && f2 > 0.0f) || (f > ((float) (getHeight() - this.f23503M)) && f2 < 0.0f);
    }

    /* renamed from: c */
    private void m3373c(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewCompat.m23696a(getChildAt(i), z ? 2 : 0, (Paint) null);
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        if (action == 3 || action == 1) {
            Log.v("YViewPager", "Intercept done!");
            m3367e();
            return false;
        }
        if (action != 0) {
            if (this.f23500J) {
                Log.v("YViewPager", "Intercept returning true!");
                return true;
            } else if (this.f23501K) {
                Log.v("YViewPager", "Intercept returning false!");
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f23507Q = x;
            this.f23505O = x;
            float y = motionEvent.getY();
            this.f23508R = y;
            this.f23506P = y;
            this.f23509S = motionEvent.getPointerId(0);
            this.f23501K = false;
            this.f23552t = true;
            this.f23551s.computeScrollOffset();
            if (this.f23541g || this.f23534av != 2 || Math.abs(this.f23551s.getFinalX() - this.f23551s.getCurrX()) <= this.f23514aa) {
                boolean z = this.f23541g;
                if (!z) {
                    m3398a(false);
                    this.f23500J = false;
                } else if (z && this.f23534av == 2 && Math.abs(this.f23551s.getFinalY() - this.f23551s.getCurrY()) > this.f23514aa) {
                    this.f23551s.abortAnimation();
                    this.f23498H = false;
                    if (this.f23541g) {
                        m3397b();
                    } else {
                        m3420a();
                    }
                    this.f23500J = true;
                    m3368d(true);
                    setScrollState(1);
                } else if (this.f23541g) {
                    m3380b(false);
                    this.f23500J = false;
                }
            } else {
                this.f23551s.abortAnimation();
                this.f23498H = false;
                if (this.f23541g) {
                    m3397b();
                } else {
                    m3420a();
                }
                this.f23500J = true;
                m3368d(true);
                setScrollState(1);
            }
            Log.v("YViewPager", "Down at " + this.f23505O + "," + this.f23506P + " mIsBeingDragged=" + this.f23500J + "mIsUnableToDrag=" + this.f23501K);
        } else if (action == 2) {
            int i = this.f23509S;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - (this.f23541g ? this.f23507Q : this.f23505O);
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float f2 = y2 - (this.f23541g ? this.f23506P : this.f23508R);
                float abs2 = Math.abs(f2);
                Log.v("YViewPager", "mLastMotionY:" + this.f23506P + "       x=" + x2 + "       y=" + y2 + "       xDiff=" + abs + "       yDiff=" + abs2);
                if (!this.f23541g && f != 0.0f && !m3418a(this.f23505O, f) && m3402a(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f23505O = x2;
                    this.f23506P = y2;
                    this.f23501K = true;
                    return false;
                } else if (!this.f23541g || f2 == 0.0f || !m3395b(this.f23506P, f2) || !m3383b(this, false, (int) f2, (int) x2, (int) y2)) {
                    if (!this.f23541g && abs > this.f23504N && abs * 0.5f > abs2) {
                        this.f23500J = true;
                        m3368d(true);
                        setScrollState(1);
                        this.f23505O = f > 0.0f ? this.f23507Q + this.f23504N : this.f23507Q - this.f23504N;
                        this.f23506P = y2;
                        setScrollingCacheEnabled(true);
                    } else if (!this.f23541g && abs2 > this.f23504N) {
                        this.f23501K = true;
                    } else if (this.f23541g && abs2 > this.f23504N && abs2 * 0.5f > abs && !m3383b(this, false, (int) f2, (int) x2, (int) y2)) {
                        this.f23500J = true;
                        m3368d(true);
                        setScrollState(1);
                        this.f23506P = f2 > 0.0f ? this.f23508R + this.f23504N : this.f23508R - this.f23504N;
                        this.f23505O = x2;
                        setScrollingCacheEnabled(true);
                    } else if (this.f23541g && abs > this.f23504N) {
                        this.f23501K = true;
                    }
                    if (this.f23500J) {
                        if (this.f23541g && m3396b(y2)) {
                            ViewCompat.m23675d(this);
                        } else if (!this.f23541g && m3419a(x2)) {
                            ViewCompat.m23675d(this);
                        }
                    }
                } else {
                    this.f23505O = x2;
                    this.f23506P = y2;
                    this.f23501K = true;
                    Log.v("YViewPager", "Intercept returning false! Vertical");
                    return false;
                }
            }
        } else if (action == 6) {
            if (!this.f23541g) {
                m3404a(motionEvent);
            } else {
                m3385b(motionEvent);
            }
        }
        if (this.f23510T == null) {
            this.f23510T = VelocityTracker.obtain();
        }
        this.f23510T.addMovement(motionEvent);
        Log.d("YViewPager", "onInterceptTouchEvent: " + this.f23500J);
        return this.f23500J;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f23515ab) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.f23546n == null || getAdapterCount() == 0) {
            return false;
        }
        if (this.f23510T == null) {
            this.f23510T = VelocityTracker.obtain();
        }
        this.f23510T.addMovement(motionEvent);
        switch (motionEvent.getAction()) {
            case 0:
                this.f23551s.abortAnimation();
                this.f23498H = false;
                if (this.f23541g) {
                    m3397b();
                } else {
                    m3420a();
                }
                float x = motionEvent.getX();
                this.f23507Q = x;
                this.f23505O = x;
                float y = motionEvent.getY();
                this.f23508R = y;
                this.f23506P = y;
                this.f23509S = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.f23500J) {
                    VelocityTracker velocityTracker = this.f23510T;
                    velocityTracker.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f23512V);
                    int a = (int) VelocityTrackerCompat.m23707a(velocityTracker, this.f23509S);
                    int b = (int) VelocityTrackerCompat.m23706b(velocityTracker, this.f23509S);
                    this.f23538d = b;
                    this.f23498H = true;
                    int clientWidth = getClientWidth();
                    int clientHeight = getClientHeight();
                    int scrollX = getScrollX();
                    int scrollY = getScrollY();
                    C6151a f = m3365f();
                    C6151a g = m3363g();
                    int i = this.f23554v;
                    float f2 = clientWidth;
                    float f3 = clientHeight;
                    int i2 = f.f23563b;
                    int i3 = g.f23563b;
                    float f4 = ((scrollX / f2) - f.f23566e) / (f.f23565d + (i / f2));
                    float f5 = ((scrollY / f3) - g.f23566e) / (g.f23565d + (i / f3));
                    int findPointerIndex = motionEvent.findPointerIndex(this.f23509S);
                    int b2 = this.f23541g ? m3392b(i3, f5, b, (int) (motionEvent.getY(findPointerIndex) - this.f23508R)) : m3415a(i2, f4, a, (int) (motionEvent.getX(findPointerIndex) - this.f23507Q));
                    if (!this.f23541g) {
                        m3409a(b2, true, true, a);
                    } else {
                        m3387b(b2, true, true, b);
                    }
                    z = m3367e();
                    break;
                }
                break;
            case 2:
                if (!this.f23500J) {
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.f23509S);
                    if (findPointerIndex2 == -1) {
                        z = m3367e();
                        break;
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex2);
                        float abs = Math.abs(x2 - this.f23505O);
                        float y2 = motionEvent.getY(findPointerIndex2);
                        float abs2 = Math.abs(y2 - this.f23506P);
                        if (!this.f23541g && abs > this.f23504N && abs > abs2) {
                            this.f23500J = true;
                            m3368d(true);
                            float f6 = this.f23507Q;
                            this.f23505O = x2 - f6 > 0.0f ? f6 + this.f23504N : f6 - this.f23504N;
                            this.f23506P = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        } else if (this.f23541g && abs2 > this.f23504N && abs2 > abs) {
                            this.f23500J = true;
                            m3368d(true);
                            float f7 = this.f23508R;
                            this.f23506P = y2 - f7 > 0.0f ? f7 + this.f23504N : f7 - this.f23504N;
                            this.f23505O = x2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.f23541g || !this.f23500J) {
                    if (this.f23541g && this.f23500J) {
                        z = false | m3396b(motionEvent.getY(motionEvent.findPointerIndex(this.f23509S)));
                        break;
                    }
                } else {
                    z = false | m3419a(motionEvent.getX(motionEvent.findPointerIndex(this.f23509S)));
                    break;
                }
                break;
            case 3:
                if (!this.f23541g && this.f23500J) {
                    m3411a(this.f23547o, true, 0, false);
                } else if (this.f23541g && this.f23500J) {
                    m3389b(this.f23547o, true, 0, false);
                }
                z = m3367e();
                break;
            case 5:
                int a2 = MotionEventCompat.m23733a(motionEvent);
                float x3 = motionEvent.getX(a2);
                float y3 = motionEvent.getY(a2);
                if (!this.f23541g) {
                    this.f23505O = x3;
                } else {
                    this.f23506P = y3;
                }
                this.f23509S = motionEvent.getPointerId(a2);
                break;
            case 6:
                if (this.f23541g) {
                    m3385b(motionEvent);
                    this.f23506P = motionEvent.getY(motionEvent.findPointerIndex(this.f23509S));
                    break;
                } else {
                    m3404a(motionEvent);
                    this.f23505O = motionEvent.getX(motionEvent.findPointerIndex(this.f23509S));
                    break;
                }
        }
        if (z) {
            ViewCompat.m23675d(this);
        }
        return true;
    }

    /* renamed from: e */
    private boolean m3367e() {
        this.f23509S = -1;
        m3361h();
        return this.f23541g ? this.f23519af.isFinished() | this.f23520ag.isFinished() : this.f23517ad.isFinished() || this.f23518ae.isFinished();
    }

    /* renamed from: d */
    private void m3368d(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: a */
    private boolean m3419a(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f23505O - f;
        this.f23505O = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f23492B * clientWidth;
        float f4 = this.f23493C * clientWidth;
        boolean z3 = false;
        C6151a aVar = this.f23543k.get(0);
        ArrayList<C6151a> arrayList = this.f23543k;
        C6151a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f23563b != 0) {
            f3 = aVar.f23566e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f23563b != getAdapterCount() - 1) {
            f4 = aVar2.f23566e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f23517ad.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f23518ae.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f23505O += scrollX - i;
        scrollTo(i, getScrollY());
        m3371d(i);
        return z3;
    }

    /* renamed from: b */
    private boolean m3396b(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f23506P - f;
        this.f23506P = f;
        float scrollY = getScrollY() + f2;
        float clientHeight = getClientHeight();
        float f3 = this.f23492B * clientHeight;
        float f4 = this.f23493C * clientHeight;
        boolean z3 = false;
        C6151a aVar = this.f23543k.get(0);
        ArrayList<C6151a> arrayList = this.f23543k;
        C6151a aVar2 = arrayList.get(arrayList.size() - 1);
        if (aVar.f23563b != 0) {
            f3 = aVar.f23566e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (aVar2.f23563b != getAdapterCount() - 1) {
            f4 = aVar2.f23566e * clientHeight;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollY < f3) {
            if (z) {
                this.f23519af.onPull(Math.abs(f3 - scrollY) / clientHeight);
                z3 = true;
            }
            scrollY = f3;
        } else if (scrollY > f4) {
            if (z2) {
                this.f23520ag.onPull(Math.abs(scrollY - f4) / clientHeight);
                z3 = true;
            }
            scrollY = f4;
        }
        int i = (int) scrollY;
        this.f23506P += scrollY - i;
        scrollTo(getScrollX(), i);
        m3366e(i);
        return z3;
    }

    /* renamed from: f */
    private C6151a m3365f() {
        int i;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.f23554v / clientWidth : 0.0f;
        C6151a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f23543k.size()) {
            C6151a aVar2 = this.f23543k.get(i2);
            if (!z && aVar2.f23563b != (i = i3 + 1)) {
                aVar2 = this.f23544l;
                aVar2.f23566e = f2 + f3 + f;
                aVar2.f23563b = i;
                aVar2.f23565d = this.f23546n.getPageWidth(aVar2.f23563b);
                i2--;
            }
            f2 = aVar2.f23566e;
            float f4 = aVar2.f23565d + f2 + f;
            if (!z && scrollX < f2) {
                return aVar;
            }
            if (scrollX < f4 || i2 == this.f23543k.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f23563b;
            f3 = aVar2.f23565d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: g */
    private C6151a m3363g() {
        int i;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f = clientHeight > 0 ? this.f23554v / clientHeight : 0.0f;
        C6151a aVar = null;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (i2 < this.f23543k.size()) {
            C6151a aVar2 = this.f23543k.get(i2);
            if (!z && aVar2.f23563b != (i = i3 + 1)) {
                aVar2 = this.f23544l;
                aVar2.f23566e = f2 + f3 + f;
                aVar2.f23563b = i;
                aVar2.f23565d = this.f23546n.getPageWidth(aVar2.f23563b);
                i2--;
            }
            f2 = aVar2.f23566e;
            float f4 = aVar2.f23565d + f2 + f;
            if (!z && scrollY < f2) {
                return aVar;
            }
            if (scrollY < f4 || i2 == this.f23543k.size() - 1) {
                return aVar2;
            }
            i3 = aVar2.f23563b;
            f3 = aVar2.f23565d;
            i2++;
            aVar = aVar2;
            z = false;
        }
        return aVar;
    }

    /* renamed from: a */
    private int m3415a(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f23513W || Math.abs(i2) <= this.f23511U) {
            i += (int) (f + (i >= this.f23547o ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f23543k.size() <= 0) {
            return i;
        }
        ArrayList<C6151a> arrayList = this.f23543k;
        return Math.max(this.f23543k.get(0).f23563b, Math.min(i, arrayList.get(arrayList.size() - 1).f23563b));
    }

    /* renamed from: b */
    private int m3392b(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f23513W || Math.abs(i2) <= this.f23511U) {
            i += (int) (f + (i >= this.f23547o ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f23543k.size() <= 0) {
            return i;
        }
        ArrayList<C6151a> arrayList = this.f23543k;
        return Math.max(this.f23543k.get(0).f23563b, Math.min(i, arrayList.get(arrayList.size() - 1).f23563b));
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && this.f23546n != null && getAdapterCount() > 1)) {
            if (!this.f23541g && !this.f23517ad.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f23492B * width);
                this.f23517ad.setSize(height, width);
                z = false | this.f23517ad.draw(canvas);
                canvas.restoreToCount(save);
            } else if (this.f23541g && !this.f23519af.isFinished()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.f23492B * height2);
                this.f23519af.setSize(width2, height2);
                z = false | this.f23519af.draw(canvas);
                canvas.restoreToCount(save2);
            }
            if (!this.f23541g && !this.f23518ae.isFinished()) {
                int save3 = canvas.save();
                int width3 = getWidth();
                int height3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f23493C + 1.0f)) * width3);
                this.f23518ae.setSize(height3, width3);
                z |= this.f23518ae.draw(canvas);
                canvas.restoreToCount(save3);
            } else if (this.f23541g && !this.f23520ag.isFinished()) {
                int save4 = canvas.save();
                int width4 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int height4 = getHeight();
                canvas.rotate(180.0f, width4, 0.0f);
                canvas.translate(width4 - getPaddingLeft(), (-(this.f23493C + 1.0f)) * height4);
                this.f23520ag.setSize(width4, height4);
                z |= this.f23520ag.draw(canvas);
                canvas.restoreToCount(save4);
            }
        } else {
            boolean z2 = this.f23541g;
            if (!z2) {
                this.f23517ad.finish();
                this.f23518ae.finish();
            } else if (z2) {
                this.f23519af.finish();
                this.f23520ag.finish();
            }
        }
        if (z) {
            ViewCompat.m23675d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.f23554v > 0 && this.f23555w != null && this.f23543k.size() > 0 && this.f23546n != null) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int width = getWidth();
            int height = getHeight();
            int i = this.f23554v;
            float f2 = width;
            float f3 = i / f2;
            float f4 = height;
            float f5 = i / f4;
            C6151a aVar = this.f23543k.get(0);
            float f6 = aVar.f23566e;
            int size = this.f23543k.size();
            int i2 = aVar.f23563b;
            int i3 = this.f23543k.get(size - 1).f23563b;
            int i4 = 0;
            while (i2 < i3) {
                while (i2 > aVar.f23563b && i4 < size) {
                    i4++;
                    aVar = this.f23543k.get(i4);
                }
                if (this.f23541g || i2 != aVar.f23563b) {
                    boolean z = this.f23541g;
                    if (!z) {
                        float pageWidth = this.f23546n.getPageWidth(i2);
                        f = (f6 + pageWidth) * f2;
                        f6 += pageWidth + f3;
                        f3 = f3;
                    } else if (!z || i2 != aVar.f23563b) {
                        f3 = f3;
                        if (this.f23541g) {
                            float pageWidth2 = this.f23546n.getPageWidth(i2);
                            f = (f6 + pageWidth2) * f4;
                            f6 += pageWidth2 + f5;
                        } else {
                            f = 0.0f;
                        }
                    } else {
                        f = (aVar.f23566e + aVar.f23565d) * f4;
                        f3 = f3;
                        f6 = aVar.f23566e + aVar.f23565d + f5;
                    }
                } else {
                    f = (aVar.f23566e + aVar.f23565d) * f2;
                    f6 = aVar.f23566e + aVar.f23565d + f3;
                    f3 = f3;
                }
                if (this.f23541g || f + this.f23554v <= scrollX) {
                    f5 = f5;
                    f2 = f2;
                    f4 = f4;
                    if (this.f23541g && f + this.f23554v > scrollY) {
                        this.f23555w.setBounds(Math.round(f), this.f23556x, Math.round(f + this.f23554v), this.f23491A);
                        this.f23555w.draw(canvas);
                    }
                } else {
                    f5 = f5;
                    f2 = f2;
                    f4 = f4;
                    this.f23555w.setBounds(Math.round(f), this.f23556x, Math.round(f + this.f23554v), this.f23557y);
                    this.f23555w.draw(canvas);
                }
                if (!this.f23541g && f > scrollX + width) {
                    return;
                }
                if (!this.f23541g || f <= scrollY + height) {
                    i2++;
                    i3 = i3;
                    i4 = i4;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.support.p025v4.view.ViewPager
    public boolean beginFakeDrag() {
        if (this.f23500J) {
            return false;
        }
        this.f23515ab = true;
        setScrollState(1);
        this.f23505O = 0.0f;
        this.f23507Q = 0.0f;
        VelocityTracker velocityTracker = this.f23510T;
        if (velocityTracker == null) {
            this.f23510T = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.f23510T.addMovement(obtain);
        obtain.recycle();
        this.f23516ac = uptimeMillis;
        return true;
    }

    @Override // android.support.p025v4.view.ViewPager
    public boolean isFakeDragging() {
        return this.f23515ab;
    }

    /* renamed from: a */
    private void m3404a(MotionEvent motionEvent) {
        int a = MotionEventCompat.m23733a(motionEvent);
        if (motionEvent.getPointerId(a) == this.f23509S) {
            int i = a == 0 ? 1 : 0;
            this.f23505O = motionEvent.getX(i);
            this.f23509S = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f23510T;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: b */
    private void m3385b(MotionEvent motionEvent) {
        int a = MotionEventCompat.m23733a(motionEvent);
        if (motionEvent.getPointerId(a) == this.f23509S) {
            int i = a == 0 ? 1 : 0;
            this.f23506P = motionEvent.getY(i);
            this.f23509S = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f23510T;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: h */
    private void m3361h() {
        this.f23500J = false;
        this.f23501K = false;
        VelocityTracker velocityTracker = this.f23510T;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f23510T = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f23497G != z) {
            this.f23497G = z;
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f23546n == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f23492B)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f23493C));
    }

    /* renamed from: a */
    protected boolean m3402a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m3402a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.m23699a(view, -i);
    }

    /* renamed from: b */
    protected boolean m3383b(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof AppBarLayout) {
                    AppBarLayout appBarLayout = (AppBarLayout) childAt;
                    return i < 0 ? Math.abs(appBarLayout.getTop()) < appBarLayout.getTotalScrollRange() : appBarLayout.getTop() < 0;
                } else if (m3383b(childAt, true, i, (i2 + scrollX) - childAt.getLeft(), (i3 + scrollY) - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollVertically(-i);
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.support.p025v4.view.ViewPager
    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 21:
                        return arrowScroll(17);
                    case 22:
                        return arrowScroll(66);
                }
            } else if (Build.VERSION.SDK_INT >= 11) {
                if (keyEvent.hasNoModifiers()) {
                    return arrowScroll(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return arrowScroll(1);
                }
            }
        }
        return false;
    }

    @Override // android.support.p025v4.view.ViewPager
    public boolean arrowScroll(int i) {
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
                    Log.e("YViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i);
        if (findNextFocus == null || findNextFocus == view) {
            if (i == 17 || i == 1) {
                z2 = pageLeft();
            } else if (i == 66 || i == 2) {
                z2 = pageRight();
            }
        } else if (i == 17) {
            int i2 = m3407a(this.f23545m, findNextFocus).left;
            int i3 = m3407a(this.f23545m, view).left;
            if (view == null || i2 < i3) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = pageLeft();
            }
        } else if (i == 66) {
            int i4 = m3407a(this.f23545m, findNextFocus).left;
            int i5 = m3407a(this.f23545m, view).left;
            if (view == null || i4 > i5) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = pageRight();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return z2;
    }

    /* renamed from: a */
    private Rect m3407a(Rect rect, View view) {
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

    boolean pageLeft() {
        int i = this.f23547o;
        if (i <= 0) {
            return false;
        }
        setCurrentItem(i - 1, true);
        return true;
    }

    boolean pageRight() {
        if (this.f23546n == null || this.f23547o >= getAdapterCount() - 1) {
            return false;
        }
        setCurrentItem(this.f23547o + 1, true);
        return true;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C6151a a;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (a = m3403a(childAt)) != null && a.f23563b == this.f23547o) {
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

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C6151a a;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m3403a(childAt)) != null && a.f23563b == this.f23547o) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C6151a a;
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
            if (childAt.getVisibility() == 0 && (a = m3403a(childAt)) != null && a.f23563b == this.f23547o && childAt.requestFocus(i, rect)) {
                return true;
            }
            i3 += i2;
        }
        return false;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.View
    @SuppressLint({"WrongConstant"})
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C6151a a;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (a = m3403a(childAt)) != null && a.f23563b == this.f23547o && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewPager.C0464c();
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ViewPager.C0464c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.support.p025v4.view.ViewPager, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewPager.C0464c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.viewpager.YViewPager$b */
    /* loaded from: classes2.dex */
    public class C6152b extends AccessibilityDelegateCompat {
        C6152b() {
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3356a(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3356a(view, accessibilityEvent);
            accessibilityEvent.setClassName(YViewPager.class.getName());
            AccessibilityRecordCompat a = AccessibilityEventCompat.m23821a(accessibilityEvent);
            a.m23776a(m3355b());
            if (accessibilityEvent.getEventType() == 4096 && YViewPager.this.f23546n != null) {
                a.m23778a(YViewPager.this.getAdapterCount());
                a.m23775b(YViewPager.this.f23547o);
                a.m23773c(YViewPager.this.f23547o);
            }
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo3357a(View view, AccessibilityNodeInfoCompat cVar) {
            super.mo3357a(view, cVar);
            cVar.m23810a((CharSequence) YViewPager.class.getName());
            cVar.m23801c(m3355b());
            if (YViewPager.this.canScrollHorizontally(1)) {
                cVar.m23814a(4096);
            }
            if (YViewPager.this.canScrollHorizontally(-1)) {
                cVar.m23814a(8192);
            }
        }

        @Override // android.support.p025v4.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo3358a(View view, int i, Bundle bundle) {
            if (super.mo3358a(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !YViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                YViewPager yViewPager = YViewPager.this;
                yViewPager.setCurrentItem(yViewPager.f23547o - 1);
                return true;
            } else if (!YViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                YViewPager yViewPager2 = YViewPager.this;
                yViewPager2.setCurrentItem(yViewPager2.f23547o + 1);
                return true;
            }
        }

        /* renamed from: b */
        private boolean m3355b() {
            return YViewPager.this.f23546n != null && YViewPager.this.getAdapterCount() > 1;
        }
    }

    /* renamed from: com.wasai.apk.view.viewpager.YViewPager$c */
    /* loaded from: classes2.dex */
    private class C6153c extends DataSetObserver {
        private C6153c() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            YViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            YViewPager.this.dataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.viewpager.YViewPager$e */
    /* loaded from: classes2.dex */
    public static class C6156e implements Comparator<View> {
        C6156e() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            ViewPager.C0464c cVar = (ViewPager.C0464c) view.getLayoutParams();
            ViewPager.C0464c cVar2 = (ViewPager.C0464c) view2.getLayoutParams();
            if (cVar.f2400a != cVar2.f2400a) {
                return cVar.f2400a ? 1 : -1;
            }
            return YViewPager.m3376c(cVar) - YViewPager.m3376c(cVar2);
        }
    }
}
