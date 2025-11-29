package com.hex.wanshiwu.v2.nidongde.madou.video;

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
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.madou.api.MDApi;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDFetchVideosRequest;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategory;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.madou.collection.MDCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.madou.util.MDHandler;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.util.ExtentionFunc;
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
import p013c.p059c.p060a.p072g.p077c.p266r.p271e.C2221b;
import us.ljj.vip01.C5413R;

/* compiled from: MDVideoWithCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoWithCategoryFragment */
/* loaded from: classes2.dex */
public final class MDVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30905fa = new Companion(null);

    /* renamed from: ga */
    public MDNavInfo f30906ga;

    /* renamed from: ha */
    public int f30907ha;
    @NotNull

    /* renamed from: ia */
    public final MDVideoWithCategoryListAdapter f30908ia = new MDVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.hg_index_video_item);
    @NotNull

    /* renamed from: ja */
    public final Map<Integer, String> f30909ja = new LinkedHashMap();

    /* compiled from: MDVideoWithCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoWithCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MDVideoWithCategoryFragment m12060a(@NotNull MDNavInfo navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            MDVideoWithCategoryFragment mDVideoWithCategoryFragment = new MDVideoWithCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            mDVideoWithCategoryFragment.m38703m(bundle);
            return mDVideoWithCategoryFragment;
        }
    }

    /* renamed from: b */
    public static final void m12061b(MDVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) commonIndexSectionModel.m11901c();
            MDCollectionActivity.Companion companion = MDCollectionActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m12209a(Ca, mDVideoWithCategory.getNav_cid(), mDVideoWithCategory.getNav_title()));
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
            this.f30906ga = (MDNavInfo) parcelable;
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
        return this.f30908ia;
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
        this.f30908ia.m31943r().m31815c(true);
        this.f30908ia.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.r.e.m
            @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
            /* renamed from: a */
            public final void mo10726a() {
                MDVideoWithCategoryFragment.m12067a(MDVideoWithCategoryFragment.this);
            }
        });
        this.f30908ia.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.r.e.j
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MDVideoWithCategoryFragment.m12065a(MDVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f30908ia.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.r.e.f
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MDVideoWithCategoryFragment.m12061b(MDVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m12072Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f30908ia.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final void m12071Wa() {
        if (MDApi.f30786a.m12212a() != null) {
            final int i = this.f30907ha + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            MDApi a = MDApi.f30786a.m12212a();
            Intrinsics.m3934a(a);
            String e = MDHandler.f30900a.m12087e();
            MDNavInfo mDNavInfo = this.f30906ga;
            if (mDNavInfo != null) {
                int nav_id = mDNavInfo.getNav_id();
                MDNavInfo mDNavInfo2 = this.f30906ga;
                if (mDNavInfo2 != null) {
                    int nav_state = mDNavInfo2.getNav_state();
                    MDNavInfo mDNavInfo3 = this.f30906ga;
                    if (mDNavInfo3 != null) {
                        int nav_random = mDNavInfo3.getNav_random();
                        Integer USER_ID = AppConst.MDConfig.f28847h;
                        Intrinsics.m3926b(USER_ID, "USER_ID");
                        int intValue = USER_ID.intValue();
                        MDNavInfo mDNavInfo4 = this.f30906ga;
                        if (mDNavInfo4 != null) {
                            compositeDisposable.mo5602b(a.m12215c(e, ExtentionFunc.m14710a(new MDFetchVideosRequest(nav_id, nav_state, nav_random, intValue, mDNavInfo4.getNav_cid(), i, 0, 64, null))).m5665a(C2221b.f8317a).m5665a(new Function() { // from class: c.c.a.g.c.r.e.g
                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj) {
                                    return MDVideoWithCategoryFragment.m12062a(MDVideoWithCategoryFragment.this, (List) obj);
                                }
                            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.r.e.h
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    MDVideoWithCategoryFragment.m12066a(MDVideoWithCategoryFragment.this, i, (List) obj);
                                }
                            }, new Consumer() { // from class: c.c.a.g.c.r.e.l
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    MDVideoWithCategoryFragment.m12063a(MDVideoWithCategoryFragment.this, (Throwable) obj);
                                }
                            }));
                        } else {
                            Intrinsics.m3918f("navInfo");
                            throw null;
                        }
                    } else {
                        Intrinsics.m3918f("navInfo");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("navInfo");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("navInfo");
                throw null;
            }
        }
    }

    /* renamed from: Xa */
    public final void m12070Xa() {
        m12071Wa();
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
        this.f30907ha = 0;
        m12071Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.r.e.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                MDVideoWithCategoryFragment.m12064a(MDVideoWithCategoryFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m12064a(MDVideoWithCategoryFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m12071Wa();
    }

    /* renamed from: a */
    public static final void m12067a(MDVideoWithCategoryFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12070Xa();
    }

    /* renamed from: a */
    public static final void m12065a(MDVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MDVideo mDVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof MDVideo) {
                mDVideo = (MDVideo) c;
            }
            if (mDVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mDVideo.getVoid_id()), mDVideo.getVod_name(), mDVideo.getImageUrl(), mDVideo.getVideoUrl(), Platform.MD.f31562va, mDVideo.getKeyword()), false, new Report.VideoTrackingModel(Platform.MD.f31561ua, mDVideo.getVod_name(), mDVideo.getImageUrl(), String.valueOf(mDVideo.getVoid_id()), mDVideo.getVideoUrl(), ""));
            }
        }
    }

    /* renamed from: a */
    public static final List m12068a(MDResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((MDVideoWithCategoryResponse) it.getData()).getStart();
    }

    /* renamed from: a */
    public static final List m12062a(MDVideoWithCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f30909ja.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, mDVideoWithCategory));
            for (MDVideo mDVideo : mDVideoWithCategory.getFvod()) {
                arrayList.add(new CommonIndexSectionModel(false, mDVideo));
                this$0.f30909ja.put(Integer.valueOf(mDVideo.getVoid_id()), mDVideoWithCategory.getNav_title());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m12066a(MDVideoWithCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12069a(i, it);
        this$0.m12072Va();
    }

    /* renamed from: a */
    public static final void m12063a(MDVideoWithCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30908ia.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f30908ia.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m12069a(int i, List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f30908ia.m31943r(), false, 1, null);
            return;
        }
        if (i == 1) {
            this.f30908ia.m31976b(list);
        } else {
            this.f30908ia.m31986a((Collection) list);
        }
        this.f30907ha = i;
    }
}
