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
import androidx.core.widget.C0502d;
import androidx.recyclerview.widget.C0715a;
import androidx.recyclerview.widget.C0719c;
import androidx.recyclerview.widget.C0776q;
import androidx.recyclerview.widget.C0782u;
import androidx.recyclerview.widget.C0785v;
import androidx.recyclerview.widget.RunnableC0747g;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.umeng.analytics.pro.C6922o;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b.p028g.p034h.C1050d;
import p006b.p028g.p037k.C1089h;
import p006b.p028g.p038l.AbstractC1146k;
import p006b.p028g.p038l.AbstractC1155t;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1145j;
import p006b.p028g.p038l.C1147l;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.C1170x;
import p006b.p028g.p038l.p039f0.C1123b;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p006b.p057p.C1272a;
import p006b.p057p.C1273b;
import p006b.p057p.C1275d;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements AbstractC1155t, AbstractC1146k {

    /* renamed from: a */
    private static final int[] f3429a = {16843830};

    /* renamed from: b */
    static final boolean f3430b;

    /* renamed from: c */
    static final boolean f3431c;

    /* renamed from: d */
    static final boolean f3432d;

    /* renamed from: e */
    static final boolean f3433e;

    /* renamed from: f */
    private static final boolean f3434f;

    /* renamed from: g */
    private static final boolean f3435g;

    /* renamed from: h */
    private static final Class<?>[] f3436h;

    /* renamed from: i */
    static final Interpolator f3437i;

    /* renamed from: A */
    private AbstractC0694s f3438A;

    /* renamed from: A0 */
    C0776q f3439A0;

    /* renamed from: B */
    boolean f3440B;

    /* renamed from: B0 */
    private AbstractC0683k f3441B0;

    /* renamed from: C */
    boolean f3442C;

    /* renamed from: C0 */
    private final int[] f3443C0;

    /* renamed from: D */
    boolean f3444D;

    /* renamed from: D0 */
    private C1147l f3445D0;

    /* renamed from: E0 */
    private final int[] f3446E0;

    /* renamed from: F0 */
    private final int[] f3447F0;

    /* renamed from: G */
    boolean f3448G;

    /* renamed from: G0 */
    final int[] f3449G0;

    /* renamed from: H */
    private int f3450H;

    /* renamed from: H0 */
    final List<AbstractC0675d0> f3451H0;

    /* renamed from: I */
    boolean f3452I;

    /* renamed from: I0 */
    private Runnable f3453I0;

    /* renamed from: J */
    boolean f3454J;

    /* renamed from: J0 */
    private boolean f3455J0;

    /* renamed from: K */
    private boolean f3456K;

    /* renamed from: K0 */
    private int f3457K0;

    /* renamed from: L */
    private int f3458L;

    /* renamed from: L0 */
    private int f3459L0;

    /* renamed from: M */
    boolean f3460M;

    /* renamed from: M0 */
    private final C0785v.AbstractC0787b f3461M0;

    /* renamed from: N */
    private final AccessibilityManager f3462N;

    /* renamed from: O */
    private List<AbstractC0692q> f3463O;

    /* renamed from: P */
    boolean f3464P;

    /* renamed from: Q */
    boolean f3465Q;

    /* renamed from: R */
    private int f3466R;

    /* renamed from: S */
    private int f3467S;

    /* renamed from: T */
    private C0684l f3468T;

    /* renamed from: U */
    private EdgeEffect f3469U;

    /* renamed from: V */
    private EdgeEffect f3470V;

    /* renamed from: W */
    private EdgeEffect f3471W;

    /* renamed from: a0 */
    private EdgeEffect f3472a0;

    /* renamed from: b0 */
    AbstractC0685m f3473b0;

    /* renamed from: c0 */
    private int f3474c0;

    /* renamed from: d0 */
    private int f3475d0;

    /* renamed from: e0 */
    private VelocityTracker f3476e0;

    /* renamed from: f0 */
    private int f3477f0;

    /* renamed from: g0 */
    private int f3478g0;

    /* renamed from: h0 */
    private int f3479h0;

    /* renamed from: i0 */
    private int f3480i0;

    /* renamed from: j */
    private final C0700x f3481j;

    /* renamed from: j0 */
    private int f3482j0;

    /* renamed from: k */
    final C0698v f3483k;

    /* renamed from: k0 */
    private AbstractC0693r f3484k0;

    /* renamed from: l */
    C0701y f3485l;

    /* renamed from: l0 */
    private final int f3486l0;

    /* renamed from: m */
    C0715a f3487m;

    /* renamed from: m0 */
    private final int f3488m0;

    /* renamed from: n */
    C0719c f3489n;

    /* renamed from: n0 */
    private float f3490n0;

    /* renamed from: o */
    final C0785v f3491o;

    /* renamed from: o0 */
    private float f3492o0;

    /* renamed from: p */
    boolean f3493p;

    /* renamed from: p0 */
    private boolean f3494p0;

    /* renamed from: q */
    final Runnable f3495q;

    /* renamed from: q0 */
    final RunnableC0673c0 f3496q0;

    /* renamed from: r */
    final Rect f3497r;

    /* renamed from: r0 */
    RunnableC0747g f3498r0;

    /* renamed from: s */
    private final Rect f3499s;

    /* renamed from: s0 */
    RunnableC0747g.C0749b f3500s0;

    /* renamed from: t */
    final RectF f3501t;

    /* renamed from: t0 */
    final C0669a0 f3502t0;

    /* renamed from: u */
    AbstractC0679h f3503u;

    /* renamed from: u0 */
    private AbstractC0695t f3504u0;

    /* renamed from: v */
    LayoutManager f3505v;

    /* renamed from: v0 */
    private List<AbstractC0695t> f3506v0;

    /* renamed from: w */
    AbstractC0699w f3507w;

    /* renamed from: w0 */
    boolean f3508w0;

    /* renamed from: x */
    final List<AbstractC0699w> f3509x;

    /* renamed from: x0 */
    boolean f3510x0;

    /* renamed from: y */
    final ArrayList<AbstractC0690o> f3511y;

    /* renamed from: y0 */
    private AbstractC0685m.AbstractC0687b f3512y0;

    /* renamed from: z */
    private final ArrayList<AbstractC0694s> f3513z;

    /* renamed from: z0 */
    boolean f3514z0;

    /* loaded from: classes.dex */
    public static abstract class LayoutManager {

        /* renamed from: a */
        C0719c f3515a;

        /* renamed from: b */
        RecyclerView f3516b;

        /* renamed from: c */
        private final C0782u.AbstractC0784b f3517c;

        /* renamed from: d */
        private final C0782u.AbstractC0784b f3518d;

        /* renamed from: e */
        C0782u f3519e;

        /* renamed from: f */
        C0782u f3520f;

        /* renamed from: g */
        AbstractC0703z f3521g;

        /* renamed from: h */
        boolean f3522h = false;

        /* renamed from: i */
        boolean f3523i = false;

        /* renamed from: j */
        boolean f3524j = false;

        /* renamed from: k */
        private boolean f3525k = true;

        /* renamed from: l */
        private boolean f3526l = true;

        /* renamed from: m */
        int f3527m;

        /* renamed from: n */
        boolean f3528n;

        /* renamed from: o */
        private int f3529o;

        /* renamed from: p */
        private int f3530p;

        /* renamed from: q */
        private int f3531q;

        /* renamed from: r */
        private int f3532r;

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
        public class C0665a implements C0782u.AbstractC0784b {
            C0665a() {
                LayoutManager.this = r1;
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: a */
            public View mo24078a(int i) {
                return LayoutManager.this.m24673T(i);
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: b */
            public int mo24077b(View view) {
                return LayoutManager.this.m24658b0(view) - ((ViewGroup.MarginLayoutParams) ((C0691p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: c */
            public int mo24076c() {
                return LayoutManager.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: d */
            public int mo24075d() {
                return LayoutManager.this.m24621v0() - LayoutManager.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: e */
            public int mo24074e(View view) {
                return LayoutManager.this.m24655e0(view) + ((ViewGroup.MarginLayoutParams) ((C0691p) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$b */
        /* loaded from: classes.dex */
        public class C0666b implements C0782u.AbstractC0784b {
            C0666b() {
                LayoutManager.this = r1;
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: a */
            public View mo24078a(int i) {
                return LayoutManager.this.m24673T(i);
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: b */
            public int mo24077b(View view) {
                return LayoutManager.this.m24654f0(view) - ((ViewGroup.MarginLayoutParams) ((C0691p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: c */
            public int mo24076c() {
                return LayoutManager.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: d */
            public int mo24075d() {
                return LayoutManager.this.m24652h0() - LayoutManager.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.C0782u.AbstractC0784b
            /* renamed from: e */
            public int mo24074e(View view) {
                return LayoutManager.this.m24661Z(view) + ((ViewGroup.MarginLayoutParams) ((C0691p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$c */
        /* loaded from: classes.dex */
        public interface AbstractC0667c {
            /* renamed from: a */
            void mo24223a(int i, int i2);
        }

        public LayoutManager() {
            C0665a c0665a = new C0665a();
            this.f3517c = c0665a;
            C0666b c0666b = new C0666b();
            this.f3518d = c0666b;
            this.f3519e = new C0782u(c0665a);
            this.f3520f = new C0782u(c0666b);
        }

        /* renamed from: A0 */
        private boolean m24709A0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int m24621v0 = m24621v0() - getPaddingRight();
            int m24652h0 = m24652h0() - getPaddingBottom();
            Rect rect = this.f3516b.f3497r;
            m24659a0(focusedChild, rect);
            return rect.left - i < m24621v0 && rect.right - i > paddingLeft && rect.top - i2 < m24652h0 && rect.bottom - i2 > paddingTop;
        }

        /* renamed from: E0 */
        private static boolean m24702E0(int i, int i2, int i3) {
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
        private void m24699F1(C0698v c0698v, int i, View view) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0.shouldIgnore()) {
                return;
            }
            if (m24760j0.isInvalid() && !m24760j0.isRemoved() && !this.f3516b.f3503u.hasStableIds()) {
                m24708A1(i);
                c0698v.m24550C(m24760j0);
                return;
            }
            m24695I(i);
            c0698v.m24549D(view);
            this.f3516b.f3491o.m24063k(m24760j0);
        }

        /* renamed from: J */
        private void m24693J(int i, View view) {
            this.f3515a.m24327d(i);
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
            if (r5 == 1073741824) goto L8;
         */
        /* renamed from: V */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int m24669V(int i, int i2, int i3, int i4, boolean z) {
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
        private int[] m24666W(View view, Rect rect) {
            int[] iArr = new int[2];
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int m24621v0 = m24621v0() - getPaddingRight();
            int m24652h0 = m24652h0() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - paddingLeft;
            int min = Math.min(0, i);
            int i2 = top - paddingTop;
            int min2 = Math.min(0, i2);
            int i3 = width - m24621v0;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - m24652h0);
            if (m24647k0() != 1) {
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
        public static Properties m24636p0(Context context, AttributeSet attributeSet, int i, int i2) {
            Properties properties = new Properties();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1275d.f6110f, i, i2);
            properties.orientation = obtainStyledAttributes.getInt(C1275d.f6111g, 1);
            properties.spanCount = obtainStyledAttributes.getInt(C1275d.f6121q, 1);
            properties.reverseLayout = obtainStyledAttributes.getBoolean(C1275d.f6120p, false);
            properties.stackFromEnd = obtainStyledAttributes.getBoolean(C1275d.f6122r, false);
            obtainStyledAttributes.recycle();
            return properties;
        }

        /* renamed from: q */
        private void m24634q(View view, int i, boolean z) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (z || m24760j0.isRemoved()) {
                this.f3516b.f3491o.m24072b(m24760j0);
            } else {
                this.f3516b.f3491o.m24058p(m24760j0);
            }
            C0691p c0691p = (C0691p) view.getLayoutParams();
            if (m24760j0.wasReturnedFromScrap() || m24760j0.isScrap()) {
                if (m24760j0.isScrap()) {
                    m24760j0.unScrap();
                } else {
                    m24760j0.clearReturnedFromScrapFlag();
                }
                this.f3515a.m24328c(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f3516b) {
                int m24318m = this.f3515a.m24318m(view);
                if (i == -1) {
                    i = this.f3515a.m24324g();
                }
                if (m24318m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f3516b.indexOfChild(view) + this.f3516b.m24807Q());
                } else if (m24318m != i) {
                    this.f3516b.f3505v.m24689K0(m24318m, i);
                }
            } else {
                this.f3515a.m24330a(view, i, false);
                c0691p.f3580c = true;
                AbstractC0703z abstractC0703z = this.f3521g;
                if (abstractC0703z != null && abstractC0703z.m24499h()) {
                    this.f3521g.m24496k(view);
                }
            }
            if (c0691p.f3581d) {
                m24760j0.itemView.invalidate();
                c0691p.f3581d = false;
            }
        }

        /* renamed from: y */
        public static int m24615y(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
        }

        /* renamed from: A */
        public void mo24710A(int i, AbstractC0667c abstractC0667c) {
        }

        /* renamed from: A1 */
        public void m24708A1(int i) {
            if (m24673T(i) != null) {
                this.f3515a.m24314q(i);
            }
        }

        /* renamed from: B */
        public int mo11649B(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: B0 */
        public final boolean m24707B0() {
            return this.f3526l;
        }

        /* renamed from: B1 */
        public boolean m24706B1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return mo23845C1(recyclerView, view, rect, z, false);
        }

        /* renamed from: C */
        public int mo11647C(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: C0 */
        public boolean m24705C0(C0698v c0698v, C0669a0 c0669a0) {
            return false;
        }

        /* renamed from: C1 */
        public boolean mo23845C1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] m24666W = m24666W(view, rect);
            int i = m24666W[0];
            int i2 = m24666W[1];
            if ((!z2 || m24709A0(recyclerView, i, i2)) && !(i == 0 && i2 == 0)) {
                if (z) {
                    recyclerView.scrollBy(i, i2);
                } else {
                    recyclerView.m24738q1(i, i2);
                }
                return true;
            }
            return false;
        }

        /* renamed from: D */
        public int mo11645D(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: D0 */
        public boolean m24704D0() {
            return this.f3525k;
        }

        /* renamed from: D1 */
        public void m24703D1() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* renamed from: E */
        public int mo11643E(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: E1 */
        public void m24701E1() {
            this.f3522h = true;
        }

        /* renamed from: F */
        public int mo11640F(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: F0 */
        public boolean m24700F0() {
            AbstractC0703z abstractC0703z = this.f3521g;
            return abstractC0703z != null && abstractC0703z.m24499h();
        }

        /* renamed from: G */
        public int mo11638G(C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: G0 */
        public boolean m24698G0(View view, boolean z, boolean z2) {
            boolean z3 = this.f3519e.m24084b(view, 24579) && this.f3520f.m24084b(view, 24579);
            return z ? z3 : !z3;
        }

        /* renamed from: G1 */
        public int mo5325G1(int i, C0698v c0698v, C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: H */
        public void m24697H(C0698v c0698v) {
            for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
                m24699F1(c0698v, m24672U, m24673T(m24672U));
            }
        }

        /* renamed from: H0 */
        public void m24696H0(View view, int i, int i2, int i3, int i4) {
            Rect rect = ((C0691p) view.getLayoutParams()).f3579b;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        /* renamed from: H1 */
        public void mo5450H1(int i) {
        }

        /* renamed from: I */
        public void m24695I(int i) {
            m24693J(i, m24673T(i));
        }

        /* renamed from: I0 */
        public void m24694I0(View view, int i, int i2, int i3, int i4) {
            C0691p c0691p = (C0691p) view.getLayoutParams();
            Rect rect = c0691p.f3579b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) c0691p).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin);
        }

        /* renamed from: I1 */
        public int mo5324I1(int i, C0698v c0698v, C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: J0 */
        public void m24692J0(View view, int i, int i2) {
            C0691p c0691p = (C0691p) view.getLayoutParams();
            Rect m24748n0 = this.f3516b.m24748n0(view);
            int i3 = i + m24748n0.left + m24748n0.right;
            int i4 = i2 + m24748n0.top + m24748n0.bottom;
            int m24669V = m24669V(m24621v0(), m24619w0(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c0691p).leftMargin + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin + i3, ((ViewGroup.MarginLayoutParams) c0691p).width, mo5423v());
            int m24669V2 = m24669V(m24652h0(), m24651i0(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c0691p).topMargin + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) c0691p).height, mo5400w());
            if (m24678Q1(view, m24669V, m24669V2, c0691p)) {
                view.measure(m24669V, m24669V2);
            }
        }

        @Deprecated
        /* renamed from: J1 */
        public void m24691J1(boolean z) {
            this.f3524j = z;
        }

        /* renamed from: K */
        void m24690K(RecyclerView recyclerView) {
            this.f3523i = true;
            mo5323P0(recyclerView);
        }

        /* renamed from: K0 */
        public void m24689K0(int i, int i2) {
            View m24673T = m24673T(i);
            if (m24673T != null) {
                m24695I(i);
                m24630s(m24673T, i2);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f3516b.toString());
        }

        /* renamed from: K1 */
        void m24688K1(RecyclerView recyclerView) {
            m24686L1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* renamed from: L */
        void m24687L(RecyclerView recyclerView, C0698v c0698v) {
            this.f3523i = false;
            mo11624R0(recyclerView, c0698v);
        }

        /* renamed from: L0 */
        public void mo24476L0(int i) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                recyclerView.m24831D0(i);
            }
        }

        /* renamed from: L1 */
        void m24686L1(int i, int i2) {
            this.f3531q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.f3529o = mode;
            if (mode == 0 && !RecyclerView.f3431c) {
                this.f3531q = 0;
            }
            this.f3532r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f3530p = mode2;
            if (mode2 != 0 || RecyclerView.f3431c) {
                return;
            }
            this.f3532r = 0;
        }

        /* renamed from: M */
        public View m24685M(View view) {
            View m24801T;
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView == null || (m24801T = recyclerView.m24801T(view)) == null || this.f3515a.m24317n(m24801T)) {
                return null;
            }
            return m24801T;
        }

        /* renamed from: M0 */
        public void mo24474M0(int i) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                recyclerView.m24829E0(i);
            }
        }

        /* renamed from: M1 */
        public void m24684M1(int i, int i2) {
            this.f3516b.setMeasuredDimension(i, i2);
        }

        /* renamed from: N */
        public View mo24683N(int i) {
            int m24672U = m24672U();
            for (int i2 = 0; i2 < m24672U; i2++) {
                View m24673T = m24673T(i2);
                AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(m24673T);
                if (m24760j0 != null && m24760j0.getLayoutPosition() == i && !m24760j0.shouldIgnore() && (this.f3516b.f3502t0.m24607e() || !m24760j0.isRemoved())) {
                    return m24673T;
                }
            }
            return null;
        }

        /* renamed from: N0 */
        public void mo5449N0(AbstractC0679h abstractC0679h, AbstractC0679h abstractC0679h2) {
        }

        /* renamed from: N1 */
        public void mo24472N1(Rect rect, int i, int i2) {
            m24684M1(m24615y(i, rect.width() + getPaddingLeft() + getPaddingRight(), m24641n0()), m24615y(i2, rect.height() + getPaddingTop() + getPaddingBottom(), m24643m0()));
        }

        /* renamed from: O */
        public abstract C0691p mo5406O();

        /* renamed from: O0 */
        public boolean m24682O0(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* renamed from: O1 */
        void m24681O1(int i, int i2) {
            int m24672U = m24672U();
            if (m24672U == 0) {
                this.f3516b.m24719x(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int i6 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            for (int i7 = 0; i7 < m24672U; i7++) {
                View m24673T = m24673T(i7);
                Rect rect = this.f3516b.f3497r;
                m24659a0(m24673T, rect);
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
            this.f3516b.f3497r.set(i5, i6, i3, i4);
            mo24472N1(this.f3516b.f3497r, i, i2);
        }

        /* renamed from: P */
        public C0691p mo11628P(Context context, AttributeSet attributeSet) {
            return new C0691p(context, attributeSet);
        }

        /* renamed from: P0 */
        public void mo5323P0(RecyclerView recyclerView) {
        }

        /* renamed from: P1 */
        void m24680P1(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f3516b = null;
                this.f3515a = null;
                height = 0;
                this.f3531q = 0;
            } else {
                this.f3516b = recyclerView;
                this.f3515a = recyclerView.f3489n;
                this.f3531q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.f3532r = height;
            this.f3529o = 1073741824;
            this.f3530p = 1073741824;
        }

        /* renamed from: Q */
        public C0691p mo24468Q(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof C0691p ? new C0691p((C0691p) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0691p((ViewGroup.MarginLayoutParams) layoutParams) : new C0691p(layoutParams);
        }

        @Deprecated
        /* renamed from: Q0 */
        public void m24679Q0(RecyclerView recyclerView) {
        }

        /* renamed from: Q1 */
        public boolean m24678Q1(View view, int i, int i2, C0691p c0691p) {
            return view.isLayoutRequested() || !this.f3525k || !m24702E0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) c0691p).width) || !m24702E0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) c0691p).height);
        }

        /* renamed from: R */
        public int m24677R() {
            return -1;
        }

        /* renamed from: R0 */
        public void mo11624R0(RecyclerView recyclerView, C0698v c0698v) {
            m24679Q0(recyclerView);
        }

        /* renamed from: R1 */
        boolean mo24676R1() {
            return false;
        }

        /* renamed from: S */
        public int m24675S(View view) {
            return ((C0691p) view.getLayoutParams()).f3579b.bottom;
        }

        /* renamed from: S0 */
        public View mo24465S0(View view, int i, C0698v c0698v, C0669a0 c0669a0) {
            return null;
        }

        /* renamed from: S1 */
        public boolean m24674S1(View view, int i, int i2, C0691p c0691p) {
            return !this.f3525k || !m24702E0(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) c0691p).width) || !m24702E0(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) c0691p).height);
        }

        /* renamed from: T */
        public View m24673T(int i) {
            C0719c c0719c = this.f3515a;
            if (c0719c != null) {
                return c0719c.m24325f(i);
            }
            return null;
        }

        /* renamed from: T0 */
        public void mo24463T0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3516b;
            m24671U0(recyclerView.f3483k, recyclerView.f3502t0, accessibilityEvent);
        }

        /* renamed from: T1 */
        public void mo5448T1(RecyclerView recyclerView, C0669a0 c0669a0, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* renamed from: U */
        public int m24672U() {
            C0719c c0719c = this.f3515a;
            if (c0719c != null) {
                return c0719c.m24324g();
            }
            return 0;
        }

        /* renamed from: U0 */
        public void m24671U0(C0698v c0698v, C0669a0 c0669a0, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f3516b.canScrollVertically(-1) && !this.f3516b.canScrollHorizontally(-1) && !this.f3516b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            AbstractC0679h abstractC0679h = this.f3516b.f3503u;
            if (abstractC0679h == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC0679h.getItemCount());
        }

        /* renamed from: U1 */
        public void m24670U1(AbstractC0703z abstractC0703z) {
            AbstractC0703z abstractC0703z2 = this.f3521g;
            if (abstractC0703z2 != null && abstractC0703z != abstractC0703z2 && abstractC0703z2.m24499h()) {
                this.f3521g.m24493r();
            }
            this.f3521g = abstractC0703z;
            abstractC0703z.m24494q(this.f3516b, this);
        }

        /* renamed from: V0 */
        public void m24668V0(C1124c c1124c) {
            RecyclerView recyclerView = this.f3516b;
            mo23844W0(recyclerView.f3483k, recyclerView.f3502t0, c1124c);
        }

        /* renamed from: V1 */
        void m24667V1() {
            AbstractC0703z abstractC0703z = this.f3521g;
            if (abstractC0703z != null) {
                abstractC0703z.m24493r();
            }
        }

        /* renamed from: W0 */
        public void mo23844W0(C0698v c0698v, C0669a0 c0669a0, C1124c c1124c) {
            if (this.f3516b.canScrollVertically(-1) || this.f3516b.canScrollHorizontally(-1)) {
                c1124c.m22765a(8192);
                c1124c.m22716y0(true);
            }
            if (this.f3516b.canScrollVertically(1) || this.f3516b.canScrollHorizontally(1)) {
                c1124c.m22765a(4096);
                c1124c.m22716y0(true);
            }
            c1124c.m22756e0(C1124c.C1126b.m22708b(mo24632r0(c0698v, c0669a0), mo24663Y(c0698v, c0669a0), m24705C0(c0698v, c0669a0), m24629s0(c0698v, c0669a0)));
        }

        /* renamed from: W1 */
        public boolean mo24459W1() {
            return false;
        }

        /* renamed from: X */
        public boolean m24665X() {
            RecyclerView recyclerView = this.f3516b;
            return recyclerView != null && recyclerView.f3493p;
        }

        /* renamed from: X0 */
        public void m24664X0(View view, C1124c c1124c) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0 == null || m24760j0.isRemoved() || this.f3515a.m24317n(m24760j0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f3516b;
            mo24662Y0(recyclerView.f3483k, recyclerView.f3502t0, view, c1124c);
        }

        /* renamed from: Y */
        public int mo24663Y(C0698v c0698v, C0669a0 c0669a0) {
            return -1;
        }

        /* renamed from: Y0 */
        public void mo24662Y0(C0698v c0698v, C0669a0 c0669a0, View view, C1124c c1124c) {
        }

        /* renamed from: Z */
        public int m24661Z(View view) {
            return view.getBottom() + m24675S(view);
        }

        /* renamed from: Z0 */
        public View m24660Z0(View view, int i) {
            return null;
        }

        /* renamed from: a0 */
        public void m24659a0(View view, Rect rect) {
            RecyclerView.m24757k0(view, rect);
        }

        /* renamed from: a1 */
        public void mo11611a1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: b0 */
        public int m24658b0(View view) {
            return view.getLeft() - m24645l0(view);
        }

        /* renamed from: b1 */
        public void mo24449b1(RecyclerView recyclerView) {
        }

        /* renamed from: c0 */
        public int m24657c0(View view) {
            Rect rect = ((C0691p) view.getLayoutParams()).f3579b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* renamed from: c1 */
        public void mo11608c1(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* renamed from: d0 */
        public int m24656d0(View view) {
            Rect rect = ((C0691p) view.getLayoutParams()).f3579b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* renamed from: d1 */
        public void mo11606d1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: e0 */
        public int m24655e0(View view) {
            return view.getRight() + m24633q0(view);
        }

        /* renamed from: e1 */
        public void mo11604e1(RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: f0 */
        public int m24654f0(View view) {
            return view.getTop() - m24626t0(view);
        }

        /* renamed from: f1 */
        public void mo11602f1(RecyclerView recyclerView, int i, int i2, Object obj) {
            mo11604e1(recyclerView, i, i2);
        }

        /* renamed from: g0 */
        public View m24653g0() {
            View focusedChild;
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f3515a.m24317n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* renamed from: g1 */
        public void mo5317g1(C0698v c0698v, C0669a0 c0669a0) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return C1158w.m22636F(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return C1158w.m22634G(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* renamed from: h0 */
        public int m24652h0() {
            return this.f3532r;
        }

        /* renamed from: h1 */
        public void mo11599h1(C0669a0 c0669a0) {
        }

        /* renamed from: i0 */
        public int m24651i0() {
            return this.f3530p;
        }

        /* renamed from: i1 */
        public void m24650i1(C0698v c0698v, C0669a0 c0669a0, int i, int i2) {
            this.f3516b.m24719x(i, i2);
        }

        /* renamed from: j0 */
        public int m24649j0() {
            RecyclerView recyclerView = this.f3516b;
            AbstractC0679h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        @Deprecated
        /* renamed from: j1 */
        public boolean m24648j1(RecyclerView recyclerView, View view, View view2) {
            return m24700F0() || recyclerView.m24718x0();
        }

        /* renamed from: k0 */
        public int m24647k0() {
            return C1158w.m22644B(this.f3516b);
        }

        /* renamed from: k1 */
        public boolean m24646k1(RecyclerView recyclerView, C0669a0 c0669a0, View view, View view2) {
            return m24648j1(recyclerView, view, view2);
        }

        /* renamed from: l0 */
        public int m24645l0(View view) {
            return ((C0691p) view.getLayoutParams()).f3579b.left;
        }

        /* renamed from: l1 */
        public void mo11594l1(Parcelable parcelable) {
        }

        /* renamed from: m */
        public void m24644m(View view) {
            m24642n(view, -1);
        }

        /* renamed from: m0 */
        public int m24643m0() {
            return C1158w.m22642C(this.f3516b);
        }

        /* renamed from: m1 */
        public Parcelable mo11592m1() {
            return null;
        }

        /* renamed from: n */
        public void m24642n(View view, int i) {
            m24634q(view, i, true);
        }

        /* renamed from: n0 */
        public int m24641n0() {
            return C1158w.m22640D(this.f3516b);
        }

        /* renamed from: n1 */
        public void mo5316n1(int i) {
        }

        /* renamed from: o */
        public void m24640o(View view) {
            m24637p(view, -1);
        }

        /* renamed from: o0 */
        public int m24639o0(View view) {
            return ((C0691p) view.getLayoutParams()).m24565n();
        }

        /* renamed from: o1 */
        void m24638o1(AbstractC0703z abstractC0703z) {
            if (this.f3521g == abstractC0703z) {
                this.f3521g = null;
            }
        }

        /* renamed from: p */
        public void m24637p(View view, int i) {
            m24634q(view, i, false);
        }

        /* renamed from: p1 */
        public boolean m24635p1(int i, Bundle bundle) {
            RecyclerView recyclerView = this.f3516b;
            return mo23843q1(recyclerView.f3483k, recyclerView.f3502t0, i, bundle);
        }

        /* renamed from: q0 */
        public int m24633q0(View view) {
            return ((C0691p) view.getLayoutParams()).f3579b.right;
        }

        /* renamed from: q1 */
        public boolean mo23843q1(C0698v c0698v, C0669a0 c0669a0, int i, Bundle bundle) {
            int m24652h0;
            int m24621v0;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                m24652h0 = recyclerView.canScrollVertically(1) ? (m24652h0() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.f3516b.canScrollHorizontally(1)) {
                    m24621v0 = (m24621v0() - getPaddingLeft()) - getPaddingRight();
                    i2 = m24652h0;
                    i3 = m24621v0;
                }
                i2 = m24652h0;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                m24652h0 = recyclerView.canScrollVertically(-1) ? -((m24652h0() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.f3516b.canScrollHorizontally(-1)) {
                    m24621v0 = -((m24621v0() - getPaddingLeft()) - getPaddingRight());
                    i2 = m24652h0;
                    i3 = m24621v0;
                }
                i2 = m24652h0;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f3516b.m24729t1(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* renamed from: r */
        public void mo24427r(String str) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                recyclerView.m24743p(str);
            }
        }

        /* renamed from: r0 */
        public int mo24632r0(C0698v c0698v, C0669a0 c0669a0) {
            return -1;
        }

        /* renamed from: r1 */
        public boolean m24631r1(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.f3516b;
            return m24628s1(recyclerView.f3483k, recyclerView.f3502t0, view, i, bundle);
        }

        /* renamed from: s */
        public void m24630s(View view, int i) {
            m24627t(view, i, (C0691p) view.getLayoutParams());
        }

        /* renamed from: s0 */
        public int m24629s0(C0698v c0698v, C0669a0 c0669a0) {
            return 0;
        }

        /* renamed from: s1 */
        public boolean m24628s1(C0698v c0698v, C0669a0 c0669a0, View view, int i, Bundle bundle) {
            return false;
        }

        /* renamed from: t */
        public void m24627t(View view, int i, C0691p c0691p) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0.isRemoved()) {
                this.f3516b.f3491o.m24072b(m24760j0);
            } else {
                this.f3516b.f3491o.m24058p(m24760j0);
            }
            this.f3515a.m24328c(view, i, c0691p, m24760j0.isRemoved());
        }

        /* renamed from: t0 */
        public int m24626t0(View view) {
            return ((C0691p) view.getLayoutParams()).f3579b.top;
        }

        /* renamed from: t1 */
        public void m24625t1() {
            for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
                this.f3515a.m24314q(m24672U);
            }
        }

        /* renamed from: u */
        public void m24624u(View view, Rect rect) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m24748n0(view));
            }
        }

        /* renamed from: u0 */
        public void m24623u0(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((C0691p) view.getLayoutParams()).f3579b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f3516b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f3516b.f3501t;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* renamed from: u1 */
        public void m24622u1(C0698v c0698v) {
            for (int m24672U = m24672U() - 1; m24672U >= 0; m24672U--) {
                if (!RecyclerView.m24760j0(m24673T(m24672U)).shouldIgnore()) {
                    m24616x1(m24672U, c0698v);
                }
            }
        }

        /* renamed from: v */
        public boolean mo5423v() {
            return false;
        }

        /* renamed from: v0 */
        public int m24621v0() {
            return this.f3531q;
        }

        /* renamed from: v1 */
        void m24620v1(C0698v c0698v) {
            int m24530j = c0698v.m24530j();
            for (int i = m24530j - 1; i >= 0; i--) {
                View m24526n = c0698v.m24526n(i);
                AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(m24526n);
                if (!m24760j0.shouldIgnore()) {
                    m24760j0.setIsRecyclable(false);
                    if (m24760j0.isTmpDetached()) {
                        this.f3516b.removeDetachedView(m24526n, false);
                    }
                    AbstractC0685m abstractC0685m = this.f3516b.f3473b0;
                    if (abstractC0685m != null) {
                        abstractC0685m.mo24280j(m24760j0);
                    }
                    m24760j0.setIsRecyclable(true);
                    c0698v.m24515y(m24526n);
                }
            }
            c0698v.m24535e();
            if (m24530j > 0) {
                this.f3516b.invalidate();
            }
        }

        /* renamed from: w */
        public boolean mo5400w() {
            return false;
        }

        /* renamed from: w0 */
        public int m24619w0() {
            return this.f3529o;
        }

        /* renamed from: w1 */
        public void m24618w1(View view, C0698v c0698v) {
            m24612z1(view);
            c0698v.m24551B(view);
        }

        /* renamed from: x */
        public boolean mo11580x(C0691p c0691p) {
            return c0691p != null;
        }

        /* renamed from: x0 */
        public boolean m24617x0() {
            int m24672U = m24672U();
            for (int i = 0; i < m24672U; i++) {
                ViewGroup.LayoutParams layoutParams = m24673T(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: x1 */
        public void m24616x1(int i, C0698v c0698v) {
            View m24673T = m24673T(i);
            m24708A1(i);
            c0698v.m24551B(m24673T);
        }

        /* renamed from: y0 */
        public boolean m24614y0() {
            return this.f3523i;
        }

        /* renamed from: y1 */
        public boolean m24613y1(Runnable runnable) {
            RecyclerView recyclerView = this.f3516b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* renamed from: z */
        public void mo5315z(int i, int i2, C0669a0 c0669a0, AbstractC0667c abstractC0667c) {
        }

        /* renamed from: z0 */
        public boolean mo24418z0() {
            return this.f3524j;
        }

        /* renamed from: z1 */
        public void m24612z1(View view) {
            this.f3515a.m24315p(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* loaded from: classes.dex */
    public class RunnableC0668a implements Runnable {
        RunnableC0668a() {
            RecyclerView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f3448G || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f3440B) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f3454J) {
                recyclerView2.f3452I = true;
            } else {
                recyclerView2.m24725v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    /* loaded from: classes.dex */
    public static class C0669a0 {

        /* renamed from: b */
        private SparseArray<Object> f3537b;

        /* renamed from: m */
        int f3548m;

        /* renamed from: n */
        long f3549n;

        /* renamed from: o */
        int f3550o;

        /* renamed from: p */
        int f3551p;

        /* renamed from: q */
        int f3552q;

        /* renamed from: a */
        int f3536a = -1;

        /* renamed from: c */
        int f3538c = 0;

        /* renamed from: d */
        int f3539d = 0;

        /* renamed from: e */
        int f3540e = 1;

        /* renamed from: f */
        int f3541f = 0;

        /* renamed from: g */
        boolean f3542g = false;

        /* renamed from: h */
        boolean f3543h = false;

        /* renamed from: i */
        boolean f3544i = false;

        /* renamed from: j */
        boolean f3545j = false;

        /* renamed from: k */
        boolean f3546k = false;

        /* renamed from: l */
        boolean f3547l = false;

        /* renamed from: a */
        void m24611a(int i) {
            if ((this.f3540e & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f3540e));
        }

        /* renamed from: b */
        public int m24610b() {
            return this.f3543h ? this.f3538c - this.f3539d : this.f3541f;
        }

        /* renamed from: c */
        public int m24609c() {
            return this.f3536a;
        }

        /* renamed from: d */
        public boolean m24608d() {
            return this.f3536a != -1;
        }

        /* renamed from: e */
        public boolean m24607e() {
            return this.f3543h;
        }

        /* renamed from: f */
        public void m24606f(AbstractC0679h abstractC0679h) {
            this.f3540e = 1;
            this.f3541f = abstractC0679h.getItemCount();
            this.f3543h = false;
            this.f3544i = false;
            this.f3545j = false;
        }

        /* renamed from: g */
        public boolean m24605g() {
            return this.f3547l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f3536a + ", mData=" + this.f3537b + ", mItemCount=" + this.f3541f + ", mIsMeasuring=" + this.f3545j + ", mPreviousLayoutItemCount=" + this.f3538c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3539d + ", mStructureChanged=" + this.f3542g + ", mInPreLayout=" + this.f3543h + ", mRunSimpleAnimations=" + this.f3546k + ", mRunPredictiveAnimations=" + this.f3547l + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* loaded from: classes.dex */
    public class RunnableC0670b implements Runnable {
        RunnableC0670b() {
            RecyclerView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0685m abstractC0685m = RecyclerView.this.f3473b0;
            if (abstractC0685m != null) {
                abstractC0685m.mo24277v();
            }
            RecyclerView.this.f3514z0 = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0671b0 {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* loaded from: classes.dex */
    class animationInterpolatorC0672c implements Interpolator {
        animationInterpolatorC0672c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c0 */
    /* loaded from: classes.dex */
    public class RunnableC0673c0 implements Runnable {

        /* renamed from: a */
        private int f3554a;

        /* renamed from: b */
        private int f3555b;

        /* renamed from: c */
        OverScroller f3556c;

        /* renamed from: d */
        Interpolator f3557d;

        /* renamed from: e */
        private boolean f3558e = false;

        /* renamed from: f */
        private boolean f3559f = false;

        RunnableC0673c0() {
            RecyclerView.this = r3;
            Interpolator interpolator = RecyclerView.f3437i;
            this.f3557d = interpolator;
            this.f3556c = new OverScroller(r3.getContext(), interpolator);
        }

        /* renamed from: a */
        private int m24604a(int i, int i2) {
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
        private void m24602c() {
            RecyclerView.this.removeCallbacks(this);
            C1158w.m22590f0(RecyclerView.this, this);
        }

        /* renamed from: b */
        public void m24603b(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f3555b = 0;
            this.f3554a = 0;
            Interpolator interpolator = this.f3557d;
            Interpolator interpolator2 = RecyclerView.f3437i;
            if (interpolator != interpolator2) {
                this.f3557d = interpolator2;
                this.f3556c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f3556c.fling(0, 0, i, i2, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
            m24601d();
        }

        /* renamed from: d */
        void m24601d() {
            if (this.f3558e) {
                this.f3559f = true;
            } else {
                m24602c();
            }
        }

        /* renamed from: e */
        public void m24600e(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = m24604a(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.f3437i;
            }
            if (this.f3557d != interpolator) {
                this.f3557d = interpolator;
                this.f3556c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f3555b = 0;
            this.f3554a = 0;
            RecyclerView.this.setScrollState(2);
            this.f3556c.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f3556c.computeScrollOffset();
            }
            m24601d();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3505v == null) {
                stop();
                return;
            }
            this.f3559f = false;
            this.f3558e = true;
            recyclerView.m24725v();
            OverScroller overScroller = this.f3556c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f3554a;
                int i4 = currY - this.f3555b;
                this.f3554a = currX;
                this.f3555b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f3449G0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m24826G(i3, i4, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f3449G0;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m24728u(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f3503u != null) {
                    int[] iArr3 = recyclerView3.f3449G0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m24753l1(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f3449G0;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i3 -= i2;
                    i4 -= i;
                    AbstractC0703z abstractC0703z = recyclerView4.f3505v.f3521g;
                    if (abstractC0703z != null && !abstractC0703z.m24500g() && abstractC0703z.m24499h()) {
                        int m24610b = RecyclerView.this.f3502t0.m24610b();
                        if (m24610b == 0) {
                            abstractC0703z.m24493r();
                        } else {
                            if (abstractC0703z.m24501f() >= m24610b) {
                                abstractC0703z.m24495p(m24610b - 1);
                            }
                            abstractC0703z.m24497j(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.f3511y.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f3449G0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m24824H(i2, i, i3, i4, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f3449G0;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.m24820J(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                AbstractC0703z abstractC0703z2 = RecyclerView.this.f3505v.f3521g;
                if ((abstractC0703z2 != null && abstractC0703z2.m24500g()) || !z) {
                    m24601d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC0747g runnableC0747g = recyclerView7.f3498r0;
                    if (runnableC0747g != null) {
                        runnableC0747g.m24229f(recyclerView7, i2, i);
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
                        RecyclerView.this.m24787a(i7, currVelocity);
                    }
                    if (RecyclerView.f3433e) {
                        RecyclerView.this.f3500s0.m24222b();
                    }
                }
            }
            AbstractC0703z abstractC0703z3 = RecyclerView.this.f3505v.f3521g;
            if (abstractC0703z3 != null && abstractC0703z3.m24500g()) {
                abstractC0703z3.m24497j(0, 0);
            }
            this.f3558e = false;
            if (this.f3559f) {
                m24602c();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.m24714y1(1);
        }

        public void stop() {
            RecyclerView.this.removeCallbacks(this);
            this.f3556c.abortAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* loaded from: classes.dex */
    public class C0674d implements C0785v.AbstractC0787b {
        C0674d() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0785v.AbstractC0787b
        /* renamed from: a */
        public void mo24053a(AbstractC0675d0 abstractC0675d0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3505v.m24618w1(abstractC0675d0.itemView, recyclerView.f3483k);
        }

        @Override // androidx.recyclerview.widget.C0785v.AbstractC0787b
        /* renamed from: b */
        public void mo24052b(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2) {
            RecyclerView.this.m24752m(abstractC0675d0, c0688c, c0688c2);
        }

        @Override // androidx.recyclerview.widget.C0785v.AbstractC0787b
        /* renamed from: c */
        public void mo24051c(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2) {
            RecyclerView.this.f3483k.m24543J(abstractC0675d0);
            RecyclerView.this.m24746o(abstractC0675d0, c0688c, c0688c2);
        }

        @Override // androidx.recyclerview.widget.C0785v.AbstractC0787b
        /* renamed from: d */
        public void mo24050d(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2) {
            abstractC0675d0.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z = recyclerView.f3464P;
            AbstractC0685m abstractC0685m = recyclerView.f3473b0;
            if (z) {
                if (!abstractC0685m.mo24101b(abstractC0675d0, abstractC0675d0, c0688c, c0688c2)) {
                    return;
                }
            } else if (!abstractC0685m.mo24099d(abstractC0675d0, c0688c, c0688c2)) {
                return;
            }
            RecyclerView.this.m24806Q0();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d0 */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0675d0 {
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
        static final int f3562xba570acf = -1;
        public final View itemView;
        AbstractC0679h<? extends AbstractC0675d0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC0675d0 mShadowedHolder = null;
        AbstractC0675d0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C0698v mScrapContainer = null;
        boolean mInChangeScrap = false;

        /* renamed from: mWasImportantForAccessibilityBeforeHidden */
        private int f3563x6e507114 = 0;
        int mPendingAccessibilityState = -1;

        public AbstractC0675d0(View view) {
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
        boolean m24599x4121b6b8() {
            return (this.mFlags & 16) == 0 && C1158w.m22616P(this.itemView);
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
            return recyclerView.m24775e0(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final AbstractC0679h<? extends AbstractC0675d0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            AbstractC0679h adapter;
            int m24775e0;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (m24775e0 = this.mOwnerRecyclerView.m24775e0(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, m24775e0);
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
            return (this.mFlags & 16) == 0 && !C1158w.m22616P(this.itemView);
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
                ((C0691p) this.itemView.getLayoutParams()).f3580c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i == -1) {
                i = C1158w.m22551z(this.itemView);
            }
            this.f3563x6e507114 = i;
            recyclerView.m24744o1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.m24744o1(this, this.f3563x6e507114);
            this.f3563x6e507114 = 0;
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
            this.f3563x6e507114 = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.m24734s(this);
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

        void setScrapContainer(C0698v c0698v, boolean z) {
            this.mScrapContainer = c0698v;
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
            this.mScrapContainer.m24543J(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* loaded from: classes.dex */
    public class C0676e implements C0719c.AbstractC0721b {
        C0676e() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: a */
        public View mo24302a(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: b */
        public void mo24301b(View view) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0 != null) {
                m24760j0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: c */
        public int mo24300c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: d */
        public void mo24299d() {
            int mo24300c = mo24300c();
            for (int i = 0; i < mo24300c; i++) {
                View mo24302a = mo24302a(i);
                RecyclerView.this.m24840A(mo24302a);
                mo24302a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: e */
        public int mo24298e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: f */
        public AbstractC0675d0 mo24297f(View view) {
            return RecyclerView.m24760j0(view);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: g */
        public void mo24296g(int i) {
            AbstractC0675d0 m24760j0;
            View mo24302a = mo24302a(i);
            if (mo24302a != null && (m24760j0 = RecyclerView.m24760j0(mo24302a)) != null) {
                if (m24760j0.isTmpDetached() && !m24760j0.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + m24760j0 + RecyclerView.this.m24807Q());
                }
                m24760j0.addFlags(LogType.UNEXP);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: h */
        public void mo24295h(View view) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0 != null) {
                m24760j0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: i */
        public void mo24294i(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.m24713z(view);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: j */
        public void mo24293j(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.m24840A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }

        @Override // androidx.recyclerview.widget.C0719c.AbstractC0721b
        /* renamed from: k */
        public void mo24292k(View view, int i, ViewGroup.LayoutParams layoutParams) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0 != null) {
                if (!m24760j0.isTmpDetached() && !m24760j0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + m24760j0 + RecyclerView.this.m24807Q());
                }
                m24760j0.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* loaded from: classes.dex */
    public class C0677f implements C0715a.AbstractC0716a {
        C0677f() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: a */
        public void mo24340a(int i, int i2) {
            RecyclerView.this.m24825G0(i, i2);
            RecyclerView.this.f3508w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: b */
        public void mo24339b(C0715a.C0717b c0717b) {
            m24598i(c0717b);
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: c */
        public void mo24338c(int i, int i2, Object obj) {
            RecyclerView.this.m24835B1(i, i2, obj);
            RecyclerView.this.f3510x0 = true;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: d */
        public void mo24337d(C0715a.C0717b c0717b) {
            m24598i(c0717b);
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: e */
        public AbstractC0675d0 mo24336e(int i) {
            AbstractC0675d0 m24781c0 = RecyclerView.this.m24781c0(i, true);
            if (m24781c0 != null && !RecyclerView.this.f3489n.m24317n(m24781c0.itemView)) {
                return m24781c0;
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: f */
        public void mo24335f(int i, int i2) {
            RecyclerView.this.m24823H0(i, i2, false);
            RecyclerView.this.f3508w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: g */
        public void mo24334g(int i, int i2) {
            RecyclerView.this.m24827F0(i, i2);
            RecyclerView.this.f3508w0 = true;
        }

        @Override // androidx.recyclerview.widget.C0715a.AbstractC0716a
        /* renamed from: h */
        public void mo24333h(int i, int i2) {
            RecyclerView.this.m24823H0(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3508w0 = true;
            recyclerView.f3502t0.f3539d += i2;
        }

        /* renamed from: i */
        void m24598i(C0715a.C0717b c0717b) {
            int i = c0717b.f3678a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f3505v.mo11611a1(recyclerView, c0717b.f3679b, c0717b.f3681d);
            } else if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f3505v.mo11606d1(recyclerView2, c0717b.f3679b, c0717b.f3681d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f3505v.mo11602f1(recyclerView3, c0717b.f3679b, c0717b.f3681d, c0717b.f3680c);
            } else if (i != 8) {
            } else {
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f3505v.mo11608c1(recyclerView4, c0717b.f3679b, c0717b.f3681d, 1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0678g {

        /* renamed from: a */
        static final /* synthetic */ int[] f3566a;

        static {
            int[] iArr = new int[AbstractC0679h.EnumC0680a.values().length];
            f3566a = iArr;
            try {
                iArr[AbstractC0679h.EnumC0680a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3566a[AbstractC0679h.EnumC0680a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0679h<VH extends AbstractC0675d0> {
        private final C0681i mObservable = new C0681i();
        private boolean mHasStableIds = false;
        private EnumC0680a mStateRestorationPolicy = EnumC0680a.ALLOW;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        /* loaded from: classes.dex */
        public enum EnumC0680a {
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
                C1050d.m22982a("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            if (z) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof C0691p) {
                    ((C0691p) layoutParams).f3580c = true;
                }
                C1050d.m22981b();
            }
        }

        boolean canRestoreState() {
            int i = C0678g.f3566a[this.mStateRestorationPolicy.ordinal()];
            if (i != 1) {
                return i != 2 || getItemCount() > 0;
            }
            return false;
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                C1050d.m22982a("RV CreateView");
                VH mo27673onCreateViewHolder = mo27673onCreateViewHolder(viewGroup, i);
                if (mo27673onCreateViewHolder.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                mo27673onCreateViewHolder.mItemViewType = i;
                return mo27673onCreateViewHolder;
            } finally {
                C1050d.m22981b();
            }
        }

        public int findRelativeAdapterPositionIn(AbstractC0679h<? extends AbstractC0675d0> abstractC0679h, AbstractC0675d0 abstractC0675d0, int i) {
            if (abstractC0679h == this) {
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

        public final EnumC0680a getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.m24597a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m24596b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m24594d(i, 1);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.m24593e(i, 1, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m24592f(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.m24595c(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m24594d(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.m24593e(i, i2, obj);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m24592f(i, i2);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m24591g(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m24591g(i, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        /* renamed from: onCreateViewHolder */
        public abstract VH mo27673onCreateViewHolder(ViewGroup viewGroup, int i);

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

        public void registerAdapterDataObserver(AbstractC0682j abstractC0682j) {
            this.mObservable.registerObserver(abstractC0682j);
        }

        public void setHasStableIds(boolean z) {
            if (!hasObservers()) {
                this.mHasStableIds = z;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void setStateRestorationPolicy(EnumC0680a enumC0680a) {
            this.mStateRestorationPolicy = enumC0680a;
            this.mObservable.m24590h();
        }

        public void unregisterAdapterDataObserver(AbstractC0682j abstractC0682j) {
            this.mObservable.unregisterObserver(abstractC0682j);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* loaded from: classes.dex */
    public static class C0681i extends Observable<AbstractC0682j> {
        C0681i() {
        }

        /* renamed from: a */
        public boolean m24597a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m24596b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo23824a();
            }
        }

        /* renamed from: c */
        public void m24595c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo23847e(i, i2, 1);
            }
        }

        /* renamed from: d */
        public void m24594d(int i, int i2) {
            m24593e(i, i2, null);
        }

        /* renamed from: e */
        public void m24593e(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo23849c(i, i2, obj);
            }
        }

        /* renamed from: f */
        public void m24592f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo23848d(i, i2);
            }
        }

        /* renamed from: g */
        public void m24591g(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo23846f(i, i2);
            }
        }

        /* renamed from: h */
        public void m24590h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0682j) ((Observable) this).mObservers.get(size)).mo24512g();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0682j {
        /* renamed from: a */
        public void mo23824a() {
        }

        /* renamed from: b */
        public void mo23850b(int i, int i2) {
        }

        /* renamed from: c */
        public void mo23849c(int i, int i2, Object obj) {
            mo23850b(i, i2);
        }

        /* renamed from: d */
        public void mo23848d(int i, int i2) {
        }

        /* renamed from: e */
        public void mo23847e(int i, int i2, int i3) {
        }

        /* renamed from: f */
        public void mo23846f(int i, int i2) {
        }

        /* renamed from: g */
        public void mo24512g() {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* loaded from: classes.dex */
    public interface AbstractC0683k {
        /* renamed from: a */
        int mo24190a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* loaded from: classes.dex */
    public static class C0684l {
        /* renamed from: a */
        protected EdgeEffect m24589a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0685m {

        /* renamed from: a */
        private AbstractC0687b f3567a = null;

        /* renamed from: b */
        private ArrayList<AbstractC0686a> f3568b = new ArrayList<>();

        /* renamed from: c */
        private long f3569c = 120;

        /* renamed from: d */
        private long f3570d = 120;

        /* renamed from: e */
        private long f3571e = 250;

        /* renamed from: f */
        private long f3572f = 250;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$a */
        /* loaded from: classes.dex */
        public interface AbstractC0686a {
            /* renamed from: a */
            void m24575a();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$b */
        /* loaded from: classes.dex */
        public interface AbstractC0687b {
            /* renamed from: a */
            void mo24572a(AbstractC0675d0 abstractC0675d0);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$c */
        /* loaded from: classes.dex */
        public static class C0688c {

            /* renamed from: a */
            public int f3573a;

            /* renamed from: b */
            public int f3574b;

            /* renamed from: c */
            public int f3575c;

            /* renamed from: d */
            public int f3576d;

            /* renamed from: a */
            public C0688c m24574a(AbstractC0675d0 abstractC0675d0) {
                return m24573b(abstractC0675d0, 0);
            }

            /* renamed from: b */
            public C0688c m24573b(AbstractC0675d0 abstractC0675d0, int i) {
                View view = abstractC0675d0.itemView;
                this.f3573a = view.getLeft();
                this.f3574b = view.getTop();
                this.f3575c = view.getRight();
                this.f3576d = view.getBottom();
                return this;
            }
        }

        /* renamed from: e */
        static int m24588e(AbstractC0675d0 abstractC0675d0) {
            int i = abstractC0675d0.mFlags & 14;
            if (abstractC0675d0.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = abstractC0675d0.getOldPosition();
            int absoluteAdapterPosition = abstractC0675d0.getAbsoluteAdapterPosition();
            return (oldPosition == -1 || absoluteAdapterPosition == -1 || oldPosition == absoluteAdapterPosition) ? i : i | IjkMediaMeta.FF_PROFILE_H264_INTRA;
        }

        /* renamed from: a */
        public abstract boolean mo24102a(AbstractC0675d0 abstractC0675d0, C0688c c0688c, C0688c c0688c2);

        /* renamed from: b */
        public abstract boolean mo24101b(AbstractC0675d0 abstractC0675d0, AbstractC0675d0 abstractC0675d02, C0688c c0688c, C0688c c0688c2);

        /* renamed from: c */
        public abstract boolean mo24100c(AbstractC0675d0 abstractC0675d0, C0688c c0688c, C0688c c0688c2);

        /* renamed from: d */
        public abstract boolean mo24099d(AbstractC0675d0 abstractC0675d0, C0688c c0688c, C0688c c0688c2);

        /* renamed from: f */
        public abstract boolean mo24098f(AbstractC0675d0 abstractC0675d0);

        /* renamed from: g */
        public boolean mo24281g(AbstractC0675d0 abstractC0675d0, List<Object> list) {
            return mo24098f(abstractC0675d0);
        }

        /* renamed from: h */
        public final void m24587h(AbstractC0675d0 abstractC0675d0) {
            m24579s(abstractC0675d0);
            AbstractC0687b abstractC0687b = this.f3567a;
            if (abstractC0687b != null) {
                abstractC0687b.mo24572a(abstractC0675d0);
            }
        }

        /* renamed from: i */
        public final void m24586i() {
            int size = this.f3568b.size();
            for (int i = 0; i < size; i++) {
                this.f3568b.get(i).m24575a();
            }
            this.f3568b.clear();
        }

        /* renamed from: j */
        public abstract void mo24280j(AbstractC0675d0 abstractC0675d0);

        /* renamed from: k */
        public abstract void mo24279k();

        /* renamed from: l */
        public long m24585l() {
            return this.f3569c;
        }

        /* renamed from: m */
        public long m24584m() {
            return this.f3572f;
        }

        /* renamed from: n */
        public long m24583n() {
            return this.f3571e;
        }

        /* renamed from: o */
        public long m24582o() {
            return this.f3570d;
        }

        /* renamed from: p */
        public abstract boolean mo24278p();

        /* renamed from: q */
        public final boolean m24581q(AbstractC0686a abstractC0686a) {
            boolean mo24278p = mo24278p();
            if (abstractC0686a != null) {
                if (!mo24278p) {
                    abstractC0686a.m24575a();
                } else {
                    this.f3568b.add(abstractC0686a);
                }
            }
            return mo24278p;
        }

        /* renamed from: r */
        public C0688c m24580r() {
            return new C0688c();
        }

        /* renamed from: s */
        public void m24579s(AbstractC0675d0 abstractC0675d0) {
        }

        /* renamed from: t */
        public C0688c m24578t(C0669a0 c0669a0, AbstractC0675d0 abstractC0675d0) {
            return m24580r().m24574a(abstractC0675d0);
        }

        /* renamed from: u */
        public C0688c m24577u(C0669a0 c0669a0, AbstractC0675d0 abstractC0675d0, int i, List<Object> list) {
            return m24580r().m24574a(abstractC0675d0);
        }

        /* renamed from: v */
        public abstract void mo24277v();

        /* renamed from: w */
        void m24576w(AbstractC0687b abstractC0687b) {
            this.f3567a = abstractC0687b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* loaded from: classes.dex */
    public class C0689n implements AbstractC0685m.AbstractC0687b {
        C0689n() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0685m.AbstractC0687b
        /* renamed from: a */
        public void mo24572a(AbstractC0675d0 abstractC0675d0) {
            abstractC0675d0.setIsRecyclable(true);
            if (abstractC0675d0.mShadowedHolder != null && abstractC0675d0.mShadowingHolder == null) {
                abstractC0675d0.mShadowedHolder = null;
            }
            abstractC0675d0.mShadowingHolder = null;
            if (abstractC0675d0.shouldBeKeptAsChild() || RecyclerView.this.m24788Z0(abstractC0675d0.itemView) || !abstractC0675d0.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC0675d0.itemView, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0690o {
        @Deprecated
        /* renamed from: c */
        public void m24571c(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: d */
        public void mo8193d(Rect rect, View view, RecyclerView recyclerView, C0669a0 c0669a0) {
            m24571c(rect, ((C0691p) view.getLayoutParams()).m24565n(), recyclerView);
        }

        @Deprecated
        /* renamed from: e */
        public void m24570e(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: f */
        public void mo10697f(Canvas canvas, RecyclerView recyclerView, C0669a0 c0669a0) {
            m24570e(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: g */
        public void m24569g(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: h */
        public void mo8192h(Canvas canvas, RecyclerView recyclerView, C0669a0 c0669a0) {
            m24569g(canvas, recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* loaded from: classes.dex */
    public static class C0691p extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC0675d0 f3578a;

        /* renamed from: b */
        final Rect f3579b = new Rect();

        /* renamed from: c */
        boolean f3580c = true;

        /* renamed from: d */
        boolean f3581d = false;

        public C0691p(int i, int i2) {
            super(i, i2);
        }

        public C0691p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0691p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0691p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C0691p(C0691p c0691p) {
            super((ViewGroup.LayoutParams) c0691p);
        }

        /* renamed from: C */
        public boolean m24568C() {
            return this.f3578a.isUpdated();
        }

        /* renamed from: D */
        public boolean m24567D() {
            return this.f3578a.isRemoved();
        }

        /* renamed from: E */
        public boolean m24566E() {
            return this.f3578a.isInvalid();
        }

        /* renamed from: n */
        public int m24565n() {
            return this.f3578a.getLayoutPosition();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* loaded from: classes.dex */
    public interface AbstractC0692q {
        /* renamed from: a */
        void mo5314a(View view);

        /* renamed from: b */
        void mo5313b(View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0693r {
        /* renamed from: a */
        public abstract boolean mo24094a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* loaded from: classes.dex */
    public interface AbstractC0694s {
        boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: onRequestDisallowInterceptTouchEvent */
        void mo13815x839c8bb2(boolean z);

        void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0695t {
        /* renamed from: a */
        public void mo8930a(RecyclerView recyclerView, int i) {
        }

        /* renamed from: b */
        public void mo6970b(RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* loaded from: classes.dex */
    public static class C0696u {

        /* renamed from: a */
        SparseArray<C0697a> f3582a = new SparseArray<>();

        /* renamed from: b */
        private int f3583b = 0;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$u$a */
        /* loaded from: classes.dex */
        public static class C0697a {

            /* renamed from: a */
            final ArrayList<AbstractC0675d0> f3584a = new ArrayList<>();

            /* renamed from: b */
            int f3585b = 5;

            /* renamed from: c */
            long f3586c = 0;

            /* renamed from: d */
            long f3587d = 0;

            C0697a() {
            }
        }

        /* renamed from: g */
        private C0697a m24558g(int i) {
            C0697a c0697a = this.f3582a.get(i);
            if (c0697a == null) {
                C0697a c0697a2 = new C0697a();
                this.f3582a.put(i, c0697a2);
                return c0697a2;
            }
            return c0697a;
        }

        /* renamed from: a */
        void m24564a() {
            this.f3583b++;
        }

        /* renamed from: b */
        public void m24563b() {
            for (int i = 0; i < this.f3582a.size(); i++) {
                this.f3582a.valueAt(i).f3584a.clear();
            }
        }

        /* renamed from: c */
        void m24562c() {
            this.f3583b--;
        }

        /* renamed from: d */
        void m24561d(int i, long j) {
            C0697a m24558g = m24558g(i);
            m24558g.f3587d = m24555j(m24558g.f3587d, j);
        }

        /* renamed from: e */
        void m24560e(int i, long j) {
            C0697a m24558g = m24558g(i);
            m24558g.f3586c = m24555j(m24558g.f3586c, j);
        }

        /* renamed from: f */
        public AbstractC0675d0 m24559f(int i) {
            C0697a c0697a = this.f3582a.get(i);
            if (c0697a == null || c0697a.f3584a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0675d0> arrayList = c0697a.f3584a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: h */
        void m24557h(AbstractC0679h abstractC0679h, AbstractC0679h abstractC0679h2, boolean z) {
            if (abstractC0679h != null) {
                m24562c();
            }
            if (!z && this.f3583b == 0) {
                m24563b();
            }
            if (abstractC0679h2 != null) {
                m24564a();
            }
        }

        /* renamed from: i */
        public void m24556i(AbstractC0675d0 abstractC0675d0) {
            int itemViewType = abstractC0675d0.getItemViewType();
            ArrayList<AbstractC0675d0> arrayList = m24558g(itemViewType).f3584a;
            if (this.f3582a.get(itemViewType).f3585b <= arrayList.size()) {
                return;
            }
            abstractC0675d0.resetInternal();
            arrayList.add(abstractC0675d0);
        }

        /* renamed from: j */
        long m24555j(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: k */
        boolean m24554k(int i, long j, long j2) {
            long j3 = m24558g(i).f3587d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: l */
        boolean m24553l(int i, long j, long j2) {
            long j3 = m24558g(i).f3586c;
            return j3 == 0 || j + j3 < j2;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$v */
    /* loaded from: classes.dex */
    public final class C0698v {

        /* renamed from: a */
        final ArrayList<AbstractC0675d0> f3588a;

        /* renamed from: d */
        private final List<AbstractC0675d0> f3591d;

        /* renamed from: g */
        C0696u f3594g;

        /* renamed from: h */
        private AbstractC0671b0 f3595h;

        /* renamed from: b */
        ArrayList<AbstractC0675d0> f3589b = null;

        /* renamed from: c */
        final ArrayList<AbstractC0675d0> f3590c = new ArrayList<>();

        /* renamed from: e */
        private int f3592e = 2;

        /* renamed from: f */
        int f3593f = 2;

        public C0698v() {
            RecyclerView.this = r2;
            ArrayList<AbstractC0675d0> arrayList = new ArrayList<>();
            this.f3588a = arrayList;
            this.f3591d = Collections.unmodifiableList(arrayList);
        }

        /* renamed from: H */
        private boolean m24545H(AbstractC0675d0 abstractC0675d0, int i, int i2, long j) {
            abstractC0675d0.mBindingAdapter = null;
            abstractC0675d0.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = abstractC0675d0.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j == Long.MAX_VALUE || this.f3594g.m24554k(itemViewType, nanoTime, j)) {
                RecyclerView.this.f3503u.bindViewHolder(abstractC0675d0, i);
                this.f3594g.m24561d(abstractC0675d0.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
                m24538b(abstractC0675d0);
                if (!RecyclerView.this.f3502t0.m24607e()) {
                    return true;
                }
                abstractC0675d0.mPreLayoutPosition = i2;
                return true;
            }
            return false;
        }

        /* renamed from: b */
        private void m24538b(AbstractC0675d0 abstractC0675d0) {
            if (RecyclerView.this.m24721w0()) {
                View view = abstractC0675d0.itemView;
                if (C1158w.m22551z(view) == 0) {
                    C1158w.m22552y0(view, 1);
                }
                C0776q c0776q = RecyclerView.this.f3439A0;
                if (c0776q == null) {
                    return;
                }
                C1091a m24127n = c0776q.m24127n();
                if (m24127n instanceof C0776q.C0777a) {
                    ((C0776q.C0777a) m24127n).m24124o(view);
                }
                C1158w.m22574n0(view, m24127n);
            }
        }

        /* renamed from: q */
        private void m24523q(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m24523q((ViewGroup) childAt, true);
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
        private void m24522r(AbstractC0675d0 abstractC0675d0) {
            View view = abstractC0675d0.itemView;
            if (view instanceof ViewGroup) {
                m24523q((ViewGroup) view, false);
            }
        }

        /* renamed from: A */
        void m24552A(int i) {
            m24539a(this.f3590c.get(i), true);
            this.f3590c.remove(i);
        }

        /* renamed from: B */
        public void m24551B(View view) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (m24760j0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (m24760j0.isScrap()) {
                m24760j0.unScrap();
            } else if (m24760j0.wasReturnedFromScrap()) {
                m24760j0.clearReturnedFromScrapFlag();
            }
            m24550C(m24760j0);
            if (RecyclerView.this.f3473b0 == null || m24760j0.isRecyclable()) {
                return;
            }
            RecyclerView.this.f3473b0.mo24280j(m24760j0);
        }

        /* renamed from: C */
        void m24550C(AbstractC0675d0 abstractC0675d0) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (abstractC0675d0.isScrap() || abstractC0675d0.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC0675d0.isScrap());
                sb.append(" isAttached:");
                if (abstractC0675d0.itemView.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.m24807Q());
                throw new IllegalArgumentException(sb.toString());
            } else if (abstractC0675d0.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC0675d0 + RecyclerView.this.m24807Q());
            } else if (abstractC0675d0.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m24807Q());
            } else {
                boolean m24599x4121b6b8 = abstractC0675d0.m24599x4121b6b8();
                AbstractC0679h abstractC0679h = RecyclerView.this.f3503u;
                if ((abstractC0679h != null && m24599x4121b6b8 && abstractC0679h.onFailedToRecycleView(abstractC0675d0)) || abstractC0675d0.isRecyclable()) {
                    if (this.f3593f <= 0 || abstractC0675d0.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = this.f3590c.size();
                        if (size >= this.f3593f && size > 0) {
                            m24552A(0);
                            size--;
                        }
                        if (RecyclerView.f3433e && size > 0 && !RecyclerView.this.f3500s0.m24220d(abstractC0675d0.mPosition)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.f3500s0.m24220d(this.f3590c.get(i).mPosition)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f3590c.add(size, abstractC0675d0);
                        z = true;
                    }
                    if (!z) {
                        m24539a(abstractC0675d0, true);
                        z2 = z;
                        RecyclerView.this.f3491o.m24057q(abstractC0675d0);
                        if (z2 || z3 || !m24599x4121b6b8) {
                            return;
                        }
                        abstractC0675d0.mBindingAdapter = null;
                        abstractC0675d0.mOwnerRecyclerView = null;
                        return;
                    }
                    z2 = z;
                }
                z3 = false;
                RecyclerView.this.f3491o.m24057q(abstractC0675d0);
                if (z2) {
                }
            }
        }

        /* renamed from: D */
        void m24549D(View view) {
            ArrayList<AbstractC0675d0> arrayList;
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            if (!m24760j0.hasAnyOfTheFlags(12) && m24760j0.isUpdated() && !RecyclerView.this.m24740q(m24760j0)) {
                if (this.f3589b == null) {
                    this.f3589b = new ArrayList<>();
                }
                m24760j0.setScrapContainer(this, true);
                arrayList = this.f3589b;
            } else if (m24760j0.isInvalid() && !m24760j0.isRemoved() && !RecyclerView.this.f3503u.hasStableIds()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m24807Q());
            } else {
                m24760j0.setScrapContainer(this, false);
                arrayList = this.f3588a;
            }
            arrayList.add(m24760j0);
        }

        /* renamed from: E */
        void m24548E(C0696u c0696u) {
            C0696u c0696u2 = this.f3594g;
            if (c0696u2 != null) {
                c0696u2.m24562c();
            }
            this.f3594g = c0696u;
            if (c0696u == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f3594g.m24564a();
        }

        /* renamed from: F */
        void m24547F(AbstractC0671b0 abstractC0671b0) {
        }

        /* renamed from: G */
        public void m24546G(int i) {
            this.f3592e = i;
            m24542K();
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
        public AbstractC0675d0 m24544I(int i, boolean z, long j) {
            AbstractC0675d0 abstractC0675d0;
            boolean z2;
            AbstractC0675d0 abstractC0675d02;
            boolean z3;
            boolean m24545H;
            ViewGroup.LayoutParams layoutParams;
            C0691p c0691p;
            ViewGroup.LayoutParams generateLayoutParams;
            RecyclerView m24793X;
            if (i < 0 || i >= RecyclerView.this.f3502t0.m24610b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.f3502t0.m24610b() + RecyclerView.this.m24807Q());
            }
            boolean z4 = true;
            if (RecyclerView.this.f3502t0.m24607e()) {
                abstractC0675d0 = m24532h(i);
                if (abstractC0675d0 != null) {
                    z2 = true;
                    if (abstractC0675d0 == null && (abstractC0675d0 = m24527m(i, z)) != null) {
                        if (m24541L(abstractC0675d0)) {
                            if (!z) {
                                abstractC0675d0.addFlags(4);
                                if (abstractC0675d0.isScrap()) {
                                    RecyclerView.this.removeDetachedView(abstractC0675d0.itemView, false);
                                    abstractC0675d0.unScrap();
                                } else if (abstractC0675d0.wasReturnedFromScrap()) {
                                    abstractC0675d0.clearReturnedFromScrapFlag();
                                }
                                m24550C(abstractC0675d0);
                            }
                            abstractC0675d0 = null;
                        } else {
                            z2 = true;
                        }
                    }
                    if (abstractC0675d0 == null) {
                        int m24354m = RecyclerView.this.f3487m.m24354m(i);
                        if (m24354m < 0 || m24354m >= RecyclerView.this.f3503u.getItemCount()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + m24354m + ").state:" + RecyclerView.this.f3502t0.m24610b() + RecyclerView.this.m24807Q());
                        }
                        int itemViewType = RecyclerView.this.f3503u.getItemViewType(m24354m);
                        if (RecyclerView.this.f3503u.hasStableIds() && (abstractC0675d0 = m24528l(RecyclerView.this.f3503u.getItemId(m24354m), itemViewType, z)) != null) {
                            abstractC0675d0.mPosition = m24354m;
                            z2 = true;
                        }
                        if (abstractC0675d0 == null && this.f3595h != null) {
                            throw null;
                        }
                        if (abstractC0675d0 == null) {
                            AbstractC0675d0 m24559f = m24531i().m24559f(itemViewType);
                            if (m24559f != null) {
                                m24559f.resetInternal();
                                if (RecyclerView.f3430b) {
                                    m24522r(m24559f);
                                }
                            }
                            abstractC0675d0 = m24559f;
                        }
                        if (abstractC0675d0 == null) {
                            long nanoTime = RecyclerView.this.getNanoTime();
                            if (j != Long.MAX_VALUE && !this.f3594g.m24553l(itemViewType, nanoTime, j)) {
                                return null;
                            }
                            RecyclerView recyclerView = RecyclerView.this;
                            AbstractC0675d0 createViewHolder = recyclerView.f3503u.createViewHolder(recyclerView, itemViewType);
                            if (RecyclerView.f3433e && (m24793X = RecyclerView.m24793X(createViewHolder.itemView)) != null) {
                                createViewHolder.mNestedRecyclerView = new WeakReference<>(m24793X);
                            }
                            this.f3594g.m24560e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                            abstractC0675d02 = createViewHolder;
                            z3 = z2;
                            if (z3 && !RecyclerView.this.f3502t0.m24607e() && abstractC0675d02.hasAnyOfTheFlags(8192)) {
                                abstractC0675d02.setFlags(0, 8192);
                                if (RecyclerView.this.f3502t0.f3546k) {
                                    RecyclerView recyclerView2 = RecyclerView.this;
                                    RecyclerView.this.m24796V0(abstractC0675d02, recyclerView2.f3473b0.m24577u(recyclerView2.f3502t0, abstractC0675d02, AbstractC0685m.m24588e(abstractC0675d02) | 4096, abstractC0675d02.getUnmodifiedPayloads()));
                                }
                            }
                            if (!RecyclerView.this.f3502t0.m24607e() && abstractC0675d02.isBound()) {
                                abstractC0675d02.mPreLayoutPosition = i;
                            } else if (abstractC0675d02.isBound() || abstractC0675d02.needsUpdate() || abstractC0675d02.isInvalid()) {
                                m24545H = m24545H(abstractC0675d02, RecyclerView.this.f3487m.m24354m(i), i, j);
                                layoutParams = abstractC0675d02.itemView.getLayoutParams();
                                if (layoutParams != null) {
                                    generateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                                    c0691p = (C0691p) layoutParams;
                                    c0691p.f3578a = abstractC0675d02;
                                    if (z3 || !m24545H) {
                                        z4 = false;
                                    }
                                    c0691p.f3581d = z4;
                                    return abstractC0675d02;
                                } else {
                                    generateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                                }
                                c0691p = (C0691p) generateLayoutParams;
                                abstractC0675d02.itemView.setLayoutParams(c0691p);
                                c0691p.f3578a = abstractC0675d02;
                                if (z3) {
                                }
                                z4 = false;
                                c0691p.f3581d = z4;
                                return abstractC0675d02;
                            }
                            m24545H = false;
                            layoutParams = abstractC0675d02.itemView.getLayoutParams();
                            if (layoutParams != null) {
                            }
                            c0691p = (C0691p) generateLayoutParams;
                            abstractC0675d02.itemView.setLayoutParams(c0691p);
                            c0691p.f3578a = abstractC0675d02;
                            if (z3) {
                            }
                            z4 = false;
                            c0691p.f3581d = z4;
                            return abstractC0675d02;
                        }
                    }
                    abstractC0675d02 = abstractC0675d0;
                    z3 = z2;
                    if (z3) {
                        abstractC0675d02.setFlags(0, 8192);
                        if (RecyclerView.this.f3502t0.f3546k) {
                        }
                    }
                    if (!RecyclerView.this.f3502t0.m24607e()) {
                    }
                    if (abstractC0675d02.isBound()) {
                    }
                    m24545H = m24545H(abstractC0675d02, RecyclerView.this.f3487m.m24354m(i), i, j);
                    layoutParams = abstractC0675d02.itemView.getLayoutParams();
                    if (layoutParams != null) {
                    }
                    c0691p = (C0691p) generateLayoutParams;
                    abstractC0675d02.itemView.setLayoutParams(c0691p);
                    c0691p.f3578a = abstractC0675d02;
                    if (z3) {
                    }
                    z4 = false;
                    c0691p.f3581d = z4;
                    return abstractC0675d02;
                }
            } else {
                abstractC0675d0 = null;
            }
            z2 = false;
            if (abstractC0675d0 == null) {
                if (m24541L(abstractC0675d0)) {
                }
            }
            if (abstractC0675d0 == null) {
            }
            abstractC0675d02 = abstractC0675d0;
            z3 = z2;
            if (z3) {
            }
            if (!RecyclerView.this.f3502t0.m24607e()) {
            }
            if (abstractC0675d02.isBound()) {
            }
            m24545H = m24545H(abstractC0675d02, RecyclerView.this.f3487m.m24354m(i), i, j);
            layoutParams = abstractC0675d02.itemView.getLayoutParams();
            if (layoutParams != null) {
            }
            c0691p = (C0691p) generateLayoutParams;
            abstractC0675d02.itemView.setLayoutParams(c0691p);
            c0691p.f3578a = abstractC0675d02;
            if (z3) {
            }
            z4 = false;
            c0691p.f3581d = z4;
            return abstractC0675d02;
        }

        /* renamed from: J */
        void m24543J(AbstractC0675d0 abstractC0675d0) {
            (abstractC0675d0.mInChangeScrap ? this.f3589b : this.f3588a).remove(abstractC0675d0);
            abstractC0675d0.mScrapContainer = null;
            abstractC0675d0.mInChangeScrap = false;
            abstractC0675d0.clearReturnedFromScrapFlag();
        }

        /* renamed from: K */
        public void m24542K() {
            LayoutManager layoutManager = RecyclerView.this.f3505v;
            this.f3593f = this.f3592e + (layoutManager != null ? layoutManager.f3527m : 0);
            for (int size = this.f3590c.size() - 1; size >= 0 && this.f3590c.size() > this.f3593f; size--) {
                m24552A(size);
            }
        }

        /* renamed from: L */
        boolean m24541L(AbstractC0675d0 abstractC0675d0) {
            if (abstractC0675d0.isRemoved()) {
                return RecyclerView.this.f3502t0.m24607e();
            }
            int i = abstractC0675d0.mPosition;
            if (i >= 0 && i < RecyclerView.this.f3503u.getItemCount()) {
                if (!RecyclerView.this.f3502t0.m24607e() && RecyclerView.this.f3503u.getItemViewType(abstractC0675d0.mPosition) != abstractC0675d0.getItemViewType()) {
                    return false;
                }
                return !RecyclerView.this.f3503u.hasStableIds() || abstractC0675d0.getItemId() == RecyclerView.this.f3503u.getItemId(abstractC0675d0.mPosition);
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC0675d0 + RecyclerView.this.m24807Q());
        }

        /* renamed from: M */
        void m24540M(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f3590c.size() - 1; size >= 0; size--) {
                AbstractC0675d0 abstractC0675d0 = this.f3590c.get(size);
                if (abstractC0675d0 != null && (i3 = abstractC0675d0.mPosition) >= i && i3 < i4) {
                    abstractC0675d0.addFlags(2);
                    m24552A(size);
                }
            }
        }

        /* renamed from: a */
        public void m24539a(AbstractC0675d0 abstractC0675d0, boolean z) {
            RecyclerView.m24734s(abstractC0675d0);
            View view = abstractC0675d0.itemView;
            C0776q c0776q = RecyclerView.this.f3439A0;
            if (c0776q != null) {
                C1091a m24127n = c0776q.m24127n();
                C1158w.m22574n0(view, m24127n instanceof C0776q.C0777a ? ((C0776q.C0777a) m24127n).m24125n(view) : null);
            }
            if (z) {
                m24533g(abstractC0675d0);
            }
            abstractC0675d0.mBindingAdapter = null;
            abstractC0675d0.mOwnerRecyclerView = null;
            m24531i().m24556i(abstractC0675d0);
        }

        /* renamed from: c */
        public void m24537c() {
            this.f3588a.clear();
            m24514z();
        }

        /* renamed from: d */
        void m24536d() {
            int size = this.f3590c.size();
            for (int i = 0; i < size; i++) {
                this.f3590c.get(i).clearOldPosition();
            }
            int size2 = this.f3588a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f3588a.get(i2).clearOldPosition();
            }
            ArrayList<AbstractC0675d0> arrayList = this.f3589b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f3589b.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: e */
        void m24535e() {
            this.f3588a.clear();
            ArrayList<AbstractC0675d0> arrayList = this.f3589b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        public int m24534f(int i) {
            if (i >= 0 && i < RecyclerView.this.f3502t0.m24610b()) {
                return !RecyclerView.this.f3502t0.m24607e() ? i : RecyclerView.this.f3487m.m24354m(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f3502t0.m24610b() + RecyclerView.this.m24807Q());
        }

        /* renamed from: g */
        void m24533g(AbstractC0675d0 abstractC0675d0) {
            AbstractC0699w abstractC0699w = RecyclerView.this.f3507w;
            if (abstractC0699w != null) {
                abstractC0699w.m24513a(abstractC0675d0);
            }
            int size = RecyclerView.this.f3509x.size();
            for (int i = 0; i < size; i++) {
                RecyclerView.this.f3509x.get(i).m24513a(abstractC0675d0);
            }
            AbstractC0679h abstractC0679h = RecyclerView.this.f3503u;
            if (abstractC0679h != null) {
                abstractC0679h.onViewRecycled(abstractC0675d0);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3502t0 != null) {
                recyclerView.f3491o.m24057q(abstractC0675d0);
            }
        }

        /* renamed from: h */
        AbstractC0675d0 m24532h(int i) {
            int size;
            int m24354m;
            ArrayList<AbstractC0675d0> arrayList = this.f3589b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC0675d0 abstractC0675d0 = this.f3589b.get(i2);
                    if (!abstractC0675d0.wasReturnedFromScrap() && abstractC0675d0.getLayoutPosition() == i) {
                        abstractC0675d0.addFlags(32);
                        return abstractC0675d0;
                    }
                }
                if (RecyclerView.this.f3503u.hasStableIds() && (m24354m = RecyclerView.this.f3487m.m24354m(i)) > 0 && m24354m < RecyclerView.this.f3503u.getItemCount()) {
                    long itemId = RecyclerView.this.f3503u.getItemId(m24354m);
                    for (int i3 = 0; i3 < size; i3++) {
                        AbstractC0675d0 abstractC0675d02 = this.f3589b.get(i3);
                        if (!abstractC0675d02.wasReturnedFromScrap() && abstractC0675d02.getItemId() == itemId) {
                            abstractC0675d02.addFlags(32);
                            return abstractC0675d02;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: i */
        C0696u m24531i() {
            if (this.f3594g == null) {
                this.f3594g = new C0696u();
            }
            return this.f3594g;
        }

        /* renamed from: j */
        int m24530j() {
            return this.f3588a.size();
        }

        /* renamed from: k */
        public List<AbstractC0675d0> m24529k() {
            return this.f3591d;
        }

        /* renamed from: l */
        AbstractC0675d0 m24528l(long j, int i, boolean z) {
            for (int size = this.f3588a.size() - 1; size >= 0; size--) {
                AbstractC0675d0 abstractC0675d0 = this.f3588a.get(size);
                if (abstractC0675d0.getItemId() == j && !abstractC0675d0.wasReturnedFromScrap()) {
                    if (i == abstractC0675d0.getItemViewType()) {
                        abstractC0675d0.addFlags(32);
                        if (abstractC0675d0.isRemoved() && !RecyclerView.this.f3502t0.m24607e()) {
                            abstractC0675d0.setFlags(2, 14);
                        }
                        return abstractC0675d0;
                    } else if (!z) {
                        this.f3588a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC0675d0.itemView, false);
                        m24515y(abstractC0675d0.itemView);
                    }
                }
            }
            int size2 = this.f3590c.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    AbstractC0675d0 abstractC0675d02 = this.f3590c.get(size2);
                    if (abstractC0675d02.getItemId() == j && !abstractC0675d02.isAttachedToTransitionOverlay()) {
                        if (i == abstractC0675d02.getItemViewType()) {
                            if (!z) {
                                this.f3590c.remove(size2);
                            }
                            return abstractC0675d02;
                        } else if (!z) {
                            m24552A(size2);
                            return null;
                        }
                    }
                } else {
                    return null;
                }
            }
        }

        /* renamed from: m */
        AbstractC0675d0 m24527m(int i, boolean z) {
            View m24326e;
            int size = this.f3588a.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0675d0 abstractC0675d0 = this.f3588a.get(i2);
                if (!abstractC0675d0.wasReturnedFromScrap() && abstractC0675d0.getLayoutPosition() == i && !abstractC0675d0.isInvalid() && (RecyclerView.this.f3502t0.f3543h || !abstractC0675d0.isRemoved())) {
                    abstractC0675d0.addFlags(32);
                    return abstractC0675d0;
                }
            }
            if (z || (m24326e = RecyclerView.this.f3489n.m24326e(i)) == null) {
                int size2 = this.f3590c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0675d0 abstractC0675d02 = this.f3590c.get(i3);
                    if (!abstractC0675d02.isInvalid() && abstractC0675d02.getLayoutPosition() == i && !abstractC0675d02.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f3590c.remove(i3);
                        }
                        return abstractC0675d02;
                    }
                }
                return null;
            }
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(m24326e);
            RecyclerView.this.f3489n.m24312s(m24326e);
            int m24318m = RecyclerView.this.f3489n.m24318m(m24326e);
            if (m24318m != -1) {
                RecyclerView.this.f3489n.m24327d(m24318m);
                m24549D(m24326e);
                m24760j0.addFlags(8224);
                return m24760j0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + m24760j0 + RecyclerView.this.m24807Q());
        }

        /* renamed from: n */
        View m24526n(int i) {
            return this.f3588a.get(i).itemView;
        }

        /* renamed from: o */
        public View m24525o(int i) {
            return m24524p(i, false);
        }

        /* renamed from: p */
        View m24524p(int i, boolean z) {
            return m24544I(i, z, Long.MAX_VALUE).itemView;
        }

        /* renamed from: s */
        void m24521s() {
            int size = this.f3590c.size();
            for (int i = 0; i < size; i++) {
                C0691p c0691p = (C0691p) this.f3590c.get(i).itemView.getLayoutParams();
                if (c0691p != null) {
                    c0691p.f3580c = true;
                }
            }
        }

        /* renamed from: t */
        void m24520t() {
            int size = this.f3590c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0675d0 abstractC0675d0 = this.f3590c.get(i);
                if (abstractC0675d0 != null) {
                    abstractC0675d0.addFlags(6);
                    abstractC0675d0.addChangePayload(null);
                }
            }
            AbstractC0679h abstractC0679h = RecyclerView.this.f3503u;
            if (abstractC0679h == null || !abstractC0679h.hasStableIds()) {
                m24514z();
            }
        }

        /* renamed from: u */
        void m24519u(int i, int i2) {
            int size = this.f3590c.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0675d0 abstractC0675d0 = this.f3590c.get(i3);
                if (abstractC0675d0 != null && abstractC0675d0.mPosition >= i) {
                    abstractC0675d0.offsetPosition(i2, false);
                }
            }
        }

        /* renamed from: v */
        void m24518v(int i, int i2) {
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
            int size = this.f3590c.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC0675d0 abstractC0675d0 = this.f3590c.get(i7);
                if (abstractC0675d0 != null && (i6 = abstractC0675d0.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        abstractC0675d0.offsetPosition(i2 - i, false);
                    } else {
                        abstractC0675d0.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: w */
        void m24517w(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f3590c.size() - 1; size >= 0; size--) {
                AbstractC0675d0 abstractC0675d0 = this.f3590c.get(size);
                if (abstractC0675d0 != null) {
                    int i4 = abstractC0675d0.mPosition;
                    if (i4 >= i3) {
                        abstractC0675d0.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        abstractC0675d0.addFlags(8);
                        m24552A(size);
                    }
                }
            }
        }

        /* renamed from: x */
        void m24516x(AbstractC0679h abstractC0679h, AbstractC0679h abstractC0679h2, boolean z) {
            m24537c();
            m24531i().m24557h(abstractC0679h, abstractC0679h2, z);
        }

        /* renamed from: y */
        void m24515y(View view) {
            AbstractC0675d0 m24760j0 = RecyclerView.m24760j0(view);
            m24760j0.mScrapContainer = null;
            m24760j0.mInChangeScrap = false;
            m24760j0.clearReturnedFromScrapFlag();
            m24550C(m24760j0);
        }

        /* renamed from: z */
        void m24514z() {
            for (int size = this.f3590c.size() - 1; size >= 0; size--) {
                m24552A(size);
            }
            this.f3590c.clear();
            if (RecyclerView.f3433e) {
                RecyclerView.this.f3500s0.m24222b();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$w */
    /* loaded from: classes.dex */
    public interface AbstractC0699w {
        /* renamed from: a */
        void m24513a(AbstractC0675d0 abstractC0675d0);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$x */
    /* loaded from: classes.dex */
    public class C0700x extends AbstractC0682j {
        C0700x() {
            RecyclerView.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: a */
        public void mo23824a() {
            RecyclerView.this.m24743p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f3502t0.f3542g = true;
            recyclerView.m24800T0(true);
            if (!RecyclerView.this.f3487m.m24351p()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: c */
        public void mo23849c(int i, int i2, Object obj) {
            RecyclerView.this.m24743p(null);
            if (RecyclerView.this.f3487m.m24349r(i, i2, obj)) {
                m24511h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: d */
        public void mo23848d(int i, int i2) {
            RecyclerView.this.m24743p(null);
            if (RecyclerView.this.f3487m.m24348s(i, i2)) {
                m24511h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: e */
        public void mo23847e(int i, int i2, int i3) {
            RecyclerView.this.m24743p(null);
            if (RecyclerView.this.f3487m.m24347t(i, i2, i3)) {
                m24511h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: f */
        public void mo23846f(int i, int i2) {
            RecyclerView.this.m24743p(null);
            if (RecyclerView.this.f3487m.m24346u(i, i2)) {
                m24511h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: g */
        public void mo24512g() {
            AbstractC0679h abstractC0679h;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f3485l == null || (abstractC0679h = recyclerView.f3503u) == null || !abstractC0679h.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        /* renamed from: h */
        void m24511h() {
            if (RecyclerView.f3432d) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f3442C && recyclerView.f3440B) {
                    C1158w.m22590f0(recyclerView, recyclerView.f3495q);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f3460M = true;
            recyclerView2.requestLayout();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$y */
    /* loaded from: classes.dex */
    public static class C0701y extends AbstractC1179a {
        public static final Parcelable.Creator<C0701y> CREATOR = new C0702a();

        /* renamed from: c */
        Parcelable f3598c;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$y$a */
        /* loaded from: classes.dex */
        class C0702a implements Parcelable.ClassLoaderCreator<C0701y> {
            C0702a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0701y createFromParcel(Parcel parcel) {
                return new C0701y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0701y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0701y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0701y[] newArray(int i) {
                return new C0701y[i];
            }
        }

        C0701y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3598c = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        C0701y(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: C */
        void m24510C(C0701y c0701y) {
            this.f3598c = c0701y.f3598c;
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f3598c, 0);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$z */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0703z {

        /* renamed from: b */
        private RecyclerView f3600b;

        /* renamed from: c */
        private LayoutManager f3601c;

        /* renamed from: d */
        private boolean f3602d;

        /* renamed from: e */
        private boolean f3603e;

        /* renamed from: f */
        private View f3604f;

        /* renamed from: h */
        private boolean f3606h;

        /* renamed from: a */
        private int f3599a = -1;

        /* renamed from: g */
        private final C0704a f3605g = new C0704a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        /* loaded from: classes.dex */
        public static class C0704a {

            /* renamed from: a */
            private int f3607a;

            /* renamed from: b */
            private int f3608b;

            /* renamed from: c */
            private int f3609c;

            /* renamed from: d */
            private int f3610d;

            /* renamed from: e */
            private Interpolator f3611e;

            /* renamed from: f */
            private boolean f3612f;

            /* renamed from: g */
            private int f3613g;

            public C0704a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public C0704a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3610d = -1;
                this.f3612f = false;
                this.f3613g = 0;
                this.f3607a = i;
                this.f3608b = i2;
                this.f3609c = i3;
                this.f3611e = interpolator;
            }

            /* renamed from: e */
            private void m24488e() {
                if (this.f3611e == null || this.f3609c >= 1) {
                    if (this.f3609c < 1) {
                        throw new IllegalStateException("Scroll duration must be a positive number");
                    }
                    return;
                }
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }

            /* renamed from: a */
            boolean m24492a() {
                return this.f3610d >= 0;
            }

            /* renamed from: b */
            public void m24491b(int i) {
                this.f3610d = i;
            }

            /* renamed from: c */
            void m24490c(RecyclerView recyclerView) {
                int i = this.f3610d;
                if (i >= 0) {
                    this.f3610d = -1;
                    recyclerView.m24712z0(i);
                    this.f3612f = false;
                } else if (!this.f3612f) {
                    this.f3613g = 0;
                } else {
                    m24488e();
                    recyclerView.f3496q0.m24600e(this.f3607a, this.f3608b, this.f3609c, this.f3611e);
                    int i2 = this.f3613g + 1;
                    this.f3613g = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f3612f = false;
                }
            }

            /* renamed from: d */
            public void m24489d(int i, int i2, int i3, Interpolator interpolator) {
                this.f3607a = i;
                this.f3608b = i2;
                this.f3609c = i3;
                this.f3611e = interpolator;
                this.f3612f = true;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$b */
        /* loaded from: classes.dex */
        public interface AbstractC0705b {
            /* renamed from: a */
            PointF mo11612a(int i);
        }

        /* renamed from: a */
        public PointF m24506a(int i) {
            LayoutManager m24502e = m24502e();
            if (m24502e instanceof AbstractC0705b) {
                return ((AbstractC0705b) m24502e).mo11612a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + AbstractC0705b.class.getCanonicalName());
            return null;
        }

        /* renamed from: b */
        public View m24505b(int i) {
            return this.f3600b.f3505v.mo24683N(i);
        }

        /* renamed from: c */
        public int m24504c() {
            return this.f3600b.f3505v.m24672U();
        }

        /* renamed from: d */
        public int m24503d(View view) {
            return this.f3600b.m24766h0(view);
        }

        /* renamed from: e */
        public LayoutManager m24502e() {
            return this.f3601c;
        }

        /* renamed from: f */
        public int m24501f() {
            return this.f3599a;
        }

        /* renamed from: g */
        public boolean m24500g() {
            return this.f3602d;
        }

        /* renamed from: h */
        public boolean m24499h() {
            return this.f3603e;
        }

        /* renamed from: i */
        public void m24498i(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float sqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: j */
        void m24497j(int i, int i2) {
            PointF m24506a;
            RecyclerView recyclerView = this.f3600b;
            if (this.f3599a == -1 || recyclerView == null) {
                m24493r();
            }
            if (this.f3602d && this.f3604f == null && this.f3601c != null && (m24506a = m24506a(this.f3599a)) != null) {
                float f = m24506a.x;
                if (f != 0.0f || m24506a.y != 0.0f) {
                    recyclerView.m24753l1((int) Math.signum(f), (int) Math.signum(m24506a.y), null);
                }
            }
            this.f3602d = false;
            View view = this.f3604f;
            if (view != null) {
                if (m24503d(view) == this.f3599a) {
                    mo24129o(this.f3604f, recyclerView.f3502t0, this.f3605g);
                    this.f3605g.m24490c(recyclerView);
                    m24493r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f3604f = null;
                }
            }
            if (this.f3603e) {
                mo24172l(i, i2, recyclerView.f3502t0, this.f3605g);
                boolean m24492a = this.f3605g.m24492a();
                this.f3605g.m24490c(recyclerView);
                if (!m24492a || !this.f3603e) {
                    return;
                }
                this.f3602d = true;
                recyclerView.f3496q0.m24601d();
            }
        }

        /* renamed from: k */
        protected void m24496k(View view) {
            if (m24503d(view) == m24501f()) {
                this.f3604f = view;
            }
        }

        /* renamed from: l */
        protected abstract void mo24172l(int i, int i2, C0669a0 c0669a0, C0704a c0704a);

        /* renamed from: m */
        protected abstract void mo24171m();

        /* renamed from: n */
        protected abstract void mo24170n();

        /* renamed from: o */
        protected abstract void mo24129o(View view, C0669a0 c0669a0, C0704a c0704a);

        /* renamed from: p */
        public void m24495p(int i) {
            this.f3599a = i;
        }

        /* renamed from: q */
        void m24494q(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f3496q0.stop();
            if (this.f3606h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f3600b = recyclerView;
            this.f3601c = layoutManager;
            int i = this.f3599a;
            if (i != -1) {
                recyclerView.f3502t0.f3536a = i;
                this.f3603e = true;
                this.f3602d = true;
                this.f3604f = m24505b(m24501f());
                mo24171m();
                this.f3600b.f3496q0.m24601d();
                this.f3606h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* renamed from: r */
        public final void m24493r() {
            if (!this.f3603e) {
                return;
            }
            this.f3603e = false;
            mo24170n();
            this.f3600b.f3502t0.f3536a = -1;
            this.f3604f = null;
            this.f3599a = -1;
            this.f3602d = false;
            this.f3601c.m24638o1(this);
            this.f3601c = null;
            this.f3600b = null;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f3430b = i == 18 || i == 19 || i == 20;
        f3431c = i >= 23;
        f3432d = i >= 16;
        f3433e = i >= 21;
        f3434f = i <= 15;
        f3435g = i <= 15;
        Class<?> cls = Integer.TYPE;
        f3436h = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f3437i = new animationInterpolatorC0672c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1272a.f6097a);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3481j = new C0700x();
        this.f3483k = new C0698v();
        this.f3491o = new C0785v();
        this.f3495q = new RunnableC0668a();
        this.f3497r = new Rect();
        this.f3499s = new Rect();
        this.f3501t = new RectF();
        this.f3509x = new ArrayList();
        this.f3511y = new ArrayList<>();
        this.f3513z = new ArrayList<>();
        this.f3450H = 0;
        this.f3464P = false;
        this.f3465Q = false;
        this.f3466R = 0;
        this.f3467S = 0;
        this.f3468T = new C0684l();
        this.f3473b0 = new C0722d();
        this.f3474c0 = 0;
        this.f3475d0 = -1;
        this.f3490n0 = Float.MIN_VALUE;
        this.f3492o0 = Float.MIN_VALUE;
        boolean z = true;
        this.f3494p0 = true;
        this.f3496q0 = new RunnableC0673c0();
        this.f3500s0 = f3433e ? new RunnableC0747g.C0749b() : null;
        this.f3502t0 = new C0669a0();
        this.f3508w0 = false;
        this.f3510x0 = false;
        this.f3512y0 = new C0689n();
        this.f3514z0 = false;
        this.f3443C0 = new int[2];
        this.f3446E0 = new int[2];
        this.f3447F0 = new int[2];
        this.f3449G0 = new int[2];
        this.f3451H0 = new ArrayList();
        this.f3453I0 = new RunnableC0670b();
        this.f3457K0 = 0;
        this.f3459L0 = 0;
        this.f3461M0 = new C0674d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3482j0 = viewConfiguration.getScaledTouchSlop();
        this.f3490n0 = C1170x.m22518b(viewConfiguration, context);
        this.f3492o0 = C1170x.m22516d(viewConfiguration, context);
        this.f3486l0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3488m0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f3473b0.m24576w(this.f3512y0);
        m24736r0();
        m24730t0();
        m24733s0();
        if (C1158w.m22551z(this) == 0) {
            C1158w.m22552y0(this, 1);
        }
        this.f3462N = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0776q(this));
        int[] iArr = C1275d.f6110f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C1158w.m22578l0(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(C1275d.f6119o);
        if (obtainStyledAttributes.getInt(C1275d.f6113i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f3493p = obtainStyledAttributes.getBoolean(C1275d.f6112h, true);
        boolean z2 = obtainStyledAttributes.getBoolean(C1275d.f6114j, false);
        this.f3444D = z2;
        if (z2) {
            m24727u0((StateListDrawable) obtainStyledAttributes.getDrawable(C1275d.f6117m), obtainStyledAttributes.getDrawable(C1275d.f6118n), (StateListDrawable) obtainStyledAttributes.getDrawable(C1275d.f6115k), obtainStyledAttributes.getDrawable(C1275d.f6116l));
        }
        obtainStyledAttributes.recycle();
        m24722w(context, string, attributeSet, i, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            int[] iArr2 = f3429a;
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
            C1158w.m22578l0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i, 0);
            z = obtainStyledAttributes2.getBoolean(0, true);
            obtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    /* renamed from: A1 */
    private void m24838A1() {
        this.f3496q0.stop();
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.m24667V1();
        }
    }

    /* renamed from: B */
    private void m24837B() {
        int i = this.f3458L;
        this.f3458L = 0;
        if (i == 0 || !m24721w0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(IjkMediaMeta.FF_PROFILE_H264_INTRA);
        C1123b.m22800b(obtain, i);
        sendAccessibilityEventUnchecked(obtain);
    }

    /* renamed from: C0 */
    private void m24833C0(int i, int i2, MotionEvent motionEvent, int i3) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3454J) {
        } else {
            int[] iArr = this.f3449G0;
            int i4 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean mo5423v = layoutManager.mo5423v();
            boolean mo5400w = this.f3505v.mo5400w();
            int i5 = mo5423v ? 1 : 0;
            if (mo5400w) {
                i5 |= 2;
            }
            m24720w1(i5, i3);
            if (m24826G(mo5423v ? i : 0, mo5400w ? i2 : 0, this.f3449G0, this.f3446E0, i3)) {
                int[] iArr2 = this.f3449G0;
                i -= iArr2[0];
                i2 -= iArr2[1];
            }
            int i6 = mo5423v ? i : 0;
            if (mo5400w) {
                i4 = i2;
            }
            m24756k1(i6, i4, motionEvent, i3);
            RunnableC0747g runnableC0747g = this.f3498r0;
            if (runnableC0747g != null && (i != 0 || i2 != 0)) {
                runnableC0747g.m24229f(this, i, i2);
            }
            m24714y1(i3);
        }
    }

    /* renamed from: D */
    private void m24832D() {
        boolean z = true;
        this.f3502t0.m24611a(1);
        m24805R(this.f3502t0);
        this.f3502t0.f3545j = false;
        m24723v1();
        this.f3491o.m24068f();
        m24817K0();
        m24802S0();
        m24762i1();
        C0669a0 c0669a0 = this.f3502t0;
        if (!c0669a0.f3546k || !this.f3510x0) {
            z = false;
        }
        c0669a0.f3544i = z;
        this.f3510x0 = false;
        this.f3508w0 = false;
        c0669a0.f3543h = c0669a0.f3547l;
        c0669a0.f3541f = this.f3503u.getItemCount();
        m24795W(this.f3443C0);
        if (this.f3502t0.f3546k) {
            int m24324g = this.f3489n.m24324g();
            for (int i = 0; i < m24324g; i++) {
                AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24325f(i));
                if (!m24760j0.shouldIgnore() && (!m24760j0.isInvalid() || this.f3503u.hasStableIds())) {
                    this.f3491o.m24069e(m24760j0, this.f3473b0.m24577u(this.f3502t0, m24760j0, AbstractC0685m.m24588e(m24760j0), m24760j0.getUnmodifiedPayloads()));
                    if (this.f3502t0.f3544i && m24760j0.isUpdated() && !m24760j0.isRemoved() && !m24760j0.shouldIgnore() && !m24760j0.isInvalid()) {
                        this.f3491o.m24071c(m24772f0(m24760j0), m24760j0);
                    }
                }
            }
        }
        if (this.f3502t0.f3547l) {
            m24759j1();
            C0669a0 c0669a02 = this.f3502t0;
            boolean z2 = c0669a02.f3542g;
            c0669a02.f3542g = false;
            this.f3505v.mo5317g1(this.f3483k, c0669a02);
            this.f3502t0.f3542g = z2;
            for (int i2 = 0; i2 < this.f3489n.m24324g(); i2++) {
                AbstractC0675d0 m24760j02 = m24760j0(this.f3489n.m24325f(i2));
                if (!m24760j02.shouldIgnore() && !this.f3491o.m24065i(m24760j02)) {
                    int m24588e = AbstractC0685m.m24588e(m24760j02);
                    boolean hasAnyOfTheFlags = m24760j02.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        m24588e |= 4096;
                    }
                    AbstractC0685m.C0688c m24577u = this.f3473b0.m24577u(this.f3502t0, m24760j02, m24588e, m24760j02.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        m24796V0(m24760j02, m24577u);
                    } else {
                        this.f3491o.m24073a(m24760j02, m24577u);
                    }
                }
            }
        }
        m24731t();
        m24815L0();
        m24717x1(false);
        this.f3502t0.f3540e = 2;
    }

    /* renamed from: E */
    private void m24830E() {
        m24723v1();
        m24817K0();
        this.f3502t0.m24611a(6);
        this.f3487m.m24357j();
        this.f3502t0.f3541f = this.f3503u.getItemCount();
        this.f3502t0.f3539d = 0;
        if (this.f3485l != null && this.f3503u.canRestoreState()) {
            Parcelable parcelable = this.f3485l.f3598c;
            if (parcelable != null) {
                this.f3505v.mo11594l1(parcelable);
            }
            this.f3485l = null;
        }
        C0669a0 c0669a0 = this.f3502t0;
        c0669a0.f3543h = false;
        this.f3505v.mo5317g1(this.f3483k, c0669a0);
        C0669a0 c0669a02 = this.f3502t0;
        c0669a02.f3542g = false;
        c0669a02.f3546k = c0669a02.f3546k && this.f3473b0 != null;
        c0669a02.f3540e = 4;
        m24815L0();
        m24717x1(false);
    }

    /* renamed from: F */
    private void m24828F() {
        this.f3502t0.m24611a(4);
        m24723v1();
        m24817K0();
        C0669a0 c0669a0 = this.f3502t0;
        c0669a0.f3540e = 1;
        if (c0669a0.f3546k) {
            for (int m24324g = this.f3489n.m24324g() - 1; m24324g >= 0; m24324g--) {
                AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24325f(m24324g));
                if (!m24760j0.shouldIgnore()) {
                    long m24772f0 = m24772f0(m24760j0);
                    AbstractC0685m.C0688c m24578t = this.f3473b0.m24578t(this.f3502t0, m24760j0);
                    AbstractC0675d0 m24067g = this.f3491o.m24067g(m24772f0);
                    if (m24067g != null && !m24067g.shouldIgnore()) {
                        boolean m24066h = this.f3491o.m24066h(m24067g);
                        boolean m24066h2 = this.f3491o.m24066h(m24760j0);
                        if (!m24066h || m24067g != m24760j0) {
                            AbstractC0685m.C0688c m24060n = this.f3491o.m24060n(m24067g);
                            this.f3491o.m24070d(m24760j0, m24578t);
                            AbstractC0685m.C0688c m24061m = this.f3491o.m24061m(m24760j0);
                            if (m24060n == null) {
                                m24745o0(m24772f0, m24760j0, m24067g);
                            } else {
                                m24749n(m24067g, m24760j0, m24060n, m24061m, m24066h, m24066h2);
                            }
                        }
                    }
                    this.f3491o.m24070d(m24760j0, m24578t);
                }
            }
            this.f3491o.m24059o(this.f3461M0);
        }
        this.f3505v.m24620v1(this.f3483k);
        C0669a0 c0669a02 = this.f3502t0;
        c0669a02.f3538c = c0669a02.f3541f;
        this.f3464P = false;
        this.f3465Q = false;
        c0669a02.f3546k = false;
        c0669a02.f3547l = false;
        this.f3505v.f3522h = false;
        ArrayList<AbstractC0675d0> arrayList = this.f3483k.f3589b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager.f3528n) {
            layoutManager.f3527m = 0;
            layoutManager.f3528n = false;
            this.f3483k.m24542K();
        }
        this.f3505v.mo11599h1(this.f3502t0);
        m24815L0();
        m24717x1(false);
        this.f3491o.m24068f();
        int[] iArr = this.f3443C0;
        if (m24716y(iArr[0], iArr[1])) {
            m24820J(0, 0);
        }
        m24794W0();
        m24768g1();
    }

    /* renamed from: L */
    private boolean m24816L(MotionEvent motionEvent) {
        AbstractC0694s abstractC0694s = this.f3438A;
        if (abstractC0694s == null) {
            if (motionEvent.getAction() != 0) {
                return m24797V(motionEvent);
            }
            return false;
        }
        abstractC0694s.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f3438A = null;
        }
        return true;
    }

    /* renamed from: N0 */
    private void m24811N0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3475d0) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f3475d0 = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f3479h0 = x;
            this.f3477f0 = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f3480i0 = y;
            this.f3478g0 = y;
        }
    }

    /* renamed from: R0 */
    private boolean m24804R0() {
        return this.f3473b0 != null && this.f3505v.mo24459W1();
    }

    /* renamed from: S0 */
    private void m24802S0() {
        boolean z;
        if (this.f3464P) {
            this.f3487m.m24342y();
            if (this.f3465Q) {
                this.f3505v.mo24449b1(this);
            }
        }
        if (m24804R0()) {
            this.f3487m.m24344w();
        } else {
            this.f3487m.m24357j();
        }
        boolean z2 = false;
        boolean z3 = this.f3508w0 || this.f3510x0;
        this.f3502t0.f3546k = this.f3448G && this.f3473b0 != null && ((z = this.f3464P) || z3 || this.f3505v.f3522h) && (!z || this.f3503u.hasStableIds());
        C0669a0 c0669a0 = this.f3502t0;
        if (c0669a0.f3546k && z3 && !this.f3464P && m24804R0()) {
            z2 = true;
        }
        c0669a0.f3547l = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m24798U0(float f, float f2, float f3, float f4) {
        boolean z;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z2 = true;
        if (f2 < 0.0f) {
            m24812N();
            edgeEffect = this.f3469U;
            width = (-f2) / getWidth();
            height = 1.0f - (f3 / getHeight());
        } else if (f2 <= 0.0f) {
            z = false;
            if (f4 >= 0.0f) {
                m24808P();
                C0502d.m25486a(this.f3470V, (-f4) / getHeight(), f / getWidth());
            } else if (f4 > 0.0f) {
                m24814M();
                C0502d.m25486a(this.f3472a0, f4 / getHeight(), 1.0f - (f / getWidth()));
            } else {
                z2 = z;
            }
            if (z2 && f2 == 0.0f && f4 == 0.0f) {
                return;
            }
            C1158w.m22594d0(this);
        } else {
            m24810O();
            edgeEffect = this.f3471W;
            width = f2 / getWidth();
            height = f3 / getHeight();
        }
        C0502d.m25486a(edgeEffect, width, height);
        z = true;
        if (f4 >= 0.0f) {
        }
        if (z2) {
        }
        C1158w.m22594d0(this);
    }

    /* renamed from: V */
    private boolean m24797V(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f3513z.size();
        for (int i = 0; i < size; i++) {
            AbstractC0694s abstractC0694s = this.f3513z.get(i);
            if (abstractC0694s.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.f3438A = abstractC0694s;
                return true;
            }
        }
        return false;
    }

    /* renamed from: W */
    private void m24795W(int[] iArr) {
        int m24324g = this.f3489n.m24324g();
        if (m24324g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < m24324g; i3++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24325f(i3));
            if (!m24760j0.shouldIgnore()) {
                int layoutPosition = m24760j0.getLayoutPosition();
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
    private void m24794W0() {
        View findViewById;
        if (!this.f3494p0 || this.f3503u == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f3435g || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f3489n.m24317n(focusedChild)) {
                    return;
                }
            } else if (this.f3489n.m24324g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        AbstractC0675d0 m24786a0 = (this.f3502t0.f3549n == -1 || !this.f3503u.hasStableIds()) ? null : m24786a0(this.f3502t0.f3549n);
        if (m24786a0 != null && !this.f3489n.m24317n(m24786a0.itemView) && m24786a0.itemView.hasFocusable()) {
            view = m24786a0.itemView;
        } else if (this.f3489n.m24324g() > 0) {
            view = m24791Y();
        }
        if (view == null) {
            return;
        }
        int i = this.f3502t0.f3550o;
        if (i != -1 && (findViewById = view.findViewById(i)) != null && findViewById.isFocusable()) {
            view = findViewById;
        }
        view.requestFocus();
    }

    /* renamed from: X */
    static RecyclerView m24793X(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView m24793X = m24793X(viewGroup.getChildAt(i));
            if (m24793X != null) {
                return m24793X;
            }
        }
        return null;
    }

    /* renamed from: X0 */
    private void m24792X0() {
        boolean z;
        EdgeEffect edgeEffect = this.f3469U;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.f3469U.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f3470V;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.f3470V.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3471W;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.f3471W.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3472a0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.f3472a0.isFinished();
        }
        if (z) {
            C1158w.m22594d0(this);
        }
    }

    /* renamed from: Y */
    private View m24791Y() {
        AbstractC0675d0 m24789Z;
        C0669a0 c0669a0 = this.f3502t0;
        int i = c0669a0.f3548m;
        if (i == -1) {
            i = 0;
        }
        int m24610b = c0669a0.m24610b();
        for (int i2 = i; i2 < m24610b; i2++) {
            AbstractC0675d0 m24789Z2 = m24789Z(i2);
            if (m24789Z2 == null) {
                break;
            } else if (m24789Z2.itemView.hasFocusable()) {
                return m24789Z2.itemView;
            }
        }
        int min = Math.min(m24610b, i);
        while (true) {
            min--;
            if (min < 0 || (m24789Z = m24789Z(min)) == null) {
                return null;
            }
            if (m24789Z.itemView.hasFocusable()) {
                return m24789Z.itemView;
            }
        }
    }

    /* renamed from: f1 */
    private void m24771f1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f3497r.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0691p) {
            C0691p c0691p = (C0691p) layoutParams;
            if (!c0691p.f3580c) {
                Rect rect = c0691p.f3579b;
                Rect rect2 = this.f3497r;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f3497r);
            offsetRectIntoDescendantCoords(view, this.f3497r);
        }
        this.f3505v.mo23845C1(this, view, this.f3497r, !this.f3448G, view2 == null);
    }

    /* renamed from: g */
    private void m24770g(AbstractC0675d0 abstractC0675d0) {
        View view = abstractC0675d0.itemView;
        boolean z = view.getParent() == this;
        this.f3483k.m24543J(m24763i0(view));
        if (abstractC0675d0.isTmpDetached()) {
            this.f3489n.m24328c(view, -1, view.getLayoutParams(), true);
            return;
        }
        C0719c c0719c = this.f3489n;
        if (!z) {
            c0719c.m24329b(view, true);
        } else {
            c0719c.m24320k(view);
        }
    }

    /* renamed from: g1 */
    private void m24768g1() {
        C0669a0 c0669a0 = this.f3502t0;
        c0669a0.f3549n = -1L;
        c0669a0.f3548m = -1;
        c0669a0.f3550o = -1;
    }

    private C1147l getScrollingChildHelper() {
        if (this.f3445D0 == null) {
            this.f3445D0 = new C1147l(this);
        }
        return this.f3445D0;
    }

    /* renamed from: h1 */
    private void m24765h1() {
        VelocityTracker velocityTracker = this.f3476e0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m24714y1(0);
        m24792X0();
    }

    /* renamed from: i1 */
    private void m24762i1() {
        AbstractC0675d0 abstractC0675d0 = null;
        View focusedChild = (!this.f3494p0 || !hasFocus() || this.f3503u == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            abstractC0675d0 = m24799U(focusedChild);
        }
        if (abstractC0675d0 == null) {
            m24768g1();
            return;
        }
        this.f3502t0.f3549n = this.f3503u.hasStableIds() ? abstractC0675d0.getItemId() : -1L;
        this.f3502t0.f3548m = this.f3464P ? -1 : abstractC0675d0.isRemoved() ? abstractC0675d0.mOldPosition : abstractC0675d0.getAbsoluteAdapterPosition();
        this.f3502t0.f3550o = m24754l0(abstractC0675d0.itemView);
    }

    /* renamed from: j0 */
    public static AbstractC0675d0 m24760j0(View view) {
        if (view == null) {
            return null;
        }
        return ((C0691p) view.getLayoutParams()).f3578a;
    }

    /* renamed from: k0 */
    static void m24757k0(View view, Rect rect) {
        C0691p c0691p = (C0691p) view.getLayoutParams();
        Rect rect2 = c0691p.f3579b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0691p).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin);
    }

    /* renamed from: l0 */
    private int m24754l0(View view) {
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
    private String m24751m0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    /* renamed from: n */
    private void m24749n(AbstractC0675d0 abstractC0675d0, AbstractC0675d0 abstractC0675d02, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2, boolean z, boolean z2) {
        abstractC0675d0.setIsRecyclable(false);
        if (z) {
            m24770g(abstractC0675d0);
        }
        if (abstractC0675d0 != abstractC0675d02) {
            if (z2) {
                m24770g(abstractC0675d02);
            }
            abstractC0675d0.mShadowedHolder = abstractC0675d02;
            m24770g(abstractC0675d0);
            this.f3483k.m24543J(abstractC0675d0);
            abstractC0675d02.setIsRecyclable(false);
            abstractC0675d02.mShadowingHolder = abstractC0675d0;
        }
        if (this.f3473b0.mo24101b(abstractC0675d0, abstractC0675d02, c0688c, c0688c2)) {
            m24806Q0();
        }
    }

    /* renamed from: n1 */
    private void m24747n1(AbstractC0679h abstractC0679h, boolean z, boolean z2) {
        AbstractC0679h abstractC0679h2 = this.f3503u;
        if (abstractC0679h2 != null) {
            abstractC0679h2.unregisterAdapterDataObserver(this.f3481j);
            this.f3503u.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            m24790Y0();
        }
        this.f3487m.m24342y();
        AbstractC0679h abstractC0679h3 = this.f3503u;
        this.f3503u = abstractC0679h;
        if (abstractC0679h != null) {
            abstractC0679h.registerAdapterDataObserver(this.f3481j);
            abstractC0679h.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.mo5449N0(abstractC0679h3, this.f3503u);
        }
        this.f3483k.m24516x(abstractC0679h3, this.f3503u, z);
        this.f3502t0.f3542g = true;
    }

    /* renamed from: o0 */
    private void m24745o0(long j, AbstractC0675d0 abstractC0675d0, AbstractC0675d0 abstractC0675d02) {
        int m24324g = this.f3489n.m24324g();
        for (int i = 0; i < m24324g; i++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24325f(i));
            if (m24760j0 != abstractC0675d0 && m24772f0(m24760j0) == j) {
                AbstractC0679h abstractC0679h = this.f3503u;
                if (abstractC0679h == null || !abstractC0679h.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + m24760j0 + " \n View Holder 2:" + abstractC0675d0 + m24807Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + m24760j0 + " \n View Holder 2:" + abstractC0675d0 + m24807Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC0675d02 + " cannot be found but it is necessary for " + abstractC0675d0 + m24807Q());
    }

    /* renamed from: q0 */
    private boolean m24739q0() {
        int m24324g = this.f3489n.m24324g();
        for (int i = 0; i < m24324g; i++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24325f(i));
            if (m24760j0 != null && !m24760j0.shouldIgnore() && m24760j0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    private void m24737r() {
        m24765h1();
        setScrollState(0);
    }

    /* renamed from: s */
    static void m24734s(AbstractC0675d0 abstractC0675d0) {
        WeakReference<RecyclerView> weakReference = abstractC0675d0.mNestedRecyclerView;
        if (weakReference != null) {
            ViewParent viewParent = weakReference.get();
            while (true) {
                for (View view = (View) viewParent; view != null; view = null) {
                    if (view == abstractC0675d0.itemView) {
                        return;
                    }
                    viewParent = view.getParent();
                    if (viewParent instanceof View) {
                        break;
                    }
                }
                abstractC0675d0.mNestedRecyclerView = null;
                return;
            }
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s0 */
    private void m24733s0() {
        if (C1158w.m22646A(this) == 0) {
            C1158w.m22550z0(this, 8);
        }
    }

    /* renamed from: t0 */
    private void m24730t0() {
        this.f3489n = new C0719c(new C0676e());
    }

    /* renamed from: w */
    private void m24722w(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String m24751m0 = m24751m0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(m24751m0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                Object[] objArr = null;
                try {
                    constructor = asSubclass.getConstructor(f3436h);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    try {
                        constructor = asSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + m24751m0, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((LayoutManager) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + m24751m0, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + m24751m0, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + m24751m0, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m24751m0, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m24751m0, e7);
            }
        }
    }

    /* renamed from: y */
    private boolean m24716y(int i, int i2) {
        m24795W(this.f3443C0);
        int[] iArr = this.f3443C0;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    /* renamed from: y0 */
    private boolean m24715y0(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || m24801T(view2) == null) {
            return false;
        }
        if (view == null || m24801T(view) == null) {
            return true;
        }
        this.f3497r.set(0, 0, view.getWidth(), view.getHeight());
        this.f3499s.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f3497r);
        offsetDescendantRectToMyCoords(view2, this.f3499s);
        char c = 65535;
        int i3 = this.f3505v.m24647k0() == 1 ? -1 : 1;
        Rect rect = this.f3497r;
        int i4 = rect.left;
        Rect rect2 = this.f3499s;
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
            throw new IllegalArgumentException("Invalid direction: " + i + m24807Q());
        }
    }

    /* renamed from: A */
    void m24840A(View view) {
        AbstractC0675d0 m24760j0 = m24760j0(view);
        m24819J0(view);
        AbstractC0679h abstractC0679h = this.f3503u;
        if (abstractC0679h != null && m24760j0 != null) {
            abstractC0679h.onViewDetachedFromWindow(m24760j0);
        }
        List<AbstractC0692q> list = this.f3463O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3463O.get(size).mo5314a(view);
            }
        }
    }

    /* renamed from: A0 */
    void m24839A0() {
        int m24321j = this.f3489n.m24321j();
        for (int i = 0; i < m24321j; i++) {
            ((C0691p) this.f3489n.m24322i(i).getLayoutParams()).f3580c = true;
        }
        this.f3483k.m24521s();
    }

    /* renamed from: B0 */
    void m24836B0() {
        int m24321j = this.f3489n.m24321j();
        for (int i = 0; i < m24321j; i++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i));
            if (m24760j0 != null && !m24760j0.shouldIgnore()) {
                m24760j0.addFlags(6);
            }
        }
        m24839A0();
        this.f3483k.m24520t();
    }

    /* renamed from: B1 */
    void m24835B1(int i, int i2, Object obj) {
        int i3;
        int m24321j = this.f3489n.m24321j();
        int i4 = i + i2;
        for (int i5 = 0; i5 < m24321j; i5++) {
            View m24322i = this.f3489n.m24322i(i5);
            AbstractC0675d0 m24760j0 = m24760j0(m24322i);
            if (m24760j0 != null && !m24760j0.shouldIgnore() && (i3 = m24760j0.mPosition) >= i && i3 < i4) {
                m24760j0.addFlags(2);
                m24760j0.addChangePayload(obj);
                ((C0691p) m24322i.getLayoutParams()).f3580c = true;
            }
        }
        this.f3483k.m24540M(i, i2);
    }

    /* renamed from: C */
    void m24834C() {
        if (this.f3503u == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.f3505v == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            this.f3502t0.f3545j = false;
            boolean z = this.f3455J0 && !(this.f3457K0 == getWidth() && this.f3459L0 == getHeight());
            this.f3457K0 = 0;
            this.f3459L0 = 0;
            this.f3455J0 = false;
            if (this.f3502t0.f3540e == 1) {
                m24832D();
            } else if (!this.f3487m.m24350q() && !z && this.f3505v.m24621v0() == getWidth() && this.f3505v.m24652h0() == getHeight()) {
                this.f3505v.m24688K1(this);
                m24828F();
            }
            this.f3505v.m24688K1(this);
            m24830E();
            m24828F();
        }
    }

    /* renamed from: D0 */
    public void m24831D0(int i) {
        int m24324g = this.f3489n.m24324g();
        for (int i2 = 0; i2 < m24324g; i2++) {
            this.f3489n.m24325f(i2).offsetLeftAndRight(i);
        }
    }

    /* renamed from: E0 */
    public void m24829E0(int i) {
        int m24324g = this.f3489n.m24324g();
        for (int i2 = 0; i2 < m24324g; i2++) {
            this.f3489n.m24325f(i2).offsetTopAndBottom(i);
        }
    }

    /* renamed from: F0 */
    void m24827F0(int i, int i2) {
        int m24321j = this.f3489n.m24321j();
        for (int i3 = 0; i3 < m24321j; i3++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i3));
            if (m24760j0 != null && !m24760j0.shouldIgnore() && m24760j0.mPosition >= i) {
                m24760j0.offsetPosition(i2, false);
                this.f3502t0.f3542g = true;
            }
        }
        this.f3483k.m24519u(i, i2);
        requestLayout();
    }

    /* renamed from: G */
    public boolean m24826G(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m22677d(i, i2, iArr, iArr2, i3);
    }

    /* renamed from: G0 */
    void m24825G0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int m24321j = this.f3489n.m24321j();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < m24321j; i7++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i7));
            if (m24760j0 != null && (i6 = m24760j0.mPosition) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    m24760j0.offsetPosition(i2 - i, false);
                } else {
                    m24760j0.offsetPosition(i5, false);
                }
                this.f3502t0.f3542g = true;
            }
        }
        this.f3483k.m24518v(i, i2);
        requestLayout();
    }

    /* renamed from: H */
    public final void m24824H(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().m22676e(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: H0 */
    void m24823H0(int i, int i2, boolean z) {
        int i3 = i + i2;
        int m24321j = this.f3489n.m24321j();
        for (int i4 = 0; i4 < m24321j; i4++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i4));
            if (m24760j0 != null && !m24760j0.shouldIgnore()) {
                int i5 = m24760j0.mPosition;
                if (i5 >= i3) {
                    m24760j0.offsetPosition(-i2, z);
                } else if (i5 >= i) {
                    m24760j0.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                }
                this.f3502t0.f3542g = true;
            }
        }
        this.f3483k.m24517w(i, i2, z);
        requestLayout();
    }

    /* renamed from: I */
    void m24822I(int i) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.mo5316n1(i);
        }
        m24809O0(i);
        AbstractC0695t abstractC0695t = this.f3504u0;
        if (abstractC0695t != null) {
            abstractC0695t.mo8930a(this, i);
        }
        List<AbstractC0695t> list = this.f3506v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3506v0.get(size).mo8930a(this, i);
            }
        }
    }

    /* renamed from: I0 */
    public void m24821I0(View view) {
    }

    /* renamed from: J */
    void m24820J(int i, int i2) {
        this.f3467S++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        mo5459P0(i, i2);
        AbstractC0695t abstractC0695t = this.f3504u0;
        if (abstractC0695t != null) {
            abstractC0695t.mo6970b(this, i, i2);
        }
        List<AbstractC0695t> list = this.f3506v0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3506v0.get(size).mo6970b(this, i, i2);
            }
        }
        this.f3467S--;
    }

    /* renamed from: J0 */
    public void m24819J0(View view) {
    }

    /* renamed from: K */
    void m24818K() {
        int i;
        for (int size = this.f3451H0.size() - 1; size >= 0; size--) {
            AbstractC0675d0 abstractC0675d0 = this.f3451H0.get(size);
            if (abstractC0675d0.itemView.getParent() == this && !abstractC0675d0.shouldIgnore() && (i = abstractC0675d0.mPendingAccessibilityState) != -1) {
                C1158w.m22552y0(abstractC0675d0.itemView, i);
                abstractC0675d0.mPendingAccessibilityState = -1;
            }
        }
        this.f3451H0.clear();
    }

    /* renamed from: K0 */
    public void m24817K0() {
        this.f3466R++;
    }

    /* renamed from: L0 */
    void m24815L0() {
        m24813M0(true);
    }

    /* renamed from: M */
    void m24814M() {
        int measuredWidth;
        int measuredHeight;
        if (this.f3472a0 != null) {
            return;
        }
        EdgeEffect m24589a = this.f3468T.m24589a(this, 3);
        this.f3472a0 = m24589a;
        if (this.f3493p) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        m24589a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: M0 */
    public void m24813M0(boolean z) {
        int i = this.f3466R - 1;
        this.f3466R = i;
        if (i < 1) {
            this.f3466R = 0;
            if (!z) {
                return;
            }
            m24837B();
            m24818K();
        }
    }

    /* renamed from: N */
    void m24812N() {
        int measuredHeight;
        int measuredWidth;
        if (this.f3469U != null) {
            return;
        }
        EdgeEffect m24589a = this.f3468T.m24589a(this, 0);
        this.f3469U = m24589a;
        if (this.f3493p) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        m24589a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: O */
    void m24810O() {
        int measuredHeight;
        int measuredWidth;
        if (this.f3471W != null) {
            return;
        }
        EdgeEffect m24589a = this.f3468T.m24589a(this, 2);
        this.f3471W = m24589a;
        if (this.f3493p) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        m24589a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: O0 */
    public void m24809O0(int i) {
    }

    /* renamed from: P */
    void m24808P() {
        int measuredWidth;
        int measuredHeight;
        if (this.f3470V != null) {
            return;
        }
        EdgeEffect m24589a = this.f3468T.m24589a(this, 1);
        this.f3470V = m24589a;
        if (this.f3493p) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        m24589a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: P0 */
    public void mo5459P0(int i, int i2) {
    }

    /* renamed from: Q */
    String m24807Q() {
        return " " + super.toString() + ", adapter:" + this.f3503u + ", layout:" + this.f3505v + ", context:" + getContext();
    }

    /* renamed from: Q0 */
    void m24806Q0() {
        if (this.f3514z0 || !this.f3440B) {
            return;
        }
        C1158w.m22590f0(this, this.f3453I0);
        this.f3514z0 = true;
    }

    /* renamed from: R */
    final void m24805R(C0669a0 c0669a0) {
        if (getScrollState() != 2) {
            c0669a0.f3551p = 0;
            c0669a0.f3552q = 0;
            return;
        }
        OverScroller overScroller = this.f3496q0.f3556c;
        c0669a0.f3551p = overScroller.getFinalX() - overScroller.getCurrX();
        c0669a0.f3552q = overScroller.getFinalY() - overScroller.getCurrY();
    }

    /* renamed from: S */
    public View m24803S(float f, float f2) {
        for (int m24324g = this.f3489n.m24324g() - 1; m24324g >= 0; m24324g--) {
            View m24325f = this.f3489n.m24325f(m24324g);
            float translationX = m24325f.getTranslationX();
            float translationY = m24325f.getTranslationY();
            if (f >= m24325f.getLeft() + translationX && f <= m24325f.getRight() + translationX && f2 >= m24325f.getTop() + translationY && f2 <= m24325f.getBottom() + translationY) {
                return m24325f;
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
    public View m24801T(View view) {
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
    void m24800T0(boolean z) {
        this.f3465Q = z | this.f3465Q;
        this.f3464P = true;
        m24836B0();
    }

    /* renamed from: U */
    public AbstractC0675d0 m24799U(View view) {
        View m24801T = m24801T(view);
        if (m24801T == null) {
            return null;
        }
        return m24763i0(m24801T);
    }

    /* renamed from: V0 */
    void m24796V0(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c) {
        abstractC0675d0.setFlags(0, 8192);
        if (this.f3502t0.f3544i && abstractC0675d0.isUpdated() && !abstractC0675d0.isRemoved() && !abstractC0675d0.shouldIgnore()) {
            this.f3491o.m24071c(m24772f0(abstractC0675d0), abstractC0675d0);
        }
        this.f3491o.m24069e(abstractC0675d0, c0688c);
    }

    /* renamed from: Y0 */
    public void m24790Y0() {
        AbstractC0685m abstractC0685m = this.f3473b0;
        if (abstractC0685m != null) {
            abstractC0685m.mo24279k();
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.m24622u1(this.f3483k);
            this.f3505v.m24620v1(this.f3483k);
        }
        this.f3483k.m24537c();
    }

    /* renamed from: Z */
    public AbstractC0675d0 m24789Z(int i) {
        AbstractC0675d0 abstractC0675d0 = null;
        if (this.f3464P) {
            return null;
        }
        int m24321j = this.f3489n.m24321j();
        for (int i2 = 0; i2 < m24321j; i2++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i2));
            if (m24760j0 != null && !m24760j0.isRemoved() && m24775e0(m24760j0) == i) {
                if (!this.f3489n.m24317n(m24760j0.itemView)) {
                    return m24760j0;
                }
                abstractC0675d0 = m24760j0;
            }
        }
        return abstractC0675d0;
    }

    /* renamed from: Z0 */
    boolean m24788Z0(View view) {
        m24723v1();
        boolean m24313r = this.f3489n.m24313r(view);
        if (m24313r) {
            AbstractC0675d0 m24760j0 = m24760j0(view);
            this.f3483k.m24543J(m24760j0);
            this.f3483k.m24550C(m24760j0);
        }
        m24717x1(!m24313r);
        return m24313r;
    }

    /* renamed from: a */
    void m24787a(int i, int i2) {
        if (i < 0) {
            m24812N();
            if (this.f3469U.isFinished()) {
                this.f3469U.onAbsorb(-i);
            }
        } else if (i > 0) {
            m24810O();
            if (this.f3471W.isFinished()) {
                this.f3471W.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            m24808P();
            if (this.f3470V.isFinished()) {
                this.f3470V.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            m24814M();
            if (this.f3472a0.isFinished()) {
                this.f3472a0.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        C1158w.m22594d0(this);
    }

    /* renamed from: a0 */
    public AbstractC0675d0 m24786a0(long j) {
        AbstractC0679h abstractC0679h = this.f3503u;
        AbstractC0675d0 abstractC0675d0 = null;
        if (abstractC0679h != null && abstractC0679h.hasStableIds()) {
            int m24321j = this.f3489n.m24321j();
            for (int i = 0; i < m24321j; i++) {
                AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i));
                if (m24760j0 != null && !m24760j0.isRemoved() && m24760j0.getItemId() == j) {
                    if (!this.f3489n.m24317n(m24760j0.itemView)) {
                        return m24760j0;
                    }
                    abstractC0675d0 = m24760j0;
                }
            }
        }
        return abstractC0675d0;
    }

    /* renamed from: a1 */
    public void m24785a1(AbstractC0690o abstractC0690o) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.mo24427r("Cannot remove item decoration during a scroll  or layout");
        }
        this.f3511y.remove(abstractC0690o);
        if (this.f3511y.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m24839A0();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null || !layoutManager.m24682O0(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    /* renamed from: b0 */
    public AbstractC0675d0 m24784b0(int i) {
        return m24781c0(i, false);
    }

    /* renamed from: b1 */
    public void m24783b1(AbstractC0692q abstractC0692q) {
        List<AbstractC0692q> list = this.f3463O;
        if (list == null) {
            return;
        }
        list.remove(abstractC0692q);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    AbstractC0675d0 m24781c0(int i, boolean z) {
        int m24321j = this.f3489n.m24321j();
        AbstractC0675d0 abstractC0675d0 = null;
        for (int i2 = 0; i2 < m24321j; i2++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i2));
            if (m24760j0 != null && !m24760j0.isRemoved()) {
                if (z) {
                    if (m24760j0.mPosition != i) {
                        continue;
                    }
                    if (this.f3489n.m24317n(m24760j0.itemView)) {
                        return m24760j0;
                    }
                    abstractC0675d0 = m24760j0;
                } else {
                    if (m24760j0.getLayoutPosition() != i) {
                        continue;
                    }
                    if (this.f3489n.m24317n(m24760j0.itemView)) {
                    }
                }
            }
        }
        return abstractC0675d0;
    }

    /* renamed from: c1 */
    public void m24780c1(AbstractC0694s abstractC0694s) {
        this.f3513z.remove(abstractC0694s);
        if (this.f3438A == abstractC0694s) {
            this.f3438A = null;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0691p) && this.f3505v.mo11580x((C0691p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5423v()) {
            return this.f3505v.mo11649B(this.f3502t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5423v()) {
            return this.f3505v.mo11647C(this.f3502t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5423v()) {
            return this.f3505v.mo11645D(this.f3502t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5400w()) {
            return this.f3505v.mo11643E(this.f3502t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5400w()) {
            return this.f3505v.mo11640F(this.f3502t0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null && layoutManager.mo5400w()) {
            return this.f3505v.mo11638G(this.f3502t0);
        }
        return 0;
    }

    /* renamed from: d0 */
    public boolean m24778d0(int i, int i2) {
        LayoutManager layoutManager = this.f3505v;
        int i3 = 0;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.f3454J) {
            return false;
        } else {
            boolean mo5423v = layoutManager.mo5423v();
            boolean mo5400w = this.f3505v.mo5400w();
            if (!mo5423v || Math.abs(i) < this.f3486l0) {
                i = 0;
            }
            if (!mo5400w || Math.abs(i2) < this.f3486l0) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            float f = i;
            float f2 = i2;
            if (!dispatchNestedPreFling(f, f2)) {
                boolean z = mo5423v || mo5400w;
                dispatchNestedFling(f, f2, z);
                AbstractC0693r abstractC0693r = this.f3484k0;
                if (abstractC0693r != null && abstractC0693r.mo24094a(i, i2)) {
                    return true;
                }
                if (z) {
                    if (mo5423v) {
                        i3 = 1;
                    }
                    if (mo5400w) {
                        i3 |= 2;
                    }
                    m24720w1(i3, 1);
                    int i4 = this.f3488m0;
                    int max = Math.max(-i4, Math.min(i, i4));
                    int i5 = this.f3488m0;
                    this.f3496q0.m24603b(max, Math.max(-i5, Math.min(i2, i5)));
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: d1 */
    public void m24777d1(AbstractC0695t abstractC0695t) {
        List<AbstractC0695t> list = this.f3506v0;
        if (list != null) {
            list.remove(abstractC0695t);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m22680a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m22679b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m22678c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m22675f(i, i2, i3, i4, iArr);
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
        int size = this.f3511y.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.f3511y.get(i2).mo8192h(canvas, this, this.f3502t0);
        }
        EdgeEffect edgeEffect = this.f3469U;
        boolean z3 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f3493p ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f3469U;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f3470V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f3493p) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3470V;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f3471W;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f3493p ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f3471W;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f3472a0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3493p) {
                f = (-getWidth()) + getPaddingRight();
                i = (-getHeight()) + getPaddingBottom();
            } else {
                f = -getWidth();
                i = -getHeight();
            }
            canvas.translate(f, i);
            EdgeEffect edgeEffect8 = this.f3472a0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if (z || this.f3473b0 == null || this.f3511y.size() <= 0 || !this.f3473b0.mo24278p()) {
            z3 = z;
        }
        if (z3) {
            C1158w.m22594d0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: e0 */
    int m24775e0(AbstractC0675d0 abstractC0675d0) {
        if (abstractC0675d0.hasAnyOfTheFlags(524) || !abstractC0675d0.isBound()) {
            return -1;
        }
        return this.f3487m.m24362e(abstractC0675d0.mPosition);
    }

    /* renamed from: e1 */
    void m24774e1() {
        AbstractC0675d0 abstractC0675d0;
        int m24324g = this.f3489n.m24324g();
        for (int i = 0; i < m24324g; i++) {
            View m24325f = this.f3489n.m24325f(i);
            AbstractC0675d0 m24763i0 = m24763i0(m24325f);
            if (m24763i0 != null && (abstractC0675d0 = m24763i0.mShadowingHolder) != null) {
                View view = abstractC0675d0.itemView;
                int left = m24325f.getLeft();
                int top = m24325f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* renamed from: f0 */
    long m24772f0(AbstractC0675d0 abstractC0675d0) {
        return this.f3503u.hasStableIds() ? abstractC0675d0.getItemId() : abstractC0675d0.mPosition;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View m24660Z0 = this.f3505v.m24660Z0(view, i);
        if (m24660Z0 != null) {
            return m24660Z0;
        }
        boolean z2 = true;
        boolean z3 = this.f3503u != null && this.f3505v != null && !m24718x0() && !this.f3454J;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z3 || !(i == 2 || i == 1)) {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus != null || !z3) {
                view2 = findNextFocus;
            } else {
                m24725v();
                if (m24801T(view) == null) {
                    return null;
                }
                m24723v1();
                view2 = this.f3505v.mo24465S0(view, i, this.f3483k, this.f3502t0);
                m24717x1(false);
            }
        } else {
            if (this.f3505v.mo5400w()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f3434f) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f3505v.mo5423v()) {
                int i3 = (this.f3505v.m24647k0() == 1) ^ (i == 2) ? 66 : 17;
                if (focusFinder.findNextFocus(this, view, i3) != null) {
                    z2 = false;
                }
                if (f3434f) {
                    i = i3;
                }
                z = z2;
            }
            if (z) {
                m24725v();
                if (m24801T(view) == null) {
                    return null;
                }
                m24723v1();
                this.f3505v.mo24465S0(view, i, this.f3483k, this.f3502t0);
                m24717x1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return m24715y0(view, view2, i) ? view2 : super.focusSearch(view, i);
        } else if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        } else {
            m24771f1(view2, null);
            return view;
        }
    }

    /* renamed from: g0 */
    public int m24769g0(View view) {
        AbstractC0675d0 m24760j0 = m24760j0(view);
        if (m24760j0 != null) {
            return m24760j0.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            return layoutManager.mo5406O();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m24807Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            return layoutManager.mo11628P(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m24807Q());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            return layoutManager.mo24468Q(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m24807Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0679h getAdapter() {
        return this.f3503u;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f3505v;
        return layoutManager != null ? layoutManager.m24677R() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        AbstractC0683k abstractC0683k = this.f3441B0;
        return abstractC0683k == null ? super.getChildDrawingOrder(i, i2) : abstractC0683k.mo24190a(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f3493p;
    }

    public C0776q getCompatAccessibilityDelegate() {
        return this.f3439A0;
    }

    public C0684l getEdgeEffectFactory() {
        return this.f3468T;
    }

    public AbstractC0685m getItemAnimator() {
        return this.f3473b0;
    }

    public int getItemDecorationCount() {
        return this.f3511y.size();
    }

    public LayoutManager getLayoutManager() {
        return this.f3505v;
    }

    public int getMaxFlingVelocity() {
        return this.f3488m0;
    }

    public int getMinFlingVelocity() {
        return this.f3486l0;
    }

    public long getNanoTime() {
        if (f3433e) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC0693r getOnFlingListener() {
        return this.f3484k0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3494p0;
    }

    public C0696u getRecycledViewPool() {
        return this.f3483k.m24531i();
    }

    public int getScrollState() {
        return this.f3474c0;
    }

    /* renamed from: h */
    public void m24767h(AbstractC0690o abstractC0690o) {
        m24764i(abstractC0690o, -1);
    }

    /* renamed from: h0 */
    public int m24766h0(View view) {
        AbstractC0675d0 m24760j0 = m24760j0(view);
        if (m24760j0 != null) {
            return m24760j0.getLayoutPosition();
        }
        return -1;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m22671j();
    }

    /* renamed from: i */
    public void m24764i(AbstractC0690o abstractC0690o, int i) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.mo24427r("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f3511y.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f3511y.add(abstractC0690o);
        } else {
            this.f3511y.add(i, abstractC0690o);
        }
        m24839A0();
        requestLayout();
    }

    /* renamed from: i0 */
    public AbstractC0675d0 m24763i0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m24760j0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f3440B;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f3454J;
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1146k
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m22669l();
    }

    /* renamed from: j */
    public void m24761j(AbstractC0692q abstractC0692q) {
        if (this.f3463O == null) {
            this.f3463O = new ArrayList();
        }
        this.f3463O.add(abstractC0692q);
    }

    /* renamed from: j1 */
    void m24759j1() {
        int m24321j = this.f3489n.m24321j();
        for (int i = 0; i < m24321j; i++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i));
            if (!m24760j0.shouldIgnore()) {
                m24760j0.saveOldPosition();
            }
        }
    }

    /* renamed from: k */
    public void m24758k(AbstractC0694s abstractC0694s) {
        this.f3513z.add(abstractC0694s);
    }

    /* renamed from: k1 */
    boolean m24756k1(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        m24725v();
        if (this.f3503u != null) {
            int[] iArr = this.f3449G0;
            iArr[0] = 0;
            iArr[1] = 0;
            m24753l1(i, i2, iArr);
            int[] iArr2 = this.f3449G0;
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
        if (!this.f3511y.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f3449G0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m24824H(i5, i4, i6, i7, this.f3446E0, i3, iArr3);
        int[] iArr4 = this.f3449G0;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.f3479h0;
        int[] iArr5 = this.f3446E0;
        this.f3479h0 = i12 - iArr5[0];
        this.f3480i0 -= iArr5[1];
        int[] iArr6 = this.f3447F0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C1145j.m22681f(motionEvent, C6922o.C6924a.f27527q)) {
                m24798U0(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            m24728u(i, i2);
        }
        if (i5 != 0 || i4 != 0) {
            m24820J(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i5 == 0 && i4 == 0) ? false : true;
    }

    /* renamed from: l */
    public void m24755l(AbstractC0695t abstractC0695t) {
        if (this.f3506v0 == null) {
            this.f3506v0 = new ArrayList();
        }
        this.f3506v0.add(abstractC0695t);
    }

    /* renamed from: l1 */
    void m24753l1(int i, int i2, int[] iArr) {
        m24723v1();
        m24817K0();
        C1050d.m22982a("RV Scroll");
        m24805R(this.f3502t0);
        int mo5325G1 = i != 0 ? this.f3505v.mo5325G1(i, this.f3483k, this.f3502t0) : 0;
        int mo5324I1 = i2 != 0 ? this.f3505v.mo5324I1(i2, this.f3483k, this.f3502t0) : 0;
        C1050d.m22981b();
        m24774e1();
        m24815L0();
        m24717x1(false);
        if (iArr != null) {
            iArr[0] = mo5325G1;
            iArr[1] = mo5324I1;
        }
    }

    /* renamed from: m */
    void m24752m(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2) {
        abstractC0675d0.setIsRecyclable(false);
        if (this.f3473b0.mo24102a(abstractC0675d0, c0688c, c0688c2)) {
            m24806Q0();
        }
    }

    /* renamed from: m1 */
    public void m24750m1(int i) {
        if (this.f3454J) {
            return;
        }
        m24711z1();
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        layoutManager.mo5450H1(i);
        awakenScrollBars();
    }

    /* renamed from: n0 */
    Rect m24748n0(View view) {
        C0691p c0691p = (C0691p) view.getLayoutParams();
        if (!c0691p.f3580c) {
            return c0691p.f3579b;
        }
        if (this.f3502t0.m24607e() && (c0691p.m24568C() || c0691p.m24566E())) {
            return c0691p.f3579b;
        }
        Rect rect = c0691p.f3579b;
        rect.set(0, 0, 0, 0);
        int size = this.f3511y.size();
        for (int i = 0; i < size; i++) {
            this.f3497r.set(0, 0, 0, 0);
            this.f3511y.get(i).mo8193d(this.f3497r, view, this, this.f3502t0);
            int i2 = rect.left;
            Rect rect2 = this.f3497r;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0691p.f3580c = false;
        return rect;
    }

    /* renamed from: o */
    void m24746o(AbstractC0675d0 abstractC0675d0, AbstractC0685m.C0688c c0688c, AbstractC0685m.C0688c c0688c2) {
        m24770g(abstractC0675d0);
        abstractC0675d0.setIsRecyclable(false);
        if (this.f3473b0.mo24100c(abstractC0675d0, c0688c, c0688c2)) {
            m24806Q0();
        }
    }

    /* renamed from: o1 */
    boolean m24744o1(AbstractC0675d0 abstractC0675d0, int i) {
        if (!m24718x0()) {
            C1158w.m22552y0(abstractC0675d0.itemView, i);
            return true;
        }
        abstractC0675d0.mPendingAccessibilityState = i;
        this.f3451H0.add(abstractC0675d0);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3466R = 0;
        boolean z = true;
        this.f3440B = true;
        if (!this.f3448G || isLayoutRequested()) {
            z = false;
        }
        this.f3448G = z;
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.m24690K(this);
        }
        this.f3514z0 = false;
        if (f3433e) {
            ThreadLocal<RunnableC0747g> threadLocal = RunnableC0747g.f3804a;
            RunnableC0747g runnableC0747g = threadLocal.get();
            this.f3498r0 = runnableC0747g;
            if (runnableC0747g == null) {
                this.f3498r0 = new RunnableC0747g();
                Display m22559v = C1158w.m22559v(this);
                float f = 60.0f;
                if (!isInEditMode() && m22559v != null) {
                    float refreshRate = m22559v.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f = refreshRate;
                    }
                }
                RunnableC0747g runnableC0747g2 = this.f3498r0;
                runnableC0747g2.f3808e = 1.0E9f / f;
                threadLocal.set(runnableC0747g2);
            }
            this.f3498r0.m24234a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC0747g runnableC0747g;
        super.onDetachedFromWindow();
        AbstractC0685m abstractC0685m = this.f3473b0;
        if (abstractC0685m != null) {
            abstractC0685m.mo24279k();
        }
        m24711z1();
        this.f3440B = false;
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager != null) {
            layoutManager.m24687L(this, this.f3483k);
        }
        this.f3451H0.clear();
        removeCallbacks(this.f3453I0);
        this.f3491o.m24064j();
        if (!f3433e || (runnableC0747g = this.f3498r0) == null) {
            return;
        }
        runnableC0747g.m24225j(this);
        this.f3498r0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f3511y.size();
        for (int i = 0; i < size; i++) {
            this.f3511y.get(i).mo10697f(canvas, this, this.f3502t0);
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
        if (this.f3505v != null && !this.f3454J && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.f3505v.mo5400w() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f3505v.mo5423v()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        m24833C0((int) (f2 * this.f3490n0), (int) (f * this.f3492o0), motionEvent, 1);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                m24833C0((int) (f2 * this.f3490n0), (int) (f * this.f3492o0), motionEvent, 1);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f3505v.mo5400w()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        m24833C0((int) (f2 * this.f3490n0), (int) (f * this.f3492o0), motionEvent, 1);
                    } else if (this.f3505v.mo5423v()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        m24833C0((int) (f2 * this.f3490n0), (int) (f * this.f3492o0), motionEvent, 1);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                m24833C0((int) (f2 * this.f3490n0), (int) (f * this.f3492o0), motionEvent, 1);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f3454J) {
            return false;
        }
        this.f3438A = null;
        if (m24797V(motionEvent)) {
            m24737r();
            return true;
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            return false;
        }
        boolean mo5423v = layoutManager.mo5423v();
        boolean mo5400w = this.f3505v.mo5400w();
        if (this.f3476e0 == null) {
            this.f3476e0 = VelocityTracker.obtain();
        }
        this.f3476e0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f3456K) {
                this.f3456K = false;
            }
            this.f3475d0 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f3479h0 = x;
            this.f3477f0 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f3480i0 = y;
            this.f3478g0 = y;
            if (this.f3474c0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m24714y1(1);
            }
            int[] iArr = this.f3447F0;
            iArr[1] = 0;
            iArr[0] = 0;
            if (mo5400w) {
                boolean z2 = mo5423v ? 1 : 0;
                char c = mo5423v ? 1 : 0;
                mo5423v = z2 | true;
            }
            int i = mo5423v ? 1 : 0;
            int i2 = mo5423v ? 1 : 0;
            m24720w1(i, 0);
        } else if (actionMasked == 1) {
            this.f3476e0.clear();
            m24714y1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3475d0);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3475d0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f3474c0 != 1) {
                int i3 = x2 - this.f3477f0;
                int i4 = y2 - this.f3478g0;
                if (!mo5423v || Math.abs(i3) <= this.f3482j0) {
                    z = false;
                } else {
                    this.f3479h0 = x2;
                    z = true;
                }
                if (mo5400w && Math.abs(i4) > this.f3482j0) {
                    this.f3480i0 = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m24737r();
        } else if (actionMasked == 5) {
            this.f3475d0 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3479h0 = x3;
            this.f3477f0 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3480i0 = y3;
            this.f3478g0 = y3;
        } else if (actionMasked == 6) {
            m24811N0(motionEvent);
        }
        return this.f3474c0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C1050d.m22982a("RV OnLayout");
        m24834C();
        C1050d.m22981b();
        this.f3448G = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            m24719x(i, i2);
            return;
        }
        boolean z = false;
        if (layoutManager.mo24418z0()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f3505v.m24650i1(this.f3483k, this.f3502t0, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.f3455J0 = z;
            if (z || this.f3503u == null) {
                return;
            }
            if (this.f3502t0.f3540e == 1) {
                m24832D();
            }
            this.f3505v.m24686L1(i, i2);
            this.f3502t0.f3545j = true;
            m24830E();
            this.f3505v.m24681O1(i, i2);
            if (this.f3505v.mo24676R1()) {
                this.f3505v.m24686L1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f3502t0.f3545j = true;
                m24830E();
                this.f3505v.m24681O1(i, i2);
            }
            this.f3457K0 = getMeasuredWidth();
            this.f3459L0 = getMeasuredHeight();
        } else if (this.f3442C) {
            this.f3505v.m24650i1(this.f3483k, this.f3502t0, i, i2);
        } else {
            if (this.f3460M) {
                m24723v1();
                m24817K0();
                m24802S0();
                m24815L0();
                C0669a0 c0669a0 = this.f3502t0;
                if (c0669a0.f3547l) {
                    c0669a0.f3543h = true;
                } else {
                    this.f3487m.m24357j();
                    this.f3502t0.f3543h = false;
                }
                this.f3460M = false;
                m24717x1(false);
            } else if (this.f3502t0.f3547l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0679h abstractC0679h = this.f3503u;
            if (abstractC0679h != null) {
                this.f3502t0.f3541f = abstractC0679h.getItemCount();
            } else {
                this.f3502t0.f3541f = 0;
            }
            m24723v1();
            this.f3505v.m24650i1(this.f3483k, this.f3502t0, i, i2);
            m24717x1(false);
            this.f3502t0.f3543h = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m24718x0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0701y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0701y c0701y = (C0701y) parcelable;
        this.f3485l = c0701y;
        super.onRestoreInstanceState(c0701y.m22495n());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0701y c0701y = new C0701y(super.onSaveInstanceState());
        C0701y c0701y2 = this.f3485l;
        if (c0701y2 != null) {
            c0701y.m24510C(c0701y2);
        } else {
            LayoutManager layoutManager = this.f3505v;
            c0701y.f3598c = layoutManager != null ? layoutManager.mo11592m1() : null;
        }
        return c0701y;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        m24724v0();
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
        if (this.f3454J || this.f3456K) {
            return false;
        }
        if (m24816L(motionEvent)) {
            m24737r();
            return true;
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            return false;
        }
        boolean mo5423v = layoutManager.mo5423v();
        boolean mo5400w = this.f3505v.mo5400w();
        if (this.f3476e0 == null) {
            this.f3476e0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f3447F0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f3447F0;
        obtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.f3475d0 = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f3479h0 = x;
            this.f3477f0 = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f3480i0 = y;
            this.f3478g0 = y;
            if (mo5400w) {
                boolean z3 = mo5423v ? 1 : 0;
                char c = mo5423v ? 1 : 0;
                mo5423v = z3 | true;
            }
            int i = mo5423v ? 1 : 0;
            int i2 = mo5423v ? 1 : 0;
            m24720w1(i, 0);
        } else if (actionMasked == 1) {
            this.f3476e0.addMovement(obtain);
            this.f3476e0.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f3488m0);
            float f = mo5423v ? -this.f3476e0.getXVelocity(this.f3475d0) : 0.0f;
            float f2 = mo5400w ? -this.f3476e0.getYVelocity(this.f3475d0) : 0.0f;
            if ((f == 0.0f && f2 == 0.0f) || !m24778d0((int) f, (int) f2)) {
                setScrollState(0);
            }
            m24765h1();
            z2 = true;
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3475d0);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3475d0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            int i3 = this.f3479h0 - x2;
            int i4 = this.f3480i0 - y2;
            if (this.f3474c0 != 1) {
                if (mo5423v) {
                    int i5 = this.f3482j0;
                    i3 = i3 > 0 ? Math.max(0, i3 - i5) : Math.min(0, i3 + i5);
                    if (i3 != 0) {
                        z = true;
                        if (mo5400w) {
                            int i6 = this.f3482j0;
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
                if (mo5400w) {
                }
                if (z) {
                }
            }
            int i7 = i3;
            int i8 = i4;
            if (this.f3474c0 == 1) {
                int[] iArr3 = this.f3449G0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (m24826G(mo5423v ? i7 : 0, mo5400w ? i8 : 0, iArr3, this.f3446E0, 0)) {
                    int[] iArr4 = this.f3449G0;
                    i7 -= iArr4[0];
                    i8 -= iArr4[1];
                    int[] iArr5 = this.f3447F0;
                    int i9 = iArr5[0];
                    int[] iArr6 = this.f3446E0;
                    iArr5[0] = i9 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i10 = i8;
                int[] iArr7 = this.f3446E0;
                this.f3479h0 = x2 - iArr7[0];
                this.f3480i0 = y2 - iArr7[1];
                if (m24756k1(mo5423v ? i7 : 0, mo5400w ? i10 : 0, motionEvent, 0)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                RunnableC0747g runnableC0747g = this.f3498r0;
                if (runnableC0747g != null && (i7 != 0 || i10 != 0)) {
                    runnableC0747g.m24229f(this, i7, i10);
                }
            }
        } else if (actionMasked == 3) {
            m24737r();
        } else if (actionMasked == 5) {
            this.f3475d0 = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f3479h0 = x3;
            this.f3477f0 = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f3480i0 = y3;
            this.f3478g0 = y3;
        } else if (actionMasked == 6) {
            m24811N0(motionEvent);
        }
        if (!z2) {
            this.f3476e0.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    /* renamed from: p */
    void m24743p(String str) {
        if (m24718x0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m24807Q());
        } else if (this.f3467S <= 0) {
        } else {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m24807Q()));
        }
    }

    /* renamed from: p0 */
    public boolean m24742p0() {
        return !this.f3448G || this.f3464P || this.f3487m.m24351p();
    }

    /* renamed from: p1 */
    boolean m24741p1(AccessibilityEvent accessibilityEvent) {
        int i = 0;
        if (m24718x0()) {
            int m22801a = accessibilityEvent != null ? C1123b.m22801a(accessibilityEvent) : 0;
            if (m22801a != 0) {
                i = m22801a;
            }
            this.f3458L |= i;
            return true;
        }
        return false;
    }

    /* renamed from: q */
    boolean m24740q(AbstractC0675d0 abstractC0675d0) {
        AbstractC0685m abstractC0685m = this.f3473b0;
        return abstractC0685m == null || abstractC0685m.mo24281g(abstractC0675d0, abstractC0675d0.getUnmodifiedPayloads());
    }

    /* renamed from: q1 */
    public void m24738q1(int i, int i2) {
        m24735r1(i, i2, null);
    }

    /* renamed from: r0 */
    void m24736r0() {
        this.f3487m = new C0715a(new C0677f());
    }

    /* renamed from: r1 */
    public void m24735r1(int i, int i2, Interpolator interpolator) {
        m24732s1(i, i2, interpolator, Integer.MIN_VALUE);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        AbstractC0675d0 m24760j0 = m24760j0(view);
        if (m24760j0 != null) {
            if (m24760j0.isTmpDetached()) {
                m24760j0.clearTmpDetachFlag();
            } else if (!m24760j0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + m24760j0 + m24807Q());
            }
        }
        view.clearAnimation();
        m24840A(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f3505v.m24646k1(this, this.f3502t0, view, view2) && view2 != null) {
            m24771f1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f3505v.m24706B1(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f3513z.size();
        for (int i = 0; i < size; i++) {
            this.f3513z.get(i).mo13815x839c8bb2(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3450H != 0 || this.f3454J) {
            this.f3452I = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s1 */
    public void m24732s1(int i, int i2, Interpolator interpolator, int i3) {
        m24729t1(i, i2, interpolator, i3, false);
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3454J) {
        } else {
            boolean mo5423v = layoutManager.mo5423v();
            boolean mo5400w = this.f3505v.mo5400w();
            if (!mo5423v && !mo5400w) {
                return;
            }
            if (!mo5423v) {
                i = 0;
            }
            if (!mo5400w) {
                i2 = 0;
            }
            m24756k1(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m24741p1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C0776q c0776q) {
        this.f3439A0 = c0776q;
        C1158w.m22574n0(this, c0776q);
    }

    public void setAdapter(AbstractC0679h abstractC0679h) {
        setLayoutFrozen(false);
        m24747n1(abstractC0679h, false, true);
        m24800T0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(AbstractC0683k abstractC0683k) {
        if (abstractC0683k == this.f3441B0) {
            return;
        }
        this.f3441B0 = abstractC0683k;
        setChildrenDrawingOrderEnabled(abstractC0683k != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f3493p) {
            m24724v0();
        }
        this.f3493p = z;
        super.setClipToPadding(z);
        if (this.f3448G) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C0684l c0684l) {
        C1089h.m22896c(c0684l);
        this.f3468T = c0684l;
        m24724v0();
    }

    public void setHasFixedSize(boolean z) {
        this.f3442C = z;
    }

    public void setItemAnimator(AbstractC0685m abstractC0685m) {
        AbstractC0685m abstractC0685m2 = this.f3473b0;
        if (abstractC0685m2 != null) {
            abstractC0685m2.mo24279k();
            this.f3473b0.m24576w(null);
        }
        this.f3473b0 = abstractC0685m;
        if (abstractC0685m != null) {
            abstractC0685m.m24576w(this.f3512y0);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.f3483k.m24546G(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        if (layoutManager == this.f3505v) {
            return;
        }
        m24711z1();
        if (this.f3505v != null) {
            AbstractC0685m abstractC0685m = this.f3473b0;
            if (abstractC0685m != null) {
                abstractC0685m.mo24279k();
            }
            this.f3505v.m24622u1(this.f3483k);
            this.f3505v.m24620v1(this.f3483k);
            this.f3483k.m24537c();
            if (this.f3440B) {
                this.f3505v.m24687L(this, this.f3483k);
            }
            this.f3505v.m24680P1(null);
            this.f3505v = null;
        } else {
            this.f3483k.m24537c();
        }
        this.f3489n.m24316o();
        this.f3505v = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.f3516b != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f3516b.m24807Q());
            }
            layoutManager.m24680P1(this);
            if (this.f3440B) {
                this.f3505v.m24690K(this);
            }
        }
        this.f3483k.m24542K();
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
        getScrollingChildHelper().m22668m(z);
    }

    public void setOnFlingListener(AbstractC0693r abstractC0693r) {
        this.f3484k0 = abstractC0693r;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0695t abstractC0695t) {
        this.f3504u0 = abstractC0695t;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f3494p0 = z;
    }

    public void setRecycledViewPool(C0696u c0696u) {
        this.f3483k.m24548E(c0696u);
    }

    @Deprecated
    public void setRecyclerListener(AbstractC0699w abstractC0699w) {
        this.f3507w = abstractC0699w;
    }

    void setScrollState(int i) {
        if (i == this.f3474c0) {
            return;
        }
        this.f3474c0 = i;
        if (i != 2) {
            m24838A1();
        }
        m24822I(i);
    }

    public void setScrollingTouchSlop(int i) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.f3482j0 = scaledTouchSlop;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f3482j0 = scaledTouchSlop;
    }

    public void setViewCacheExtension(AbstractC0671b0 abstractC0671b0) {
        this.f3483k.m24547F(abstractC0671b0);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m22666o(i);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1146k
    public void stopNestedScroll() {
        getScrollingChildHelper().m22664q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.f3454J) {
            m24743p("Do not suppressLayout in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f3454J = true;
                this.f3456K = true;
                m24711z1();
                return;
            }
            this.f3454J = false;
            if (this.f3452I && this.f3505v != null && this.f3503u != null) {
                requestLayout();
            }
            this.f3452I = false;
        }
    }

    /* renamed from: t */
    void m24731t() {
        int m24321j = this.f3489n.m24321j();
        for (int i = 0; i < m24321j; i++) {
            AbstractC0675d0 m24760j0 = m24760j0(this.f3489n.m24322i(i));
            if (!m24760j0.shouldIgnore()) {
                m24760j0.clearOldPosition();
            }
        }
        this.f3483k.m24536d();
    }

    /* renamed from: t1 */
    void m24729t1(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.f3454J) {
        } else {
            int i4 = 0;
            if (!layoutManager.mo5423v()) {
                i = 0;
            }
            if (!this.f3505v.mo5400w()) {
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
                m24720w1(i4, 1);
            }
            this.f3496q0.m24600e(i, i2, i3, interpolator);
        }
    }

    /* renamed from: u */
    void m24728u(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.f3469U;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.f3469U.onRelease();
            z = this.f3469U.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3471W;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f3471W.onRelease();
            z |= this.f3471W.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3470V;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f3470V.onRelease();
            z |= this.f3470V.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3472a0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f3472a0.onRelease();
            z |= this.f3472a0.isFinished();
        }
        if (z) {
            C1158w.m22594d0(this);
        }
    }

    /* renamed from: u0 */
    void m24727u0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C0742f(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C1273b.f6098a), resources.getDimensionPixelSize(C1273b.f6100c), resources.getDimensionPixelOffset(C1273b.f6099b));
            return;
        }
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m24807Q());
    }

    /* renamed from: u1 */
    public void m24726u1(int i) {
        if (this.f3454J) {
            return;
        }
        LayoutManager layoutManager = this.f3505v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.mo5448T1(this, this.f3502t0, i);
        }
    }

    /* renamed from: v */
    void m24725v() {
        if (!this.f3448G || this.f3464P) {
            C1050d.m22982a("RV FullInvalidate");
            m24834C();
            C1050d.m22981b();
        } else if (!this.f3487m.m24351p()) {
        } else {
            if (this.f3487m.m24352o(4) && !this.f3487m.m24352o(11)) {
                C1050d.m22982a("RV PartialInvalidate");
                m24723v1();
                m24817K0();
                this.f3487m.m24344w();
                if (!this.f3452I) {
                    if (m24739q0()) {
                        m24834C();
                    } else {
                        this.f3487m.m24358i();
                    }
                }
                m24717x1(true);
                m24815L0();
            } else if (!this.f3487m.m24351p()) {
                return;
            } else {
                C1050d.m22982a("RV FullInvalidate");
                m24834C();
            }
            C1050d.m22981b();
        }
    }

    /* renamed from: v0 */
    void m24724v0() {
        this.f3472a0 = null;
        this.f3470V = null;
        this.f3471W = null;
        this.f3469U = null;
    }

    /* renamed from: v1 */
    void m24723v1() {
        int i = this.f3450H + 1;
        this.f3450H = i;
        if (i != 1 || this.f3454J) {
            return;
        }
        this.f3452I = false;
    }

    /* renamed from: w0 */
    boolean m24721w0() {
        AccessibilityManager accessibilityManager = this.f3462N;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: w1 */
    public boolean m24720w1(int i, int i2) {
        return getScrollingChildHelper().m22665p(i, i2);
    }

    /* renamed from: x */
    void m24719x(int i, int i2) {
        setMeasuredDimension(LayoutManager.m24615y(i, getPaddingLeft() + getPaddingRight(), C1158w.m22640D(this)), LayoutManager.m24615y(i2, getPaddingTop() + getPaddingBottom(), C1158w.m22642C(this)));
    }

    /* renamed from: x0 */
    public boolean m24718x0() {
        return this.f3466R > 0;
    }

    /* renamed from: x1 */
    void m24717x1(boolean z) {
        if (this.f3450H < 1) {
            this.f3450H = 1;
        }
        if (!z && !this.f3454J) {
            this.f3452I = false;
        }
        if (this.f3450H == 1) {
            if (z && this.f3452I && !this.f3454J && this.f3505v != null && this.f3503u != null) {
                m24834C();
            }
            if (!this.f3454J) {
                this.f3452I = false;
            }
        }
        this.f3450H--;
    }

    /* renamed from: y1 */
    public void m24714y1(int i) {
        getScrollingChildHelper().m22663r(i);
    }

    /* renamed from: z */
    void m24713z(View view) {
        AbstractC0675d0 m24760j0 = m24760j0(view);
        m24821I0(view);
        AbstractC0679h abstractC0679h = this.f3503u;
        if (abstractC0679h != null && m24760j0 != null) {
            abstractC0679h.onViewAttachedToWindow(m24760j0);
        }
        List<AbstractC0692q> list = this.f3463O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3463O.get(size).mo5313b(view);
            }
        }
    }

    /* renamed from: z0 */
    void m24712z0(int i) {
        if (this.f3505v == null) {
            return;
        }
        setScrollState(2);
        this.f3505v.mo5450H1(i);
        awakenScrollBars();
    }

    /* renamed from: z1 */
    public void m24711z1() {
        setScrollState(0);
        m24838A1();
    }
}
