package com.hex.wanshiwu.v2.nidongde.youshou.category;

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
import com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouApi;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouReMenData;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTag;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJianTagsBlock;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p164R.p165a.C1552c;
import p013c.p059c.p060a.p072g.p077c.p164R.p165a.C1553d;
import us.ljj.vip01.C5413R;

/* compiled from: YouShouCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.category.YouShouCategoryFragment */
/* loaded from: classes2.dex */
public final class YouShouCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f32085fa = new Companion(null);

    /* renamed from: ga */
    public int f32086ga;
    @NotNull

    /* renamed from: ha */
    public String f32087ha = "";

    /* renamed from: ia */
    public YouShouCategoriesAdapter f32088ia;

    /* compiled from: YouShouCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.category.YouShouCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final YouShouCategoryFragment m9512a(@NotNull String path) {
            Intrinsics.m3923c(path, "path");
            YouShouCategoryFragment youShouCategoryFragment = new YouShouCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", path);
            youShouCategoryFragment.m38703m(bundle);
            return youShouCategoryFragment;
        }
    }

    /* renamed from: b */
    public static final List m9514b(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((YouShouReMenData) it.getData()).getContent();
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
        this.f32087ha = string;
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
        YouShouCategoriesAdapter youShouCategoriesAdapter = this.f32088ia;
        if (youShouCategoriesAdapter != null) {
            return youShouCategoriesAdapter;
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
        this.f32088ia = new YouShouCategoriesAdapter(this, R.layout.zyd_category_item);
        if (!Intrinsics.m3933a((Object) this.f32087ha, (Object) "%E7%B2%BE%E9%80%89")) {
            YouShouCategoriesAdapter youShouCategoriesAdapter = this.f32088ia;
            if (youShouCategoriesAdapter != null) {
                youShouCategoriesAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.R.a.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        YouShouCategoryFragment.m9518a(YouShouCategoryFragment.this);
                    }
                });
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        YouShouCategoriesAdapter youShouCategoriesAdapter2 = this.f32088ia;
        if (youShouCategoriesAdapter2 != null) {
            youShouCategoriesAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.R.a.f
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    YouShouCategoryFragment.m9516a(YouShouCategoryFragment.this, baseQuickAdapter, view, i);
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
    public final void m9521Va() {
        if (YouShouApi.f32072a.m9531a() != null) {
            final int i = this.f32086ga + 1;
            this.f29027ca.mo5602b(m9513d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.R.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouCategoryFragment.m9517a(YouShouCategoryFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.R.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    YouShouCategoryFragment.m9515a(YouShouCategoryFragment.this, (Throwable) obj);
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

    /* renamed from: d */
    public final Single<List<YouShouTag>> m9513d(int i) {
        if (Intrinsics.m3933a((Object) this.f32087ha, (Object) "%E7%B2%BE%E9%80%89")) {
            YouShouApi a = YouShouApi.f32072a.m9531a();
            Intrinsics.m3934a(a);
            Single<List<YouShouTag>> a2 = YouShouApi.DefaultImpls.m9525a(a, null, 1, null).m5665a(C1553d.f7577a);
            Intrinsics.m3926b(a2, "{\n                YouShouApi.api!!.fetchTuiJian().map {\n                    val data = arrayListOf<YouShouTag>()\n                    it.data.tags.forEach {\n                        it.tagsValue.forEach {\n                            data.add(it)\n                        }\n                    }\n                    data\n                }\n            }");
            return a2;
        }
        YouShouApi a3 = YouShouApi.f32072a.m9531a();
        Intrinsics.m3934a(a3);
        Single<List<YouShouTag>> a4 = YouShouApi.DefaultImpls.m9527a(a3, null, i, 0, 5, null).m5665a(C1552c.f7576a);
        Intrinsics.m3926b(a4, "{\n                YouShouApi.api!!.fetchReMen(\n                    page = page\n                ).map {\n                    it.data.content\n                }\n\n            }");
        return a4;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f32086ga = 0;
        m9521Va();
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
    public static final void m9518a(YouShouCategoryFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m9521Va();
    }

    /* renamed from: a */
    public static final void m9516a(YouShouCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        YouShouTag youShouTag = obj instanceof YouShouTag ? (YouShouTag) obj : null;
        if (youShouTag != null) {
            YouShouCategoryDetailActivity.Companion companion = YouShouCategoryDetailActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m9522a(Ea, youShouTag.getName()));
        }
    }

    /* renamed from: a */
    public static final List m9519a(YouShouResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (YouShouTuiJianTagsBlock youShouTuiJianTagsBlock : ((YouShouTuiJian) it.getData()).getTags()) {
            for (YouShouTag youShouTag : youShouTuiJianTagsBlock.getTagsValue()) {
                arrayList.add(youShouTag);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m9517a(YouShouCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YouShouCategoriesAdapter youShouCategoriesAdapter = this$0.f32088ia;
        if (youShouCategoriesAdapter != null) {
            youShouCategoriesAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m9520a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m9515a(YouShouCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        YouShouCategoriesAdapter youShouCategoriesAdapter = this$0.f32088ia;
        if (youShouCategoriesAdapter != null) {
            youShouCategoriesAdapter.m31943r().m31810h();
            YouShouCategoriesAdapter youShouCategoriesAdapter2 = this$0.f32088ia;
            if (youShouCategoriesAdapter2 != null) {
                BaseLoadMoreModule.m31824a(youShouCategoriesAdapter2.m31943r(), false, 1, null);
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
    public final void m9520a(int i, List<YouShouTag> list) {
        if (list.isEmpty()) {
            YouShouCategoriesAdapter youShouCategoriesAdapter = this.f32088ia;
            if (youShouCategoriesAdapter != null) {
                BaseLoadMoreModule.m31824a(youShouCategoriesAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            YouShouCategoriesAdapter youShouCategoriesAdapter2 = this.f32088ia;
            if (youShouCategoriesAdapter2 != null) {
                youShouCategoriesAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            YouShouCategoriesAdapter youShouCategoriesAdapter3 = this.f32088ia;
            if (youShouCategoriesAdapter3 != null) {
                youShouCategoriesAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f32086ga = i;
    }
}
