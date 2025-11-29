package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.zhuanti;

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
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeApi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTi;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity;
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
import p013c.p059c.p060a.p072g.p077c.p089C.p092c.p098f.C1188a;
import us.ljj.vip01.C5413R;

/* compiled from: TianMeiZhuanTiFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.zhuanti.TianMeiZhuanTiFragment */
/* loaded from: classes2.dex */
public final class TianMeiZhuanTiFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31434fa = new Companion(null);

    /* renamed from: ga */
    public int f31435ga;
    @NotNull

    /* renamed from: ha */
    public String f31436ha = "";

    /* renamed from: ia */
    public TianMeiZhuanTiAdapter f31437ia;

    /* compiled from: TianMeiZhuanTiFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.zhuanti.TianMeiZhuanTiFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TianMeiZhuanTiFragment m10898a() {
            TianMeiZhuanTiFragment tianMeiZhuanTiFragment = new TianMeiZhuanTiFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", "");
            tianMeiZhuanTiFragment.m38703m(bundle);
            return tianMeiZhuanTiFragment;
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
        this.f31436ha = string;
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
        TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter = this.f31437ia;
        if (tianMeiZhuanTiAdapter != null) {
            return tianMeiZhuanTiAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration(0, (int) SizeUtil.m14510a(4), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31437ia = new TianMeiZhuanTiAdapter(this, R.layout.zyd_category_item);
        TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter = this.f31437ia;
        if (tianMeiZhuanTiAdapter != null) {
            tianMeiZhuanTiAdapter.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.C.c.f.b
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                /* renamed from: a */
                public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    TianMeiZhuanTiFragment.m10900a(TianMeiZhuanTiFragment.this, baseQuickAdapter, view, i);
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
    public final void m10904Va() {
        if (TianMeiFakeApi.f31363a.m11035a() != null) {
            final int i = this.f31435ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            TianMeiFakeApi a = TianMeiFakeApi.f31363a.m11035a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(TianMeiFakeApi.DefaultImpls.m11025c(a, 0, null, 3, null).m5665a(C1188a.f7174a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.C.c.f.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiZhuanTiFragment.m10901a(TianMeiZhuanTiFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.C.c.f.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TianMeiZhuanTiFragment.m10899a(TianMeiZhuanTiFragment.this, (Throwable) obj);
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
        this.f31435ga = 0;
        m10904Va();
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
    public static final void m10900a(TianMeiZhuanTiFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TianMeiFakeZhuanTi tianMeiFakeZhuanTi = obj instanceof TianMeiFakeZhuanTi ? (TianMeiFakeZhuanTi) obj : null;
        if (tianMeiFakeZhuanTi != null) {
            TianMeiFakeVideoListActivity.Companion companion = TianMeiFakeVideoListActivity.Companion;
            Context Ea = this$0.m38810Ea();
            Intrinsics.m3926b(Ea, "requireContext()");
            this$0.m38757b(companion.m10915a(Ea, "DATA_FROM_ZHUAN_TI_AND_FEN_LEI", tianMeiFakeZhuanTi.getId()));
        }
    }

    /* renamed from: a */
    public static final List m10902a(TianMeiFakeResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TianMeiFakeZhuanTiResponse) it.getData()).getCates();
    }

    /* renamed from: a */
    public static final void m10901a(TianMeiZhuanTiFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter = this$0.f31437ia;
        if (tianMeiZhuanTiAdapter != null) {
            tianMeiZhuanTiAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10903a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10899a(TianMeiZhuanTiFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter = this$0.f31437ia;
        if (tianMeiZhuanTiAdapter != null) {
            tianMeiZhuanTiAdapter.m31943r().m31810h();
            TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter2 = this$0.f31437ia;
            if (tianMeiZhuanTiAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tianMeiZhuanTiAdapter2.m31943r(), false, 1, null);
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
    public final void m10903a(int i, List<TianMeiFakeZhuanTi> list) {
        if (list.isEmpty()) {
            TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter = this.f31437ia;
            if (tianMeiZhuanTiAdapter != null) {
                BaseLoadMoreModule.m31824a(tianMeiZhuanTiAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter2 = this.f31437ia;
            if (tianMeiZhuanTiAdapter2 != null) {
                tianMeiZhuanTiAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            TianMeiZhuanTiAdapter tianMeiZhuanTiAdapter3 = this.f31437ia;
            if (tianMeiZhuanTiAdapter3 != null) {
                tianMeiZhuanTiAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31435ga = i;
    }
}
