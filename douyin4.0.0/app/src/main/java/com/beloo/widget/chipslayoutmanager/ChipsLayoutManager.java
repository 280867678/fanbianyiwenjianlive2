package com.beloo.widget.chipslayoutmanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.DisappearingViewsManager;
import com.beloo.widget.chipslayoutmanager.ScrollingController;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.anchor.IAnchorFactory;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.cache.ViewCacheFactory;
import com.beloo.widget.chipslayoutmanager.p123a.CenterChildGravity;
import com.beloo.widget.chipslayoutmanager.p123a.CustomGravityResolver;
import com.beloo.widget.chipslayoutmanager.p123a.IChildGravityResolver;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractPositionIterator;
import com.beloo.widget.chipslayoutmanager.p124b.ColumnsStateFactory;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p124b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p124b.IMeasureSupporter;
import com.beloo.widget.chipslayoutmanager.p124b.IStateFactory;
import com.beloo.widget.chipslayoutmanager.p124b.LayouterFactory;
import com.beloo.widget.chipslayoutmanager.p124b.MeasureSupporter;
import com.beloo.widget.chipslayoutmanager.p124b.RowsStateFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.EmptyRowBreaker;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.IRowBreaker;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.PlacerFactory;
import com.beloo.widget.chipslayoutmanager.p128c.AssertionUtils;
import com.beloo.widget.chipslayoutmanager.p128c.LayoutManagerUtil;
import com.beloo.widget.chipslayoutmanager.p128c.p129a.IFillLogger;
import com.beloo.widget.chipslayoutmanager.p128c.p129a.Log;
import com.beloo.widget.chipslayoutmanager.p128c.p129a.LoggerFactory;
import com.beloo.widget.chipslayoutmanager.p128c.p130b.EmptySpy;
import com.beloo.widget.chipslayoutmanager.p128c.p130b.ISpy;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class ChipsLayoutManager extends RecyclerView.AbstractC0938f implements IChipsLayoutManagerContract, IStateHolder, ScrollingController.AbstractC1793a {

    /* renamed from: a */
    public static final int f11703a = 1;

    /* renamed from: b */
    public static final int f11704b = 2;

    /* renamed from: c */
    public static final int f11705c = 1;

    /* renamed from: d */
    public static final int f11706d = 2;

    /* renamed from: e */
    public static final int f11707e = 4;

    /* renamed from: f */
    public static final int f11708f = 5;

    /* renamed from: g */
    public static final int f11709g = 6;

    /* renamed from: h */
    private static final String f11710h = "ChipsLayoutManager";

    /* renamed from: i */
    private static final int f11711i = 10;

    /* renamed from: j */
    private static final int f11712j = 5;

    /* renamed from: k */
    private static final float f11713k = 2.0f;

    /* renamed from: D */
    private int f11717D;

    /* renamed from: E */
    private AnchorViewState f11718E;

    /* renamed from: F */
    private IStateFactory f11719F;

    /* renamed from: H */
    private IAnchorFactory f11721H;

    /* renamed from: I */
    private IScrollingController f11722I;

    /* renamed from: L */
    private boolean f11725L;

    /* renamed from: l */
    private ICanvas f11726l;

    /* renamed from: m */
    private IDisappearingViewsManager f11727m;

    /* renamed from: p */
    private IChildGravityResolver f11730p;

    /* renamed from: v */
    private boolean f11736v;

    /* renamed from: n */
    private ChildViewsIterable f11728n = new ChildViewsIterable(this);

    /* renamed from: o */
    private SparseArray<View> f11729o = new SparseArray<>();

    /* renamed from: q */
    private boolean f11731q = true;

    /* renamed from: r */
    private Integer f11732r = null;

    /* renamed from: s */
    private IRowBreaker f11733s = new EmptyRowBreaker();
    @Orientation

    /* renamed from: t */
    private int f11734t = 1;

    /* renamed from: u */
    private int f11735u = 1;

    /* renamed from: w */
    private boolean f11737w = false;
    @Nullable

    /* renamed from: y */
    private Integer f11739y = null;

    /* renamed from: z */
    private SparseArray<View> f11740z = new SparseArray<>();

    /* renamed from: A */
    private ParcelableContainer f11714A = new ParcelableContainer();

    /* renamed from: C */
    private boolean f11716C = false;

    /* renamed from: J */
    private PlacerFactory f11723J = new PlacerFactory(this);

    /* renamed from: K */
    private ISpy f11724K = new EmptySpy();

    /* renamed from: B */
    private IFillLogger f11715B = new LoggerFactory().m32027a(this.f11740z);

    /* renamed from: x */
    private IViewCacheStorage f11738x = new ViewCacheFactory(this).m32014a();

    /* renamed from: G */
    private IMeasureSupporter f11720G = new MeasureSupporter(this);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    @VisibleForTesting
    ChipsLayoutManager(Context context) {
        this.f11717D = context.getResources().getConfiguration().orientation;
        setAutoMeasureEnabled(true);
    }

    /* renamed from: a */
    public static C1763a m32304a(Context context) {
        if (context != null) {
            ChipsLayoutManager chipsLayoutManager = new ChipsLayoutManager(context);
            chipsLayoutManager.getClass();
            return new C1764b();
        }
        throw new IllegalArgumentException("you have passed null context to builder");
    }

    /* renamed from: a */
    public IChildGravityResolver m32306a() {
        return this.f11730p;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: a */
    public void mo31980a(boolean z) {
        this.f11731q = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: b */
    public boolean mo31979b() {
        return this.f11731q;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: a */
    public void mo31992a(@IntRange(from = 1) Integer num) {
        if (num.intValue() >= 1) {
            this.f11732r = num;
            m32272t();
            return;
        }
        throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + num);
    }

    /* renamed from: t */
    private void m32272t() {
        this.f11739y = 0;
        this.f11738x.mo32008b();
        m32271u();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: c */
    public Integer mo31991c() {
        return this.f11732r;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: d */
    public IRowBreaker mo31990d() {
        return this.f11733s;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: e */
    public int mo31989e() {
        return this.f11735u;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public boolean m32280f() {
        return this.f11736v;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public IViewCacheStorage m32278g() {
        return this.f11738x;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public ICanvas m32277h() {
        return this.f11726l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public AnchorViewState m32276i() {
        return this.f11718E;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: a */
    void m32288a(ISpy bVar) {
        this.f11724K = bVar;
    }

    /* renamed from: com.beloo.widget.chipslayoutmanager.ChipsLayoutManager$b */
    /* loaded from: classes.dex */
    public class C1764b extends C1763a {
        public C1764b() {
            super();
        }

        /* renamed from: b */
        public C1763a m32259b(boolean z) {
            ChipsLayoutManager.this.f11736v = z;
            return this;
        }
    }

    /* renamed from: com.beloo.widget.chipslayoutmanager.ChipsLayoutManager$a */
    /* loaded from: classes.dex */
    public class C1763a {

        /* renamed from: b */
        private Integer f11742b;

        private C1763a() {
        }

        /* renamed from: a */
        public C1763a m32266a(int i) {
            this.f11742b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public C1763a m32265a(@NonNull IChildGravityResolver nVar) {
            AssertionUtils.m32055a(nVar, "gravity resolver couldn't be null");
            ChipsLayoutManager.this.f11730p = nVar;
            return this;
        }

        /* renamed from: a */
        public C1763a m32263a(boolean z) {
            ChipsLayoutManager.this.mo31980a(z);
            return this;
        }

        /* renamed from: b */
        public C1764b m32262b(int i) {
            ChipsLayoutManager.this.f11735u = i;
            return (C1764b) this;
        }

        /* renamed from: c */
        public C1763a m32261c(@IntRange(from = 1) int i) {
            if (i >= 1) {
                ChipsLayoutManager.this.f11732r = Integer.valueOf(i);
                return this;
            }
            throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + i);
        }

        /* renamed from: a */
        public C1763a m32264a(@NonNull IRowBreaker iVar) {
            AssertionUtils.m32055a(iVar, "breaker couldn't be null");
            ChipsLayoutManager.this.f11733s = iVar;
            return this;
        }

        /* renamed from: d */
        public C1763a m32260d(@Orientation int i) {
            if (i != 1 && i != 2) {
                return this;
            }
            ChipsLayoutManager.this.f11734t = i;
            return this;
        }

        /* renamed from: a */
        public ChipsLayoutManager m32267a() {
            if (ChipsLayoutManager.this.f11730p == null) {
                Integer num = this.f11742b;
                if (num != null) {
                    ChipsLayoutManager.this.f11730p = new CustomGravityResolver(num.intValue());
                } else {
                    ChipsLayoutManager.this.f11730p = new CenterChildGravity();
                }
            }
            ChipsLayoutManager chipsLayoutManager = ChipsLayoutManager.this;
            chipsLayoutManager.f11719F = chipsLayoutManager.f11734t == 1 ? new RowsStateFactory(ChipsLayoutManager.this) : new ColumnsStateFactory(ChipsLayoutManager.this);
            ChipsLayoutManager chipsLayoutManager2 = ChipsLayoutManager.this;
            chipsLayoutManager2.f11726l = chipsLayoutManager2.f11719F.mo32126d();
            ChipsLayoutManager chipsLayoutManager3 = ChipsLayoutManager.this;
            chipsLayoutManager3.f11721H = chipsLayoutManager3.f11719F.mo32130b();
            ChipsLayoutManager chipsLayoutManager4 = ChipsLayoutManager.this;
            chipsLayoutManager4.f11722I = chipsLayoutManager4.f11719F.mo32127c();
            ChipsLayoutManager chipsLayoutManager5 = ChipsLayoutManager.this;
            chipsLayoutManager5.f11718E = chipsLayoutManager5.f11721H.mo32229b();
            ChipsLayoutManager chipsLayoutManager6 = ChipsLayoutManager.this;
            chipsLayoutManager6.f11727m = new DisappearingViewsManager(chipsLayoutManager6.f11726l, ChipsLayoutManager.this.f11728n, ChipsLayoutManager.this.f11719F);
            return ChipsLayoutManager.this;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* renamed from: u */
    private void m32271u() {
        LayoutManagerUtil.m32021a(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onRestoreInstanceState(Parcelable parcelable) {
        this.f11714A = (ParcelableContainer) parcelable;
        this.f11718E = this.f11714A.m32258a();
        if (this.f11717D != this.f11714A.m32253b()) {
            int intValue = this.f11718E.m32237c().intValue();
            this.f11718E = this.f11721H.mo32229b();
            this.f11718E.m32239a(Integer.valueOf(intValue));
        }
        this.f11738x.mo32011a(this.f11714A.m32252b(this.f11717D));
        this.f11739y = this.f11714A.m32251c(this.f11717D);
        String str = f11710h;
        Log.m32040a(str, "RESTORE. last cache position before cleanup = " + this.f11738x.mo32006c());
        Integer num = this.f11739y;
        if (num != null) {
            this.f11738x.mo31999f(num.intValue());
        }
        this.f11738x.mo31999f(this.f11718E.m32237c().intValue());
        String str2 = f11710h;
        Log.m32040a(str2, "RESTORE. anchor position =" + this.f11718E.m32237c());
        String str3 = f11710h;
        Log.m32040a(str3, "RESTORE. layoutOrientation = " + this.f11717D + " normalizationPos = " + this.f11739y);
        String str4 = f11710h;
        StringBuilder sb = new StringBuilder();
        sb.append("RESTORE. last cache position = ");
        sb.append(this.f11738x.mo32006c());
        Log.m32040a(str4, sb.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public Parcelable onSaveInstanceState() {
        this.f11714A.m32254a(this.f11718E);
        this.f11714A.m32256a(this.f11717D, this.f11738x.mo32002e());
        this.f11714A.m32257a(this.f11717D);
        String str = f11710h;
        Log.m32040a(str, "STORE. last cache position =" + this.f11738x.mo32006c());
        Integer num = this.f11739y;
        if (num == null) {
            num = this.f11738x.mo32006c();
        }
        String str2 = f11710h;
        Log.m32040a(str2, "STORE. layoutOrientation = " + this.f11717D + " normalizationPos = " + num);
        this.f11714A.m32255a(this.f11717D, num);
        return this.f11714A;
    }

    /* renamed from: j */
    public int m32275j() {
        Iterator<View> it = this.f11728n.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f11726l.mo32157c(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: k */
    public int mo31984k() {
        if (getChildCount() == 0) {
            return -1;
        }
        return this.f11726l.mo32150k().intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: l */
    public int mo31983l() {
        Iterator<View> it = this.f11728n.iterator();
        while (it.hasNext()) {
            View next = it.next();
            Rect a = this.f11726l.mo32160a(next);
            if (this.f11726l.mo32159b(a) && this.f11726l.mo32161a(a)) {
                return getPosition(next);
            }
        }
        return -1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: m */
    public int mo31982m() {
        if (getChildCount() == 0) {
            return -1;
        }
        return this.f11726l.mo32149l().intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: n */
    public int mo31981n() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f11726l.mo32159b(this.f11726l.mo32160a(childAt)) && this.f11726l.mo32158b(childAt)) {
                return getPosition(childAt);
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: a */
    View m32305a(int i) {
        return this.f11729o.get(i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IStateHolder
    /* renamed from: o */
    public boolean mo31976o() {
        return getLayoutDirection() == 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IStateHolder
    @Orientation
    /* renamed from: p */
    public int mo31975p() {
        return this.f11734t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int getItemCount() {
        return super.getItemCount() + this.f11727m.mo31988a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        this.f11724K.mo32020a(lVar, qVar);
        String str = f11710h;
        Log.m32040a(str, "onLayoutChildren. State =" + qVar);
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(lVar);
            return;
        }
        Log.m32033d("onLayoutChildren", "isPreLayout = " + qVar.m36637b(), 4);
        if (mo31976o() != this.f11716C) {
            this.f11716C = mo31976o();
            detachAndScrapAttachedViews(lVar);
        }
        m32303a(lVar);
        if (qVar.m36637b()) {
            int b = this.f11727m.mo31985b(lVar);
            Log.m32039a("LayoutManager", "height =" + getHeight(), 4);
            Log.m32039a("onDeletingHeightCalc", "additional height  = " + b, 4);
            this.f11718E = this.f11721H.mo32228c();
            this.f11721H.mo32230a(this.f11718E);
            String str2 = f11710h;
            Log.m32036c(str2, "anchor state in pre-layout = " + this.f11718E);
            detachAndScrapAttachedViews(lVar);
            AbstractCriteriaFactory a = this.f11719F.mo32134a();
            a.m32173b(5);
            a.m32174a(b);
            LayouterFactory a2 = this.f11719F.mo32131a(a, this.f11723J.m32168a());
            this.f11715B.mo32047a(this.f11718E);
            m32286b(lVar, a2.m32107a(this.f11718E), a2.m32102b(this.f11718E));
            this.f11725L = true;
        } else {
            detachAndScrapAttachedViews(lVar);
            this.f11738x.mo31999f(this.f11718E.m32237c().intValue());
            if (this.f11739y != null && this.f11718E.m32237c().intValue() <= this.f11739y.intValue()) {
                this.f11739y = null;
            }
            AbstractCriteriaFactory a3 = this.f11719F.mo32134a();
            a3.m32173b(5);
            LayouterFactory a4 = this.f11719F.mo32131a(a3, this.f11723J.m32168a());
            ILayouter a5 = a4.m32107a(this.f11718E);
            ILayouter b2 = a4.m32102b(this.f11718E);
            m32286b(lVar, a5, b2);
            if (this.f11722I.mo31973a(lVar, null)) {
                Log.m32040a(f11710h, "normalize gaps");
                this.f11718E = this.f11721H.mo32228c();
                m32271u();
            }
            if (this.f11725L) {
                m32301a(lVar, a5, b2);
            }
            this.f11725L = false;
        }
        this.f11727m.mo31986b();
        if (!qVar.m36641a()) {
            this.f11720G.mo32095a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void detachAndScrapAttachedViews(RecyclerView.C0949l lVar) {
        super.detachAndScrapAttachedViews(lVar);
        this.f11729o.clear();
    }

    /* renamed from: a */
    private void m32301a(RecyclerView.C0949l lVar, @NonNull ILayouter hVar, ILayouter hVar2) {
        LayouterFactory a = this.f11719F.mo32131a(new InfiniteCriteriaFactory(), this.f11723J.m32167b());
        DisappearingViewsManager.C1788a a2 = this.f11727m.mo31987a(lVar);
        if (a2.m32059a() > 0) {
            Log.m32040a("disappearing views", "count = " + a2.m32059a());
            Log.m32040a("fill disappearing views", "");
            ILayouter a3 = a.m32105a(hVar2);
            for (int i = 0; i < a2.m32050c().size(); i++) {
                a3.mo32147a(lVar.m36673c(a2.m32050c().keyAt(i)));
            }
            a3.mo32140p();
            ILayouter b = a.m32101b(hVar);
            for (int i2 = 0; i2 < a2.m32052b().size(); i2++) {
                b.mo32147a(lVar.m36673c(a2.m32052b().keyAt(i2)));
            }
            b.mo32140p();
        }
    }

    /* renamed from: v */
    private void m32270v() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            this.f11740z.put(getPosition(childAt), childAt);
        }
    }

    /* renamed from: b */
    private void m32286b(RecyclerView.C0949l lVar, ILayouter hVar, ILayouter hVar2) {
        int intValue = this.f11718E.m32237c().intValue();
        m32270v();
        for (int i = 0; i < this.f11740z.size(); i++) {
            detachView(this.f11740z.valueAt(i));
        }
        int i2 = intValue - 1;
        this.f11715B.mo32048a(i2);
        if (this.f11718E.m32236d() != null) {
            m32302a(lVar, hVar, i2);
        }
        this.f11715B.mo32048a(intValue);
        m32302a(lVar, hVar2, intValue);
        this.f11715B.mo32043d();
        for (int i3 = 0; i3 < this.f11740z.size(); i3++) {
            removeAndRecycleView(this.f11740z.valueAt(i3), lVar);
            this.f11715B.mo32045b(i3);
        }
        this.f11726l.mo32155f();
        m32269w();
        this.f11740z.clear();
        this.f11715B.mo32042e();
    }

    /* renamed from: w */
    private void m32269w() {
        this.f11729o.clear();
        Iterator<View> it = this.f11728n.iterator();
        while (it.hasNext()) {
            View next = it.next();
            this.f11729o.put(getPosition(next), next);
        }
    }

    /* renamed from: a */
    private void m32302a(RecyclerView.C0949l lVar, ILayouter hVar, int i) {
        if (i >= 0) {
            AbstractPositionIterator e = hVar.mo32144e();
            e.m32175a(i);
            while (true) {
                if (!e.hasNext()) {
                    break;
                }
                int intValue = e.next().intValue();
                View view = this.f11740z.get(intValue);
                if (view == null) {
                    try {
                        View c = lVar.m36673c(intValue);
                        this.f11715B.mo32049a();
                        if (!hVar.mo32147a(c)) {
                            lVar.m36689a(c);
                            this.f11715B.mo32046b();
                            break;
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else if (!hVar.mo32143e(view)) {
                    break;
                } else {
                    this.f11740z.remove(intValue);
                }
            }
            this.f11715B.mo32044c();
            hVar.mo32140p();
        }
    }

    /* renamed from: a */
    private void m32303a(RecyclerView.C0949l lVar) {
        Integer num = this.f11732r;
        lVar.m36695a((int) ((num == null ? 10 : num.intValue()) * f11713k));
    }

    /* renamed from: x */
    private void m32268x() {
        if (this.f11739y != null && getChildCount() > 0) {
            int position = getPosition(getChildAt(0));
            if (position < this.f11739y.intValue() || (this.f11739y.intValue() == 0 && this.f11739y.intValue() == position)) {
                Log.m32040a("normalization", "position = " + this.f11739y + " top view position = " + position);
                String str = f11710h;
                StringBuilder sb = new StringBuilder();
                sb.append("cache purged from position ");
                sb.append(position);
                Log.m32040a(str, sb.toString());
                this.f11738x.mo31999f(position);
                this.f11739y = null;
                m32271u();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void setMeasuredDimension(int i, int i2) {
        this.f11720G.mo32093a(i, i2);
        String str = f11710h;
        Log.m32034d(str, "measured dimension = " + i2);
        super.setMeasuredDimension(this.f11720G.mo32088b(), this.f11720G.mo32086c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        if (adapter != null && this.f11720G.mo32085d()) {
            try {
                this.f11720G.mo32089a(false);
                adapter.unregisterAdapterDataObserver((RecyclerView.AbstractC0934b) this.f11720G);
            } catch (IllegalStateException unused) {
            }
        }
        if (adapter2 != null) {
            this.f11720G.mo32089a(true);
            adapter2.registerAdapterDataObserver((RecyclerView.AbstractC0934b) this.f11720G);
        }
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        Log.m32039a("onItemsRemoved", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsRemoved(recyclerView, i, i2);
        m32287b(i);
        this.f11720G.mo32092a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        Log.m32039a("onItemsAdded", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsAdded(recyclerView, i, i2);
        m32287b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsChanged(RecyclerView recyclerView) {
        Log.m32039a("onItemsChanged", "", 1);
        super.onItemsChanged(recyclerView);
        this.f11738x.mo32008b();
        m32287b(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        Log.m32039a("onItemsUpdated", "starts from = " + i + ", item count = " + i2, 1);
        super.onItemsUpdated(recyclerView, i, i2);
        m32287b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        onItemsUpdated(recyclerView, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        Log.m32039a("onItemsMoved", String.format(Locale.US, "from = %d, to = %d, itemCount = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), 1);
        super.onItemsMoved(recyclerView, i, i2, i3);
        m32287b(Math.min(i, i2));
    }

    /* renamed from: b */
    private void m32287b(int i) {
        String str = f11710h;
        Log.m32040a(str, "cache purged from position " + i);
        this.f11738x.mo31999f(i);
        int c = this.f11738x.mo32005c(i);
        Integer num = this.f11739y;
        if (num != null) {
            c = Math.min(num.intValue(), c);
        }
        this.f11739y = Integer.valueOf(c);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: b */
    public void mo31978b(boolean z) {
        this.f11737w = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: q */
    public boolean mo31977q() {
        return this.f11737w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void scrollToPosition(int i) {
        if (i >= getItemCount() || i < 0) {
            Log.m32032e("span layout manager", "Cannot scroll to " + i + ", item count " + getItemCount());
            return;
        }
        Integer c = this.f11738x.mo32006c();
        Integer num = this.f11739y;
        if (num == null) {
            num = c;
        }
        this.f11739y = num;
        if (c != null && i < c.intValue()) {
            i = this.f11738x.mo32005c(i);
        }
        this.f11718E = this.f11721H.mo32229b();
        this.f11718E.m32239a(Integer.valueOf(i));
        super.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C0956q qVar, int i) {
        if (i >= getItemCount() || i < 0) {
            Log.m32032e("span layout manager", "Cannot scroll to " + i + ", item count " + getItemCount());
            return;
        }
        RecyclerView.AbstractC0953p a = this.f11722I.mo31952a(recyclerView.getContext(), i, 150, this.f11718E);
        a.setTargetPosition(i);
        startSmoothScroll(a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollHorizontally() {
        return this.f11722I.mo31950b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public boolean canScrollVertically() {
        return this.f11722I.mo31954a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return this.f11722I.mo31974a(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        return this.f11722I.mo31970b(i, lVar, qVar);
    }

    /* renamed from: r */
    public VerticalScrollingController m32274r() {
        return new VerticalScrollingController(this, this.f11719F, this);
    }

    /* renamed from: s */
    public HorizontalScrollingController m32273s() {
        return new HorizontalScrollingController(this, this.f11719F, this);
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController.AbstractC1793a
    /* renamed from: a */
    public void mo31955a(IScrollingController jVar, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        m32268x();
        this.f11718E = this.f11721H.mo32228c();
        AbstractCriteriaFactory a = this.f11719F.mo32134a();
        a.m32173b(1);
        LayouterFactory a2 = this.f11719F.mo32131a(a, this.f11723J.m32168a());
        m32286b(lVar, a2.m32107a(this.f11718E), a2.m32102b(this.f11718E));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollOffset(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31972a(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollExtent(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31969b(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeVerticalScrollRange(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31965c(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollExtent(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31960e(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollOffset(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31962d(qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int computeHorizontalScrollRange(RecyclerView.C0956q qVar) {
        return this.f11722I.mo31959f(qVar);
    }
}
