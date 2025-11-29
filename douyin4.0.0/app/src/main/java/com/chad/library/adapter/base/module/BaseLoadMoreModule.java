package com.chad.library.adapter.base.module;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.BaseLoadMoreView;
import com.chad.library.adapter.base.p166g.LoadMoreListenerImp;
import com.chad.library.adapter.base.p166g.OnLoadMoreListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.C3158ac;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LoadMoreModule.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020 H\u0000¢\u0006\u0002\b-J\u0006\u0010.\u001a\u00020+J\u0012\u0010/\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u0006\u00102\u001a\u00020\u0006J\b\u00103\u001a\u00020+H\u0002J\u0010\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u000206H\u0002J\u0006\u00107\u001a\u00020+J\u0012\u00108\u001a\u00020+2\b\b\u0002\u00109\u001a\u00020\u0006H\u0007J\u0006\u0010:\u001a\u00020+J\u0006\u0010;\u001a\u00020+J\r\u0010<\u001a\u00020+H\u0000¢\u0006\u0002\b=J\u0012\u0010>\u001a\u00020+2\b\u0010?\u001a\u0004\u0018\u00010$H\u0016J\u0015\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020BH\u0000¢\u0006\u0002\bCR\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u00020 2\u0006\u0010\r\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010)¨\u0006D"}, m3940d2 = {"Lcom/chad/library/adapter/base/module/BaseLoadMoreModule;", "Lcom/chad/library/adapter/base/listener/LoadMoreListenerImp;", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)V", "enableLoadMoreEndClick", "", "getEnableLoadMoreEndClick", "()Z", "setEnableLoadMoreEndClick", "(Z)V", "isAutoLoadMore", "setAutoLoadMore", "value", "isEnableLoadMore", "setEnableLoadMore", "isEnableLoadMoreIfNotFullPage", "setEnableLoadMoreIfNotFullPage", "<set-?>", "isLoadEndMoreGone", "isLoading", "Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "loadMoreStatus", "getLoadMoreStatus", "()Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "loadMoreView", "Lcom/chad/library/adapter/base/loadmore/BaseLoadMoreView;", "getLoadMoreView", "()Lcom/chad/library/adapter/base/loadmore/BaseLoadMoreView;", "setLoadMoreView", "(Lcom/chad/library/adapter/base/loadmore/BaseLoadMoreView;)V", "loadMoreViewPosition", "", "getLoadMoreViewPosition", "()I", "mLoadMoreListener", "Lcom/chad/library/adapter/base/listener/OnLoadMoreListener;", "mNextLoadEnable", "preLoadNumber", "getPreLoadNumber", "setPreLoadNumber", "(I)V", "autoLoadMore", "", "position", "autoLoadMore$com_github_CymChad_brvah", "checkDisableLoadMoreIfNotFullPage", "getTheBiggestNumber", "numbers", "", "hasLoadMoreView", "invokeLoadMoreListener", "isFullScreen", "llm", "Landroidx/recyclerview/widget/LinearLayoutManager;", "loadMoreComplete", "loadMoreEnd", "gone", "loadMoreFail", "loadMoreToLoading", "reset", "reset$com_github_CymChad_brvah", "setOnLoadMoreListener", C3158ac.AbstractC3159a.f21455a, "setupViewHolder", "viewHolder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "setupViewHolder$com_github_CymChad_brvah", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.h.b  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public class BaseLoadMoreModule implements LoadMoreListenerImp {

    /* renamed from: a */
    private OnLoadMoreListener f14529a;

    /* renamed from: d */
    private boolean f14532d;

    /* renamed from: f */
    private boolean f14534f;

    /* renamed from: j */
    private boolean f14538j;

    /* renamed from: k */
    private final BaseQuickAdapter<?, ?> f14539k;

    /* renamed from: b */
    private boolean f14530b = true;
    @NotNull

    /* renamed from: c */
    private BaseLoadMoreView f14531c = BaseLoadMoreView.Complete;
    @NotNull

    /* renamed from: e */
    private com.chad.library.adapter.base.loadmore.BaseLoadMoreView f14533e = LoadMoreModuleConfig.m26879b();

    /* renamed from: g */
    private boolean f14535g = true;

    /* renamed from: h */
    private boolean f14536h = true;

    /* renamed from: i */
    private int f14537i = 1;

    @JvmOverloads
    /* renamed from: n */
    public final void m26894n() {
        m26920a(this, false, 1, null);
    }

    public BaseLoadMoreModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        this.f14539k = baseQuickAdapter;
    }

    @NotNull
    /* renamed from: a */
    public final BaseLoadMoreView m26929a() {
        return this.f14531c;
    }

    /* renamed from: b */
    public final boolean m26914b() {
        return this.f14532d;
    }

    /* renamed from: a */
    public final void m26918a(@NotNull com.chad.library.adapter.base.loadmore.BaseLoadMoreView aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f14533e = aVar;
    }

    @NotNull
    /* renamed from: c */
    public final com.chad.library.adapter.base.loadmore.BaseLoadMoreView m26910c() {
        return this.f14533e;
    }

    /* renamed from: a */
    public final void m26916a(boolean z) {
        this.f14534f = z;
    }

    /* renamed from: d */
    public final boolean m26907d() {
        return this.f14534f;
    }

    /* renamed from: b */
    public final void m26911b(boolean z) {
        this.f14535g = z;
    }

    /* renamed from: e */
    public final boolean m26904e() {
        return this.f14535g;
    }

    /* renamed from: c */
    public final void m26908c(boolean z) {
        this.f14536h = z;
    }

    /* renamed from: f */
    public final boolean m26902f() {
        return this.f14536h;
    }

    /* renamed from: g */
    public final int m26901g() {
        return this.f14537i;
    }

    /* renamed from: a */
    public final void m26928a(int i) {
        if (i > 1) {
            this.f14537i = i;
        }
    }

    /* renamed from: h */
    public final boolean m26900h() {
        return this.f14531c == BaseLoadMoreView.Loading;
    }

    /* renamed from: i */
    public final int m26899i() {
        if (this.f14539k.m27276H()) {
            return -1;
        }
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.f14539k;
        return baseQuickAdapter.m27175z() + baseQuickAdapter.m27247b().size() + baseQuickAdapter.m27279E();
    }

    /* renamed from: j */
    public final boolean m26898j() {
        return this.f14538j;
    }

    /* renamed from: d */
    public final void m26905d(boolean z) {
        boolean l = m26896l();
        this.f14538j = z;
        boolean l2 = m26896l();
        if (l) {
            if (!l2) {
                this.f14539k.notifyItemRemoved(m26899i());
            }
        } else if (l2) {
            this.f14531c = BaseLoadMoreView.Complete;
            this.f14539k.notifyItemInserted(m26899i());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadMoreModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.b$d */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2330d implements View.OnClickListener {
        View$OnClickListenerC2330d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (BaseLoadMoreModule.this.m26929a() == BaseLoadMoreView.Fail) {
                BaseLoadMoreModule.this.m26897k();
            } else if (BaseLoadMoreModule.this.m26929a() == BaseLoadMoreView.Complete) {
                BaseLoadMoreModule.this.m26897k();
            } else if (BaseLoadMoreModule.this.m26907d() && BaseLoadMoreModule.this.m26929a() == BaseLoadMoreView.End) {
                BaseLoadMoreModule.this.m26897k();
            }
        }
    }

    /* renamed from: a */
    public final void m26917a(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        viewHolder.itemView.setOnClickListener(new View$OnClickListenerC2330d());
    }

    /* renamed from: k */
    public final void m26897k() {
        if (this.f14531c != BaseLoadMoreView.Loading) {
            this.f14531c = BaseLoadMoreView.Loading;
            this.f14539k.notifyItemChanged(m26899i());
            m26890r();
        }
    }

    /* renamed from: l */
    public final boolean m26896l() {
        if (this.f14529a == null || !this.f14538j) {
            return false;
        }
        if (this.f14531c != BaseLoadMoreView.End || !this.f14532d) {
            return !this.f14539k.m27247b().isEmpty();
        }
        return false;
    }

    /* renamed from: b */
    public final void m26913b(int i) {
        if (this.f14535g && m26896l() && i >= this.f14539k.getItemCount() - this.f14537i && this.f14531c == BaseLoadMoreView.Complete && this.f14531c != BaseLoadMoreView.Loading && this.f14530b) {
            m26890r();
        }
    }

    /* renamed from: r */
    private final void m26890r() {
        this.f14531c = BaseLoadMoreView.Loading;
        RecyclerView r = this.f14539k.m27183r();
        if (r != null) {
            r.post(new RunnableC2329c());
            return;
        }
        OnLoadMoreListener kVar = this.f14529a;
        if (kVar != null) {
            kVar.m26966a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadMoreModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, m3940d2 = {"<anonymous>", "", "run", "com/chad/library/adapter/base/module/BaseLoadMoreModule$invokeLoadMoreListener$1$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.b$c */
    /* loaded from: classes.dex */
    public static final class RunnableC2329c implements Runnable {
        RunnableC2329c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            OnLoadMoreListener kVar = BaseLoadMoreModule.this.f14529a;
            if (kVar != null) {
                kVar.m26966a();
            }
        }
    }

    /* renamed from: m */
    public final void m26895m() {
        RecyclerView.AbstractC0938f layoutManager;
        if (!this.f14536h) {
            this.f14530b = false;
            RecyclerView r = this.f14539k.m27183r();
            if (r != null && (layoutManager = r.getLayoutManager()) != null) {
                Intrinsics.checkExpressionValueIsNotNull(layoutManager, "recyclerView.layoutManager ?: return");
                if (layoutManager instanceof LinearLayoutManager) {
                    r.postDelayed(new RunnableC2327a(layoutManager), 50L);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    r.postDelayed(new RunnableC2328b(layoutManager), 50L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadMoreModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.b$a */
    /* loaded from: classes.dex */
    public static final class RunnableC2327a implements Runnable {

        /* renamed from: b */
        final /* synthetic */ RecyclerView.AbstractC0938f f14541b;

        RunnableC2327a(RecyclerView.AbstractC0938f fVar) {
            this.f14541b = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (BaseLoadMoreModule.this.m26927a((LinearLayoutManager) this.f14541b)) {
                BaseLoadMoreModule.this.f14530b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoadMoreModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.b$b */
    /* loaded from: classes.dex */
    public static final class RunnableC2328b implements Runnable {

        /* renamed from: b */
        final /* synthetic */ RecyclerView.AbstractC0938f f14543b;

        RunnableC2328b(RecyclerView.AbstractC0938f fVar) {
            this.f14543b = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = new int[((StaggeredGridLayoutManager) this.f14543b).m36577d()];
            ((StaggeredGridLayoutManager) this.f14543b).m36575d(iArr);
            if (BaseLoadMoreModule.this.m26915a(iArr) + 1 != BaseLoadMoreModule.this.f14539k.getItemCount()) {
                BaseLoadMoreModule.this.f14530b = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m26927a(LinearLayoutManager linearLayoutManager) {
        return (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == this.f14539k.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final int m26915a(int[] iArr) {
        int i = -1;
        if (iArr != null) {
            if (!(iArr.length == 0)) {
                for (int i2 : iArr) {
                    if (i2 > i) {
                        i = i2;
                    }
                }
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m26920a(BaseLoadMoreModule bVar, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            bVar.m26903e(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
    }

    @JvmOverloads
    /* renamed from: e */
    public final void m26903e(boolean z) {
        if (m26896l()) {
            this.f14532d = z;
            this.f14531c = BaseLoadMoreView.End;
            if (z) {
                this.f14539k.notifyItemRemoved(m26899i());
            } else {
                this.f14539k.notifyItemChanged(m26899i());
            }
        }
    }

    /* renamed from: o */
    public final void m26893o() {
        if (m26896l()) {
            this.f14531c = BaseLoadMoreView.Complete;
            this.f14539k.notifyItemChanged(m26899i());
            m26895m();
        }
    }

    /* renamed from: p */
    public final void m26892p() {
        if (m26896l()) {
            this.f14531c = BaseLoadMoreView.Fail;
            this.f14539k.notifyItemChanged(m26899i());
        }
    }

    @Override // com.chad.library.adapter.base.p166g.LoadMoreListenerImp
    /* renamed from: a */
    public void mo26926a(@Nullable OnLoadMoreListener kVar) {
        this.f14529a = kVar;
        m26905d(true);
    }

    /* renamed from: q */
    public final void m26891q() {
        if (this.f14529a != null) {
            m26905d(true);
            this.f14531c = BaseLoadMoreView.Complete;
        }
    }
}
