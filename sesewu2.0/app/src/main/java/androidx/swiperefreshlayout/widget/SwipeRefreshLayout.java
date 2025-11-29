package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p428n1.C3333d;
import tencent.p428n1.CircleImageView;
import tencent.p458o0.NestedScrollingChild;
import tencent.p458o0.NestedScrollingChildHelper;
import tencent.p458o0.NestedScrollingParent;
import tencent.p458o0.NestedScrollingParentHelper;
import tencent.p458o0.ViewCompat;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {

    /* renamed from: T */
    public static final String f1154T = SwipeRefreshLayout.class.getSimpleName();

    /* renamed from: U */
    public static final int[] f1155U = {16842766};

    /* renamed from: A */
    public Animation f1156A;

    /* renamed from: B */
    public Animation f1157B;

    /* renamed from: C */
    public Animation f1158C;

    /* renamed from: D */
    public boolean f1159D;

    /* renamed from: O */
    public int f1160O;

    /* renamed from: P */
    public AbstractC0214g f1161P;

    /* renamed from: Q */
    public Animation.AnimationListener f1162Q;

    /* renamed from: R */
    public final Animation f1163R;

    /* renamed from: S */
    public final Animation f1164S;

    /* renamed from: a */
    public View f1165a;

    /* renamed from: b */
    public AbstractC0215h f1166b;

    /* renamed from: c */
    public boolean f1167c;

    /* renamed from: d */
    public int f1168d;

    /* renamed from: e */
    public float f1169e;

    /* renamed from: f */
    public float f1170f;

    /* renamed from: g */
    public final NestedScrollingParentHelper f1171g;

    /* renamed from: h */
    public final NestedScrollingChildHelper f1172h;

    /* renamed from: i */
    public final int[] f1173i;

    /* renamed from: j */
    public final int[] f1174j;

    /* renamed from: k */
    public boolean f1175k;

    /* renamed from: l */
    public int f1176l;

    /* renamed from: m */
    public int f1177m;

    /* renamed from: n */
    public float f1178n;

    /* renamed from: o */
    public float f1179o;

    /* renamed from: p */
    public boolean f1180p;

    /* renamed from: q */
    public int f1181q;

    /* renamed from: r */
    public final DecelerateInterpolator f1182r;

    /* renamed from: s */
    public CircleImageView f1183s;

    /* renamed from: t */
    public int f1184t;

    /* renamed from: u */
    public int f1185u;

    /* renamed from: v */
    public int f1186v;

    /* renamed from: w */
    public int f1187w;

    /* renamed from: x */
    public int f1188x;

    /* renamed from: y */
    public C3333d f1189y;

    /* renamed from: z */
    public Animation f1190z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0208a implements Animation.AnimationListener {
        public animationAnimation$AnimationListenerC0208a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC0215h hVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f1167c) {
                swipeRefreshLayout.f1189y.setAlpha(NeuQuant.maxnetpos);
                SwipeRefreshLayout.this.f1189y.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.f1159D && (hVar = swipeRefreshLayout2.f1166b) != null) {
                    hVar.mo6782a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f1177m = swipeRefreshLayout3.f1183s.getTop();
                return;
            }
            swipeRefreshLayout.m12127k();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C0209b extends Animation {
        public C0209b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C0210c extends Animation {

        /* renamed from: a */
        public final /* synthetic */ int f1191a;

        /* renamed from: b */
        public final /* synthetic */ int f1192b;

        public C0210c(int i, int i2) {
            this.f1191a = i;
            this.f1192b = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            C3333d dVar = SwipeRefreshLayout.this.f1189y;
            int i = this.f1191a;
            dVar.setAlpha((int) (((this.f1192b - i) * f) + i));
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0211d implements Animation.AnimationListener {
        public animationAnimation$AnimationListenerC0211d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Objects.requireNonNull(SwipeRefreshLayout.this);
            SwipeRefreshLayout.this.m12123r(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e */
    /* loaded from: classes.dex */
    public class C0212e extends Animation {
        public C0212e() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            Objects.requireNonNull(SwipeRefreshLayout.this);
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = swipeRefreshLayout.f1187w - Math.abs(swipeRefreshLayout.f1186v);
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.f1185u;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((abs - i) * f))) - swipeRefreshLayout2.f1183s.getTop());
            C3333d dVar = SwipeRefreshLayout.this.f1189y;
            float f2 = 1.0f - f;
            C3333d.C3334a aVar = dVar.f14153a;
            if (f2 != aVar.f14174p) {
                aVar.f14174p = f2;
            }
            dVar.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    /* loaded from: classes.dex */
    public class C0213f extends Animation {
        public C0213f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.m12129g(f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC0214g {
        /* renamed from: a */
        boolean m12122a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    /* loaded from: classes.dex */
    public interface AbstractC0215h {
        /* renamed from: a */
        void mo6782a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    private void setColorViewAlpha(int i) {
        this.f1183s.getBackground().setAlpha(i);
        C3333d dVar = this.f1189y;
        dVar.f14153a.f14178t = i;
        dVar.invalidateSelf();
    }

    /* renamed from: a */
    public boolean m12134a() {
        AbstractC0214g gVar = this.f1161P;
        if (gVar != null) {
            return gVar.m12122a(this, this.f1165a);
        }
        View view = this.f1165a;
        if (view instanceof ListView) {
            return ((ListView) view).canScrollList(-1);
        }
        return view.canScrollVertically(-1);
    }

    /* renamed from: b */
    public final void m12133b() {
        if (this.f1165a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f1183s)) {
                    this.f1165a = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public final void m12132d(float f) {
        if (f > this.f1169e) {
            m12126l(true, true);
            return;
        }
        this.f1167c = false;
        C3333d dVar = this.f1189y;
        C3333d.C3334a aVar = dVar.f14153a;
        aVar.f14163e = 0.0f;
        aVar.f14164f = 0.0f;
        dVar.invalidateSelf();
        animationAnimation$AnimationListenerC0211d dVar2 = new animationAnimation$AnimationListenerC0211d();
        this.f1185u = this.f1177m;
        this.f1164S.reset();
        this.f1164S.setDuration(200L);
        this.f1164S.setInterpolator(this.f1182r);
        CircleImageView aVar2 = this.f1183s;
        aVar2.f14146a = dVar2;
        aVar2.clearAnimation();
        this.f1183s.startAnimation(this.f1164S);
        C3333d dVar3 = this.f1189y;
        C3333d.C3334a aVar3 = dVar3.f14153a;
        if (aVar3.f14172n) {
            aVar3.f14172n = false;
        }
        dVar3.invalidateSelf();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f1172h.m6561a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f1172h.m6560b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f1172h.m6559c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f1172h.m6557e(i, i2, i3, i4, iArr);
    }

    /* renamed from: e */
    public final boolean m12131e(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: f */
    public final void m12130f(float f) {
        C3333d dVar = this.f1189y;
        C3333d.C3334a aVar = dVar.f14153a;
        if (!aVar.f14172n) {
            aVar.f14172n = true;
        }
        dVar.invalidateSelf();
        float min = Math.min(1.0f, Math.abs(f / this.f1169e));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f1169e;
        int i = this.f1188x;
        if (i <= 0) {
            i = this.f1187w;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f1186v + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f1183s.getVisibility() != 0) {
            this.f1183s.setVisibility(0);
        }
        this.f1183s.setScaleX(1.0f);
        this.f1183s.setScaleY(1.0f);
        if (f < this.f1169e) {
            if (this.f1189y.f14153a.f14178t > 76 && !m12131e(this.f1157B)) {
                this.f1157B = m12125p(this.f1189y.f14153a.f14178t, 76);
            }
        } else if (this.f1189y.f14153a.f14178t < 255 && !m12131e(this.f1158C)) {
            this.f1158C = m12125p(this.f1189y.f14153a.f14178t, NeuQuant.maxnetpos);
        }
        C3333d dVar2 = this.f1189y;
        float min2 = Math.min(0.8f, max * 0.8f);
        C3333d.C3334a aVar2 = dVar2.f14153a;
        aVar2.f14163e = 0.0f;
        aVar2.f14164f = min2;
        dVar2.invalidateSelf();
        C3333d dVar3 = this.f1189y;
        float min3 = Math.min(1.0f, max);
        C3333d.C3334a aVar3 = dVar3.f14153a;
        if (min3 != aVar3.f14174p) {
            aVar3.f14174p = min3;
        }
        dVar3.invalidateSelf();
        C3333d dVar4 = this.f1189y;
        dVar4.f14153a.f14165g = ((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f;
        dVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i2 - this.f1177m);
    }

    /* renamed from: g */
    public void m12129g(float f) {
        int i = this.f1185u;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f1186v - i) * f))) - this.f1183s.getTop());
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f1184t;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1171g.m6543a();
    }

    public int getProgressCircleDiameter() {
        return this.f1160O;
    }

    public int getProgressViewEndOffset() {
        return this.f1187w;
    }

    public int getProgressViewStartOffset() {
        return this.f1186v;
    }

    /* renamed from: h */
    public final void m12128h(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1181q) {
            this.f1181q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f1172h.m6554h(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f1172h.f15276d;
    }

    /* renamed from: k */
    public void m12127k() {
        this.f1183s.clearAnimation();
        this.f1189y.stop();
        this.f1183s.setVisibility(8);
        setColorViewAlpha(NeuQuant.maxnetpos);
        setTargetOffsetTopAndBottom(this.f1186v - this.f1177m);
        this.f1177m = this.f1183s.getTop();
    }

    /* renamed from: l */
    public final void m12126l(boolean z, boolean z2) {
        if (this.f1167c != z) {
            this.f1159D = z2;
            m12133b();
            this.f1167c = z;
            if (z) {
                int i = this.f1177m;
                Animation.AnimationListener animationListener = this.f1162Q;
                this.f1185u = i;
                this.f1163R.reset();
                this.f1163R.setDuration(200L);
                this.f1163R.setInterpolator(this.f1182r);
                if (animationListener != null) {
                    this.f1183s.f14146a = animationListener;
                }
                this.f1183s.clearAnimation();
                this.f1183s.startAnimation(this.f1163R);
                return;
            }
            m12123r(this.f1162Q);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12127k();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m12133b();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || m12134a() || this.f1167c || this.f1175k) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f1181q;
                    if (i == -1) {
                        Log.e(f1154T, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m12124q(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m12128h(motionEvent);
                    }
                }
            }
            this.f1180p = false;
            this.f1181q = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f1186v - this.f1183s.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f1181q = pointerId;
            this.f1180p = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f1179o = motionEvent.getY(findPointerIndex2);
        }
        return this.f1180p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f1165a == null) {
                m12133b();
            }
            View view = this.f1165a;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f1183s.getMeasuredWidth();
                int measuredHeight2 = this.f1183s.getMeasuredHeight();
                int i5 = measuredWidth / 2;
                int i6 = measuredWidth2 / 2;
                int i7 = this.f1177m;
                this.f1183s.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1165a == null) {
            m12133b();
        }
        View view = this.f1165a;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f1183s.measure(View.MeasureSpec.makeMeasureSpec(this.f1160O, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f1160O, 1073741824));
            this.f1184t = -1;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) == this.f1183s) {
                    this.f1184t = i3;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f1170f;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f1170f = 0.0f;
                } else {
                    this.f1170f = f - f2;
                    iArr[1] = i2;
                }
                m12130f(this.f1170f);
            }
        }
        int[] iArr2 = this.f1173i;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.f1174j);
        int i5 = i4 + this.f1174j[1];
        if (i5 < 0 && !m12134a()) {
            float abs = this.f1170f + Math.abs(i5);
            this.f1170f = abs;
            m12130f(abs);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f1171g.f15278a = i;
        startNestedScroll(i & 2);
        this.f1170f = 0.0f;
        this.f1175k = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f1167c && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f1171g.m6542b(0);
        this.f1175k = false;
        float f = this.f1170f;
        if (f > 0.0f) {
            m12132d(f);
            this.f1170f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || m12134a() || this.f1167c || this.f1175k) {
            return false;
        }
        if (actionMasked == 0) {
            this.f1181q = motionEvent.getPointerId(0);
            this.f1180p = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f1181q);
            if (findPointerIndex < 0) {
                Log.e(f1154T, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f1180p) {
                this.f1180p = false;
                m12132d((motionEvent.getY(findPointerIndex) - this.f1178n) * 0.5f);
            }
            this.f1181q = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f1181q);
            if (findPointerIndex2 < 0) {
                Log.e(f1154T, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            m12124q(y);
            if (this.f1180p) {
                float f = (y - this.f1178n) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m12130f(f);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f1154T, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f1181q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m12128h(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: p */
    public final Animation m12125p(int i, int i2) {
        C0210c cVar = new C0210c(i, i2);
        cVar.setDuration(300L);
        CircleImageView aVar = this.f1183s;
        aVar.f14146a = null;
        aVar.clearAnimation();
        this.f1183s.startAnimation(cVar);
        return cVar;
    }

    /* renamed from: q */
    public final void m12124q(float f) {
        float f2 = this.f1179o;
        int i = this.f1168d;
        if (f - f2 > i && !this.f1180p) {
            this.f1178n = f2 + i;
            this.f1180p = true;
            this.f1189y.setAlpha(76);
        }
    }

    /* renamed from: r */
    public void m12123r(Animation.AnimationListener animationListener) {
        C0209b bVar = new C0209b();
        this.f1156A = bVar;
        bVar.setDuration(150L);
        CircleImageView aVar = this.f1183s;
        aVar.f14146a = animationListener;
        aVar.clearAnimation();
        this.f1183s.startAnimation(this.f1156A);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.f1165a;
        if (view != null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (!view.isNestedScrollingEnabled()) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f) {
        this.f1183s.setScaleX(f);
        this.f1183s.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m12133b();
        C3333d dVar = this.f1189y;
        C3333d.C3334a aVar = dVar.f14153a;
        aVar.f14167i = iArr;
        aVar.m6905a(0);
        dVar.f14153a.m6905a(0);
        dVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            Object obj = ContextCompat.f8603a;
            iArr2[i] = context.getColor(i2);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f1169e = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m12127k();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        NestedScrollingChildHelper gVar = this.f1172h;
        if (gVar.f15276d) {
            View view = gVar.f15275c;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.stopNestedScroll();
        }
        gVar.f15276d = z;
    }

    public void setOnChildScrollUpCallback(AbstractC0214g gVar) {
        this.f1161P = gVar;
    }

    public void setOnRefreshListener(AbstractC0215h hVar) {
        this.f1166b = hVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.f1183s.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setProgressBackgroundColorSchemeColor(context.getColor(i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f1167c == z) {
            m12126l(z, false);
            return;
        }
        this.f1167c = z;
        setTargetOffsetTopAndBottom((this.f1187w + this.f1186v) - this.f1177m);
        this.f1159D = false;
        Animation.AnimationListener animationListener = this.f1162Q;
        this.f1183s.setVisibility(0);
        this.f1189y.setAlpha(NeuQuant.maxnetpos);
        tencent.p428n1.SwipeRefreshLayout eVar = new tencent.p428n1.SwipeRefreshLayout(this);
        this.f1190z = eVar;
        eVar.setDuration(this.f1176l);
        if (animationListener != null) {
            this.f1183s.f14146a = animationListener;
        }
        this.f1183s.clearAnimation();
        this.f1183s.startAnimation(this.f1190z);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f1160O = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f1160O = (int) (displayMetrics.density * 40.0f);
            }
            this.f1183s.setImageDrawable(null);
            this.f1189y.m6907c(i);
            this.f1183s.setImageDrawable(this.f1189y);
        }
    }

    public void setSlingshotDistance(int i) {
        this.f1188x = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        this.f1183s.bringToFront();
        CircleImageView aVar = this.f1183s;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        aVar.offsetTopAndBottom(i);
        this.f1177m = this.f1183s.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f1172h.m6551k(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f1172h.m6550l(0);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1167c = false;
        this.f1169e = -1.0f;
        this.f1173i = new int[2];
        this.f1174j = new int[2];
        this.f1181q = -1;
        this.f1184t = -1;
        this.f1162Q = new animationAnimation$AnimationListenerC0208a();
        this.f1163R = new C0212e();
        this.f1164S = new C0213f();
        this.f1168d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1176l = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f1182r = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f1160O = (int) (displayMetrics.density * 40.0f);
        this.f1183s = new CircleImageView(getContext(), -328966);
        C3333d dVar = new C3333d(getContext());
        this.f1189y = dVar;
        dVar.m6907c(1);
        this.f1183s.setImageDrawable(this.f1189y);
        this.f1183s.setVisibility(8);
        addView(this.f1183s);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.f1187w = i;
        this.f1169e = i;
        this.f1171g = new NestedScrollingParentHelper();
        this.f1172h = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f1160O;
        this.f1177m = i2;
        this.f1186v = i2;
        m12129g(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1155U);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }
}
