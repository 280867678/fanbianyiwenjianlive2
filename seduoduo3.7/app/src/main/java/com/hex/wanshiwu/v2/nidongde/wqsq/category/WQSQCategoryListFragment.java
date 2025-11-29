package com.hex.wanshiwu.v2.nidongde.wqsq.category;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideoActivity;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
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
import p013c.p059c.p060a.p072g.p077c.p114I.p115a.C1255b;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.category.WQSQCategoryListFragment */
/* loaded from: classes2.dex */
public final class WQSQCategoryListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31657fa = new Companion(null);

    /* renamed from: ga */
    public WQSQNavInfo f31658ga;

    /* renamed from: ha */
    public WQSQCategoriesAdapter f31659ha;

    /* compiled from: WQSQCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.category.WQSQCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQCategoryListFragment m10533a(@NotNull WQSQNavInfo navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            WQSQCategoryListFragment wQSQCategoryListFragment = new WQSQCategoryListFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("LT_VIDEOS_PATH_KEY", navInfo);
            wQSQCategoryListFragment.m38703m(bundle);
            return wQSQCategoryListFragment;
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
        Parcelable parcelable = m38812Da().getParcelable("LT_VIDEOS_PATH_KEY");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(LT_VIDEOS_PATH_KEY)!!");
        this.f31658ga = (WQSQNavInfo) parcelable;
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
        WQSQCategoriesAdapter wQSQCategoriesAdapter = this.f31659ha;
        if (wQSQCategoriesAdapter != null) {
            return wQSQCategoriesAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31659ha = new WQSQCategoriesAdapter(this, R.layout.zyd_category_item);
        WQSQCategoriesAdapter wQSQCategoriesAdapter = this.f31659ha;
        if (wQSQCategoriesAdapter != null) {
            wQSQCategoriesAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.I.a.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    WQSQCategoryListFragment.m10537a(WQSQCategoryListFragment.this, baseQuickAdapter, view, i);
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
    public final void m10539Va() {
        if (WQSQApi.f31645a.m10544a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            WQSQApi a = WQSQApi.f31645a.m10544a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10547b("uWt7uBRjEvLCqELKv9TAVExnrTJMGWhsI7MnMVTT4oUFscob0nJ+YGKR6IdkLP8YxVIeWfPqD2M=").m5665a(C1255b.f7247a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.I.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQCategoryListFragment.m10535a(WQSQCategoryListFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.I.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQCategoryListFragment.m10536a(WQSQCategoryListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.zyd_text_selected_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.zyd_text_selected_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m10539Va();
    }

    /* renamed from: a */
    public static final void m10537a(WQSQCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        WQSQCategory wQSQCategory = obj instanceof WQSQCategory ? (WQSQCategory) obj : null;
        if (wQSQCategory != null) {
            WQSQVideoActivity.Companion companion = WQSQVideoActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m10450a(Ea, "DATA_FROM_ZHUAN_TI", wQSQCategory.getId()));
        }
    }

    /* renamed from: a */
    public static final List m10538a(WQSQResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m10535a(WQSQCategoryListFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        WQSQCategoriesAdapter wQSQCategoriesAdapter = this$0.f31659ha;
        if (wQSQCategoriesAdapter != null) {
            wQSQCategoriesAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10534a(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10536a(WQSQCategoryListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        WQSQCategoriesAdapter wQSQCategoriesAdapter = this$0.f31659ha;
        if (wQSQCategoriesAdapter != null) {
            wQSQCategoriesAdapter.m31943r().m31810h();
            WQSQCategoriesAdapter wQSQCategoriesAdapter2 = this$0.f31659ha;
            if (wQSQCategoriesAdapter2 != null) {
                BaseLoadMoreModule.m31824a(wQSQCategoriesAdapter2.m31943r(), false, 1, null);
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
    public final void m10534a(List<WQSQCategory> list) {
        WQSQCategoriesAdapter wQSQCategoriesAdapter = this.f31659ha;
        if (wQSQCategoriesAdapter != null) {
            wQSQCategoriesAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
