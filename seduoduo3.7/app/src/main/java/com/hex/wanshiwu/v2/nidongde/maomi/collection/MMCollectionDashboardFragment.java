package com.hex.wanshiwu.v2.nidongde.maomi.collection;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: MMCollectionDashboardFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDashboardFragment */
/* loaded from: classes2.dex */
public final class MMCollectionDashboardFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30986fa = new Companion(null);

    /* renamed from: ga */
    public CollectionDashboardAdapter f30987ga;

    /* compiled from: MMCollectionDashboardFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDashboardFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MMCollectionDashboardFragment m11937a() {
            return new MMCollectionDashboardFragment();
        }
    }

    /* renamed from: a */
    public static final void m11939a(MMCollectionDashboardFragment this$0, MMResponse mMResponse) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11938a((List) mMResponse.getData());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new StaggeredGridLayoutManager(3, 1);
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
        this.f30987ga = new CollectionDashboardAdapter(this, R.layout.mm_dashboard_item);
        CollectionDashboardAdapter collectionDashboardAdapter = this.f30987ga;
        if (collectionDashboardAdapter != null) {
            collectionDashboardAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.t.a.a
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    MMCollectionDashboardFragment.m11940a(MMCollectionDashboardFragment.this, baseQuickAdapter, view, i);
                }
            });
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m11941Va() {
        if (MMApi.f30970a.m11958a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            MMApi a = MMApi.f30970a.m11958a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11960b().m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.t.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MMCollectionDashboardFragment.m11939a(MMCollectionDashboardFragment.this, (MMResponse) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m11941Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public CollectionDashboardAdapter mo9175Oa() {
        CollectionDashboardAdapter collectionDashboardAdapter = this.f30987ga;
        if (collectionDashboardAdapter != null) {
            return collectionDashboardAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        refreshLayout.m8541a(materialHeader);
    }

    /* renamed from: a */
    public static final void m11940a(MMCollectionDashboardFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MMCollectionModel mMCollectionModel = obj instanceof MMCollectionModel ? (MMCollectionModel) obj : null;
        if (mMCollectionModel != null) {
            Context Ea = this$0.m38810Ea();
            MMCollectionDetailActivity.Companion companion = MMCollectionDetailActivity.Companion;
            Context Ea2 = this$0.m38810Ea();
            Intrinsics.m3926b(Ea2, "requireContext()");
            Ea.startActivity(companion.m11936a(Ea2, String.valueOf(mMCollectionModel.getId()), mMCollectionModel.getName()));
        }
    }

    /* renamed from: a */
    public final void m11938a(List<MMCollectionModel> list) {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        CollectionDashboardAdapter collectionDashboardAdapter = this.f30987ga;
        if (collectionDashboardAdapter != null) {
            collectionDashboardAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
