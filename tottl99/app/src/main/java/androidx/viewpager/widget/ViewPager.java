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
import androidx.core.content.C0453b;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: a */
    static final int[] f4059a = {16842931};

    /* renamed from: b */
    private static final Comparator<C0807f> f4060b = new C0802a();

    /* renamed from: c */
    private static final Interpolator f4061c = new animationInterpolatorC0803b();

    /* renamed from: d */
    private static final C0816n f4062d = new C0816n();

    /* renamed from: A */
    private boolean f4063A;

    /* renamed from: C */
    private boolean f4065C;

    /* renamed from: D */
    private boolean f4066D;

    /* renamed from: G */
    private int f4067G;

    /* renamed from: H */
    private int f4068H;

    /* renamed from: I */
    private int f4069I;

    /* renamed from: J */
    private float f4070J;

    /* renamed from: K */
    private float f4071K;

    /* renamed from: L */
    private float f4072L;

    /* renamed from: M */
    private float f4073M;

    /* renamed from: O */
    private VelocityTracker f4075O;

    /* renamed from: P */
    private int f4076P;

    /* renamed from: Q */
    private int f4077Q;

    /* renamed from: R */
    private int f4078R;

    /* renamed from: S */
    private int f4079S;

    /* renamed from: T */
    private boolean f4080T;

    /* renamed from: U */
    private EdgeEffect f4081U;

    /* renamed from: V */
    private EdgeEffect f4082V;

    /* renamed from: b0 */
    private boolean f4085b0;

    /* renamed from: c0 */
    private int f4086c0;

    /* renamed from: d0 */
    private List<AbstractC0811j> f4087d0;

    /* renamed from: e */
    private int f4088e;

    /* renamed from: e0 */
    private AbstractC0811j f4089e0;

    /* renamed from: f0 */
    private AbstractC0811j f4091f0;

    /* renamed from: g0 */
    private List<AbstractC0810i> f4093g0;

    /* renamed from: h0 */
    private AbstractC0812k f4095h0;

    /* renamed from: i */
    AbstractC0817a f4096i;

    /* renamed from: i0 */
    private int f4097i0;

    /* renamed from: j */
    int f4098j;

    /* renamed from: j0 */
    private int f4099j0;

    /* renamed from: k0 */
    private ArrayList<View> f4101k0;

    /* renamed from: n */
    private Scroller f4106n;

    /* renamed from: o */
    private boolean f4107o;

    /* renamed from: p */
    private C0813l f4108p;

    /* renamed from: q */
    private int f4109q;

    /* renamed from: r */
    private Drawable f4110r;

    /* renamed from: s */
    private int f4111s;

    /* renamed from: t */
    private int f4112t;

    /* renamed from: w */
    private int f4115w;

    /* renamed from: x */
    private int f4116x;

    /* renamed from: y */
    private boolean f4117y;

    /* renamed from: z */
    private boolean f4118z;

    /* renamed from: f */
    private final ArrayList<C0807f> f4090f = new ArrayList<>();

    /* renamed from: g */
    private final C0807f f4092g = new C0807f();

    /* renamed from: h */
    private final Rect f4094h = new Rect();

    /* renamed from: k */
    private int f4100k = -1;

    /* renamed from: l */
    private Parcelable f4102l = null;

    /* renamed from: m */
    private ClassLoader f4104m = null;

    /* renamed from: u */
    private float f4113u = -3.4028235E38f;

    /* renamed from: v */
    private float f4114v = Float.MAX_VALUE;

    /* renamed from: B */
    private int f4064B = 1;

    /* renamed from: N */
    private int f4074N = -1;

    /* renamed from: W */
    private boolean f4083W = true;

    /* renamed from: a0 */
    private boolean f4084a0 = false;

    /* renamed from: l0 */
    private final Runnable f4103l0 = new RunnableC0804c();

    /* renamed from: m0 */
    private int f4105m0 = 0;

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    /* loaded from: classes.dex */
    static class C0802a implements Comparator<C0807f> {
        C0802a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0807f c0807f, C0807f c0807f2) {
            return c0807f.f4123b - c0807f2.f4123b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    /* loaded from: classes.dex */
    static class animationInterpolatorC0803b implements Interpolator {
        animationInterpolatorC0803b() {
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
    public class RunnableC0804c implements Runnable {
        RunnableC0804c() {
            ViewPager.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.mo4852E();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    /* loaded from: classes.dex */
    public class C0805d implements AbstractC1126q {

        /* renamed from: a */
        private final Rect f4120a = new Rect();

        C0805d() {
            ViewPager.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            C1084e0 m6291Z = C1132w.m6291Z(view, c1084e0);
            if (m6291Z.mo5964m()) {
                return m6291Z;
            }
            Rect rect = this.f4120a;
            rect.left = m6291Z.mo5957f();
            rect.top = m6291Z.mo5959h();
            rect.right = m6291Z.mo5958g();
            rect.bottom = m6291Z.mo5955e();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1084e0 m6306h = C1132w.m6306h(ViewPager.this.getChildAt(i), m6291Z);
                rect.left = Math.min(m6306h.mo5957f(), rect.left);
                rect.top = Math.min(m6306h.mo5959h(), rect.top);
                rect.right = Math.min(m6306h.mo5958g(), rect.right);
                rect.bottom = Math.min(m6306h.mo5955e(), rect.bottom);
            }
            return m6291Z.mo5965n(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    /* loaded from: classes.dex */
    public @interface AbstractC0806e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    /* loaded from: classes.dex */
    public static class C0807f {

        /* renamed from: a */
        Object f4122a;

        /* renamed from: b */
        int f4123b;

        /* renamed from: c */
        boolean f4124c;

        /* renamed from: d */
        float f4125d;

        /* renamed from: e */
        float f4126e;

        C0807f() {
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    /* loaded from: classes.dex */
    public static class C0808g extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f4127a;

        /* renamed from: b */
        public int f4128b;

        /* renamed from: c */
        float f4129c = 0.0f;

        /* renamed from: d */
        boolean f4130d;

        /* renamed from: e */
        int f4131e;

        /* renamed from: f */
        int f4132f;

        public C0808g() {
            super(-1, -1);
        }

        public C0808g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f4059a);
            this.f4128b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    /* loaded from: classes.dex */
    public class C0809h extends C1065a {
        C0809h() {
            ViewPager.this = r1;
        }

        /* renamed from: n */
        private boolean m4702n() {
            AbstractC0817a abstractC0817a = ViewPager.this.f4096i;
            return abstractC0817a != null && abstractC0817a.mo4931e() > 1;
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: f */
        public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC0817a abstractC0817a;
            super.mo2822f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m4702n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC0817a = ViewPager.this.f4096i) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC0817a.mo4931e());
            accessibilityEvent.setFromIndex(ViewPager.this.f4098j);
            accessibilityEvent.setToIndex(ViewPager.this.f4098j);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6018c0(ViewPager.class.getName());
            c1098c.mo6057y0(m4702n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c1098c.mo6013a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c1098c.mo6013a(8192);
            }
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: j */
        public boolean mo2824j(View view, int i, Bundle bundle) {
            ViewPager viewPager;
            int i2;
            if (super.mo2824j(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i2 = viewPager.f4098j - 1;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                viewPager = ViewPager.this;
                i2 = viewPager.f4098j + 1;
            }
            viewPager.setCurrentItem(i2);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    /* loaded from: classes.dex */
    public interface AbstractC0810i {
        /* renamed from: b */
        void mo4845b(ViewPager viewPager, AbstractC0817a abstractC0817a, AbstractC0817a abstractC0817a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    /* loaded from: classes.dex */
    public interface AbstractC0811j {
        /* renamed from: a */
        void mo4844a(int i, float f, int i2);

        /* renamed from: c */
        void mo4846c(int i);

        /* renamed from: d */
        void mo4847d(int i);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    /* loaded from: classes.dex */
    public interface AbstractC0812k {
        /* renamed from: a */
        void mo4917a(View view, float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    /* loaded from: classes.dex */
    public class C0813l extends DataSetObserver {
        C0813l() {
            ViewPager.this = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.mo4884h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.mo4884h();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$m */
    /* loaded from: classes.dex */
    public static class C0814m extends AbstractC1153a {
        public static final Parcelable.Creator<C0814m> CREATOR = new C0815a();

        /* renamed from: c */
        int f4135c;

        /* renamed from: d */
        Parcelable f4136d;

        /* renamed from: e */
        ClassLoader f4137e;

        /* renamed from: androidx.viewpager.widget.ViewPager$m$a */
        /* loaded from: classes.dex */
        static class C0815a implements Parcelable.ClassLoaderCreator<C0814m> {
            C0815a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0814m createFromParcel(Parcel parcel) {
                return new C0814m(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0814m createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0814m(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0814m[] newArray(int i) {
                return new C0814m[i];
            }
        }

        C0814m(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? C0814m.class.getClassLoader() : classLoader;
            this.f4135c = parcel.readInt();
            this.f4136d = parcel.readParcelable(classLoader);
            this.f4137e = classLoader;
        }

        public C0814m(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4135c + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4135c);
            parcel.writeParcelable(this.f4136d, i);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$n */
    /* loaded from: classes.dex */
    public static class C0816n implements Comparator<View> {
        C0816n() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            C0808g c0808g = (C0808g) view.getLayoutParams();
            C0808g c0808g2 = (C0808g) view2.getLayoutParams();
            boolean z = c0808g.f4127a;
            return z != c0808g2.f4127a ? z ? 1 : -1 : c0808g.f4131e - c0808g2.f4131e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        mo4910v();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo4910v();
    }

    /* renamed from: C */
    private boolean m4655C(int i) {
        if (this.f4090f.size() == 0) {
            if (this.f4083W) {
                return false;
            }
            this.f4085b0 = false;
            mo4912y(0, 0.0f, 0);
            if (!this.f4085b0) {
                throw new IllegalStateException("onPageScrolled did not call superclass implementation");
            }
            return false;
        }
        C0807f m4672t = m4672t();
        int clientWidth = getClientWidth();
        int i2 = this.f4109q;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = m4672t.f4123b;
        float f2 = ((i / f) - m4672t.f4126e) / (m4672t.f4125d + (i2 / f));
        this.f4085b0 = false;
        mo4912y(i4, f2, (int) (i3 * f2));
        if (!this.f4085b0) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        return true;
    }

    /* renamed from: D */
    private boolean m4656D(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f4070J - f;
        this.f4070J = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f4113u * clientWidth;
        float f4 = this.f4114v * clientWidth;
        boolean z3 = false;
        C0807f c0807f = this.f4090f.get(0);
        ArrayList<C0807f> arrayList = this.f4090f;
        C0807f c0807f2 = arrayList.get(arrayList.size() - 1);
        if (c0807f.f4123b != 0) {
            f3 = c0807f.f4126e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c0807f2.f4123b != this.f4096i.mo4931e() - 1) {
            f4 = c0807f2.f4126e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f4081U.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f4082V.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f4070J += scrollX - i;
        scrollTo(i, getScrollY());
        m4655C(i);
        return z3;
    }

    /* renamed from: G */
    private void m4657G(int i, int i2, int i3, int i4) {
        int min;
        if (i2 <= 0 || this.f4090f.isEmpty()) {
            C0807f mo4909u = mo4909u(this.f4098j);
            min = (int) ((mo4909u != null ? Math.min(mo4909u.f4126e, this.f4114v) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
            if (min == getScrollX()) {
                return;
            }
            m4664g(false);
        } else if (!this.f4106n.isFinished()) {
            this.f4106n.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3));
        }
        scrollTo(min, getScrollY());
    }

    /* renamed from: H */
    private void m4658H() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0808g) getChildAt(i).getLayoutParams()).f4127a) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: K */
    private void m4659K(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* renamed from: L */
    private boolean m4660L() {
        this.f4074N = -1;
        m4670o();
        this.f4081U.onRelease();
        this.f4082V.onRelease();
        return this.f4081U.isFinished() || this.f4082V.isFinished();
    }

    /* renamed from: M */
    private void m4661M(int i, boolean z, int i2, boolean z2) {
        C0807f mo4909u = mo4909u(i);
        int clientWidth = mo4909u != null ? (int) (getClientWidth() * Math.max(this.f4113u, Math.min(mo4909u.f4126e, this.f4114v))) : 0;
        if (z) {
            mo4860R(clientWidth, 0, i2);
            if (!z2) {
                return;
            }
            m4667k(i);
            return;
        }
        if (z2) {
            m4667k(i);
        }
        m4664g(false);
        scrollTo(clientWidth, 0);
        m4655C(clientWidth);
    }

    /* renamed from: S */
    private void m4662S() {
        if (this.f4099j0 != 0) {
            ArrayList<View> arrayList = this.f4101k0;
            if (arrayList == null) {
                this.f4101k0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f4101k0.add(getChildAt(i));
            }
            Collections.sort(this.f4101k0, f4062d);
        }
    }

    /* renamed from: e */
    private void m4663e(C0807f c0807f, int i, C0807f c0807f2) {
        int i2;
        int i3;
        C0807f c0807f3;
        C0807f c0807f4;
        int mo4931e = this.f4096i.mo4931e();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f4109q / clientWidth : 0.0f;
        if (c0807f2 != null) {
            int i4 = c0807f2.f4123b;
            int i5 = c0807f.f4123b;
            if (i4 < i5) {
                float f2 = c0807f2.f4126e + c0807f2.f4125d + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= c0807f.f4123b && i7 < this.f4090f.size()) {
                    while (true) {
                        c0807f4 = this.f4090f.get(i7);
                        if (i6 <= c0807f4.f4123b || i7 >= this.f4090f.size() - 1) {
                            break;
                        }
                        i7++;
                    }
                    while (i6 < c0807f4.f4123b) {
                        f2 += this.f4096i.mo4934h(i6) + f;
                        i6++;
                    }
                    c0807f4.f4126e = f2;
                    f2 += c0807f4.f4125d + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f4090f.size() - 1;
                float f3 = c0807f2.f4126e;
                while (true) {
                    i4--;
                    if (i4 < c0807f.f4123b || size < 0) {
                        break;
                    }
                    while (true) {
                        c0807f3 = this.f4090f.get(size);
                        if (i4 >= c0807f3.f4123b || size <= 0) {
                            break;
                        }
                        size--;
                    }
                    while (i4 > c0807f3.f4123b) {
                        f3 -= this.f4096i.mo4934h(i4) + f;
                        i4--;
                    }
                    f3 -= c0807f3.f4125d + f;
                    c0807f3.f4126e = f3;
                }
            }
        }
        int size2 = this.f4090f.size();
        float f4 = c0807f.f4126e;
        int i8 = c0807f.f4123b;
        int i9 = i8 - 1;
        this.f4113u = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = mo4931e - 1;
        this.f4114v = i8 == i10 ? (c0807f.f4125d + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            C0807f c0807f5 = this.f4090f.get(i11);
            while (true) {
                i3 = c0807f5.f4123b;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.f4096i.mo4934h(i9) + f;
                i9--;
            }
            f4 -= c0807f5.f4125d + f;
            c0807f5.f4126e = f4;
            if (i3 == 0) {
                this.f4113u = f4;
            }
            i11--;
            i9--;
        }
        float f5 = c0807f.f4126e + c0807f.f4125d + f;
        int i12 = c0807f.f4123b + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            C0807f c0807f6 = this.f4090f.get(i13);
            while (true) {
                i2 = c0807f6.f4123b;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.f4096i.mo4934h(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.f4114v = (c0807f6.f4125d + f5) - 1.0f;
            }
            c0807f6.f4126e = f5;
            f5 += c0807f6.f4125d + f;
            i13++;
            i12++;
        }
        this.f4084a0 = false;
    }

    /* renamed from: g */
    private void m4664g(boolean z) {
        boolean z2 = this.f4105m0 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f4106n.isFinished()) {
                this.f4106n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f4106n.getCurrX();
                int currY = this.f4106n.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m4655C(currX);
                    }
                }
            }
        }
        this.f4063A = false;
        for (int i = 0; i < this.f4090f.size(); i++) {
            C0807f c0807f = this.f4090f.get(i);
            if (c0807f.f4124c) {
                c0807f.f4124c = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                C1132w.m6303f0(this, this.f4103l0);
            } else {
                this.f4103l0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* renamed from: i */
    private int m4665i(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f4078R || Math.abs(i2) <= this.f4076P) {
            i += (int) (f + (i >= this.f4098j ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f4090f.size() > 0) {
            ArrayList<C0807f> arrayList = this.f4090f;
            return Math.max(this.f4090f.get(0).f4123b, Math.min(i, arrayList.get(arrayList.size() - 1).f4123b));
        }
        return i;
    }

    /* renamed from: j */
    private void m4666j(int i, float f, int i2) {
        AbstractC0811j abstractC0811j = this.f4089e0;
        if (abstractC0811j != null) {
            abstractC0811j.mo4844a(i, f, i2);
        }
        List<AbstractC0811j> list = this.f4087d0;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0811j abstractC0811j2 = this.f4087d0.get(i3);
                if (abstractC0811j2 != null) {
                    abstractC0811j2.mo4844a(i, f, i2);
                }
            }
        }
        AbstractC0811j abstractC0811j3 = this.f4091f0;
        if (abstractC0811j3 != null) {
            abstractC0811j3.mo4844a(i, f, i2);
        }
    }

    /* renamed from: k */
    private void m4667k(int i) {
        AbstractC0811j abstractC0811j = this.f4089e0;
        if (abstractC0811j != null) {
            abstractC0811j.mo4847d(i);
        }
        List<AbstractC0811j> list = this.f4087d0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0811j abstractC0811j2 = this.f4087d0.get(i2);
                if (abstractC0811j2 != null) {
                    abstractC0811j2.mo4847d(i);
                }
            }
        }
        AbstractC0811j abstractC0811j3 = this.f4091f0;
        if (abstractC0811j3 != null) {
            abstractC0811j3.mo4847d(i);
        }
    }

    /* renamed from: l */
    private void m4668l(int i) {
        AbstractC0811j abstractC0811j = this.f4089e0;
        if (abstractC0811j != null) {
            abstractC0811j.mo4846c(i);
        }
        List<AbstractC0811j> list = this.f4087d0;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0811j abstractC0811j2 = this.f4087d0.get(i2);
                if (abstractC0811j2 != null) {
                    abstractC0811j2.mo4846c(i);
                }
            }
        }
        AbstractC0811j abstractC0811j3 = this.f4091f0;
        if (abstractC0811j3 != null) {
            abstractC0811j3.mo4846c(i);
        }
    }

    /* renamed from: n */
    private void m4669n(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f4097i0 : 0, null);
        }
    }

    /* renamed from: o */
    private void m4670o() {
        this.f4065C = false;
        this.f4066D = false;
        VelocityTracker velocityTracker = this.f4075O;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4075O = null;
        }
    }

    /* renamed from: q */
    private Rect m4671q(Rect rect, View view) {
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
        if (this.f4118z != z) {
            this.f4118z = z;
        }
    }

    /* renamed from: t */
    private C0807f m4672t() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f4109q / clientWidth : 0.0f;
        C0807f c0807f = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.f4090f.size()) {
            C0807f c0807f2 = this.f4090f.get(i3);
            if (!z && c0807f2.f4123b != (i = i2 + 1)) {
                c0807f2 = this.f4092g;
                c0807f2.f4126e = f + f3 + f2;
                c0807f2.f4123b = i;
                c0807f2.f4125d = this.f4096i.mo4934h(i);
                i3--;
            }
            f = c0807f2.f4126e;
            float f4 = c0807f2.f4125d + f + f2;
            if (!z && scrollX < f) {
                return c0807f;
            }
            if (scrollX < f4 || i3 == this.f4090f.size() - 1) {
                return c0807f2;
            }
            i2 = c0807f2.f4123b;
            f3 = c0807f2.f4125d;
            i3++;
            c0807f = c0807f2;
            z = false;
        }
        return c0807f;
    }

    /* renamed from: w */
    private static boolean m4673w(View view) {
        return view.getClass().getAnnotation(AbstractC0806e.class) != null;
    }

    /* renamed from: x */
    private boolean m4674x(float f, float f2) {
        return (f < ((float) this.f4068H) && f2 > 0.0f) || (f > ((float) (getWidth() - this.f4068H)) && f2 < 0.0f);
    }

    /* renamed from: z */
    private void m4675z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4074N) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f4070J = motionEvent.getX(i);
            this.f4074N = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f4075O;
            if (velocityTracker == null) {
                return;
            }
            velocityTracker.clear();
        }
    }

    /* renamed from: A */
    boolean mo4850A() {
        int i = this.f4098j;
        if (i > 0) {
            mo4856N(i - 1, true);
            return true;
        }
        return false;
    }

    /* renamed from: B */
    boolean mo4851B() {
        AbstractC0817a abstractC0817a = this.f4096i;
        if (abstractC0817a == null || this.f4098j >= abstractC0817a.mo4931e() - 1) {
            return false;
        }
        mo4856N(this.f4098j + 1, true);
        return true;
    }

    /* renamed from: E */
    void mo4852E() {
        mo4853F(this.f4098j);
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
        r5 = r17.f4090f.get(r10);
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo4853F(int i) {
        C0807f c0807f;
        String hexString;
        C0807f c0807f2;
        C0807f mo4900s;
        C0807f c0807f3;
        int i2 = this.f4098j;
        if (i2 != i) {
            c0807f = mo4909u(i2);
            this.f4098j = i;
        } else {
            c0807f = null;
        }
        if (this.f4096i == null) {
            m4662S();
        } else if (this.f4063A) {
            m4662S();
        } else if (getWindowToken() != null) {
            this.f4096i.mo3447t(this);
            int i3 = this.f4064B;
            int max = Math.max(0, this.f4098j - i3);
            int mo4931e = this.f4096i.mo4931e();
            int min = Math.min(mo4931e - 1, this.f4098j + i3);
            if (mo4931e != this.f4088e) {
                try {
                    hexString = getResources().getResourceName(getId());
                } catch (Resources.NotFoundException unused) {
                    hexString = Integer.toHexString(getId());
                }
                throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f4088e + ", found: " + mo4931e + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f4096i.getClass());
            }
            int i4 = 0;
            while (true) {
                if (i4 >= this.f4090f.size()) {
                    break;
                }
                c0807f2 = this.f4090f.get(i4);
                int i5 = c0807f2.f4123b;
                int i6 = this.f4098j;
                if (i5 < i6) {
                    i4++;
                }
            }
            if (c0807f2 == null && mo4931e > 0) {
                c0807f2 = mo4861a(this.f4098j, i4);
            }
            if (c0807f2 != null) {
                int i7 = i4 - 1;
                C0807f c0807f4 = i7 >= 0 ? this.f4090f.get(i7) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c0807f2.f4125d) + (getPaddingLeft() / clientWidth);
                float f = 0.0f;
                for (int i8 = this.f4098j - 1; i8 >= 0; i8--) {
                    if (f < paddingLeft || i8 >= max) {
                        if (c0807f4 == null || i8 != c0807f4.f4123b) {
                            f += mo4861a(i8, i7 + 1).f4125d;
                            i4++;
                        } else {
                            f += c0807f4.f4125d;
                            i7--;
                        }
                    } else if (c0807f4 == null) {
                        break;
                    } else {
                        if (i8 == c0807f4.f4123b && !c0807f4.f4124c) {
                            this.f4090f.remove(i7);
                            this.f4096i.mo3440b(this, i8, c0807f4.f4122a);
                            i7--;
                            i4--;
                        }
                    }
                    c0807f4 = c0807f3;
                }
                float f2 = c0807f2.f4125d;
                int i9 = i4 + 1;
                if (f2 < 2.0f) {
                    C0807f c0807f5 = i9 < this.f4090f.size() ? this.f4090f.get(i9) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i10 = this.f4098j;
                    while (true) {
                        i10++;
                        if (i10 >= mo4931e) {
                            break;
                        } else if (f2 < paddingRight || i10 <= min) {
                            if (c0807f5 == null || i10 != c0807f5.f4123b) {
                                C0807f mo4861a = mo4861a(i10, i9);
                                i9++;
                                f2 += mo4861a.f4125d;
                                c0807f5 = i9 < this.f4090f.size() ? this.f4090f.get(i9) : null;
                            } else {
                                f2 += c0807f5.f4125d;
                                i9++;
                                if (i9 < this.f4090f.size()) {
                                }
                            }
                        } else if (c0807f5 == null) {
                            break;
                        } else if (i10 == c0807f5.f4123b && !c0807f5.f4124c) {
                            this.f4090f.remove(i9);
                            this.f4096i.mo3440b(this, i10, c0807f5.f4122a);
                            if (i9 < this.f4090f.size()) {
                            }
                        }
                    }
                }
                m4663e(c0807f2, i4, c0807f);
                this.f4096i.mo3446q(this, this.f4098j, c0807f2.f4122a);
            }
            this.f4096i.mo3441d(this);
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0808g c0808g = (C0808g) childAt.getLayoutParams();
                c0808g.f4132f = i11;
                if (!c0808g.f4127a && c0808g.f4129c == 0.0f && (mo4900s = mo4900s(childAt)) != null) {
                    c0808g.f4129c = mo4900s.f4125d;
                    c0808g.f4131e = mo4900s.f4123b;
                }
            }
            m4662S();
            if (!hasFocus()) {
                return;
            }
            View findFocus = findFocus();
            C0807f mo4898r = findFocus != null ? mo4898r(findFocus) : null;
            if (mo4898r != null && mo4898r.f4123b == this.f4098j) {
                return;
            }
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt2 = getChildAt(i12);
                C0807f mo4900s2 = mo4900s(childAt2);
                if (mo4900s2 != null && mo4900s2.f4123b == this.f4098j && childAt2.requestFocus(2)) {
                    return;
                }
            }
        }
    }

    /* renamed from: I */
    public void mo4854I(AbstractC0810i abstractC0810i) {
        List<AbstractC0810i> list = this.f4093g0;
        if (list != null) {
            list.remove(abstractC0810i);
        }
    }

    /* renamed from: J */
    public void mo4855J(AbstractC0811j abstractC0811j) {
        List<AbstractC0811j> list = this.f4087d0;
        if (list != null) {
            list.remove(abstractC0811j);
        }
    }

    /* renamed from: N */
    public void mo4856N(int i, boolean z) {
        this.f4063A = false;
        mo4857O(i, z, false);
    }

    /* renamed from: O */
    void mo4857O(int i, boolean z, boolean z2) {
        mo4858P(i, z, z2, 0);
    }

    /* renamed from: P */
    void mo4858P(int i, boolean z, boolean z2, int i2) {
        AbstractC0817a abstractC0817a = this.f4096i;
        boolean z3 = false;
        if (abstractC0817a == null || abstractC0817a.mo4931e() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.f4098j != i || this.f4090f.size() == 0) {
            if (i < 0) {
                i = 0;
            } else if (i >= this.f4096i.mo4931e()) {
                i = this.f4096i.mo4931e() - 1;
            }
            int i3 = this.f4064B;
            int i4 = this.f4098j;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.f4090f.size(); i5++) {
                    this.f4090f.get(i5).f4124c = true;
                }
            }
            if (this.f4098j != i) {
                z3 = true;
            }
            if (!this.f4083W) {
                mo4853F(i);
                m4661M(i, z, i2, z3);
                return;
            }
            this.f4098j = i;
            if (z3) {
                m4667k(i);
            }
            requestLayout();
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    /* renamed from: Q */
    public AbstractC0811j mo4859Q(AbstractC0811j abstractC0811j) {
        AbstractC0811j abstractC0811j2 = this.f4091f0;
        this.f4091f0 = abstractC0811j;
        return abstractC0811j2;
    }

    /* renamed from: R */
    void mo4860R(int i, int i2, int i3) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f4106n;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.f4107o ? this.f4106n.getCurrX() : this.f4106n.getStartX();
            this.f4106n.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m4664g(false);
            mo4852E();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float mo4885m = f2 + (mo4885m(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs = Math.abs(i3);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(mo4885m / abs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / ((f * this.f4096i.mo4934h(this.f4098j)) + this.f4109q)) + 1.0f) * 100.0f), 600);
        this.f4107o = false;
        this.f4106n.startScroll(i4, scrollY, i5, i6, min);
        C1132w.m6299d0(this);
    }

    /* renamed from: a */
    C0807f mo4861a(int i, int i2) {
        C0807f c0807f = new C0807f();
        c0807f.f4123b = i;
        c0807f.f4122a = this.f4096i.mo3442j(this, i);
        c0807f.f4125d = this.f4096i.mo4934h(i);
        if (i2 < 0 || i2 >= this.f4090f.size()) {
            this.f4090f.add(c0807f);
        } else {
            this.f4090f.add(i2, c0807f);
        }
        return c0807f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C0807f mo4900s;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (mo4900s = mo4900s(childAt)) != null && mo4900s.f4123b == this.f4098j) {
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
        C0807f mo4900s;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (mo4900s = mo4900s(childAt)) != null && mo4900s.f4123b == this.f4098j) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0808g c0808g = (C0808g) layoutParams;
        boolean m4673w = c0808g.f4127a | m4673w(view);
        c0808g.f4127a = m4673w;
        if (!this.f4117y) {
            super.addView(view, i, layoutParams);
        } else if (m4673w) {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        } else {
            c0808g.f4130d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* renamed from: b */
    public void mo4865b(AbstractC0810i abstractC0810i) {
        if (this.f4093g0 == null) {
            this.f4093g0 = new ArrayList();
        }
        this.f4093g0.add(abstractC0810i);
    }

    /* renamed from: c */
    public void mo4866c(AbstractC0811j abstractC0811j) {
        if (this.f4087d0 == null) {
            this.f4087d0 = new ArrayList();
        }
        this.f4087d0.add(abstractC0811j);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f4096i == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f4113u)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f4114v));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0808g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f4107o = true;
        if (this.f4106n.isFinished() || !this.f4106n.computeScrollOffset()) {
            m4664g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f4106n.getCurrX();
        int currY = this.f4106n.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m4655C(currX)) {
                this.f4106n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C1132w.m6299d0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ca  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo4870d(int i) {
        boolean z;
        View findNextFocus;
        boolean mo4851B;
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
                    z2 = mo4850A();
                } else if (i == 66 || i == 2) {
                    z2 = mo4851B();
                }
            } else if (i == 17) {
                int i2 = m4671q(this.f4094h, findNextFocus).left;
                int i3 = m4671q(this.f4094h, findFocus).left;
                if (findFocus != null && i2 >= i3) {
                    mo4851B = mo4850A();
                    z2 = mo4851B;
                }
                mo4851B = findNextFocus.requestFocus();
                z2 = mo4851B;
            } else if (i == 66) {
                int i4 = m4671q(this.f4094h, findNextFocus).left;
                int i5 = m4671q(this.f4094h, findFocus).left;
                if (findFocus != null && i4 <= i5) {
                    mo4851B = mo4851B();
                    z2 = mo4851B;
                }
                mo4851B = findNextFocus.requestFocus();
                z2 = mo4851B;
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
        z2 = mo4850A();
        if (z2) {
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || mo4897p(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C0807f mo4900s;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (mo4900s = mo4900s(childAt)) != null && mo4900s.f4123b == this.f4098j && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC0817a abstractC0817a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC0817a = this.f4096i) != null && abstractC0817a.mo4931e() > 1)) {
            if (!this.f4081U.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f4113u * width);
                this.f4081U.setSize(height, width);
                z = false | this.f4081U.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f4082V.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f4114v + 1.0f)) * width2);
                this.f4082V.setSize(height2, width2);
                z |= this.f4082V.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f4081U.finish();
            this.f4082V.finish();
        }
        if (z) {
            C1132w.m6299d0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4110r;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: f */
    protected boolean mo4875f(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && mo4875f(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0808g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0808g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC0817a getAdapter() {
        return this.f4096i;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.f4099j0 == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0808g) this.f4101k0.get(i2).getLayoutParams()).f4132f;
    }

    public int getCurrentItem() {
        return this.f4098j;
    }

    public int getOffscreenPageLimit() {
        return this.f4064B;
    }

    public int getPageMargin() {
        return this.f4109q;
    }

    /* renamed from: h */
    void mo4884h() {
        int mo4931e = this.f4096i.mo4931e();
        this.f4088e = mo4931e;
        boolean z = this.f4090f.size() < (this.f4064B * 2) + 1 && this.f4090f.size() < mo4931e;
        int i = this.f4098j;
        int i2 = 0;
        boolean z2 = false;
        while (i2 < this.f4090f.size()) {
            C0807f c0807f = this.f4090f.get(i2);
            int mo4932f = this.f4096i.mo4932f(c0807f.f4122a);
            if (mo4932f != -1) {
                if (mo4932f == -2) {
                    this.f4090f.remove(i2);
                    i2--;
                    if (!z2) {
                        this.f4096i.mo3447t(this);
                        z2 = true;
                    }
                    this.f4096i.mo3440b(this, c0807f.f4123b, c0807f.f4122a);
                    int i3 = this.f4098j;
                    if (i3 == c0807f.f4123b) {
                        i = Math.max(0, Math.min(i3, mo4931e - 1));
                    }
                } else {
                    int i4 = c0807f.f4123b;
                    if (i4 != mo4932f) {
                        if (i4 == this.f4098j) {
                            i = mo4932f;
                        }
                        c0807f.f4123b = mo4932f;
                    }
                }
                z = true;
            }
            i2++;
        }
        if (z2) {
            this.f4096i.mo3441d(this);
        }
        Collections.sort(this.f4090f, f4060b);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0808g c0808g = (C0808g) getChildAt(i5).getLayoutParams();
                if (!c0808g.f4127a) {
                    c0808g.f4129c = 0.0f;
                }
            }
            mo4857O(i, false, true);
            requestLayout();
        }
    }

    /* renamed from: m */
    float mo4885m(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4083W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f4103l0);
        Scroller scroller = this.f4106n;
        if (scroller != null && !scroller.isFinished()) {
            this.f4106n.abortAnimation();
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
        if (this.f4109q <= 0 || this.f4110r == null || this.f4090f.size() <= 0 || this.f4096i == null) {
            return;
        }
        int scrollX = getScrollX();
        float width2 = getWidth();
        float f3 = this.f4109q / width2;
        int i2 = 0;
        C0807f c0807f = this.f4090f.get(0);
        float f4 = c0807f.f4126e;
        int size = this.f4090f.size();
        int i3 = c0807f.f4123b;
        int i4 = this.f4090f.get(size - 1).f4123b;
        while (i3 < i4) {
            while (true) {
                i = c0807f.f4123b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                c0807f = this.f4090f.get(i2);
            }
            if (i3 == i) {
                float f5 = c0807f.f4126e;
                float f6 = c0807f.f4125d;
                f = (f5 + f6) * width2;
                f4 = f5 + f6 + f3;
            } else {
                float mo4934h = this.f4096i.mo4934h(i3);
                f = (f4 + mo4934h) * width2;
                f4 += mo4934h + f3;
            }
            if (this.f4109q + f > scrollX) {
                f2 = f3;
                this.f4110r.setBounds(Math.round(f), this.f4111s, Math.round(this.f4109q + f), this.f4112t);
                this.f4110r.draw(canvas);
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
            m4660L();
            return false;
        }
        if (action != 0) {
            if (this.f4065C) {
                return true;
            }
            if (this.f4066D) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f4072L = x;
            this.f4070J = x;
            float y = motionEvent.getY();
            this.f4073M = y;
            this.f4071K = y;
            this.f4074N = motionEvent.getPointerId(0);
            this.f4066D = false;
            this.f4107o = true;
            this.f4106n.computeScrollOffset();
            if (this.f4105m0 != 2 || Math.abs(this.f4106n.getFinalX() - this.f4106n.getCurrX()) <= this.f4079S) {
                m4664g(false);
                this.f4065C = false;
            } else {
                this.f4106n.abortAnimation();
                this.f4063A = false;
                mo4852E();
                this.f4065C = true;
                m4659K(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f4074N;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.f4070J;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.f4073M);
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 != 0 && !m4674x(this.f4070J, f) && mo4875f(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f4070J = x2;
                    this.f4071K = y2;
                    this.f4066D = true;
                    return false;
                }
                int i3 = this.f4069I;
                if (abs > i3 && abs * 0.5f > abs2) {
                    this.f4065C = true;
                    m4659K(true);
                    setScrollState(1);
                    float f2 = this.f4072L;
                    float f3 = this.f4069I;
                    this.f4070J = i2 > 0 ? f2 + f3 : f2 - f3;
                    this.f4071K = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i3) {
                    this.f4066D = true;
                }
                if (this.f4065C && m4656D(x2)) {
                    C1132w.m6299d0(this);
                }
            }
        } else if (action == 6) {
            m4675z(motionEvent);
        }
        if (this.f4075O == null) {
            this.f4075O = VelocityTracker.obtain();
        }
        this.f4075O.addMovement(motionEvent);
        return this.f4065C;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C0807f mo4900s;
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
                C0808g c0808g = (C0808g) childAt.getLayoutParams();
                if (c0808g.f4127a) {
                    int i11 = c0808g.f4128b;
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
                C0808g c0808g2 = (C0808g) childAt2.getLayoutParams();
                if (!c0808g2.f4127a && (mo4900s = mo4900s(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (mo4900s.f4126e * f)) + paddingLeft;
                    if (c0808g2.f4130d) {
                        c0808g2.f4130d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0808g2.f4129c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f4111s = paddingTop;
        this.f4112t = i8 - paddingBottom;
        this.f4086c0 = i9;
        if (this.f4083W) {
            z2 = false;
            m4661M(this.f4098j, false, 0, false);
        } else {
            z2 = false;
        }
        this.f4083W = z2;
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
        C0808g c0808g;
        C0808g c0808g2;
        int i3;
        int i4;
        int i5;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f4068H = Math.min(measuredWidth / 10, this.f4067G);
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
            if (childAt.getVisibility() != 8 && (c0808g2 = (C0808g) childAt.getLayoutParams()) != null && c0808g2.f4127a) {
                int i8 = c0808g2.f4128b;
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
                    i4 = ((ViewGroup.LayoutParams) c0808g2).width;
                    if (i4 == -2) {
                        if (i4 == -1) {
                            i4 = paddingLeft;
                        }
                        i11 = 1073741824;
                    } else {
                        i4 = paddingLeft;
                    }
                    i5 = ((ViewGroup.LayoutParams) c0808g2).height;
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
                i4 = ((ViewGroup.LayoutParams) c0808g2).width;
                if (i4 == -2) {
                }
                i5 = ((ViewGroup.LayoutParams) c0808g2).height;
                if (i5 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (!z2) {
                }
            }
            i6++;
        }
        this.f4115w = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f4116x = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f4117y = true;
        mo4852E();
        this.f4117y = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0808g = (C0808g) childAt2.getLayoutParams()) == null || !c0808g.f4127a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0808g.f4129c), 1073741824), this.f4116x);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        C0807f mo4900s;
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
            if (childAt.getVisibility() == 0 && (mo4900s = mo4900s(childAt)) != null && mo4900s.f4123b == this.f4098j && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0814m)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0814m c0814m = (C0814m) parcelable;
        super.onRestoreInstanceState(c0814m.mo6138l());
        AbstractC0817a abstractC0817a = this.f4096i;
        if (abstractC0817a != null) {
            abstractC0817a.mo3444n(c0814m.f4136d, c0814m.f4137e);
            mo4857O(c0814m.f4135c, false, true);
            return;
        }
        this.f4100k = c0814m.f4135c;
        this.f4102l = c0814m.f4136d;
        this.f4104m = c0814m.f4137e;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0814m c0814m = new C0814m(super.onSaveInstanceState());
        c0814m.f4135c = this.f4098j;
        AbstractC0817a abstractC0817a = this.f4096i;
        if (abstractC0817a != null) {
            c0814m.f4136d = abstractC0817a.mo3445o();
        }
        return c0814m;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f4109q;
            m4657G(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC0817a abstractC0817a;
        int pointerId;
        if (this.f4080T) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC0817a = this.f4096i) == null || abstractC0817a.mo4931e() == 0) {
            return false;
        }
        if (this.f4075O == null) {
            this.f4075O = VelocityTracker.obtain();
        }
        this.f4075O.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.f4065C) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f4074N);
                        if (findPointerIndex != -1) {
                            float x = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x - this.f4070J);
                            float y = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y - this.f4071K);
                            if (abs > this.f4069I && abs > abs2) {
                                this.f4065C = true;
                                m4659K(true);
                                float f = this.f4072L;
                                this.f4070J = x - f > 0.0f ? f + this.f4069I : f - this.f4069I;
                                this.f4071K = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                        z = m4660L();
                    }
                    if (this.f4065C) {
                        z = false | m4656D(motionEvent.getX(motionEvent.findPointerIndex(this.f4074N)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f4070J = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m4675z(motionEvent);
                        this.f4070J = motionEvent.getX(motionEvent.findPointerIndex(this.f4074N));
                    }
                } else if (this.f4065C) {
                    m4661M(this.f4098j, true, 0, false);
                    z = m4660L();
                }
            } else if (this.f4065C) {
                VelocityTracker velocityTracker = this.f4075O;
                velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f4077Q);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f4074N);
                this.f4063A = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                C0807f m4672t = m4672t();
                float f2 = clientWidth;
                mo4858P(m4665i(m4672t.f4123b, ((scrollX / f2) - m4672t.f4126e) / (m4672t.f4125d + (this.f4109q / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f4074N)) - this.f4072L)), true, true, xVelocity);
                z = m4660L();
            }
            if (z) {
                C1132w.m6299d0(this);
            }
            return true;
        }
        this.f4106n.abortAnimation();
        this.f4063A = false;
        mo4852E();
        float x2 = motionEvent.getX();
        this.f4072L = x2;
        this.f4070J = x2;
        float y2 = motionEvent.getY();
        this.f4073M = y2;
        this.f4071K = y2;
        pointerId = motionEvent.getPointerId(0);
        this.f4074N = pointerId;
        if (z) {
        }
        return true;
    }

    /* renamed from: p */
    public boolean mo4897p(KeyEvent keyEvent) {
        int i;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return mo4870d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return mo4870d(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return mo4851B();
                } else {
                    i = 66;
                }
            } else if (keyEvent.hasModifiers(2)) {
                return mo4850A();
            } else {
                i = 17;
            }
            return mo4870d(i);
        }
        return false;
    }

    /* renamed from: r */
    C0807f mo4898r(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return mo4900s(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f4117y) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* renamed from: s */
    C0807f mo4900s(View view) {
        for (int i = 0; i < this.f4090f.size(); i++) {
            C0807f c0807f = this.f4090f.get(i);
            if (this.f4096i.mo3443k(view, c0807f.f4122a)) {
                return c0807f;
            }
        }
        return null;
    }

    public void setAdapter(AbstractC0817a abstractC0817a) {
        AbstractC0817a abstractC0817a2 = this.f4096i;
        if (abstractC0817a2 != null) {
            abstractC0817a2.mo4939r(null);
            this.f4096i.mo3447t(this);
            for (int i = 0; i < this.f4090f.size(); i++) {
                C0807f c0807f = this.f4090f.get(i);
                this.f4096i.mo3440b(this, c0807f.f4123b, c0807f.f4122a);
            }
            this.f4096i.mo3441d(this);
            this.f4090f.clear();
            m4658H();
            this.f4098j = 0;
            scrollTo(0, 0);
        }
        AbstractC0817a abstractC0817a3 = this.f4096i;
        this.f4096i = abstractC0817a;
        this.f4088e = 0;
        if (abstractC0817a != null) {
            if (this.f4108p == null) {
                this.f4108p = new C0813l();
            }
            this.f4096i.mo4939r(this.f4108p);
            this.f4063A = false;
            boolean z = this.f4083W;
            this.f4083W = true;
            this.f4088e = this.f4096i.mo4931e();
            if (this.f4100k >= 0) {
                this.f4096i.mo3444n(this.f4102l, this.f4104m);
                mo4857O(this.f4100k, false, true);
                this.f4100k = -1;
                this.f4102l = null;
                this.f4104m = null;
            } else if (!z) {
                mo4852E();
            } else {
                requestLayout();
            }
        }
        List<AbstractC0810i> list = this.f4093g0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f4093g0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f4093g0.get(i2).mo4845b(this, abstractC0817a3, abstractC0817a);
        }
    }

    public void setCurrentItem(int i) {
        this.f4063A = false;
        mo4857O(i, !this.f4083W, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f4064B) {
            this.f4064B = i;
            mo4852E();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(AbstractC0811j abstractC0811j) {
        this.f4089e0 = abstractC0811j;
    }

    public void setPageMargin(int i) {
        int i2 = this.f4109q;
        this.f4109q = i;
        int width = getWidth();
        m4657G(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(C0453b.m2468d(getContext(), i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f4110r = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i) {
        if (this.f4105m0 == i) {
            return;
        }
        this.f4105m0 = i;
        if (this.f4095h0 != null) {
            m4669n(i != 0);
        }
        m4668l(i);
    }

    /* renamed from: u */
    C0807f mo4909u(int i) {
        for (int i2 = 0; i2 < this.f4090f.size(); i2++) {
            C0807f c0807f = this.f4090f.get(i2);
            if (c0807f.f4123b == i) {
                return c0807f;
            }
        }
        return null;
    }

    /* renamed from: v */
    void mo4910v() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f4106n = new Scroller(context, f4061c);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f4069I = viewConfiguration.getScaledPagingTouchSlop();
        this.f4076P = (int) (400.0f * f);
        this.f4077Q = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4081U = new EdgeEffect(context);
        this.f4082V = new EdgeEffect(context);
        this.f4078R = (int) (25.0f * f);
        this.f4079S = (int) (2.0f * f);
        this.f4067G = (int) (f * 16.0f);
        C1132w.m6319n0(this, new C0809h());
        if (C1132w.m6342z(this) == 0) {
            C1132w.m6341y0(this, 1);
        }
        C1132w.m6250B0(this, new C0805d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4110r;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo4912y(int i, float f, int i2) {
        int max;
        int i3;
        int left;
        if (this.f4086c0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                C0808g c0808g = (C0808g) childAt.getLayoutParams();
                if (c0808g.f4127a) {
                    int i5 = c0808g.f4128b & 7;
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
        m4666j(i, f, i2);
        if (this.f4095h0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (!((C0808g) childAt2.getLayoutParams()).f4127a) {
                    this.f4095h0.mo4917a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f4085b0 = true;
    }
}
