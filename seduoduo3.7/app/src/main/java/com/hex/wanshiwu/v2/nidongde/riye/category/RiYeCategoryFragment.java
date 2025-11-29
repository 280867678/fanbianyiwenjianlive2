package com.hex.wanshiwu.v2.nidongde.riye.category;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.riye.api.RiYeApi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeZhuanTi;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeZhuanTiResponse;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p300y.p301a.C2409c;
import us.ljj.vip01.C5413R;

/* compiled from: RiYeCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.category.RiYeCategoryFragment */
/* loaded from: classes2.dex */
public final class RiYeCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31183fa = new Companion(null);

    /* renamed from: ga */
    public int f31184ga;
    @NotNull

    /* renamed from: ha */
    public String f31185ha = "";

    /* renamed from: ia */
    public RiYeCategoriesAdapter f31186ia;

    /* compiled from: RiYeCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.category.RiYeCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RiYeCategoryFragment m11479a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            RiYeCategoryFragment riYeCategoryFragment = new RiYeCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            riYeCategoryFragment.m38703m(bundle);
            return riYeCategoryFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(LT_VIDEOS_PATH_KEY)!!");
        this.f31185ha = string;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new LinearLayoutManager(m38810Ea());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        RiYeCategoriesAdapter riYeCategoriesAdapter = this.f31186ia;
        if (riYeCategoriesAdapter != null) {
            return riYeCategoriesAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(4), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31186ia = new RiYeCategoriesAdapter(this, R.layout.zyd_category_item);
        RiYeCategoriesAdapter riYeCategoriesAdapter = this.f31186ia;
        if (riYeCategoriesAdapter != null) {
            riYeCategoriesAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.y.a.b
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    RiYeCategoryFragment.m11483a(RiYeCategoryFragment.this);
                }
            });
            RiYeCategoriesAdapter riYeCategoriesAdapter2 = this.f31186ia;
            if (riYeCategoriesAdapter2 != null) {
                riYeCategoriesAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.y.a.a
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        RiYeCategoryFragment.m11481a(RiYeCategoryFragment.this, baseQuickAdapter, view, i);
                    }
                });
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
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
    public final void m11486Va() {
        if (RiYeApi.f31168a.m11492a() != null) {
            final int i = this.f31184ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            RiYeApi a = RiYeApi.f31168a.m11492a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11497a(i).m5665a(C2409c.f8523a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.y.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeCategoryFragment.m11482a(RiYeCategoryFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.y.a.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    RiYeCategoryFragment.m11480a(RiYeCategoryFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31184ga = 0;
        m11486Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.you_shou_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.you_shou_bg));
    }

    /* renamed from: a */
    public static final void m11483a(RiYeCategoryFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11486Va();
    }

    /* renamed from: a */
    public static final void m11481a(RiYeCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        RiYeZhuanTi riYeZhuanTi = obj instanceof RiYeZhuanTi ? (RiYeZhuanTi) obj : null;
        if (riYeZhuanTi != null) {
            RiYeCategoryDetailActivity.Companion companion = RiYeCategoryDetailActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m11487a(Ea, riYeZhuanTi.getTitle() + ',' + riYeZhuanTi.getId()));
        }
    }

    /* renamed from: a */
    public static final List m11484a(RiYeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((RiYeZhuanTiResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final void m11482a(RiYeCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        RiYeCategoriesAdapter riYeCategoriesAdapter = this$0.f31186ia;
        if (riYeCategoriesAdapter != null) {
            riYeCategoriesAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11485a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11480a(RiYeCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        RiYeCategoriesAdapter riYeCategoriesAdapter = this$0.f31186ia;
        if (riYeCategoriesAdapter != null) {
            riYeCategoriesAdapter.m31943r().m31810h();
            RiYeCategoriesAdapter riYeCategoriesAdapter2 = this$0.f31186ia;
            if (riYeCategoriesAdapter2 != null) {
                BaseLoadMoreModule.m31824a(riYeCategoriesAdapter2.m31943r(), false, 1, null);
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
    public final void m11485a(int i, List<RiYeZhuanTi> list) {
        if (list.isEmpty()) {
            RiYeCategoriesAdapter riYeCategoriesAdapter = this.f31186ia;
            if (riYeCategoriesAdapter != null) {
                BaseLoadMoreModule.m31824a(riYeCategoriesAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            RiYeCategoriesAdapter riYeCategoriesAdapter2 = this.f31186ia;
            if (riYeCategoriesAdapter2 != null) {
                riYeCategoriesAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            RiYeCategoriesAdapter riYeCategoriesAdapter3 = this.f31186ia;
            if (riYeCategoriesAdapter3 != null) {
                riYeCategoriesAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31184ga = i;
    }
}
