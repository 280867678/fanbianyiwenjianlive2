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
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.C0785R;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: classes.dex */
public class ItemTouchHelper extends RecyclerView.AbstractC0810f implements RecyclerView.AbstractC0816h {

    /* renamed from: F */
    private static final String f6645F = "ItemTouchHelper";

    /* renamed from: G */
    private static final boolean f6646G = false;

    /* renamed from: H */
    private static final int f6647H = -1;

    /* renamed from: I */
    private static final int f6648I = 255;

    /* renamed from: J */
    private static final int f6649J = 1000;

    /* renamed from: a */
    public static final int f6650a = 1;

    /* renamed from: b */
    public static final int f6651b = 2;

    /* renamed from: c */
    public static final int f6652c = 4;

    /* renamed from: d */
    public static final int f6653d = 8;

    /* renamed from: e */
    public static final int f6654e = 16;

    /* renamed from: f */
    public static final int f6655f = 32;

    /* renamed from: g */
    public static final int f6656g = 0;

    /* renamed from: h */
    public static final int f6657h = 1;

    /* renamed from: i */
    public static final int f6658i = 2;

    /* renamed from: j */
    public static final int f6659j = 2;

    /* renamed from: k */
    public static final int f6660k = 4;

    /* renamed from: l */
    public static final int f6661l = 8;

    /* renamed from: m */
    static final int f6662m = 8;

    /* renamed from: n */
    static final int f6663n = 65280;

    /* renamed from: o */
    static final int f6664o = 16711680;

    /* renamed from: B */
    VelocityTracker f6666B;

    /* renamed from: E */
    GestureDetectorCompat f6669E;

    /* renamed from: L */
    private float f6671L;

    /* renamed from: M */
    private float f6672M;

    /* renamed from: N */
    private float f6673N;

    /* renamed from: O */
    private float f6674O;

    /* renamed from: Q */
    private int f6676Q;

    /* renamed from: R */
    private List<RecyclerView.AbstractC0832u> f6677R;

    /* renamed from: S */
    private List<Integer> f6678S;

    /* renamed from: U */
    private C0894b f6680U;

    /* renamed from: W */
    private Rect f6682W;

    /* renamed from: X */
    private long f6683X;

    /* renamed from: r */
    float f6686r;

    /* renamed from: s */
    float f6687s;

    /* renamed from: t */
    float f6688t;

    /* renamed from: u */
    float f6689u;
    @NonNull

    /* renamed from: w */
    AbstractC0891a f6691w;

    /* renamed from: x */
    int f6692x;

    /* renamed from: z */
    RecyclerView f6694z;

    /* renamed from: p */
    final List<View> f6684p = new ArrayList();

    /* renamed from: K */
    private final float[] f6670K = new float[2];

    /* renamed from: q */
    RecyclerView.AbstractC0832u f6685q = null;

    /* renamed from: v */
    int f6690v = -1;

    /* renamed from: P */
    private int f6675P = 0;

    /* renamed from: y */
    List<C0895c> f6693y = new ArrayList();

    /* renamed from: A */
    final Runnable f6665A = new Runnable() { // from class: androidx.recyclerview.widget.m.1
        @Override // java.lang.Runnable
        public void run() {
            if (ItemTouchHelper.this.f6685q != null && ItemTouchHelper.this.m32100b()) {
                if (ItemTouchHelper.this.f6685q != null) {
                    ItemTouchHelper mVar = ItemTouchHelper.this;
                    mVar.m32106a(mVar.f6685q);
                }
                ItemTouchHelper.this.f6694z.removeCallbacks(ItemTouchHelper.this.f6665A);
                ViewCompat.m35285a(ItemTouchHelper.this.f6694z, this);
            }
        }
    };

    /* renamed from: T */
    private RecyclerView.AbstractC0808d f6679T = null;

    /* renamed from: C */
    View f6667C = null;

    /* renamed from: D */
    int f6668D = -1;

    /* renamed from: V */
    private final RecyclerView.AbstractC0818j f6681V = new RecyclerView.AbstractC0818j() { // from class: androidx.recyclerview.widget.m.2
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: a */
        public boolean mo7829a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int findPointerIndex;
            C0895c b;
            ItemTouchHelper.this.f6669E.m34713a(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                ItemTouchHelper.this.f6690v = motionEvent.getPointerId(0);
                ItemTouchHelper.this.f6686r = motionEvent.getX();
                ItemTouchHelper.this.f6687s = motionEvent.getY();
                ItemTouchHelper.this.m32095c();
                if (ItemTouchHelper.this.f6685q == null && (b = ItemTouchHelper.this.m32098b(motionEvent)) != null) {
                    ItemTouchHelper.this.f6686r -= b.f6724l;
                    ItemTouchHelper.this.f6687s -= b.f6725m;
                    ItemTouchHelper.this.m32104a(b.f6720h, true);
                    if (ItemTouchHelper.this.f6684p.remove(b.f6720h.f6243a)) {
                        ItemTouchHelper.this.f6691w.m32054e(ItemTouchHelper.this.f6694z, b.f6720h);
                    }
                    ItemTouchHelper.this.m32105a(b.f6720h, b.f6721i);
                    ItemTouchHelper mVar = ItemTouchHelper.this;
                    mVar.m32108a(motionEvent, mVar.f6692x, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper mVar2 = ItemTouchHelper.this;
                mVar2.f6690v = -1;
                mVar2.m32105a((RecyclerView.AbstractC0832u) null, 0);
            } else if (ItemTouchHelper.this.f6690v != -1 && (findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f6690v)) >= 0) {
                ItemTouchHelper.this.m32110a(actionMasked, motionEvent, findPointerIndex);
            }
            if (ItemTouchHelper.this.f6666B != null) {
                ItemTouchHelper.this.f6666B.addMovement(motionEvent);
            }
            return ItemTouchHelper.this.f6685q != null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: b */
        public void mo7826b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            ItemTouchHelper.this.f6669E.m34713a(motionEvent);
            if (ItemTouchHelper.this.f6666B != null) {
                ItemTouchHelper.this.f6666B.addMovement(motionEvent);
            }
            if (ItemTouchHelper.this.f6690v != -1) {
                int actionMasked = motionEvent.getActionMasked();
                int findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f6690v);
                if (findPointerIndex >= 0) {
                    ItemTouchHelper.this.m32110a(actionMasked, motionEvent, findPointerIndex);
                }
                RecyclerView.AbstractC0832u uVar = ItemTouchHelper.this.f6685q;
                if (uVar != null) {
                    int i = 0;
                    if (actionMasked != 6) {
                        switch (actionMasked) {
                            case 1:
                                break;
                            case 2:
                                if (findPointerIndex >= 0) {
                                    ItemTouchHelper mVar = ItemTouchHelper.this;
                                    mVar.m32108a(motionEvent, mVar.f6692x, findPointerIndex);
                                    ItemTouchHelper.this.m32106a(uVar);
                                    ItemTouchHelper.this.f6694z.removeCallbacks(ItemTouchHelper.this.f6665A);
                                    ItemTouchHelper.this.f6665A.run();
                                    ItemTouchHelper.this.f6694z.invalidate();
                                    return;
                                }
                                return;
                            case 3:
                                if (ItemTouchHelper.this.f6666B != null) {
                                    ItemTouchHelper.this.f6666B.clear();
                                    break;
                                }
                                break;
                            default:
                                return;
                        }
                        ItemTouchHelper.this.m32105a((RecyclerView.AbstractC0832u) null, 0);
                        ItemTouchHelper.this.f6690v = -1;
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == ItemTouchHelper.this.f6690v) {
                        if (actionIndex == 0) {
                            i = 1;
                        }
                        ItemTouchHelper.this.f6690v = motionEvent.getPointerId(i);
                        ItemTouchHelper mVar2 = ItemTouchHelper.this;
                        mVar2.m32108a(motionEvent, mVar2.f6692x, actionIndex);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: a */
        public void mo7828a(boolean z) {
            if (z) {
                ItemTouchHelper.this.m32105a((RecyclerView.AbstractC0832u) null, 0);
            }
        }
    };

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$e */
    /* loaded from: classes.dex */
    public interface AbstractC0898e {
        /* renamed from: a */
        void mo32042a(@NonNull View view, @NonNull View view2, int i, int i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0816h
    /* renamed from: a */
    public void mo7745a(@NonNull View view) {
    }

    public ItemTouchHelper(@NonNull AbstractC0891a aVar) {
        this.f6691w = aVar;
    }

    /* renamed from: a */
    private static boolean m32107a(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    /* renamed from: a */
    public void m32103a(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f6694z;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m32088e();
            }
            this.f6694z = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f6671L = resources.getDimension(C0785R.dimen.item_touch_helper_swipe_escape_velocity);
                this.f6672M = resources.getDimension(C0785R.dimen.item_touch_helper_swipe_escape_max_velocity);
                m32090d();
            }
        }
    }

    /* renamed from: d */
    private void m32090d() {
        this.f6676Q = ViewConfiguration.get(this.f6694z.getContext()).getScaledTouchSlop();
        this.f6694z.m32970a((RecyclerView.AbstractC0810f) this);
        this.f6694z.m32967a(this.f6681V);
        this.f6694z.m32968a((RecyclerView.AbstractC0816h) this);
        m32086f();
    }

    /* renamed from: e */
    private void m32088e() {
        this.f6694z.m32947b((RecyclerView.AbstractC0810f) this);
        this.f6694z.m32945b(this.f6681V);
        this.f6694z.m32946b((RecyclerView.AbstractC0816h) this);
        for (int size = this.f6693y.size() - 1; size >= 0; size--) {
            this.f6691w.m32054e(this.f6694z, this.f6693y.get(0).f6720h);
        }
        this.f6693y.clear();
        this.f6667C = null;
        this.f6668D = -1;
        m32084h();
        m32085g();
    }

    /* renamed from: f */
    private void m32086f() {
        this.f6680U = new C0894b();
        this.f6669E = new GestureDetectorCompat(this.f6694z.getContext(), this.f6680U);
    }

    /* renamed from: g */
    private void m32085g() {
        C0894b bVar = this.f6680U;
        if (bVar != null) {
            bVar.m32053a();
            this.f6680U = null;
        }
        if (this.f6669E != null) {
            this.f6669E = null;
        }
    }

    /* renamed from: a */
    private void m32101a(float[] fArr) {
        if ((this.f6692x & 12) != 0) {
            fArr[0] = (this.f6673N + this.f6688t) - this.f6685q.f6243a.getLeft();
        } else {
            fArr[0] = this.f6685q.f6243a.getTranslationX();
        }
        if ((this.f6692x & 3) != 0) {
            fArr[1] = (this.f6674O + this.f6689u) - this.f6685q.f6243a.getTop();
        } else {
            fArr[1] = this.f6685q.f6243a.getTranslationY();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: b */
    public void mo32099b(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        float f;
        float f2;
        if (this.f6685q != null) {
            m32101a(this.f6670K);
            float[] fArr = this.f6670K;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f6691w.m32065b(canvas, recyclerView, this.f6685q, this.f6693y, this.f6675P, f2, f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo9188a(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        float f;
        float f2;
        this.f6668D = -1;
        if (this.f6685q != null) {
            m32101a(this.f6670K);
            float[] fArr = this.f6670K;
            f2 = fArr[0];
            f = fArr[1];
        } else {
            f2 = 0.0f;
            f = 0.0f;
        }
        this.f6691w.m32078a(canvas, recyclerView, this.f6685q, this.f6693y, this.f6675P, f2, f);
    }

    /* renamed from: a */
    void m32105a(@Nullable RecyclerView.AbstractC0832u uVar, int i) {
        boolean z;
        boolean z2;
        float f;
        float f2;
        if (uVar != this.f6685q || i != this.f6675P) {
            this.f6683X = Long.MIN_VALUE;
            int i2 = this.f6675P;
            m32104a(uVar, true);
            this.f6675P = i;
            if (i == 2) {
                if (uVar != null) {
                    this.f6667C = uVar.f6243a;
                    m32083i();
                } else {
                    throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
                }
            }
            int i3 = (1 << ((i * 8) + 8)) - 1;
            final RecyclerView.AbstractC0832u uVar2 = this.f6685q;
            if (uVar2 != null) {
                if (uVar2.f6243a.getParent() != null) {
                    final int e = i2 == 2 ? 0 : m32087e(uVar2);
                    m32084h();
                    if (e != 4 && e != 8 && e != 16 && e != 32) {
                        switch (e) {
                            case 1:
                            case 2:
                                f = Math.signum(this.f6689u) * this.f6694z.getHeight();
                                f2 = 0.0f;
                                break;
                            default:
                                f2 = 0.0f;
                                f = 0.0f;
                                break;
                        }
                    } else {
                        f2 = Math.signum(this.f6688t) * this.f6694z.getWidth();
                        f = 0.0f;
                    }
                    int i4 = i2 == 2 ? 8 : e > 0 ? 2 : 4;
                    m32101a(this.f6670K);
                    float[] fArr = this.f6670K;
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    C0895c cVar = new C0895c(uVar2, i4, i2, f3, f4, f2, f) { // from class: androidx.recyclerview.widget.m.3
                        @Override // androidx.recyclerview.widget.ItemTouchHelper.C0895c, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            if (!this.f6726n) {
                                if (e <= 0) {
                                    ItemTouchHelper.this.f6691w.m32054e(ItemTouchHelper.this.f6694z, uVar2);
                                } else {
                                    ItemTouchHelper.this.f6684p.add(uVar2.f6243a);
                                    this.f6723k = true;
                                    int i5 = e;
                                    if (i5 > 0) {
                                        ItemTouchHelper.this.m32102a(this, i5);
                                    }
                                }
                                if (ItemTouchHelper.this.f6667C == uVar2.f6243a) {
                                    ItemTouchHelper.this.m32093c(uVar2.f6243a);
                                }
                            }
                        }
                    };
                    cVar.m32050a(this.f6691w.m32073a(this.f6694z, i4, f2 - f3, f - f4));
                    this.f6693y.add(cVar);
                    cVar.m32052a();
                    z = true;
                } else {
                    m32093c(uVar2.f6243a);
                    this.f6691w.m32054e(this.f6694z, uVar2);
                    z = false;
                }
                this.f6685q = null;
            } else {
                z = false;
            }
            if (uVar != null) {
                this.f6692x = (this.f6691w.m32062b(this.f6694z, uVar) & i3) >> (this.f6675P * 8);
                this.f6673N = uVar.f6243a.getLeft();
                this.f6674O = uVar.f6243a.getTop();
                this.f6685q = uVar;
                if (i == 2) {
                    z2 = false;
                    this.f6685q.f6243a.performHapticFeedback(0);
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            ViewParent parent = this.f6694z.getParent();
            if (parent != null) {
                if (this.f6685q != null) {
                    z2 = true;
                }
                parent.requestDisallowInterceptTouchEvent(z2);
            }
            if (!z) {
                this.f6694z.getLayoutManager().m32807Z();
            }
            this.f6691w.m32063b(this.f6685q, this.f6675P);
            this.f6694z.invalidate();
        }
    }

    /* renamed from: a */
    void m32102a(final C0895c cVar, final int i) {
        this.f6694z.post(new Runnable() { // from class: androidx.recyclerview.widget.m.4
            @Override // java.lang.Runnable
            public void run() {
                if (ItemTouchHelper.this.f6694z != null && ItemTouchHelper.this.f6694z.isAttachedToWindow() && !cVar.f6726n && cVar.f6720h.m32579f() != -1) {
                    RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.f6694z.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.m32874a((RecyclerView.ItemAnimator.AbstractC0801a) null)) && !ItemTouchHelper.this.m32111a()) {
                        ItemTouchHelper.this.f6691w.m32076a(cVar.f6720h, i);
                    } else {
                        ItemTouchHelper.this.f6694z.post(this);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    boolean m32111a() {
        int size = this.f6693y.size();
        for (int i = 0; i < size; i++) {
            if (!this.f6693y.get(i).f6727o) {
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
    boolean m32100b() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.m32100b():boolean");
    }

    /* renamed from: d */
    private List<RecyclerView.AbstractC0832u> m32089d(RecyclerView.AbstractC0832u uVar) {
        RecyclerView.AbstractC0832u uVar2 = uVar;
        List<RecyclerView.AbstractC0832u> list = this.f6677R;
        if (list == null) {
            this.f6677R = new ArrayList();
            this.f6678S = new ArrayList();
        } else {
            list.clear();
            this.f6678S.clear();
        }
        int d = this.f6691w.m32057d();
        int round = Math.round(this.f6673N + this.f6688t) - d;
        int round2 = Math.round(this.f6674O + this.f6689u) - d;
        int i = d * 2;
        int width = uVar2.f6243a.getWidth() + round + i;
        int height = uVar2.f6243a.getHeight() + round2 + i;
        int i2 = (round + width) / 2;
        int i3 = (round2 + height) / 2;
        RecyclerView.AbstractC0811g layoutManager = this.f6694z.getLayoutManager();
        int G = layoutManager.m32825G();
        int i4 = 0;
        while (i4 < G) {
            View j = layoutManager.m32732j(i4);
            if (j != uVar2.f6243a && j.getBottom() >= round2 && j.getTop() <= height && j.getRight() >= round && j.getLeft() <= width) {
                RecyclerView.AbstractC0832u b = this.f6694z.m32949b(j);
                if (this.f6691w.m32070a(this.f6694z, this.f6685q, b)) {
                    int abs = Math.abs(i2 - ((j.getLeft() + j.getRight()) / 2));
                    int abs2 = Math.abs(i3 - ((j.getTop() + j.getBottom()) / 2));
                    int i5 = (abs * abs) + (abs2 * abs2);
                    int size = this.f6677R.size();
                    int i6 = 0;
                    for (int i7 = 0; i7 < size && i5 > this.f6678S.get(i7).intValue(); i7++) {
                        i6++;
                    }
                    this.f6677R.add(i6, b);
                    this.f6678S.add(i6, Integer.valueOf(i5));
                }
            }
            i4++;
            uVar2 = uVar;
        }
        return this.f6677R;
    }

    /* renamed from: a */
    void m32106a(RecyclerView.AbstractC0832u uVar) {
        if (!this.f6694z.isLayoutRequested() && this.f6675P == 2) {
            float b = this.f6691w.m32064b(uVar);
            int i = (int) (this.f6673N + this.f6688t);
            int i2 = (int) (this.f6674O + this.f6689u);
            if (Math.abs(i2 - uVar.f6243a.getTop()) >= uVar.f6243a.getHeight() * b || Math.abs(i - uVar.f6243a.getLeft()) >= uVar.f6243a.getWidth() * b) {
                List<RecyclerView.AbstractC0832u> d = m32089d(uVar);
                if (d.size() != 0) {
                    RecyclerView.AbstractC0832u a = this.f6691w.m32075a(uVar, d, i, i2);
                    if (a == null) {
                        this.f6677R.clear();
                        this.f6678S.clear();
                        return;
                    }
                    int f = a.m32579f();
                    int f2 = uVar.m32579f();
                    if (this.f6691w.m32061b(this.f6694z, uVar, a)) {
                        this.f6691w.m32071a(this.f6694z, uVar, f2, a, f, i, i2);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0816h
    /* renamed from: b */
    public void mo7744b(@NonNull View view) {
        m32093c(view);
        RecyclerView.AbstractC0832u b = this.f6694z.m32949b(view);
        if (b != null) {
            RecyclerView.AbstractC0832u uVar = this.f6685q;
            if (uVar == null || b != uVar) {
                m32104a(b, false);
                if (this.f6684p.remove(b.f6243a)) {
                    this.f6691w.m32054e(this.f6694z, b);
                    return;
                }
                return;
            }
            m32105a((RecyclerView.AbstractC0832u) null, 0);
        }
    }

    /* renamed from: a */
    void m32104a(RecyclerView.AbstractC0832u uVar, boolean z) {
        for (int size = this.f6693y.size() - 1; size >= 0; size--) {
            C0895c cVar = this.f6693y.get(size);
            if (cVar.f6720h == uVar) {
                cVar.f6726n |= z;
                if (!cVar.f6727o) {
                    cVar.m32049b();
                }
                this.f6693y.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0810f
    /* renamed from: a */
    public void mo6142a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0829r rVar) {
        rect.setEmpty();
    }

    /* renamed from: c */
    void m32095c() {
        VelocityTracker velocityTracker = this.f6666B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f6666B = VelocityTracker.obtain();
    }

    /* renamed from: h */
    private void m32084h() {
        VelocityTracker velocityTracker = this.f6666B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6666B = null;
        }
    }

    /* renamed from: c */
    private RecyclerView.AbstractC0832u m32094c(MotionEvent motionEvent) {
        View a;
        RecyclerView.AbstractC0811g layoutManager = this.f6694z.getLayoutManager();
        int i = this.f6690v;
        if (i == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f6686r);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f6687s);
        int i2 = this.f6676Q;
        if (abs < i2 && abs2 < i2) {
            return null;
        }
        if (abs > abs2 && layoutManager.mo11857h()) {
            return null;
        }
        if ((abs2 <= abs || !layoutManager.mo7841i()) && (a = m32109a(motionEvent)) != null) {
            return this.f6694z.m32949b(a);
        }
        return null;
    }

    /* renamed from: a */
    void m32110a(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.AbstractC0832u c;
        int b;
        if (this.f6685q == null && i == 2 && this.f6675P != 2 && this.f6691w.m32060c() && this.f6694z.getScrollState() != 1 && (c = m32094c(motionEvent)) != null && (b = (this.f6691w.m32062b(this.f6694z, c) & 65280) >> 8) != 0) {
            float x = motionEvent.getX(i2);
            float y = motionEvent.getY(i2);
            float f = x - this.f6686r;
            float f2 = y - this.f6687s;
            float abs = Math.abs(f);
            float abs2 = Math.abs(f2);
            int i3 = this.f6676Q;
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
                this.f6689u = 0.0f;
                this.f6688t = 0.0f;
                this.f6690v = motionEvent.getPointerId(0);
                m32105a(c, 1);
            }
        }
    }

    /* renamed from: a */
    View m32109a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.AbstractC0832u uVar = this.f6685q;
        if (uVar != null) {
            View view = uVar.f6243a;
            if (m32107a(view, x, y, this.f6673N + this.f6688t, this.f6674O + this.f6689u)) {
                return view;
            }
        }
        for (int size = this.f6693y.size() - 1; size >= 0; size--) {
            C0895c cVar = this.f6693y.get(size);
            View view2 = cVar.f6720h.f6243a;
            if (m32107a(view2, x, y, cVar.f6724l, cVar.f6725m)) {
                return view2;
            }
        }
        return this.f6694z.m32995a(x, y);
    }

    /* renamed from: b */
    public void m32097b(@NonNull RecyclerView.AbstractC0832u uVar) {
        if (!this.f6691w.m32058c(this.f6694z, uVar)) {
            Log.e(f6645F, "Start drag has been called but dragging is not enabled");
        } else if (uVar.f6243a.getParent() != this.f6694z) {
            Log.e(f6645F, "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            m32095c();
            this.f6689u = 0.0f;
            this.f6688t = 0.0f;
            m32105a(uVar, 2);
        }
    }

    /* renamed from: c */
    public void m32092c(@NonNull RecyclerView.AbstractC0832u uVar) {
        if (!this.f6691w.m32055d(this.f6694z, uVar)) {
            Log.e(f6645F, "Start swipe has been called but swiping is not enabled");
        } else if (uVar.f6243a.getParent() != this.f6694z) {
            Log.e(f6645F, "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
        } else {
            m32095c();
            this.f6689u = 0.0f;
            this.f6688t = 0.0f;
            m32105a(uVar, 1);
        }
    }

    /* renamed from: b */
    C0895c m32098b(MotionEvent motionEvent) {
        if (this.f6693y.isEmpty()) {
            return null;
        }
        View a = m32109a(motionEvent);
        for (int size = this.f6693y.size() - 1; size >= 0; size--) {
            C0895c cVar = this.f6693y.get(size);
            if (cVar.f6720h.f6243a == a) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    void m32108a(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        this.f6688t = x - this.f6686r;
        this.f6689u = y - this.f6687s;
        if ((i & 4) == 0) {
            this.f6688t = Math.max(0.0f, this.f6688t);
        }
        if ((i & 8) == 0) {
            this.f6688t = Math.min(0.0f, this.f6688t);
        }
        if ((i & 1) == 0) {
            this.f6689u = Math.max(0.0f, this.f6689u);
        }
        if ((i & 2) == 0) {
            this.f6689u = Math.min(0.0f, this.f6689u);
        }
    }

    /* renamed from: e */
    private int m32087e(RecyclerView.AbstractC0832u uVar) {
        if (this.f6675P == 2) {
            return 0;
        }
        int a = this.f6691w.mo32046a(this.f6694z, uVar);
        int d = (this.f6691w.m32056d(a, ViewCompat.m35191p(this.f6694z)) & 65280) >> 8;
        if (d == 0) {
            return 0;
        }
        int i = (a & 65280) >> 8;
        if (Math.abs(this.f6688t) > Math.abs(this.f6689u)) {
            int b = m32096b(uVar, d);
            if (b > 0) {
                return (i & b) == 0 ? AbstractC0891a.m32080a(b, ViewCompat.m35191p(this.f6694z)) : b;
            }
            int c = m32091c(uVar, d);
            if (c > 0) {
                return c;
            }
        } else {
            int c2 = m32091c(uVar, d);
            if (c2 > 0) {
                return c2;
            }
            int b2 = m32096b(uVar, d);
            if (b2 > 0) {
                return (i & b2) == 0 ? AbstractC0891a.m32080a(b2, ViewCompat.m35191p(this.f6694z)) : b2;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private int m32096b(RecyclerView.AbstractC0832u uVar, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = 8;
        int i3 = this.f6688t > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f6666B;
        if (velocityTracker != null && this.f6690v > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f6691w.m32068b(this.f6672M));
            float xVelocity = this.f6666B.getXVelocity(this.f6690v);
            float yVelocity = this.f6666B.getYVelocity(this.f6690v);
            if (xVelocity <= 0.0f) {
                i2 = 4;
            }
            float abs = Math.abs(xVelocity);
            if ((i2 & i) != 0 && i3 == i2 && abs >= this.f6691w.m32081a(this.f6671L) && abs > Math.abs(yVelocity)) {
                return i2;
            }
        }
        float width = this.f6694z.getWidth() * this.f6691w.m32077a(uVar);
        if ((i & i3) == 0 || Math.abs(this.f6688t) <= width) {
            return 0;
        }
        return i3;
    }

    /* renamed from: c */
    private int m32091c(RecyclerView.AbstractC0832u uVar, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = 2;
        int i3 = this.f6689u > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f6666B;
        if (velocityTracker != null && this.f6690v > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f6691w.m32068b(this.f6672M));
            float xVelocity = this.f6666B.getXVelocity(this.f6690v);
            float yVelocity = this.f6666B.getYVelocity(this.f6690v);
            if (yVelocity <= 0.0f) {
                i2 = 1;
            }
            float abs = Math.abs(yVelocity);
            if ((i2 & i) != 0 && i2 == i3 && abs >= this.f6691w.m32081a(this.f6671L) && abs > Math.abs(xVelocity)) {
                return i2;
            }
        }
        float height = this.f6694z.getHeight() * this.f6691w.m32077a(uVar);
        if ((i & i3) == 0 || Math.abs(this.f6689u) <= height) {
            return 0;
        }
        return i3;
    }

    /* renamed from: i */
    private void m32083i() {
        if (Build.VERSION.SDK_INT < 21) {
            if (this.f6679T == null) {
                this.f6679T = new RecyclerView.AbstractC0808d() { // from class: androidx.recyclerview.widget.m.5
                    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0808d
                    /* renamed from: a */
                    public int mo24107a(int i, int i2) {
                        if (ItemTouchHelper.this.f6667C == null) {
                            return i2;
                        }
                        int i3 = ItemTouchHelper.this.f6668D;
                        if (i3 == -1) {
                            i3 = ItemTouchHelper.this.f6694z.indexOfChild(ItemTouchHelper.this.f6667C);
                            ItemTouchHelper.this.f6668D = i3;
                        }
                        return i2 == i + (-1) ? i3 : i2 < i3 ? i2 : i2 + 1;
                    }
                };
            }
            this.f6694z.setChildDrawingOrderCallback(this.f6679T);
        }
    }

    /* renamed from: c */
    void m32093c(View view) {
        if (view == this.f6667C) {
            this.f6667C = null;
            if (this.f6679T != null) {
                this.f6694z.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0891a {

        /* renamed from: a */
        public static final int f6704a = 200;

        /* renamed from: b */
        public static final int f6705b = 250;

        /* renamed from: c */
        static final int f6706c = 3158064;

        /* renamed from: d */
        private static final int f6707d = 789516;

        /* renamed from: e */
        private static final Interpolator f6708e = new Interpolator() { // from class: androidx.recyclerview.widget.m.a.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        };

        /* renamed from: f */
        private static final Interpolator f6709f = new Interpolator() { // from class: androidx.recyclerview.widget.m.a.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };

        /* renamed from: g */
        private static final long f6710g = 2000;

        /* renamed from: h */
        private int f6711h = -1;

        /* renamed from: a */
        public static int m32080a(int i, int i2) {
            int i3 = i & f6707d;
            if (i3 == 0) {
                return i;
            }
            int i4 = i & (~i3);
            if (i2 == 0) {
                return i4 | (i3 << 2);
            }
            int i5 = i3 << 1;
            return i4 | ((-789517) & i5) | ((i5 & f6707d) << 2);
        }

        /* renamed from: c */
        public static int m32059c(int i, int i2) {
            return i2 << (i * 8);
        }

        /* renamed from: a */
        public float m32081a(float f) {
            return f;
        }

        /* renamed from: a */
        public float m32077a(@NonNull RecyclerView.AbstractC0832u uVar) {
            return 0.5f;
        }

        /* renamed from: a */
        public abstract int mo32046a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar);

        /* renamed from: a */
        public abstract void m32076a(@NonNull RecyclerView.AbstractC0832u uVar, int i);

        /* renamed from: a */
        public boolean m32070a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.AbstractC0832u uVar2) {
            return true;
        }

        /* renamed from: b */
        public float m32068b(float f) {
            return f;
        }

        /* renamed from: b */
        public float m32064b(@NonNull RecyclerView.AbstractC0832u uVar) {
            return 0.5f;
        }

        /* renamed from: b */
        public boolean m32069b() {
            return true;
        }

        /* renamed from: b */
        public abstract boolean m32061b(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar, @NonNull RecyclerView.AbstractC0832u uVar2);

        /* renamed from: c */
        public boolean m32060c() {
            return true;
        }

        /* renamed from: d */
        public int m32057d() {
            return 0;
        }

        /* renamed from: d */
        public int m32056d(int i, int i2) {
            int i3 = i & f6706c;
            if (i3 == 0) {
                return i;
            }
            int i4 = i & (~i3);
            if (i2 == 0) {
                return i4 | (i3 >> 2);
            }
            int i5 = i3 >> 1;
            return i4 | ((-3158065) & i5) | ((i5 & f6706c) >> 2);
        }

        @NonNull
        /* renamed from: a */
        public static ItemTouchUIUtil m32082a() {
            return ItemTouchUIUtilImpl.f6731a;
        }

        /* renamed from: b */
        public static int m32067b(int i, int i2) {
            int c = m32059c(0, i2 | i);
            return m32059c(2, i) | m32059c(1, i2) | c;
        }

        /* renamed from: b */
        final int m32062b(RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar) {
            return m32056d(mo32046a(recyclerView, uVar), ViewCompat.m35191p(recyclerView));
        }

        /* renamed from: c */
        boolean m32058c(RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar) {
            return (m32062b(recyclerView, uVar) & ItemTouchHelper.f6664o) != 0;
        }

        /* renamed from: d */
        boolean m32055d(RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar) {
            return (m32062b(recyclerView, uVar) & 65280) != 0;
        }

        /* renamed from: a */
        public RecyclerView.AbstractC0832u m32075a(@NonNull RecyclerView.AbstractC0832u uVar, @NonNull List<RecyclerView.AbstractC0832u> list, int i, int i2) {
            int i3;
            int bottom;
            int top2;
            int abs;
            int left;
            int abs2;
            int right;
            int width = i + uVar.f6243a.getWidth();
            int height = i2 + uVar.f6243a.getHeight();
            int left2 = i - uVar.f6243a.getLeft();
            int top3 = i2 - uVar.f6243a.getTop();
            int size = list.size();
            RecyclerView.AbstractC0832u uVar2 = null;
            int i4 = -1;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView.AbstractC0832u uVar3 = list.get(i5);
                if (left2 <= 0 || (right = uVar3.f6243a.getRight() - width) >= 0 || uVar3.f6243a.getRight() <= uVar.f6243a.getRight() || (i3 = Math.abs(right)) <= i4) {
                    i3 = i4;
                } else {
                    uVar2 = uVar3;
                }
                if (left2 < 0 && (left = uVar3.f6243a.getLeft() - i) > 0 && uVar3.f6243a.getLeft() < uVar.f6243a.getLeft() && (abs2 = Math.abs(left)) > i3) {
                    i3 = abs2;
                    uVar2 = uVar3;
                }
                if (top3 < 0 && (top2 = uVar3.f6243a.getTop() - i2) > 0 && uVar3.f6243a.getTop() < uVar.f6243a.getTop() && (abs = Math.abs(top2)) > i3) {
                    i3 = abs;
                    uVar2 = uVar3;
                }
                if (top3 <= 0 || (bottom = uVar3.f6243a.getBottom() - height) >= 0 || uVar3.f6243a.getBottom() <= uVar.f6243a.getBottom() || (i4 = Math.abs(bottom)) <= i3) {
                    i4 = i3;
                } else {
                    uVar2 = uVar3;
                }
            }
            return uVar2;
        }

        /* renamed from: b */
        public void m32063b(@Nullable RecyclerView.AbstractC0832u uVar, int i) {
            if (uVar != null) {
                ItemTouchUIUtilImpl.f6731a.mo32037b(uVar.f6243a);
            }
        }

        /* renamed from: a */
        private int m32074a(RecyclerView recyclerView) {
            if (this.f6711h == -1) {
                this.f6711h = recyclerView.getResources().getDimensionPixelSize(C0785R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f6711h;
        }

        /* renamed from: a */
        public void m32071a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar, int i, @NonNull RecyclerView.AbstractC0832u uVar2, int i2, int i3, int i4) {
            RecyclerView.AbstractC0811g layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof AbstractC0898e) {
                ((AbstractC0898e) layoutManager).mo32042a(uVar.f6243a, uVar2.f6243a, i3, i4);
                return;
            }
            if (layoutManager.mo11857h()) {
                if (layoutManager.m32726o(uVar2.f6243a) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m32926e(i2);
                }
                if (layoutManager.m32724q(uVar2.f6243a) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m32926e(i2);
                }
            }
            if (layoutManager.mo7841i()) {
                if (layoutManager.m32725p(uVar2.f6243a) <= recyclerView.getPaddingTop()) {
                    recyclerView.m32926e(i2);
                }
                if (layoutManager.m32723r(uVar2.f6243a) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.m32926e(i2);
                }
            }
        }

        /* renamed from: a */
        void m32078a(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar, List<C0895c> list, int i, float f, float f2) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0895c cVar = list.get(i2);
                cVar.m32048c();
                int save = canvas.save();
                m32079a(canvas, recyclerView, cVar.f6720h, cVar.f6724l, cVar.f6725m, cVar.f6721i, false);
                canvas.restoreToCount(save);
            }
            if (uVar != null) {
                int save2 = canvas.save();
                m32079a(canvas, recyclerView, uVar, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        /* renamed from: b */
        void m32065b(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar, List<C0895c> list, int i, float f, float f2) {
            int size = list.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                C0895c cVar = list.get(i2);
                int save = canvas.save();
                m32066b(canvas, recyclerView, cVar.f6720h, cVar.f6724l, cVar.f6725m, cVar.f6721i, false);
                canvas.restoreToCount(save);
            }
            if (uVar != null) {
                int save2 = canvas.save();
                m32066b(canvas, recyclerView, uVar, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0895c cVar2 = list.get(i3);
                if (cVar2.f6727o && !cVar2.f6723k) {
                    list.remove(i3);
                } else if (!cVar2.f6727o) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        /* renamed from: e */
        public void m32054e(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar) {
            ItemTouchUIUtilImpl.f6731a.mo32040a(uVar.f6243a);
        }

        /* renamed from: a */
        public void m32079a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f6731a.mo32041a(canvas, recyclerView, uVar.f6243a, f, f2, i, z);
        }

        /* renamed from: b */
        public void m32066b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.AbstractC0832u uVar, float f, float f2, int i, boolean z) {
            ItemTouchUIUtilImpl.f6731a.mo32038b(canvas, recyclerView, uVar.f6243a, f, f2, i, z);
        }

        /* renamed from: a */
        public long m32073a(@NonNull RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            if (i == 8) {
                return itemAnimator.m32867e();
            }
            return itemAnimator.m32863g();
        }

        /* renamed from: a */
        public int m32072a(@NonNull RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * m32074a(recyclerView) * f6709f.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= 2000) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * f6708e.getInterpolation(f));
            return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
        }
    }

    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0897d extends AbstractC0891a {

        /* renamed from: d */
        private int f6729d;

        /* renamed from: e */
        private int f6730e;

        public AbstractC0897d(int i, int i2) {
            this.f6729d = i2;
            this.f6730e = i;
        }

        /* renamed from: a */
        public void m32047a(int i) {
            this.f6729d = i;
        }

        /* renamed from: b */
        public void m32045b(int i) {
            this.f6730e = i;
        }

        /* renamed from: f */
        public int m32044f(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar) {
            return this.f6729d;
        }

        /* renamed from: g */
        public int m32043g(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar) {
            return this.f6730e;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.AbstractC0891a
        /* renamed from: a */
        public int mo32046a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.AbstractC0832u uVar) {
            return m32067b(m32043g(recyclerView, uVar), m32044f(recyclerView, uVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$b */
    /* loaded from: classes.dex */
    public class C0894b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: b */
        private boolean f6713b = true;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        C0894b() {
        }

        /* renamed from: a */
        void m32053a() {
            this.f6713b = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View a;
            RecyclerView.AbstractC0832u b;
            if (this.f6713b && (a = ItemTouchHelper.this.m32109a(motionEvent)) != null && (b = ItemTouchHelper.this.f6694z.m32949b(a)) != null && ItemTouchHelper.this.f6691w.m32058c(ItemTouchHelper.this.f6694z, b) && motionEvent.getPointerId(0) == ItemTouchHelper.this.f6690v) {
                int findPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.f6690v);
                float x = motionEvent.getX(findPointerIndex);
                float y = motionEvent.getY(findPointerIndex);
                ItemTouchHelper mVar = ItemTouchHelper.this;
                mVar.f6686r = x;
                mVar.f6687s = y;
                mVar.f6689u = 0.0f;
                mVar.f6688t = 0.0f;
                if (mVar.f6691w.m32069b()) {
                    ItemTouchHelper.this.m32105a(b, 2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ItemTouchHelper.java */
    /* renamed from: androidx.recyclerview.widget.m$c */
    /* loaded from: classes.dex */
    public static class C0895c implements Animator.AnimatorListener {

        /* renamed from: b */
        private float f6715b;

        /* renamed from: d */
        final float f6716d;

        /* renamed from: e */
        final float f6717e;

        /* renamed from: f */
        final float f6718f;

        /* renamed from: g */
        final float f6719g;

        /* renamed from: h */
        final RecyclerView.AbstractC0832u f6720h;

        /* renamed from: i */
        final int f6721i;

        /* renamed from: j */
        final int f6722j;

        /* renamed from: k */
        boolean f6723k;

        /* renamed from: l */
        float f6724l;

        /* renamed from: m */
        float f6725m;

        /* renamed from: n */
        boolean f6726n = false;

        /* renamed from: o */
        boolean f6727o = false;

        /* renamed from: a */
        private final ValueAnimator f6714a = ValueAnimator.ofFloat(0.0f, 1.0f);

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        C0895c(RecyclerView.AbstractC0832u uVar, int i, int i2, float f, float f2, float f3, float f4) {
            this.f6721i = i2;
            this.f6722j = i;
            this.f6720h = uVar;
            this.f6716d = f;
            this.f6717e = f2;
            this.f6718f = f3;
            this.f6719g = f4;
            this.f6714a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.m.c.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C0895c.this.m32051a(valueAnimator.getAnimatedFraction());
                }
            });
            this.f6714a.setTarget(uVar.f6243a);
            this.f6714a.addListener(this);
            m32051a(0.0f);
        }

        /* renamed from: a */
        public void m32050a(long j) {
            this.f6714a.setDuration(j);
        }

        /* renamed from: a */
        public void m32052a() {
            this.f6720h.m32586a(false);
            this.f6714a.start();
        }

        /* renamed from: b */
        public void m32049b() {
            this.f6714a.cancel();
        }

        /* renamed from: a */
        public void m32051a(float f) {
            this.f6715b = f;
        }

        /* renamed from: c */
        public void m32048c() {
            float f = this.f6716d;
            float f2 = this.f6718f;
            if (f == f2) {
                this.f6724l = this.f6720h.f6243a.getTranslationX();
            } else {
                this.f6724l = f + (this.f6715b * (f2 - f));
            }
            float f3 = this.f6717e;
            float f4 = this.f6719g;
            if (f3 == f4) {
                this.f6725m = this.f6720h.f6243a.getTranslationY();
            } else {
                this.f6725m = f3 + (this.f6715b * (f4 - f3));
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f6727o) {
                this.f6720h.m32586a(true);
            }
            this.f6727o = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            m32051a(1.0f);
        }
    }
}
