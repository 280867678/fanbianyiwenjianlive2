package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.api.LTApi;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoriesResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCategoryModel;
import com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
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
import p013c.p059c.p060a.p072g.p077c.p260q.p262b.C2155k;
import us.ljj.vip01.C5413R;

/* compiled from: LTCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryListFragment */
/* loaded from: classes2.dex */
public final class LTCategoryListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30664fa = new Companion(null);

    /* renamed from: ga */
    public int f30665ga;

    /* renamed from: ha */
    public boolean f30666ha = true;

    /* renamed from: ia */
    public LTCategoryListAdapter f30667ia;

    /* compiled from: LTCategoryListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTCategoryListFragment m12345a(int i) {
            LTCategoryListFragment lTCategoryListFragment = new LTCategoryListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i);
            lTCategoryListFragment.m38703m(bundle);
            return lTCategoryListFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            this.f30665ga = j.getInt("key_activity_param_platform");
            this.f30666ha = LTPlatformUtil.m12243a(this.f30665ga);
        }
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
        this.f30667ia = new LTCategoryListAdapter(this, this.f30666ha, R.layout.lt_category_item);
        LTCategoryListAdapter lTCategoryListAdapter = this.f30667ia;
        if (lTCategoryListAdapter != null) {
            lTCategoryListAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.q.b.g
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    LTCategoryListFragment.m12348a(LTCategoryListFragment.this, baseQuickAdapter, view, i);
                }
            });
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    /* renamed from: Va */
    public final void m12350Va() {
        if (LTApi.f30612a.m12406a() != null) {
            String a = LutubeHandler.f29618a.m13788a();
            CompositeDisposable compositeDisposable = this.f29027ca;
            LTApi a2 = LTApi.f30612a.m12406a();
            Intrinsics.m3934a(a2);
            compositeDisposable.mo5602b(a2.m12415b(LutubeHandler.f29618a.m13767j(), a).m5687b(C2155k.f8243a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.q.b.n
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LTCategoryListFragment.m12347a(LTCategoryListFragment.this, (List) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(!this.f30666ha ? R.color.nana_common_bg : R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m12350Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public LTCategoryListAdapter mo9175Oa() {
        LTCategoryListAdapter lTCategoryListAdapter = this.f30667ia;
        if (lTCategoryListAdapter != null) {
            return lTCategoryListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final List m12349a(LTResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LTCategoriesResponse) it.getResponse()).getCategories();
    }

    /* renamed from: a */
    public static final void m12347a(LTCategoryListFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12346a(it);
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
    public static final void m12348a(LTCategoryListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LTCategoryModel lTCategoryModel = obj instanceof LTCategoryModel ? (LTCategoryModel) obj : null;
        if (lTCategoryModel != null) {
            Context Ea = this$0.m38810Ea();
            LTCategoryDetailMainActivity.Companion companion = LTCategoryDetailMainActivity.Companion;
            Context Ea2 = this$0.m38810Ea();
            Intrinsics.m3926b(Ea2, "requireContext()");
            Ea.startActivity(companion.m12374a(Ea2, lTCategoryModel.getCategory_name(), String.valueOf(lTCategoryModel.getCategory_id()), this$0.f30665ga));
        }
    }

    /* renamed from: a */
    public final void m12346a(List<LTCategoryModel> list) {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LTCategoryListAdapter lTCategoryListAdapter = this.f30667ia;
        if (lTCategoryListAdapter != null) {
            lTCategoryListAdapter.m31976b(list);
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }
}
