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
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C0911R;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: classes.dex */
public class ItemTouchHelper extends RecyclerView.AbstractC0937e implements RecyclerView.AbstractC0943g {

    /* renamed from: F */
    private static final String f7934F = "ItemTouchHelper";

    /* renamed from: G */
    private static final boolean f7935G = false;

    /* renamed from: H */
    private static final int f7936H = -1;

    /* renamed from: I */
    private static final int f7937I = 255;

    /* renamed from: J */
    private static final int f7938J = 1000;

    /* renamed from: a */
    public static final int f7939a = 1;

    /* renamed from: b */
    public static final int f7940b = 2;

    /* renamed from: c */
    public static final int f7941c = 4;

    /* renamed from: d */
    public static final int f7942d = 8;

    /* renamed from: e */
    public static final int f7943e = 16;

    /* renamed from: f */
    public static final int f7944f = 32;

    /* renamed from: g */
    public static final int f7945g = 0;

    /* renamed from: h */
    public static final int f7946h = 1;

    /* renamed from: i */
    public static final int f7947i = 2;

    /* renamed from: j */
    public static final int f7948j = 2;

    /* renamed from: k */
    public static final int f7949k = 4;

    /* renamed from: l */
    public static final int f7950l = 8;

    /* renamed from: m */
    static final int f7951m = 8;

    /* renamed from: n */
    static final int f7952n = 65280;

    /* renamed from: o */
    static final int f7953o = 16711680;

    /* renamed from: B */
    VelocityTracker f7955B;

    /* renamed from: E */
    GestureDetectorCompat f7958E;

    /* renamed from: L */
    private float f7960L;

    /* renamed from: M */
    private float f7961M;

    /* renamed from: N */
    private float f7962N;

    /* renamed from: O */
    private float f7963O;

    /* renamed from: Q */
    private int f7965Q;

    /* renamed from: R */
    private List<RecyclerView.AbstractC0959t> f7966R;

    /* renamed from: S */
    private List<Integer> f7967S;

    /* renamed from: U */
    private C1037b f7969U;

    /* renamed from: W */
    private Rect f7971W;

    /* renamed from: X */
    private long f7972X;

    /* renamed from: r */
    float f7975r;

    /* renamed from: s */
    float f7976s;

    /* renamed from: t */
    float f7977t;

    /* renamed from: u */
    float f7978u;
    @NonNull

    /* renamed from: w */
    AbstractC1034a f7980w;

    /* renamed from: x */
    int f7981x;

    /* renamed from: z */
    RecyclerView f7983z;

    /* renamed from: p */
    final List<View> f7973p = new ArrayList();

    /* renamed from: K */
    private final float[] f7959K = new float[2];

    /* renamed from: q */
    RecyclerView.AbstractC0959t f7974q = null;

    /* renamed from: v */
    int f7979v = -1;

    /* renamed from: P */
    private int f7964P = 0;
    @VisibleForTesting

    /* renamed from: y */
    List<C1038c> f7982y = new ArrayList();

    /* renamed from: A */
    final Runnable f7954A = new Runnable() { // from class: androidx.recyclerview.widget.m.1
        @Override // java.lang.Runnable
        public void run() {
            if (ItemTouchHelper.this.f7974q != null && ItemTouchHelper.this.m36154b()) {
                if (ItemTouchHelper.this.f7974q != null) {
                    ItemTouchHelper mVar = ItemTouchHelper.this;
                    mVar.m36160a(mVar.f7974q);
                }
                ItemTouchHelper.this.f7983z.removeCallbacks(ItemTouchHelper.this.f7954A);
                ViewCompat.m39051a(ItemTouchHelper.this.f7983z, this);
            }
        }
    };

    /* renamed from: T */
    private RecyclerView.AbstractC0935c f7968T = null;

    /* renamed from: C */
    View f7956C = null;

    /* renamed from: D */
    int f7957D = -1;

    /* renamed from: V */
    private final RecyclerView.AbstractC0945i f7970V = new RecyclerView.AbstractC0945i() { // from class: androidx.recyclerview.widget.m.2
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: a */
        public boolean mo8832a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int findPointerIndex;
            C1038c b;
            ItemTouchHelper.this.f7958E.m38417a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ItemTouchHelper.this.f7979v = motionEvent.getPointerId(0);
                ItemTouchHelper.this.f7975r = motionEvent.getX();
                ItemTouchHelper.this.f7976s = motionEvent.getY();
                ItemTouchHelper.this.m36150c();
                if (ItemTouchHelper.this.f7974q == null && (b = ItemTouchHelper.this.m36153b(motionEvent)) != null) {
                    ItemTouchHelper.this.f7975r -= b.f8013m;
                    ItemTouchHelper.this.f7976s -= b.f8014n;
                    ItemTouchHelper.this.m36158a(b.f8008h, true);
                    if (ItemTouchHelper.this.f7973p.remove(b.f8008h.itemView)) {
                        ItemTouchHelper.this.f7980w.mo26991e(ItemTouchHelper.this.f7983z, b.f8008h);
                    }
                    ItemTouchHelper.this.m36159a(b.f8008h, b.f8009i);
                    ItemTouchHelper mVar = ItemTouchHelper.this;
                    mVar.m36163a(motionEvent, mVar.f7981x, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper mVar2 = ItemTouchHelper.this;
                mVar2.f7979v = -1;
                mVar2.m36159a((RecyclerView.AbstractC0959t) null, 0);
            } else if (ItemTouchHelper.this.f7979v != -1 && (findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f7979v)) >= 0) {
                ItemTouchHelper.this.m36165a(actionMasked, motionEvent, findPointerIndex);
            }
            if (ItemTouchHelper.this.f7955B != null) {
                ItemTouchHelper.this.f7955B.addMovement(motionEvent);
            }
            return ItemTouchHelper.this.f7974q != null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: b */
        public void mo8829b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            ItemTouchHelper.this.f7958E.m38417a(motionEvent);
            if (ItemTouchHelper.this.f7955B != null) {
                ItemTouchHelper.this.f7955B.addMovement(motionEvent);
            }
            if (ItemTouchHelper.this.f7979v != -1) {
                int actionMasked = motionEvent.getActionMasked();
                int findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f7979v);
                if (findPointerIndex >= 0) {
                    ItemTouchHelper.this.m36165a(actionMasked, motionEvent, findPointerIndex);
                }
                RecyclerView.AbstractC0959t tVar = ItemTouchHelper.this.f7974q;
                if (tVar != null) {
                    int i = 0;
                    if (actionMasked != 6) {
                        switch (actionMasked) {
                            case 1:
                                break;
                            case 2:
                                if (findPointerIndex >= 0) {
                                    ItemTouchHelper mVar = ItemTouchHelper.this;
                                    mVar.m36163a(motionEvent, mVar.f7981x, findPointerIndex);
                                    ItemTouchHelper.this.m36160a(tVar);
                                    ItemTouchHelper.this.f7983z.removeCallbacks(ItemTouchHelper.this.f7954A);
                                    ItemTouchHelper.this.f7954A.run();
                                    ItemTouchHelper.this.f7983z.invalidate();
                                    return;
                                }
                                return;
                            case 3:
                                if (ItemTouchHelper.this.f7955B != null) {
                                    ItemTouchHelper.this.f7955B.clear();
                                    break;
                                }
                                break;
                            default:
                                return;
                        }
                        ItemTouchHelper.this.m36159a((RecyclerView.AbstractC0959t) null, 0);
                        ItemTouchHelper.this.f7979v = -1;
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == ItemTouchHelper.this.f7979v) {
                        if (actionIndex == 0) {
                            i = 1;
                        }
                        ItemTouchHelper.this.f7979v = motionEvent.getPointerId(i);
                        ItemTouchHelper mVar2 = ItemTouchHelper.this;
                        mVar2.m36163a(motionEvent, mVar2.f7981x, actionIndex);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
        /* renamed from: a */
        public void mo8831a(boolean z) {
            if (z) {
                ItemTouchHelper.this.m36159a((RecyclerView.AbstractC0959t) null, 0);
            }
        }
    };

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$e */
    /* loaded from: classes.dex */
    public interface AbstractC1041e {
        void prepareForDrop(@NonNull View view, @NonNull View view2, int i, int i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0943g
    public void onChildViewAttachedToWindow(@NonNull View view) {
    }

    public ItemTouchHelper(@NonNull AbstractC1034a aVar) {
        this.f7980w = aVar;
    }

    /* renamed from: a */
    private static boolean m36161a(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    /* renamed from: a */
    public void m36157a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f7983z;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m36144e();
            }
            this.f7983z = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f7960L = resources.getDimension(C0911R.dimen.item_touch_helper_swipe_escape_velocity);
                this.f7961M = resources.getDimension(C0911R.dimen.item_touch_helper_swipe_escape_max_velocity);
                m36146d();
            }
        }
    }

    /* renamed from: d */
    private void m36146d() {
        this.f7965Q = ViewConfiguration.get(this.f7983z.getContext()).getScaledTouchSlop();
        this.f7983z.addItemDecoration(this);
        this.f7983z.addOnItemTouchListener(this.f7970V);
        this.f7983z.addOnChildAttachStateChangeListener(this);
        m36142f();
    }

    /* renamed from: e */
    private void m36144e() {
        this.f7983z.removeItemDecoration(this);
        this.f7983z.removeOnItemTouchListener(this.f7970V);
        this.f7983z.removeOnChildAttachStateChangeListener(this);
        for (int size = this.f7982y.size() - 1; size >= 0; size--) {
            C1038c cVar = this.f7982y.get(0);
            cVar.m36115b();
            this.f7980w.mo26991e(this.f7983z, cVar.f8008h);
        }
        this.f7982y.clear();
        this.f7956C = null;
        this.f7957D = -1;
        m36140h();
        m36141g();
    }

    /* renamed from: f */
    private void m36142f() {
        this.f7969U = new C1037b();
        this.f7958E = new GestureDetectorCompat(this.f7983z.getContext(), this.f7969U);
    }

    /* renamed from: g */
    private void m36141g() {
        C1037b bVar = this.f7969U;
        if (bVar != null) {
            bVar.m36119a();
            this.f7969U = null;
        }
        if (this.f7958E != null) {
            this.f7958E = null;
        }
    }

    /* renamed from: a */
    private void m36155a(float[] fArr) {
        if ((this.f7981x & 12) != 0) {
            fArr[0] = (this.f7962N + this.f7977t) - this.f7974q.itemView.getLeft();
        } else {
            fArr[0] = this.f7974q.itemView.getTranslationX();
        }
        if ((this.f7981x & 3) != 0) {
            fArr[1] = (this.f7963O + this.f7978u) - this.f7974q.itemView.getTop();
        } else {
            fArr[1] = this.f7974q.itemView.getTranslationY();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        float f;
        float f2;
        if (this.f7974q != null) {
            m36155a(this.f7959K);
            float[] fArr = this.f7959K;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f7980w.m36126b(canvas, recyclerView, this.f7974q, this.f7982y, this.f7964P, f2, f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        float f;
        float f2;
        this.f7957D = -1;
        if (this.f7974q != null) {
            m36155a(this.f7959K);
            float[] fArr = this.f7959K;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f7980w.m36134a(canvas, recyclerView, this.f7974q, this.f7982y, this.f7964P, f2, f);
    }

    /* renamed from: a */
    void m36159a(@Nullable RecyclerView.AbstractC0959t tVar, int i) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        if (tVar != this.f7974q || i != this.f7964P) {
            this.f7972X = Long.MIN_VALUE;
            int i2 = this.f7964P;
            m36158a(tVar, true);
            this.f7964P = i;
            if (i == 2) {
                if (tVar != null) {
                    this.f7956C = tVar.itemView;
                    m36139i();
                } else {
                    throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
                }
            }
            int i3 = (1 << ((i * 8) + 8)) - 1;
            final RecyclerView.AbstractC0959t tVar2 = this.f7974q;
            if (tVar2 != null) {
                if (tVar2.itemView.getParent() != null) {
                    final int e = i2 == 2 ? 0 : m36143e(tVar2);
                    m36140h();
                    if (e != 4 && e != 8 && e != 16 && e != 32) {
                        switch (e) {
                            case 1:
                            case 2:
                                f = Math.signum(this.f7978u) * this.f7983z.getHeight();
                                f2 = 0.0f;
                                break;
                            default:
                                f2 = 0.0f;
                                f = 0.0f;
                                break;
                        }
                    } else {
                        f2 = Math.signum(this.f7977t) * this.f7983z.getWidth();
                        f = 0.0f;
                    }
                    int i4 = i2 == 2 ? 8 : e > 0 ? 2 : 4;
                    m36155a(this.f7959K);
                    float[] fArr = this.f7959K;
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    C1038c cVar = new C1038c(tVar2, i4, i2, f3, f4, f2, f) { // from class: androidx.recyclerview.widget.m.3
                        @Override // androidx.recyclerview.widget.ItemTouchHelper.C1038c, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            if (!this.f8015o) {
                                if (e <= 0) {
                                    ItemTouchHelper.this.f7980w.mo26991e(ItemTouchHelper.this.f7983z, tVar2);
                                } else {
                                    ItemTouchHelper.this.f7973p.add(tVar2.itemView);
                                    this.f8012l = true;
                                    int i5 = e;
                                    if (i5 > 0) {
                                        ItemTouchHelper.this.m36156a(this, i5);
                                    }
                                }
                                if (ItemTouchHelper.this.f7956C == tVar2.itemView) {
                                    ItemTouchHelper.this.m36162a(tVar2.itemView);
                                }
                            }
                        }
                    };
                    cVar.m36116a(this.f7980w.m36131a(this.f7983z, i4, f2 - f3, f - f4));
                    this.f7982y.add(cVar);
                    cVar.m36118a();
                    z = true;
                } else {
                    m36162a(tVar2.itemView);
                    this.f7980w.mo26991e(this.f7983z, tVar2);
                    z = false;
                }
                this.f7974q = null;
            } else {
                z = false;
            }
            if (tVar != null) {
                this.f7981x = (this.f7980w.m36125b(this.f7983z, tVar) & i3) >> (this.f7964P * 8);
                this.f7962N = tVar.itemView.getLeft();
                this.f7963O = tVar.itemView.getTop();
                this.f7974q = tVar;
                if (i == 2) {
                    z2 = false;
                    this.f7974q.itemView.performHapticFeedback(0);
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            ViewParent parent = this.f7983z.getParent();
            if (parent != null) {
                if (this.f7974q != null) {
                    z2 = true;
                }
                parent.requestDisallowInterceptTouchEvent(z2);
            }
            if (!z) {
                this.f7983z.getLayoutManager().requestSimpleAnimationsInNextLayout();
            }
            this.f7980w.mo26997b(this.f7974q, this.f7964P);
            this.f7983z.invalidate();
        }
    }

    /* renamed from: a */
    void m36156a(final C1038c cVar, final int i) {
        this.f7983z.post(new Runnable() { // from class: androidx.recyclerview.widget.m.4
            @Override // java.lang.Runnable
            public void run() {
                if (ItemTouchHelper.this.f7983z != null && ItemTouchHelper.this.f7983z.isAttachedToWindow() && !cVar.f8015o && cVar.f8008h.getAbsoluteAdapterPosition() != -1) {
                    RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.f7983z.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.m36753a((RecyclerView.ItemAnimator.AbstractC0929a) null)) && !ItemTouchHelper.this.m36166a()) {
                        ItemTouchHelper.this.f7980w.mo27004a(cVar.f8008h, i);
                    } else {
                        ItemTouchHelper.this.f7983z.post(this);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    boolean m36166a() {
        int size = this.f7982y.size();
        for (int i = 0; i < size; i++) {
            if (!this.f7982y.get(i).f8016p) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
        if (r1 > 0) goto L_0x00c9;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m36154b() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.m36154b():boolean");
    }

    /* renamed from: d */
    private List<RecyclerView.AbstractC0959t> m36145d(RecyclerView.AbstractC0959t tVar) {
        RecyclerView.AbstractC0959t tVar2 = tVar;
        List<RecyclerView.AbstractC0959t> list = this.f7966R;
        if (list == null) {
            this.f7966R = new ArrayList();
            this.f7967S = new ArrayList();
        } else {
            list.clear();
            this.f7967S.clear();
        }
        int d = this.f7980w.m36122d();
        int round = Math.round(this.f7962N + this.f7977t) - d;
        int round2 = Math.round(this.f7963O + this.f7978u) - d;
        int i = d * 2;
        int width = tVar2.itemView.getWidth() + round + i;
        int height = tVar2.itemView.getHeight() + round2 + i;
        int i2 = (round + width) / 2;
        int i3 = (round2 + height) / 2;
        RecyclerView.AbstractC0938f layoutManager = this.f7983z.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = layoutManager.getChildAt(i4);
            if (childAt != tVar2.itemView && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                RecyclerView.AbstractC0959t childViewHolder = this.f7983z.getChildViewHolder(childAt);
                if (this.f7980w.m36129a(this.f7983z, this.f7974q, childViewHolder)) {
                    int abs = Math.abs(i2 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int abs2 = Math.abs(i3 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i5 = (abs * abs) + (abs2 * abs2);
                    int size = this.f7966R.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > this.f7967S.get(i7).intValue(); i7++) {
                        i6++;
                    }
                    this.f7966R.add(i6, childViewHolder);
                    this.f7967S.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            tVar2 = tVar;
        }
        return this.f7966R;
    }

    /* renamed from: a */
    void m36160a(RecyclerView.AbstractC0959t tVar) {
        if (!this.f7983z.isLayoutRequested() && this.f7964P == 2) {
            float b = this.f7980w.mo26998b(tVar);
            int i = (int) (this.f7962N + this.f7977t);
            int i2 = (int) (this.f7963O + this.f7978u);
            if (Math.abs(i2 - tVar.itemView.getTop()) >= tVar.itemView.getHeight() * b || Math.abs(i - tVar.itemView.getLeft()) >= tVar.itemView.getWidth() * b) {
                List<RecyclerView.AbstractC0959t> d = m36145d(tVar);
                if (d.size() != 0) {
                    RecyclerView.AbstractC0959t a = this.f7980w.m36133a(tVar, d, i, i2);
                    if (a == null) {
                        this.f7966R.clear();
                        this.f7967S.clear();
                        return;
                    }
                    int absoluteAdapterPosition = a.getAbsoluteAdapterPosition();
                    int absoluteAdapterPosition2 = tVar.getAbsoluteAdapterPosition();
                    if (this.f7980w.mo26996b(this.f7983z, tVar, a)) {
                        this.f7980w.mo27002a(this.f7983z, tVar, absoluteAdapterPosition2, a, absoluteAdapterPosition, i, i2);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0943g
    public void onChildViewDetachedFromWindow(@NonNull View view) {
        m36162a(view);
        RecyclerView.AbstractC0959t childViewHolder = this.f7983z.getChildViewHolder(view);
        if (childViewHolder != null) {
            RecyclerView.AbstractC0959t tVar = this.f7974q;
            if (tVar == null || childViewHolder != tVar) {
                m36158a(childViewHolder, false);
                if (this.f7973p.remove(childViewHolder.itemView)) {
                    this.f7980w.mo26991e(this.f7983z, childViewHolder);
                    return;
                }
                return;
            }
            m36159a((RecyclerView.AbstractC0959t) null, 0);
        }
    }

    /* renamed from: a */
    void m36158a(RecyclerView.AbstractC0959t tVar, boolean z) {
        for (int size = this.f7982y.size() - 1; size >= 0; size--) {
            C1038c cVar = this.f7982y.get(size);
            if (cVar.f8008h == tVar) {
                cVar.f8015o |= z;
                if (!cVar.f8016p) {
                    cVar.m36115b();
                }
                this.f7982y.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0937e
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0956q qVar) {
        rect.setEmpty();
    }

    /* renamed from: c */
    void m36150c() {
        VelocityTracker velocityTracker = this.f7955B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f7955B = VelocityTracker.obtain();
    }

    /* renamed from: h */
    private void m36140h() {
        VelocityTracker velocityTracker = this.f7955B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7955B = null;
        }
    }

    /* renamed from: c */
    private RecyclerView.AbstractC0959t m36149c(MotionEvent motionEvent) {
        View a;
        RecyclerView.AbstractC0938f layoutManager = this.f7983z.getLayoutManager();
        int i = this.f7979v;
        if (i == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f7975r);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f7976s);
        int i2 = this.f7965Q;
        if (abs < i2 && abs2 < i2) {
            return null;
        }
        if (abs > abs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((abs2 <= abs || !layoutManager.canScrollVertically()) && (a = m36164a(motionEvent)) != null) {
            return this.f7983z.getChildViewHolder(a);
        }
        return null;
    }

    /* renamed from: a */
    void m36165a(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.AbstractC0959t c;
        int b;
        if (this.f7974q == null && i == 2 && this.f7964P != 2 && this.f7980w.mo26995c() && this.f7983z.getScrollState() != 1 && (c = m36149c(motionEvent)) != null && (b = (this.f7980w.m36125b(this.f7983z, c) & 65280) >> 8) != 0) {
            float x = motionEvent.getX(i2);
            float y = motionEvent.getY(i2);
            float f = x - this.f7975r;
            float f2 = y - this.f7976s;
            float abs = Math.abs(f);
            float abs2 = Math.abs(f2);
            int i3 = this.f7965Q;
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
                this.f7978u = 0.0f;
                this.f7977t = 0.0f;
                this.f7979v = motionEvent.getPointerId(0);
                m36159a(c, 1);
            }
        }
    }

    /* renamed from: a */
    View m36164a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.AbstractC0959t tVar = this.f7974q;
        if (tVar != null) {
            View view = tVar.itemView;
            if (m36161a(view, x, y, this.f7962N + this.f7977t, this.f7963O + this.f7978u)) {
                return view;
            }
        }
        for (int size = this.f7982y.size() - 1; size >= 0; size--) {
            C1038c cVar = this.f7982y.get(size);
            View view2 = cVar.f8008h.itemView;
            if (m36161a(view2, x, y, cVar.f8013m, cVar.f8014n)) {
                return view2;
            }
        }
        return this.f7983z.findChildViewUnder(x, y);
    }

    /* renamed from: b */
    public void m36152b(@NonNull RecyclerView.AbstractC0959t tVar) {
        if (!this.f7980w.m36123c(this.f7983z, tVar)) {
            Log.e(f7934F, "Start drag has been called but dragging is not enabled");
        } else if (tVar.itemView.getParent() != this.f7983z) {
            Log.e(f7934F, "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            m36150c();
            this.f7978u = 0.0f;
            this.f7977t = 0.0f;
            m36159a(tVar, 2);
        }
    }

    /* renamed from: c */
    public void m36148c(@NonNull RecyclerView.AbstractC0959t tVar) {
        if (!this.f7980w.m36120d(this.f7983z, tVar)) {
            Log.e(f7934F, "Start swipe has been called but swiping is not enabled");
        } else if (tVar.itemView.getParent() != this.f7983z) {
            Log.e(f7934F, "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
        } else {
            m36150c();
            this.f7978u = 0.0f;
            this.f7977t = 0.0f;
            m36159a(tVar, 1);
        }
    }

    /* renamed from: b */
    C1038c m36153b(MotionEvent motionEvent) {
        if (this.f7982y.isEmpty()) {
            return null;
        }
        View a = m36164a(motionEvent);
        for (int size = this.f7982y.size() - 1; size >= 0; size--) {
            C1038c cVar = this.f7982y.get(size);
            if (cVar.f8008h.itemView == a) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    void m36163a(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        this.f7977t = x - this.f7975r;
        this.f7978u = y - this.f7976s;
        if ((i & 4) == 0) {
            this.f7977t = Math.max(0.0f, this.f7977t);
        }
        if ((i & 8) == 0) {
            this.f7977t = Math.min(0.0f, this.f7977t);
        }
        if ((i & 1) == 0) {
            this.f7978u = Math.max(0.0f, this.f7978u);
        }
        if ((i & 2) == 0) {
            this.f7978u = Math.min(0.0f, this.f7978u);
        }
    }

    /* renamed from: e */
    private int m36143e(RecyclerView.AbstractC0959t tVar) {
        if (this.f7964P == 2) {
            return 0;
        }
        int a = this.f7980w.mo27003a(this.f7983z, tVar);
        int d = (this.f7980w.m36121d(a, ViewCompat.m38953p(this.f7983z)) & 65280) >> 8;
        if (d == 0) {
            return 0;
        }
        int i = (a & 65280) >> 8;
        if (Math.abs(this.f7977t) > Math.abs(this.f7978u)) {
            int b = m36151b(tVar, d);
            if (b > 0) {
                return (i & b) == 0 ? AbstractC1034a.m36136a(b, ViewCompat.m38953p(this.f7983z)) : b;
            }
            int c = m36147c(tVar, d);
            if (c > 0) {
                return c;
            }
        } else {
            int c2 = m36147c(tVar, d);
            if (c2 > 0) {
                return c2;
            }
            int b2 = m36151b(tVar, d);
            if (b2 > 0) {
                return (i & b2) == 0 ? AbstractC1034a.m36136a(b2, ViewCompat.m38953p(this.f7983z)) : b2;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private int m36151b(RecyclerView.AbstractC0959t tVar, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = 8;
        int i3 = this.f7977t > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f7955B;
        if (velocityTracker != null && this.f7979v > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f7980w.m36128b(this.f7961M));
            float xVelocity = this.f7955B.getXVelocity(this.f7979v);
            float yVelocity = this.f7955B.getYVelocity(this.f7979v);
            if (xVelocity <= 0.0f) {
                i2 = 4;
            }
            float abs = Math.abs(xVelocity);
            if ((i2 & i) != 0 && i3 == i2 && abs >= this.f7980w.m36137a(this.f7960L) && abs > Math.abs(yVelocity)) {
                return i2;
            }
        }
        float width = this.f7983z.getWidth() * this.f7980w.mo27005a(tVar);
        if ((i & i3) == 0 || Math.abs(this.f7977t) <= width) {
            return 0;
        }
        return i3;
    }

    /* renamed from: c */
    private int m36147c(RecyclerView.AbstractC0959t tVar, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = 2;
        int i3 = this.f7978u > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f7955B;
        if (velocityTracker != null && this.f7979v > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f7980w.m36128b(this.f7961M));
            float xVelocity = this.f7955B.getXVelocity(this.f7979v);
            float yVelocity = this.f7955B.getYVelocity(this.f7979v);
            if (yVelocity <= 0.0f) {
                i2 = 1;
            }
            float abs = Math.abs(yVelocity);
            if ((i2 & i) != 0 && i2 == i3 && abs >= this.f7980w.m36137a(this.f7960L) && abs > Math.abs(xVelocity)) {
                return i2;
            }
        }
        float height = this.f7983z.getHeight() * this.f7980w.mo27005a(tVar);
        if ((i & i3) == 0 || Math.abs(this.f7978u) <= height) {
            return 0;
        }
        return i3;
    }

    /* renamed from: i */
    private void m36139i() {
        if (Build.VERSION.SDK_INT < 21) {
            if (this.f7968T == null) {
                this.f7968T = new RecyclerView.AbstractC0935c() { // from class: androidx.recyclerview.widget.m.5
                    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0935c
                    /* renamed from: a */
                    public int mo26785a(int i, int i2) {
                        if (ItemTouchHelper.this.f7956C == null) {
                            return i2;
                        }
                        int i3 = ItemTouchHelper.this.f7957D;
                        if (i3 == -1) {
                            i3 = ItemTouchHelper.this.f7983z.indexOfChild(ItemTouchHelper.this.f7956C);
                            ItemTouchHelper.this.f7957D = i3;
                        }
                        return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
                    }
                };
            }
            this.f7983z.setChildDrawingOrderCallback(this.f7968T);
        }
    }

    /* renamed from: a */
    void m36162a(View view) {
        if (view == this.f7956C) {
            this.f7956C = null;
            if (this.f7968T != null) {
                this.f7983z.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1034a {

        /* renamed from: a */
        public static final int f7993a = 200;

        /* renamed from: b */
        public static final int f7994b = 250;

        /* renamed from: c */
        static final int f7995c = 3158064;

        /* renamed from: d */
        private static final int f7996d = 789516;

        /* renamed from: e */
        private static final Interpolator f7997e = new Interpolator() { // from class: androidx.recyclerview.widget.m.a.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        };

        /* renamed from: f */
        private static final Interpolator f7998f = new Interpolator() { // from class: androidx.recyclerview.widget.m.a.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };

        /* renamed from: g */
        private static final long f7999g = 2000;

        /* renamed from: h */
        private int f8000h = -1;

        /* renamed from: a */
        public static int m36136a(int i, int i2) {
            int i3 = i & f7996d;
            if (i3 == 0) {
                return i;
            }
            int i4 = i & (~i3);
            if (i2 == 0) {
                return i4 | (i3 << 2);
            }
            int i5 = i3 << 1;
            return i4 | ((-789517) & i5) | ((i5 & f7996d) << 2);
        }

        /* renamed from: c */
        public static int m36124c(int i, int i2) {
            return i2 << (i * 8);
        }

        /* renamed from: a */
        public float m36137a(float f) {
            return f;
        }

        /* renamed from: a */
        public float mo27005a(@NonNull RecyclerView.AbstractC0959t tVar) {
            return 0.5f;
        }

        /* renamed from: a */
        public abstract int mo27003a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar);

        /* renamed from: a */
        public abstract void mo27004a(@NonNull RecyclerView.AbstractC0959t tVar, int i);

        /* renamed from: a */
        public boolean m36129a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.AbstractC0959t tVar2) {
            return true;
        }

        /* renamed from: b */
        public float m36128b(float f) {
            return f;
        }

        /* renamed from: b */
        public float mo26998b(@NonNull RecyclerView.AbstractC0959t tVar) {
            return 0.5f;
        }

        /* renamed from: b */
        public boolean mo27001b() {
            return true;
        }

        /* renamed from: b */
        public abstract boolean mo26996b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, @NonNull RecyclerView.AbstractC0959t tVar2);

        /* renamed from: c */
        public boolean mo26995c() {
            return true;
        }

        /* renamed from: d */
        public int m36122d() {
            return 0;
        }

        /* renamed from: d */
        public int m36121d(int i, int i2) {
            int i3 = i & f7995c;
            if (i3 == 0) {
                return i;
            }
            int i4 = i & (~i3);
            if (i2 == 0) {
                return i4 | (i3 >> 2);
            }
            int i5 = i3 >> 1;
            return i4 | ((-3158065) & i5) | ((i5 & f7995c) >> 2);
        }

        @NonNull
        /* renamed from: a */
        public static ItemTouchUIUtil m36138a() {
            return ItemTouchUIUtilImpl.f8020a;
        }

        /* renamed from: b */
        public static int m36127b(int i, int i2) {
            int c = m36124c(0, i2 | i);
            return m36124c(2, i) | m36124c(1, i2) | c;
        }

        /* renamed from: b */
        final int m36125b(RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar) {
            return m36121d(mo27003a(recyclerView, tVar), ViewCompat.m38953p(recyclerView));
        }

        /* renamed from: c */
        boolean m36123c(RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar) {
            return (m36125b(recyclerView, tVar) & ItemTouchHelper.f7953o) != 0;
        }

        /* renamed from: d */
        boolean m36120d(RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar) {
            return (m36125b(recyclerView, tVar) & 65280) != 0;
        }

        /* renamed from: a */
        public RecyclerView.AbstractC0959t m36133a(@NonNull RecyclerView.AbstractC0959t tVar, @NonNull List<RecyclerView.AbstractC0959t> list, int i, int i2) {
            int i3;
            int bottom;
            int top2;
            int abs;
            int left;
            int abs2;
            int right;
            int width = i + tVar.itemView.getWidth();
            int height = i2 + tVar.itemView.getHeight();
            int left2 = i - tVar.itemView.getLeft();
            int top3 = i2 - tVar.itemView.getTop();
            int size = list.size();
            RecyclerView.AbstractC0959t tVar2 = null;
            int i4 = -1;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0959t tVar3 = list.get(i5);
                if (left2 <= 0 || (right = tVar3.itemView.getRight() - width) >= 0 || tVar3.itemView.getRight() <= tVar.itemView.getRight() || (i3 = Math.abs(right)) <= i4) {
                    i3 = i4;
                } else {
                    tVar2 = tVar3;
                }
                if (left2 < 0 && (left = tVar3.itemView.getLeft() - i) > 0 && tVar3.itemView.getLeft() < tVar.itemView.getLeft() && (abs2 = Math.abs(left)) > i3) {
                    i3 = abs2;
                    tVar2 = tVar3;
                }
                if (top3 < 0 && (top2 = tVar3.itemView.getTop() - i2) > 0 && tVar3.itemView.getTop() < tVar.itemView.getTop() && (abs = Math.abs(top2)) > i3) {
                    i3 = abs;
                    tVar2 = tVar3;
                }
                if (top3 <= 0 || (bottom = tVar3.itemView.getBottom() - height) >= 0 || tVar3.itemView.getBottom() <= tVar.itemView.getBottom() || (i4 = Math.abs(bottom)) <= i3) {
                    i4 = i3;
                } else {
                    tVar2 = tVar3;
                }
            }
            return tVar2;
        }

        /* renamed from: b */
        public void mo26997b(@Nullable RecyclerView.AbstractC0959t tVar, int i) {
            if (tVar != null) {
                ItemTouchUIUtilImpl.f8020a.mo36105b(tVar.itemView);
            }
        }

        /* renamed from: a */
        private int m36132a(RecyclerView recyclerView) {
            if (this.f8000h == -1) {
                this.f8000h = recyclerView.getResources().getDimensionPixelSize(C0911R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f8000h;
        }

        /* renamed from: a */
        public void mo27002a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, int i, @NonNull RecyclerView.AbstractC0959t tVar2, int i2, int i3, int i4) {
            RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof AbstractC1041e) {
                ((AbstractC1041e) layoutManager).prepareForDrop(tVar.itemView, tVar2.itemView, i3, i4);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(tVar2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedRight(tVar2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(tVar2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedBottom(tVar2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
        }

        /* renamed from: a */
        void m36134a(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar, List<C1038c> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C1038c cVar = list.get(i2);
                cVar.m36114c();
                int save = canvas.save();
                m36135a(canvas, recyclerView, cVar.f8008h, cVar.f8013m, cVar.f8014n, cVar.f8009i, false);
                canvas.restoreToCount(save);
            }
            if (tVar != null) {
                int save2 = canvas.save();
                m36135a(canvas, recyclerView, tVar, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        /* renamed from: b */
        void m36126b(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar, List<C1038c> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C1038c cVar = list.get(i2);
                int save = canvas.save();
                mo26999b(canvas, recyclerView, cVar.f8008h, cVar.f8013m, cVar.f8014n, cVar.f8009i, false);
                canvas.restoreToCount(save);
            }
            if (tVar != null) {
                int save2 = canvas.save();
                mo26999b(canvas, recyclerView, tVar, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C1038c cVar2 = list.get(i3);
                if (cVar2.f8016p && !cVar2.f8012l) {
                    list.remove(i3);
                } else if (!cVar2.f8016p) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        /* renamed from: e */
        public void mo26991e(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
            ItemTouchUIUtilImpl.f8020a.mo36108a(tVar.itemView);
        }

        /* renamed from: a */
        public void m36135a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f8020a.mo36109a(canvas, recyclerView, tVar.itemView, f, f2, i, z);
        }

        /* renamed from: b */
        public void mo26999b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.AbstractC0959t tVar, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f8020a.mo36106b(canvas, recyclerView, tVar.itemView, f, f2, i, z);
        }

        /* renamed from: a */
        public long m36131a(@NonNull RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            if (i == 8) {
                return itemAnimator.m36746e();
            }
            return itemAnimator.m36742g();
        }

        /* renamed from: a */
        public int m36130a(@NonNull RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * m36132a(recyclerView) * f7998f.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= 2000) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * f7997e.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1040d extends AbstractC1034a {

        /* renamed from: d */
        private int f8018d;

        /* renamed from: e */
        private int f8019e;

        public AbstractC1040d(int i, int i2) {
            this.f8018d = i2;
            this.f8019e = i;
        }

        /* renamed from: a */
        public void m36113a(int i) {
            this.f8018d = i;
        }

        /* renamed from: b */
        public void m36112b(int i) {
            this.f8019e = i;
        }

        /* renamed from: f */
        public int m36111f(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
            return this.f8018d;
        }

        /* renamed from: g */
        public int m36110g(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
            return this.f8019e;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC1034a
        /* renamed from: a */
        public int mo27003a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0959t tVar) {
            return m36127b(m36110g(recyclerView, tVar), m36111f(recyclerView, tVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$b */
    /* loaded from: classes.dex */
    public class C1037b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: b */
        private boolean f8002b = true;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        C1037b() {
        }

        /* renamed from: a */
        void m36119a() {
            this.f8002b = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View a;
            RecyclerView.AbstractC0959t childViewHolder;
            if (this.f8002b && (a = ItemTouchHelper.this.m36164a(motionEvent)) != null && (childViewHolder = ItemTouchHelper.this.f7983z.getChildViewHolder(a)) != null && ItemTouchHelper.this.f7980w.m36123c(ItemTouchHelper.this.f7983z, childViewHolder) && motionEvent.getPointerId(0) == ItemTouchHelper.this.f7979v) {
                int findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f7979v);
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                ItemTouchHelper mVar = ItemTouchHelper.this;
                mVar.f7975r = x;
                mVar.f7976s = y;
                mVar.f7978u = 0.0f;
                mVar.f7977t = 0.0f;
                if (mVar.f7980w.mo27001b()) {
                    ItemTouchHelper.this.m36159a(childViewHolder, 2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ItemTouchHelper.java */
    @VisibleForTesting
    /* renamed from: androidx.recyclerview.widget.m$c */
    /* loaded from: classes.dex */
    public static class C1038c implements Animator.AnimatorListener {

        /* renamed from: a */
        private float f8003a;

        /* renamed from: d */
        final float f8004d;

        /* renamed from: e */
        final float f8005e;

        /* renamed from: f */
        final float f8006f;

        /* renamed from: g */
        final float f8007g;

        /* renamed from: h */
        final RecyclerView.AbstractC0959t f8008h;

        /* renamed from: i */
        final int f8009i;

        /* renamed from: k */
        final int f8011k;

        /* renamed from: l */
        boolean f8012l;

        /* renamed from: m */
        float f8013m;

        /* renamed from: n */
        float f8014n;

        /* renamed from: o */
        boolean f8015o = false;

        /* renamed from: p */
        boolean f8016p = false;
        @VisibleForTesting

        /* renamed from: j */
        final ValueAnimator f8010j = ValueAnimator.ofFloat(0.0f, 1.0f);

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C1038c(RecyclerView.AbstractC0959t tVar, int i, int i2, float f, float f2, float f3, float f4) {
            this.f8009i = i2;
            this.f8011k = i;
            this.f8008h = tVar;
            this.f8004d = f;
            this.f8005e = f2;
            this.f8006f = f3;
            this.f8007g = f4;
            this.f8010j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.m.c.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C1038c.this.m36117a(valueAnimator.getAnimatedFraction());
                }
            });
            this.f8010j.setTarget(tVar.itemView);
            this.f8010j.addListener(this);
            m36117a(0.0f);
        }

        /* renamed from: a */
        public void m36116a(long j) {
            this.f8010j.setDuration(j);
        }

        /* renamed from: a */
        public void m36118a() {
            this.f8008h.setIsRecyclable(false);
            this.f8010j.start();
        }

        /* renamed from: b */
        public void m36115b() {
            this.f8010j.cancel();
        }

        /* renamed from: a */
        public void m36117a(float f) {
            this.f8003a = f;
        }

        /* renamed from: c */
        public void m36114c() {
            float f = this.f8004d;
            float f2 = this.f8006f;
            if (f == f2) {
                this.f8013m = this.f8008h.itemView.getTranslationX();
            } else {
                this.f8013m = f + (this.f8003a * (f2 - f));
            }
            float f3 = this.f8005e;
            float f4 = this.f8007g;
            if (f3 == f4) {
                this.f8014n = this.f8008h.itemView.getTranslationY();
            } else {
                this.f8014n = f3 + (this.f8003a * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f8016p) {
                this.f8008h.setIsRecyclable(true);
            }
            this.f8016p = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m36117a(1.0f);
        }
    }
}
