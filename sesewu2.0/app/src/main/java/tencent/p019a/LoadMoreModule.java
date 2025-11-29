package tencent.p019a;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Objects;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p244h3.OnLoadMoreListener;
import tencent.p275i3.BaseLoadMoreView;
import tencent.p275i3.EnumC2355b;
import tencent.p703vs.C5964j;

/* renamed from: tencent.a.a */
/* loaded from: classes.dex */
public class LoadMoreModule {

    /* renamed from: a */
    public OnLoadMoreListener f5110a;

    /* renamed from: d */
    public boolean f5113d;

    /* renamed from: i */
    public boolean f5118i;

    /* renamed from: j */
    public final BaseQuickAdapter<?, ?> f5119j;

    /* renamed from: b */
    public boolean f5111b = true;

    /* renamed from: c */
    public EnumC2355b f5112c = EnumC2355b.Complete;

    /* renamed from: e */
    public BaseLoadMoreView f5114e = C0810d.f5123a;

    /* renamed from: f */
    public boolean f5115f = true;

    /* renamed from: g */
    public boolean f5116g = true;

    /* renamed from: h */
    public int f5117h = 1;

    /* compiled from: java-style lambda group */
    /* renamed from: tencent.a.a$a */
    /* loaded from: classes.dex */
    public static final class RunnableC0806a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f5120a;

        /* renamed from: b */
        public final /* synthetic */ Object f5121b;

        /* renamed from: c */
        public final /* synthetic */ Object f5122c;

        public RunnableC0806a(int i, Object obj, Object obj2) {
            this.f5120a = i;
            this.f5121b = obj;
            this.f5122c = obj2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            int i3 = this.f5120a;
            int i4 = 0;
            if (i3 == 0) {
                LoadMoreModule aVar = (LoadMoreModule) this.f5121b;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView.AbstractC0169o) this.f5122c);
                Objects.requireNonNull(aVar);
                if (!(linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == aVar.f5119j.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0)) {
                    i4 = 1;
                }
                if (i4 != 0) {
                    ((LoadMoreModule) this.f5121b).f5111b = true;
                }
            } else if (i3 == 1) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ((RecyclerView.AbstractC0169o) this.f5122c);
                int i5 = staggeredGridLayoutManager.f1067a;
                int[] iArr = new int[i5];
                if (i5 >= i5) {
                    int i6 = 0;
                    while (true) {
                        i = -1;
                        if (i6 >= staggeredGridLayoutManager.f1067a) {
                            break;
                        }
                        StaggeredGridLayoutManager.C0197f fVar = staggeredGridLayoutManager.f1068b[i6];
                        if (StaggeredGridLayoutManager.this.f1074h) {
                            i2 = fVar.m12157g(0, fVar.f1115a.size(), true, true, false);
                        } else {
                            i2 = fVar.m12157g(fVar.f1115a.size() - 1, -1, true, true, false);
                        }
                        iArr[i6] = i2;
                        i6++;
                    }
                    Objects.requireNonNull((LoadMoreModule) this.f5121b);
                    if (!(i5 == 0)) {
                        while (i4 < i5) {
                            int i7 = iArr[i4];
                            if (i7 > i) {
                                i = i7;
                            }
                            i4++;
                        }
                    }
                    if (i + 1 != ((LoadMoreModule) this.f5121b).f5119j.getItemCount()) {
                        ((LoadMoreModule) this.f5121b).f5111b = true;
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + staggeredGridLayoutManager.f1067a + ", array size:" + i5);
            } else {
                throw null;
            }
        }
    }

    /* compiled from: LoadMoreModule.kt */
    /* renamed from: tencent.a.a$b */
    /* loaded from: classes.dex */
    public static final class RunnableC0807b implements Runnable {
        public RunnableC0807b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OnLoadMoreListener dVar = LoadMoreModule.this.f5110a;
            if (dVar != null) {
                dVar.mo82a();
            }
        }
    }

    public LoadMoreModule(BaseQuickAdapter<?, ?> bVar) {
        C5964j.m2152f(bVar, "baseQuickAdapter");
        this.f5119j = bVar;
    }

    /* renamed from: g */
    public static void m9962g(LoadMoreModule aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (aVar.m9965d()) {
            aVar.f5113d = z;
            aVar.f5112c = EnumC2355b.End;
            if (z) {
                aVar.f5119j.notifyItemRemoved(aVar.m9966c());
            } else {
                aVar.f5119j.notifyItemChanged(aVar.m9966c());
            }
        }
    }

    /* renamed from: a */
    public final void m9968a(int i) {
        EnumC2355b bVar;
        if (this.f5115f && m9965d() && i >= this.f5119j.getItemCount() - this.f5117h && (bVar = this.f5112c) == EnumC2355b.Complete && bVar != EnumC2355b.Loading && this.f5111b) {
            m9964e();
        }
    }

    /* renamed from: b */
    public final void m9967b() {
        RecyclerView.AbstractC0169o layoutManager;
        if (!this.f5116g) {
            this.f5111b = false;
            RecyclerView recyclerView = this.f5119j.f8764m;
            if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                C5964j.m2156b(layoutManager, "recyclerView.layoutManager ?: return");
                if (layoutManager instanceof LinearLayoutManager) {
                    recyclerView.postDelayed(new RunnableC0806a(0, this, layoutManager), 50L);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    recyclerView.postDelayed(new RunnableC0806a(1, this, layoutManager), 50L);
                }
            }
        }
    }

    /* renamed from: c */
    public final int m9966c() {
        if (this.f5119j.m8740j()) {
            return -1;
        }
        BaseQuickAdapter<?, ?> bVar = this.f5119j;
        return bVar.f8752a.size() + (bVar.m8739k() ? 1 : 0) + 0;
    }

    /* renamed from: d */
    public final boolean m9965d() {
        if (this.f5110a == null || !this.f5118i) {
            return false;
        }
        if (this.f5112c != EnumC2355b.End || !this.f5113d) {
            return !this.f5119j.f8752a.isEmpty();
        }
        return false;
    }

    /* renamed from: e */
    public final void m9964e() {
        this.f5112c = EnumC2355b.Loading;
        RecyclerView recyclerView = this.f5119j.f8764m;
        if (recyclerView != null) {
            recyclerView.post(new RunnableC0807b());
            return;
        }
        OnLoadMoreListener dVar = this.f5110a;
        if (dVar != null) {
            dVar.mo82a();
        }
    }

    /* renamed from: f */
    public final void m9963f() {
        if (m9965d()) {
            this.f5112c = EnumC2355b.Complete;
            this.f5119j.notifyItemChanged(m9966c());
            m9967b();
        }
    }

    /* renamed from: h */
    public final void m9961h() {
        EnumC2355b bVar = this.f5112c;
        EnumC2355b bVar2 = EnumC2355b.Loading;
        if (bVar != bVar2) {
            this.f5112c = bVar2;
            this.f5119j.notifyItemChanged(m9966c());
            m9964e();
        }
    }

    /* renamed from: i */
    public final void m9960i(boolean z) {
        boolean d = m9965d();
        this.f5118i = z;
        boolean d2 = m9965d();
        if (d) {
            if (!d2) {
                this.f5119j.notifyItemRemoved(m9966c());
            }
        } else if (d2) {
            this.f5112c = EnumC2355b.Complete;
            this.f5119j.notifyItemInserted(m9966c());
        }
    }
}
