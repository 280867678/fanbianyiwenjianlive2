package com.hex.wanshiwu.v2.nidongde.wqsq.recommend;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQApi;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideoActivity;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p114I.p118d.C1264a;
import us.ljj.vip01.C5413R;

/* compiled from: WQSQRecommendVideoFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.recommend.WQSQRecommendVideoFragment */
/* loaded from: classes2.dex */
public final class WQSQRecommendVideoFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31668fa = new Companion(null);

    /* renamed from: ga */
    public WQSQNavInfo f31669ga;

    /* renamed from: ha */
    public int f31670ha;
    @NotNull

    /* renamed from: ia */
    public final WQSQRecommendVideoAdapter f31671ia = new WQSQRecommendVideoAdapter(this, R.layout.hg_index_item_header, R.layout.wqsq_index_video_item);
    @NotNull

    /* renamed from: ja */
    public final Map<Integer, String> f31672ja = new LinkedHashMap();

    /* compiled from: WQSQRecommendVideoFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.recommend.WQSQRecommendVideoFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WQSQRecommendVideoFragment m10499a(@NotNull WQSQNavInfo navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            WQSQRecommendVideoFragment wQSQRecommendVideoFragment = new WQSQRecommendVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            wQSQRecommendVideoFragment.m38703m(bundle);
            return wQSQRecommendVideoFragment;
        }
    }

    /* renamed from: b */
    public static final void m10500b(WQSQRecommendVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            WQSQRecommendSection wQSQRecommendSection = (WQSQRecommendSection) commonIndexSectionModel.m11901c();
            WQSQVideoActivity.Companion companion = WQSQVideoActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m10450a(Ca, wQSQRecommendSection.getCategory_id() == 0 ? "DATA_FROM_ZUI_XIN" : "DATA_FROM_RECOMMEND_CATEGORY", wQSQRecommendSection.getCategory_id()));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Parcelable parcelable = j.getParcelable("key_activity_param_1");
            Intrinsics.m3934a(parcelable);
            Intrinsics.m3926b(parcelable, "getParcelable(KEY_ACTIVITY_PARAM_1)!!");
            this.f31669ga = (WQSQNavInfo) parcelable;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 3 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        return this.f31671ia;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSectionAverageGapItemDecoration(4.0f, 4.0f, 4.0f, 8.0f);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31671ia.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.I.d.f
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WQSQRecommendVideoFragment.m10504a(WQSQRecommendVideoFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31671ia.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.I.d.g
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WQSQRecommendVideoFragment.m10500b(WQSQRecommendVideoFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m10509Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31671ia.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final void m10508Wa() {
        if (WQSQApi.f31645a.m10544a() != null) {
            final int i = this.f31670ha + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            WQSQApi a = WQSQApi.f31645a.m10544a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10545c("tzI6rSKNakE=").m5665a(C1264a.f7257a).m5665a(new Function() { // from class: c.c.a.g.c.I.d.b
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return WQSQRecommendVideoFragment.m10501a(WQSQRecommendVideoFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.I.d.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQRecommendVideoFragment.m10505a(WQSQRecommendVideoFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.I.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WQSQRecommendVideoFragment.m10502a(WQSQRecommendVideoFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31670ha = 0;
        m10508Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.I.d.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                WQSQRecommendVideoFragment.m10503a(WQSQRecommendVideoFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m10503a(WQSQRecommendVideoFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10508Wa();
    }

    /* renamed from: a */
    public static final void m10504a(WQSQRecommendVideoFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            WQSQVideo wQSQVideo = c instanceof WQSQVideo ? (WQSQVideo) c : null;
            if (wQSQVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(wQSQVideo.getId()), wQSQVideo.getName(), wQSQVideo.getLogo(), wQSQVideo.getVideo_url(), Platform.WQSQ.f31562va, String.valueOf(wQSQVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final List m10506a(WQSQResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((WQSQRecommendResponse) it.getData()).getRecommend_list();
    }

    /* renamed from: a */
    public static final List m10501a(WQSQRecommendVideoFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31672ja.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            WQSQRecommendSection wQSQRecommendSection = (WQSQRecommendSection) it2.next();
            if (wQSQRecommendSection.getList() != null) {
                arrayList.add(new CommonIndexSectionModel(true, wQSQRecommendSection));
                for (WQSQVideo wQSQVideo : wQSQRecommendSection.getList()) {
                    arrayList.add(new CommonIndexSectionModel(false, wQSQVideo));
                    this$0.f31672ja.put(Integer.valueOf(wQSQVideo.getId()), wQSQRecommendSection.getName());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10505a(WQSQRecommendVideoFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10507a(i, it);
        this$0.m10509Va();
    }

    /* renamed from: a */
    public static final void m10502a(WQSQRecommendVideoFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31671ia.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f31671ia.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m10507a(int i, List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f31671ia.m31943r(), false, 1, null);
            return;
        }
        if (i == 1) {
            this.f31671ia.m31976b(list);
        } else {
            this.f31671ia.m31986a((Collection) list);
        }
        this.f31670ha = i;
    }
}
