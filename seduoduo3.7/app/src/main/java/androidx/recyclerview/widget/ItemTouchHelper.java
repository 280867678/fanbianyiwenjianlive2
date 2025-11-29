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
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C0521R;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {

    /* renamed from: A */
    public ItemTouchHelperGestureListener f5119A;

    /* renamed from: C */
    public Rect f5121C;

    /* renamed from: D */
    public long f5122D;

    /* renamed from: d */
    public float f5126d;

    /* renamed from: e */
    public float f5127e;

    /* renamed from: f */
    public float f5128f;

    /* renamed from: g */
    public float f5129g;

    /* renamed from: h */
    public float f5130h;

    /* renamed from: i */
    public float f5131i;

    /* renamed from: j */
    public float f5132j;

    /* renamed from: k */
    public float f5133k;
    @NonNull

    /* renamed from: m */
    public Callback f5135m;

    /* renamed from: o */
    public int f5137o;

    /* renamed from: q */
    public int f5139q;

    /* renamed from: r */
    public RecyclerView f5140r;

    /* renamed from: t */
    public VelocityTracker f5142t;

    /* renamed from: u */
    public List<RecyclerView.ViewHolder> f5143u;

    /* renamed from: v */
    public List<Integer> f5144v;

    /* renamed from: z */
    public GestureDetectorCompat f5148z;

    /* renamed from: a */
    public final List<View> f5123a = new ArrayList();

    /* renamed from: b */
    public final float[] f5124b = new float[2];

    /* renamed from: c */
    public RecyclerView.ViewHolder f5125c = null;

    /* renamed from: l */
    public int f5134l = -1;

    /* renamed from: n */
    public int f5136n = 0;

    /* renamed from: p */
    public List<RecoverAnimation> f5138p = new ArrayList();

    /* renamed from: s */
    public final Runnable f5141s = new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.1
        @Override // java.lang.Runnable
        public void run() {
            ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
            if (itemTouchHelper.f5125c != null && itemTouchHelper.m37759f()) {
                ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                RecyclerView.ViewHolder viewHolder = itemTouchHelper2.f5125c;
                if (viewHolder != null) {
                    itemTouchHelper2.m37769b(viewHolder);
                }
                ItemTouchHelper itemTouchHelper3 = ItemTouchHelper.this;
                itemTouchHelper3.f5140r.removeCallbacks(itemTouchHelper3.f5141s);
                ViewCompat.m39631a(ItemTouchHelper.this.f5140r, this);
            }
        }
    };

    /* renamed from: w */
    public RecyclerView.ChildDrawingOrderCallback f5145w = null;

    /* renamed from: x */
    public View f5146x = null;

    /* renamed from: y */
    public int f5147y = -1;

    /* renamed from: B */
    public final RecyclerView.OnItemTouchListener f5120B = new RecyclerView.OnItemTouchListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.2
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: a */
        public void mo37231a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            ItemTouchHelper.this.f5148z.m39741a(motionEvent);
            VelocityTracker velocityTracker = ItemTouchHelper.this.f5142t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (ItemTouchHelper.this.f5134l != -1) {
                int actionMasked = motionEvent.getActionMasked();
                int findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f5134l);
                if (findPointerIndex >= 0) {
                    ItemTouchHelper.this.m37781a(actionMasked, motionEvent, findPointerIndex);
                }
                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                RecyclerView.ViewHolder viewHolder = itemTouchHelper.f5125c;
                if (viewHolder != null) {
                    int i = 0;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = itemTouchHelper.f5142t;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                if (motionEvent.getPointerId(actionIndex) == ItemTouchHelper.this.f5134l) {
                                    if (actionIndex == 0) {
                                        i = 1;
                                    }
                                    ItemTouchHelper.this.f5134l = motionEvent.getPointerId(i);
                                    ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                                    itemTouchHelper2.m37779a(motionEvent, itemTouchHelper2.f5137o, actionIndex);
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (findPointerIndex >= 0) {
                            itemTouchHelper.m37779a(motionEvent, itemTouchHelper.f5137o, findPointerIndex);
                            ItemTouchHelper.this.m37769b(viewHolder);
                            ItemTouchHelper itemTouchHelper3 = ItemTouchHelper.this;
                            itemTouchHelper3.f5140r.removeCallbacks(itemTouchHelper3.f5141s);
                            ItemTouchHelper.this.f5141s.run();
                            ItemTouchHelper.this.f5140r.invalidate();
                            return;
                        } else {
                            return;
                        }
                    }
                    ItemTouchHelper.this.m37763c(null, 0);
                    ItemTouchHelper.this.f5134l = -1;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: b */
        public boolean mo37229b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int findPointerIndex;
            RecoverAnimation a;
            ItemTouchHelper.this.f5148z.m39741a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ItemTouchHelper.this.f5134l = motionEvent.getPointerId(0);
                ItemTouchHelper.this.f5126d = motionEvent.getX();
                ItemTouchHelper.this.f5127e = motionEvent.getY();
                ItemTouchHelper.this.m37762d();
                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                if (itemTouchHelper.f5125c == null && (a = itemTouchHelper.m37780a(motionEvent)) != null) {
                    ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                    itemTouchHelper2.f5126d -= a.f5166j;
                    itemTouchHelper2.f5127e -= a.f5167k;
                    itemTouchHelper2.m37774a(a.f5161e, true);
                    if (ItemTouchHelper.this.f5123a.remove(a.f5161e.itemView)) {
                        ItemTouchHelper itemTouchHelper3 = ItemTouchHelper.this;
                        itemTouchHelper3.f5135m.mo31882a(itemTouchHelper3.f5140r, a.f5161e);
                    }
                    ItemTouchHelper.this.m37763c(a.f5161e, a.f5162f);
                    ItemTouchHelper itemTouchHelper4 = ItemTouchHelper.this;
                    itemTouchHelper4.m37779a(motionEvent, itemTouchHelper4.f5137o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper itemTouchHelper5 = ItemTouchHelper.this;
                itemTouchHelper5.f5134l = -1;
                itemTouchHelper5.m37763c(null, 0);
            } else {
                int i = ItemTouchHelper.this.f5134l;
                if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    ItemTouchHelper.this.m37781a(actionMasked, motionEvent, findPointerIndex);
                }
            }
            VelocityTracker velocityTracker = ItemTouchHelper.this.f5142t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return ItemTouchHelper.this.f5125c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: a */
        public void mo37230a(boolean z) {
            if (z) {
                ItemTouchHelper.this.m37763c(null, 0);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public boolean f5156a = true;

        public ItemTouchHelperGestureListener() {
        }

        /* renamed from: a */
        public void m37738a() {
            this.f5156a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View b;
            RecyclerView.ViewHolder h;
            if (this.f5156a && (b = ItemTouchHelper.this.m37770b(motionEvent)) != null && (h = ItemTouchHelper.this.f5140r.m37488h(b)) != null) {
                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                if (itemTouchHelper.f5135m.m37739d(itemTouchHelper.f5140r, h)) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i = ItemTouchHelper.this.f5134l;
                    if (pointerId == i) {
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        float x = motionEvent.getX(findPointerIndex);
                        float y = motionEvent.getY(findPointerIndex);
                        ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                        itemTouchHelper2.f5126d = x;
                        itemTouchHelper2.f5127e = y;
                        itemTouchHelper2.f5131i = 0.0f;
                        itemTouchHelper2.f5130h = 0.0f;
                        if (itemTouchHelper2.f5135m.mo31875c()) {
                            ItemTouchHelper.this.m37763c(h, 2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class RecoverAnimation implements Animator.AnimatorListener {

        /* renamed from: a */
        public final float f5157a;

        /* renamed from: b */
        public final float f5158b;

        /* renamed from: c */
        public final float f5159c;

        /* renamed from: d */
        public final float f5160d;

        /* renamed from: e */
        public final RecyclerView.ViewHolder f5161e;

        /* renamed from: f */
        public final int f5162f;

        /* renamed from: h */
        public final int f5164h;

        /* renamed from: i */
        public boolean f5165i;

        /* renamed from: j */
        public float f5166j;

        /* renamed from: k */
        public float f5167k;

        /* renamed from: n */
        public float f5170n;

        /* renamed from: l */
        public boolean f5168l = false;

        /* renamed from: m */
        public boolean f5169m = false;

        /* renamed from: g */
        public final ValueAnimator f5163g = ValueAnimator.ofFloat(0.0f, 1.0f);

        public RecoverAnimation(RecyclerView.ViewHolder viewHolder, int i, int i2, float f, float f2, float f3, float f4) {
            this.f5162f = i2;
            this.f5164h = i;
            this.f5161e = viewHolder;
            this.f5157a = f;
            this.f5158b = f2;
            this.f5159c = f3;
            this.f5160d = f4;
            this.f5163g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RecoverAnimation.this.m37736a(valueAnimator.getAnimatedFraction());
                }
            });
            this.f5163g.setTarget(viewHolder.itemView);
            this.f5163g.addListener(this);
            m37736a(0.0f);
        }

        /* renamed from: a */
        public void m37735a(long j) {
            this.f5163g.setDuration(j);
        }

        /* renamed from: b */
        public void m37734b() {
            this.f5161e.setIsRecyclable(false);
            this.f5163g.start();
        }

        /* renamed from: c */
        public void m37733c() {
            float f = this.f5157a;
            float f2 = this.f5159c;
            if (f == f2) {
                this.f5166j = this.f5161e.itemView.getTranslationX();
            } else {
                this.f5166j = f + (this.f5170n * (f2 - f));
            }
            float f3 = this.f5158b;
            float f4 = this.f5160d;
            if (f3 == f4) {
                this.f5167k = this.f5161e.itemView.getTranslationY();
            } else {
                this.f5167k = f3 + (this.f5170n * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m37736a(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f5169m) {
                this.f5161e.setIsRecyclable(true);
            }
            this.f5169m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        /* renamed from: a */
        public void m37737a() {
            this.f5163g.cancel();
        }

        /* renamed from: a */
        public void m37736a(float f) {
            this.f5170n = f;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class SimpleCallback extends Callback {

        /* renamed from: d */
        public int f5171d;

        /* renamed from: e */
        public int f5172e;

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        /* renamed from: c */
        public int mo31873c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return Callback.m37740d(m37732e(recyclerView, viewHolder), m37731f(recyclerView, viewHolder));
        }

        /* renamed from: e */
        public int m37732e(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return this.f5172e;
        }

        /* renamed from: f */
        public int m37731f(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            return this.f5171d;
        }
    }

    /* loaded from: classes.dex */
    public interface ViewDropHandler {
        /* renamed from: a */
        void mo37703a(@NonNull View view, @NonNull View view2, int i, int i2);
    }

    public ItemTouchHelper(@NonNull Callback callback) {
        this.f5135m = callback;
    }

    /* renamed from: a */
    public static boolean m37778a(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    /* renamed from: b */
    public final void m37771b() {
        this.f5140r.m37523b((RecyclerView.ItemDecoration) this);
        this.f5140r.m37521b(this.f5120B);
        this.f5140r.m37522b((RecyclerView.OnChildAttachStateChangeListener) this);
        for (int size = this.f5138p.size() - 1; size >= 0; size--) {
            this.f5135m.mo31882a(this.f5140r, this.f5138p.get(0).f5161e);
        }
        this.f5138p.clear();
        this.f5146x = null;
        this.f5147y = -1;
        m37760e();
        m37756i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    /* renamed from: b */
    public void mo36147b(@NonNull View view) {
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0137  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37763c(@androidx.annotation.Nullable androidx.recyclerview.widget.RecyclerView.ViewHolder r24, int r25) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.m37763c(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* renamed from: d */
    public void m37762d() {
        VelocityTracker velocityTracker = this.f5142t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f5142t = VelocityTracker.obtain();
    }

    /* renamed from: e */
    public final void m37760e() {
        VelocityTracker velocityTracker = this.f5142t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5142t = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
        if (r1 > 0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m37759f() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.m37759f():boolean");
    }

    /* renamed from: g */
    public final void m37758g() {
        this.f5139q = ViewConfiguration.get(this.f5140r.getContext()).getScaledTouchSlop();
        this.f5140r.m37547a((RecyclerView.ItemDecoration) this);
        this.f5140r.m37544a(this.f5120B);
        this.f5140r.m37545a((RecyclerView.OnChildAttachStateChangeListener) this);
        m37757h();
    }

    /* renamed from: h */
    public final void m37757h() {
        this.f5119A = new ItemTouchHelperGestureListener();
        this.f5148z = new GestureDetectorCompat(this.f5140r.getContext(), this.f5119A);
    }

    /* renamed from: i */
    public final void m37756i() {
        ItemTouchHelperGestureListener itemTouchHelperGestureListener = this.f5119A;
        if (itemTouchHelperGestureListener != null) {
            itemTouchHelperGestureListener.m37738a();
            this.f5119A = null;
        }
        if (this.f5148z != null) {
            this.f5148z = null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Callback {

        /* renamed from: a */
        public static final Interpolator f5153a = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        };

        /* renamed from: b */
        public static final Interpolator f5154b = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };

        /* renamed from: c */
        public int f5155c = -1;

        /* renamed from: b */
        public static int m37744b(int i, int i2) {
            int i3;
            int i4 = i & 789516;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & 789516) << 2;
            }
            return i5 | i3;
        }

        /* renamed from: c */
        public static int m37741c(int i, int i2) {
            return i2 << (i * 8);
        }

        /* renamed from: d */
        public static int m37740d(int i, int i2) {
            int c = m37741c(0, i2 | i);
            return m37741c(2, i) | m37741c(1, i2) | c;
        }

        /* renamed from: a */
        public float m37754a(float f) {
            return f;
        }

        /* renamed from: a */
        public float mo31884a(@NonNull RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* renamed from: a */
        public int m37755a() {
            return 0;
        }

        /* renamed from: a */
        public int m37753a(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        /* renamed from: a */
        public RecyclerView.ViewHolder m37750a(@NonNull RecyclerView.ViewHolder viewHolder, @NonNull List<RecyclerView.ViewHolder> list, int i, int i2) {
            int i3;
            int bottom;
            int top;
            int abs;
            int left;
            int abs2;
            int right;
            int width = i + viewHolder.itemView.getWidth();
            int height = i2 + viewHolder.itemView.getHeight();
            int left2 = i - viewHolder.itemView.getLeft();
            int top2 = i2 - viewHolder.itemView.getTop();
            int size = list.size();
            RecyclerView.ViewHolder viewHolder2 = null;
            int i4 = -1;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.ViewHolder viewHolder3 = list.get(i5);
                if (left2 <= 0 || (right = viewHolder3.itemView.getRight() - width) >= 0 || viewHolder3.itemView.getRight() <= viewHolder.itemView.getRight() || (i3 = Math.abs(right)) <= i4) {
                    i3 = i4;
                } else {
                    viewHolder2 = viewHolder3;
                }
                if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (abs2 = Math.abs(left)) > i3) {
                    i3 = abs2;
                    viewHolder2 = viewHolder3;
                }
                if (top2 < 0 && (top = viewHolder3.itemView.getTop() - i2) > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (abs = Math.abs(top)) > i3) {
                    i3 = abs;
                    viewHolder2 = viewHolder3;
                }
                if (top2 <= 0 || (bottom = viewHolder3.itemView.getBottom() - height) >= 0 || viewHolder3.itemView.getBottom() <= viewHolder.itemView.getBottom() || (i4 = Math.abs(bottom)) <= i3) {
                    i4 = i3;
                } else {
                    viewHolder2 = viewHolder3;
                }
            }
            return viewHolder2;
        }

        /* renamed from: a */
        public boolean m37746a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2) {
            return true;
        }

        /* renamed from: b */
        public float m37745b(float f) {
            return f;
        }

        /* renamed from: b */
        public float mo31878b(@NonNull RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        /* renamed from: b */
        public final int m37742b(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return m37753a(mo31873c(recyclerView, viewHolder), ViewCompat.m39591r(recyclerView));
        }

        /* renamed from: b */
        public abstract void mo31877b(@NonNull RecyclerView.ViewHolder viewHolder, int i);

        /* renamed from: b */
        public boolean mo31880b() {
            return true;
        }

        /* renamed from: b */
        public abstract boolean mo31876b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder viewHolder2);

        /* renamed from: c */
        public abstract int mo31873c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder);

        /* renamed from: c */
        public boolean mo31875c() {
            return true;
        }

        /* renamed from: b */
        public void m37743b(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<RecoverAnimation> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                RecoverAnimation recoverAnimation = list.get(i2);
                int save = canvas.save();
                mo31879b(canvas, recyclerView, recoverAnimation.f5161e, recoverAnimation.f5166j, recoverAnimation.f5167k, recoverAnimation.f5162f, false);
                canvas.restoreToCount(save);
            }
            if (viewHolder != null) {
                int save2 = canvas.save();
                mo31879b(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                RecoverAnimation recoverAnimation2 = list.get(i3);
                if (recoverAnimation2.f5169m && !recoverAnimation2.f5165i) {
                    list.remove(i3);
                } else if (!recoverAnimation2.f5169m) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        /* renamed from: d */
        public boolean m37739d(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return (m37742b(recyclerView, viewHolder) & 16711680) != 0;
        }

        /* renamed from: b */
        public void mo31879b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f5173a.mo37727b(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        /* renamed from: a */
        public void mo31883a(@Nullable RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder != null) {
                ItemTouchUIUtilImpl.f5173a.mo37726b(viewHolder.itemView);
            }
        }

        /* renamed from: a */
        public final int m37749a(RecyclerView recyclerView) {
            if (this.f5155c == -1) {
                this.f5155c = recyclerView.getResources().getDimensionPixelSize(C0521R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f5155c;
        }

        /* renamed from: a */
        public void mo31881a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).mo37703a(viewHolder.itemView, viewHolder2.itemView, i3, i4);
                return;
            }
            if (layoutManager.mo37128a()) {
                if (layoutManager.m37320f(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m37494g(i2);
                }
                if (layoutManager.m37312i(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m37494g(i2);
                }
            }
            if (layoutManager.mo37097b()) {
                if (layoutManager.m37310j(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.m37494g(i2);
                }
                if (layoutManager.m37323e(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.m37494g(i2);
                }
            }
        }

        /* renamed from: a */
        public void m37751a(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<RecoverAnimation> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                RecoverAnimation recoverAnimation = list.get(i2);
                recoverAnimation.m37733c();
                int save = canvas.save();
                m37752a(canvas, recyclerView, recoverAnimation.f5161e, recoverAnimation.f5166j, recoverAnimation.f5167k, recoverAnimation.f5162f, false);
                canvas.restoreToCount(save);
            }
            if (viewHolder != null) {
                int save2 = canvas.save();
                m37752a(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        /* renamed from: a */
        public void mo31882a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder) {
            ItemTouchUIUtilImpl.f5173a.mo37729a(viewHolder.itemView);
        }

        /* renamed from: a */
        public void m37752a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f5173a.mo37730a(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        /* renamed from: a */
        public long m37748a(@NonNull RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            if (i == 8) {
                return itemAnimator.m37402e();
            }
            return itemAnimator.m37400f();
        }

        /* renamed from: a */
        public int m37747a(@NonNull RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * m37749a(recyclerView) * f5154b.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= 2000) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * f5153a.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }
    }

    /* renamed from: a */
    public void m37773a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5140r;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m37771b();
            }
            this.f5140r = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f5128f = resources.getDimension(C0521R.dimen.item_touch_helper_swipe_escape_velocity);
                this.f5129g = resources.getDimension(C0521R.dimen.item_touch_helper_swipe_escape_max_velocity);
                m37758g();
            }
        }
    }

    /* renamed from: d */
    public final int m37761d(RecyclerView.ViewHolder viewHolder) {
        if (this.f5136n == 2) {
            return 0;
        }
        int c = this.f5135m.mo31873c(this.f5140r, viewHolder);
        int a = (this.f5135m.m37753a(c, ViewCompat.m39591r(this.f5140r)) & 65280) >> 8;
        if (a == 0) {
            return 0;
        }
        int i = (c & 65280) >> 8;
        if (Math.abs(this.f5130h) > Math.abs(this.f5131i)) {
            int a2 = m37775a(viewHolder, a);
            if (a2 > 0) {
                return (i & a2) == 0 ? Callback.m37744b(a2, ViewCompat.m39591r(this.f5140r)) : a2;
            }
            int b = m37768b(viewHolder, a);
            if (b > 0) {
                return b;
            }
        } else {
            int b2 = m37768b(viewHolder, a);
            if (b2 > 0) {
                return b2;
            }
            int a3 = m37775a(viewHolder, a);
            if (a3 > 0) {
                return (i & a3) == 0 ? Callback.m37744b(a3, ViewCompat.m39591r(this.f5140r)) : a3;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public final void m37772a(float[] fArr) {
        if ((this.f5137o & 12) != 0) {
            fArr[0] = (this.f5132j + this.f5130h) - this.f5125c.itemView.getLeft();
        } else {
            fArr[0] = this.f5125c.itemView.getTranslationX();
        }
        if ((this.f5137o & 3) != 0) {
            fArr[1] = (this.f5133k + this.f5131i) - this.f5125c.itemView.getTop();
        } else {
            fArr[1] = this.f5125c.itemView.getTranslationY();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: b */
    public void mo14722b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        if (this.f5125c != null) {
            m37772a(this.f5124b);
            float[] fArr = this.f5124b;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f5135m.m37743b(canvas, recyclerView, this.f5125c, this.f5138p, this.f5136n, f2, f);
    }

    /* renamed from: b */
    public void m37769b(RecyclerView.ViewHolder viewHolder) {
        if (!this.f5140r.isLayoutRequested() && this.f5136n == 2) {
            float a = this.f5135m.mo31884a(viewHolder);
            int i = (int) (this.f5132j + this.f5130h);
            int i2 = (int) (this.f5133k + this.f5131i);
            if (Math.abs(i2 - viewHolder.itemView.getTop()) >= viewHolder.itemView.getHeight() * a || Math.abs(i - viewHolder.itemView.getLeft()) >= viewHolder.itemView.getWidth() * a) {
                List<RecyclerView.ViewHolder> a2 = m37776a(viewHolder);
                if (a2.size() != 0) {
                    RecyclerView.ViewHolder a3 = this.f5135m.m37750a(viewHolder, a2, i, i2);
                    if (a3 == null) {
                        this.f5143u.clear();
                        this.f5144v.clear();
                        return;
                    }
                    int adapterPosition = a3.getAdapterPosition();
                    int adapterPosition2 = viewHolder.getAdapterPosition();
                    if (this.f5135m.mo31876b(this.f5140r, viewHolder, a3)) {
                        this.f5135m.mo31881a(this.f5140r, viewHolder, adapterPosition2, a3, adapterPosition, i, i2);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo14724a(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        this.f5147y = -1;
        if (this.f5125c != null) {
            m37772a(this.f5124b);
            float[] fArr = this.f5124b;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f5135m.m37751a(canvas, recyclerView, this.f5125c, this.f5138p, this.f5136n, f2, f);
    }

    /* renamed from: a */
    public void m37777a(final RecoverAnimation recoverAnimation, final int i) {
        this.f5140r.post(new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.4
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = ItemTouchHelper.this.f5140r;
                if (recyclerView != null && recyclerView.isAttachedToWindow()) {
                    RecoverAnimation recoverAnimation2 = recoverAnimation;
                    if (!recoverAnimation2.f5168l && recoverAnimation2.f5161e.getAdapterPosition() != -1) {
                        RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.f5140r.getItemAnimator();
                        if ((itemAnimator == null || !itemAnimator.m37413a((RecyclerView.ItemAnimator.ItemAnimatorFinishedListener) null)) && !ItemTouchHelper.this.m37767c()) {
                            ItemTouchHelper.this.f5135m.mo31877b(recoverAnimation.f5161e, i);
                        } else {
                            ItemTouchHelper.this.f5140r.post(this);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public final List<RecyclerView.ViewHolder> m37776a(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.ViewHolder viewHolder2 = viewHolder;
        List<RecyclerView.ViewHolder> list = this.f5143u;
        if (list == null) {
            this.f5143u = new ArrayList();
            this.f5144v = new ArrayList();
        } else {
            list.clear();
            this.f5144v.clear();
        }
        int a = this.f5135m.m37755a();
        int round = Math.round(this.f5132j + this.f5130h) - a;
        int round2 = Math.round(this.f5133k + this.f5131i) - a;
        int i = a * 2;
        int width = viewHolder2.itemView.getWidth() + round + i;
        int height = viewHolder2.itemView.getHeight() + round2 + i;
        int i2 = (round + width) / 2;
        int i3 = (round2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.f5140r.getLayoutManager();
        int e = layoutManager.m37324e();
        int i4 = 0;
        while (i4 < e) {
            View d = layoutManager.m37330d(i4);
            if (d != viewHolder2.itemView && d.getBottom() >= round2 && d.getTop() <= height && d.getRight() >= round && d.getLeft() <= width) {
                RecyclerView.ViewHolder h = this.f5140r.m37488h(d);
                if (this.f5135m.m37746a(this.f5140r, this.f5125c, h)) {
                    int abs = Math.abs(i2 - ((d.getLeft() + d.getRight()) / 2));
                    int abs2 = Math.abs(i3 - ((d.getTop() + d.getBottom()) / 2));
                    int i5 = (abs * abs) + (abs2 * abs2);
                    int size = this.f5143u.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > this.f5144v.get(i7).intValue(); i7++) {
                        i6++;
                    }
                    this.f5143u.add(i6, h);
                    this.f5144v.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            viewHolder2 = viewHolder;
        }
        return this.f5143u;
    }

    /* renamed from: b */
    public View m37770b(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this.f5125c;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (m37778a(view, x, y, this.f5132j + this.f5130h, this.f5133k + this.f5131i)) {
                return view;
            }
        }
        for (int size = this.f5138p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = this.f5138p.get(size);
            View view2 = recoverAnimation.f5161e.itemView;
            if (m37778a(view2, x, y, recoverAnimation.f5166j, recoverAnimation.f5167k)) {
                return view2;
            }
        }
        return this.f5140r.m37573a(x, y);
    }

    /* renamed from: c */
    public boolean m37767c() {
        int size = this.f5138p.size();
        for (int i = 0; i < size; i++) {
            if (!this.f5138p.get(i).f5169m) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final RecyclerView.ViewHolder m37766c(MotionEvent motionEvent) {
        View b;
        RecyclerView.LayoutManager layoutManager = this.f5140r.getLayoutManager();
        int i = this.f5134l;
        if (i == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f5126d);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f5127e);
        int i2 = this.f5139q;
        if (abs < i2 && abs2 < i2) {
            return null;
        }
        if (abs > abs2 && layoutManager.mo37128a()) {
            return null;
        }
        if ((abs2 <= abs || !layoutManager.mo37097b()) && (b = m37770b(motionEvent)) != null) {
            return this.f5140r.m37488h(b);
        }
        return null;
    }

    /* renamed from: b */
    public final int m37768b(RecyclerView.ViewHolder viewHolder, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = 2;
        int i3 = this.f5131i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f5142t;
        if (velocityTracker != null && this.f5134l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f5135m.m37745b(this.f5129g));
            float xVelocity = this.f5142t.getXVelocity(this.f5134l);
            float yVelocity = this.f5142t.getYVelocity(this.f5134l);
            if (yVelocity <= 0.0f) {
                i2 = 1;
            }
            float abs = Math.abs(yVelocity);
            if ((i2 & i) != 0 && i2 == i3 && abs >= this.f5135m.m37754a(this.f5128f) && abs > Math.abs(xVelocity)) {
                return i2;
            }
        }
        float height = this.f5140r.getHeight() * this.f5135m.mo31878b(viewHolder);
        if ((i & i3) == 0 || Math.abs(this.f5131i) <= height) {
            return 0;
        }
        return i3;
    }

    /* renamed from: c */
    public void m37764c(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!this.f5135m.m37739d(this.f5140r, viewHolder)) {
            Log.e("ItemTouchHelper", "Start drag has been called but dragging is not enabled");
        } else if (viewHolder.itemView.getParent() != this.f5140r) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            m37762d();
            this.f5131i = 0.0f;
            this.f5130h = 0.0f;
            m37763c(viewHolder, 2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    /* renamed from: a */
    public void mo36148a(@NonNull View view) {
        m37765c(view);
        RecyclerView.ViewHolder h = this.f5140r.m37488h(view);
        if (h != null) {
            RecyclerView.ViewHolder viewHolder = this.f5125c;
            if (viewHolder == null || h != viewHolder) {
                m37774a(h, false);
                if (this.f5123a.remove(h.itemView)) {
                    this.f5135m.mo31882a(this.f5140r, h);
                    return;
                }
                return;
            }
            m37763c(null, 0);
        }
    }

    /* renamed from: c */
    public void m37765c(View view) {
        if (view == this.f5146x) {
            this.f5146x = null;
            if (this.f5145w != null) {
                this.f5140r.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* renamed from: a */
    public void m37774a(RecyclerView.ViewHolder viewHolder, boolean z) {
        for (int size = this.f5138p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = this.f5138p.get(size);
            if (recoverAnimation.f5161e == viewHolder) {
                recoverAnimation.f5168l |= z;
                if (!recoverAnimation.f5169m) {
                    recoverAnimation.m37737a();
                }
                this.f5138p.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    /* renamed from: a */
    public void m37781a(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.ViewHolder c;
        int b;
        if (this.f5125c == null && i == 2 && this.f5136n != 2 && this.f5135m.mo31880b() && this.f5140r.getScrollState() != 1 && (c = m37766c(motionEvent)) != null && (b = (this.f5135m.m37742b(this.f5140r, c) & 65280) >> 8) != 0) {
            float x = motionEvent.getX(i2);
            float y = motionEvent.getY(i2);
            float f = x - this.f5126d;
            float f2 = y - this.f5127e;
            float abs = Math.abs(f);
            float abs2 = Math.abs(f2);
            int i3 = this.f5139q;
            if (abs >= i3 || abs2 >= i3) {
                if (abs > abs2) {
                    if (f < 0.0f && (b & 4) == 0) {
                        return;
                    }
                    if (f > 0.0f && (b & 8) == 0) {
                        return;
                    }
                } else if (f2 < 0.0f && (b & 1) == 0) {
                    return;
                } else {
                    if (f2 > 0.0f && (b & 2) == 0) {
                        return;
                    }
                }
                this.f5131i = 0.0f;
                this.f5130h = 0.0f;
                this.f5134l = motionEvent.getPointerId(0);
                m37763c(c, 1);
            }
        }
    }

    /* renamed from: a */
    public RecoverAnimation m37780a(MotionEvent motionEvent) {
        if (this.f5138p.isEmpty()) {
            return null;
        }
        View b = m37770b(motionEvent);
        for (int size = this.f5138p.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = this.f5138p.get(size);
            if (recoverAnimation.f5161e.itemView == b) {
                return recoverAnimation;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m37779a(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        this.f5130h = x - this.f5126d;
        this.f5131i = y - this.f5127e;
        if ((i & 4) == 0) {
            this.f5130h = Math.max(0.0f, this.f5130h);
        }
        if ((i & 8) == 0) {
            this.f5130h = Math.min(0.0f, this.f5130h);
        }
        if ((i & 1) == 0) {
            this.f5131i = Math.max(0.0f, this.f5131i);
        }
        if ((i & 2) == 0) {
            this.f5131i = Math.min(0.0f, this.f5131i);
        }
    }

    /* renamed from: a */
    public final int m37775a(RecyclerView.ViewHolder viewHolder, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = 8;
        int i3 = this.f5130h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f5142t;
        if (velocityTracker != null && this.f5134l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f5135m.m37745b(this.f5129g));
            float xVelocity = this.f5142t.getXVelocity(this.f5134l);
            float yVelocity = this.f5142t.getYVelocity(this.f5134l);
            if (xVelocity <= 0.0f) {
                i2 = 4;
            }
            float abs = Math.abs(xVelocity);
            if ((i2 & i) != 0 && i3 == i2 && abs >= this.f5135m.m37754a(this.f5128f) && abs > Math.abs(yVelocity)) {
                return i2;
            }
        }
        float width = this.f5140r.getWidth() * this.f5135m.mo31878b(viewHolder);
        if ((i & i3) == 0 || Math.abs(this.f5130h) <= width) {
            return 0;
        }
        return i3;
    }

    /* renamed from: a */
    public final void m37782a() {
        if (Build.VERSION.SDK_INT < 21) {
            if (this.f5145w == null) {
                this.f5145w = new RecyclerView.ChildDrawingOrderCallback() { // from class: androidx.recyclerview.widget.ItemTouchHelper.5
                    @Override // androidx.recyclerview.widget.RecyclerView.ChildDrawingOrderCallback
                    /* renamed from: a */
                    public int mo37416a(int i, int i2) {
                        ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                        View view = itemTouchHelper.f5146x;
                        if (view == null) {
                            return i2;
                        }
                        int i3 = itemTouchHelper.f5147y;
                        if (i3 == -1) {
                            i3 = itemTouchHelper.f5140r.indexOfChild(view);
                            ItemTouchHelper.this.f5147y = i3;
                        }
                        return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
                    }
                };
            }
            this.f5140r.setChildDrawingOrderCallback(this.f5145w);
        }
    }
}
