package com.hex.wanshiwu.v2.nidongde.smt.category;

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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTCategory;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse;
import com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler;
import com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideosActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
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
import p013c.p059c.p060a.p072g.p077c.p082B.p083a.C1109c;
import p013c.p059c.p060a.p072g.p077c.p082B.p083a.C1111e;
import us.ljj.vip01.C5413R;

/* compiled from: SMTVideoWithCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.category.SMTVideoWithCategoryFragment */
/* loaded from: classes2.dex */
public final class SMTVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31321fa = new Companion(null);

    /* renamed from: ga */
    public KSTab f31322ga;

    /* renamed from: ha */
    public int f31323ha;
    @NotNull

    /* renamed from: ia */
    public final SMTVideoWithCategoryListAdapter f31324ia = new SMTVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.smt_index_video_item);
    @NotNull

    /* renamed from: ja */
    public final Map<Integer, String> f31325ja = new LinkedHashMap();

    /* compiled from: SMTVideoWithCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.category.SMTVideoWithCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SMTVideoWithCategoryFragment m11158a(@NotNull KSTab navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            SMTVideoWithCategoryFragment sMTVideoWithCategoryFragment = new SMTVideoWithCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            sMTVideoWithCategoryFragment.m38703m(bundle);
            return sMTVideoWithCategoryFragment;
        }
    }

    /* renamed from: b */
    public static final void m11159b(SMTVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            SMTCategory sMTCategory = (SMTCategory) commonIndexSectionModel.m11901c();
            SMTVideosActivity.Companion companion = SMTVideosActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            this$0.m38757b(companion.m11044a(Ca, Intrinsics.m3933a((Object) sMTCategory.getType(), (Object) "daily") ? "smt_9_4_daily" : "smt_9_4_category", String.valueOf(sMTCategory.getCat_id())));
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
            this.f31322ga = (KSTab) parcelable;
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
        return this.f31324ia;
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
        this.f31324ia.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.B.a.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SMTVideoWithCategoryFragment.m11164a(SMTVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31324ia.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.B.a.f
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SMTVideoWithCategoryFragment.m11159b(SMTVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11170Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31324ia.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final Single<List<SMTCategory>> m11169Wa() {
        KSTab kSTab = this.f31322ga;
        if (kSTab == null) {
            Intrinsics.m3918f("navInfo");
            throw null;
        } else if (Intrinsics.m3933a((Object) kSTab.getType(), (Object) "feature")) {
            KSRequest a = SMTHandler.f31349a.m11075a();
            SMTApi a2 = SMTApi.f31310a.m11173a();
            Intrinsics.m3934a(a2);
            Single a3 = a2.m11180c(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C1111e.f7086a);
            Intrinsics.m3926b(a3, "{\n                val request = SMTHandler.buildCommonRequest()\n                SMTApi.api!!\n                    .fetchFeatureVideo(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map {\n                        val categories = mutableListOf<SMTCategory>()\n                        categories.add(it.data.tui)\n                        categories.addAll(it.data.items)\n                        categories\n                    }\n            }");
            return a3;
        } else {
            KSRequest a4 = SMTHandler.f31349a.m11075a();
            SMTApi a5 = SMTApi.f31310a.m11173a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m11178e(a4.getTimestamp(), a4.getData(), a4.getSign()).m5665a(C1109c.f7084a);
            Intrinsics.m3926b(a6, "{\n                val request = SMTHandler.buildCommonRequest()\n                SMTApi.api!!\n                    .fetchVipVideo(\n                        request.timestamp,\n                        request.data,\n                        request.sign\n                    ).map {\n                        it.data.list\n                    }\n            }");
            return a6;
        }
    }

    /* renamed from: Xa */
    public final void m11168Xa() {
        if (SMTApi.f31310a.m11173a() != null) {
            final int i = this.f31323ha + 1;
            this.f29027ca.mo5602b(m11169Wa().m5665a(new Function() { // from class: c.c.a.g.c.B.a.d
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return SMTVideoWithCategoryFragment.m11161a(SMTVideoWithCategoryFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.B.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTVideoWithCategoryFragment.m11165a(SMTVideoWithCategoryFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.B.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SMTVideoWithCategoryFragment.m11162a(SMTVideoWithCategoryFragment.this, (Throwable) obj);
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
        this.f31323ha = 0;
        m11168Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.B.a.h
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                SMTVideoWithCategoryFragment.m11163a(SMTVideoWithCategoryFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m11163a(SMTVideoWithCategoryFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11168Xa();
    }

    /* renamed from: a */
    public static final void m11164a(SMTVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            SMTVideo sMTVideo = c instanceof SMTVideo ? (SMTVideo) c : null;
            if (sMTVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(sMTVideo.getId()), sMTVideo.getTitle(), sMTVideo.getCover_thumb_full(), "", Platform.SMT.f31562va, String.valueOf(sMTVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: b */
    public static final List m11160b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((SMTVipVideosResponse) it.getData()).getList();
    }

    /* renamed from: a */
    public static final List m11166a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(((SMTFeatureVideosResponse) it.getData()).getTui());
        arrayList.addAll(((SMTFeatureVideosResponse) it.getData()).getItems());
        return arrayList;
    }

    /* renamed from: a */
    public static final List m11161a(SMTVideoWithCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31325ja.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            SMTCategory sMTCategory = (SMTCategory) it2.next();
            List<SMTVideo> list = sMTCategory.getList();
            Object obj = null;
            if (list != null) {
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (((SMTVideo) next).getCanPlay()) {
                        obj = next;
                        break;
                    }
                }
                obj = (SMTVideo) obj;
            }
            if (obj != null) {
                arrayList.add(new CommonIndexSectionModel(true, sMTCategory));
                for (SMTVideo sMTVideo : sMTCategory.getList()) {
                    if (sMTVideo.getCanPlay()) {
                        arrayList.add(new CommonIndexSectionModel(false, sMTVideo));
                        this$0.f31325ja.put(Integer.valueOf(sMTVideo.getId()), sMTCategory.getName());
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11165a(SMTVideoWithCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11167a(i, it);
        this$0.m11170Va();
    }

    /* renamed from: a */
    public static final void m11162a(SMTVideoWithCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31324ia.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f31324ia.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m11167a(int i, List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f31324ia.m31943r(), false, 1, null);
            return;
        }
        if (i == 1) {
            this.f31324ia.m31976b(list);
        } else {
            this.f31324ia.m31986a((Collection) list);
        }
        this.f31323ha = i;
    }
}
