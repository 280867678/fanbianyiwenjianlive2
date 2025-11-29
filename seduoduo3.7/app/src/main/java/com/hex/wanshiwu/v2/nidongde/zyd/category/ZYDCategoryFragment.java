package com.hex.wanshiwu.v2.nidongde.zyd.category;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDApi;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCategory;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCatesResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p176U.p177a.C1619a;
import us.ljj.vip01.C5413R;

/* compiled from: ZYDCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.category.ZYDCategoryFragment */
/* loaded from: classes2.dex */
public final class ZYDCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32189fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public String f32190ga = "";

    /* renamed from: ha */
    public ZYDCategoriesAdapter f32191ha;

    /* compiled from: ZYDCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.category.ZYDCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ZYDCategoryFragment m9256a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            ZYDCategoryFragment zYDCategoryFragment = new ZYDCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            zYDCategoryFragment.m38703m(bundle);
            return zYDCategoryFragment;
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
        this.f32190ga = string;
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
        ZYDCategoriesAdapter zYDCategoriesAdapter = this.f32191ha;
        if (zYDCategoriesAdapter != null) {
            return zYDCategoriesAdapter;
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
        this.f32191ha = new ZYDCategoriesAdapter(this, R.layout.zyd_category_item);
        ZYDCategoriesAdapter zYDCategoriesAdapter = this.f32191ha;
        if (zYDCategoriesAdapter != null) {
            zYDCategoriesAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.U.a.c
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    ZYDCategoryFragment.m9260a(ZYDCategoryFragment.this, baseQuickAdapter, view, i);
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
    public final Single<List<ZYDCategory>> m9263Va() {
        int i;
        String str = this.f32190ga;
        int hashCode = str.hashCode();
        if (hashCode == -227846729) {
            if (str.equals("%E6%AC%A7%E7%BE%8E")) {
                i = 3;
            }
            i = 13;
        } else if (hashCode != 907276504) {
            if (hashCode == 1901269885 && str.equals("%E5%9B%BD%E4%BA%A7")) {
                i = 1;
            }
            i = 13;
        } else {
            if (str.equals("%E6%97%A5%E9%9F%A9")) {
                i = 2;
            }
            i = 13;
        }
        ZYDApi a = ZYDApi.f32171a.m9268a();
        Intrinsics.m3934a(a);
        Single a2 = a.m9276a(new ZYDCategoryRequest(String.valueOf(i))).m5665a(C1619a.f7649a);
        Intrinsics.m3926b(a2, "ZYDApi.api!!.fetchCategory(ZYDCategoryRequest(categoryId.toString())).map {\n            it.data.cateList\n        }");
        return a2;
    }

    /* renamed from: Wa */
    public final void m9262Wa() {
        if (ZYDApi.f32171a.m9268a() != null) {
            this.f29027ca.mo5602b(m9263Va().m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.U.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDCategoryFragment.m9258a(ZYDCategoryFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.U.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ZYDCategoryFragment.m9259a(ZYDCategoryFragment.this, (Throwable) obj);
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
        m9262Wa();
    }

    /* renamed from: a */
    public static final void m9260a(ZYDCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        ZYDCategory zYDCategory = obj instanceof ZYDCategory ? (ZYDCategory) obj : null;
        if (zYDCategory != null) {
            ZYDCategoryDetailActivity.Companion companion = ZYDCategoryDetailActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m9264a(Ea, zYDCategory.getTitle(), String.valueOf(zYDCategory.getId())));
        }
    }

    /* renamed from: a */
    public static final List m9261a(ZYDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((ZYDCatesResponse) it.getData()).getCateList();
    }

    /* renamed from: a */
    public static final void m9258a(ZYDCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZYDCategoriesAdapter zYDCategoriesAdapter = this$0.f32191ha;
        if (zYDCategoriesAdapter != null) {
            zYDCategoriesAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9257a(it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9259a(ZYDCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        ZYDCategoriesAdapter zYDCategoriesAdapter = this$0.f32191ha;
        if (zYDCategoriesAdapter != null) {
            zYDCategoriesAdapter.m31943r().m31810h();
            ZYDCategoriesAdapter zYDCategoriesAdapter2 = this$0.f32191ha;
            if (zYDCategoriesAdapter2 != null) {
                BaseLoadMoreModule.m31824a(zYDCategoriesAdapter2.m31943r(), false, 1, null);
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
    public final void m9257a(List<ZYDCategory> list) {
        ZYDCategoriesAdapter zYDCategoriesAdapter = this.f32191ha;
        if (zYDCategoriesAdapter != null) {
            zYDCategoriesAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
