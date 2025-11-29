package com.hex.wanshiwu.v2.nidongde.lsj.category;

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
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoriesResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategoriesResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCategory;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideoMainTabActivity;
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
import p013c.p059c.p060a.p072g.p077c.p253p.p255b.C2101e;
import us.ljj.vip01.C5413R;

/* compiled from: LSJCategoriesFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.category.LSJCategoriesFragment */
/* loaded from: classes2.dex */
public final class LSJCategoriesFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30455fa = new Companion(null);

    /* renamed from: ga */
    public LSJCategoriesAdapter f30456ga;

    /* compiled from: LSJCategoriesFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.category.LSJCategoriesFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LSJCategoriesFragment m12575a() {
            return new LSJCategoriesFragment();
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
        return new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LSJCategoriesAdapter lSJCategoriesAdapter = this.f30456ga;
        if (lSJCategoriesAdapter != null) {
            return lSJCategoriesAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30456ga = new LSJCategoriesAdapter(this, R.layout.lsj_category_item);
        LSJCategoriesAdapter lSJCategoriesAdapter = this.f30456ga;
        if (lSJCategoriesAdapter != null) {
            lSJCategoriesAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.p.b.a
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    LSJCategoriesFragment.m12580a(LSJCategoriesFragment.this, baseQuickAdapter, view, i);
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
    public final void m12582Va() {
        if (LSJApi.f30444a.m12592a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            LSJApi a = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m12605a(0).m5665a(C2101e.f8181a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJCategoriesFragment.m12577a(LSJCategoriesFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.p.b.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJCategoriesFragment.m12578a(LSJCategoriesFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.lsg_bg);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m12582Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.lsg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.p.b.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                LSJCategoriesFragment.m12579a(LSJCategoriesFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: a */
    public static final void m12579a(LSJCategoriesFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m12580a(LSJCategoriesFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LSJCategory lSJCategory = obj instanceof LSJCategory ? (LSJCategory) obj : null;
        if (lSJCategory != null) {
            LSJVideoMainTabActivity.Companion companion = LSJVideoMainTabActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m12447a(Ea, lSJCategory.getChoiceId(), lSJCategory.getChoiceTitle()));
        }
    }

    /* renamed from: a */
    public static final List m12581a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJCategoriesResponse) it.deserialization(new LSJCategoriesResponseType())).getList();
    }

    /* renamed from: a */
    public static final void m12577a(LSJCategoriesFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJCategoriesAdapter lSJCategoriesAdapter = this$0.f30456ga;
        if (lSJCategoriesAdapter != null) {
            lSJCategoriesAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12576a(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12578a(LSJCategoriesFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJCategoriesAdapter lSJCategoriesAdapter = this$0.f30456ga;
        if (lSJCategoriesAdapter != null) {
            lSJCategoriesAdapter.m31943r().m31810h();
            LSJCategoriesAdapter lSJCategoriesAdapter2 = this$0.f30456ga;
            if (lSJCategoriesAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lSJCategoriesAdapter2.m31943r(), false, 1, null);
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
    public final void m12576a(List<LSJCategory> list) {
        LSJCategoriesAdapter lSJCategoriesAdapter = this.f30456ga;
        if (lSJCategoriesAdapter != null) {
            lSJCategoriesAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
