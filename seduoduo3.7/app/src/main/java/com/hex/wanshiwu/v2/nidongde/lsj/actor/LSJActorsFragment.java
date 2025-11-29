package com.hex.wanshiwu.v2.nidongde.lsj.actor;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActor;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActorsResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActorsResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosActivity;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p253p.p254a.C2092a;
import us.ljj.vip01.C5413R;

/* compiled from: LSJActorsFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.actor.LSJActorsFragment */
/* loaded from: classes2.dex */
public final class LSJActorsFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30442fa = new Companion(null);

    /* renamed from: ga */
    public LSJActorAdapter f30443ga;

    /* compiled from: LSJActorsFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.actor.LSJActorsFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LSJActorsFragment m12607a() {
            return new LSJActorsFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 3);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LSJActorAdapter lSJActorAdapter = this.f30443ga;
        if (lSJActorAdapter != null) {
            return lSJActorAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(15.0f), true, 0, 0, 12, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30443ga = new LSJActorAdapter(this, R.layout.mm_dashboard_item);
        LSJActorAdapter lSJActorAdapter = this.f30443ga;
        if (lSJActorAdapter != null) {
            lSJActorAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.p.a.e
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    LSJActorsFragment.m12613a(LSJActorsFragment.this, baseQuickAdapter, view, i);
                }
            });
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m12614Va() {
        if (LSJApi.f30444a.m12592a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            LSJApi a = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(LSJApi.DefaultImpls.m12588a(a, 0, 0, 3, null).m5665a(C2092a.f8172a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJActorsFragment.m12610a(LSJActorsFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.p.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJActorsFragment.m12611a(LSJActorsFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.lsg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.p.a.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                LSJActorsFragment.m12612a(LSJActorsFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m12614Va();
    }

    /* renamed from: a */
    public static final void m12612a(LSJActorsFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.lsg_bg);
    }

    /* renamed from: a */
    public static final void m12613a(LSJActorsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LSJActor lSJActor = obj instanceof LSJActor ? (LSJActor) obj : null;
        if (lSJActor != null) {
            LSJVideosActivity.Companion companion = LSJVideosActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m12436a(Ea, lSJActor.getUserId(), lSJActor.getNickName()));
        }
    }

    /* renamed from: a */
    public static final List m12609a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJActorsResponse) it.deserialization(new LSJActorsResponseType())).getData();
    }

    /* renamed from: a */
    public static final void m12610a(LSJActorsFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJActorAdapter lSJActorAdapter = this$0.f30443ga;
        if (lSJActorAdapter != null) {
            lSJActorAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12608a(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12611a(LSJActorsFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJActorAdapter lSJActorAdapter = this$0.f30443ga;
        if (lSJActorAdapter != null) {
            lSJActorAdapter.m31943r().m31810h();
            LSJActorAdapter lSJActorAdapter2 = this$0.f30443ga;
            if (lSJActorAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lSJActorAdapter2.m31943r(), false, 1, null);
                ToastUtils.m8718a((CharSequence) "无更多更数据");
                return;
            }
            Intrinsics.m3918f("adapter");
            throw null;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public final void m12608a(List<LSJActor> list) {
        LSJActorAdapter lSJActorAdapter = this.f30443ga;
        if (lSJActorAdapter != null) {
            lSJActorAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
