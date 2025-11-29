package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.widget.C0491d;
import androidx.recyclerview.widget.C0698a;
import androidx.recyclerview.widget.C0702c;
import androidx.recyclerview.widget.C0752q;
import androidx.recyclerview.widget.C0758u;
import androidx.recyclerview.widget.C0761v;
import androidx.recyclerview.widget.RunnableC0730g;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p381uc.crashsdk.export.LogType;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.umeng.analytics.pro.C6553o;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p034h.C1024d;
import p006b.p028g.p037k.C1063h;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1129t;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1119j;
import p006b.p028g.p038l.C1121l;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.C1144x;
import p006b.p028g.p038l.p039f0.C1097b;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p006b.p057p.C1246a;
import p006b.p057p.C1247b;
import p006b.p057p.C1249d;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements AbstractC1129t, AbstractC1120k {

    /* renamed from: a */
    private static final int[] f3428a = {16843830};

    /* renamed from: b */
    static final boolean f3429b;

    /* renamed from: c */
    static final boolean f3430c;

    /* renamed from: d */
    static final boolean f3431d;

    /* renamed from: e */
    static final boolean f3432e;

    /* renamed from: f */
    private static final boolean f3433f;

    /* renamed from: g */
    private static final boolean f3434g;

    /* renamed from: h */
    private static final Class<?>[] f3435h;

    /* renamed from: i */
    static final Interpolator f3436i;

    /* renamed from: A */
    private AbstractC0677s f3437A;

    /* renamed from: A0 */
    C0752q f3438A0;

    /* renamed from: B */
    boolean f3439B;

    /* renamed from: B0 */
    private AbstractC0666k f3440B0;

    /* renamed from: C */
    boolean f3441C;

    /* renamed from: C0 */
    private final int[] f3442C0;

    /* renamed from: D */
    boolean f3443D;

    /* renamed from: D0 */
    private C1121l f3444D0;

    /* renamed from: E0 */
    private final int[] f3445E0;

    /* renamed from: F0 */
    private final int[] f3446F0;

    /* renamed from: G */
    boolean f3447G;

    /* renamed from: G0 */
    final int[] f3448G0;

    /* renamed from: H */
    private int f3449H;

    /* renamed from: H0 */
    final List<AbstractC0658d0> f3450H0;

    /* renamed from: I */
    boolean f3451I;

    /* renamed from: I0 */
    private Runnable f3452I0;

    /* renamed from: J */
    boolean f3453J;

    /* renamed from: J0 */
    private boolean f3454J0;

    /* renamed from: K */
    private boolean f3455K;

    /* renamed from: K0 */
    private int f3456K0;

    /* renamed from: L */
    private int f3457L;

    /* renamed from: L0 */
    private int f3458L0;

    /* renamed from: M */
    boolean f3459M;

    /* renamed from: M0 */
    private final C0761v.AbstractC0763b f3460M0;

    /* renamed from: N */
    private final AccessibilityManager f3461N;

    /* renamed from: O */
    private List<AbstractC0675q> f3462O;

    /* renamed from: P */
    boolean f3463P;

    /* renamed from: Q */
    boolean f3464Q;

    /* renamed from: R */
    private int f3465R;

    /* renamed from: S */
    private int f3466S;

    /* renamed from: T */
    private C0667l f3467T;

    /* renamed from: U */
    private EdgeEffect f3468U;

    /* renamed from: V */
    private EdgeEffect f3469V;

    /* renamed from: W */
    private EdgeEffect f3470W;

    /* renamed from: a0 */
    private EdgeEffect f3471a0;

    /* renamed from: b0 */
    AbstractC0668m f3472b0;

    /* renamed from: c0 */
    private int f3473c0;

    /* renamed from: d0 */
    private int f3474d0;

    /* renamed from: e0 */
    private VelocityTracker f3475e0;

    /* renamed from: f0 */
    private int f3476f0;

    /* renamed from: g0 */
    private int f3477g0;

    /* renamed from: h0 */
    private int f3478h0;

    /* renamed from: i0 */
    private int f3479i0;

    /* renamed from: j */
    private final C0683x f3480j;

    /* renamed from: j0 */
    private int f3481j0;

    /* renamed from: k */
    final C0681v f3482k;

    /* renamed from: k0 */
    private AbstractC0676r f3483k0;

    /* renamed from: l */
    C0684y f3484l;

    /* renamed from: l0 */
    private final int f3485l0;

    /* renamed from: m */
    C0698a f3486m;

    /* renamed from: m0 */
    private final int f3487m0;

    /* renamed from: n */
    C0702c f3488n;

    /* renamed from: n0 */
    private float f3489n0;

    /* renamed from: o */
    final C0761v f3490o;

    /* renamed from: o0 */
    private float f3491o0;

    /* renamed from: p */
    boolean f3492p;

    /* renamed from: p0 */
    private boolean f3493p0;

    /* renamed from: q */
    final Runnable f3494q;

    /* renamed from: q0 */
    final RunnableC0656c0 f3495q0;

    /* renamed from: r */
    final Rect f3496r;

    /* renamed from: r0 */
    RunnableC0730g f3497r0;

    /* renamed from: s */
    private final Rect f3498s;

    /* renamed from: s0 */
    RunnableC0730g.C0732b f3499s0;

    /* renamed from: t */
    final RectF f3500t;

    /* renamed from: t0 */
    final C0652a0 f3501t0;

    /* renamed from: u */
    AbstractC0662h f3502u;

    /* renamed from: u0 */
    private AbstractC0678t f3503u0;

    /* renamed from: v */
    LayoutManager f3504v;

    /* renamed from: v0 */
    private List<AbstractC0678t> f3505v0;

    /* renamed from: w */
    AbstractC0682w f3506w;

    /* renamed from: w0 */
    boolean f3507w0;

    /* renamed from: x */
    final List<AbstractC0682w> f3508x;

    /* renamed from: x0 */
    boolean f3509x0;

    /* renamed from: y */
    final ArrayList<AbstractC0673o> f3510y;

    /* renamed from: y0 */
    private AbstractC0668m.AbstractC0670b f3511y0;

    /* renamed from: z */
    private final ArrayList<AbstractC0677s> f3512z;

    /* renamed from: z0 */
    boolean f3513z0;

    /* loaded from: classes.dex */
    public static abstract class LayoutManager {

        /* renamed from: a */
        C0702c f3514a;

        /* renamed from: b */
        RecyclerView f3515b;

        /* renamed from: c */
        private final C0758u.AbstractC0760b f3516c;

        /* renamed from: d */
        private final C0758u.AbstractC0760b f3517d;

        /* renamed from: e */
        C0758u f3518e;

        /* renamed from: f */
        C0758u f3519f;

        /* renamed from: g */
        AbstractC0686z f3520g;

        /* renamed from: h */
        boolean f3521h = false;

        /* renamed from: i */
        boolean f3522i = false;

        /* renamed from: j */
        boolean f3523j = false;

        /* renamed from: k */
        private boolean f3524k = true;

        /* renamed from: l */
        private boolean f3525l = true;

        /* renamed from: m */
        int f3526m;

        /* renamed from: n */
        boolean f3527n;

        /* renamed from: o */
        private int f3528o;

        /* renamed from: p */
        private int f3529p;

        /* renamed from: q */
        private int f3530q;

        /* renamed from: r */
        private int f3531r;

        /* loaded from: classes.dex */
        public static class Properties {
            public int orientation;
            public boolean reverseLayout;
            public int spanCount;
            public boolean stackFromEnd;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$a */
        /* loaded from: classes.dex */
        public class C0648a implements C0758u.AbstractC0760b {
            C0648a() {
                LayoutManager.this = r1;
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: a */
            public View mo4019a(int i) {
                return LayoutManager.this.mo3955T(i);
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: b */
            public int mo4020b(View view) {
                return LayoutManager.this.mo3967b0(view) - ((ViewGroup.MarginLayoutParams) ((C0674p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: c */
            public int mo4021c() {
                return LayoutManager.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: d */
            public int mo4022d() {
                return LayoutManager.this.mo4010v0() - LayoutManager.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: e */
            public int mo4023e(View view) {
                return LayoutManager.this.mo3970e0(view) + ((ViewGroup.MarginLayoutParams) ((C0674p) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$b */
        /* loaded from: classes.dex */
        public class C0649b implements C0758u.AbstractC0760b {
            C0649b() {
                LayoutManager.this = r1;
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: a */
            public View mo4019a(int i) {
                return LayoutManager.this.mo3955T(i);
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: b */
            public int mo4020b(View view) {
                return LayoutManager.this.mo3972f0(view) - ((ViewGroup.MarginLayoutParams) ((C0674p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: c */
            public int mo4021c() {
                return LayoutManager.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: d */
            public int mo4022d() {
                return LayoutManager.this.mo3980h0() - LayoutManager.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.C0758u.AbstractC0760b
            /* renamed from: e */
            public int mo4023e(View view) {
                return LayoutManager.this.mo3964Z(view) + ((ViewGroup.MarginLayoutParams) ((C0674p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$c */
        /* loaded from: classes.dex */
        public interface AbstractC0650c {
            /* renamed from: a */
            void mo4024a(int i, int i2);
        }

        public LayoutManager() {
            C0648a c0648a = new C0648a();
            this.f3516c = c0648a;
            C0649b c0649b = new C0649b();
            this.f3517d = c0649b;
            this.f3518e = new C0758u(c0648a);
            this.f3519f = new C0758u(c0649b);
        }

        /* renamed from: A0 */
        private boolean m3634A0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int mo4010v0 = mo4010v0() - getPaddingRight();
            int mo3980h0 = mo3980h0() - getPaddingBottom();
            Rect rect = this.f3515b.f3496r;
            mo3966a0(focusedChild, rect);
            return rect.left - i < mo4010v0 && rect.right - i > paddingLeft && rect.top - i2 < mo3980h0 && rect.bottom - i2 > paddingTop;
        }

        /* renamed from: E0 */
        private static boolean m3635E0(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 <= 0 || i == i3) {
                if (mode == Integer.MIN_VALUE) {
                    return size >= i;
                } else if (mode == 0) {
                    return true;
                } else {
                    return mode == 1073741824 && size == i;
                }
            }
            return false;
        }

        /* renamed from: F1 */
        private void m3636F1(C0681v c0681v, int i, View view) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0.shouldIgnore()) {
                return;
            }
            if (m3529j0.isInvalid() && !m3529j0.isRemoved() && !this.f3515b.f3502u.hasStableIds()) {
                mo3920A1(i);
                c0681v.mo4214C(m3529j0);
                return;
            }
            mo3932I(i);
            c0681v.mo4215D(view);
            this.f3515b.f3490o.mo4596k(m3529j0);
        }

        /* renamed from: J */
        private void m3637J(int i, View view) {
            this.f3514a.mo4389d(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
            if (r5 == 1073741824) goto L8;
         */
        /* renamed from: V */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int m3638V(int i, int i2, int i3, int i4, boolean z) {
            int max = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 == -1) {
                        if (i2 != Integer.MIN_VALUE) {
                            if (i2 != 0) {
                            }
                        }
                        i4 = max;
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i2 = 1073741824;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = max;
                }
                i2 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        /* renamed from: W */
        private int[] m3639W(View view, Rect rect) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int mo4010v0 = mo4010v0() - getPaddingRight();
            int mo3980h0 = mo3980h0() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - paddingLeft;
            int min = Math.min(0, i);
            int i2 = top - paddingTop;
            int min2 = Math.min(0, i2);
            int i3 = width - mo4010v0;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - mo3980h0);
            if (mo3985k0() != 1) {
                if (min == 0) {
                    min = Math.min(i, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        /* renamed from: p0 */
        public static Properties m3640p0(Context context, AttributeSet attributeSet, int i, int i2) {
            Properties properties = new Properties();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1249d.f6117f, i, i2);
            properties.orientation = obtainStyledAttributes.getInt(C1249d.f6118g, 1);
            properties.spanCount = obtainStyledAttributes.getInt(C1249d.f6128q, 1);
            properties.reverseLayout = obtainStyledAttributes.getBoolean(C1249d.f6127p, false);
            properties.stackFromEnd = obtainStyledAttributes.getBoolean(C1249d.f6129r, false);
            obtainStyledAttributes.recycle();
            return properties;
        }

        /* renamed from: q */
        private void m3641q(View view, int i, boolean z) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (z || m3529j0.isRemoved()) {
                this.f3515b.f3490o.mo4587b(m3529j0);
            } else {
                this.f3515b.f3490o.mo4600p(m3529j0);
            }
            C0674p c0674p = (C0674p) view.getLayoutParams();
            if (m3529j0.wasReturnedFromScrap() || m3529j0.isScrap()) {
                if (m3529j0.isScrap()) {
                    m3529j0.unScrap();
                } else {
                    m3529j0.clearReturnedFromScrapFlag();
                }
                this.f3514a.mo4388c(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f3515b) {
                int mo4396m = this.f3514a.mo4396m(view);
                if (i == -1) {
                    i = this.f3514a.mo4392g();
                }
                if (mo4396m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f3515b.indexOfChild(view) + this.f3515b.mo3774Q());
                } else if (mo4396m != i) {
                    this.f3515b.f3504v.mo3937K0(mo4396m, i);
                }
            } else {
                this.f3514a.mo4386a(view, i, false);
                c0674p.f3577c = true;
                AbstractC0686z abstractC0686z = this.f3520g;
                if (abstractC0686z != null && abstractC0686z.mo4263h()) {
                    this.f3520g.mo4266k(view);
                }
            }
            if (c0674p.f3578d) {
                m3529j0.itemView.invalidate();
                c0674p.f3578d = false;
            }
        }

        /* renamed from: y */
        public static int m3642y(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        /* renamed from: A */
        public void mo3688A(int i, AbstractC0650c abstractC0650c) {
        }

        /* renamed from: A1 */
        public void mo3920A1(int i) {
            if (mo3955T(i) != null) {
                this.f3514a.mo4400q(i);
            }
        }

        /* renamed from: B */
        public int mo3690B(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: B0 */
        public final boolean mo3921B0() {
            return this.f3525l;
        }

        /* renamed from: B1 */
        public boolean mo3922B1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return mo3924C1(recyclerView, view, rect, z, false);
        }

        /* renamed from: C */
        public int mo3643C(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: C0 */
        public boolean mo3923C0(C0681v c0681v, C0652a0 c0652a0) {
            return false;
        }

        /* renamed from: C1 */
        public boolean mo3924C1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] m3639W = m3639W(view, rect);
            int i = m3639W[0];
            int i2 = m3639W[1];
            if ((!z2 || m3634A0(recyclerView, i, i2)) && !(i == 0 && i2 == 0)) {
                if (z) {
                    recyclerView.scrollBy(i, i2);
                } else {
                    recyclerView.mo3868p1(i, i2);
                }
                return true;
            }
            return false;
        }

        /* renamed from: D */
        public int mo3644D(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: D0 */
        public boolean mo3925D0() {
            return this.f3524k;
        }

        /* renamed from: D1 */
        public void mo3926D1() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* renamed from: E */
        public int mo3691E(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: E1 */
        public void mo3927E1() {
            this.f3521h = true;
        }

        /* renamed from: F */
        public int mo3646F(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: F0 */
        public boolean mo3928F0() {
            AbstractC0686z abstractC0686z = this.f3520g;
            return abstractC0686z != null && abstractC0686z.mo4263h();
        }

        /* renamed from: G */
        public int mo3647G(C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: G0 */
        public boolean mo3929G0(View view, boolean z, boolean z2) {
            boolean z3 = this.f3518e.mo4580b(view, 24579) && this.f3519f.mo4580b(view, 24579);
            return z ? z3 : !z3;
        }

        /* renamed from: G1 */
        public int mo3648G1(int i, C0681v c0681v, C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: H */
        public void mo3930H(C0681v c0681v) {
            for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
                m3636F1(c0681v, mo3956U, mo3955T(mo3956U));
            }
        }

        /* renamed from: H0 */
        public void mo3931H0(View view, int i, int i2, int i3, int i4) {
            Rect rect = ((C0674p) view.getLayoutParams()).f3576b;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        /* renamed from: H1 */
        public void mo3692H1(int i) {
        }

        /* renamed from: I */
        public void mo3932I(int i) {
            m3637J(i, mo3955T(i));
        }

        /* renamed from: I0 */
        public void mo3933I0(View view, int i, int i2, int i3, int i4) {
            C0674p c0674p = (C0674p) view.getLayoutParams();
            Rect rect = c0674p.f3576b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c0674p).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c0674p).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c0674p).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin);
        }

        /* renamed from: I1 */
        public int mo3649I1(int i, C0681v c0681v, C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: J0 */
        public void mo3934J0(View view, int i, int i2) {
            C0674p c0674p = (C0674p) view.getLayoutParams();
            Rect mo3850n0 = this.f3515b.mo3850n0(view);
            int i3 = i + mo3850n0.left + mo3850n0.right;
            int i4 = i2 + mo3850n0.top + mo3850n0.bottom;
            int m3638V = m3638V(mo4010v0(), mo4012w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0674p).leftMargin + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin + i3, ((ViewGroup.MarginLayoutParams) c0674p).width, mo3721v());
            int m3638V2 = m3638V(mo3980h0(), mo3981i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c0674p).topMargin + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) c0674p).height, mo3722w());
            if (mo3951Q1(view, m3638V, m3638V2, c0674p)) {
                view.measure(m3638V, m3638V2);
            }
        }

        @Deprecated
        /* renamed from: J1 */
        public void mo3935J1(boolean z) {
            this.f3523j = z;
        }

        /* renamed from: K */
        void mo3936K(RecyclerView recyclerView) {
            this.f3522i = true;
            mo3948P0(recyclerView);
        }

        /* renamed from: K0 */
        public void mo3937K0(int i, int i2) {
            View mo3955T = mo3955T(i);
            if (mo3955T != null) {
                mo3932I(i);
                mo4001s(mo3955T, i2);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f3515b.toString());
        }

        /* renamed from: K1 */
        void mo3938K1(RecyclerView recyclerView) {
            mo3941L1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* renamed from: L */
        void mo3939L(RecyclerView recyclerView, C0681v c0681v) {
            this.f3522i = false;
            mo3699R0(recyclerView, c0681v);
        }

        /* renamed from: L0 */
        public void mo3940L0(int i) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                recyclerView.mo3753D0(i);
            }
        }

        /* renamed from: L1 */
        void mo3941L1(int i, int i2) {
            this.f3530q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.f3528o = mode;
            if (mode == 0 && !RecyclerView.f3430c) {
                this.f3530q = 0;
            }
            this.f3531r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f3529p = mode2;
            if (mode2 != 0 || RecyclerView.f3430c) {
                return;
            }
            this.f3531r = 0;
        }

        /* renamed from: M */
        public View mo3942M(View view) {
            View mo3778T;
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView == null || (mo3778T = recyclerView.mo3778T(view)) == null || this.f3514a.mo4397n(mo3778T)) {
                return null;
            }
            return mo3778T;
        }

        /* renamed from: M0 */
        public void mo3943M0(int i) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                recyclerView.mo3754E0(i);
            }
        }

        /* renamed from: M1 */
        public void mo3944M1(int i, int i2) {
            this.f3515b.setMeasuredDimension(i, i2);
        }

        /* renamed from: N */
        public View mo3697N(int i) {
            int mo3956U = mo3956U();
            for (int i2 = 0; i2 < mo3956U; i2++) {
                View mo3955T = mo3955T(i2);
                AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(mo3955T);
                if (m3529j0 != null && m3529j0.getLayoutPosition() == i && !m3529j0.shouldIgnore() && (this.f3515b.f3501t0.mo4030e() || !m3529j0.isRemoved())) {
                    return mo3955T;
                }
            }
            return null;
        }

        /* renamed from: N0 */
        public void mo3945N0(AbstractC0662h abstractC0662h, AbstractC0662h abstractC0662h2) {
        }

        /* renamed from: N1 */
        public void mo3650N1(Rect rect, int i, int i2) {
            mo3944M1(m3642y(i, rect.width() + getPaddingLeft() + getPaddingRight(), mo3991n0()), m3642y(i2, rect.height() + getPaddingTop() + getPaddingBottom(), mo3989m0()));
        }

        /* renamed from: O */
        public abstract C0674p mo3651O();

        /* renamed from: O0 */
        public boolean mo3946O0(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* renamed from: O1 */
        void mo3947O1(int i, int i2) {
            int mo3956U = mo3956U();
            if (mo3956U == 0) {
                this.f3515b.mo3914x(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int i6 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i7 = 0; i7 < mo3956U; i7++) {
                View mo3955T = mo3955T(i7);
                Rect rect = this.f3515b.f3496r;
                mo3966a0(mo3955T, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.f3515b.f3496r.set(i5, i6, i3, i4);
            mo3650N1(this.f3515b.f3496r, i, i2);
        }

        /* renamed from: P */
        public C0674p mo3653P(Context context, AttributeSet attributeSet) {
            return new C0674p(context, attributeSet);
        }

        /* renamed from: P0 */
        public void mo3948P0(RecyclerView recyclerView) {
        }

        /* renamed from: P1 */
        void mo3949P1(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f3515b = null;
                this.f3514a = null;
                height = 0;
                this.f3530q = 0;
            } else {
                this.f3515b = recyclerView;
                this.f3514a = recyclerView.f3488n;
                this.f3530q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.f3531r = height;
            this.f3528o = 1073741824;
            this.f3529p = 1073741824;
        }

        /* renamed from: Q */
        public C0674p mo3654Q(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof C0674p ? new C0674p((C0674p) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0674p((ViewGroup.MarginLayoutParams) layoutParams) : new C0674p(layoutParams);
        }

        @Deprecated
        /* renamed from: Q0 */
        public void mo3950Q0(RecyclerView recyclerView) {
        }

        /* renamed from: Q1 */
        public boolean mo3951Q1(View view, int i, int i2, C0674p c0674p) {
            return view.isLayoutRequested() || !this.f3524k || !m3635E0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0674p).width) || !m3635E0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0674p).height);
        }

        /* renamed from: R */
        public int mo3952R() {
            return -1;
        }

        /* renamed from: R0 */
        public void mo3699R0(RecyclerView recyclerView, C0681v c0681v) {
            mo3950Q0(recyclerView);
        }

        /* renamed from: R1 */
        boolean mo3700R1() {
            return false;
        }

        /* renamed from: S */
        public int mo3953S(View view) {
            return ((C0674p) view.getLayoutParams()).f3576b.bottom;
        }

        /* renamed from: S0 */
        public View mo3655S0(View view, int i, C0681v c0681v, C0652a0 c0652a0) {
            return null;
        }

        /* renamed from: S1 */
        public boolean mo3954S1(View view, int i, int i2, C0674p c0674p) {
            return !this.f3524k || !m3635E0(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c0674p).width) || !m3635E0(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c0674p).height);
        }

        /* renamed from: T */
        public View mo3955T(int i) {
            C0702c c0702c = this.f3514a;
            if (c0702c != null) {
                return c0702c.mo4391f(i);
            }
            return null;
        }

        /* renamed from: T0 */
        public void mo3701T0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3515b;
            mo3957U0(recyclerView.f3482k, recyclerView.f3501t0, accessibilityEvent);
        }

        /* renamed from: T1 */
        public void mo3702T1(RecyclerView recyclerView, C0652a0 c0652a0, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* renamed from: U */
        public int mo3956U() {
            C0702c c0702c = this.f3514a;
            if (c0702c != null) {
                return c0702c.mo4392g();
            }
            return 0;
        }

        /* renamed from: U0 */
        public void mo3957U0(C0681v c0681v, C0652a0 c0652a0, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f3515b.canScrollVertically(-1) && !this.f3515b.canScrollHorizontally(-1) && !this.f3515b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            AbstractC0662h abstractC0662h = this.f3515b.f3502u;
            if (abstractC0662h == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC0662h.getItemCount());
        }

        /* renamed from: U1 */
        public void mo3958U1(AbstractC0686z abstractC0686z) {
            AbstractC0686z abstractC0686z2 = this.f3520g;
            if (abstractC0686z2 != null && abstractC0686z != abstractC0686z2 && abstractC0686z2.mo4263h()) {
                this.f3520g.mo4273r();
            }
            this.f3520g = abstractC0686z;
            abstractC0686z.mo4272q(this.f3515b, this);
        }

        /* renamed from: V0 */
        public void mo3959V0(C1098c c1098c) {
            RecyclerView recyclerView = this.f3515b;
            mo3961W0(recyclerView.f3482k, recyclerView.f3501t0, c1098c);
        }

        /* renamed from: V1 */
        void mo3960V1() {
            AbstractC0686z abstractC0686z = this.f3520g;
            if (abstractC0686z != null) {
                abstractC0686z.mo4273r();
            }
        }

        /* renamed from: W0 */
        public void mo3961W0(C0681v c0681v, C0652a0 c0652a0, C1098c c1098c) {
            if (this.f3515b.canScrollVertically(-1) || this.f3515b.canScrollHorizontally(-1)) {
                c1098c.mo6013a(8192);
                c1098c.mo6057y0(true);
            }
            if (this.f3515b.canScrollVertically(1) || this.f3515b.canScrollHorizontally(1)) {
                c1098c.mo6013a(4096);
                c1098c.mo6057y0(true);
            }
            c1098c.mo6021e0(C1098c.C1100b.m6180b(mo3672r0(c0681v, c0652a0), mo3657Y(c0681v, c0652a0), mo3923C0(c0681v, c0652a0), mo4002s0(c0681v, c0652a0)));
        }

        /* renamed from: W1 */
        public boolean mo3656W1() {
            return false;
        }

        /* renamed from: X */
        public boolean mo3962X() {
            RecyclerView recyclerView = this.f3515b;
            return recyclerView != null && recyclerView.f3492p;
        }

        /* renamed from: X0 */
        public void mo3963X0(View view, C1098c c1098c) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0 == null || m3529j0.isRemoved() || this.f3514a.mo4397n(m3529j0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f3515b;
            mo3658Y0(recyclerView.f3482k, recyclerView.f3501t0, view, c1098c);
        }

        /* renamed from: Y */
        public int mo3657Y(C0681v c0681v, C0652a0 c0652a0) {
            return -1;
        }

        /* renamed from: Y0 */
        public void mo3658Y0(C0681v c0681v, C0652a0 c0652a0, View view, C1098c c1098c) {
        }

        /* renamed from: Z */
        public int mo3964Z(View view) {
            return view.getBottom() + mo3953S(view);
        }

        /* renamed from: Z0 */
        public View mo3965Z0(View view, int i) {
            return null;
        }

        /* renamed from: a0 */
        public void mo3966a0(View view, Rect rect) {
            RecyclerView.m3530k0(view, rect);
        }

        /* renamed from: a1 */
        public void mo3660a1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: b0 */
        public int mo3967b0(View view) {
            return view.getLeft() - mo3987l0(view);
        }

        /* renamed from: b1 */
        public void mo3661b1(RecyclerView recyclerView) {
        }

        /* renamed from: c0 */
        public int mo3968c0(View view) {
            Rect rect = ((C0674p) view.getLayoutParams()).f3576b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* renamed from: c1 */
        public void mo3662c1(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* renamed from: d0 */
        public int mo3969d0(View view) {
            Rect rect = ((C0674p) view.getLayoutParams()).f3576b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* renamed from: d1 */
        public void mo3663d1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: e0 */
        public int mo3970e0(View view) {
            return view.getRight() + mo3998q0(view);
        }

        /* renamed from: e1 */
        public void mo3971e1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: f0 */
        public int mo3972f0(View view) {
            return view.getTop() - mo4005t0(view);
        }

        /* renamed from: f1 */
        public void mo3664f1(RecyclerView recyclerView, int i, int i2, Object obj) {
            mo3971e1(recyclerView, i, i2);
        }

        /* renamed from: g0 */
        public View mo3973g0() {
            View focusedChild;
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f3514a.mo4397n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* renamed from: g1 */
        public void mo3665g1(C0681v c0681v, C0652a0 c0652a0) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return C1132w.m6257F(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return C1132w.m6259G(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* renamed from: h0 */
        public int mo3980h0() {
            return this.f3531r;
        }

        /* renamed from: h1 */
        public void mo3667h1(C0652a0 c0652a0) {
        }

        /* renamed from: i0 */
        public int mo3981i0() {
            return this.f3529p;
        }

        /* renamed from: i1 */
        public void mo3982i1(C0681v c0681v, C0652a0 c0652a0, int i, int i2) {
            this.f3515b.mo3914x(i, i2);
        }

        /* renamed from: j0 */
        public int mo3983j0() {
            RecyclerView recyclerView = this.f3515b;
            AbstractC0662h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        @Deprecated
        /* renamed from: j1 */
        public boolean mo3984j1(RecyclerView recyclerView, View view, View view2) {
            return mo3928F0() || recyclerView.mo3915x0();
        }

        /* renamed from: k0 */
        public int mo3985k0() {
            return C1132w.m6249B(this.f3515b);
        }

        /* renamed from: k1 */
        public boolean mo3986k1(RecyclerView recyclerView, C0652a0 c0652a0, View view, View view2) {
            return mo3984j1(recyclerView, view, view2);
        }

        /* renamed from: l0 */
        public int mo3987l0(View view) {
            return ((C0674p) view.getLayoutParams()).f3576b.left;
        }

        /* renamed from: l1 */
        public void mo3714l1(Parcelable parcelable) {
        }

        /* renamed from: m */
        public void mo3988m(View view) {
            mo3990n(view, -1);
        }

        /* renamed from: m0 */
        public int mo3989m0() {
            return C1132w.m6251C(this.f3515b);
        }

        /* renamed from: m1 */
        public Parcelable mo3716m1() {
            return null;
        }

        /* renamed from: n */
        public void mo3990n(View view, int i) {
            m3641q(view, i, true);
        }

        /* renamed from: n0 */
        public int mo3991n0() {
            return C1132w.m6253D(this.f3515b);
        }

        /* renamed from: n1 */
        public void mo3992n1(int i) {
        }

        /* renamed from: o */
        public void mo3993o(View view) {
            mo3996p(view, -1);
        }

        /* renamed from: o0 */
        public int mo3994o0(View view) {
            return ((C0674p) view.getLayoutParams()).mo4192l();
        }

        /* renamed from: o1 */
        void mo3995o1(AbstractC0686z abstractC0686z) {
            if (this.f3520g == abstractC0686z) {
                this.f3520g = null;
            }
        }

        /* renamed from: p */
        public void mo3996p(View view, int i) {
            m3641q(view, i, false);
        }

        /* renamed from: p1 */
        public boolean mo3997p1(int i, Bundle bundle) {
            RecyclerView recyclerView = this.f3515b;
            return mo3999q1(recyclerView.f3482k, recyclerView.f3501t0, i, bundle);
        }

        /* renamed from: q0 */
        public int mo3998q0(View view) {
            return ((C0674p) view.getLayoutParams()).f3576b.right;
        }

        /* renamed from: q1 */
        public boolean mo3999q1(C0681v c0681v, C0652a0 c0652a0, int i, Bundle bundle) {
            int mo3980h0;
            int mo4010v0;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                mo3980h0 = recyclerView.canScrollVertically(1) ? (mo3980h0() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.f3515b.canScrollHorizontally(1)) {
                    mo4010v0 = (mo4010v0() - getPaddingLeft()) - getPaddingRight();
                    i2 = mo3980h0;
                    i3 = mo4010v0;
                }
                i2 = mo3980h0;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                mo3980h0 = recyclerView.canScrollVertically(-1) ? -((mo3980h0() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.f3515b.canScrollHorizontally(-1)) {
                    mo4010v0 = -((mo4010v0() - getPaddingLeft()) - getPaddingRight());
                    i2 = mo3980h0;
                    i3 = mo4010v0;
                }
                i2 = mo3980h0;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f3515b.mo3878s1(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* renamed from: r */
        public void mo3720r(String str) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                recyclerView.mo3866p(str);
            }
        }

        /* renamed from: r0 */
        public int mo3672r0(C0681v c0681v, C0652a0 c0652a0) {
            return -1;
        }

        /* renamed from: r1 */
        public boolean mo4000r1(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.f3515b;
            return mo4003s1(recyclerView.f3482k, recyclerView.f3501t0, view, i, bundle);
        }

        /* renamed from: s */
        public void mo4001s(View view, int i) {
            mo4004t(view, i, (C0674p) view.getLayoutParams());
        }

        /* renamed from: s0 */
        public int mo4002s0(C0681v c0681v, C0652a0 c0652a0) {
            return 0;
        }

        /* renamed from: s1 */
        public boolean mo4003s1(C0681v c0681v, C0652a0 c0652a0, View view, int i, Bundle bundle) {
            return false;
        }

        /* renamed from: t */
        public void mo4004t(View view, int i, C0674p c0674p) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0.isRemoved()) {
                this.f3515b.f3490o.mo4587b(m3529j0);
            } else {
                this.f3515b.f3490o.mo4600p(m3529j0);
            }
            this.f3514a.mo4388c(view, i, c0674p, m3529j0.isRemoved());
        }

        /* renamed from: t0 */
        public int mo4005t0(View view) {
            return ((C0674p) view.getLayoutParams()).f3576b.top;
        }

        /* renamed from: t1 */
        public void mo4006t1() {
            for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
                this.f3514a.mo4400q(mo3956U);
            }
        }

        /* renamed from: u */
        public void mo4007u(View view, Rect rect) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.mo3850n0(view));
            }
        }

        /* renamed from: u0 */
        public void mo4008u0(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C0674p) view.getLayoutParams()).f3576b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f3515b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f3515b.f3500t;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* renamed from: u1 */
        public void mo4009u1(C0681v c0681v) {
            for (int mo3956U = mo3956U() - 1; mo3956U >= 0; mo3956U--) {
                if (!RecyclerView.m3529j0(mo3955T(mo3956U)).shouldIgnore()) {
                    mo4015x1(mo3956U, c0681v);
                }
            }
        }

        /* renamed from: v */
        public boolean mo3721v() {
            return false;
        }

        /* renamed from: v0 */
        public int mo4010v0() {
            return this.f3530q;
        }

        /* renamed from: v1 */
        void mo4011v1(C0681v c0681v) {
            int mo4232j = c0681v.mo4232j();
            for (int i = mo4232j - 1; i >= 0; i--) {
                View mo4236n = c0681v.mo4236n(i);
                AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(mo4236n);
                if (!m3529j0.shouldIgnore()) {
                    m3529j0.setIsRecyclable(false);
                    if (m3529j0.isTmpDetached()) {
                        this.f3515b.removeDetachedView(mo4236n, false);
                    }
                    AbstractC0668m abstractC0668m = this.f3515b.f3472b0;
                    if (abstractC0668m != null) {
                        abstractC0668m.mo4166j(m3529j0);
                    }
                    m3529j0.setIsRecyclable(true);
                    c0681v.mo4245y(mo4236n);
                }
            }
            c0681v.mo4227e();
            if (mo4232j > 0) {
                this.f3515b.invalidate();
            }
        }

        /* renamed from: w */
        public boolean mo3722w() {
            return false;
        }

        /* renamed from: w0 */
        public int mo4012w0() {
            return this.f3528o;
        }

        /* renamed from: w1 */
        public void mo4013w1(View view, C0681v c0681v) {
            mo4018z1(view);
            c0681v.mo4213B(view);
        }

        /* renamed from: x */
        public boolean mo3674x(C0674p c0674p) {
            return c0674p != null;
        }

        /* renamed from: x0 */
        public boolean mo4014x0() {
            int mo3956U = mo3956U();
            for (int i = 0; i < mo3956U; i++) {
                ViewGroup.LayoutParams layoutParams = mo3955T(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: x1 */
        public void mo4015x1(int i, C0681v c0681v) {
            View mo3955T = mo3955T(i);
            mo3920A1(i);
            c0681v.mo4213B(mo3955T);
        }

        /* renamed from: y0 */
        public boolean mo4016y0() {
            return this.f3522i;
        }

        /* renamed from: y1 */
        public boolean mo4017y1(Runnable runnable) {
            RecyclerView recyclerView = this.f3515b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* renamed from: z */
        public void mo3725z(int i, int i2, C0652a0 c0652a0, AbstractC0650c abstractC0650c) {
        }

        /* renamed from: z0 */
        public boolean mo3726z0() {
            return this.f3523j;
        }

        /* renamed from: z1 */
        public void mo4018z1(View view) {
            this.f3514a.mo4399p(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* loaded from: classes.dex */
    public class RunnableC0651a implements Runnable {
        RunnableC0651a() {
            RecyclerView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f3447G || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f3439B) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f3453J) {
                recyclerView2.f3451I = true;
            } else {
                recyclerView2.mo3909v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    /* loaded from: classes.dex */
    public static class C0652a0 {

        /* renamed from: b */
        private SparseArray<Object> f3536b;

        /* renamed from: m */
        int f3547m;

        /* renamed from: n */
        long f3548n;

        /* renamed from: o */
        int f3549o;

        /* renamed from: p */
        int f3550p;

        /* renamed from: q */
        int f3551q;

        /* renamed from: a */
        int f3535a = -1;

        /* renamed from: c */
        int f3537c = 0;

        /* renamed from: d */
        int f3538d = 0;

        /* renamed from: e */
        int f3539e = 1;

        /* renamed from: f */
        int f3540f = 0;

        /* renamed from: g */
        boolean f3541g = false;

        /* renamed from: h */
        boolean f3542h = false;

        /* renamed from: i */
        boolean f3543i = false;

        /* renamed from: j */
        boolean f3544j = false;

        /* renamed from: k */
        boolean f3545k = false;

        /* renamed from: l */
        boolean f3546l = false;

        /* renamed from: a */
        void mo4026a(int i) {
            if ((this.f3539e & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f3539e));
        }

        /* renamed from: b */
        public int mo4027b() {
            return this.f3542h ? this.f3537c - this.f3538d : this.f3540f;
        }

        /* renamed from: c */
        public int mo4028c() {
            return this.f3535a;
        }

        /* renamed from: d */
        public boolean mo4029d() {
            return this.f3535a != -1;
        }

        /* renamed from: e */
        public boolean mo4030e() {
            return this.f3542h;
        }

        /* renamed from: f */
        public void mo4031f(AbstractC0662h abstractC0662h) {
            this.f3539e = 1;
            this.f3540f = abstractC0662h.getItemCount();
            this.f3542h = false;
            this.f3543i = false;
            this.f3544j = false;
        }

        /* renamed from: g */
        public boolean mo4032g() {
            return this.f3546l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f3535a + ", mData=" + this.f3536b + ", mItemCount=" + this.f3540f + ", mIsMeasuring=" + this.f3544j + ", mPreviousLayoutItemCount=" + this.f3537c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3538d + ", mStructureChanged=" + this.f3541g + ", mInPreLayout=" + this.f3542h + ", mRunSimpleAnimations=" + this.f3545k + ", mRunPredictiveAnimations=" + this.f3546l + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* loaded from: classes.dex */
    public class RunnableC0653b implements Runnable {
        RunnableC0653b() {
            RecyclerView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0668m abstractC0668m = RecyclerView.this.f3472b0;
            if (abstractC0668m != null) {
                abstractC0668m.mo4177u();
            }
            RecyclerView.this.f3513z0 = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0654b0 {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* loaded from: classes.dex */
    class animationInterpolatorC0655c implements Interpolator {
        animationInterpolatorC0655c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c0 */
    /* loaded from: classes.dex */
    public class RunnableC0656c0 implements Runnable {

        /* renamed from: a */
        private int f3553a;

        /* renamed from: b */
        private int f3554b;

        /* renamed from: c */
        OverScroller f3555c;

        /* renamed from: d */
        Interpolator f3556d;

        /* renamed from: e */
        private boolean f3557e = false;

        /* renamed from: f */
        private boolean f3558f = false;

        RunnableC0656c0() {
            RecyclerView.this = r3;
            Interpolator interpolator = RecyclerView.f3436i;
            this.f3556d = interpolator;
            this.f3555c = new OverScroller(r3.getContext(), interpolator);
        }

        /* renamed from: a */
        private int m3793a(int i, int i2) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            return Math.min((int) (((abs / width) + 1.0f) * 300.0f), (int) GSYVideoView.CHANGE_DELAY_TIME);
        }

        /* renamed from: c */
        private void m3794c() {
            RecyclerView.this.removeCallbacks(this);
            C1132w.m6303f0(RecyclerView.this, this);
        }

        /* renamed from: b */
        public void mo4036b(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f3554b = 0;
            this.f3553a = 0;
            Interpolator interpolator = this.f3556d;
            Interpolator interpolator2 = RecyclerView.f3436i;
            if (interpolator != interpolator2) {
                this.f3556d = interpolator2;
                this.f3555c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f3555c.fling(0, 0, i, i2, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
            mo4037d();
        }

        /* renamed from: d */
        void mo4037d() {
            if (this.f3557e) {
                this.f3558f = true;
            } else {
                m3794c();
            }
        }

        /* renamed from: e */
        public void mo4038e(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = m3793a(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.f3436i;
            }
            if (this.f3556d != interpolator) {
                this.f3556d = interpolator;
                this.f3555c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f3554b = 0;
            this.f3553a = 0;
            RecyclerView.this.setScrollState(2);
            this.f3555c.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f3555c.computeScrollOffset();
            }
            mo4037d();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3504v == null) {
                stop();
                return;
            }
            this.f3558f = false;
            this.f3557e = true;
            recyclerView.mo3909v();
            OverScroller overScroller = this.f3555c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f3553a;
                int i4 = currY - this.f3554b;
                this.f3553a = currX;
                this.f3554b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f3448G0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.mo3756G(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f3448G0;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.mo3906u(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f3502u != null) {
                    int[] iArr3 = recyclerView3.f3448G0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.mo3846k1(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f3448G0;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i3 -= i2;
                    i4 -= i;
                    AbstractC0686z abstractC0686z = recyclerView4.f3504v.f3520g;
                    if (abstractC0686z != null && !abstractC0686z.mo4262g() && abstractC0686z.mo4263h()) {
                        int mo4027b = RecyclerView.this.f3501t0.mo4027b();
                        if (mo4027b == 0) {
                            abstractC0686z.mo4273r();
                        } else {
                            if (abstractC0686z.mo4261f() >= mo4027b) {
                                abstractC0686z.mo4271p(mo4027b - 1);
                            }
                            abstractC0686z.mo4265j(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.f3510y.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f3448G0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.mo3758H(i2, i, i3, i4, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f3448G0;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.mo3762J(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                AbstractC0686z abstractC0686z2 = RecyclerView.this.f3504v.f3520g;
                if ((abstractC0686z2 != null && abstractC0686z2.mo4262g()) || !z) {
                    mo4037d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC0730g runnableC0730g = recyclerView7.f3497r0;
                    if (runnableC0730g != null) {
                        runnableC0730g.mo4469f(recyclerView7, i2, i);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.mo3785a(i7, currVelocity);
                    }
                    if (RecyclerView.f3432e) {
                        RecyclerView.this.f3499s0.mo4475b();
                    }
                }
            }
            AbstractC0686z abstractC0686z3 = RecyclerView.this.f3504v.f3520g;
            if (abstractC0686z3 != null && abstractC0686z3.mo4262g()) {
                abstractC0686z3.mo4265j(0, 0);
            }
            this.f3557e = false;
            if (this.f3558f) {
                m3794c();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.mo3916x1(1);
        }

        public void stop() {
            RecyclerView.this.removeCallbacks(this);
            this.f3555c.abortAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* loaded from: classes.dex */
    public class C0657d implements C0761v.AbstractC0763b {
        C0657d() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0761v.AbstractC0763b
        /* renamed from: a */
        public void mo4041a(AbstractC0658d0 abstractC0658d0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3504v.mo4013w1(abstractC0658d0.itemView, recyclerView.f3482k);
        }

        @Override // androidx.recyclerview.widget.C0761v.AbstractC0763b
        /* renamed from: b */
        public void mo4042b(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2) {
            RecyclerView.this.mo3849m(abstractC0658d0, c0671c, c0671c2);
        }

        @Override // androidx.recyclerview.widget.C0761v.AbstractC0763b
        /* renamed from: c */
        public void mo4043c(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2) {
            RecyclerView.this.f3482k.mo4220J(abstractC0658d0);
            RecyclerView.this.mo3852o(abstractC0658d0, c0671c, c0671c2);
        }

        @Override // androidx.recyclerview.widget.C0761v.AbstractC0763b
        /* renamed from: d */
        public void mo4044d(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2) {
            abstractC0658d0.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z = recyclerView.f3463P;
            AbstractC0668m abstractC0668m = recyclerView.f3472b0;
            if (z) {
                if (!abstractC0668m.mo4159b(abstractC0658d0, abstractC0658d0, c0671c, c0671c2)) {
                    return;
                }
            } else if (!abstractC0668m.mo4161d(abstractC0658d0, c0671c, c0671c2)) {
                return;
            }
            RecyclerView.this.mo3775Q0();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d0 */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0658d0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();

        /* renamed from: PENDING_ACCESSIBILITY_STATE_NOT_SET */
        static final int f28095xba570acf = -1;
        public final View itemView;
        AbstractC0662h<? extends AbstractC0658d0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC0658d0 mShadowedHolder = null;
        AbstractC0658d0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C0681v mScrapContainer = null;
        boolean mInChangeScrap = false;

        /* renamed from: mWasImportantForAccessibilityBeforeHidden */
        private int f28096x6e507114 = 0;
        int mPendingAccessibilityState = -1;

        public AbstractC0658d0(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(FLAG_ADAPTER_FULLUPDATE);
            } else if ((FLAG_ADAPTER_FULLUPDATE & this.mFlags) != 0) {
            } else {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        /* renamed from: doesTransientStatePreventRecycling */
        boolean m32997x4121b6b8() {
            return (this.mFlags & 16) == 0 && C1132w.m6277P(this.itemView);
        }

        void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.mo3811e0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final AbstractC0662h<? extends AbstractC0658d0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            AbstractC0662h adapter;
            int mo3811e0;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (mo3811e0 = this.mOwnerRecyclerView.mo3811e0(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, mo3811e0);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & FLAG_ADAPTER_FULLUPDATE) == 0) {
                List<Object> list = this.mPayloads;
                return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
            }
            return FULLUPDATE_PAYLOADS;
        }

        boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !C1132w.m6277P(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((C0674p) this.itemView.getLayoutParams()).f3577c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i == -1) {
                i = C1132w.m6342z(this.itemView);
            }
            this.f28096x6e507114 = i;
            recyclerView.mo3851n1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.mo3851n1(this, this.f28096x6e507114);
            this.f28096x6e507114 = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.f28096x6e507114 = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.m3538s(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        public final void setIsRecyclable(boolean z) {
            int i;
            int i2 = this.mIsRecyclableCount;
            int i3 = z ? i2 - 1 : i2 + 1;
            this.mIsRecyclableCount = i3;
            if (i3 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i3 == 1) {
                i = this.mFlags | 16;
            } else if (!z || i3 != 0) {
                return;
            } else {
                i = this.mFlags & (-17);
            }
            this.mFlags = i;
        }

        void setScrapContainer(C0681v c0681v, boolean z) {
            this.mScrapContainer = c0681v;
            this.mInChangeScrap = z;
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & FLAG_IGNORE) != 0;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        void unScrap() {
            this.mScrapContainer.mo4220J(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* loaded from: classes.dex */
    public class C0659e implements C0702c.AbstractC0704b {
        C0659e() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: a */
        public View mo4088a(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: b */
        public void mo4089b(View view) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0 != null) {
                m3529j0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: c */
        public int mo4090c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: d */
        public void mo4091d() {
            int mo4090c = mo4090c();
            for (int i = 0; i < mo4090c; i++) {
                View mo4088a = mo4088a(i);
                RecyclerView.this.mo3748A(mo4088a);
                mo4088a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: e */
        public int mo4092e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: f */
        public AbstractC0658d0 mo4093f(View view) {
            return RecyclerView.m3529j0(view);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: g */
        public void mo4094g(int i) {
            AbstractC0658d0 m3529j0;
            View mo4088a = mo4088a(i);
            if (mo4088a != null && (m3529j0 = RecyclerView.m3529j0(mo4088a)) != null) {
                if (m3529j0.isTmpDetached() && !m3529j0.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + m3529j0 + RecyclerView.this.mo3774Q());
                }
                m3529j0.addFlags(LogType.UNEXP);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: h */
        public void mo4095h(View view) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0 != null) {
                m3529j0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: i */
        public void mo4096i(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.mo3918z(view);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: j */
        public void mo4097j(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.mo3748A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.C0702c.AbstractC0704b
        /* renamed from: k */
        public void mo4098k(View view, int i, ViewGroup.LayoutParams layoutParams) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0 != null) {
                if (!m3529j0.isTmpDetached() && !m3529j0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + m3529j0 + RecyclerView.this.mo3774Q());
                }
                m3529j0.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* loaded from: classes.dex */
    public class C0660f implements C0698a.AbstractC0699a {
        C0660f() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: a */
        public void mo4099a(int i, int i2) {
            RecyclerView.this.mo3757G0(i, i2);
            RecyclerView.this.f3507w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: b */
        public void mo4100b(C0698a.C0700b c0700b) {
            mo4107i(c0700b);
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: c */
        public void mo4101c(int i, int i2, Object obj) {
            RecyclerView.this.mo3750A1(i, i2, obj);
            RecyclerView.this.f3509x0 = true;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: d */
        public void mo4102d(C0698a.C0700b c0700b) {
            mo4107i(c0700b);
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: e */
        public AbstractC0658d0 mo4103e(int i) {
            AbstractC0658d0 mo3791c0 = RecyclerView.this.mo3791c0(i, true);
            if (mo3791c0 != null && !RecyclerView.this.f3488n.mo4397n(mo3791c0.itemView)) {
                return mo3791c0;
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: f */
        public void mo4104f(int i, int i2) {
            RecyclerView.this.mo3759H0(i, i2, false);
            RecyclerView.this.f3507w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: g */
        public void mo4105g(int i, int i2) {
            RecyclerView.this.mo3755F0(i, i2);
            RecyclerView.this.f3507w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0698a.AbstractC0699a
        /* renamed from: h */
        public void mo4106h(int i, int i2) {
            RecyclerView.this.mo3759H0(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3507w0 = true;
            recyclerView.f3501t0.f3538d += i2;
        }

        /* renamed from: i */
        void mo4107i(C0698a.C0700b c0700b) {
            int i = c0700b.f3675a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f3504v.mo3660a1(recyclerView, c0700b.f3676b, c0700b.f3678d);
            } else if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f3504v.mo3663d1(recyclerView2, c0700b.f3676b, c0700b.f3678d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f3504v.mo3664f1(recyclerView3, c0700b.f3676b, c0700b.f3678d, c0700b.f3677c);
            } else if (i != 8) {
            } else {
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f3504v.mo3662c1(recyclerView4, c0700b.f3676b, c0700b.f3678d, 1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0661g {

        /* renamed from: a */
        static final /* synthetic */ int[] f3563a;

        static {
            int[] iArr = new int[AbstractC0662h.EnumC0663a.values().length];
            f3563a = iArr;
            try {
                iArr[AbstractC0662h.EnumC0663a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3563a[AbstractC0662h.EnumC0663a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0662h<VH extends AbstractC0658d0> {
        private final C0664i mObservable = new C0664i();
        private boolean mHasStableIds = false;
        private EnumC0663a mStateRestorationPolicy = EnumC0663a.ALLOW;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        /* loaded from: classes.dex */
        public enum EnumC0663a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void bindViewHolder(VH vh, int i) {
            boolean z = vh.mBindingAdapter == null;
            if (z) {
                vh.mPosition = i;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i);
                }
                vh.setFlags(1, 519);
                C1024d.m5866a("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            if (z) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof C0674p) {
                    ((C0674p) layoutParams).f3577c = true;
                }
                C1024d.m5867b();
            }
        }

        boolean canRestoreState() {
            int i = C0661g.f3563a[this.mStateRestorationPolicy.ordinal()];
            if (i != 1) {
                return i != 2 || getItemCount() > 0;
            }
            return false;
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                C1024d.m5866a("RV CreateView");
                VH mo33103onCreateViewHolder = mo33103onCreateViewHolder(viewGroup, i);
                if (mo33103onCreateViewHolder.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                mo33103onCreateViewHolder.mItemViewType = i;
                return mo33103onCreateViewHolder;
            } finally {
                C1024d.m5867b();
            }
        }

        public int findRelativeAdapterPositionIn(AbstractC0662h<? extends AbstractC0658d0> abstractC0662h, AbstractC0658d0 abstractC0658d0, int i) {
            if (abstractC0662h == this) {
                return i;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public final EnumC0663a getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.mo4141a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.mo4142b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.mo4144d(i, 1);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.mo4145e(i, 1, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.mo4146f(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.mo4143c(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.mo4144d(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.mo4145e(i, i2, obj);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.mo4146f(i, i2);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.mo4147g(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.mo4147g(i, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        /* renamed from: onCreateViewHolder */
        public abstract VH mo33103onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void registerAdapterDataObserver(AbstractC0665j abstractC0665j) {
            this.mObservable.registerObserver(abstractC0665j);
        }

        public void setHasStableIds(boolean z) {
            if (!hasObservers()) {
                this.mHasStableIds = z;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void setStateRestorationPolicy(EnumC0663a enumC0663a) {
            this.mStateRestorationPolicy = enumC0663a;
            this.mObservable.mo4148h();
        }

        public void unregisterAdapterDataObserver(AbstractC0665j abstractC0665j) {
            this.mObservable.unregisterObserver(abstractC0665j);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* loaded from: classes.dex */
    public static class C0664i extends Observable<AbstractC0665j> {
        C0664i() {
        }

        /* renamed from: a */
        public boolean mo4141a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void mo4142b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4149a();
            }
        }

        /* renamed from: c */
        public void mo4143c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4153e(i, i2, 1);
            }
        }

        /* renamed from: d */
        public void mo4144d(int i, int i2) {
            mo4145e(i, i2, null);
        }

        /* renamed from: e */
        public void mo4145e(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4151c(i, i2, obj);
            }
        }

        /* renamed from: f */
        public void mo4146f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4152d(i, i2);
            }
        }

        /* renamed from: g */
        public void mo4147g(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4154f(i, i2);
            }
        }

        /* renamed from: h */
        public void mo4148h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0665j) ((Observable) this).mObservers.get(size)).mo4155g();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0665j {
        /* renamed from: a */
        public void mo4149a() {
        }

        /* renamed from: b */
        public void mo4150b(int i, int i2) {
        }

        /* renamed from: c */
        public void mo4151c(int i, int i2, Object obj) {
            mo4150b(i, i2);
        }

        /* renamed from: d */
        public void mo4152d(int i, int i2) {
        }

        /* renamed from: e */
        public void mo4153e(int i, int i2, int i3) {
        }

        /* renamed from: f */
        public void mo4154f(int i, int i2) {
        }

        /* renamed from: g */
        public void mo4155g() {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* loaded from: classes.dex */
    public interface AbstractC0666k {
        /* renamed from: a */
        int mo4156a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* loaded from: classes.dex */
    public static class C0667l {
        /* renamed from: a */
        protected EdgeEffect mo4157a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0668m {

        /* renamed from: a */
        private AbstractC0670b f3564a = null;

        /* renamed from: b */
        private ArrayList<AbstractC0669a> f3565b = new ArrayList<>();

        /* renamed from: c */
        private long f3566c = 120;

        /* renamed from: d */
        private long f3567d = 120;

        /* renamed from: e */
        private long f3568e = 250;

        /* renamed from: f */
        private long f3569f = 250;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$a */
        /* loaded from: classes.dex */
        public interface AbstractC0669a {
            /* renamed from: a */
            void mo4179a();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$b */
        /* loaded from: classes.dex */
        public interface AbstractC0670b {
            /* renamed from: a */
            void mo4180a(AbstractC0658d0 abstractC0658d0);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$c */
        /* loaded from: classes.dex */
        public static class C0671c {

            /* renamed from: a */
            public int f3570a;

            /* renamed from: b */
            public int f3571b;

            /* renamed from: c */
            public int f3572c;

            /* renamed from: d */
            public int f3573d;

            /* renamed from: a */
            public C0671c mo4181a(AbstractC0658d0 abstractC0658d0) {
                return mo4182b(abstractC0658d0, 0);
            }

            /* renamed from: b */
            public C0671c mo4182b(AbstractC0658d0 abstractC0658d0, int i) {
                View view = abstractC0658d0.itemView;
                this.f3570a = view.getLeft();
                this.f3571b = view.getTop();
                this.f3572c = view.getRight();
                this.f3573d = view.getBottom();
                return this;
            }
        }

        /* renamed from: e */
        static int m3839e(AbstractC0658d0 abstractC0658d0) {
            int i = abstractC0658d0.mFlags & 14;
            if (abstractC0658d0.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = abstractC0658d0.getOldPosition();
            int absoluteAdapterPosition = abstractC0658d0.getAbsoluteAdapterPosition();
            return (oldPosition == -1 || absoluteAdapterPosition == -1 || oldPosition == absoluteAdapterPosition) ? i : i | IjkMediaMeta.FF_PROFILE_H264_INTRA;
        }

        /* renamed from: a */
        public abstract boolean mo4158a(AbstractC0658d0 abstractC0658d0, C0671c c0671c, C0671c c0671c2);

        /* renamed from: b */
        public abstract boolean mo4159b(AbstractC0658d0 abstractC0658d0, AbstractC0658d0 abstractC0658d02, C0671c c0671c, C0671c c0671c2);

        /* renamed from: c */
        public abstract boolean mo4160c(AbstractC0658d0 abstractC0658d0, C0671c c0671c, C0671c c0671c2);

        /* renamed from: d */
        public abstract boolean mo4161d(AbstractC0658d0 abstractC0658d0, C0671c c0671c, C0671c c0671c2);

        /* renamed from: f */
        public abstract boolean mo4162f(AbstractC0658d0 abstractC0658d0);

        /* renamed from: g */
        public boolean mo4163g(AbstractC0658d0 abstractC0658d0, List<Object> list) {
            return mo4162f(abstractC0658d0);
        }

        /* renamed from: h */
        public final void mo4164h(AbstractC0658d0 abstractC0658d0) {
            mo4174r(abstractC0658d0);
            AbstractC0670b abstractC0670b = this.f3564a;
            if (abstractC0670b != null) {
                abstractC0670b.mo4180a(abstractC0658d0);
            }
        }

        /* renamed from: i */
        public final void mo4165i() {
            int size = this.f3565b.size();
            for (int i = 0; i < size; i++) {
                this.f3565b.get(i).mo4179a();
            }
            this.f3565b.clear();
        }

        /* renamed from: j */
        public abstract void mo4166j(AbstractC0658d0 abstractC0658d0);

        /* renamed from: k */
        public abstract void mo4167k();

        /* renamed from: l */
        public long mo4168l() {
            return this.f3566c;
        }

        /* renamed from: m */
        public long mo4169m() {
            return this.f3569f;
        }

        /* renamed from: n */
        public long mo4170n() {
            return this.f3568e;
        }

        /* renamed from: o */
        public long mo4171o() {
            return this.f3567d;
        }

        /* renamed from: p */
        public abstract boolean mo4172p();

        /* renamed from: q */
        public C0671c mo4173q() {
            return new C0671c();
        }

        /* renamed from: r */
        public void mo4174r(AbstractC0658d0 abstractC0658d0) {
        }

        /* renamed from: s */
        public C0671c mo4175s(C0652a0 c0652a0, AbstractC0658d0 abstractC0658d0) {
            return mo4173q().mo4181a(abstractC0658d0);
        }

        /* renamed from: t */
        public C0671c mo4176t(C0652a0 c0652a0, AbstractC0658d0 abstractC0658d0, int i, List<Object> list) {
            return mo4173q().mo4181a(abstractC0658d0);
        }

        /* renamed from: u */
        public abstract void mo4177u();

        /* renamed from: v */
        void mo4178v(AbstractC0670b abstractC0670b) {
            this.f3564a = abstractC0670b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* loaded from: classes.dex */
    public class C0672n implements AbstractC0668m.AbstractC0670b {
        C0672n() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0668m.AbstractC0670b
        /* renamed from: a */
        public void mo4180a(AbstractC0658d0 abstractC0658d0) {
            abstractC0658d0.setIsRecyclable(true);
            if (abstractC0658d0.mShadowedHolder != null && abstractC0658d0.mShadowingHolder == null) {
                abstractC0658d0.mShadowedHolder = null;
            }
            abstractC0658d0.mShadowingHolder = null;
            if (abstractC0658d0.shouldBeKeptAsChild() || RecyclerView.this.mo3784Z0(abstractC0658d0.itemView) || !abstractC0658d0.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC0658d0.itemView, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0673o {
        @Deprecated
        /* renamed from: c */
        public void mo4183c(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: d */
        public void mo4184d(Rect rect, View view, RecyclerView recyclerView, C0652a0 c0652a0) {
            mo4183c(rect, ((C0674p) view.getLayoutParams()).mo4192l(), recyclerView);
        }

        @Deprecated
        /* renamed from: e */
        public void mo4185e(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: f */
        public void mo4186f(Canvas canvas, RecyclerView recyclerView, C0652a0 c0652a0) {
            mo4185e(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: g */
        public void mo4187g(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: h */
        public void mo4188h(Canvas canvas, RecyclerView recyclerView, C0652a0 c0652a0) {
            mo4187g(canvas, recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* loaded from: classes.dex */
    public static class C0674p extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC0658d0 f3575a;

        /* renamed from: b */
        final Rect f3576b = new Rect();

        /* renamed from: c */
        boolean f3577c = true;

        /* renamed from: d */
        boolean f3578d = false;

        public C0674p(int i, int i2) {
            super(i, i2);
        }

        public C0674p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0674p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0674p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0674p(C0674p c0674p) {
            super((ViewGroup.LayoutParams) c0674p);
        }

        /* renamed from: C */
        public boolean mo4189C() {
            return this.f3575a.isUpdated();
        }

        /* renamed from: D */
        public boolean mo4190D() {
            return this.f3575a.isRemoved();
        }

        /* renamed from: E */
        public boolean mo4191E() {
            return this.f3575a.isInvalid();
        }

        /* renamed from: l */
        public int mo4192l() {
            return this.f3575a.getLayoutPosition();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* loaded from: classes.dex */
    public interface AbstractC0675q {
        /* renamed from: a */
        void mo4193a(View view);

        /* renamed from: b */
        void mo4194b(View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0676r {
        /* renamed from: a */
        public abstract boolean mo4195a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* loaded from: classes.dex */
    public interface AbstractC0677s {
        boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: onRequestDisallowInterceptTouchEvent */
        void mo32987x839c8bb2(boolean z);

        void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0678t {
        /* renamed from: a */
        public void mo4199a(RecyclerView recyclerView, int i) {
        }

        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* loaded from: classes.dex */
    public static class C0679u {

        /* renamed from: a */
        SparseArray<C0680a> f3579a = new SparseArray<>();

        /* renamed from: b */
        private int f3580b = 0;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$u$a */
        /* loaded from: classes.dex */
        public static class C0680a {

            /* renamed from: a */
            final ArrayList<AbstractC0658d0> f3581a = new ArrayList<>();

            /* renamed from: b */
            int f3582b = 5;

            /* renamed from: c */
            long f3583c = 0;

            /* renamed from: d */
            long f3584d = 0;

            C0680a() {
            }
        }

        /* renamed from: g */
        private C0680a m3881g(int i) {
            C0680a c0680a = this.f3579a.get(i);
            if (c0680a == null) {
                C0680a c0680a2 = new C0680a();
                this.f3579a.put(i, c0680a2);
                return c0680a2;
            }
            return c0680a;
        }

        /* renamed from: a */
        void mo4201a() {
            this.f3580b++;
        }

        /* renamed from: b */
        public void mo4202b() {
            for (int i = 0; i < this.f3579a.size(); i++) {
                this.f3579a.valueAt(i).f3581a.clear();
            }
        }

        /* renamed from: c */
        void mo4203c() {
            this.f3580b--;
        }

        /* renamed from: d */
        void mo4204d(int i, long j) {
            C0680a m3881g = m3881g(i);
            m3881g.f3584d = mo4209j(m3881g.f3584d, j);
        }

        /* renamed from: e */
        void mo4205e(int i, long j) {
            C0680a m3881g = m3881g(i);
            m3881g.f3583c = mo4209j(m3881g.f3583c, j);
        }

        /* renamed from: f */
        public AbstractC0658d0 mo4206f(int i) {
            C0680a c0680a = this.f3579a.get(i);
            if (c0680a == null || c0680a.f3581a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0658d0> arrayList = c0680a.f3581a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: h */
        void mo4207h(AbstractC0662h abstractC0662h, AbstractC0662h abstractC0662h2, boolean z) {
            if (abstractC0662h != null) {
                mo4203c();
            }
            if (!z && this.f3580b == 0) {
                mo4202b();
            }
            if (abstractC0662h2 != null) {
                mo4201a();
            }
        }

        /* renamed from: i */
        public void mo4208i(AbstractC0658d0 abstractC0658d0) {
            int itemViewType = abstractC0658d0.getItemViewType();
            ArrayList<AbstractC0658d0> arrayList = m3881g(itemViewType).f3581a;
            if (this.f3579a.get(itemViewType).f3582b <= arrayList.size()) {
                return;
            }
            abstractC0658d0.resetInternal();
            arrayList.add(abstractC0658d0);
        }

        /* renamed from: j */
        long mo4209j(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: k */
        boolean mo4210k(int i, long j, long j2) {
            long j3 = m3881g(i).f3584d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: l */
        boolean mo4211l(int i, long j, long j2) {
            long j3 = m3881g(i).f3583c;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$v */
    /* loaded from: classes.dex */
    public final class C0681v {

        /* renamed from: a */
        final ArrayList<AbstractC0658d0> f3585a;

        /* renamed from: d */
        private final List<AbstractC0658d0> f3588d;

        /* renamed from: g */
        C0679u f3591g;

        /* renamed from: h */
        private AbstractC0654b0 f3592h;

        /* renamed from: b */
        ArrayList<AbstractC0658d0> f3586b = null;

        /* renamed from: c */
        final ArrayList<AbstractC0658d0> f3587c = new ArrayList<>();

        /* renamed from: e */
        private int f3589e = 2;

        /* renamed from: f */
        int f3590f = 2;

        public C0681v() {
            RecyclerView.this = r2;
            ArrayList<AbstractC0658d0> arrayList = new ArrayList<>();
            this.f3585a = arrayList;
            this.f3588d = Collections.unmodifiableList(arrayList);
        }

        /* renamed from: H */
        private boolean m3893H(AbstractC0658d0 abstractC0658d0, int i, int i2, long j) {
            abstractC0658d0.mBindingAdapter = null;
            abstractC0658d0.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = abstractC0658d0.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j == Long.MAX_VALUE || this.f3591g.mo4210k(itemViewType, nanoTime, j)) {
                RecyclerView.this.f3502u.bindViewHolder(abstractC0658d0, i);
                this.f3591g.mo4204d(abstractC0658d0.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
                m3894b(abstractC0658d0);
                if (!RecyclerView.this.f3501t0.mo4030e()) {
                    return true;
                }
                abstractC0658d0.mPreLayoutPosition = i2;
                return true;
            }
            return false;
        }

        /* renamed from: b */
        private void m3894b(AbstractC0658d0 abstractC0658d0) {
            if (RecyclerView.this.mo3912w0()) {
                View view = abstractC0658d0.itemView;
                if (C1132w.m6342z(view) == 0) {
                    C1132w.m6341y0(view, 1);
                }
                C0752q c0752q = RecyclerView.this.f3438A0;
                if (c0752q == null) {
                    return;
                }
                C1065a mo4552n = c0752q.mo4552n();
                if (mo4552n instanceof C0752q.C0753a) {
                    ((C0752q.C0753a) mo4552n).mo4559o(view);
                }
                C1132w.m6319n0(view, mo4552n);
            }
        }

        /* renamed from: q */
        private void m3895q(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m3895q((ViewGroup) childAt, true);
                }
            }
            if (!z) {
                return;
            }
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
                return;
            }
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }

        /* renamed from: r */
        private void m3896r(AbstractC0658d0 abstractC0658d0) {
            View view = abstractC0658d0.itemView;
            if (view instanceof ViewGroup) {
                m3895q((ViewGroup) view, false);
            }
        }

        /* renamed from: A */
        void mo4212A(int i) {
            mo4224a(this.f3587c.get(i), true);
            this.f3587c.remove(i);
        }

        /* renamed from: B */
        public void mo4213B(View view) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (m3529j0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (m3529j0.isScrap()) {
                m3529j0.unScrap();
            } else if (m3529j0.wasReturnedFromScrap()) {
                m3529j0.clearReturnedFromScrapFlag();
            }
            mo4214C(m3529j0);
            if (RecyclerView.this.f3472b0 == null || m3529j0.isRecyclable()) {
                return;
            }
            RecyclerView.this.f3472b0.mo4166j(m3529j0);
        }

        /* renamed from: C */
        void mo4214C(AbstractC0658d0 abstractC0658d0) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (abstractC0658d0.isScrap() || abstractC0658d0.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC0658d0.isScrap());
                sb.append(" isAttached:");
                if (abstractC0658d0.itemView.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.mo3774Q());
                throw new IllegalArgumentException(sb.toString());
            } else if (abstractC0658d0.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0658d0 + RecyclerView.this.mo3774Q());
            } else if (abstractC0658d0.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.mo3774Q());
            } else {
                boolean m32997x4121b6b8 = abstractC0658d0.m32997x4121b6b8();
                AbstractC0662h abstractC0662h = RecyclerView.this.f3502u;
                if ((abstractC0662h != null && m32997x4121b6b8 && abstractC0662h.onFailedToRecycleView(abstractC0658d0)) || abstractC0658d0.isRecyclable()) {
                    if (this.f3590f <= 0 || abstractC0658d0.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = this.f3587c.size();
                        if (size >= this.f3590f && size > 0) {
                            mo4212A(0);
                            size--;
                        }
                        if (RecyclerView.f3432e && size > 0 && !RecyclerView.this.f3499s0.mo4477d(abstractC0658d0.mPosition)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.f3499s0.mo4477d(this.f3587c.get(i).mPosition)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f3587c.add(size, abstractC0658d0);
                        z = true;
                    }
                    if (!z) {
                        mo4224a(abstractC0658d0, true);
                        z2 = z;
                        RecyclerView.this.f3490o.mo4601q(abstractC0658d0);
                        if (z2 || z3 || !m32997x4121b6b8) {
                            return;
                        }
                        abstractC0658d0.mBindingAdapter = null;
                        abstractC0658d0.mOwnerRecyclerView = null;
                        return;
                    }
                    z2 = z;
                }
                z3 = false;
                RecyclerView.this.f3490o.mo4601q(abstractC0658d0);
                if (z2) {
                }
            }
        }

        /* renamed from: D */
        void mo4215D(View view) {
            ArrayList<AbstractC0658d0> arrayList;
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            if (!m3529j0.hasAnyOfTheFlags(12) && m3529j0.isUpdated() && !RecyclerView.this.mo3869q(m3529j0)) {
                if (this.f3586b == null) {
                    this.f3586b = new ArrayList<>();
                }
                m3529j0.setScrapContainer(this, true);
                arrayList = this.f3586b;
            } else if (m3529j0.isInvalid() && !m3529j0.isRemoved() && !RecyclerView.this.f3502u.hasStableIds()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.mo3774Q());
            } else {
                m3529j0.setScrapContainer(this, false);
                arrayList = this.f3585a;
            }
            arrayList.add(m3529j0);
        }

        /* renamed from: E */
        void mo4216E(C0679u c0679u) {
            C0679u c0679u2 = this.f3591g;
            if (c0679u2 != null) {
                c0679u2.mo4203c();
            }
            this.f3591g = c0679u;
            if (c0679u == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f3591g.mo4201a();
        }

        /* renamed from: F */
        void mo4217F(AbstractC0654b0 abstractC0654b0) {
        }

        /* renamed from: G */
        public void mo4218G(int i) {
            this.f3589e = i;
            mo4221K();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0138  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01d4 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0187  */
        /* renamed from: I */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AbstractC0658d0 mo4219I(int i, boolean z, long j) {
            AbstractC0658d0 abstractC0658d0;
            boolean z2;
            AbstractC0658d0 abstractC0658d02;
            boolean z3;
            boolean m3893H;
            ViewGroup.LayoutParams layoutParams;
            C0674p c0674p;
            ViewGroup.LayoutParams generateLayoutParams;
            RecyclerView m3517X;
            if (i < 0 || i >= RecyclerView.this.f3501t0.mo4027b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.f3501t0.mo4027b() + RecyclerView.this.mo3774Q());
            }
            boolean z4 = true;
            if (RecyclerView.this.f3501t0.mo4030e()) {
                abstractC0658d0 = mo4230h(i);
                if (abstractC0658d0 != null) {
                    z2 = true;
                    if (abstractC0658d0 == null && (abstractC0658d0 = mo4235m(i, z)) != null) {
                        if (mo4222L(abstractC0658d0)) {
                            if (!z) {
                                abstractC0658d0.addFlags(4);
                                if (abstractC0658d0.isScrap()) {
                                    RecyclerView.this.removeDetachedView(abstractC0658d0.itemView, false);
                                    abstractC0658d0.unScrap();
                                } else if (abstractC0658d0.wasReturnedFromScrap()) {
                                    abstractC0658d0.clearReturnedFromScrapFlag();
                                }
                                mo4214C(abstractC0658d0);
                            }
                            abstractC0658d0 = null;
                        } else {
                            z2 = true;
                        }
                    }
                    if (abstractC0658d0 == null) {
                        int mo4365m = RecyclerView.this.f3486m.mo4365m(i);
                        if (mo4365m < 0 || mo4365m >= RecyclerView.this.f3502u.getItemCount()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + mo4365m + ").state:" + RecyclerView.this.f3501t0.mo4027b() + RecyclerView.this.mo3774Q());
                        }
                        int itemViewType = RecyclerView.this.f3502u.getItemViewType(mo4365m);
                        if (RecyclerView.this.f3502u.hasStableIds() && (abstractC0658d0 = mo4234l(RecyclerView.this.f3502u.getItemId(mo4365m), itemViewType, z)) != null) {
                            abstractC0658d0.mPosition = mo4365m;
                            z2 = true;
                        }
                        if (abstractC0658d0 == null && this.f3592h != null) {
                            throw null;
                        }
                        if (abstractC0658d0 == null) {
                            AbstractC0658d0 mo4206f = mo4231i().mo4206f(itemViewType);
                            if (mo4206f != null) {
                                mo4206f.resetInternal();
                                if (RecyclerView.f3429b) {
                                    m3896r(mo4206f);
                                }
                            }
                            abstractC0658d0 = mo4206f;
                        }
                        if (abstractC0658d0 == null) {
                            long nanoTime = RecyclerView.this.getNanoTime();
                            if (j != Long.MAX_VALUE && !this.f3591g.mo4211l(itemViewType, nanoTime, j)) {
                                return null;
                            }
                            RecyclerView recyclerView = RecyclerView.this;
                            AbstractC0658d0 createViewHolder = recyclerView.f3502u.createViewHolder(recyclerView, itemViewType);
                            if (RecyclerView.f3432e && (m3517X = RecyclerView.m3517X(createViewHolder.itemView)) != null) {
                                createViewHolder.mNestedRecyclerView = new WeakReference<>(m3517X);
                            }
                            this.f3591g.mo4205e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                            abstractC0658d02 = createViewHolder;
                            z3 = z2;
                            if (z3 && !RecyclerView.this.f3501t0.mo4030e() && abstractC0658d02.hasAnyOfTheFlags(8192)) {
                                abstractC0658d02.setFlags(0, 8192);
                                if (RecyclerView.this.f3501t0.f3545k) {
                                    RecyclerView recyclerView2 = RecyclerView.this;
                                    RecyclerView.this.mo3781V0(abstractC0658d02, recyclerView2.f3472b0.mo4176t(recyclerView2.f3501t0, abstractC0658d02, AbstractC0668m.m3839e(abstractC0658d02) | 4096, abstractC0658d02.getUnmodifiedPayloads()));
                                }
                            }
                            if (!RecyclerView.this.f3501t0.mo4030e() && abstractC0658d02.isBound()) {
                                abstractC0658d02.mPreLayoutPosition = i;
                            } else if (abstractC0658d02.isBound() || abstractC0658d02.needsUpdate() || abstractC0658d02.isInvalid()) {
                                m3893H = m3893H(abstractC0658d02, RecyclerView.this.f3486m.mo4365m(i), i, j);
                                layoutParams = abstractC0658d02.itemView.getLayoutParams();
                                if (layoutParams != null) {
                                    generateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                                    c0674p = (C0674p) layoutParams;
                                    c0674p.f3575a = abstractC0658d02;
                                    if (z3 || !m3893H) {
                                        z4 = false;
                                    }
                                    c0674p.f3578d = z4;
                                    return abstractC0658d02;
                                } else {
                                    generateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                                }
                                c0674p = (C0674p) generateLayoutParams;
                                abstractC0658d02.itemView.setLayoutParams(c0674p);
                                c0674p.f3575a = abstractC0658d02;
                                if (z3) {
                                }
                                z4 = false;
                                c0674p.f3578d = z4;
                                return abstractC0658d02;
                            }
                            m3893H = false;
                            layoutParams = abstractC0658d02.itemView.getLayoutParams();
                            if (layoutParams != null) {
                            }
                            c0674p = (C0674p) generateLayoutParams;
                            abstractC0658d02.itemView.setLayoutParams(c0674p);
                            c0674p.f3575a = abstractC0658d02;
                            if (z3) {
                            }
                            z4 = false;
                            c0674p.f3578d = z4;
                            return abstractC0658d02;
                        }
                    }
                    abstractC0658d02 = abstractC0658d0;
                    z3 = z2;
                    if (z3) {
                        abstractC0658d02.setFlags(0, 8192);
                        if (RecyclerView.this.f3501t0.f3545k) {
                        }
                    }
                    if (!RecyclerView.this.f3501t0.mo4030e()) {
                    }
                    if (abstractC0658d02.isBound()) {
                    }
                    m3893H = m3893H(abstractC0658d02, RecyclerView.this.f3486m.mo4365m(i), i, j);
                    layoutParams = abstractC0658d02.itemView.getLayoutParams();
                    if (layoutParams != null) {
                    }
                    c0674p = (C0674p) generateLayoutParams;
                    abstractC0658d02.itemView.setLayoutParams(c0674p);
                    c0674p.f3575a = abstractC0658d02;
                    if (z3) {
                    }
                    z4 = false;
                    c0674p.f3578d = z4;
                    return abstractC0658d02;
                }
            } else {
                abstractC0658d0 = null;
            }
            z2 = false;
            if (abstractC0658d0 == null) {
                if (mo4222L(abstractC0658d0)) {
                }
            }
            if (abstractC0658d0 == null) {
            }
            abstractC0658d02 = abstractC0658d0;
            z3 = z2;
            if (z3) {
            }
            if (!RecyclerView.this.f3501t0.mo4030e()) {
            }
            if (abstractC0658d02.isBound()) {
            }
            m3893H = m3893H(abstractC0658d02, RecyclerView.this.f3486m.mo4365m(i), i, j);
            layoutParams = abstractC0658d02.itemView.getLayoutParams();
            if (layoutParams != null) {
            }
            c0674p = (C0674p) generateLayoutParams;
            abstractC0658d02.itemView.setLayoutParams(c0674p);
            c0674p.f3575a = abstractC0658d02;
            if (z3) {
            }
            z4 = false;
            c0674p.f3578d = z4;
            return abstractC0658d02;
        }

        /* renamed from: J */
        void mo4220J(AbstractC0658d0 abstractC0658d0) {
            (abstractC0658d0.mInChangeScrap ? this.f3586b : this.f3585a).remove(abstractC0658d0);
            abstractC0658d0.mScrapContainer = null;
            abstractC0658d0.mInChangeScrap = false;
            abstractC0658d0.clearReturnedFromScrapFlag();
        }

        /* renamed from: K */
        public void mo4221K() {
            LayoutManager layoutManager = RecyclerView.this.f3504v;
            this.f3590f = this.f3589e + (layoutManager != null ? layoutManager.f3526m : 0);
            for (int size = this.f3587c.size() - 1; size >= 0 && this.f3587c.size() > this.f3590f; size--) {
                mo4212A(size);
            }
        }

        /* renamed from: L */
        boolean mo4222L(AbstractC0658d0 abstractC0658d0) {
            if (abstractC0658d0.isRemoved()) {
                return RecyclerView.this.f3501t0.mo4030e();
            }
            int i = abstractC0658d0.mPosition;
            if (i >= 0 && i < RecyclerView.this.f3502u.getItemCount()) {
                if (!RecyclerView.this.f3501t0.mo4030e() && RecyclerView.this.f3502u.getItemViewType(abstractC0658d0.mPosition) != abstractC0658d0.getItemViewType()) {
                    return false;
                }
                return !RecyclerView.this.f3502u.hasStableIds() || abstractC0658d0.getItemId() == RecyclerView.this.f3502u.getItemId(abstractC0658d0.mPosition);
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0658d0 + RecyclerView.this.mo3774Q());
        }

        /* renamed from: M */
        void mo4223M(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f3587c.size() - 1; size >= 0; size--) {
                AbstractC0658d0 abstractC0658d0 = this.f3587c.get(size);
                if (abstractC0658d0 != null && (i3 = abstractC0658d0.mPosition) >= i && i3 < i4) {
                    abstractC0658d0.addFlags(2);
                    mo4212A(size);
                }
            }
        }

        /* renamed from: a */
        public void mo4224a(AbstractC0658d0 abstractC0658d0, boolean z) {
            RecyclerView.m3538s(abstractC0658d0);
            View view = abstractC0658d0.itemView;
            C0752q c0752q = RecyclerView.this.f3438A0;
            if (c0752q != null) {
                C1065a mo4552n = c0752q.mo4552n();
                C1132w.m6319n0(view, mo4552n instanceof C0752q.C0753a ? ((C0752q.C0753a) mo4552n).mo4558n(view) : null);
            }
            if (z) {
                mo4229g(abstractC0658d0);
            }
            abstractC0658d0.mBindingAdapter = null;
            abstractC0658d0.mOwnerRecyclerView = null;
            mo4231i().mo4208i(abstractC0658d0);
        }

        /* renamed from: c */
        public void mo4225c() {
            this.f3585a.clear();
            mo4246z();
        }

        /* renamed from: d */
        void mo4226d() {
            int size = this.f3587c.size();
            for (int i = 0; i < size; i++) {
                this.f3587c.get(i).clearOldPosition();
            }
            int size2 = this.f3585a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f3585a.get(i2).clearOldPosition();
            }
            ArrayList<AbstractC0658d0> arrayList = this.f3586b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f3586b.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: e */
        void mo4227e() {
            this.f3585a.clear();
            ArrayList<AbstractC0658d0> arrayList = this.f3586b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        public int mo4228f(int i) {
            if (i >= 0 && i < RecyclerView.this.f3501t0.mo4027b()) {
                return !RecyclerView.this.f3501t0.mo4030e() ? i : RecyclerView.this.f3486m.mo4365m(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f3501t0.mo4027b() + RecyclerView.this.mo3774Q());
        }

        /* renamed from: g */
        void mo4229g(AbstractC0658d0 abstractC0658d0) {
            AbstractC0682w abstractC0682w = RecyclerView.this.f3506w;
            if (abstractC0682w != null) {
                abstractC0682w.mo4247a(abstractC0658d0);
            }
            int size = RecyclerView.this.f3508x.size();
            for (int i = 0; i < size; i++) {
                RecyclerView.this.f3508x.get(i).mo4247a(abstractC0658d0);
            }
            AbstractC0662h abstractC0662h = RecyclerView.this.f3502u;
            if (abstractC0662h != null) {
                abstractC0662h.onViewRecycled(abstractC0658d0);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3501t0 != null) {
                recyclerView.f3490o.mo4601q(abstractC0658d0);
            }
        }

        /* renamed from: h */
        AbstractC0658d0 mo4230h(int i) {
            int size;
            int mo4365m;
            ArrayList<AbstractC0658d0> arrayList = this.f3586b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC0658d0 abstractC0658d0 = this.f3586b.get(i2);
                    if (!abstractC0658d0.wasReturnedFromScrap() && abstractC0658d0.getLayoutPosition() == i) {
                        abstractC0658d0.addFlags(32);
                        return abstractC0658d0;
                    }
                }
                if (RecyclerView.this.f3502u.hasStableIds() && (mo4365m = RecyclerView.this.f3486m.mo4365m(i)) > 0 && mo4365m < RecyclerView.this.f3502u.getItemCount()) {
                    long itemId = RecyclerView.this.f3502u.getItemId(mo4365m);
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC0658d0 abstractC0658d02 = this.f3586b.get(i3);
                        if (!abstractC0658d02.wasReturnedFromScrap() && abstractC0658d02.getItemId() == itemId) {
                            abstractC0658d02.addFlags(32);
                            return abstractC0658d02;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: i */
        C0679u mo4231i() {
            if (this.f3591g == null) {
                this.f3591g = new C0679u();
            }
            return this.f3591g;
        }

        /* renamed from: j */
        int mo4232j() {
            return this.f3585a.size();
        }

        /* renamed from: k */
        public List<AbstractC0658d0> mo4233k() {
            return this.f3588d;
        }

        /* renamed from: l */
        AbstractC0658d0 mo4234l(long j, int i, boolean z) {
            for (int size = this.f3585a.size() - 1; size >= 0; size--) {
                AbstractC0658d0 abstractC0658d0 = this.f3585a.get(size);
                if (abstractC0658d0.getItemId() == j && !abstractC0658d0.wasReturnedFromScrap()) {
                    if (i == abstractC0658d0.getItemViewType()) {
                        abstractC0658d0.addFlags(32);
                        if (abstractC0658d0.isRemoved() && !RecyclerView.this.f3501t0.mo4030e()) {
                            abstractC0658d0.setFlags(2, 14);
                        }
                        return abstractC0658d0;
                    } else if (!z) {
                        this.f3585a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC0658d0.itemView, false);
                        mo4245y(abstractC0658d0.itemView);
                    }
                }
            }
            int size2 = this.f3587c.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    AbstractC0658d0 abstractC0658d02 = this.f3587c.get(size2);
                    if (abstractC0658d02.getItemId() == j && !abstractC0658d02.isAttachedToTransitionOverlay()) {
                        if (i == abstractC0658d02.getItemViewType()) {
                            if (!z) {
                                this.f3587c.remove(size2);
                            }
                            return abstractC0658d02;
                        } else if (!z) {
                            mo4212A(size2);
                            return null;
                        }
                    }
                } else {
                    return null;
                }
            }
        }

        /* renamed from: m */
        AbstractC0658d0 mo4235m(int i, boolean z) {
            View mo4390e;
            int size = this.f3585a.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0658d0 abstractC0658d0 = this.f3585a.get(i2);
                if (!abstractC0658d0.wasReturnedFromScrap() && abstractC0658d0.getLayoutPosition() == i && !abstractC0658d0.isInvalid() && (RecyclerView.this.f3501t0.f3542h || !abstractC0658d0.isRemoved())) {
                    abstractC0658d0.addFlags(32);
                    return abstractC0658d0;
                }
            }
            if (z || (mo4390e = RecyclerView.this.f3488n.mo4390e(i)) == null) {
                int size2 = this.f3587c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0658d0 abstractC0658d02 = this.f3587c.get(i3);
                    if (!abstractC0658d02.isInvalid() && abstractC0658d02.getLayoutPosition() == i && !abstractC0658d02.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f3587c.remove(i3);
                        }
                        return abstractC0658d02;
                    }
                }
                return null;
            }
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(mo4390e);
            RecyclerView.this.f3488n.mo4402s(mo4390e);
            int mo4396m = RecyclerView.this.f3488n.mo4396m(mo4390e);
            if (mo4396m != -1) {
                RecyclerView.this.f3488n.mo4389d(mo4396m);
                mo4215D(mo4390e);
                m3529j0.addFlags(8224);
                return m3529j0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + m3529j0 + RecyclerView.this.mo3774Q());
        }

        /* renamed from: n */
        View mo4236n(int i) {
            return this.f3585a.get(i).itemView;
        }

        /* renamed from: o */
        public View mo4237o(int i) {
            return mo4238p(i, false);
        }

        /* renamed from: p */
        View mo4238p(int i, boolean z) {
            return mo4219I(i, z, Long.MAX_VALUE).itemView;
        }

        /* renamed from: s */
        void mo4239s() {
            int size = this.f3587c.size();
            for (int i = 0; i < size; i++) {
                C0674p c0674p = (C0674p) this.f3587c.get(i).itemView.getLayoutParams();
                if (c0674p != null) {
                    c0674p.f3577c = true;
                }
            }
        }

        /* renamed from: t */
        void mo4240t() {
            int size = this.f3587c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0658d0 abstractC0658d0 = this.f3587c.get(i);
                if (abstractC0658d0 != null) {
                    abstractC0658d0.addFlags(6);
                    abstractC0658d0.addChangePayload(null);
                }
            }
            AbstractC0662h abstractC0662h = RecyclerView.this.f3502u;
            if (abstractC0662h == null || !abstractC0662h.hasStableIds()) {
                mo4246z();
            }
        }

        /* renamed from: u */
        void mo4241u(int i, int i2) {
            int size = this.f3587c.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0658d0 abstractC0658d0 = this.f3587c.get(i3);
                if (abstractC0658d0 != null && abstractC0658d0.mPosition >= i) {
                    abstractC0658d0.offsetPosition(i2, false);
                }
            }
        }

        /* renamed from: v */
        void mo4242v(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f3587c.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC0658d0 abstractC0658d0 = this.f3587c.get(i7);
                if (abstractC0658d0 != null && (i6 = abstractC0658d0.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        abstractC0658d0.offsetPosition(i2 - i, false);
                    } else {
                        abstractC0658d0.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: w */
        void mo4243w(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f3587c.size() - 1; size >= 0; size--) {
                AbstractC0658d0 abstractC0658d0 = this.f3587c.get(size);
                if (abstractC0658d0 != null) {
                    int i4 = abstractC0658d0.mPosition;
                    if (i4 >= i3) {
                        abstractC0658d0.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        abstractC0658d0.addFlags(8);
                        mo4212A(size);
                    }
                }
            }
        }

        /* renamed from: x */
        void mo4244x(AbstractC0662h abstractC0662h, AbstractC0662h abstractC0662h2, boolean z) {
            mo4225c();
            mo4231i().mo4207h(abstractC0662h, abstractC0662h2, z);
        }

        /* renamed from: y */
        void mo4245y(View view) {
            AbstractC0658d0 m3529j0 = RecyclerView.m3529j0(view);
            m3529j0.mScrapContainer = null;
            m3529j0.mInChangeScrap = false;
            m3529j0.clearReturnedFromScrapFlag();
            mo4214C(m3529j0);
        }

        /* renamed from: z */
        void mo4246z() {
            for (int size = this.f3587c.size() - 1; size >= 0; size--) {
                mo4212A(size);
            }
            this.f3587c.clear();
            if (RecyclerView.f3432e) {
                RecyclerView.this.f3499s0.mo4475b();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$w */
    /* loaded from: classes.dex */
    public interface AbstractC0682w {
        /* renamed from: a */
        void mo4247a(AbstractC0658d0 abstractC0658d0);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$x */
    /* loaded from: classes.dex */
    public class C0683x extends AbstractC0665j {
        C0683x() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: a */
        public void mo4149a() {
            RecyclerView.this.mo3866p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3501t0.f3541g = true;
            recyclerView.mo3779T0(true);
            if (!RecyclerView.this.f3486m.mo4368p()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: c */
        public void mo4151c(int i, int i2, Object obj) {
            RecyclerView.this.mo3866p(null);
            if (RecyclerView.this.f3486m.mo4370r(i, i2, obj)) {
                mo4248h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: d */
        public void mo4152d(int i, int i2) {
            RecyclerView.this.mo3866p(null);
            if (RecyclerView.this.f3486m.mo4371s(i, i2)) {
                mo4248h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: e */
        public void mo4153e(int i, int i2, int i3) {
            RecyclerView.this.mo3866p(null);
            if (RecyclerView.this.f3486m.mo4372t(i, i2, i3)) {
                mo4248h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: f */
        public void mo4154f(int i, int i2) {
            RecyclerView.this.mo3866p(null);
            if (RecyclerView.this.f3486m.mo4373u(i, i2)) {
                mo4248h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: g */
        public void mo4155g() {
            AbstractC0662h abstractC0662h;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3484l == null || (abstractC0662h = recyclerView.f3502u) == null || !abstractC0662h.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        /* renamed from: h */
        void mo4248h() {
            if (RecyclerView.f3431d) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f3441C && recyclerView.f3439B) {
                    C1132w.m6303f0(recyclerView, recyclerView.f3494q);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f3459M = true;
            recyclerView2.requestLayout();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$y */
    /* loaded from: classes.dex */
    public static class C0684y extends AbstractC1153a {
        public static final Parcelable.Creator<C0684y> CREATOR = new C0685a();

        /* renamed from: c */
        Parcelable f3595c;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$y$a */
        /* loaded from: classes.dex */
        class C0685a implements Parcelable.ClassLoaderCreator<C0684y> {
            C0685a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0684y createFromParcel(Parcel parcel) {
                return new C0684y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0684y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0684y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0684y[] newArray(int i) {
                return new C0684y[i];
            }
        }

        C0684y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3595c = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        C0684y(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        void mo4249C(C0684y c0684y) {
            this.f3595c = c0684y.f3595c;
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f3595c, 0);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$z */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0686z {

        /* renamed from: b */
        private RecyclerView f3597b;

        /* renamed from: c */
        private LayoutManager f3598c;

        /* renamed from: d */
        private boolean f3599d;

        /* renamed from: e */
        private boolean f3600e;

        /* renamed from: f */
        private View f3601f;

        /* renamed from: h */
        private boolean f3603h;

        /* renamed from: a */
        private int f3596a = -1;

        /* renamed from: g */
        private final C0687a f3602g = new C0687a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        /* loaded from: classes.dex */
        public static class C0687a {

            /* renamed from: a */
            private int f3604a;

            /* renamed from: b */
            private int f3605b;

            /* renamed from: c */
            private int f3606c;

            /* renamed from: d */
            private int f3607d;

            /* renamed from: e */
            private Interpolator f3608e;

            /* renamed from: f */
            private boolean f3609f;

            /* renamed from: g */
            private int f3610g;

            public C0687a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public C0687a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3607d = -1;
                this.f3609f = false;
                this.f3610g = 0;
                this.f3604a = i;
                this.f3605b = i2;
                this.f3606c = i3;
                this.f3608e = interpolator;
            }

            /* renamed from: e */
            private void m3962e() {
                if (this.f3608e == null || this.f3606c >= 1) {
                    if (this.f3606c < 1) {
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    return;
                }
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }

            /* renamed from: a */
            boolean mo4274a() {
                return this.f3607d >= 0;
            }

            /* renamed from: b */
            public void mo4275b(int i) {
                this.f3607d = i;
            }

            /* renamed from: c */
            void mo4276c(RecyclerView recyclerView) {
                int i = this.f3607d;
                if (i >= 0) {
                    this.f3607d = -1;
                    recyclerView.mo3919z0(i);
                    this.f3609f = false;
                } else if (!this.f3609f) {
                    this.f3610g = 0;
                } else {
                    m3962e();
                    recyclerView.f3495q0.mo4038e(this.f3604a, this.f3605b, this.f3606c, this.f3608e);
                    int i2 = this.f3610g + 1;
                    this.f3610g = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f3609f = false;
                }
            }

            /* renamed from: d */
            public void mo4277d(int i, int i2, int i3, Interpolator interpolator) {
                this.f3604a = i;
                this.f3605b = i2;
                this.f3606c = i3;
                this.f3608e = interpolator;
                this.f3609f = true;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$b */
        /* loaded from: classes.dex */
        public interface AbstractC0688b {
            /* renamed from: a */
            PointF mo3704a(int i);
        }

        /* renamed from: a */
        public PointF mo4256a(int i) {
            LayoutManager mo4260e = mo4260e();
            if (mo4260e instanceof AbstractC0688b) {
                return ((AbstractC0688b) mo4260e).mo3704a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + AbstractC0688b.class.getCanonicalName());
            return null;
        }

        /* renamed from: b */
        public View mo4257b(int i) {
            return this.f3597b.f3504v.mo3697N(i);
        }

        /* renamed from: c */
        public int mo4258c() {
            return this.f3597b.f3504v.mo3956U();
        }

        /* renamed from: d */
        public int mo4259d(View view) {
            return this.f3597b.mo3836h0(view);
        }

        /* renamed from: e */
        public LayoutManager mo4260e() {
            return this.f3598c;
        }

        /* renamed from: f */
        public int mo4261f() {
            return this.f3596a;
        }

        /* renamed from: g */
        public boolean mo4262g() {
            return this.f3599d;
        }

        /* renamed from: h */
        public boolean mo4263h() {
            return this.f3600e;
        }

        /* renamed from: i */
        public void mo4264i(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float sqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: j */
        void mo4265j(int i, int i2) {
            PointF mo4256a;
            RecyclerView recyclerView = this.f3597b;
            if (this.f3596a == -1 || recyclerView == null) {
                mo4273r();
            }
            if (this.f3599d && this.f3601f == null && this.f3598c != null && (mo4256a = mo4256a(this.f3596a)) != null) {
                float f = mo4256a.x;
                if (f != 0.0f || mo4256a.y != 0.0f) {
                    recyclerView.mo3846k1((int) Math.signum(f), (int) Math.signum(mo4256a.y), null);
                }
            }
            this.f3599d = false;
            View view = this.f3601f;
            if (view != null) {
                if (mo4259d(view) == this.f3596a) {
                    mo4270o(this.f3601f, recyclerView.f3501t0, this.f3602g);
                    this.f3602g.mo4276c(recyclerView);
                    mo4273r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f3601f = null;
                }
            }
            if (this.f3600e) {
                mo4267l(i, i2, recyclerView.f3501t0, this.f3602g);
                boolean mo4274a = this.f3602g.mo4274a();
                this.f3602g.mo4276c(recyclerView);
                if (!mo4274a || !this.f3600e) {
                    return;
                }
                this.f3599d = true;
                recyclerView.f3495q0.mo4037d();
            }
        }

        /* renamed from: k */
        protected void mo4266k(View view) {
            if (mo4259d(view) == mo4261f()) {
                this.f3601f = view;
            }
        }

        /* renamed from: l */
        protected abstract void mo4267l(int i, int i2, C0652a0 c0652a0, C0687a c0687a);

        /* renamed from: m */
        protected abstract void mo4268m();

        /* renamed from: n */
        protected abstract void mo4269n();

        /* renamed from: o */
        protected abstract void mo4270o(View view, C0652a0 c0652a0, C0687a c0687a);

        /* renamed from: p */
        public void mo4271p(int i) {
            this.f3596a = i;
        }

        /* renamed from: q */
        void mo4272q(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f3495q0.stop();
            if (this.f3603h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f3597b = recyclerView;
            this.f3598c = layoutManager;
            int i = this.f3596a;
            if (i != -1) {
                recyclerView.f3501t0.f3535a = i;
                this.f3600e = true;
                this.f3599d = true;
                this.f3601f = mo4257b(mo4261f());
                mo4268m();
                this.f3597b.f3495q0.mo4037d();
                this.f3603h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* renamed from: r */
        public final void mo4273r() {
            if (!this.f3600e) {
                return;
            }
            this.f3600e = false;
            mo4269n();
            this.f3597b.f3501t0.f3535a = -1;
            this.f3601f = null;
            this.f3596a = -1;
            this.f3599d = false;
            this.f3598c.mo3995o1(this);
            this.f3598c = null;
            this.f3597b = null;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f3429b = i == 18 || i == 19 || i == 20;
        f3430c = i >= 23;
        f3431d = i >= 16;
        f3432e = i >= 21;
        f3433f = i <= 15;
        f3434g = i <= 15;
        Class<?> cls = Integer.TYPE;
        f3435h = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f3436i = new animationInterpolatorC0655c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1246a.f6106a);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3480j = new C0683x();
        this.f3482k = new C0681v();
        this.f3490o = new C0761v();
        this.f3494q = new RunnableC0651a();
        this.f3496r = new Rect();
        this.f3498s = new Rect();
        this.f3500t = new RectF();
        this.f3508x = new ArrayList();
        this.f3510y = new ArrayList<>();
        this.f3512z = new ArrayList<>();
        this.f3449H = 0;
        this.f3463P = false;
        this.f3464Q = false;
        this.f3465R = 0;
        this.f3466S = 0;
        this.f3467T = new C0667l();
        this.f3472b0 = new C0705d();
        this.f3473c0 = 0;
        this.f3474d0 = -1;
        this.f3489n0 = Float.MIN_VALUE;
        this.f3491o0 = Float.MIN_VALUE;
        boolean z = true;
        this.f3493p0 = true;
        this.f3495q0 = new RunnableC0656c0();
        this.f3499s0 = f3432e ? new RunnableC0730g.C0732b() : null;
        this.f3501t0 = new C0652a0();
        this.f3507w0 = false;
        this.f3509x0 = false;
        this.f3511y0 = new C0672n();
        this.f3513z0 = false;
        this.f3442C0 = new int[2];
        this.f3445E0 = new int[2];
        this.f3446F0 = new int[2];
        this.f3448G0 = new int[2];
        this.f3450H0 = new ArrayList();
        this.f3452I0 = new RunnableC0653b();
        this.f3456K0 = 0;
        this.f3458L0 = 0;
        this.f3460M0 = new C0657d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3481j0 = viewConfiguration.getScaledTouchSlop();
        this.f3489n0 = C1144x.m6384b(viewConfiguration, context);
        this.f3491o0 = C1144x.m6386d(viewConfiguration, context);
        this.f3485l0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3487m0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f3472b0.mo4178v(this.f3511y0);
        mo3871r0();
        m3540t0();
        m3539s0();
        if (C1132w.m6342z(this) == 0) {
            C1132w.m6341y0(this, 1);
        }
        this.f3461N = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0752q(this));
        int[] iArr = C1249d.f6117f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C1132w.m6315l0(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(C1249d.f6126o);
        if (obtainStyledAttributes.getInt(C1249d.f6120i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f3492p = obtainStyledAttributes.getBoolean(C1249d.f6119h, true);
        boolean z2 = obtainStyledAttributes.getBoolean(C1249d.f6121j, false);
        this.f3443D = z2;
        if (z2) {
            mo3907u0((StateListDrawable) obtainStyledAttributes.getDrawable(C1249d.f6124m), obtainStyledAttributes.getDrawable(C1249d.f6125n), (StateListDrawable) obtainStyledAttributes.getDrawable(C1249d.f6122k), obtainStyledAttributes.getDrawable(C1249d.f6123l));
        }
        obtainStyledAttributes.recycle();
        m3541w(context, string, attributeSet, i, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            int[] iArr2 = f3428a;
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
            C1132w.m6315l0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i, 0);
            z = obtainStyledAttributes2.getBoolean(0, true);
            obtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    /* renamed from: B */
    private void m3504B() {
        int i = this.f3457L;
        this.f3457L = 0;
        if (i == 0 || !mo3912w0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(IjkMediaMeta.FF_PROFILE_H264_INTRA);
        C1097b.m6088b(obtain, i);
        sendAccessibilityEventUnchecked(obtain);
    }

    /* renamed from: C0 */
    private void m3505C0(int i, int i2, MotionEvent motionEvent, int i3) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3453J) {
        } else {
            int[] iArr = this.f3448G0;
            int i4 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean mo3721v = layoutManager.mo3721v();
            boolean mo3722w = this.f3504v.mo3722w();
            int i5 = mo3721v ? 1 : 0;
            if (mo3722w) {
                i5 |= 2;
            }
            mo3911v1(i5, i3);
            if (mo3756G(mo3721v ? i : 0, mo3722w ? i2 : 0, this.f3448G0, this.f3445E0, i3)) {
                int[] iArr2 = this.f3448G0;
                i -= iArr2[0];
                i2 -= iArr2[1];
            }
            int i6 = mo3721v ? i : 0;
            if (mo3722w) {
                i4 = i2;
            }
            mo3844j1(i6, i4, motionEvent, i3);
            RunnableC0730g runnableC0730g = this.f3497r0;
            if (runnableC0730g != null && (i != 0 || i2 != 0)) {
                runnableC0730g.mo4469f(this, i, i2);
            }
            mo3916x1(i3);
        }
    }

    /* renamed from: D */
    private void m3506D() {
        boolean z = true;
        this.f3501t0.mo4026a(1);
        mo3776R(this.f3501t0);
        this.f3501t0.f3544j = false;
        mo3908u1();
        this.f3490o.mo4591f();
        mo3765K0();
        m3512S0();
        m3528h1();
        C0652a0 c0652a0 = this.f3501t0;
        if (!c0652a0.f3545k || !this.f3509x0) {
            z = false;
        }
        c0652a0.f3543i = z;
        this.f3509x0 = false;
        this.f3507w0 = false;
        c0652a0.f3542h = c0652a0.f3546l;
        c0652a0.f3540f = this.f3502u.getItemCount();
        m3515W(this.f3442C0);
        if (this.f3501t0.f3545k) {
            int mo4392g = this.f3488n.mo4392g();
            for (int i = 0; i < mo4392g; i++) {
                AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4391f(i));
                if (!m3529j0.shouldIgnore() && (!m3529j0.isInvalid() || this.f3502u.hasStableIds())) {
                    this.f3490o.mo4590e(m3529j0, this.f3472b0.mo4176t(this.f3501t0, m3529j0, AbstractC0668m.m3839e(m3529j0), m3529j0.getUnmodifiedPayloads()));
                    if (this.f3501t0.f3543i && m3529j0.isUpdated() && !m3529j0.isRemoved() && !m3529j0.shouldIgnore() && !m3529j0.isInvalid()) {
                        this.f3490o.mo4588c(mo3812f0(m3529j0), m3529j0);
                    }
                }
            }
        }
        if (this.f3501t0.f3546l) {
            mo3840i1();
            C0652a0 c0652a02 = this.f3501t0;
            boolean z2 = c0652a02.f3541g;
            c0652a02.f3541g = false;
            this.f3504v.mo3665g1(this.f3482k, c0652a02);
            this.f3501t0.f3541g = z2;
            for (int i2 = 0; i2 < this.f3488n.mo4392g(); i2++) {
                AbstractC0658d0 m3529j02 = m3529j0(this.f3488n.mo4391f(i2));
                if (!m3529j02.shouldIgnore() && !this.f3490o.mo4594i(m3529j02)) {
                    int m3839e = AbstractC0668m.m3839e(m3529j02);
                    boolean hasAnyOfTheFlags = m3529j02.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        m3839e |= 4096;
                    }
                    AbstractC0668m.C0671c mo4176t = this.f3472b0.mo4176t(this.f3501t0, m3529j02, m3839e, m3529j02.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        mo3781V0(m3529j02, mo4176t);
                    } else {
                        this.f3490o.mo4586a(m3529j02, mo4176t);
                    }
                }
            }
        }
        mo3904t();
        mo3766L0();
        mo3913w1(false);
        this.f3501t0.f3539e = 2;
    }

    /* renamed from: E */
    private void m3507E() {
        mo3908u1();
        mo3765K0();
        this.f3501t0.mo4026a(6);
        this.f3486m.mo4363j();
        this.f3501t0.f3540f = this.f3502u.getItemCount();
        this.f3501t0.f3538d = 0;
        if (this.f3484l != null && this.f3502u.canRestoreState()) {
            Parcelable parcelable = this.f3484l.f3595c;
            if (parcelable != null) {
                this.f3504v.mo3714l1(parcelable);
            }
            this.f3484l = null;
        }
        C0652a0 c0652a0 = this.f3501t0;
        c0652a0.f3542h = false;
        this.f3504v.mo3665g1(this.f3482k, c0652a0);
        C0652a0 c0652a02 = this.f3501t0;
        c0652a02.f3541g = false;
        c0652a02.f3545k = c0652a02.f3545k && this.f3472b0 != null;
        c0652a02.f3539e = 4;
        mo3766L0();
        mo3913w1(false);
    }

    /* renamed from: F */
    private void m3508F() {
        this.f3501t0.mo4026a(4);
        mo3908u1();
        mo3765K0();
        C0652a0 c0652a0 = this.f3501t0;
        c0652a0.f3539e = 1;
        if (c0652a0.f3545k) {
            for (int mo4392g = this.f3488n.mo4392g() - 1; mo4392g >= 0; mo4392g--) {
                AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4391f(mo4392g));
                if (!m3529j0.shouldIgnore()) {
                    long mo3812f0 = mo3812f0(m3529j0);
                    AbstractC0668m.C0671c mo4175s = this.f3472b0.mo4175s(this.f3501t0, m3529j0);
                    AbstractC0658d0 mo4592g = this.f3490o.mo4592g(mo3812f0);
                    if (mo4592g != null && !mo4592g.shouldIgnore()) {
                        boolean mo4593h = this.f3490o.mo4593h(mo4592g);
                        boolean mo4593h2 = this.f3490o.mo4593h(m3529j0);
                        if (!mo4593h || mo4592g != m3529j0) {
                            AbstractC0668m.C0671c mo4598n = this.f3490o.mo4598n(mo4592g);
                            this.f3490o.mo4589d(m3529j0, mo4175s);
                            AbstractC0668m.C0671c mo4597m = this.f3490o.mo4597m(m3529j0);
                            if (mo4598n == null) {
                                m3535o0(mo3812f0, m3529j0, mo4592g);
                            } else {
                                m3534n(mo4592g, m3529j0, mo4598n, mo4597m, mo4593h, mo4593h2);
                            }
                        }
                    }
                    this.f3490o.mo4589d(m3529j0, mo4175s);
                }
            }
            this.f3490o.mo4599o(this.f3460M0);
        }
        this.f3504v.mo4011v1(this.f3482k);
        C0652a0 c0652a02 = this.f3501t0;
        c0652a02.f3537c = c0652a02.f3540f;
        this.f3463P = false;
        this.f3464Q = false;
        c0652a02.f3545k = false;
        c0652a02.f3546l = false;
        this.f3504v.f3521h = false;
        ArrayList<AbstractC0658d0> arrayList = this.f3482k.f3586b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager.f3527n) {
            layoutManager.f3526m = 0;
            layoutManager.f3527n = false;
            this.f3482k.mo4221K();
        }
        this.f3504v.mo3667h1(this.f3501t0);
        mo3766L0();
        mo3913w1(false);
        this.f3490o.mo4591f();
        int[] iArr = this.f3442C0;
        if (m3542y(iArr[0], iArr[1])) {
            mo3762J(0, 0);
        }
        m3516W0();
        m3525f1();
    }

    /* renamed from: L */
    private boolean m3509L(MotionEvent motionEvent) {
        AbstractC0677s abstractC0677s = this.f3437A;
        if (abstractC0677s == null) {
            if (motionEvent.getAction() != 0) {
                return m3514V(motionEvent);
            }
            return false;
        }
        abstractC0677s.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f3437A = null;
        }
        return true;
    }

    /* renamed from: N0 */
    private void m3510N0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3474d0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f3474d0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f3478h0 = x;
            this.f3476f0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f3479i0 = y;
            this.f3477g0 = y;
        }
    }

    /* renamed from: R0 */
    private boolean m3511R0() {
        return this.f3472b0 != null && this.f3504v.mo3656W1();
    }

    /* renamed from: S0 */
    private void m3512S0() {
        boolean z;
        if (this.f3463P) {
            this.f3486m.mo4376y();
            if (this.f3464Q) {
                this.f3504v.mo3661b1(this);
            }
        }
        if (m3511R0()) {
            this.f3486m.mo4374w();
        } else {
            this.f3486m.mo4363j();
        }
        boolean z2 = false;
        boolean z3 = this.f3507w0 || this.f3509x0;
        this.f3501t0.f3545k = this.f3447G && this.f3472b0 != null && ((z = this.f3463P) || z3 || this.f3504v.f3521h) && (!z || this.f3502u.hasStableIds());
        C0652a0 c0652a0 = this.f3501t0;
        if (c0652a0.f3545k && z3 && !this.f3463P && m3511R0()) {
            z2 = true;
        }
        c0652a0.f3546l = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m3513U0(float f, float f2, float f3, float f4) {
        boolean z;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z2 = true;
        if (f2 < 0.0f) {
            mo3769N();
            edgeEffect = this.f3468U;
            width = (-f2) / getWidth();
            height = 1.0f - (f3 / getHeight());
        } else if (f2 <= 0.0f) {
            z = false;
            if (f4 >= 0.0f) {
                mo3772P();
                C0491d.m2679a(this.f3469V, (-f4) / getHeight(), f / getWidth());
            } else if (f4 > 0.0f) {
                mo3767M();
                C0491d.m2679a(this.f3471a0, f4 / getHeight(), 1.0f - (f / getWidth()));
            } else {
                z2 = z;
            }
            if (z2 && f2 == 0.0f && f4 == 0.0f) {
                return;
            }
            C1132w.m6299d0(this);
        } else {
            mo3770O();
            edgeEffect = this.f3470W;
            width = f2 / getWidth();
            height = f3 / getHeight();
        }
        C0491d.m2679a(edgeEffect, width, height);
        z = true;
        if (f4 >= 0.0f) {
        }
        if (z2) {
        }
        C1132w.m6299d0(this);
    }

    /* renamed from: V */
    private boolean m3514V(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f3512z.size();
        for (int i = 0; i < size; i++) {
            AbstractC0677s abstractC0677s = this.f3512z.get(i);
            if (abstractC0677s.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.f3437A = abstractC0677s;
                return true;
            }
        }
        return false;
    }

    /* renamed from: W */
    private void m3515W(int[] iArr) {
        int mo4392g = this.f3488n.mo4392g();
        if (mo4392g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < mo4392g; i3++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4391f(i3));
            if (!m3529j0.shouldIgnore()) {
                int layoutPosition = m3529j0.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* renamed from: W0 */
    private void m3516W0() {
        View findViewById;
        if (!this.f3493p0 || this.f3502u == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f3434g || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f3488n.mo4397n(focusedChild)) {
                    return;
                }
            } else if (this.f3488n.mo4392g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        AbstractC0658d0 mo3786a0 = (this.f3501t0.f3548n == -1 || !this.f3502u.hasStableIds()) ? null : mo3786a0(this.f3501t0.f3548n);
        if (mo3786a0 != null && !this.f3488n.mo4397n(mo3786a0.itemView) && mo3786a0.itemView.hasFocusable()) {
            view = mo3786a0.itemView;
        } else if (this.f3488n.mo4392g() > 0) {
            view = m3519Y();
        }
        if (view == null) {
            return;
        }
        int i = this.f3501t0.f3549o;
        if (i != -1 && (findViewById = view.findViewById(i)) != null && findViewById.isFocusable()) {
            view = findViewById;
        }
        view.requestFocus();
    }

    /* renamed from: X */
    static RecyclerView m3517X(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView m3517X = m3517X(viewGroup.getChildAt(i));
            if (m3517X != null) {
                return m3517X;
            }
        }
        return null;
    }

    /* renamed from: X0 */
    private void m3518X0() {
        boolean z;
        EdgeEffect edgeEffect = this.f3468U;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.f3468U.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f3469V;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.f3469V.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3470W;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.f3470W.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3471a0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.f3471a0.isFinished();
        }
        if (z) {
            C1132w.m6299d0(this);
        }
    }

    /* renamed from: Y */
    private View m3519Y() {
        AbstractC0658d0 mo3783Z;
        C0652a0 c0652a0 = this.f3501t0;
        int i = c0652a0.f3547m;
        if (i == -1) {
            i = 0;
        }
        int mo4027b = c0652a0.mo4027b();
        for (int i2 = i; i2 < mo4027b; i2++) {
            AbstractC0658d0 mo3783Z2 = mo3783Z(i2);
            if (mo3783Z2 == null) {
                break;
            } else if (mo3783Z2.itemView.hasFocusable()) {
                return mo3783Z2.itemView;
            }
        }
        int min = Math.min(mo4027b, i);
        while (true) {
            min--;
            if (min < 0 || (mo3783Z = mo3783Z(min)) == null) {
                return null;
            }
            if (mo3783Z.itemView.hasFocusable()) {
                return mo3783Z.itemView;
            }
        }
    }

    /* renamed from: e1 */
    private void m3523e1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f3496r.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0674p) {
            C0674p c0674p = (C0674p) layoutParams;
            if (!c0674p.f3577c) {
                Rect rect = c0674p.f3576b;
                Rect rect2 = this.f3496r;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f3496r);
            offsetRectIntoDescendantCoords(view, this.f3496r);
        }
        this.f3504v.mo3924C1(this, view, this.f3496r, !this.f3447G, view2 == null);
    }

    /* renamed from: f1 */
    private void m3525f1() {
        C0652a0 c0652a0 = this.f3501t0;
        c0652a0.f3548n = -1L;
        c0652a0.f3547m = -1;
        c0652a0.f3549o = -1;
    }

    /* renamed from: g */
    private void m3526g(AbstractC0658d0 abstractC0658d0) {
        View view = abstractC0658d0.itemView;
        boolean z = view.getParent() == this;
        this.f3482k.mo4220J(mo3839i0(view));
        if (abstractC0658d0.isTmpDetached()) {
            this.f3488n.mo4388c(view, -1, view.getLayoutParams(), true);
            return;
        }
        C0702c c0702c = this.f3488n;
        if (!z) {
            c0702c.mo4387b(view, true);
        } else {
            c0702c.mo4395k(view);
        }
    }

    /* renamed from: g1 */
    private void m3527g1() {
        VelocityTracker velocityTracker = this.f3475e0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        mo3916x1(0);
        m3518X0();
    }

    private C1121l getScrollingChildHelper() {
        if (this.f3444D0 == null) {
            this.f3444D0 = new C1121l(this);
        }
        return this.f3444D0;
    }

    /* renamed from: h1 */
    private void m3528h1() {
        AbstractC0658d0 abstractC0658d0 = null;
        View focusedChild = (!this.f3493p0 || !hasFocus() || this.f3502u == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            abstractC0658d0 = mo3780U(focusedChild);
        }
        if (abstractC0658d0 == null) {
            m3525f1();
            return;
        }
        this.f3501t0.f3548n = this.f3502u.hasStableIds() ? abstractC0658d0.getItemId() : -1L;
        this.f3501t0.f3547m = this.f3463P ? -1 : abstractC0658d0.isRemoved() ? abstractC0658d0.mOldPosition : abstractC0658d0.getAbsoluteAdapterPosition();
        this.f3501t0.f3549o = m3531l0(abstractC0658d0.itemView);
    }

    /* renamed from: j0 */
    public static AbstractC0658d0 m3529j0(View view) {
        if (view == null) {
            return null;
        }
        return ((C0674p) view.getLayoutParams()).f3575a;
    }

    /* renamed from: k0 */
    static void m3530k0(View view, Rect rect) {
        C0674p c0674p = (C0674p) view.getLayoutParams();
        Rect rect2 = c0674p.f3576b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0674p).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin);
    }

    /* renamed from: l0 */
    private int m3531l0(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    break;
                }
            }
        }
        return id;
    }

    /* renamed from: m0 */
    private String m3532m0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    /* renamed from: m1 */
    private void m3533m1(AbstractC0662h abstractC0662h, boolean z, boolean z2) {
        AbstractC0662h abstractC0662h2 = this.f3502u;
        if (abstractC0662h2 != null) {
            abstractC0662h2.unregisterAdapterDataObserver(this.f3480j);
            this.f3502u.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            mo3782Y0();
        }
        this.f3486m.mo4376y();
        AbstractC0662h abstractC0662h3 = this.f3502u;
        this.f3502u = abstractC0662h;
        if (abstractC0662h != null) {
            abstractC0662h.registerAdapterDataObserver(this.f3480j);
            abstractC0662h.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3945N0(abstractC0662h3, this.f3502u);
        }
        this.f3482k.mo4244x(abstractC0662h3, this.f3502u, z);
        this.f3501t0.f3541g = true;
    }

    /* renamed from: n */
    private void m3534n(AbstractC0658d0 abstractC0658d0, AbstractC0658d0 abstractC0658d02, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2, boolean z, boolean z2) {
        abstractC0658d0.setIsRecyclable(false);
        if (z) {
            m3526g(abstractC0658d0);
        }
        if (abstractC0658d0 != abstractC0658d02) {
            if (z2) {
                m3526g(abstractC0658d02);
            }
            abstractC0658d0.mShadowedHolder = abstractC0658d02;
            m3526g(abstractC0658d0);
            this.f3482k.mo4220J(abstractC0658d0);
            abstractC0658d02.setIsRecyclable(false);
            abstractC0658d02.mShadowingHolder = abstractC0658d0;
        }
        if (this.f3472b0.mo4159b(abstractC0658d0, abstractC0658d02, c0671c, c0671c2)) {
            mo3775Q0();
        }
    }

    /* renamed from: o0 */
    private void m3535o0(long j, AbstractC0658d0 abstractC0658d0, AbstractC0658d0 abstractC0658d02) {
        int mo4392g = this.f3488n.mo4392g();
        for (int i = 0; i < mo4392g; i++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4391f(i));
            if (m3529j0 != abstractC0658d0 && mo3812f0(m3529j0) == j) {
                AbstractC0662h abstractC0662h = this.f3502u;
                if (abstractC0662h == null || !abstractC0662h.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + m3529j0 + " \n View Holder 2:" + abstractC0658d0 + mo3774Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + m3529j0 + " \n View Holder 2:" + abstractC0658d0 + mo3774Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC0658d02 + " cannot be found but it is necessary for " + abstractC0658d0 + mo3774Q());
    }

    /* renamed from: q0 */
    private boolean m3536q0() {
        int mo4392g = this.f3488n.mo4392g();
        for (int i = 0; i < mo4392g; i++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4391f(i));
            if (m3529j0 != null && !m3529j0.shouldIgnore() && m3529j0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    private void m3537r() {
        m3527g1();
        setScrollState(0);
    }

    /* renamed from: s */
    static void m3538s(AbstractC0658d0 abstractC0658d0) {
        WeakReference<RecyclerView> weakReference = abstractC0658d0.mNestedRecyclerView;
        if (weakReference != null) {
            ViewParent viewParent = weakReference.get();
            while (true) {
                for (View view = (View) viewParent; view != null; view = null) {
                    if (view == abstractC0658d0.itemView) {
                        return;
                    }
                    viewParent = view.getParent();
                    if (viewParent instanceof View) {
                        break;
                    }
                }
                abstractC0658d0.mNestedRecyclerView = null;
                return;
            }
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s0 */
    private void m3539s0() {
        if (C1132w.m6247A(this) == 0) {
            C1132w.m6343z0(this, 8);
        }
    }

    /* renamed from: t0 */
    private void m3540t0() {
        this.f3488n = new C0702c(new C0659e());
    }

    /* renamed from: w */
    private void m3541w(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String m3532m0 = m3532m0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(m3532m0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                Object[] objArr = null;
                try {
                    constructor = asSubclass.getConstructor(f3435h);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    try {
                        constructor = asSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + m3532m0, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((LayoutManager) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + m3532m0, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + m3532m0, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + m3532m0, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m3532m0, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m3532m0, e7);
            }
        }
    }

    /* renamed from: y */
    private boolean m3542y(int i, int i2) {
        m3515W(this.f3442C0);
        int[] iArr = this.f3442C0;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    /* renamed from: y0 */
    private boolean m3543y0(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || mo3778T(view2) == null) {
            return false;
        }
        if (view == null || mo3778T(view) == null) {
            return true;
        }
        this.f3496r.set(0, 0, view.getWidth(), view.getHeight());
        this.f3498s.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f3496r);
        offsetDescendantRectToMyCoords(view2, this.f3498s);
        char c = 65535;
        int i3 = this.f3504v.mo3985k0() == 1 ? -1 : 1;
        Rect rect = this.f3496r;
        int i4 = rect.left;
        Rect rect2 = this.f3498s;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            c = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                c = 0;
            }
        }
        if (i == 1) {
            return c < 0 || (c == 0 && i2 * i3 < 0);
        } else if (i == 2) {
            return c > 0 || (c == 0 && i2 * i3 > 0);
        } else if (i == 17) {
            return i2 < 0;
        } else if (i == 33) {
            return c < 0;
        } else if (i == 66) {
            return i2 > 0;
        } else if (i == 130) {
            return c > 0;
        } else {
            throw new IllegalArgumentException("Invalid direction: " + i + mo3774Q());
        }
    }

    /* renamed from: z1 */
    private void m3544z1() {
        this.f3495q0.stop();
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3960V1();
        }
    }

    /* renamed from: A */
    void mo3748A(View view) {
        AbstractC0658d0 m3529j0 = m3529j0(view);
        mo3763J0(view);
        AbstractC0662h abstractC0662h = this.f3502u;
        if (abstractC0662h != null && m3529j0 != null) {
            abstractC0662h.onViewDetachedFromWindow(m3529j0);
        }
        List<AbstractC0675q> list = this.f3462O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3462O.get(size).mo4193a(view);
            }
        }
    }

    /* renamed from: A0 */
    void mo3749A0() {
        int mo4394j = this.f3488n.mo4394j();
        for (int i = 0; i < mo4394j; i++) {
            ((C0674p) this.f3488n.mo4393i(i).getLayoutParams()).f3577c = true;
        }
        this.f3482k.mo4239s();
    }

    /* renamed from: A1 */
    void mo3750A1(int i, int i2, Object obj) {
        int i3;
        int mo4394j = this.f3488n.mo4394j();
        int i4 = i + i2;
        for (int i5 = 0; i5 < mo4394j; i5++) {
            View mo4393i = this.f3488n.mo4393i(i5);
            AbstractC0658d0 m3529j0 = m3529j0(mo4393i);
            if (m3529j0 != null && !m3529j0.shouldIgnore() && (i3 = m3529j0.mPosition) >= i && i3 < i4) {
                m3529j0.addFlags(2);
                m3529j0.addChangePayload(obj);
                ((C0674p) mo4393i.getLayoutParams()).f3577c = true;
            }
        }
        this.f3482k.mo4223M(i, i2);
    }

    /* renamed from: B0 */
    void mo3751B0() {
        int mo4394j = this.f3488n.mo4394j();
        for (int i = 0; i < mo4394j; i++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i));
            if (m3529j0 != null && !m3529j0.shouldIgnore()) {
                m3529j0.addFlags(6);
            }
        }
        mo3749A0();
        this.f3482k.mo4240t();
    }

    /* renamed from: C */
    void mo3752C() {
        if (this.f3502u == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.f3504v == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            this.f3501t0.f3544j = false;
            boolean z = this.f3454J0 && !(this.f3456K0 == getWidth() && this.f3458L0 == getHeight());
            this.f3456K0 = 0;
            this.f3458L0 = 0;
            this.f3454J0 = false;
            if (this.f3501t0.f3539e == 1) {
                m3506D();
            } else if (!this.f3486m.mo4369q() && !z && this.f3504v.mo4010v0() == getWidth() && this.f3504v.mo3980h0() == getHeight()) {
                this.f3504v.mo3938K1(this);
                m3508F();
            }
            this.f3504v.mo3938K1(this);
            m3507E();
            m3508F();
        }
    }

    /* renamed from: D0 */
    public void mo3753D0(int i) {
        int mo4392g = this.f3488n.mo4392g();
        for (int i2 = 0; i2 < mo4392g; i2++) {
            this.f3488n.mo4391f(i2).offsetLeftAndRight(i);
        }
    }

    /* renamed from: E0 */
    public void mo3754E0(int i) {
        int mo4392g = this.f3488n.mo4392g();
        for (int i2 = 0; i2 < mo4392g; i2++) {
            this.f3488n.mo4391f(i2).offsetTopAndBottom(i);
        }
    }

    /* renamed from: F0 */
    void mo3755F0(int i, int i2) {
        int mo4394j = this.f3488n.mo4394j();
        for (int i3 = 0; i3 < mo4394j; i3++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i3));
            if (m3529j0 != null && !m3529j0.shouldIgnore() && m3529j0.mPosition >= i) {
                m3529j0.offsetPosition(i2, false);
                this.f3501t0.f3541g = true;
            }
        }
        this.f3482k.mo4241u(i, i2);
        requestLayout();
    }

    /* renamed from: G */
    public boolean mo3756G(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().mo6078d(i, i2, iArr, iArr2, i3);
    }

    /* renamed from: G0 */
    void mo3757G0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int mo4394j = this.f3488n.mo4394j();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < mo4394j; i7++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i7));
            if (m3529j0 != null && (i6 = m3529j0.mPosition) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    m3529j0.offsetPosition(i2 - i, false);
                } else {
                    m3529j0.offsetPosition(i5, false);
                }
                this.f3501t0.f3541g = true;
            }
        }
        this.f3482k.mo4242v(i, i2);
        requestLayout();
    }

    /* renamed from: H */
    public final void mo3758H(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().mo6079e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: H0 */
    void mo3759H0(int i, int i2, boolean z) {
        int i3 = i + i2;
        int mo4394j = this.f3488n.mo4394j();
        for (int i4 = 0; i4 < mo4394j; i4++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i4));
            if (m3529j0 != null && !m3529j0.shouldIgnore()) {
                int i5 = m3529j0.mPosition;
                if (i5 >= i3) {
                    m3529j0.offsetPosition(-i2, z);
                } else if (i5 >= i) {
                    m3529j0.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                }
                this.f3501t0.f3541g = true;
            }
        }
        this.f3482k.mo4243w(i, i2, z);
        requestLayout();
    }

    /* renamed from: I */
    void mo3760I(int i) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3992n1(i);
        }
        mo3771O0(i);
        AbstractC0678t abstractC0678t = this.f3503u0;
        if (abstractC0678t != null) {
            abstractC0678t.mo4199a(this, i);
        }
        List<AbstractC0678t> list = this.f3505v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3505v0.get(size).mo4199a(this, i);
            }
        }
    }

    /* renamed from: I0 */
    public void mo3761I0(View view) {
    }

    /* renamed from: J */
    void mo3762J(int i, int i2) {
        this.f3466S++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        mo3773P0(i, i2);
        AbstractC0678t abstractC0678t = this.f3503u0;
        if (abstractC0678t != null) {
            abstractC0678t.mo4200b(this, i, i2);
        }
        List<AbstractC0678t> list = this.f3505v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3505v0.get(size).mo4200b(this, i, i2);
            }
        }
        this.f3466S--;
    }

    /* renamed from: J0 */
    public void mo3763J0(View view) {
    }

    /* renamed from: K */
    void mo3764K() {
        int i;
        for (int size = this.f3450H0.size() - 1; size >= 0; size--) {
            AbstractC0658d0 abstractC0658d0 = this.f3450H0.get(size);
            if (abstractC0658d0.itemView.getParent() == this && !abstractC0658d0.shouldIgnore() && (i = abstractC0658d0.mPendingAccessibilityState) != -1) {
                C1132w.m6341y0(abstractC0658d0.itemView, i);
                abstractC0658d0.mPendingAccessibilityState = -1;
            }
        }
        this.f3450H0.clear();
    }

    /* renamed from: K0 */
    public void mo3765K0() {
        this.f3465R++;
    }

    /* renamed from: L0 */
    void mo3766L0() {
        mo3768M0(true);
    }

    /* renamed from: M */
    void mo3767M() {
        int measuredWidth;
        int measuredHeight;
        if (this.f3471a0 != null) {
            return;
        }
        EdgeEffect mo4157a = this.f3467T.mo4157a(this, 3);
        this.f3471a0 = mo4157a;
        if (this.f3492p) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        mo4157a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: M0 */
    public void mo3768M0(boolean z) {
        int i = this.f3465R - 1;
        this.f3465R = i;
        if (i < 1) {
            this.f3465R = 0;
            if (!z) {
                return;
            }
            m3504B();
            mo3764K();
        }
    }

    /* renamed from: N */
    void mo3769N() {
        int measuredHeight;
        int measuredWidth;
        if (this.f3468U != null) {
            return;
        }
        EdgeEffect mo4157a = this.f3467T.mo4157a(this, 0);
        this.f3468U = mo4157a;
        if (this.f3492p) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        mo4157a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: O */
    void mo3770O() {
        int measuredHeight;
        int measuredWidth;
        if (this.f3470W != null) {
            return;
        }
        EdgeEffect mo4157a = this.f3467T.mo4157a(this, 2);
        this.f3470W = mo4157a;
        if (this.f3492p) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        mo4157a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: O0 */
    public void mo3771O0(int i) {
    }

    /* renamed from: P */
    void mo3772P() {
        int measuredWidth;
        int measuredHeight;
        if (this.f3469V != null) {
            return;
        }
        EdgeEffect mo4157a = this.f3467T.mo4157a(this, 1);
        this.f3469V = mo4157a;
        if (this.f3492p) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        mo4157a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: P0 */
    public void mo3773P0(int i, int i2) {
    }

    /* renamed from: Q */
    String mo3774Q() {
        return " " + super.toString() + ", adapter:" + this.f3502u + ", layout:" + this.f3504v + ", context:" + getContext();
    }

    /* renamed from: Q0 */
    void mo3775Q0() {
        if (this.f3513z0 || !this.f3439B) {
            return;
        }
        C1132w.m6303f0(this, this.f3452I0);
        this.f3513z0 = true;
    }

    /* renamed from: R */
    final void mo3776R(C0652a0 c0652a0) {
        if (getScrollState() != 2) {
            c0652a0.f3550p = 0;
            c0652a0.f3551q = 0;
            return;
        }
        OverScroller overScroller = this.f3495q0.f3555c;
        c0652a0.f3550p = overScroller.getFinalX() - overScroller.getCurrX();
        c0652a0.f3551q = overScroller.getFinalY() - overScroller.getCurrY();
    }

    /* renamed from: S */
    public View mo3777S(float f, float f2) {
        for (int mo4392g = this.f3488n.mo4392g() - 1; mo4392g >= 0; mo4392g--) {
            View mo4391f = this.f3488n.mo4391f(mo4392g);
            float translationX = mo4391f.getTranslationX();
            float translationY = mo4391f.getTranslationY();
            if (f >= mo4391f.getLeft() + translationX && f <= mo4391f.getRight() + translationX && f2 >= mo4391f.getTop() + translationY && f2 <= mo4391f.getBottom() + translationY) {
                return mo4391f;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
        return r3;
     */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View mo3778T(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return null;
    }

    /* renamed from: T0 */
    void mo3779T0(boolean z) {
        this.f3464Q = z | this.f3464Q;
        this.f3463P = true;
        mo3751B0();
    }

    /* renamed from: U */
    public AbstractC0658d0 mo3780U(View view) {
        View mo3778T = mo3778T(view);
        if (mo3778T == null) {
            return null;
        }
        return mo3839i0(mo3778T);
    }

    /* renamed from: V0 */
    void mo3781V0(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c) {
        abstractC0658d0.setFlags(0, 8192);
        if (this.f3501t0.f3543i && abstractC0658d0.isUpdated() && !abstractC0658d0.isRemoved() && !abstractC0658d0.shouldIgnore()) {
            this.f3490o.mo4588c(mo3812f0(abstractC0658d0), abstractC0658d0);
        }
        this.f3490o.mo4590e(abstractC0658d0, c0671c);
    }

    /* renamed from: Y0 */
    public void mo3782Y0() {
        AbstractC0668m abstractC0668m = this.f3472b0;
        if (abstractC0668m != null) {
            abstractC0668m.mo4167k();
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo4009u1(this.f3482k);
            this.f3504v.mo4011v1(this.f3482k);
        }
        this.f3482k.mo4225c();
    }

    /* renamed from: Z */
    public AbstractC0658d0 mo3783Z(int i) {
        AbstractC0658d0 abstractC0658d0 = null;
        if (this.f3463P) {
            return null;
        }
        int mo4394j = this.f3488n.mo4394j();
        for (int i2 = 0; i2 < mo4394j; i2++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i2));
            if (m3529j0 != null && !m3529j0.isRemoved() && mo3811e0(m3529j0) == i) {
                if (!this.f3488n.mo4397n(m3529j0.itemView)) {
                    return m3529j0;
                }
                abstractC0658d0 = m3529j0;
            }
        }
        return abstractC0658d0;
    }

    /* renamed from: Z0 */
    boolean mo3784Z0(View view) {
        mo3908u1();
        boolean mo4401r = this.f3488n.mo4401r(view);
        if (mo4401r) {
            AbstractC0658d0 m3529j0 = m3529j0(view);
            this.f3482k.mo4220J(m3529j0);
            this.f3482k.mo4214C(m3529j0);
        }
        mo3913w1(!mo4401r);
        return mo4401r;
    }

    /* renamed from: a */
    void mo3785a(int i, int i2) {
        if (i < 0) {
            mo3769N();
            if (this.f3468U.isFinished()) {
                this.f3468U.onAbsorb(-i);
            }
        } else if (i > 0) {
            mo3770O();
            if (this.f3470W.isFinished()) {
                this.f3470W.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            mo3772P();
            if (this.f3469V.isFinished()) {
                this.f3469V.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            mo3767M();
            if (this.f3471a0.isFinished()) {
                this.f3471a0.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        C1132w.m6299d0(this);
    }

    /* renamed from: a0 */
    public AbstractC0658d0 mo3786a0(long j) {
        AbstractC0662h abstractC0662h = this.f3502u;
        AbstractC0658d0 abstractC0658d0 = null;
        if (abstractC0662h != null && abstractC0662h.hasStableIds()) {
            int mo4394j = this.f3488n.mo4394j();
            for (int i = 0; i < mo4394j; i++) {
                AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i));
                if (m3529j0 != null && !m3529j0.isRemoved() && m3529j0.getItemId() == j) {
                    if (!this.f3488n.mo4397n(m3529j0.itemView)) {
                        return m3529j0;
                    }
                    abstractC0658d0 = m3529j0;
                }
            }
        }
        return abstractC0658d0;
    }

    /* renamed from: a1 */
    public void mo3787a1(AbstractC0673o abstractC0673o) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3720r("Cannot remove item decoration during a scroll  or layout");
        }
        this.f3510y.remove(abstractC0673o);
        if (this.f3510y.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        mo3749A0();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null || !layoutManager.mo3946O0(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    /* renamed from: b0 */
    public AbstractC0658d0 mo3789b0(int i) {
        return mo3791c0(i, false);
    }

    /* renamed from: b1 */
    public void mo3790b1(AbstractC0677s abstractC0677s) {
        this.f3512z.remove(abstractC0677s);
        if (this.f3437A == abstractC0677s) {
            this.f3437A = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    AbstractC0658d0 mo3791c0(int i, boolean z) {
        int mo4394j = this.f3488n.mo4394j();
        AbstractC0658d0 abstractC0658d0 = null;
        for (int i2 = 0; i2 < mo4394j; i2++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i2));
            if (m3529j0 != null && !m3529j0.isRemoved()) {
                if (z) {
                    if (m3529j0.mPosition != i) {
                        continue;
                    }
                    if (this.f3488n.mo4397n(m3529j0.itemView)) {
                        return m3529j0;
                    }
                    abstractC0658d0 = m3529j0;
                } else {
                    if (m3529j0.getLayoutPosition() != i) {
                        continue;
                    }
                    if (this.f3488n.mo4397n(m3529j0.itemView)) {
                    }
                }
            }
        }
        return abstractC0658d0;
    }

    /* renamed from: c1 */
    public void mo3792c1(AbstractC0678t abstractC0678t) {
        List<AbstractC0678t> list = this.f3505v0;
        if (list != null) {
            list.remove(abstractC0678t);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0674p) && this.f3504v.mo3674x((C0674p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3721v()) {
            return this.f3504v.mo3690B(this.f3501t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3721v()) {
            return this.f3504v.mo3643C(this.f3501t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3721v()) {
            return this.f3504v.mo3644D(this.f3501t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3722w()) {
            return this.f3504v.mo3691E(this.f3501t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3722w()) {
            return this.f3504v.mo3646F(this.f3501t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null && layoutManager.mo3722w()) {
            return this.f3504v.mo3647G(this.f3501t0);
        }
        return 0;
    }

    /* renamed from: d0 */
    public boolean mo3800d0(int i, int i2) {
        LayoutManager layoutManager = this.f3504v;
        int i3 = 0;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.f3453J) {
            return false;
        } else {
            boolean mo3721v = layoutManager.mo3721v();
            boolean mo3722w = this.f3504v.mo3722w();
            if (!mo3721v || Math.abs(i) < this.f3485l0) {
                i = 0;
            }
            if (!mo3722w || Math.abs(i2) < this.f3485l0) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            float f = i;
            float f2 = i2;
            if (!dispatchNestedPreFling(f, f2)) {
                boolean z = mo3721v || mo3722w;
                dispatchNestedFling(f, f2, z);
                AbstractC0676r abstractC0676r = this.f3483k0;
                if (abstractC0676r != null && abstractC0676r.mo4195a(i, i2)) {
                    return true;
                }
                if (z) {
                    if (mo3721v) {
                        i3 = 1;
                    }
                    if (mo3722w) {
                        i3 |= 2;
                    }
                    mo3911v1(i3, 1);
                    int i4 = this.f3487m0;
                    int max = Math.max(-i4, Math.min(i, i4));
                    int i5 = this.f3487m0;
                    this.f3495q0.mo4036b(max, Math.max(-i5, Math.min(i2, i5)));
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: d1 */
    void mo3801d1() {
        AbstractC0658d0 abstractC0658d0;
        int mo4392g = this.f3488n.mo4392g();
        for (int i = 0; i < mo4392g; i++) {
            View mo4391f = this.f3488n.mo4391f(i);
            AbstractC0658d0 mo3839i0 = mo3839i0(mo4391f);
            if (mo3839i0 != null && (abstractC0658d0 = mo3839i0.mShadowingHolder) != null) {
                View view = abstractC0658d0.itemView;
                int left = mo4391f.getLeft();
                int top = mo4391f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().mo6075a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().mo6076b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().mo6077c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().mo6080f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        float f;
        int i;
        super.draw(canvas);
        int size = this.f3510y.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.f3510y.get(i2).mo4188h(canvas, this, this.f3501t0);
        }
        EdgeEffect edgeEffect = this.f3468U;
        boolean z3 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f3492p ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f3468U;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f3469V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f3492p) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3469V;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f3470W;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f3492p ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f3470W;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f3471a0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3492p) {
                f = (-getWidth()) + getPaddingRight();
                i = (-getHeight()) + getPaddingBottom();
            } else {
                f = -getWidth();
                i = -getHeight();
            }
            canvas.translate(f, i);
            EdgeEffect edgeEffect8 = this.f3471a0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if (z || this.f3472b0 == null || this.f3510y.size() <= 0 || !this.f3472b0.mo4172p()) {
            z3 = z;
        }
        if (z3) {
            C1132w.m6299d0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: e0 */
    int mo3811e0(AbstractC0658d0 abstractC0658d0) {
        if (abstractC0658d0.hasAnyOfTheFlags(524) || !abstractC0658d0.isBound()) {
            return -1;
        }
        return this.f3486m.mo4361e(abstractC0658d0.mPosition);
    }

    /* renamed from: f0 */
    long mo3812f0(AbstractC0658d0 abstractC0658d0) {
        return this.f3502u.hasStableIds() ? abstractC0658d0.getItemId() : abstractC0658d0.mPosition;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View mo3965Z0 = this.f3504v.mo3965Z0(view, i);
        if (mo3965Z0 != null) {
            return mo3965Z0;
        }
        boolean z2 = true;
        boolean z3 = this.f3502u != null && this.f3504v != null && !mo3915x0() && !this.f3453J;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z3 || !(i == 2 || i == 1)) {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus != null || !z3) {
                view2 = findNextFocus;
            } else {
                mo3909v();
                if (mo3778T(view) == null) {
                    return null;
                }
                mo3908u1();
                view2 = this.f3504v.mo3655S0(view, i, this.f3482k, this.f3501t0);
                mo3913w1(false);
            }
        } else {
            if (this.f3504v.mo3722w()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f3433f) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f3504v.mo3721v()) {
                int i3 = (this.f3504v.mo3985k0() == 1) ^ (i == 2) ? 66 : 17;
                if (focusFinder.findNextFocus(this, view, i3) != null) {
                    z2 = false;
                }
                if (f3433f) {
                    i = i3;
                }
                z = z2;
            }
            if (z) {
                mo3909v();
                if (mo3778T(view) == null) {
                    return null;
                }
                mo3908u1();
                this.f3504v.mo3655S0(view, i, this.f3482k, this.f3501t0);
                mo3913w1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return m3543y0(view, view2, i) ? view2 : super.focusSearch(view, i);
        } else if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        } else {
            m3523e1(view2, null);
            return view;
        }
    }

    /* renamed from: g0 */
    public int mo3814g0(View view) {
        AbstractC0658d0 m3529j0 = m3529j0(view);
        if (m3529j0 != null) {
            return m3529j0.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            return layoutManager.mo3651O();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + mo3774Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            return layoutManager.mo3653P(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + mo3774Q());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            return layoutManager.mo3654Q(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + mo3774Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0662h getAdapter() {
        return this.f3502u;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f3504v;
        return layoutManager != null ? layoutManager.mo3952R() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        AbstractC0666k abstractC0666k = this.f3440B0;
        return abstractC0666k == null ? super.getChildDrawingOrder(i, i2) : abstractC0666k.mo4156a(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f3492p;
    }

    public C0752q getCompatAccessibilityDelegate() {
        return this.f3438A0;
    }

    public C0667l getEdgeEffectFactory() {
        return this.f3467T;
    }

    public AbstractC0668m getItemAnimator() {
        return this.f3472b0;
    }

    public int getItemDecorationCount() {
        return this.f3510y.size();
    }

    public LayoutManager getLayoutManager() {
        return this.f3504v;
    }

    public int getMaxFlingVelocity() {
        return this.f3487m0;
    }

    public int getMinFlingVelocity() {
        return this.f3485l0;
    }

    public long getNanoTime() {
        if (f3432e) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC0676r getOnFlingListener() {
        return this.f3483k0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3493p0;
    }

    public C0679u getRecycledViewPool() {
        return this.f3482k.mo4231i();
    }

    public int getScrollState() {
        return this.f3473c0;
    }

    /* renamed from: h */
    public void mo3835h(AbstractC0673o abstractC0673o) {
        mo3838i(abstractC0673o, -1);
    }

    /* renamed from: h0 */
    public int mo3836h0(View view) {
        AbstractC0658d0 m3529j0 = m3529j0(view);
        if (m3529j0 != null) {
            return m3529j0.getLayoutPosition();
        }
        return -1;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().mo6081j();
    }

    /* renamed from: i */
    public void mo3838i(AbstractC0673o abstractC0673o, int i) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3720r("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f3510y.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f3510y.add(abstractC0673o);
        } else {
            this.f3510y.add(i, abstractC0673o);
        }
        mo3749A0();
        requestLayout();
    }

    /* renamed from: i0 */
    public AbstractC0658d0 mo3839i0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m3529j0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: i1 */
    void mo3840i1() {
        int mo4394j = this.f3488n.mo4394j();
        for (int i = 0; i < mo4394j; i++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i));
            if (!m3529j0.shouldIgnore()) {
                m3529j0.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f3439B;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f3453J;
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().mo6083l();
    }

    /* renamed from: j */
    public void mo3843j(AbstractC0675q abstractC0675q) {
        if (this.f3462O == null) {
            this.f3462O = new ArrayList();
        }
        this.f3462O.add(abstractC0675q);
    }

    /* renamed from: j1 */
    boolean mo3844j1(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        mo3909v();
        if (this.f3502u != null) {
            int[] iArr = this.f3448G0;
            iArr[0] = 0;
            iArr[1] = 0;
            mo3846k1(i, i2, iArr);
            int[] iArr2 = this.f3448G0;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i - i8;
            i7 = i2 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.f3510y.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f3448G0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        mo3758H(i5, i4, i6, i7, this.f3445E0, i3, iArr3);
        int[] iArr4 = this.f3448G0;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.f3478h0;
        int[] iArr5 = this.f3445E0;
        this.f3478h0 = i12 - iArr5[0];
        this.f3479i0 -= iArr5[1];
        int[] iArr6 = this.f3446F0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C1119j.m6211f(motionEvent, C6553o.C6555a.f24608q)) {
                m3513U0(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            mo3906u(i, i2);
        }
        if (i5 != 0 || i4 != 0) {
            mo3762J(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i5 == 0 && i4 == 0) ? false : true;
    }

    /* renamed from: k */
    public void mo3845k(AbstractC0677s abstractC0677s) {
        this.f3512z.add(abstractC0677s);
    }

    /* renamed from: k1 */
    void mo3846k1(int i, int i2, int[] iArr) {
        mo3908u1();
        mo3765K0();
        C1024d.m5866a("RV Scroll");
        mo3776R(this.f3501t0);
        int mo3648G1 = i != 0 ? this.f3504v.mo3648G1(i, this.f3482k, this.f3501t0) : 0;
        int mo3649I1 = i2 != 0 ? this.f3504v.mo3649I1(i2, this.f3482k, this.f3501t0) : 0;
        C1024d.m5867b();
        mo3801d1();
        mo3766L0();
        mo3913w1(false);
        if (iArr != null) {
            iArr[0] = mo3648G1;
            iArr[1] = mo3649I1;
        }
    }

    /* renamed from: l */
    public void mo3847l(AbstractC0678t abstractC0678t) {
        if (this.f3505v0 == null) {
            this.f3505v0 = new ArrayList();
        }
        this.f3505v0.add(abstractC0678t);
    }

    /* renamed from: l1 */
    public void mo3848l1(int i) {
        if (this.f3453J) {
            return;
        }
        mo3917y1();
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        layoutManager.mo3692H1(i);
        awakenScrollBars();
    }

    /* renamed from: m */
    void mo3849m(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2) {
        abstractC0658d0.setIsRecyclable(false);
        if (this.f3472b0.mo4158a(abstractC0658d0, c0671c, c0671c2)) {
            mo3775Q0();
        }
    }

    /* renamed from: n0 */
    Rect mo3850n0(View view) {
        C0674p c0674p = (C0674p) view.getLayoutParams();
        if (!c0674p.f3577c) {
            return c0674p.f3576b;
        }
        if (this.f3501t0.mo4030e() && (c0674p.mo4189C() || c0674p.mo4191E())) {
            return c0674p.f3576b;
        }
        Rect rect = c0674p.f3576b;
        rect.set(0, 0, 0, 0);
        int size = this.f3510y.size();
        for (int i = 0; i < size; i++) {
            this.f3496r.set(0, 0, 0, 0);
            this.f3510y.get(i).mo4184d(this.f3496r, view, this, this.f3501t0);
            int i2 = rect.left;
            Rect rect2 = this.f3496r;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0674p.f3577c = false;
        return rect;
    }

    /* renamed from: n1 */
    boolean mo3851n1(AbstractC0658d0 abstractC0658d0, int i) {
        if (!mo3915x0()) {
            C1132w.m6341y0(abstractC0658d0.itemView, i);
            return true;
        }
        abstractC0658d0.mPendingAccessibilityState = i;
        this.f3450H0.add(abstractC0658d0);
        return false;
    }

    /* renamed from: o */
    void mo3852o(AbstractC0658d0 abstractC0658d0, AbstractC0668m.C0671c c0671c, AbstractC0668m.C0671c c0671c2) {
        m3526g(abstractC0658d0);
        abstractC0658d0.setIsRecyclable(false);
        if (this.f3472b0.mo4160c(abstractC0658d0, c0671c, c0671c2)) {
            mo3775Q0();
        }
    }

    /* renamed from: o1 */
    boolean mo3853o1(AccessibilityEvent accessibilityEvent) {
        int i = 0;
        if (mo3915x0()) {
            int m6087a = accessibilityEvent != null ? C1097b.m6087a(accessibilityEvent) : 0;
            if (m6087a != 0) {
                i = m6087a;
            }
            this.f3457L |= i;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3465R = 0;
        boolean z = true;
        this.f3439B = true;
        if (!this.f3447G || isLayoutRequested()) {
            z = false;
        }
        this.f3447G = z;
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3936K(this);
        }
        this.f3513z0 = false;
        if (f3432e) {
            ThreadLocal<RunnableC0730g> threadLocal = RunnableC0730g.f3801a;
            RunnableC0730g runnableC0730g = threadLocal.get();
            this.f3497r0 = runnableC0730g;
            if (runnableC0730g == null) {
                this.f3497r0 = new RunnableC0730g();
                Display m6334v = C1132w.m6334v(this);
                float f = 60.0f;
                if (!isInEditMode() && m6334v != null) {
                    float refreshRate = m6334v.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f = refreshRate;
                    }
                }
                RunnableC0730g runnableC0730g2 = this.f3497r0;
                runnableC0730g2.f3805e = 1.0E9f / f;
                threadLocal.set(runnableC0730g2);
            }
            this.f3497r0.mo4468a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC0730g runnableC0730g;
        super.onDetachedFromWindow();
        AbstractC0668m abstractC0668m = this.f3472b0;
        if (abstractC0668m != null) {
            abstractC0668m.mo4167k();
        }
        mo3917y1();
        this.f3439B = false;
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager != null) {
            layoutManager.mo3939L(this, this.f3482k);
        }
        this.f3450H0.clear();
        removeCallbacks(this.f3452I0);
        this.f3490o.mo4595j();
        if (!f3432e || (runnableC0730g = this.f3497r0) == null) {
            return;
        }
        runnableC0730g.mo4471j(this);
        this.f3497r0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f3510y.size();
        for (int i = 0; i < size; i++) {
            this.f3510y.get(i).mo4186f(canvas, this, this.f3501t0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.f3504v != null && !this.f3453J && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.f3504v.mo3722w() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f3504v.mo3721v()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        m3505C0((int) (f2 * this.f3489n0), (int) (f * this.f3491o0), motionEvent, 1);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                m3505C0((int) (f2 * this.f3489n0), (int) (f * this.f3491o0), motionEvent, 1);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f3504v.mo3722w()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        m3505C0((int) (f2 * this.f3489n0), (int) (f * this.f3491o0), motionEvent, 1);
                    } else if (this.f3504v.mo3721v()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        m3505C0((int) (f2 * this.f3489n0), (int) (f * this.f3491o0), motionEvent, 1);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                m3505C0((int) (f2 * this.f3489n0), (int) (f * this.f3491o0), motionEvent, 1);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f3453J) {
            return false;
        }
        this.f3437A = null;
        if (m3514V(motionEvent)) {
            m3537r();
            return true;
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            return false;
        }
        boolean mo3721v = layoutManager.mo3721v();
        boolean mo3722w = this.f3504v.mo3722w();
        if (this.f3475e0 == null) {
            this.f3475e0 = VelocityTracker.obtain();
        }
        this.f3475e0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f3455K) {
                this.f3455K = false;
            }
            this.f3474d0 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f3478h0 = x;
            this.f3476f0 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f3479i0 = y;
            this.f3477g0 = y;
            if (this.f3473c0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                mo3916x1(1);
            }
            int[] iArr = this.f3446F0;
            iArr[1] = 0;
            iArr[0] = 0;
            if (mo3722w) {
                boolean z2 = mo3721v ? 1 : 0;
                char c = mo3721v ? 1 : 0;
                mo3721v = z2 | true;
            }
            int i = mo3721v ? 1 : 0;
            int i2 = mo3721v ? 1 : 0;
            mo3911v1(i, 0);
        } else if (actionMasked == 1) {
            this.f3475e0.clear();
            mo3916x1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3474d0);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3474d0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f3473c0 != 1) {
                int i3 = x2 - this.f3476f0;
                int i4 = y2 - this.f3477g0;
                if (!mo3721v || Math.abs(i3) <= this.f3481j0) {
                    z = false;
                } else {
                    this.f3478h0 = x2;
                    z = true;
                }
                if (mo3722w && Math.abs(i4) > this.f3481j0) {
                    this.f3479i0 = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m3537r();
        } else if (actionMasked == 5) {
            this.f3474d0 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3478h0 = x3;
            this.f3476f0 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3479i0 = y3;
            this.f3477g0 = y3;
        } else if (actionMasked == 6) {
            m3510N0(motionEvent);
        }
        return this.f3473c0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1024d.m5866a("RV OnLayout");
        mo3752C();
        C1024d.m5867b();
        this.f3447G = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            mo3914x(i, i2);
            return;
        }
        boolean z = false;
        if (layoutManager.mo3726z0()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f3504v.mo3982i1(this.f3482k, this.f3501t0, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.f3454J0 = z;
            if (z || this.f3502u == null) {
                return;
            }
            if (this.f3501t0.f3539e == 1) {
                m3506D();
            }
            this.f3504v.mo3941L1(i, i2);
            this.f3501t0.f3544j = true;
            m3507E();
            this.f3504v.mo3947O1(i, i2);
            if (this.f3504v.mo3700R1()) {
                this.f3504v.mo3941L1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f3501t0.f3544j = true;
                m3507E();
                this.f3504v.mo3947O1(i, i2);
            }
            this.f3456K0 = getMeasuredWidth();
            this.f3458L0 = getMeasuredHeight();
        } else if (this.f3441C) {
            this.f3504v.mo3982i1(this.f3482k, this.f3501t0, i, i2);
        } else {
            if (this.f3459M) {
                mo3908u1();
                mo3765K0();
                m3512S0();
                mo3766L0();
                C0652a0 c0652a0 = this.f3501t0;
                if (c0652a0.f3546l) {
                    c0652a0.f3542h = true;
                } else {
                    this.f3486m.mo4363j();
                    this.f3501t0.f3542h = false;
                }
                this.f3459M = false;
                mo3913w1(false);
            } else if (this.f3501t0.f3546l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0662h abstractC0662h = this.f3502u;
            if (abstractC0662h != null) {
                this.f3501t0.f3540f = abstractC0662h.getItemCount();
            } else {
                this.f3501t0.f3540f = 0;
            }
            mo3908u1();
            this.f3504v.mo3982i1(this.f3482k, this.f3501t0, i, i2);
            mo3913w1(false);
            this.f3501t0.f3542h = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (mo3915x0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0684y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0684y c0684y = (C0684y) parcelable;
        this.f3484l = c0684y;
        super.onRestoreInstanceState(c0684y.mo6138l());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0684y c0684y = new C0684y(super.onSaveInstanceState());
        C0684y c0684y2 = this.f3484l;
        if (c0684y2 != null) {
            c0684y.mo4249C(c0684y2);
        } else {
            LayoutManager layoutManager = this.f3504v;
            c0684y.f3595c = layoutManager != null ? layoutManager.mo3716m1() : null;
        }
        return c0684y;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        mo3910v0();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (this.f3453J || this.f3455K) {
            return false;
        }
        if (m3509L(motionEvent)) {
            m3537r();
            return true;
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            return false;
        }
        boolean mo3721v = layoutManager.mo3721v();
        boolean mo3722w = this.f3504v.mo3722w();
        if (this.f3475e0 == null) {
            this.f3475e0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f3446F0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f3446F0;
        obtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.f3474d0 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f3478h0 = x;
            this.f3476f0 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f3479i0 = y;
            this.f3477g0 = y;
            if (mo3722w) {
                boolean z3 = mo3721v ? 1 : 0;
                char c = mo3721v ? 1 : 0;
                mo3721v = z3 | true;
            }
            int i = mo3721v ? 1 : 0;
            int i2 = mo3721v ? 1 : 0;
            mo3911v1(i, 0);
        } else if (actionMasked == 1) {
            this.f3475e0.addMovement(obtain);
            this.f3475e0.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f3487m0);
            float f = mo3721v ? -this.f3475e0.getXVelocity(this.f3474d0) : 0.0f;
            float f2 = mo3722w ? -this.f3475e0.getYVelocity(this.f3474d0) : 0.0f;
            if ((f == 0.0f && f2 == 0.0f) || !mo3800d0((int) f, (int) f2)) {
                setScrollState(0);
            }
            m3527g1();
            z2 = true;
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3474d0);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3474d0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            int i3 = this.f3478h0 - x2;
            int i4 = this.f3479i0 - y2;
            if (this.f3473c0 != 1) {
                if (mo3721v) {
                    int i5 = this.f3481j0;
                    i3 = i3 > 0 ? Math.max(0, i3 - i5) : Math.min(0, i3 + i5);
                    if (i3 != 0) {
                        z = true;
                        if (mo3722w) {
                            int i6 = this.f3481j0;
                            i4 = i4 > 0 ? Math.max(0, i4 - i6) : Math.min(0, i4 + i6);
                            if (i4 != 0) {
                                z = true;
                            }
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                }
                z = false;
                if (mo3722w) {
                }
                if (z) {
                }
            }
            int i7 = i3;
            int i8 = i4;
            if (this.f3473c0 == 1) {
                int[] iArr3 = this.f3448G0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (mo3756G(mo3721v ? i7 : 0, mo3722w ? i8 : 0, iArr3, this.f3445E0, 0)) {
                    int[] iArr4 = this.f3448G0;
                    i7 -= iArr4[0];
                    i8 -= iArr4[1];
                    int[] iArr5 = this.f3446F0;
                    int i9 = iArr5[0];
                    int[] iArr6 = this.f3445E0;
                    iArr5[0] = i9 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i10 = i8;
                int[] iArr7 = this.f3445E0;
                this.f3478h0 = x2 - iArr7[0];
                this.f3479i0 = y2 - iArr7[1];
                if (mo3844j1(mo3721v ? i7 : 0, mo3722w ? i10 : 0, motionEvent, 0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                RunnableC0730g runnableC0730g = this.f3497r0;
                if (runnableC0730g != null && (i7 != 0 || i10 != 0)) {
                    runnableC0730g.mo4469f(this, i7, i10);
                }
            }
        } else if (actionMasked == 3) {
            m3537r();
        } else if (actionMasked == 5) {
            this.f3474d0 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3478h0 = x3;
            this.f3476f0 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3479i0 = y3;
            this.f3477g0 = y3;
        } else if (actionMasked == 6) {
            m3510N0(motionEvent);
        }
        if (!z2) {
            this.f3475e0.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: p */
    void mo3866p(String str) {
        if (mo3915x0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + mo3774Q());
        } else if (this.f3466S <= 0) {
        } else {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + mo3774Q()));
        }
    }

    /* renamed from: p0 */
    public boolean mo3867p0() {
        return !this.f3447G || this.f3463P || this.f3486m.mo4368p();
    }

    /* renamed from: p1 */
    public void mo3868p1(int i, int i2) {
        mo3870q1(i, i2, null);
    }

    /* renamed from: q */
    boolean mo3869q(AbstractC0658d0 abstractC0658d0) {
        AbstractC0668m abstractC0668m = this.f3472b0;
        return abstractC0668m == null || abstractC0668m.mo4163g(abstractC0658d0, abstractC0658d0.getUnmodifiedPayloads());
    }

    /* renamed from: q1 */
    public void mo3870q1(int i, int i2, Interpolator interpolator) {
        mo3872r1(i, i2, interpolator, Integer.MIN_VALUE);
    }

    /* renamed from: r0 */
    void mo3871r0() {
        this.f3486m = new C0698a(new C0660f());
    }

    /* renamed from: r1 */
    public void mo3872r1(int i, int i2, Interpolator interpolator, int i3) {
        mo3878s1(i, i2, interpolator, i3, false);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        AbstractC0658d0 m3529j0 = m3529j0(view);
        if (m3529j0 != null) {
            if (m3529j0.isTmpDetached()) {
                m3529j0.clearTmpDetachFlag();
            } else if (!m3529j0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + m3529j0 + mo3774Q());
            }
        }
        view.clearAnimation();
        mo3748A(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f3504v.mo3986k1(this, this.f3501t0, view, view2) && view2 != null) {
            m3523e1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f3504v.mo3922B1(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f3512z.size();
        for (int i = 0; i < size; i++) {
            this.f3512z.get(i).mo32987x839c8bb2(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3449H != 0 || this.f3453J) {
            this.f3451I = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s1 */
    void mo3878s1(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3453J) {
        } else {
            int i4 = 0;
            if (!layoutManager.mo3721v()) {
                i = 0;
            }
            if (!this.f3504v.mo3722w()) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return;
            }
            if (!(i3 == Integer.MIN_VALUE || i3 > 0)) {
                scrollBy(i, i2);
                return;
            }
            if (z) {
                if (i != 0) {
                    i4 = 1;
                }
                if (i2 != 0) {
                    i4 |= 2;
                }
                mo3911v1(i4, 1);
            }
            this.f3495q0.mo4038e(i, i2, i3, interpolator);
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3453J) {
        } else {
            boolean mo3721v = layoutManager.mo3721v();
            boolean mo3722w = this.f3504v.mo3722w();
            if (!mo3721v && !mo3722w) {
                return;
            }
            if (!mo3721v) {
                i = 0;
            }
            if (!mo3722w) {
                i2 = 0;
            }
            mo3844j1(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (mo3853o1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C0752q c0752q) {
        this.f3438A0 = c0752q;
        C1132w.m6319n0(this, c0752q);
    }

    public void setAdapter(AbstractC0662h abstractC0662h) {
        setLayoutFrozen(false);
        m3533m1(abstractC0662h, false, true);
        mo3779T0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(AbstractC0666k abstractC0666k) {
        if (abstractC0666k == this.f3440B0) {
            return;
        }
        this.f3440B0 = abstractC0666k;
        setChildrenDrawingOrderEnabled(abstractC0666k != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f3492p) {
            mo3910v0();
        }
        this.f3492p = z;
        super.setClipToPadding(z);
        if (this.f3447G) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C0667l c0667l) {
        C1063h.m5965c(c0667l);
        this.f3467T = c0667l;
        mo3910v0();
    }

    public void setHasFixedSize(boolean z) {
        this.f3441C = z;
    }

    public void setItemAnimator(AbstractC0668m abstractC0668m) {
        AbstractC0668m abstractC0668m2 = this.f3472b0;
        if (abstractC0668m2 != null) {
            abstractC0668m2.mo4167k();
            this.f3472b0.mo4178v(null);
        }
        this.f3472b0 = abstractC0668m;
        if (abstractC0668m != null) {
            abstractC0668m.mo4178v(this.f3511y0);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.f3482k.mo4218G(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        if (layoutManager == this.f3504v) {
            return;
        }
        mo3917y1();
        if (this.f3504v != null) {
            AbstractC0668m abstractC0668m = this.f3472b0;
            if (abstractC0668m != null) {
                abstractC0668m.mo4167k();
            }
            this.f3504v.mo4009u1(this.f3482k);
            this.f3504v.mo4011v1(this.f3482k);
            this.f3482k.mo4225c();
            if (this.f3439B) {
                this.f3504v.mo3939L(this, this.f3482k);
            }
            this.f3504v.mo3949P1(null);
            this.f3504v = null;
        } else {
            this.f3482k.mo4225c();
        }
        this.f3488n.mo4398o();
        this.f3504v = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.f3515b != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f3515b.mo3774Q());
            }
            layoutManager.mo3949P1(this);
            if (this.f3439B) {
                this.f3504v.mo3936K(this);
            }
        }
        this.f3482k.mo4221K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().mo6084m(z);
    }

    public void setOnFlingListener(AbstractC0676r abstractC0676r) {
        this.f3483k0 = abstractC0676r;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0678t abstractC0678t) {
        this.f3503u0 = abstractC0678t;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f3493p0 = z;
    }

    public void setRecycledViewPool(C0679u c0679u) {
        this.f3482k.mo4216E(c0679u);
    }

    @Deprecated
    public void setRecyclerListener(AbstractC0682w abstractC0682w) {
        this.f3506w = abstractC0682w;
    }

    void setScrollState(int i) {
        if (i == this.f3473c0) {
            return;
        }
        this.f3473c0 = i;
        if (i != 2) {
            m3544z1();
        }
        mo3760I(i);
    }

    public void setScrollingTouchSlop(int i) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.f3481j0 = scaledTouchSlop;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f3481j0 = scaledTouchSlop;
    }

    public void setViewCacheExtension(AbstractC0654b0 abstractC0654b0) {
        this.f3482k.mo4217F(abstractC0654b0);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().mo6085o(i);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public void stopNestedScroll() {
        getScrollingChildHelper().mo6087q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.f3453J) {
            mo3866p("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f3453J = true;
                this.f3455K = true;
                mo3917y1();
                return;
            }
            this.f3453J = false;
            if (this.f3451I && this.f3504v != null && this.f3502u != null) {
                requestLayout();
            }
            this.f3451I = false;
        }
    }

    /* renamed from: t */
    void mo3904t() {
        int mo4394j = this.f3488n.mo4394j();
        for (int i = 0; i < mo4394j; i++) {
            AbstractC0658d0 m3529j0 = m3529j0(this.f3488n.mo4393i(i));
            if (!m3529j0.shouldIgnore()) {
                m3529j0.clearOldPosition();
            }
        }
        this.f3482k.mo4226d();
    }

    /* renamed from: t1 */
    public void mo3905t1(int i) {
        if (this.f3453J) {
            return;
        }
        LayoutManager layoutManager = this.f3504v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.mo3702T1(this, this.f3501t0, i);
        }
    }

    /* renamed from: u */
    void mo3906u(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.f3468U;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.f3468U.onRelease();
            z = this.f3468U.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3470W;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f3470W.onRelease();
            z |= this.f3470W.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3469V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f3469V.onRelease();
            z |= this.f3469V.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3471a0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f3471a0.onRelease();
            z |= this.f3471a0.isFinished();
        }
        if (z) {
            C1132w.m6299d0(this);
        }
    }

    /* renamed from: u0 */
    void mo3907u0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C0725f(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C1247b.f6107a), resources.getDimensionPixelSize(C1247b.f6109c), resources.getDimensionPixelOffset(C1247b.f6108b));
            return;
        }
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + mo3774Q());
    }

    /* renamed from: u1 */
    void mo3908u1() {
        int i = this.f3449H + 1;
        this.f3449H = i;
        if (i != 1 || this.f3453J) {
            return;
        }
        this.f3451I = false;
    }

    /* renamed from: v */
    void mo3909v() {
        if (!this.f3447G || this.f3463P) {
            C1024d.m5866a("RV FullInvalidate");
            mo3752C();
            C1024d.m5867b();
        } else if (!this.f3486m.mo4368p()) {
        } else {
            if (this.f3486m.mo4367o(4) && !this.f3486m.mo4367o(11)) {
                C1024d.m5866a("RV PartialInvalidate");
                mo3908u1();
                mo3765K0();
                this.f3486m.mo4374w();
                if (!this.f3451I) {
                    if (m3536q0()) {
                        mo3752C();
                    } else {
                        this.f3486m.mo4362i();
                    }
                }
                mo3913w1(true);
                mo3766L0();
            } else if (!this.f3486m.mo4368p()) {
                return;
            } else {
                C1024d.m5866a("RV FullInvalidate");
                mo3752C();
            }
            C1024d.m5867b();
        }
    }

    /* renamed from: v0 */
    void mo3910v0() {
        this.f3471a0 = null;
        this.f3469V = null;
        this.f3470W = null;
        this.f3468U = null;
    }

    /* renamed from: v1 */
    public boolean mo3911v1(int i, int i2) {
        return getScrollingChildHelper().mo6086p(i, i2);
    }

    /* renamed from: w0 */
    boolean mo3912w0() {
        AccessibilityManager accessibilityManager = this.f3461N;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: w1 */
    void mo3913w1(boolean z) {
        if (this.f3449H < 1) {
            this.f3449H = 1;
        }
        if (!z && !this.f3453J) {
            this.f3451I = false;
        }
        if (this.f3449H == 1) {
            if (z && this.f3451I && !this.f3453J && this.f3504v != null && this.f3502u != null) {
                mo3752C();
            }
            if (!this.f3453J) {
                this.f3451I = false;
            }
        }
        this.f3449H--;
    }

    /* renamed from: x */
    void mo3914x(int i, int i2) {
        setMeasuredDimension(LayoutManager.m3642y(i, getPaddingLeft() + getPaddingRight(), C1132w.m6253D(this)), LayoutManager.m3642y(i2, getPaddingTop() + getPaddingBottom(), C1132w.m6251C(this)));
    }

    /* renamed from: x0 */
    public boolean mo3915x0() {
        return this.f3465R > 0;
    }

    /* renamed from: x1 */
    public void mo3916x1(int i) {
        getScrollingChildHelper().mo6088r(i);
    }

    /* renamed from: y1 */
    public void mo3917y1() {
        setScrollState(0);
        m3544z1();
    }

    /* renamed from: z */
    void mo3918z(View view) {
        AbstractC0658d0 m3529j0 = m3529j0(view);
        mo3761I0(view);
        AbstractC0662h abstractC0662h = this.f3502u;
        if (abstractC0662h != null && m3529j0 != null) {
            abstractC0662h.onViewAttachedToWindow(m3529j0);
        }
        List<AbstractC0675q> list = this.f3462O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3462O.get(size).mo4194b(view);
            }
        }
    }

    /* renamed from: z0 */
    void mo3919z0(int i) {
        if (this.f3504v == null) {
            return;
        }
        setScrollState(2);
        this.f3504v.mo3692H1(i);
        awakenScrollBars();
    }
}
