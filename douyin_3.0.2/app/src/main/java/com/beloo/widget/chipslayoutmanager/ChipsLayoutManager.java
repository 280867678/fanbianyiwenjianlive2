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
import com.beloo.widget.chipslayoutmanager.p116a.CenterChildGravity;
import com.beloo.widget.chipslayoutmanager.p116a.CustomGravityResolver;
import com.beloo.widget.chipslayoutmanager.p116a.IChildGravityResolver;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractPositionIterator;
import com.beloo.widget.chipslayoutmanager.p117b.ColumnsStateFactory;
import com.beloo.widget.chipslayoutmanager.p117b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p117b.ILayouter;
import com.beloo.widget.chipslayoutmanager.p117b.IMeasureSupporter;
import com.beloo.widget.chipslayoutmanager.p117b.IStateFactory;
import com.beloo.widget.chipslayoutmanager.p117b.LayouterFactory;
import com.beloo.widget.chipslayoutmanager.p117b.MeasureSupporter;
import com.beloo.widget.chipslayoutmanager.p117b.RowsStateFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.EmptyRowBreaker;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.IRowBreaker;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.AbstractCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.InfiniteCriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.PlacerFactory;
import com.beloo.widget.chipslayoutmanager.p121c.AssertionUtils;
import com.beloo.widget.chipslayoutmanager.p121c.LayoutManagerUtil;
import com.beloo.widget.chipslayoutmanager.p121c.p122a.IFillLogger;
import com.beloo.widget.chipslayoutmanager.p121c.p122a.Log;
import com.beloo.widget.chipslayoutmanager.p121c.p122a.LoggerFactory;
import com.beloo.widget.chipslayoutmanager.p121c.p123b.EmptySpy;
import com.beloo.widget.chipslayoutmanager.p121c.p123b.ISpy;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public class ChipsLayoutManager extends RecyclerView.AbstractC0811g implements IChipsLayoutManagerContract, IStateHolder, ScrollingController.AbstractC1581a {

    /* renamed from: a */
    public static final int f10173a = 1;

    /* renamed from: b */
    public static final int f10174b = 2;

    /* renamed from: c */
    public static final int f10175c = 1;

    /* renamed from: d */
    public static final int f10176d = 2;

    /* renamed from: e */
    public static final int f10177e = 4;

    /* renamed from: f */
    public static final int f10178f = 5;

    /* renamed from: g */
    public static final int f10179g = 6;

    /* renamed from: h */
    private static final String f10180h = "ChipsLayoutManager";

    /* renamed from: i */
    private static final int f10181i = 10;

    /* renamed from: j */
    private static final int f10182j = 5;

    /* renamed from: k */
    private static final float f10183k = 2.0f;

    /* renamed from: F */
    private boolean f10185F;

    /* renamed from: N */
    private int f10193N;

    /* renamed from: O */
    private AnchorViewState f10194O;

    /* renamed from: P */
    private IStateFactory f10195P;

    /* renamed from: R */
    private IAnchorFactory f10197R;

    /* renamed from: S */
    private IScrollingController f10198S;

    /* renamed from: V */
    private boolean f10201V;

    /* renamed from: l */
    private ICanvas f10202l;

    /* renamed from: m */
    private IDisappearingViewsManager f10203m;

    /* renamed from: p */
    private IChildGravityResolver f10206p;

    /* renamed from: n */
    private ChildViewsIterable f10204n = new ChildViewsIterable(this);

    /* renamed from: o */
    private SparseArray<View> f10205o = new SparseArray<>();

    /* renamed from: q */
    private boolean f10207q = true;

    /* renamed from: r */
    private Integer f10208r = null;

    /* renamed from: s */
    private IRowBreaker f10209s = new EmptyRowBreaker();
    @Orientation

    /* renamed from: t */
    private int f10210t = 1;

    /* renamed from: E */
    private int f10184E = 1;

    /* renamed from: G */
    private boolean f10186G = false;
    @Nullable

    /* renamed from: I */
    private Integer f10188I = null;

    /* renamed from: J */
    private SparseArray<View> f10189J = new SparseArray<>();

    /* renamed from: K */
    private ParcelableContainer f10190K = new ParcelableContainer();

    /* renamed from: M */
    private boolean f10192M = false;

    /* renamed from: T */
    private PlacerFactory f10199T = new PlacerFactory(this);

    /* renamed from: U */
    private ISpy f10200U = new EmptySpy();

    /* renamed from: L */
    private IFillLogger f10191L = new LoggerFactory().m28178a(this.f10189J);

    /* renamed from: H */
    private IViewCacheStorage f10187H = new ViewCacheFactory(this).m28165a();

    /* renamed from: Q */
    private IMeasureSupporter f10196Q = new MeasureSupporter(this);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public boolean mo28430d() {
        return true;
    }

    @VisibleForTesting
    ChipsLayoutManager(Context context) {
        this.f10193N = context.getResources().getConfiguration().orientation;
        m32743e(true);
    }

    /* renamed from: a */
    public static C1551a m28460a(Context context) {
        if (context != null) {
            ChipsLayoutManager chipsLayoutManager = new ChipsLayoutManager(context);
            chipsLayoutManager.getClass();
            return new C1552b();
        }
        throw new IllegalArgumentException("you have passed null context to builder");
    }

    /* renamed from: b */
    public IChildGravityResolver m28436b() {
        return this.f10206p;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: a */
    public void mo28131a(boolean z) {
        this.f10207q = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: c */
    public boolean mo28129c() {
        return this.f10207q;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: a */
    public void mo28143a(@IntRange(from = 1) Integer num) {
        if (num.intValue() >= 1) {
            this.f10208r = num;
            m28441ad();
            return;
        }
        throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + num);
    }

    /* renamed from: ad */
    private void m28441ad() {
        this.f10188I = 0;
        this.f10187H.mo28159b();
        m28440ae();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: f */
    public Integer mo28142f() {
        return this.f10208r;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: j */
    public IRowBreaker mo28141j() {
        return this.f10209s;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract
    /* renamed from: k */
    public int mo28140k() {
        return this.f10184E;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public boolean m28424l() {
        return this.f10185F;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public IViewCacheStorage m28423m() {
        return this.f10187H;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public ICanvas m28422n() {
        return this.f10202l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: o */
    public AnchorViewState m28421o() {
        return this.f10194O;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: a */
    void m28444a(ISpy bVar) {
        this.f10200U = bVar;
    }

    /* renamed from: com.beloo.widget.chipslayoutmanager.ChipsLayoutManager$b */
    /* loaded from: classes.dex */
    public class C1552b extends C1551a {
        public C1552b() {
            super();
        }

        /* renamed from: b */
        public C1551a m28411b(boolean z) {
            ChipsLayoutManager.this.f10185F = z;
            return this;
        }
    }

    /* renamed from: com.beloo.widget.chipslayoutmanager.ChipsLayoutManager$a */
    /* loaded from: classes.dex */
    public class C1551a {

        /* renamed from: b */
        private Integer f10212b;

        private C1551a() {
        }

        /* renamed from: a */
        public C1551a m28418a(int i) {
            this.f10212b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: a */
        public C1551a m28417a(@NonNull IChildGravityResolver nVar) {
            AssertionUtils.m28206a(nVar, "gravity resolver couldn't be null");
            ChipsLayoutManager.this.f10206p = nVar;
            return this;
        }

        /* renamed from: a */
        public C1551a m28415a(boolean z) {
            ChipsLayoutManager.this.mo28131a(z);
            return this;
        }

        /* renamed from: b */
        public C1552b m28414b(int i) {
            ChipsLayoutManager.this.f10184E = i;
            return (C1552b) this;
        }

        /* renamed from: c */
        public C1551a m28413c(@IntRange(from = 1) int i) {
            if (i >= 1) {
                ChipsLayoutManager.this.f10208r = Integer.valueOf(i);
                return this;
            }
            throw new IllegalArgumentException("maxViewsInRow should be positive, but is = " + i);
        }

        /* renamed from: a */
        public C1551a m28416a(@NonNull IRowBreaker iVar) {
            AssertionUtils.m28206a(iVar, "breaker couldn't be null");
            ChipsLayoutManager.this.f10209s = iVar;
            return this;
        }

        /* renamed from: d */
        public C1551a m28412d(@Orientation int i) {
            if (i != 1 && i != 2) {
                return this;
            }
            ChipsLayoutManager.this.f10210t = i;
            return this;
        }

        /* renamed from: a */
        public ChipsLayoutManager m28419a() {
            if (ChipsLayoutManager.this.f10206p == null) {
                Integer num = this.f10212b;
                if (num != null) {
                    ChipsLayoutManager.this.f10206p = new CustomGravityResolver(num.intValue());
                } else {
                    ChipsLayoutManager.this.f10206p = new CenterChildGravity();
                }
            }
            ChipsLayoutManager chipsLayoutManager = ChipsLayoutManager.this;
            chipsLayoutManager.f10195P = chipsLayoutManager.f10210t == 1 ? new RowsStateFactory(ChipsLayoutManager.this) : new ColumnsStateFactory(ChipsLayoutManager.this);
            ChipsLayoutManager chipsLayoutManager2 = ChipsLayoutManager.this;
            chipsLayoutManager2.f10202l = chipsLayoutManager2.f10195P.mo28278d();
            ChipsLayoutManager chipsLayoutManager3 = ChipsLayoutManager.this;
            chipsLayoutManager3.f10197R = chipsLayoutManager3.f10195P.mo28282b();
            ChipsLayoutManager chipsLayoutManager4 = ChipsLayoutManager.this;
            chipsLayoutManager4.f10198S = chipsLayoutManager4.f10195P.mo28279c();
            ChipsLayoutManager chipsLayoutManager5 = ChipsLayoutManager.this;
            chipsLayoutManager5.f10194O = chipsLayoutManager5.f10197R.mo28381b();
            ChipsLayoutManager chipsLayoutManager6 = ChipsLayoutManager.this;
            chipsLayoutManager6.f10203m = new DisappearingViewsManager(chipsLayoutManager6.f10202l, ChipsLayoutManager.this.f10204n, ChipsLayoutManager.this.f10195P);
            return ChipsLayoutManager.this;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public RecyclerView.LayoutParams mo6856a() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    /* renamed from: ae */
    private void m28440ae() {
        LayoutManagerUtil.m28172a(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11908a(Parcelable parcelable) {
        this.f10190K = (ParcelableContainer) parcelable;
        this.f10194O = this.f10190K.m28410a();
        if (this.f10193N != this.f10190K.m28405b()) {
            int intValue = this.f10194O.m28389c().intValue();
            this.f10194O = this.f10197R.mo28381b();
            this.f10194O.m28391a(Integer.valueOf(intValue));
        }
        this.f10187H.mo28162a(this.f10190K.m28404b(this.f10193N));
        this.f10188I = this.f10190K.m28403c(this.f10193N);
        String str = f10180h;
        Log.m28191a(str, "RESTORE. last cache position before cleanup = " + this.f10187H.mo28157c());
        Integer num = this.f10188I;
        if (num != null) {
            this.f10187H.mo28150f(num.intValue());
        }
        this.f10187H.mo28150f(this.f10194O.m28389c().intValue());
        String str2 = f10180h;
        Log.m28191a(str2, "RESTORE. anchor position =" + this.f10194O.m28389c());
        String str3 = f10180h;
        Log.m28191a(str3, "RESTORE. layoutOrientation = " + this.f10193N + " normalizationPos = " + this.f10188I);
        String str4 = f10180h;
        StringBuilder sb = new StringBuilder();
        sb.append("RESTORE. last cache position = ");
        sb.append(this.f10187H.mo28157c());
        Log.m28191a(str4, sb.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public Parcelable mo11859g() {
        this.f10190K.m28406a(this.f10194O);
        this.f10190K.m28408a(this.f10193N, this.f10187H.mo28153e());
        this.f10190K.m28409a(this.f10193N);
        String str = f10180h;
        Log.m28191a(str, "STORE. last cache position =" + this.f10187H.mo28157c());
        Integer num = this.f10188I;
        if (num == null) {
            num = this.f10187H.mo28157c();
        }
        String str2 = f10180h;
        Log.m28191a(str2, "STORE. layoutOrientation = " + this.f10193N + " normalizationPos = " + num);
        this.f10190K.m28407a(this.f10193N, num);
        return this.f10190K;
    }

    /* renamed from: p */
    public int m28420p() {
        Iterator<View> it = this.f10204n.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f10202l.mo28309c(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: q */
    public int mo28135q() {
        if (m32825G() == 0) {
            return -1;
        }
        return this.f10202l.mo28302k().intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: r */
    public int mo28134r() {
        Iterator<View> it = this.f10204n.iterator();
        while (it.hasNext()) {
            View next = it.next();
            Rect a = this.f10202l.mo28312a(next);
            if (this.f10202l.mo28311b(a) && this.f10202l.mo28313a(a)) {
                return m32746e(next);
            }
        }
        return -1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: t */
    public int mo28133t() {
        if (m32825G() == 0) {
            return -1;
        }
        return this.f10202l.mo28301l().intValue();
    }

    @Override // com.beloo.widget.chipslayoutmanager.IPositionsContract
    /* renamed from: u */
    public int mo28132u() {
        for (int G = m32825G() - 1; G >= 0; G--) {
            View j = m32732j(G);
            if (this.f10202l.mo28311b(this.f10202l.mo28312a(j)) && this.f10202l.mo28310b(j)) {
                return m32746e(j);
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: a */
    View m28461a(int i) {
        return this.f10205o.get(i);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IStateHolder
    /* renamed from: v */
    public boolean mo28127v() {
        return m32828D() == 1;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IChipsLayoutManagerContract, com.beloo.widget.chipslayoutmanager.IStateHolder
    @Orientation
    /* renamed from: w */
    public int mo28126w() {
        return this.f10210t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: U */
    public int mo28462U() {
        return super.mo28462U() + this.f10203m.mo28139a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        this.f10200U.mo28171a(mVar, rVar);
        String str = f10180h;
        Log.m28191a(str, "onLayoutChildren. State =" + rVar);
        if (mo28462U() == 0) {
            mo28459a(mVar);
            return;
        }
        Log.m28184d("onLayoutChildren", "isPreLayout = " + rVar.m32620c(), 4);
        if (mo28127v() != this.f10192M) {
            this.f10192M = mo28127v();
            mo28459a(mVar);
        }
        m28429d(mVar);
        if (rVar.m32620c()) {
            int b = this.f10203m.mo28136b(mVar);
            Log.m28190a("LayoutManager", "height =" + m32821K(), 4);
            Log.m28190a("onDeletingHeightCalc", "additional height  = " + b, 4);
            this.f10194O = this.f10197R.mo28380c();
            this.f10197R.mo28382a(this.f10194O);
            String str2 = f10180h;
            Log.m28187c(str2, "anchor state in pre-layout = " + this.f10194O);
            mo28459a(mVar);
            AbstractCriteriaFactory a = this.f10195P.mo28286a();
            a.m28325b(5);
            a.m28326a(b);
            LayouterFactory a2 = this.f10195P.mo28283a(a, this.f10199T.m28320a());
            this.f10191L.mo28198a(this.f10194O);
            m28434b(mVar, a2.m28259a(this.f10194O), a2.m28254b(this.f10194O));
            this.f10201V = true;
        } else {
            mo28459a(mVar);
            this.f10187H.mo28150f(this.f10194O.m28389c().intValue());
            if (this.f10188I != null && this.f10194O.m28389c().intValue() <= this.f10188I.intValue()) {
                this.f10188I = null;
            }
            AbstractCriteriaFactory a3 = this.f10195P.mo28286a();
            a3.m28325b(5);
            LayouterFactory a4 = this.f10195P.mo28283a(a3, this.f10199T.m28320a());
            ILayouter a5 = a4.m28259a(this.f10194O);
            ILayouter b2 = a4.m28254b(this.f10194O);
            m28434b(mVar, a5, b2);
            if (this.f10198S.mo28124a(mVar, null)) {
                Log.m28191a(f10180h, "normalize gaps");
                this.f10194O = this.f10197R.mo28380c();
                m28440ae();
            }
            if (this.f10201V) {
                m28457a(mVar, a5, b2);
            }
            this.f10201V = false;
        }
        this.f10203m.mo28137b();
        if (!rVar.m32622b()) {
            this.f10196Q.mo28236d_();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo28459a(RecyclerView.C0822m mVar) {
        super.mo28459a(mVar);
        this.f10205o.clear();
    }

    /* renamed from: a */
    private void m28457a(RecyclerView.C0822m mVar, @NonNull ILayouter hVar, ILayouter hVar2) {
        LayouterFactory a = this.f10195P.mo28283a(new InfiniteCriteriaFactory(), this.f10199T.m28319b());
        DisappearingViewsManager.C1576a a2 = this.f10203m.mo28138a(mVar);
        if (a2.m28210a() > 0) {
            Log.m28191a("disappearing views", "count = " + a2.m28210a());
            Log.m28191a("fill disappearing views", "");
            ILayouter a3 = a.m28257a(hVar2);
            for (int i = 0; i < a2.m28201c().size(); i++) {
                a3.mo28299a(mVar.m32677c(a2.m28201c().keyAt(i)));
            }
            a3.mo28292p();
            ILayouter b = a.m28253b(hVar);
            for (int i2 = 0; i2 < a2.m28203b().size(); i2++) {
                b.mo28299a(mVar.m32677c(a2.m28203b().keyAt(i2)));
            }
            b.mo28292p();
        }
    }

    /* renamed from: af */
    private void m28439af() {
        int G = m32825G();
        for (int i = 0; i < G; i++) {
            View j = m32732j(i);
            this.f10189J.put(m32746e(j), j);
        }
    }

    /* renamed from: b */
    private void m28434b(RecyclerView.C0822m mVar, ILayouter hVar, ILayouter hVar2) {
        int intValue = this.f10194O.m28389c().intValue();
        m28439af();
        for (int i = 0; i < this.f10189J.size(); i++) {
            m32735h(this.f10189J.valueAt(i));
        }
        int i2 = intValue - 1;
        this.f10191L.mo28199a(i2);
        if (this.f10194O.m28388d() != null) {
            m28458a(mVar, hVar, i2);
        }
        this.f10191L.mo28199a(intValue);
        m28458a(mVar, hVar2, intValue);
        this.f10191L.mo28194d();
        for (int i3 = 0; i3 < this.f10189J.size(); i3++) {
            m32764b(this.f10189J.valueAt(i3), mVar);
            this.f10191L.mo28196b(i3);
        }
        this.f10202l.mo28307f();
        m28438ag();
        this.f10189J.clear();
        this.f10191L.mo28193e();
    }

    /* renamed from: ag */
    private void m28438ag() {
        this.f10205o.clear();
        Iterator<View> it = this.f10204n.iterator();
        while (it.hasNext()) {
            View next = it.next();
            this.f10205o.put(m32746e(next), next);
        }
    }

    /* renamed from: a */
    private void m28458a(RecyclerView.C0822m mVar, ILayouter hVar, int i) {
        if (i >= 0) {
            AbstractPositionIterator e = hVar.mo28296e();
            e.m28327a(i);
            while (true) {
                if (!e.hasNext()) {
                    break;
                }
                int intValue = e.next().intValue();
                View view = this.f10189J.get(intValue);
                if (view == null) {
                    try {
                        View c = mVar.m32677c(intValue);
                        this.f10191L.mo28200a();
                        if (!hVar.mo28299a(c)) {
                            mVar.m32693a(c);
                            this.f10191L.mo28197b();
                            break;
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                } else if (!hVar.mo28295e(view)) {
                    break;
                } else {
                    this.f10189J.remove(intValue);
                }
            }
            this.f10191L.mo28195c();
            hVar.mo28292p();
        }
    }

    /* renamed from: d */
    private void m28429d(RecyclerView.C0822m mVar) {
        Integer num = this.f10208r;
        mVar.m32699a((int) ((num == null ? 10 : num.intValue()) * f10183k));
    }

    /* renamed from: ah */
    private void m28437ah() {
        if (this.f10188I != null && m32825G() > 0) {
            int e = m32746e(m32732j(0));
            if (e < this.f10188I.intValue() || (this.f10188I.intValue() == 0 && this.f10188I.intValue() == e)) {
                Log.m28191a("normalization", "position = " + this.f10188I + " top view position = " + e);
                String str = f10180h;
                StringBuilder sb = new StringBuilder();
                sb.append("cache purged from position ");
                sb.append(e);
                Log.m28191a(str, sb.toString());
                this.f10187H.mo28150f(e);
                this.f10188I = null;
                m28440ae();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: g */
    public void mo28425g(int i, int i2) {
        this.f10196Q.mo28246a(i, i2);
        String str = f10180h;
        Log.m28185d(str, "measured dimension = " + i2);
        super.mo28425g(this.f10196Q.mo28241b(), this.f10196Q.mo28239c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11904a(RecyclerView.AbstractC0805a aVar, RecyclerView.AbstractC0805a aVar2) {
        if (aVar != null && this.f10196Q.mo28237d()) {
            try {
                this.f10196Q.mo28242a(false);
                aVar.unregisterAdapterDataObserver((RecyclerView.AbstractC0807c) this.f10196Q);
            } catch (IllegalStateException unused) {
            }
        }
        if (aVar2 != null) {
            this.f10196Q.mo28242a(true);
            aVar2.registerAdapterDataObserver((RecyclerView.AbstractC0807c) this.f10196Q);
        }
        m32827E();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public void mo24137b(RecyclerView recyclerView, int i, int i2) {
        Log.m28190a("onItemsRemoved", "starts from = " + i + ", item count = " + i2, 1);
        super.mo24137b(recyclerView, i, i2);
        m28435b(i);
        this.f10196Q.mo28245a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24149a(RecyclerView recyclerView, int i, int i2) {
        Log.m28190a("onItemsAdded", "starts from = " + i + ", item count = " + i2, 1);
        super.mo24149a(recyclerView, i, i2);
        m28435b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24151a(RecyclerView recyclerView) {
        Log.m28190a("onItemsChanged", "", 1);
        super.mo24151a(recyclerView);
        this.f10187H.mo28159b();
        m28435b(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo24131c(RecyclerView recyclerView, int i, int i2) {
        Log.m28190a("onItemsUpdated", "starts from = " + i + ", item count = " + i2, 1);
        super.mo24131c(recyclerView, i, i2);
        m28435b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24147a(RecyclerView recyclerView, int i, int i2, Object obj) {
        mo24131c(recyclerView, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo24148a(RecyclerView recyclerView, int i, int i2, int i3) {
        Log.m28190a("onItemsMoved", String.format(Locale.US, "from = %d, to = %d, itemCount = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), 1);
        super.mo24148a(recyclerView, i, i2, i3);
        m28435b(Math.min(i, i2));
    }

    /* renamed from: b */
    private void m28435b(int i) {
        String str = f10180h;
        Log.m28191a(str, "cache purged from position " + i);
        this.f10187H.mo28150f(i);
        int c = this.f10187H.mo28156c(i);
        Integer num = this.f10188I;
        if (num != null) {
            c = Math.min(num.intValue(), c);
        }
        this.f10188I = Integer.valueOf(c);
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: b */
    public void mo28130b(boolean z) {
        this.f10186G = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IScrollingContract
    /* renamed from: x */
    public boolean mo28128x() {
        return this.f10186G;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: e */
    public void mo11864e(int i) {
        if (i >= mo28462U() || i < 0) {
            Log.m28183e("span layout manager", "Cannot scroll to " + i + ", item count " + mo28462U());
            return;
        }
        Integer c = this.f10187H.mo28157c();
        Integer num = this.f10188I;
        if (num == null) {
            num = c;
        }
        this.f10188I = num;
        if (c != null && i < c.intValue()) {
            i = this.f10187H.mo28156c(i);
        }
        this.f10194O = this.f10197R.mo28381b();
        this.f10194O.m28391a(Integer.valueOf(i));
        super.m32717y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public void mo11900a(RecyclerView recyclerView, RecyclerView.C0829r rVar, int i) {
        if (i >= mo28462U() || i < 0) {
            Log.m28183e("span layout manager", "Cannot scroll to " + i + ", item count " + mo28462U());
            return;
        }
        RecyclerView.AbstractC0826q a = this.f10198S.mo28103a(recyclerView.getContext(), i, 150, this.f10194O);
        a.m32648c(i);
        m32779a(a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: h */
    public boolean mo11857h() {
        return this.f10198S.mo28101b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: i */
    public boolean mo7841i() {
        return this.f10198S.mo28105a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f10198S.mo28125a(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        return this.f10198S.mo28121b(i, mVar, rVar);
    }

    /* renamed from: ab */
    public VerticalScrollingController m28443ab() {
        return new VerticalScrollingController(this, this.f10195P, this);
    }

    /* renamed from: ac */
    public HorizontalScrollingController m28442ac() {
        return new HorizontalScrollingController(this, this.f10195P, this);
    }

    @Override // com.beloo.widget.chipslayoutmanager.ScrollingController.AbstractC1581a
    /* renamed from: a */
    public void mo28106a(IScrollingController jVar, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        m28437ah();
        this.f10194O = this.f10197R.mo28380c();
        AbstractCriteriaFactory a = this.f10195P.mo28286a();
        a.m28325b(1);
        LayouterFactory a2 = this.f10195P.mo28283a(a, this.f10199T.m28320a());
        m28434b(mVar, a2.m28259a(this.f10194O), a2.m28254b(this.f10194O));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: d */
    public int mo11866d(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28123a(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public int mo11860f(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28120b(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public int mo11856h(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28116c(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public int mo11862e(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28111e(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public int mo11871c(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28113d(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public int mo11858g(RecyclerView.C0829r rVar) {
        return this.f10198S.mo28110f(rVar);
    }
}
