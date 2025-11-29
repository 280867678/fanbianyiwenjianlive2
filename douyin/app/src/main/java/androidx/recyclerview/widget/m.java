package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ItemTouchHelper.java */
/* loaded from: classes.dex */
public class m extends RecyclerView.l implements RecyclerView.n {
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 4;
    public static final int H = 8;
    public static final int I = 16;
    public static final int J = 32;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 2;
    public static final int O = 4;
    public static final int P = 8;
    private static final String Q = "ItemTouchHelper";
    private static final boolean R = false;
    private static final int S = -1;
    static final int T = 8;
    private static final int U = 255;
    static final int V = 65280;
    static final int W = 16711680;
    private static final int X = 1000;
    private g A;
    private Rect C;
    private long D;

    /* renamed from: d  reason: collision with root package name */
    float f1741d;
    float e;
    private float f;
    private float g;
    float h;
    float i;
    private float j;
    private float k;
    @NonNull
    f m;
    int o;
    private int q;
    RecyclerView r;
    VelocityTracker t;
    private List<RecyclerView.a0> u;
    private List<Integer> v;
    androidx.core.view.g z;

    /* renamed from: a  reason: collision with root package name */
    final List<View> f1738a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final float[] f1739b = new float[2];

    /* renamed from: c  reason: collision with root package name */
    RecyclerView.a0 f1740c = null;
    int l = -1;
    private int n = 0;
    @VisibleForTesting
    List<h> p = new ArrayList();
    final Runnable s = new a();
    private RecyclerView.j w = null;
    View x = null;
    int y = -1;
    private final RecyclerView.p B = new b();

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = m.this;
            if (mVar.f1740c != null && mVar.c()) {
                m mVar2 = m.this;
                RecyclerView.a0 a0Var = mVar2.f1740c;
                if (a0Var != null) {
                    mVar2.a(a0Var);
                }
                m mVar3 = m.this;
                mVar3.r.removeCallbacks(mVar3.s);
                ViewCompat.a(m.this.r, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class c extends h {
        final /* synthetic */ int C0;
        final /* synthetic */ RecyclerView.a0 D0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.a0 a0Var, int i, int i2, float f, float f2, float f3, float f4, int i3, RecyclerView.a0 a0Var2) {
            super(a0Var, i, i2, f, f2, f3, f4);
            this.C0 = i3;
            this.D0 = a0Var2;
        }

        @Override // androidx.recyclerview.widget.m.h, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.z0) {
                if (this.C0 <= 0) {
                    m mVar = m.this;
                    mVar.m.a(mVar.r, this.D0);
                } else {
                    m.this.f1738a.add(this.D0.itemView);
                    this.w0 = true;
                    int i = this.C0;
                    if (i > 0) {
                        m.this.a(this, i);
                    }
                }
                m mVar2 = m.this;
                View view = mVar2.x;
                View view2 = this.D0.itemView;
                if (view == view2) {
                    mVar2.a(view2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        final /* synthetic */ h o0;
        final /* synthetic */ int p0;

        d(h hVar, int i) {
            this.o0 = hVar;
            this.p0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = m.this.r;
            if (recyclerView != null && recyclerView.isAttachedToWindow()) {
                h hVar = this.o0;
                if (!hVar.z0 && hVar.s0.getAbsoluteAdapterPosition() != -1) {
                    RecyclerView.ItemAnimator itemAnimator = m.this.r.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.a((RecyclerView.ItemAnimator.a) null)) && !m.this.a()) {
                        m.this.m.b(this.o0.s0, this.p0);
                    } else {
                        m.this.r.post(this);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class e implements RecyclerView.j {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public int a(int i, int i2) {
            m mVar = m.this;
            View view = mVar.x;
            if (view == null) {
                return i2;
            }
            int i3 = mVar.y;
            if (i3 == -1) {
                i3 = mVar.r.indexOfChild(view);
                m.this.y = i3;
            }
            return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: b  reason: collision with root package name */
        public static final int f1744b = 200;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1745c = 250;

        /* renamed from: d  reason: collision with root package name */
        static final int f1746d = 3158064;
        private static final int e = 789516;
        private static final Interpolator f = new a();
        private static final Interpolator g = new b();
        private static final long h = 2000;

        /* renamed from: a  reason: collision with root package name */
        private int f1747a = -1;

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        }

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        }

        public static int b(int i, int i2) {
            int i3;
            int i4 = i & e;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & e) << 2;
            }
            return i5 | i3;
        }

        public static int c(int i, int i2) {
            return i2 << (i * 8);
        }

        @NonNull
        public static n d() {
            return o.f1748a;
        }

        public float a(float f2) {
            return f2;
        }

        public float a(@NonNull RecyclerView.a0 a0Var) {
            return 0.5f;
        }

        public int a() {
            return 0;
        }

        public int a(int i, int i2) {
            int i3;
            int i4 = i & f1746d;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & f1746d) >> 2;
            }
            return i5 | i3;
        }

        public RecyclerView.a0 a(@NonNull RecyclerView.a0 a0Var, @NonNull List<RecyclerView.a0> list, int i, int i2) {
            int i3;
            int bottom;
            int top2;
            int abs;
            int left;
            int abs2;
            int right;
            int width = i + a0Var.itemView.getWidth();
            int height = i2 + a0Var.itemView.getHeight();
            int left2 = i - a0Var.itemView.getLeft();
            int top3 = i2 - a0Var.itemView.getTop();
            int size = list.size();
            RecyclerView.a0 a0Var2 = null;
            int i4 = -1;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.a0 a0Var3 = list.get(i5);
                if (left2 <= 0 || (right = a0Var3.itemView.getRight() - width) >= 0 || a0Var3.itemView.getRight() <= a0Var.itemView.getRight() || (i3 = Math.abs(right)) <= i4) {
                    i3 = i4;
                } else {
                    a0Var2 = a0Var3;
                }
                if (left2 < 0 && (left = a0Var3.itemView.getLeft() - i) > 0 && a0Var3.itemView.getLeft() < a0Var.itemView.getLeft() && (abs2 = Math.abs(left)) > i3) {
                    i3 = abs2;
                    a0Var2 = a0Var3;
                }
                if (top3 < 0 && (top2 = a0Var3.itemView.getTop() - i2) > 0 && a0Var3.itemView.getTop() < a0Var.itemView.getTop() && (abs = Math.abs(top2)) > i3) {
                    i3 = abs;
                    a0Var2 = a0Var3;
                }
                if (top3 <= 0 || (bottom = a0Var3.itemView.getBottom() - height) >= 0 || a0Var3.itemView.getBottom() <= a0Var.itemView.getBottom() || (i4 = Math.abs(bottom)) <= i3) {
                    i4 = i3;
                } else {
                    a0Var2 = a0Var3;
                }
            }
            return a0Var2;
        }

        public boolean a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2) {
            return true;
        }

        public float b(float f2) {
            return f2;
        }

        public float b(@NonNull RecyclerView.a0 a0Var) {
            return 0.5f;
        }

        final int b(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return a(c(recyclerView, a0Var), ViewCompat.y(recyclerView));
        }

        public abstract void b(@NonNull RecyclerView.a0 a0Var, int i);

        public boolean b() {
            return true;
        }

        public abstract boolean b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2);

        public abstract int c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var);

        public boolean c() {
            return true;
        }

        boolean e(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return (b(recyclerView, a0Var) & 65280) != 0;
        }

        public static int d(int i, int i2) {
            int c2 = c(0, i2 | i);
            return c(2, i) | c(1, i2) | c2;
        }

        void b(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var, List<h> list, int i, float f2, float f3) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                h hVar = list.get(i2);
                int save = canvas.save();
                b(canvas, recyclerView, hVar.s0, hVar.x0, hVar.y0, hVar.t0, false);
                canvas.restoreToCount(save);
            }
            if (a0Var != null) {
                int save2 = canvas.save();
                b(canvas, recyclerView, a0Var, f2, f3, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                h hVar2 = list.get(i3);
                if (hVar2.A0 && !hVar2.w0) {
                    list.remove(i3);
                } else if (!hVar2.A0) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        boolean d(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return (b(recyclerView, a0Var) & m.W) != 0;
        }

        public void b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.a0 a0Var, float f2, float f3, int i, boolean z) {
            o.f1748a.a(canvas, recyclerView, a0Var.itemView, f2, f3, i, z);
        }

        public void a(@Nullable RecyclerView.a0 a0Var, int i) {
            if (a0Var != null) {
                o.f1748a.b(a0Var.itemView);
            }
        }

        private int a(RecyclerView recyclerView) {
            if (this.f1747a == -1) {
                this.f1747a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f1747a;
        }

        public void a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, int i, @NonNull RecyclerView.a0 a0Var2, int i2, int i3, int i4) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof j) {
                ((j) layoutManager).prepareForDrop(a0Var.itemView, a0Var2.itemView, i3, i4);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(a0Var2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedRight(a0Var2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(a0Var2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedBottom(a0Var2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
        }

        void a(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var, List<h> list, int i, float f2, float f3) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                h hVar = list.get(i2);
                hVar.c();
                int save = canvas.save();
                a(canvas, recyclerView, hVar.s0, hVar.x0, hVar.y0, hVar.t0, false);
                canvas.restoreToCount(save);
            }
            if (a0Var != null) {
                int save2 = canvas.save();
                a(canvas, recyclerView, a0Var, f2, f3, i, true);
                canvas.restoreToCount(save2);
            }
        }

        public void a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            o.f1748a.a(a0Var.itemView);
        }

        public void a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, float f2, float f3, int i, boolean z) {
            o.f1748a.b(canvas, recyclerView, a0Var.itemView, f2, f3, i, z);
        }

        public long a(@NonNull RecyclerView recyclerView, int i, float f2, float f3) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            if (i == 8) {
                return itemAnimator.e();
            }
            return itemAnimator.f();
        }

        public int a(@NonNull RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f2 = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * a(recyclerView) * g.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= 2000) {
                f2 = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * f.getInterpolation(f2));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public class g extends GestureDetector.SimpleOnGestureListener {
        private boolean o0 = true;

        g() {
        }

        void a() {
            this.o0 = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View b2;
            RecyclerView.a0 childViewHolder;
            if (this.o0 && (b2 = m.this.b(motionEvent)) != null && (childViewHolder = m.this.r.getChildViewHolder(b2)) != null) {
                m mVar = m.this;
                if (mVar.m.d(mVar.r, childViewHolder)) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = m.this.l;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        m mVar2 = m.this;
                        mVar2.f1741d = x;
                        mVar2.e = y;
                        mVar2.i = 0.0f;
                        mVar2.h = 0.0f;
                        if (mVar2.m.c()) {
                            m.this.a(childViewHolder, 2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class h implements Animator.AnimatorListener {
        private float B0;
        final float o0;
        final float p0;
        final float q0;
        final float r0;
        final RecyclerView.a0 s0;
        final int t0;
        final int v0;
        boolean w0;
        float x0;
        float y0;
        boolean z0 = false;
        boolean A0 = false;
        @VisibleForTesting
        final ValueAnimator u0 = ValueAnimator.ofFloat(0.0f, 1.0f);

        /* compiled from: ItemTouchHelper.java */
        /* loaded from: classes.dex */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.this.a(valueAnimator.getAnimatedFraction());
            }
        }

        h(RecyclerView.a0 a0Var, int i, int i2, float f, float f2, float f3, float f4) {
            this.t0 = i2;
            this.v0 = i;
            this.s0 = a0Var;
            this.o0 = f;
            this.p0 = f2;
            this.q0 = f3;
            this.r0 = f4;
            this.u0.addUpdateListener(new a());
            this.u0.setTarget(a0Var.itemView);
            this.u0.addListener(this);
            a(0.0f);
        }

        public void a(long j) {
            this.u0.setDuration(j);
        }

        public void b() {
            this.s0.setIsRecyclable(false);
            this.u0.start();
        }

        public void c() {
            float f = this.o0;
            float f2 = this.q0;
            if (f == f2) {
                this.x0 = this.s0.itemView.getTranslationX();
            } else {
                this.x0 = f + (this.B0 * (f2 - f));
            }
            float f3 = this.p0;
            float f4 = this.r0;
            if (f3 == f4) {
                this.y0 = this.s0.itemView.getTranslationY();
            } else {
                this.y0 = f3 + (this.B0 * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.A0) {
                this.s0.setIsRecyclable(true);
            }
            this.A0 = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public void a() {
            this.u0.cancel();
        }

        public void a(float f) {
            this.B0 = f;
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public static abstract class i extends f {
        private int i;
        private int j;

        public i(int i, int i2) {
            this.i = i2;
            this.j = i;
        }

        public void a(int i) {
            this.j = i;
        }

        public void b(int i) {
            this.i = i;
        }

        @Override // androidx.recyclerview.widget.m.f
        public int c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return f.d(f(recyclerView, a0Var), g(recyclerView, a0Var));
        }

        public int f(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return this.j;
        }

        public int g(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return this.i;
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    public interface j {
        void prepareForDrop(@NonNull View view, @NonNull View view2, int i, int i2);
    }

    public m(@NonNull f fVar) {
        this.m = fVar;
    }

    private static boolean a(View view, float f2, float f3, float f4, float f5) {
        return f2 >= f4 && f2 <= f4 + ((float) view.getWidth()) && f3 >= f5 && f3 <= f5 + ((float) view.getHeight());
    }

    private List<RecyclerView.a0> d(RecyclerView.a0 a0Var) {
        RecyclerView.a0 a0Var2 = a0Var;
        List<RecyclerView.a0> list = this.u;
        if (list == null) {
            this.u = new ArrayList();
            this.v = new ArrayList();
        } else {
            list.clear();
            this.v.clear();
        }
        int a2 = this.m.a();
        int round = Math.round(this.j + this.h) - a2;
        int round2 = Math.round(this.k + this.i) - a2;
        int i2 = a2 * 2;
        int width = a0Var2.itemView.getWidth() + round + i2;
        int height = a0Var2.itemView.getHeight() + round2 + i2;
        int i3 = (round + width) / 2;
        int i4 = (round2 + height) / 2;
        RecyclerView.m layoutManager = this.r.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = layoutManager.getChildAt(i5);
            if (childAt != a0Var2.itemView && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                RecyclerView.a0 childViewHolder = this.r.getChildViewHolder(childAt);
                if (this.m.a(this.r, this.f1740c, childViewHolder)) {
                    int abs = Math.abs(i3 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int abs2 = Math.abs(i4 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i6 = (abs * abs) + (abs2 * abs2);
                    int size = this.u.size();
                    int i7 = 0;
                    for (int i8 = 0; i8 < size && i6 > this.v.get(i8).intValue(); i8++) {
                        i7++;
                    }
                    this.u.add(i7, childViewHolder);
                    this.v.add(i7, Integer.valueOf(i6));
                }
            }
            i5++;
            a0Var2 = a0Var;
        }
        return this.u;
    }

    private void e() {
        this.r.removeItemDecoration(this);
        this.r.removeOnItemTouchListener(this.B);
        this.r.removeOnChildAttachStateChangeListener(this);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            h hVar = this.p.get(0);
            hVar.a();
            this.m.a(this.r, hVar.s0);
        }
        this.p.clear();
        this.x = null;
        this.y = -1;
        f();
        i();
    }

    private void f() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.t = null;
        }
    }

    private void g() {
        this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
        this.r.addItemDecoration(this);
        this.r.addOnItemTouchListener(this.B);
        this.r.addOnChildAttachStateChangeListener(this);
        h();
    }

    private void h() {
        this.A = new g();
        this.z = new androidx.core.view.g(this.r.getContext(), this.A);
    }

    private void i() {
        g gVar = this.A;
        if (gVar != null) {
            gVar.a();
            this.A = null;
        }
        if (this.z != null) {
            this.z = null;
        }
    }

    void b() {
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.t = VelocityTracker.obtain();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
        if (r1 > 0) goto L_0x00c9;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean c() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.m.c():boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onChildViewAttachedToWindow(@NonNull View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onChildViewDetachedFromWindow(@NonNull View view) {
        a(view);
        RecyclerView.a0 childViewHolder = this.r.getChildViewHolder(view);
        if (childViewHolder != null) {
            RecyclerView.a0 a0Var = this.f1740c;
            if (a0Var == null || childViewHolder != a0Var) {
                a(childViewHolder, false);
                if (this.f1738a.remove(childViewHolder.itemView)) {
                    this.m.a(this.r, childViewHolder);
                    return;
                }
                return;
            }
            a((RecyclerView.a0) null, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        float f2;
        float f3;
        this.y = -1;
        if (this.f1740c != null) {
            a(this.f1739b);
            float[] fArr = this.f1739b;
            f3 = fArr[0];
            f2 = fArr[1];
        } else {
            f3 = 0.0f;
            f2 = 0.0f;
        }
        this.m.a(canvas, recyclerView, this.f1740c, this.p, this.n, f3, f2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        float f2;
        float f3;
        if (this.f1740c != null) {
            a(this.f1739b);
            float[] fArr = this.f1739b;
            f3 = fArr[0];
            f2 = fArr[1];
        } else {
            f3 = 0.0f;
            f2 = 0.0f;
        }
        this.m.b(canvas, recyclerView, this.f1740c, this.p, this.n, f3, f2);
    }

    public void a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                e();
            }
            this.r = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
                this.g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
                g();
            }
        }
    }

    View b(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.a0 a0Var = this.f1740c;
        if (a0Var != null) {
            View view = a0Var.itemView;
            if (a(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        for (int size = this.p.size() - 1; size >= 0; size--) {
            h hVar = this.p.get(size);
            View view2 = hVar.s0.itemView;
            if (a(view2, x, y, hVar.x0, hVar.y0)) {
                return view2;
            }
        }
        return this.r.findChildViewUnder(x, y);
    }

    private void a(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.f1740c.itemView.getLeft();
        } else {
            fArr[0] = this.f1740c.itemView.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.f1740c.itemView.getTop();
        } else {
            fArr[1] = this.f1740c.itemView.getTranslationY();
        }
    }

    private int e(RecyclerView.a0 a0Var) {
        if (this.n == 2) {
            return 0;
        }
        int c2 = this.m.c(this.r, a0Var);
        int a2 = (this.m.a(c2, ViewCompat.y(this.r)) & 65280) >> 8;
        if (a2 == 0) {
            return 0;
        }
        int i2 = (c2 & 65280) >> 8;
        if (Math.abs(this.h) > Math.abs(this.i)) {
            int b2 = b(a0Var, a2);
            if (b2 > 0) {
                return (i2 & b2) == 0 ? f.b(b2, ViewCompat.y(this.r)) : b2;
            }
            int c3 = c(a0Var, a2);
            if (c3 > 0) {
                return c3;
            }
        } else {
            int c4 = c(a0Var, a2);
            if (c4 > 0) {
                return c4;
            }
            int b3 = b(a0Var, a2);
            if (b3 > 0) {
                return (i2 & b3) == 0 ? f.b(b3, ViewCompat.y(this.r)) : b3;
            }
        }
        return 0;
    }

    public void b(@NonNull RecyclerView.a0 a0Var) {
        if (!this.m.d(this.r, a0Var)) {
            Log.e(Q, "Start drag has been called but dragging is not enabled");
        } else if (a0Var.itemView.getParent() != this.r) {
            Log.e(Q, "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            b();
            this.i = 0.0f;
            this.h = 0.0f;
            a(a0Var, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(@androidx.annotation.Nullable androidx.recyclerview.widget.RecyclerView.a0 r24, int r25) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.m.a(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    private int b(RecyclerView.a0 a0Var, int i2) {
        if ((i2 & 12) == 0) {
            return 0;
        }
        int i3 = 8;
        int i4 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.m.b(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            if (xVelocity <= 0.0f) {
                i3 = 4;
            }
            float abs = Math.abs(xVelocity);
            if ((i3 & i2) != 0 && i4 == i3 && abs >= this.m.a(this.f) && abs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.r.getWidth() * this.m.b(a0Var);
        if ((i2 & i4) == 0 || Math.abs(this.h) <= width) {
            return 0;
        }
        return i4;
    }

    /* compiled from: ItemTouchHelper.java */
    /* loaded from: classes.dex */
    class b implements RecyclerView.p {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            m.this.z.a(motionEvent);
            VelocityTracker velocityTracker = m.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (m.this.l != -1) {
                int actionMasked = motionEvent.getActionMasked();
                int findPointerIndex = motionEvent.findPointerIndex(m.this.l);
                if (findPointerIndex >= 0) {
                    m.this.a(actionMasked, motionEvent, findPointerIndex);
                }
                m mVar = m.this;
                RecyclerView.a0 a0Var = mVar.f1740c;
                if (a0Var != null) {
                    int i = 0;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = mVar.t;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == m.this.l) {
                                    if (actionIndex == 0) {
                                        i = 1;
                                    }
                                    m.this.l = motionEvent.getPointerId(i);
                                    m mVar2 = m.this;
                                    mVar2.a(motionEvent, mVar2.o, actionIndex);
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (findPointerIndex >= 0) {
                            mVar.a(motionEvent, mVar.o, findPointerIndex);
                            m.this.a(a0Var);
                            m mVar3 = m.this;
                            mVar3.r.removeCallbacks(mVar3.s);
                            m.this.s.run();
                            m.this.r.invalidate();
                            return;
                        } else {
                            return;
                        }
                    }
                    m.this.a((RecyclerView.a0) null, 0);
                    m.this.l = -1;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int findPointerIndex;
            h a2;
            m.this.z.a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                m.this.l = motionEvent.getPointerId(0);
                m.this.f1741d = motionEvent.getX();
                m.this.e = motionEvent.getY();
                m.this.b();
                m mVar = m.this;
                if (mVar.f1740c == null && (a2 = mVar.a(motionEvent)) != null) {
                    m mVar2 = m.this;
                    mVar2.f1741d -= a2.x0;
                    mVar2.e -= a2.y0;
                    mVar2.a(a2.s0, true);
                    if (m.this.f1738a.remove(a2.s0.itemView)) {
                        m mVar3 = m.this;
                        mVar3.m.a(mVar3.r, a2.s0);
                    }
                    m.this.a(a2.s0, a2.t0);
                    m mVar4 = m.this;
                    mVar4.a(motionEvent, mVar4.o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                m mVar5 = m.this;
                mVar5.l = -1;
                mVar5.a((RecyclerView.a0) null, 0);
            } else {
                int i = m.this.l;
                if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    m.this.a(actionMasked, motionEvent, findPointerIndex);
                }
            }
            VelocityTracker velocityTracker = m.this.t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return m.this.f1740c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void a(boolean z) {
            if (z) {
                m.this.a((RecyclerView.a0) null, 0);
            }
        }
    }

    private void d() {
        if (Build.VERSION.SDK_INT < 21) {
            if (this.w == null) {
                this.w = new e();
            }
            this.r.setChildDrawingOrderCallback(this.w);
        }
    }

    private RecyclerView.a0 c(MotionEvent motionEvent) {
        View b2;
        RecyclerView.m layoutManager = this.r.getLayoutManager();
        int i2 = this.l;
        if (i2 == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i2);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f1741d);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.e);
        int i3 = this.q;
        if (abs < i3 && abs2 < i3) {
            return null;
        }
        if (abs > abs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((abs2 <= abs || !layoutManager.canScrollVertically()) && (b2 = b(motionEvent)) != null) {
            return this.r.getChildViewHolder(b2);
        }
        return null;
    }

    public void c(@NonNull RecyclerView.a0 a0Var) {
        if (!this.m.e(this.r, a0Var)) {
            Log.e(Q, "Start swipe has been called but swiping is not enabled");
        } else if (a0Var.itemView.getParent() != this.r) {
            Log.e(Q, "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
        } else {
            b();
            this.i = 0.0f;
            this.h = 0.0f;
            a(a0Var, 1);
        }
    }

    void a(h hVar, int i2) {
        this.r.post(new d(hVar, i2));
    }

    private int c(RecyclerView.a0 a0Var, int i2) {
        if ((i2 & 3) == 0) {
            return 0;
        }
        int i3 = 2;
        int i4 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.m.b(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            if (yVelocity <= 0.0f) {
                i3 = 1;
            }
            float abs = Math.abs(yVelocity);
            if ((i3 & i2) != 0 && i3 == i4 && abs >= this.m.a(this.f) && abs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.r.getHeight() * this.m.b(a0Var);
        if ((i2 & i4) == 0 || Math.abs(this.i) <= height) {
            return 0;
        }
        return i4;
    }

    boolean a() {
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!this.p.get(i2).A0) {
                return true;
            }
        }
        return false;
    }

    void a(RecyclerView.a0 a0Var) {
        if (!this.r.isLayoutRequested() && this.n == 2) {
            float a2 = this.m.a(a0Var);
            int i2 = (int) (this.j + this.h);
            int i3 = (int) (this.k + this.i);
            if (Math.abs(i3 - a0Var.itemView.getTop()) >= a0Var.itemView.getHeight() * a2 || Math.abs(i2 - a0Var.itemView.getLeft()) >= a0Var.itemView.getWidth() * a2) {
                List<RecyclerView.a0> d2 = d(a0Var);
                if (d2.size() != 0) {
                    RecyclerView.a0 a3 = this.m.a(a0Var, d2, i2, i3);
                    if (a3 == null) {
                        this.u.clear();
                        this.v.clear();
                        return;
                    }
                    int absoluteAdapterPosition = a3.getAbsoluteAdapterPosition();
                    int absoluteAdapterPosition2 = a0Var.getAbsoluteAdapterPosition();
                    if (this.m.b(this.r, a0Var, a3)) {
                        this.m.a(this.r, a0Var, absoluteAdapterPosition2, a3, absoluteAdapterPosition, i2, i3);
                    }
                }
            }
        }
    }

    void a(RecyclerView.a0 a0Var, boolean z) {
        for (int size = this.p.size() - 1; size >= 0; size--) {
            h hVar = this.p.get(size);
            if (hVar.s0 == a0Var) {
                hVar.z0 |= z;
                if (!hVar.A0) {
                    hVar.a();
                }
                this.p.remove(size);
                return;
            }
        }
    }

    void a(int i2, MotionEvent motionEvent, int i3) {
        RecyclerView.a0 c2;
        int b2;
        if (this.f1740c == null && i2 == 2 && this.n != 2 && this.m.b() && this.r.getScrollState() != 1 && (c2 = c(motionEvent)) != null && (b2 = (this.m.b(this.r, c2) & 65280) >> 8) != 0) {
            float x = motionEvent.getX(i3);
            float y = motionEvent.getY(i3);
            float f2 = x - this.f1741d;
            float f3 = y - this.e;
            float abs = Math.abs(f2);
            float abs2 = Math.abs(f3);
            int i4 = this.q;
            if (abs >= i4 || abs2 >= i4) {
                if (abs > abs2) {
                    if (f2 < 0.0f && (b2 & 4) == 0) {
                        return;
                    }
                    if (f2 > 0.0f && (b2 & 8) == 0) {
                        return;
                    }
                } else if (f3 < 0.0f && (b2 & 1) == 0) {
                    return;
                } else {
                    if (f3 > 0.0f && (b2 & 2) == 0) {
                        return;
                    }
                }
                this.i = 0.0f;
                this.h = 0.0f;
                this.l = motionEvent.getPointerId(0);
                a(c2, 1);
            }
        }
    }

    h a(MotionEvent motionEvent) {
        if (this.p.isEmpty()) {
            return null;
        }
        View b2 = b(motionEvent);
        for (int size = this.p.size() - 1; size >= 0; size--) {
            h hVar = this.p.get(size);
            if (hVar.s0.itemView == b2) {
                return hVar;
            }
        }
        return null;
    }

    void a(MotionEvent motionEvent, int i2, int i3) {
        float x = motionEvent.getX(i3);
        float y = motionEvent.getY(i3);
        this.h = x - this.f1741d;
        this.i = y - this.e;
        if ((i2 & 4) == 0) {
            this.h = Math.max(0.0f, this.h);
        }
        if ((i2 & 8) == 0) {
            this.h = Math.min(0.0f, this.h);
        }
        if ((i2 & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i2 & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }

    void a(View view) {
        if (view == this.x) {
            this.x = null;
            if (this.w != null) {
                this.r.setChildDrawingOrderCallback(null);
            }
        }
    }
}
