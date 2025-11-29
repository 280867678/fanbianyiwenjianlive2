package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.Resources;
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
import androidx.core.content.C0464b;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: a */
    static final int[] f4065a = {16842931};

    /* renamed from: b */
    private static final Comparator<C0824f> f4066b = new C0819a();

    /* renamed from: c */
    private static final Interpolator f4067c = new animationInterpolatorC0820b();

    /* renamed from: d */
    private static final C0833n f4068d = new C0833n();

    /* renamed from: A */
    private boolean f4069A;

    /* renamed from: C */
    private boolean f4071C;

    /* renamed from: D */
    private boolean f4072D;

    /* renamed from: G */
    private int f4073G;

    /* renamed from: H */
    private int f4074H;

    /* renamed from: I */
    private int f4075I;

    /* renamed from: J */
    private float f4076J;

    /* renamed from: K */
    private float f4077K;

    /* renamed from: L */
    private float f4078L;

    /* renamed from: M */
    private float f4079M;

    /* renamed from: O */
    private VelocityTracker f4081O;

    /* renamed from: P */
    private int f4082P;

    /* renamed from: Q */
    private int f4083Q;

    /* renamed from: R */
    private int f4084R;

    /* renamed from: S */
    private int f4085S;

    /* renamed from: T */
    private boolean f4086T;

    /* renamed from: U */
    private EdgeEffect f4087U;

    /* renamed from: V */
    private EdgeEffect f4088V;

    /* renamed from: b0 */
    private boolean f4091b0;

    /* renamed from: c0 */
    private int f4092c0;

    /* renamed from: d0 */
    private List<AbstractC0828j> f4093d0;

    /* renamed from: e */
    private int f4094e;

    /* renamed from: e0 */
    private AbstractC0828j f4095e0;

    /* renamed from: f0 */
    private AbstractC0828j f4097f0;

    /* renamed from: g0 */
    private List<AbstractC0827i> f4099g0;

    /* renamed from: h0 */
    private AbstractC0829k f4101h0;

    /* renamed from: i */
    AbstractC0834a f4102i;

    /* renamed from: i0 */
    private int f4103i0;

    /* renamed from: j */
    int f4104j;

    /* renamed from: j0 */
    private int f4105j0;

    /* renamed from: k0 */
    private ArrayList<View> f4107k0;

    /* renamed from: n */
    private Scroller f4112n;

    /* renamed from: o */
    private boolean f4113o;

    /* renamed from: p */
    private C0830l f4114p;

    /* renamed from: q */
    private int f4115q;

    /* renamed from: r */
    private Drawable f4116r;

    /* renamed from: s */
    private int f4117s;

    /* renamed from: t */
    private int f4118t;

    /* renamed from: w */
    private int f4121w;

    /* renamed from: x */
    private int f4122x;

    /* renamed from: y */
    private boolean f4123y;

    /* renamed from: z */
    private boolean f4124z;

    /* renamed from: f */
    private final ArrayList<C0824f> f4096f = new ArrayList<>();

    /* renamed from: g */
    private final C0824f f4098g = new C0824f();

    /* renamed from: h */
    private final Rect f4100h = new Rect();

    /* renamed from: k */
    private int f4106k = -1;

    /* renamed from: l */
    private Parcelable f4108l = null;

    /* renamed from: m */
    private ClassLoader f4110m = null;

    /* renamed from: u */
    private float f4119u = -3.4028235E38f;

    /* renamed from: v */
    private float f4120v = Float.MAX_VALUE;

    /* renamed from: B */
    private int f4070B = 1;

    /* renamed from: N */
    private int f4080N = -1;

    /* renamed from: W */
    private boolean f4089W = true;

    /* renamed from: a0 */
    private boolean f4090a0 = false;

    /* renamed from: l0 */
    private final Runnable f4109l0 = new RunnableC0821c();

    /* renamed from: m0 */
    private int f4111m0 = 0;

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    static class C0819a implements Comparator<C0824f> {
        C0819a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0824f c0824f, C0824f c0824f2) {
            return c0824f.f4129b - c0824f2.f4129b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    /* loaded from: classes.dex */
    static class animationInterpolatorC0820b implements Interpolator {
        animationInterpolatorC0820b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    /* loaded from: classes.dex */
    public class RunnableC0821c implements Runnable {
        RunnableC0821c() {
            ViewPager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m22887E();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public class C0822d implements AbstractC1144q {

        /* renamed from: a */
        private final Rect f4126a = new Rect();

        C0822d() {
            ViewPager.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            C1102e0 m21557Z = C1150w.m21557Z(view, c1102e0);
            if (m21557Z.m21784m()) {
                return m21557Z;
            }
            Rect rect = this.f4126a;
            rect.left = m21557Z.m21791f();
            rect.top = m21557Z.m21789h();
            rect.right = m21557Z.m21790g();
            rect.bottom = m21557Z.m21792e();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1102e0 m21542h = C1150w.m21542h(ViewPager.this.getChildAt(i), m21557Z);
                rect.left = Math.min(m21542h.m21791f(), rect.left);
                rect.top = Math.min(m21542h.m21789h(), rect.top);
                rect.right = Math.min(m21542h.m21790g(), rect.right);
                rect.bottom = Math.min(m21542h.m21792e(), rect.bottom);
            }
            return m21557Z.m21783n(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public @interface AbstractC0823e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    public static class C0824f {

        /* renamed from: a */
        Object f4128a;

        /* renamed from: b */
        int f4129b;

        /* renamed from: c */
        boolean f4130c;

        /* renamed from: d */
        float f4131d;

        /* renamed from: e */
        float f4132e;

        C0824f() {
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C0825g extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f4133a;

        /* renamed from: b */
        public int f4134b;

        /* renamed from: c */
        float f4135c = 0.0f;

        /* renamed from: d */
        boolean f4136d;

        /* renamed from: e */
        int f4137e;

        /* renamed from: f */
        int f4138f;

        public C0825g() {
            super(-1, -1);
        }

        public C0825g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f4065a);
            this.f4134b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public class C0826h extends C1083a {
        C0826h() {
            ViewPager.this = r1;
        }

        /* renamed from: n */
        private boolean m22846n() {
            AbstractC0834a abstractC0834a = ViewPager.this.f4102i;
            return abstractC0834a != null && abstractC0834a.mo4847e() > 1;
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: f */
        public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC0834a abstractC0834a;
            super.mo9484f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m22846n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC0834a = ViewPager.this.f4102i) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC0834a.mo4847e());
            accessibilityEvent.setFromIndex(ViewPager.this.f4104j);
            accessibilityEvent.setToIndex(ViewPager.this.f4104j);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21715c0(ViewPager.class.getName());
            c1116c.m21671y0(m22846n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c1116c.m21720a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c1116c.m21720a(8192);
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: j */
        public boolean mo8992j(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.mo8992j(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.f4104j - 1;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                viewPager = ViewPager.this;
                i2 = viewPager.f4104j + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    /* loaded from: classes.dex */
    public interface AbstractC0827i {
        /* renamed from: b */
        void mo8885b(ViewPager viewPager, AbstractC0834a abstractC0834a, AbstractC0834a abstractC0834a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    /* loaded from: classes.dex */
    public interface AbstractC0828j {
        /* renamed from: a */
        void mo4875a(int i, float f, int i2);

        /* renamed from: c */
        void mo4874c(int i);

        /* renamed from: d */
        void mo4873d(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    /* loaded from: classes.dex */
    public interface AbstractC0829k {
        /* renamed from: a */
        void mo4835a(View view, float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    /* loaded from: classes.dex */
    public class C0830l extends DataSetObserver {
        C0830l() {
            ViewPager.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m22866h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m22866h();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$m */
    /* loaded from: classes.dex */
    public static class C0831m extends AbstractC1171a {
        public static final Parcelable.Creator<C0831m> CREATOR = new C0832a();

        /* renamed from: c */
        int f4141c;

        /* renamed from: d */
        Parcelable f4142d;

        /* renamed from: e */
        ClassLoader f4143e;

        /* renamed from: androidx.viewpager.widget.ViewPager$m$a */
        /* loaded from: classes.dex */
        static class C0832a implements Parcelable.ClassLoaderCreator<C0831m> {
            C0832a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0831m createFromParcel(Parcel parcel) {
                return new C0831m(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0831m createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0831m(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0831m[] newArray(int i) {
                return new C0831m[i];
            }
        }

        C0831m(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? C0831m.class.getClassLoader() : classLoader;
            this.f4141c = parcel.readInt();
            this.f4142d = parcel.readParcelable(classLoader);
            this.f4143e = classLoader;
        }

        public C0831m(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4141c + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4141c);
            parcel.writeParcelable(this.f4142d, i);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$n */
    /* loaded from: classes.dex */
    public static class C0833n implements Comparator<View> {
        C0833n() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            C0825g c0825g = (C0825g) view.getLayoutParams();
            C0825g c0825g2 = (C0825g) view2.getLayoutParams();
            boolean z = c0825g.f4133a;
            return z != c0825g2.f4133a ? z ? 1 : -1 : c0825g.f4137e - c0825g2.f4137e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        m22852v();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22852v();
    }

    /* renamed from: C */
    private boolean m22889C(int i) {
        if (this.f4096f.size() == 0) {
            if (this.f4089W) {
                return false;
            }
            this.f4091b0 = false;
            m22849y(0, 0.0f, 0);
            if (!this.f4091b0) {
                throw new IllegalStateException("onPageScrolled did not call superclass implementation");
            }
            return false;
        }
        C0824f m22854t = m22854t();
        int clientWidth = getClientWidth();
        int i2 = this.f4115q;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = m22854t.f4129b;
        float f2 = ((i / f) - m22854t.f4132e) / (m22854t.f4131d + (i2 / f));
        this.f4091b0 = false;
        m22849y(i4, f2, (int) (i3 * f2));
        if (!this.f4091b0) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        return true;
    }

    /* renamed from: D */
    private boolean m22888D(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f4076J - f;
        this.f4076J = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f4119u * clientWidth;
        float f4 = this.f4120v * clientWidth;
        boolean z3 = false;
        C0824f c0824f = this.f4096f.get(0);
        ArrayList<C0824f> arrayList = this.f4096f;
        C0824f c0824f2 = arrayList.get(arrayList.size() - 1);
        if (c0824f.f4129b != 0) {
            f3 = c0824f.f4132e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c0824f2.f4129b != this.f4102i.mo4847e() - 1) {
            f4 = c0824f2.f4132e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f4087U.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f4088V.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f4076J += scrollX - i;
        scrollTo(i, getScrollY());
        m22889C(i);
        return z3;
    }

    /* renamed from: G */
    private void m22885G(int i, int i2, int i3, int i4) {
        int min;
        if (i2 <= 0 || this.f4096f.isEmpty()) {
            C0824f m22853u = m22853u(this.f4104j);
            min = (int) ((m22853u != null ? Math.min(m22853u.f4132e, this.f4120v) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min == getScrollX()) {
                return;
            }
            m22867g(false);
        } else if (!this.f4112n.isFinished()) {
            this.f4112n.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        }
        scrollTo(min, getScrollY());
    }

    /* renamed from: H */
    private void m22884H() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0825g) getChildAt(i).getLayoutParams()).f4133a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: K */
    private void m22881K(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: L */
    private boolean m22880L() {
        this.f4080N = -1;
        m22859o();
        this.f4087U.onRelease();
        this.f4088V.onRelease();
        return this.f4087U.isFinished() || this.f4088V.isFinished();
    }

    /* renamed from: M */
    private void m22879M(int i, boolean z, int i2, boolean z2) {
        C0824f m22853u = m22853u(i);
        int clientWidth = m22853u != null ? (int) (getClientWidth() * Math.max(this.f4119u, Math.min(m22853u.f4132e, this.f4120v))) : 0;
        if (z) {
            m22875R(clientWidth, 0, i2);
            if (!z2) {
                return;
            }
            m22863k(i);
            return;
        }
        if (z2) {
            m22863k(i);
        }
        m22867g(false);
        scrollTo(clientWidth, 0);
        m22889C(clientWidth);
    }

    /* renamed from: S */
    private void m22874S() {
        if (this.f4105j0 != 0) {
            ArrayList<View> arrayList = this.f4107k0;
            if (arrayList == null) {
                this.f4107k0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f4107k0.add(getChildAt(i));
            }
            Collections.sort(this.f4107k0, f4068d);
        }
    }

    /* renamed from: e */
    private void m22869e(C0824f c0824f, int i, C0824f c0824f2) {
        int i2;
        int i3;
        C0824f c0824f3;
        C0824f c0824f4;
        int mo4847e = this.f4102i.mo4847e();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f4115q / clientWidth : 0.0f;
        if (c0824f2 != null) {
            int i4 = c0824f2.f4129b;
            int i5 = c0824f.f4129b;
            if (i4 < i5) {
                float f2 = c0824f2.f4132e + c0824f2.f4131d + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= c0824f.f4129b && i7 < this.f4096f.size()) {
                    while (true) {
                        c0824f4 = this.f4096f.get(i7);
                        if (i6 <= c0824f4.f4129b || i7 >= this.f4096f.size() - 1) {
                            break;
                        }
                        i7++;
                    }
                    while (i6 < c0824f4.f4129b) {
                        f2 += this.f4102i.m22838h(i6) + f;
                        i6++;
                    }
                    c0824f4.f4132e = f2;
                    f2 += c0824f4.f4131d + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f4096f.size() - 1;
                float f3 = c0824f2.f4132e;
                while (true) {
                    i4--;
                    if (i4 < c0824f.f4129b || size < 0) {
                        break;
                    }
                    while (true) {
                        c0824f3 = this.f4096f.get(size);
                        if (i4 >= c0824f3.f4129b || size <= 0) {
                            break;
                        }
                        size--;
                    }
                    while (i4 > c0824f3.f4129b) {
                        f3 -= this.f4102i.m22838h(i4) + f;
                        i4--;
                    }
                    f3 -= c0824f3.f4131d + f;
                    c0824f3.f4132e = f3;
                }
            }
        }
        int size2 = this.f4096f.size();
        float f4 = c0824f.f4132e;
        int i8 = c0824f.f4129b;
        int i9 = i8 - 1;
        this.f4119u = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = mo4847e - 1;
        this.f4120v = i8 == i10 ? (c0824f.f4131d + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            C0824f c0824f5 = this.f4096f.get(i11);
            while (true) {
                i3 = c0824f5.f4129b;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.f4102i.m22838h(i9) + f;
                i9--;
            }
            f4 -= c0824f5.f4131d + f;
            c0824f5.f4132e = f4;
            if (i3 == 0) {
                this.f4119u = f4;
            }
            i11--;
            i9--;
        }
        float f5 = c0824f.f4132e + c0824f.f4131d + f;
        int i12 = c0824f.f4129b + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            C0824f c0824f6 = this.f4096f.get(i13);
            while (true) {
                i2 = c0824f6.f4129b;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.f4102i.m22838h(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.f4120v = (c0824f6.f4131d + f5) - 1.0f;
            }
            c0824f6.f4132e = f5;
            f5 += c0824f6.f4131d + f;
            i13++;
            i12++;
        }
        this.f4090a0 = false;
    }

    /* renamed from: g */
    private void m22867g(boolean z) {
        boolean z2 = this.f4111m0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f4112n.isFinished()) {
                this.f4112n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f4112n.getCurrX();
                int currY = this.f4112n.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m22889C(currX);
                    }
                }
            }
        }
        this.f4069A = false;
        for (int i = 0; i < this.f4096f.size(); i++) {
            C0824f c0824f = this.f4096f.get(i);
            if (c0824f.f4130c) {
                c0824f.f4130c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                C1150w.m21545f0(this, this.f4109l0);
            } else {
                this.f4109l0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* renamed from: i */
    private int m22865i(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f4084R || Math.abs(i2) <= this.f4082P) {
            i += (int) (f + (i >= this.f4104j ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f4096f.size() > 0) {
            ArrayList<C0824f> arrayList = this.f4096f;
            return Math.max(this.f4096f.get(0).f4129b, Math.min(i, arrayList.get(arrayList.size() - 1).f4129b));
        }
        return i;
    }

    /* renamed from: j */
    private void m22864j(int i, float f, int i2) {
        AbstractC0828j abstractC0828j = this.f4095e0;
        if (abstractC0828j != null) {
            abstractC0828j.mo4875a(i, f, i2);
        }
        List<AbstractC0828j> list = this.f4093d0;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0828j abstractC0828j2 = this.f4093d0.get(i3);
                if (abstractC0828j2 != null) {
                    abstractC0828j2.mo4875a(i, f, i2);
                }
            }
        }
        AbstractC0828j abstractC0828j3 = this.f4097f0;
        if (abstractC0828j3 != null) {
            abstractC0828j3.mo4875a(i, f, i2);
        }
    }

    /* renamed from: k */
    private void m22863k(int i) {
        AbstractC0828j abstractC0828j = this.f4095e0;
        if (abstractC0828j != null) {
            abstractC0828j.mo4873d(i);
        }
        List<AbstractC0828j> list = this.f4093d0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0828j abstractC0828j2 = this.f4093d0.get(i2);
                if (abstractC0828j2 != null) {
                    abstractC0828j2.mo4873d(i);
                }
            }
        }
        AbstractC0828j abstractC0828j3 = this.f4097f0;
        if (abstractC0828j3 != null) {
            abstractC0828j3.mo4873d(i);
        }
    }

    /* renamed from: l */
    private void m22862l(int i) {
        AbstractC0828j abstractC0828j = this.f4095e0;
        if (abstractC0828j != null) {
            abstractC0828j.mo4874c(i);
        }
        List<AbstractC0828j> list = this.f4093d0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0828j abstractC0828j2 = this.f4093d0.get(i2);
                if (abstractC0828j2 != null) {
                    abstractC0828j2.mo4874c(i);
                }
            }
        }
        AbstractC0828j abstractC0828j3 = this.f4097f0;
        if (abstractC0828j3 != null) {
            abstractC0828j3.mo4874c(i);
        }
    }

    /* renamed from: n */
    private void m22860n(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f4103i0 : 0, null);
        }
    }

    /* renamed from: o */
    private void m22859o() {
        this.f4071C = false;
        this.f4072D = false;
        VelocityTracker velocityTracker = this.f4081O;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4081O = null;
        }
    }

    /* renamed from: q */
    private Rect m22857q(Rect rect, View view) {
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

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f4124z != z) {
            this.f4124z = z;
        }
    }

    /* renamed from: t */
    private C0824f m22854t() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f4115q / clientWidth : 0.0f;
        C0824f c0824f = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.f4096f.size()) {
            C0824f c0824f2 = this.f4096f.get(i3);
            if (!z && c0824f2.f4129b != (i = i2 + 1)) {
                c0824f2 = this.f4098g;
                c0824f2.f4132e = f + f3 + f2;
                c0824f2.f4129b = i;
                c0824f2.f4131d = this.f4102i.m22838h(i);
                i3--;
            }
            f = c0824f2.f4132e;
            float f4 = c0824f2.f4131d + f + f2;
            if (!z && scrollX < f) {
                return c0824f;
            }
            if (scrollX < f4 || i3 == this.f4096f.size() - 1) {
                return c0824f2;
            }
            i2 = c0824f2.f4129b;
            f3 = c0824f2.f4131d;
            i3++;
            c0824f = c0824f2;
            z = false;
        }
        return c0824f;
    }

    /* renamed from: w */
    private static boolean m22851w(View view) {
        return view.getClass().getAnnotation(AbstractC0823e.class) != null;
    }

    /* renamed from: x */
    private boolean m22850x(float f, float f2) {
        return (f < ((float) this.f4074H) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f4074H)) && f2 < 0.0f);
    }

    /* renamed from: z */
    private void m22848z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4080N) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f4076J = motionEvent.getX(i);
            this.f4080N = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f4081O;
            if (velocityTracker == null) {
                return;
            }
            velocityTracker.clear();
        }
    }

    /* renamed from: A */
    boolean m22891A() {
        int i = this.f4104j;
        if (i > 0) {
            mo14580N(i - 1, true);
            return true;
        }
        return false;
    }

    /* renamed from: B */
    boolean m22890B() {
        AbstractC0834a abstractC0834a = this.f4102i;
        if (abstractC0834a == null || this.f4104j >= abstractC0834a.mo4847e() - 1) {
            return false;
        }
        mo14580N(this.f4104j + 1, true);
        return true;
    }

    /* renamed from: E */
    void m22887E() {
        m22886F(this.f4104j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00ce, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00dc, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        if (r9 == r10) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00de, code lost:
        r5 = r17.f4096f.get(r10);
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m22886F(int i) {
        C0824f c0824f;
        String hexString;
        C0824f c0824f2;
        C0824f m22855s;
        C0824f c0824f3;
        int i2 = this.f4104j;
        if (i2 != i) {
            c0824f = m22853u(i2);
            this.f4104j = i;
        } else {
            c0824f = null;
        }
        if (this.f4102i == null) {
            m22874S();
        } else if (this.f4069A) {
            m22874S();
        } else if (getWindowToken() != null) {
            this.f4102i.mo22828t(this);
            int i3 = this.f4070B;
            int max = Math.max(0, this.f4104j - i3);
            int mo4847e = this.f4102i.mo4847e();
            int min = Math.min(mo4847e - 1, this.f4104j + i3);
            if (mo4847e != this.f4094e) {
                try {
                    hexString = getResources().getResourceName(getId());
                } catch (Resources.NotFoundException unused) {
                    hexString = Integer.toHexString(getId());
                }
                throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f4094e + ", found: " + mo4847e + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f4102i.getClass());
            }
            int i4 = 0;
            while (true) {
                if (i4 >= this.f4096f.size()) {
                    break;
                }
                c0824f2 = this.f4096f.get(i4);
                int i5 = c0824f2.f4129b;
                int i6 = this.f4104j;
                if (i5 < i6) {
                    i4++;
                }
            }
            if (c0824f2 == null && mo4847e > 0) {
                c0824f2 = m22873a(this.f4104j, i4);
            }
            if (c0824f2 != null) {
                int i7 = i4 - 1;
                C0824f c0824f4 = i7 >= 0 ? this.f4096f.get(i7) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c0824f2.f4131d) + (getPaddingLeft() / clientWidth);
                float f = 0.0f;
                for (int i8 = this.f4104j - 1; i8 >= 0; i8--) {
                    if (f < paddingLeft || i8 >= max) {
                        if (c0824f4 == null || i8 != c0824f4.f4129b) {
                            f += m22873a(i8, i7 + 1).f4131d;
                            i4++;
                        } else {
                            f += c0824f4.f4131d;
                            i7--;
                        }
                    } else if (c0824f4 == null) {
                        break;
                    } else {
                        if (i8 == c0824f4.f4129b && !c0824f4.f4130c) {
                            this.f4096f.remove(i7);
                            this.f4102i.mo4848b(this, i8, c0824f4.f4128a);
                            i7--;
                            i4--;
                        }
                    }
                    c0824f4 = c0824f3;
                }
                float f2 = c0824f2.f4131d;
                int i9 = i4 + 1;
                if (f2 < 2.0f) {
                    C0824f c0824f5 = i9 < this.f4096f.size() ? this.f4096f.get(i9) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i10 = this.f4104j;
                    while (true) {
                        i10++;
                        if (i10 >= mo4847e) {
                            break;
                        } else if (f2 < paddingRight || i10 <= min) {
                            if (c0824f5 == null || i10 != c0824f5.f4129b) {
                                C0824f m22873a = m22873a(i10, i9);
                                i9++;
                                f2 += m22873a.f4131d;
                                c0824f5 = i9 < this.f4096f.size() ? this.f4096f.get(i9) : null;
                            } else {
                                f2 += c0824f5.f4131d;
                                i9++;
                                if (i9 < this.f4096f.size()) {
                                }
                            }
                        } else if (c0824f5 == null) {
                            break;
                        } else if (i10 == c0824f5.f4129b && !c0824f5.f4130c) {
                            this.f4096f.remove(i9);
                            this.f4102i.mo4848b(this, i10, c0824f5.f4128a);
                            if (i9 < this.f4096f.size()) {
                            }
                        }
                    }
                }
                m22869e(c0824f2, i4, c0824f);
                this.f4102i.mo22831q(this, this.f4104j, c0824f2.f4128a);
            }
            this.f4102i.mo22839d(this);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0825g c0825g = (C0825g) childAt.getLayoutParams();
                c0825g.f4138f = i11;
                if (!c0825g.f4133a && c0825g.f4135c == 0.0f && (m22855s = m22855s(childAt)) != null) {
                    c0825g.f4135c = m22855s.f4131d;
                    c0825g.f4137e = m22855s.f4129b;
                }
            }
            m22874S();
            if (!hasFocus()) {
                return;
            }
            View findFocus = findFocus();
            C0824f m22856r = findFocus != null ? m22856r(findFocus) : null;
            if (m22856r != null && m22856r.f4129b == this.f4104j) {
                return;
            }
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt2 = getChildAt(i12);
                C0824f m22855s2 = m22855s(childAt2);
                if (m22855s2 != null && m22855s2.f4129b == this.f4104j && childAt2.requestFocus(2)) {
                    return;
                }
            }
        }
    }

    /* renamed from: I */
    public void m22883I(AbstractC0827i abstractC0827i) {
        List<AbstractC0827i> list = this.f4099g0;
        if (list != null) {
            list.remove(abstractC0827i);
        }
    }

    /* renamed from: J */
    public void m22882J(AbstractC0828j abstractC0828j) {
        List<AbstractC0828j> list = this.f4093d0;
        if (list != null) {
            list.remove(abstractC0828j);
        }
    }

    /* renamed from: N */
    public void mo14580N(int i, boolean z) {
        this.f4069A = false;
        m22878O(i, z, false);
    }

    /* renamed from: O */
    void m22878O(int i, boolean z, boolean z2) {
        m22877P(i, z, z2, 0);
    }

    /* renamed from: P */
    void m22877P(int i, boolean z, boolean z2, int i2) {
        AbstractC0834a abstractC0834a = this.f4102i;
        boolean z3 = false;
        if (abstractC0834a == null || abstractC0834a.mo4847e() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f4104j != i || this.f4096f.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.f4102i.mo4847e()) {
                i = this.f4102i.mo4847e() - 1;
            }
            int i3 = this.f4070B;
            int i4 = this.f4104j;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f4096f.size(); i5++) {
                    this.f4096f.get(i5).f4130c = true;
                }
            }
            if (this.f4104j != i) {
                z3 = true;
            }
            if (!this.f4089W) {
                m22886F(i);
                m22879M(i, z, i2, z3);
                return;
            }
            this.f4104j = i;
            if (z3) {
                m22863k(i);
            }
            requestLayout();
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: Q */
    public AbstractC0828j m22876Q(AbstractC0828j abstractC0828j) {
        AbstractC0828j abstractC0828j2 = this.f4097f0;
        this.f4097f0 = abstractC0828j;
        return abstractC0828j2;
    }

    /* renamed from: R */
    void m22875R(int i, int i2, int i3) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f4112n;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.f4113o ? this.f4112n.getCurrX() : this.f4112n.getStartX();
            this.f4112n.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m22867g(false);
            m22887E();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float m22861m = f2 + (m22861m(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(m22861m / abs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / ((f * this.f4102i.m22838h(this.f4104j)) + this.f4115q)) + 1.0f) * 100.0f), 600);
        this.f4113o = false;
        this.f4112n.startScroll(i4, scrollY, i5, i6, min);
        C1150w.m21549d0(this);
    }

    /* renamed from: a */
    C0824f m22873a(int i, int i2) {
        C0824f c0824f = new C0824f();
        c0824f.f4129b = i;
        c0824f.f4128a = this.f4102i.mo4845j(this, i);
        c0824f.f4131d = this.f4102i.m22838h(i);
        if (i2 < 0 || i2 >= this.f4096f.size()) {
            this.f4096f.add(c0824f);
        } else {
            this.f4096f.add(i2, c0824f);
        }
        return c0824f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0824f m22855s;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (m22855s = m22855s(childAt)) != null && m22855s.f4129b == this.f4104j) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C0824f m22855s;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (m22855s = m22855s(childAt)) != null && m22855s.f4129b == this.f4104j) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0825g c0825g = (C0825g) layoutParams;
        boolean m22851w = c0825g.f4133a | m22851w(view);
        c0825g.f4133a = m22851w;
        if (!this.f4123y) {
            super.addView(view, i, layoutParams);
        } else if (m22851w) {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        } else {
            c0825g.f4136d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* renamed from: b */
    public void m22872b(AbstractC0827i abstractC0827i) {
        if (this.f4099g0 == null) {
            this.f4099g0 = new ArrayList();
        }
        this.f4099g0.add(abstractC0827i);
    }

    /* renamed from: c */
    public void m22871c(AbstractC0828j abstractC0828j) {
        if (this.f4093d0 == null) {
            this.f4093d0 = new ArrayList();
        }
        this.f4093d0.add(abstractC0828j);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f4102i == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f4119u)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f4120v));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0825g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f4113o = true;
        if (this.f4112n.isFinished() || !this.f4112n.computeScrollOffset()) {
            m22867g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f4112n.getCurrX();
        int currY = this.f4112n.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m22889C(currX)) {
                this.f4112n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C1150w.m21549d0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ca  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m22870d(int i) {
        boolean z;
        View findNextFocus;
        boolean m22890B;
        View findFocus = findFocus();
        boolean z2 = false;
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
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            if (findNextFocus != null || findNextFocus == findFocus) {
                if (i != 17 || i == 1) {
                    z2 = m22891A();
                } else if (i == 66 || i == 2) {
                    z2 = m22890B();
                }
            } else if (i == 17) {
                int i2 = m22857q(this.f4100h, findNextFocus).left;
                int i3 = m22857q(this.f4100h, findFocus).left;
                if (findFocus != null && i2 >= i3) {
                    m22890B = m22891A();
                    z2 = m22890B;
                }
                m22890B = findNextFocus.requestFocus();
                z2 = m22890B;
            } else if (i == 66) {
                int i4 = m22857q(this.f4100h, findNextFocus).left;
                int i5 = m22857q(this.f4100h, findFocus).left;
                if (findFocus != null && i4 <= i5) {
                    m22890B = m22890B();
                    z2 = m22890B;
                }
                m22890B = findNextFocus.requestFocus();
                z2 = m22890B;
            }
            if (z2) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z2;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        if (findNextFocus != null) {
        }
        if (i != 17) {
        }
        z2 = m22891A();
        if (z2) {
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m22858p(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0824f m22855s;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (m22855s = m22855s(childAt)) != null && m22855s.f4129b == this.f4104j && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC0834a abstractC0834a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC0834a = this.f4102i) != null && abstractC0834a.mo4847e() > 1)) {
            if (!this.f4087U.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f4119u * width);
                this.f4087U.setSize(height, width);
                z = false | this.f4087U.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f4088V.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f4120v + 1.0f)) * width2);
                this.f4088V.setSize(height2, width2);
                z |= this.f4088V.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f4087U.finish();
            this.f4088V.finish();
        }
        if (z) {
            C1150w.m21549d0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4116r;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: f */
    protected boolean m22868f(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m22868f(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0825g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0825g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC0834a getAdapter() {
        return this.f4102i;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f4105j0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0825g) this.f4107k0.get(i2).getLayoutParams()).f4138f;
    }

    public int getCurrentItem() {
        return this.f4104j;
    }

    public int getOffscreenPageLimit() {
        return this.f4070B;
    }

    public int getPageMargin() {
        return this.f4115q;
    }

    /* renamed from: h */
    void m22866h() {
        int mo4847e = this.f4102i.mo4847e();
        this.f4094e = mo4847e;
        boolean z = this.f4096f.size() < (this.f4070B * 2) + 1 && this.f4096f.size() < mo4847e;
        int i = this.f4104j;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f4096f.size()) {
            C0824f c0824f = this.f4096f.get(i2);
            int mo4846f = this.f4102i.mo4846f(c0824f.f4128a);
            if (mo4846f != -1) {
                if (mo4846f == -2) {
                    this.f4096f.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f4102i.mo22828t(this);
                        z2 = true;
                    }
                    this.f4102i.mo4848b(this, c0824f.f4129b, c0824f.f4128a);
                    int i3 = this.f4104j;
                    if (i3 == c0824f.f4129b) {
                        i = Math.max(0, Math.min(i3, mo4847e - 1));
                    }
                } else {
                    int i4 = c0824f.f4129b;
                    if (i4 != mo4846f) {
                        if (i4 == this.f4104j) {
                            i = mo4846f;
                        }
                        c0824f.f4129b = mo4846f;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f4102i.mo22839d(this);
        }
        Collections.sort(this.f4096f, f4066b);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0825g c0825g = (C0825g) getChildAt(i5).getLayoutParams();
                if (!c0825g.f4133a) {
                    c0825g.f4135c = 0.0f;
                }
            }
            m22878O(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: m */
    float m22861m(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4089W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f4109l0);
        Scroller scroller = this.f4112n;
        if (scroller != null && !scroller.isFinished()) {
            this.f4112n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f4115q <= 0 || this.f4116r == null || this.f4096f.size() <= 0 || this.f4102i == null) {
            return;
        }
        int scrollX = getScrollX();
        float width2 = getWidth();
        float f3 = this.f4115q / width2;
        int i2 = 0;
        C0824f c0824f = this.f4096f.get(0);
        float f4 = c0824f.f4132e;
        int size = this.f4096f.size();
        int i3 = c0824f.f4129b;
        int i4 = this.f4096f.get(size - 1).f4129b;
        while (i3 < i4) {
            while (true) {
                i = c0824f.f4129b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                c0824f = this.f4096f.get(i2);
            }
            if (i3 == i) {
                float f5 = c0824f.f4132e;
                float f6 = c0824f.f4131d;
                f = (f5 + f6) * width2;
                f4 = f5 + f6 + f3;
            } else {
                float m22838h = this.f4102i.m22838h(i3);
                f = (f4 + m22838h) * width2;
                f4 += m22838h + f3;
            }
            if (this.f4115q + f > scrollX) {
                f2 = f3;
                this.f4116r.setBounds(Math.round(f), this.f4117s, Math.round(this.f4115q + f), this.f4118t);
                this.f4116r.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m22880L();
            return false;
        }
        if (action != 0) {
            if (this.f4071C) {
                return true;
            }
            if (this.f4072D) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f4078L = x;
            this.f4076J = x;
            float y = motionEvent.getY();
            this.f4079M = y;
            this.f4077K = y;
            this.f4080N = motionEvent.getPointerId(0);
            this.f4072D = false;
            this.f4113o = true;
            this.f4112n.computeScrollOffset();
            if (this.f4111m0 != 2 || Math.abs(this.f4112n.getFinalX() - this.f4112n.getCurrX()) <= this.f4085S) {
                m22867g(false);
                this.f4071C = false;
            } else {
                this.f4112n.abortAnimation();
                this.f4069A = false;
                m22887E();
                this.f4071C = true;
                m22881K(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f4080N;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f4076J;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f4079M);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0 && !m22850x(this.f4076J, f) && m22868f(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f4076J = x2;
                    this.f4077K = y2;
                    this.f4072D = true;
                    return false;
                }
                int i3 = this.f4075I;
                if (abs > i3 && abs * 0.5f > abs2) {
                    this.f4071C = true;
                    m22881K(true);
                    setScrollState(1);
                    float f2 = this.f4078L;
                    float f3 = this.f4075I;
                    this.f4076J = i2 > 0 ? f2 + f3 : f2 - f3;
                    this.f4077K = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i3) {
                    this.f4072D = true;
                }
                if (this.f4071C && m22888D(x2)) {
                    C1150w.m21549d0(this);
                }
            }
        } else if (action == 6) {
            m22848z(motionEvent);
        }
        if (this.f4081O == null) {
            this.f4081O = VelocityTracker.obtain();
        }
        this.f4081O.addMovement(motionEvent);
        return this.f4071C;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C0824f m22855s;
        int max;
        int i5;
        int max2;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0825g c0825g = (C0825g) childAt.getLayoutParams();
                if (c0825g.f4133a) {
                    int i11 = c0825g.f4134b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            i5 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            i5 = paddingLeft;
                        } else {
                            max = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 == 16) {
                            if (i13 == 48) {
                                i6 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                i6 = paddingTop;
                            } else {
                                max2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                            i9++;
                            paddingTop = i6;
                            paddingLeft = i5;
                        } else {
                            max2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i6 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = i6;
                        paddingLeft = i5;
                    } else {
                        max = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i5 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i6 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, paddingTop + childAt.getMeasuredHeight());
                    i9++;
                    paddingTop = i6;
                    paddingLeft = i5;
                }
            }
        }
        int i17 = (i7 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                C0825g c0825g2 = (C0825g) childAt2.getLayoutParams();
                if (!c0825g2.f4133a && (m22855s = m22855s(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (m22855s.f4132e * f)) + paddingLeft;
                    if (c0825g2.f4136d) {
                        c0825g2.f4136d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0825g2.f4135c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f4117s = paddingTop;
        this.f4118t = i8 - paddingBottom;
        this.f4092c0 = i9;
        if (this.f4089W) {
            z2 = false;
            m22879M(this.f4104j, false, 0, false);
        } else {
            z2 = false;
        }
        this.f4089W = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) {
        C0825g c0825g;
        C0825g c0825g2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f4074H = Math.min(measuredWidth / 10, this.f4073G);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (c0825g2 = (C0825g) childAt.getLayoutParams()) != null && c0825g2.f4133a) {
                int i8 = c0825g2.f4134b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                boolean z2 = i10 == 48 || i10 == 80;
                if (i9 != 3 && i9 != 5) {
                    z = false;
                }
                int i11 = Integer.MIN_VALUE;
                if (z2) {
                    i11 = 1073741824;
                } else if (z) {
                    i3 = 1073741824;
                    i4 = ((ViewGroup.LayoutParams) c0825g2).width;
                    if (i4 == -2) {
                        if (i4 == -1) {
                            i4 = paddingLeft;
                        }
                        i11 = 1073741824;
                    } else {
                        i4 = paddingLeft;
                    }
                    i5 = ((ViewGroup.LayoutParams) c0825g2).height;
                    if (i5 != -2) {
                        i5 = measuredHeight;
                        i7 = i3;
                    } else if (i5 == -1) {
                        i5 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                    if (!z2) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i3 = Integer.MIN_VALUE;
                i4 = ((ViewGroup.LayoutParams) c0825g2).width;
                if (i4 == -2) {
                }
                i5 = ((ViewGroup.LayoutParams) c0825g2).height;
                if (i5 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (!z2) {
                }
            }
            i6++;
        }
        this.f4121w = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f4122x = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f4123y = true;
        m22887E();
        this.f4123y = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0825g = (C0825g) childAt2.getLayoutParams()) == null || !c0825g.f4133a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0825g.f4135c), 1073741824), this.f4122x);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C0824f m22855s;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (m22855s = m22855s(childAt)) != null && m22855s.f4129b == this.f4104j && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0831m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0831m c0831m = (C0831m) parcelable;
        super.onRestoreInstanceState(c0831m.m21450l());
        AbstractC0834a abstractC0834a = this.f4102i;
        if (abstractC0834a != null) {
            abstractC0834a.mo22834n(c0831m.f4142d, c0831m.f4143e);
            m22878O(c0831m.f4141c, false, true);
            return;
        }
        this.f4106k = c0831m.f4141c;
        this.f4108l = c0831m.f4142d;
        this.f4110m = c0831m.f4143e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0831m c0831m = new C0831m(super.onSaveInstanceState());
        c0831m.f4141c = this.f4104j;
        AbstractC0834a abstractC0834a = this.f4102i;
        if (abstractC0834a != null) {
            c0831m.f4142d = abstractC0834a.mo22833o();
        }
        return c0831m;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f4115q;
            m22885G(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC0834a abstractC0834a;
        int pointerId;
        if (this.f4086T) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC0834a = this.f4102i) == null || abstractC0834a.mo4847e() == 0) {
            return false;
        }
        if (this.f4081O == null) {
            this.f4081O = VelocityTracker.obtain();
        }
        this.f4081O.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f4071C) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f4080N);
                        if (findPointerIndex != -1) {
                            float x = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x - this.f4076J);
                            float y = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y - this.f4077K);
                            if (abs > this.f4075I && abs > abs2) {
                                this.f4071C = true;
                                m22881K(true);
                                float f = this.f4078L;
                                this.f4076J = x - f > 0.0f ? f + this.f4075I : f - this.f4075I;
                                this.f4077K = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                        z = m22880L();
                    }
                    if (this.f4071C) {
                        z = false | m22888D(motionEvent.getX(motionEvent.findPointerIndex(this.f4080N)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f4076J = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m22848z(motionEvent);
                        this.f4076J = motionEvent.getX(motionEvent.findPointerIndex(this.f4080N));
                    }
                } else if (this.f4071C) {
                    m22879M(this.f4104j, true, 0, false);
                    z = m22880L();
                }
            } else if (this.f4071C) {
                VelocityTracker velocityTracker = this.f4081O;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f4083Q);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f4080N);
                this.f4069A = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0824f m22854t = m22854t();
                float f2 = clientWidth;
                m22877P(m22865i(m22854t.f4129b, ((scrollX / f2) - m22854t.f4132e) / (m22854t.f4131d + (this.f4115q / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f4080N)) - this.f4078L)), true, true, xVelocity);
                z = m22880L();
            }
            if (z) {
                C1150w.m21549d0(this);
            }
            return true;
        }
        this.f4112n.abortAnimation();
        this.f4069A = false;
        m22887E();
        float x2 = motionEvent.getX();
        this.f4078L = x2;
        this.f4076J = x2;
        float y2 = motionEvent.getY();
        this.f4079M = y2;
        this.f4077K = y2;
        pointerId = motionEvent.getPointerId(0);
        this.f4080N = pointerId;
        if (z) {
        }
        return true;
    }

    /* renamed from: p */
    public boolean m22858p(KeyEvent keyEvent) {
        int i;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return m22870d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return m22870d(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return m22890B();
                } else {
                    i = 66;
                }
            } else if (keyEvent.hasModifiers(2)) {
                return m22891A();
            } else {
                i = 17;
            }
            return m22870d(i);
        }
        return false;
    }

    /* renamed from: r */
    C0824f m22856r(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return m22855s(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f4123y) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: s */
    C0824f m22855s(View view) {
        for (int i = 0; i < this.f4096f.size(); i++) {
            C0824f c0824f = this.f4096f.get(i);
            if (this.f4102i.mo4844k(view, c0824f.f4128a)) {
                return c0824f;
            }
        }
        return null;
    }

    public void setAdapter(AbstractC0834a abstractC0834a) {
        AbstractC0834a abstractC0834a2 = this.f4102i;
        if (abstractC0834a2 != null) {
            abstractC0834a2.m22830r(null);
            this.f4102i.mo22828t(this);
            for (int i = 0; i < this.f4096f.size(); i++) {
                C0824f c0824f = this.f4096f.get(i);
                this.f4102i.mo4848b(this, c0824f.f4129b, c0824f.f4128a);
            }
            this.f4102i.mo22839d(this);
            this.f4096f.clear();
            m22884H();
            this.f4104j = 0;
            scrollTo(0, 0);
        }
        AbstractC0834a abstractC0834a3 = this.f4102i;
        this.f4102i = abstractC0834a;
        this.f4094e = 0;
        if (abstractC0834a != null) {
            if (this.f4114p == null) {
                this.f4114p = new C0830l();
            }
            this.f4102i.m22830r(this.f4114p);
            this.f4069A = false;
            boolean z = this.f4089W;
            this.f4089W = true;
            this.f4094e = this.f4102i.mo4847e();
            if (this.f4106k >= 0) {
                this.f4102i.mo22834n(this.f4108l, this.f4110m);
                m22878O(this.f4106k, false, true);
                this.f4106k = -1;
                this.f4108l = null;
                this.f4110m = null;
            } else if (!z) {
                m22887E();
            } else {
                requestLayout();
            }
        }
        List<AbstractC0827i> list = this.f4099g0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f4099g0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f4099g0.get(i2).mo8885b(this, abstractC0834a3, abstractC0834a);
        }
    }

    public void setCurrentItem(int i) {
        this.f4069A = false;
        m22878O(i, !this.f4089W, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f4070B) {
            this.f4070B = i;
            m22887E();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC0828j abstractC0828j) {
        this.f4095e0 = abstractC0828j;
    }

    public void setPageMargin(int i) {
        int i2 = this.f4115q;
        this.f4115q = i;
        int width = getWidth();
        m22885G(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(C0464b.m24645d(getContext(), i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f4116r = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i) {
        if (this.f4111m0 == i) {
            return;
        }
        this.f4111m0 = i;
        if (this.f4101h0 != null) {
            m22860n(i != 0);
        }
        m22862l(i);
    }

    /* renamed from: u */
    C0824f m22853u(int i) {
        for (int i2 = 0; i2 < this.f4096f.size(); i2++) {
            C0824f c0824f = this.f4096f.get(i2);
            if (c0824f.f4129b == i) {
                return c0824f;
            }
        }
        return null;
    }

    /* renamed from: v */
    void m22852v() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f4112n = new Scroller(context, f4067c);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f4075I = viewConfiguration.getScaledPagingTouchSlop();
        this.f4082P = (int) (400.0f * f);
        this.f4083Q = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4087U = new EdgeEffect(context);
        this.f4088V = new EdgeEffect(context);
        this.f4084R = (int) (25.0f * f);
        this.f4085S = (int) (2.0f * f);
        this.f4073G = (int) (f * 16.0f);
        C1150w.m21529n0(this, new C0826h());
        if (C1150w.m21506z(this) == 0) {
            C1150w.m21507y0(this, 1);
        }
        C1150w.m21598B0(this, new C0822d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4116r;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m22849y(int i, float f, int i2) {
        int max;
        int i3;
        int left;
        if (this.f4092c0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                C0825g c0825g = (C0825g) childAt.getLayoutParams();
                if (c0825g.f4133a) {
                    int i5 = c0825g.f4134b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            i3 = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            i3 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i3;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = max;
                    i3 = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i3;
                }
            }
        }
        m22864j(i, f, i2);
        if (this.f4101h0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((C0825g) childAt2.getLayoutParams()).f4133a) {
                    this.f4101h0.mo4835a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f4091b0 = true;
    }
}
