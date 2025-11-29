package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.yanzhenjie.recyclerview.touch.AbstractC17299b;
import com.yanzhenjie.recyclerview.touch.AbstractC17300c;
import com.yanzhenjie.recyclerview.touch.AbstractC17301d;
import com.yanzhenjie.recyclerview.touch.DefaultItemTouchHelper;
import com.yanzhenjie.recyclerview.widget.DefaultLoadMoreView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class SwipeRecyclerView extends RecyclerView {

    /* renamed from: a */
    public static final int f54891a = 1;

    /* renamed from: b */
    public static final int f54892b = -1;

    /* renamed from: f */
    private static final int f54893f = -1;

    /* renamed from: A */
    private AbstractC17278f f54894A;

    /* renamed from: B */
    private AbstractC17277e f54895B;

    /* renamed from: c */
    protected int f54896c;

    /* renamed from: d */
    protected SwipeMenuLayout f54897d;

    /* renamed from: e */
    protected int f54898e;

    /* renamed from: g */
    private int f54899g;

    /* renamed from: h */
    private int f54900h;

    /* renamed from: i */
    private boolean f54901i;

    /* renamed from: j */
    private DefaultItemTouchHelper f54902j;

    /* renamed from: k */
    private AbstractC17296l f54903k;

    /* renamed from: l */
    private AbstractC17291h f54904l;

    /* renamed from: m */
    private AbstractC17289f f54905m;

    /* renamed from: n */
    private AbstractC17290g f54906n;

    /* renamed from: o */
    private C17279a f54907o;

    /* renamed from: p */
    private boolean f54908p;

    /* renamed from: q */
    private List<Integer> f54909q;

    /* renamed from: r */
    private RecyclerView.AdapterDataObserver f54910r;

    /* renamed from: s */
    private List<View> f54911s;

    /* renamed from: t */
    private List<View> f54912t;

    /* renamed from: u */
    private int f54913u;

    /* renamed from: v */
    private boolean f54914v;

    /* renamed from: w */
    private boolean f54915w;

    /* renamed from: x */
    private boolean f54916x;

    /* renamed from: y */
    private boolean f54917y;

    /* renamed from: z */
    private boolean f54918z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC17273a {
    }

    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$e */
    /* loaded from: classes5.dex */
    public interface AbstractC17277e {
        /* renamed from: a */
        void m18971a();
    }

    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$f */
    /* loaded from: classes5.dex */
    public interface AbstractC17278f {
        /* renamed from: a */
        void mo18857a();

        /* renamed from: a */
        void mo18856a(int i, String str);

        /* renamed from: a */
        void mo18855a(AbstractC17277e eVar);

        /* renamed from: a */
        void mo18854a(boolean z, boolean z2);
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f54898e = -1;
        this.f54908p = true;
        this.f54909q = new ArrayList();
        this.f54910r = new RecyclerView.AdapterDataObserver() { // from class: com.yanzhenjie.recyclerview.SwipeRecyclerView.2
            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                SwipeRecyclerView.this.f54907o.notifyDataSetChanged();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i2, int i3) {
                SwipeRecyclerView.this.f54907o.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i2, int i3, Object obj) {
                SwipeRecyclerView.this.f54907o.notifyItemRangeChanged(i2 + SwipeRecyclerView.this.getHeaderCount(), i3, obj);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i2, int i3) {
                SwipeRecyclerView.this.f54907o.notifyItemRangeInserted(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i2, int i3) {
                SwipeRecyclerView.this.f54907o.notifyItemRangeRemoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i2, int i3, int i4) {
                SwipeRecyclerView.this.f54907o.notifyItemMoved(i2 + SwipeRecyclerView.this.getHeaderCount(), i3 + SwipeRecyclerView.this.getHeaderCount());
            }
        };
        this.f54911s = new ArrayList();
        this.f54912t = new ArrayList();
        this.f54913u = -1;
        this.f54914v = false;
        this.f54915w = true;
        this.f54916x = false;
        this.f54917y = true;
        this.f54918z = false;
        this.f54896c = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* renamed from: f */
    private void m18973f() {
        if (this.f54902j == null) {
            this.f54902j = new DefaultItemTouchHelper();
            this.f54902j.attachToRecyclerView(this);
        }
    }

    public void setOnItemMoveListener(AbstractC17299b bVar) {
        m18973f();
        this.f54902j.setOnItemMoveListener(bVar);
    }

    public void setOnItemMovementListener(AbstractC17300c cVar) {
        m18973f();
        this.f54902j.setOnItemMovementListener(cVar);
    }

    public void setOnItemStateChangedListener(AbstractC17301d dVar) {
        m18973f();
        this.f54902j.setOnItemStateChangedListener(dVar);
    }

    public void setSwipeItemMenuEnabled(boolean z) {
        this.f54908p = z;
    }

    /* renamed from: a */
    public boolean m18997a() {
        return this.f54908p;
    }

    public void setSwipeItemMenuEnabled(int i, boolean z) {
        if (z) {
            if (this.f54909q.contains(Integer.valueOf(i))) {
                this.f54909q.remove(Integer.valueOf(i));
            }
        } else if (!this.f54909q.contains(Integer.valueOf(i))) {
            this.f54909q.add(Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public boolean m18996a(int i) {
        return !this.f54909q.contains(Integer.valueOf(i));
    }

    public void setLongPressDragEnabled(boolean z) {
        m18973f();
        this.f54902j.m18883a(z);
    }

    /* renamed from: b */
    public boolean m18986b() {
        m18973f();
        return this.f54902j.m18880c();
    }

    public void setItemViewSwipeEnabled(boolean z) {
        m18973f();
        this.f54901i = z;
        this.f54902j.m18881b(z);
    }

    /* renamed from: c */
    public boolean m18981c() {
        m18973f();
        return this.f54902j.m18879d();
    }

    /* renamed from: a */
    public void m18991a(RecyclerView.ViewHolder viewHolder) {
        m18973f();
        this.f54902j.startDrag(viewHolder);
    }

    /* renamed from: b */
    public void m18983b(RecyclerView.ViewHolder viewHolder) {
        m18973f();
        this.f54902j.startSwipe(viewHolder);
    }

    /* renamed from: a */
    private void m18988a(String str) {
        if (this.f54907o != null) {
            throw new IllegalStateException(str);
        }
    }

    public void setOnItemClickListener(AbstractC17289f fVar) {
        if (fVar != null) {
            m18988a("Cannot set item click listener, setAdapter has already been called.");
            this.f54905m = new C17274b(this, fVar);
        }
    }

    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$b */
    /* loaded from: classes5.dex */
    private static class C17274b implements AbstractC17289f {

        /* renamed from: a */
        private SwipeRecyclerView f54923a;

        /* renamed from: b */
        private AbstractC17289f f54924b;

        public C17274b(SwipeRecyclerView swipeRecyclerView, AbstractC17289f fVar) {
            this.f54923a = swipeRecyclerView;
            this.f54924b = fVar;
        }

        @Override // com.yanzhenjie.recyclerview.AbstractC17289f
        /* renamed from: a */
        public void mo18929a(View view, int i) {
            int headerCount = i - this.f54923a.getHeaderCount();
            if (headerCount >= 0) {
                this.f54924b.mo18929a(view, headerCount);
            }
        }
    }

    public void setOnItemLongClickListener(AbstractC17290g gVar) {
        if (gVar != null) {
            m18988a("Cannot set item long click listener, setAdapter has already been called.");
            this.f54906n = new C17275c(this, gVar);
        }
    }

    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$c */
    /* loaded from: classes5.dex */
    private static class C17275c implements AbstractC17290g {

        /* renamed from: a */
        private SwipeRecyclerView f54925a;

        /* renamed from: b */
        private AbstractC17290g f54926b;

        public C17275c(SwipeRecyclerView swipeRecyclerView, AbstractC17290g gVar) {
            this.f54925a = swipeRecyclerView;
            this.f54926b = gVar;
        }

        @Override // com.yanzhenjie.recyclerview.AbstractC17290g
        /* renamed from: a */
        public void mo18928a(View view, int i) {
            int headerCount = i - this.f54925a.getHeaderCount();
            if (headerCount >= 0) {
                this.f54926b.mo18928a(view, headerCount);
            }
        }
    }

    public void setSwipeMenuCreator(AbstractC17296l lVar) {
        if (lVar != null) {
            m18988a("Cannot set menu creator, setAdapter has already been called.");
            this.f54903k = lVar;
        }
    }

    public void setOnItemMenuClickListener(AbstractC17291h hVar) {
        if (hVar != null) {
            m18988a("Cannot set menu item click listener, setAdapter has already been called.");
            this.f54904l = new C17276d(this, hVar);
        }
    }

    /* renamed from: com.yanzhenjie.recyclerview.SwipeRecyclerView$d */
    /* loaded from: classes5.dex */
    private static class C17276d implements AbstractC17291h {

        /* renamed from: a */
        private SwipeRecyclerView f54927a;

        /* renamed from: b */
        private AbstractC17291h f54928b;

        public C17276d(SwipeRecyclerView swipeRecyclerView, AbstractC17291h hVar) {
            this.f54927a = swipeRecyclerView;
            this.f54928b = hVar;
        }

        @Override // com.yanzhenjie.recyclerview.AbstractC17291h
        public void onItemClick(C17295k kVar, int i) {
            int headerCount = i - this.f54927a.getHeaderCount();
            if (headerCount >= 0) {
                this.f54928b.onItemClick(kVar, headerCount);
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.yanzhenjie.recyclerview.SwipeRecyclerView.1
                @Override // android.support.p022v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (SwipeRecyclerView.this.f54907o.m18962b(i) || SwipeRecyclerView.this.f54907o.m18958c(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i - SwipeRecyclerView.this.getHeaderCount());
                    }
                    return 1;
                }
            });
        }
        super.setLayoutManager(layoutManager);
    }

    public RecyclerView.Adapter getOriginAdapter() {
        C17279a aVar = this.f54907o;
        if (aVar == null) {
            return null;
        }
        return aVar.m18970a();
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        C17279a aVar = this.f54907o;
        if (aVar != null) {
            aVar.m18970a().unregisterAdapterDataObserver(this.f54910r);
        }
        if (adapter == null) {
            this.f54907o = null;
        } else {
            adapter.registerAdapterDataObserver(this.f54910r);
            this.f54907o = new C17279a(getContext(), adapter);
            this.f54907o.setOnItemClickListener(this.f54905m);
            this.f54907o.setOnItemLongClickListener(this.f54906n);
            this.f54907o.m18965a(this.f54903k);
            this.f54907o.setOnItemMenuClickListener(this.f54904l);
            if (this.f54911s.size() > 0) {
                for (View view : this.f54911s) {
                    this.f54907o.m18967a(view);
                }
            }
            if (this.f54912t.size() > 0) {
                for (View view2 : this.f54912t) {
                    this.f54907o.m18955d(view2);
                }
            }
        }
        super.setAdapter(this.f54907o);
    }

    /* renamed from: a */
    public void m18990a(View view) {
        this.f54911s.add(view);
        C17279a aVar = this.f54907o;
        if (aVar != null) {
            aVar.m18961b(view);
        }
    }

    /* renamed from: b */
    public void m18982b(View view) {
        this.f54911s.remove(view);
        C17279a aVar = this.f54907o;
        if (aVar != null) {
            aVar.m18957c(view);
        }
    }

    /* renamed from: c */
    public void m18979c(View view) {
        this.f54912t.add(view);
        C17279a aVar = this.f54907o;
        if (aVar != null) {
            aVar.m18954e(view);
        }
    }

    /* renamed from: d */
    public void m18976d(View view) {
        this.f54912t.remove(view);
        C17279a aVar = this.f54907o;
        if (aVar != null) {
            aVar.m18953f(view);
        }
    }

    public int getHeaderCount() {
        C17279a aVar = this.f54907o;
        if (aVar == null) {
            return 0;
        }
        return aVar.m18963b();
    }

    public int getFooterCount() {
        C17279a aVar = this.f54907o;
        if (aVar == null) {
            return 0;
        }
        return aVar.m18959c();
    }

    /* renamed from: b */
    public int m18985b(int i) {
        C17279a aVar = this.f54907o;
        if (aVar == null) {
            return 0;
        }
        return aVar.getItemViewType(i);
    }

    /* renamed from: c */
    public void m18980c(int i) {
        m18994a(i, 1, 200);
    }

    /* renamed from: a */
    public void m18995a(int i, int i2) {
        m18994a(i, 1, i2);
    }

    /* renamed from: d */
    public void m18977d(int i) {
        m18994a(i, -1, 200);
    }

    /* renamed from: b */
    public void m18984b(int i, int i2) {
        m18994a(i, -1, i2);
    }

    /* renamed from: a */
    public void m18994a(int i, int i2, int i3) {
        SwipeMenuLayout swipeMenuLayout = this.f54897d;
        if (swipeMenuLayout != null && swipeMenuLayout.mo18952a()) {
            this.f54897d.mo18937m();
        }
        int headerCount = i + getHeaderCount();
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (findViewHolderForAdapterPosition != null) {
            View e = m18974e(findViewHolderForAdapterPosition.itemView);
            if (e instanceof SwipeMenuLayout) {
                this.f54897d = (SwipeMenuLayout) e;
                if (i2 == -1) {
                    this.f54898e = headerCount;
                    this.f54897d.mo18949b(i3);
                } else if (i2 == 1) {
                    this.f54898e = headerCount;
                    this.f54897d.mo18951a(i3);
                }
            }
        }
    }

    /* renamed from: d */
    public void m18978d() {
        SwipeMenuLayout swipeMenuLayout = this.f54897d;
        if (swipeMenuLayout != null && swipeMenuLayout.mo18952a()) {
            this.f54897d.mo18937m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    @Override // android.support.p022v7.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yanzhenjie.recyclerview.SwipeRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    private boolean m18993a(int i, int i2, boolean z) {
        int i3 = this.f54899g - i;
        int i4 = this.f54900h - i2;
        if (Math.abs(i3) > this.f54896c && Math.abs(i3) > Math.abs(i4)) {
            return false;
        }
        if (Math.abs(i4) >= this.f54896c || Math.abs(i3) >= this.f54896c) {
            return z;
        }
        return false;
    }

    @Override // android.support.p022v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        int action = motionEvent.getAction();
        if (!(action == 0 || action == 1 || action != 2 || (swipeMenuLayout = this.f54897d) == null || !swipeMenuLayout.mo18952a())) {
            this.f54897d.mo18937m();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: e */
    private View m18974e(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return view;
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        this.f54913u = i;
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i3 = this.f54913u;
                if (i3 == 1 || i3 == 2) {
                    m18972g();
                }
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int itemCount2 = layoutManager.getItemCount();
            if (itemCount2 > 0) {
                int[] findLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
                if (itemCount2 == findLastCompletelyVisibleItemPositions[findLastCompletelyVisibleItemPositions.length - 1] + 1) {
                    int i4 = this.f54913u;
                    if (i4 == 1 || i4 == 2) {
                        m18972g();
                    }
                }
            }
        }
    }

    /* renamed from: g */
    private void m18972g() {
        if (!this.f54916x) {
            if (!this.f54915w) {
                AbstractC17278f fVar = this.f54894A;
                if (fVar != null) {
                    fVar.mo18855a(this.f54895B);
                }
            } else if (!this.f54914v && !this.f54917y && this.f54918z) {
                this.f54914v = true;
                AbstractC17278f fVar2 = this.f54894A;
                if (fVar2 != null) {
                    fVar2.mo18857a();
                }
                AbstractC17277e eVar = this.f54895B;
                if (eVar != null) {
                    eVar.m18971a();
                }
            }
        }
    }

    /* renamed from: e */
    public void m18975e() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        m18979c(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    public void setLoadMoreView(AbstractC17278f fVar) {
        this.f54894A = fVar;
    }

    public void setLoadMoreListener(AbstractC17277e eVar) {
        this.f54895B = eVar;
    }

    public void setAutoLoadMore(boolean z) {
        this.f54915w = z;
    }

    /* renamed from: a */
    public final void m18987a(boolean z, boolean z2) {
        this.f54914v = false;
        this.f54916x = false;
        this.f54917y = z;
        this.f54918z = z2;
        AbstractC17278f fVar = this.f54894A;
        if (fVar != null) {
            fVar.mo18854a(z, z2);
        }
    }

    /* renamed from: a */
    public void m18992a(int i, String str) {
        this.f54914v = false;
        this.f54916x = true;
        AbstractC17278f fVar = this.f54894A;
        if (fVar != null) {
            fVar.mo18856a(i, str);
        }
    }
}
