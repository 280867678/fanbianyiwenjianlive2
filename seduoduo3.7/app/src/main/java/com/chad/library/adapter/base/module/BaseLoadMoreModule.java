package com.chad.library.adapter.base.module;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.LoadMoreListenerImp;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.loadmore.BaseLoadMoreView;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LoadMoreModule.kt */
/* loaded from: classes.dex */
public class BaseLoadMoreModule implements LoadMoreListenerImp {

    /* renamed from: a */
    public OnLoadMoreListener f12512a;

    /* renamed from: d */
    public boolean f12515d;

    /* renamed from: f */
    public boolean f12517f;

    /* renamed from: j */
    public boolean f12521j;

    /* renamed from: k */
    public final BaseQuickAdapter<?, ?> f12522k;

    /* renamed from: b */
    public boolean f12513b = true;
    @NotNull

    /* renamed from: c */
    public LoadMoreStatus f12514c = LoadMoreStatus.Complete;
    @NotNull

    /* renamed from: e */
    public BaseLoadMoreView f12516e = LoadMoreModuleConfig.m31804a();

    /* renamed from: g */
    public boolean f12518g = true;

    /* renamed from: h */
    public boolean f12519h = true;

    /* renamed from: i */
    public int f12520i = 1;

    public BaseLoadMoreModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        this.f12522k = baseQuickAdapter;
    }

    @NotNull
    /* renamed from: c */
    public final LoadMoreStatus m31816c() {
        return this.f12514c;
    }

    @NotNull
    /* renamed from: d */
    public final BaseLoadMoreView m31814d() {
        return this.f12516e;
    }

    /* renamed from: e */
    public final int m31813e() {
        if (this.f12522k.m31936y()) {
            return -1;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.f12522k;
        return baseQuickAdapter.m31946o() + baseQuickAdapter.m31952j().size() + baseQuickAdapter.m31949l();
    }

    /* renamed from: f */
    public final boolean m31812f() {
        if (this.f12512a == null || !this.f12521j) {
            return false;
        }
        if (this.f12514c != LoadMoreStatus.End || !this.f12515d) {
            return !this.f12522k.m31952j().isEmpty();
        }
        return false;
    }

    /* renamed from: g */
    public final void m31811g() {
        this.f12514c = LoadMoreStatus.Loading;
        RecyclerView t = this.f12522k.m31941t();
        if (t != null) {
            t.post(new Runnable() { // from class: com.chad.library.adapter.base.module.BaseLoadMoreModule$invokeLoadMoreListener$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    OnLoadMoreListener onLoadMoreListener;
                    onLoadMoreListener = BaseLoadMoreModule.this.f12512a;
                    if (onLoadMoreListener != null) {
                        onLoadMoreListener.mo10726a();
                    }
                }
            });
            return;
        }
        OnLoadMoreListener onLoadMoreListener = this.f12512a;
        if (onLoadMoreListener != null) {
            onLoadMoreListener.mo10726a();
        }
    }

    /* renamed from: h */
    public final void m31810h() {
        if (m31812f()) {
            this.f12514c = LoadMoreStatus.Complete;
            this.f12522k.m37430c(m31813e());
            m31831a();
        }
    }

    @JvmOverloads
    /* renamed from: i */
    public final void m31809i() {
        m31824a(this, false, 1, null);
    }

    /* renamed from: j */
    public final void m31808j() {
        if (m31812f()) {
            this.f12514c = LoadMoreStatus.Fail;
            this.f12522k.m37430c(m31813e());
        }
    }

    /* renamed from: k */
    public final void m31807k() {
        LoadMoreStatus loadMoreStatus = this.f12514c;
        LoadMoreStatus loadMoreStatus2 = LoadMoreStatus.Loading;
        if (loadMoreStatus != loadMoreStatus2) {
            this.f12514c = loadMoreStatus2;
            this.f12522k.m37430c(m31813e());
            m31811g();
        }
    }

    /* renamed from: l */
    public final void m31806l() {
        if (this.f12512a != null) {
            m31815c(true);
            this.f12514c = LoadMoreStatus.Complete;
        }
    }

    /* renamed from: b */
    public final boolean m31819b() {
        return this.f12517f;
    }

    /* renamed from: c */
    public final void m31815c(boolean z) {
        boolean f = m31812f();
        this.f12521j = z;
        boolean f2 = m31812f();
        if (f) {
            if (!f2) {
                this.f12522k.m37424e(m31813e());
            }
        } else if (f2) {
            this.f12514c = LoadMoreStatus.Complete;
            this.f12522k.m37427d(m31813e());
        }
    }

    /* renamed from: b */
    public final void m31817b(boolean z) {
        this.f12518g = z;
    }

    /* renamed from: a */
    public final void m31822a(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.module.BaseLoadMoreModule$setupViewHolder$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (BaseLoadMoreModule.this.m31816c() == LoadMoreStatus.Fail) {
                    BaseLoadMoreModule.this.m31807k();
                } else if (BaseLoadMoreModule.this.m31816c() == LoadMoreStatus.Complete) {
                    BaseLoadMoreModule.this.m31807k();
                } else if (BaseLoadMoreModule.this.m31819b() && BaseLoadMoreModule.this.m31816c() == LoadMoreStatus.End) {
                    BaseLoadMoreModule.this.m31807k();
                }
            }
        });
    }

    /* renamed from: a */
    public final void m31830a(int i) {
        LoadMoreStatus loadMoreStatus;
        if (this.f12518g && m31812f() && i >= this.f12522k.mo8888b() - this.f12520i && (loadMoreStatus = this.f12514c) == LoadMoreStatus.Complete && loadMoreStatus != LoadMoreStatus.Loading && this.f12513b) {
            m31811g();
        }
    }

    /* renamed from: a */
    public final void m31831a() {
        final RecyclerView.LayoutManager layoutManager;
        if (!this.f12519h) {
            this.f12513b = false;
            RecyclerView t = this.f12522k.m31941t();
            if (t != null && (layoutManager = t.getLayoutManager()) != null) {
                Intrinsics.m3932a((Object) layoutManager, "recyclerView.layoutManager ?: return");
                if (layoutManager instanceof LinearLayoutManager) {
                    t.postDelayed(new Runnable() { // from class: com.chad.library.adapter.base.module.BaseLoadMoreModule$checkDisableLoadMoreIfNotFullPage$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean a;
                            a = BaseLoadMoreModule.this.m31829a((LinearLayoutManager) layoutManager);
                            if (a) {
                                BaseLoadMoreModule.this.f12513b = true;
                            }
                        }
                    }, 50L);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    t.postDelayed(new Runnable() { // from class: com.chad.library.adapter.base.module.BaseLoadMoreModule$checkDisableLoadMoreIfNotFullPage$2
                        @Override // java.lang.Runnable
                        public final void run() {
                            int a;
                            BaseQuickAdapter baseQuickAdapter;
                            int[] iArr = new int[((StaggeredGridLayoutManager) layoutManager).m37134L()];
                            ((StaggeredGridLayoutManager) layoutManager).m37098a(iArr);
                            a = BaseLoadMoreModule.this.m31820a(iArr);
                            int i = a + 1;
                            baseQuickAdapter = BaseLoadMoreModule.this.f12522k;
                            if (i != baseQuickAdapter.mo8888b()) {
                                BaseLoadMoreModule.this.f12513b = true;
                            }
                        }
                    }, 50L);
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m31829a(LinearLayoutManager linearLayoutManager) {
        return (linearLayoutManager.m37718J() + 1 == this.f12522k.mo8888b() && linearLayoutManager.m37721G() == 0) ? false : true;
    }

    /* renamed from: a */
    public final int m31820a(int[] iArr) {
        int i = -1;
        if (iArr != null) {
            if (!(iArr.length == 0)) {
                for (int i2 : iArr) {
                    if (i2 > i) {
                        i = i2;
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: a */
    public static /* synthetic */ void m31824a(BaseLoadMoreModule baseLoadMoreModule, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            baseLoadMoreModule.m31821a(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m31821a(boolean z) {
        if (m31812f()) {
            this.f12515d = z;
            this.f12514c = LoadMoreStatus.End;
            if (z) {
                this.f12522k.m37424e(m31813e());
            } else {
                this.f12522k.m37430c(m31813e());
            }
        }
    }

    /* renamed from: a */
    public void m31828a(@Nullable OnLoadMoreListener onLoadMoreListener) {
        this.f12512a = onLoadMoreListener;
        m31815c(true);
    }
}
