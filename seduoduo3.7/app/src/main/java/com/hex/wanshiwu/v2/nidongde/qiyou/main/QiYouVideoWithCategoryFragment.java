package com.hex.wanshiwu.v2.nidongde.qiyou.main;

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
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentHeader;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler;
import com.hex.wanshiwu.v2.nidongde.qiyou.video.QiYouVideosActivity;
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
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p295x.p297b.C2373b;
import p013c.p059c.p060a.p072g.p077c.p295x.p297b.C2374c;
import p013c.p059c.p060a.p072g.p077c.p295x.p297b.C2385n;
import us.ljj.vip01.C5413R;

/* compiled from: QiYouVideoWithCategoryFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouVideoWithCategoryFragment */
/* loaded from: classes2.dex */
public final class QiYouVideoWithCategoryFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31146fa = new Companion(null);

    /* renamed from: ga */
    public QiYouNavInfo f31147ga;

    /* renamed from: ha */
    public int f31148ha;

    /* renamed from: ia */
    public int f31149ia = -1;
    @NotNull

    /* renamed from: ja */
    public final QiYouVideoWithCategoryListAdapter f31150ja = new QiYouVideoWithCategoryListAdapter(this, R.layout.hg_index_item_header, R.layout.qi_you_index_video_item);

    /* compiled from: QiYouVideoWithCategoryFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouVideoWithCategoryFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiYouVideoWithCategoryFragment m11562a(@NotNull QiYouNavInfo navInfo) {
            Intrinsics.m3923c(navInfo, "navInfo");
            QiYouVideoWithCategoryFragment qiYouVideoWithCategoryFragment = new QiYouVideoWithCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", navInfo);
            qiYouVideoWithCategoryFragment.m38703m(bundle);
            return qiYouVideoWithCategoryFragment;
        }
    }

    /* renamed from: b */
    public static final void m11564b(QiYouVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) commonIndexSectionModel.m11901c();
            QiYouVideosActivity.Companion companion = QiYouVideosActivity.Companion;
            FragmentActivity Ca = this$0.m38814Ca();
            Intrinsics.m3926b(Ca, "requireActivity()");
            int id = qiYouShouYeContentResponse.getId();
            QiYouShouYeContentHeader header = qiYouShouYeContentResponse.getHeader();
            Intrinsics.m3934a(header);
            this$0.m38757b(companion.m11511a(Ca, id, header.getTitle()));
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
            this.f31147ga = (QiYouNavInfo) parcelable;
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
        return this.f31150ja;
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
        this.f31150ja.m31943r().m31815c(true);
        this.f31150ja.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.x.b.m
            @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
            /* renamed from: a */
            public final void mo10726a() {
                QiYouVideoWithCategoryFragment.m11572a(QiYouVideoWithCategoryFragment.this);
            }
        });
        this.f31150ja.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.x.b.l
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QiYouVideoWithCategoryFragment.m11570a(QiYouVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31150ja.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.x.b.i
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QiYouVideoWithCategoryFragment.m11564b(QiYouVideoWithCategoryFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m11577Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f31150ja.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final void m11576Wa() {
        if (QiYouApi.f31126a.m11604a() != null) {
            final int i = this.f31148ha + 1;
            this.f29027ca.mo5602b(m11563d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.x.b.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouVideoWithCategoryFragment.m11571a(QiYouVideoWithCategoryFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.x.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiYouVideoWithCategoryFragment.m11568a(QiYouVideoWithCategoryFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Xa */
    public final void m11575Xa() {
        m11576Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    /* renamed from: d */
    public final Single<List<CommonIndexSectionModel>> m11563d(int i) {
        if (i == 1) {
            QiYouHandler qiYouHandler = QiYouHandler.f31159a;
            QiYouNavInfo qiYouNavInfo = this.f31147ga;
            if (qiYouNavInfo != null) {
                QiYouRequest a = qiYouHandler.m11519a(String.valueOf(qiYouNavInfo.getId()));
                QiYouApi a2 = QiYouApi.f31126a.m11604a();
                Intrinsics.m3934a(a2);
                Single<List<CommonIndexSectionModel>> a3 = a2.m11606b(a.getTimestamp(), a.getData(), a.getSign()).m5665a(C2374c.f8486a).m5665a(new Function() { // from class: c.c.a.g.c.x.b.f
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        return QiYouVideoWithCategoryFragment.m11567a(QiYouVideoWithCategoryFragment.this, (List) obj);
                    }
                });
                Intrinsics.m3926b(a3, "QiYouApi.api!!.fetchShouYeContent(\n                request.timestamp,\n                request.data,\n                request.sign\n            ).map {\n                it.data.filter {\n                    it.type == \"av\" || it.type == \"mv\"\n                }\n            }.map {\n                val parsedData = mutableListOf<CommonIndexSectionModel>()\n                it.forEach { categoryContent ->\n                    val tempVideos = mutableListOf<QiYouVideo>()\n                    categoryContent.items.forEach { video ->\n                        if (video.canPlay) {\n                            tempVideos.add(video)\n                        }\n                    }\n                    if (tempVideos.isNotEmpty()) {\n                        if (categoryContent.header != null) {\n                            parsedData.add(CommonIndexSectionModel(true, categoryContent))\n                        }\n                        tempVideos.forEach { video ->\n                            parsedData.add(CommonIndexSectionModel(false, video))\n                        }\n                    }\n                }\n                currentLoadMoreId = it.last().id\n                parsedData\n            }");
                return a3;
            }
            Intrinsics.m3918f("navInfo");
            throw null;
        }
        QiYouRequest a4 = QiYouHandler.f31159a.m11518a(String.valueOf(this.f31149ia), String.valueOf(i));
        QiYouApi a5 = QiYouApi.f31126a.m11604a();
        Intrinsics.m3934a(a5);
        Single<List<CommonIndexSectionModel>> a6 = a5.m11607a(a4.getTimestamp(), a4.getData(), a4.getSign()).m5665a(C2373b.f8485a).m5665a(C2385n.f8498a);
        Intrinsics.m3926b(a6, "QiYouApi.api!!.fetchVideos(\n                request.timestamp,\n                request.data,\n                request.sign\n            ).map {\n                it.data.filter {\n                    it.canPlay\n                }\n            }.map {\n                val parsedData = mutableListOf<CommonIndexSectionModel>()\n                it.forEach { video ->\n                    parsedData.add(CommonIndexSectionModel(false, video))\n                }\n                parsedData\n            }");
        return a6;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31148ha = 0;
        m11576Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.qiyou_bg);
        classicsHeader.m8582b(R.color.white);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.x.b.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                QiYouVideoWithCategoryFragment.m11569a(QiYouVideoWithCategoryFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.qiyou_bg));
    }

    /* renamed from: a */
    public static final void m11569a(QiYouVideoWithCategoryFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11576Wa();
    }

    /* renamed from: a */
    public static final void m11572a(QiYouVideoWithCategoryFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11575Xa();
    }

    /* renamed from: b */
    public static final List m11565b(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) obj;
            if (Intrinsics.m3933a((Object) qiYouShouYeContentResponse.getType(), (Object) "av") || Intrinsics.m3933a((Object) qiYouShouYeContentResponse.getType(), (Object) "mv")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11570a(QiYouVideoWithCategoryFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            QiYouVideo qiYouVideo = c instanceof QiYouVideo ? (QiYouVideo) c : null;
            if (qiYouVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(qiYouVideo.getId()), qiYouVideo.getTitle(), qiYouVideo.getImgUrl(), qiYouVideo.getPlayUrl(), Platform.QiYou.f31562va, String.valueOf(qiYouVideo.getId())), false, null);
            }
        }
    }

    /* renamed from: a */
    public static final List m11567a(QiYouVideoWithCategoryFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            QiYouShouYeContentResponse qiYouShouYeContentResponse = (QiYouShouYeContentResponse) it2.next();
            ArrayList<QiYouVideo> arrayList2 = new ArrayList();
            for (QiYouVideo qiYouVideo : qiYouShouYeContentResponse.getItems()) {
                if (qiYouVideo.getCanPlay()) {
                    arrayList2.add(qiYouVideo);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (qiYouShouYeContentResponse.getHeader() != null) {
                    arrayList.add(new CommonIndexSectionModel(true, qiYouShouYeContentResponse));
                }
                for (QiYouVideo qiYouVideo2 : arrayList2) {
                    arrayList.add(new CommonIndexSectionModel(false, qiYouVideo2));
                }
            }
        }
        this$0.f31149ia = ((QiYouShouYeContentResponse) _Collections.m4183f((List<? extends Object>) it)).getId();
        return arrayList;
    }

    /* renamed from: a */
    public static final List m11573a(KSResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            if (((QiYouVideo) obj).getCanPlay()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m11566a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(new CommonIndexSectionModel(false, (QiYouVideo) it2.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11571a(QiYouVideoWithCategoryFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11577Va();
        Intrinsics.m3926b(it, "it");
        this$0.m11574a(i, it);
    }

    /* renamed from: a */
    public static final void m11568a(QiYouVideoWithCategoryFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f31150ja.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f31150ja.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m11574a(int i, List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f31150ja.m31943r(), false, 1, null);
            return;
        }
        if (i == 1) {
            this.f31150ja.m31976b(list);
        } else {
            this.f31150ja.m31986a((Collection) list);
        }
        this.f31148ha = i;
    }
}
