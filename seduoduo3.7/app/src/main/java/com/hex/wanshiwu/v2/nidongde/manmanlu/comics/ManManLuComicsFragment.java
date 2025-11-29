package com.hex.wanshiwu.v2.nidongde.manmanlu.comics;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.ManManLuApi;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTCategory;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p272s.p273a.C2233a;
import p013c.p059c.p060a.p072g.p077c.p272s.p273a.C2237e;
import us.ljj.vip01.C5413R;

/* compiled from: ManManLuComicsFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.comics.ManManLuComicsFragment */
/* loaded from: classes2.dex */
public final class ManManLuComicsFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30951fa = new Companion(null);

    /* renamed from: ha */
    public int f30953ha;

    /* renamed from: ga */
    public int f30952ga = Platform.ManManLu.f31561ua;
    @NotNull

    /* renamed from: ia */
    public final ManManLuComicsAdapter f30954ia = new ManManLuComicsAdapter(this, R.layout.hg_index_item_header, R.layout.smt_index_video_item);
    @NotNull

    /* renamed from: ja */
    public final Map<Integer, String> f30955ja = new LinkedHashMap();

    /* compiled from: ManManLuComicsFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.comics.ManManLuComicsFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ManManLuComicsFragment m12016a(int i, int i2) {
            ManManLuComicsFragment manManLuComicsFragment = new ManManLuComicsFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putInt("key_activity_param_2", i2);
            manManLuComicsFragment.m38703m(bundle);
            return manManLuComicsFragment;
        }
    }

    /* renamed from: b */
    public static final void m12018b(ManManLuComicsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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
            this.f30952ga = j.getInt("key_activity_param_1");
            this.f30953ha = j.getInt("key_activity_param_2");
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
        return this.f30954ia;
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
        this.f30954ia.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.s.a.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ManManLuComicsFragment.m12023a(ManManLuComicsFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f30954ia.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.s.a.g
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ManManLuComicsFragment.m12018b(ManManLuComicsFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m12028Va() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f30954ia.m31943r().m31810h();
    }

    /* renamed from: Wa */
    public final Single<List<ManManLuShouYeSection>> m12027Wa() {
        ManManLuApi a = ManManLuApi.f30912a.m12054a();
        Intrinsics.m3934a(a);
        Single<List<ManManLuShouYeSection>> a2 = a.m12056a(this.f30953ha).m5665a(C2237e.f8334a).m5665a(C2233a.f8330a);
        Intrinsics.m3926b(a2, "ManManLuApi.api!!\n            .fetchComics(param)\n            .map {\n                it.success\n            }.map {\n//                ManManLuShouYeSection\n                val result = mutableListOf<ManManLuShouYeSection>()\n                result.add(\n                    ManManLuShouYeSection(\n                        MAN_MAN_LU_SHOU_YE_SECTION_TYPE_NO_MORE_CONTENT,\n                        \"最新\",\n                        \"\",\n                        it.new.data\n                    )\n                )\n                result.add(\n                    ManManLuShouYeSection(\n                        MAN_MAN_LU_SHOU_YE_SECTION_TYPE_KOREA,\n                        \"连载韩漫\",\n                        \"2\",\n                        it.korea_serial.data\n                    )\n                )\n                result.add(\n                    ManManLuShouYeSection(\n                        MAN_MAN_LU_SHOU_YE_SECTION_TYPE_KOREA,\n                        \"完结韩漫\",\n                        \"1\",\n                        it.korea_serial.data\n                    )\n                )\n                result.add(\n                    ManManLuShouYeSection(\n                        MAN_MAN_LU_SHOU_YE_SECTION_TYPE_RANKING,\n                        \"排行\",\n                        \"1\",\n                        it.ranking.data\n                    )\n                )\n                result.add(\n                    ManManLuShouYeSection(\n                        MAN_MAN_LU_SHOU_YE_SECTION_TYPE_RECOMMEND,\n                        \"推荐\",\n                        \"1\",\n                        it.recommend.data\n                    )\n                )\n                it.category.forEach {\n                    result.add(\n                        ManManLuShouYeSection(\n                            MAN_MAN_LU_SHOU_YE_SECTION_TYPE_TAG,\n                            it.info.name,\n                            it.info.tag,\n                            it.data\n                        )\n                    )\n                }\n                result\n            }");
        return a2;
    }

    /* renamed from: Xa */
    public final void m12026Xa() {
        if (ManManLuApi.f30912a.m12054a() != null) {
            this.f29027ca.mo5602b(m12027Wa().m5665a(new Function() { // from class: c.c.a.g.c.s.a.h
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return ManManLuComicsFragment.m12020a(ManManLuComicsFragment.this, (List) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.s.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ManManLuComicsFragment.m12017b(ManManLuComicsFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.s.a.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ManManLuComicsFragment.m12021a(ManManLuComicsFragment.this, (Throwable) obj);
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
        m12026Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.s.a.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                ManManLuComicsFragment.m12022a(ManManLuComicsFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m12022a(ManManLuComicsFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m12026Xa();
    }

    /* renamed from: a */
    public static final void m12023a(ManManLuComicsFragment this$0, BaseQuickAdapter adapter, View view, int i) {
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
    public static final void m12017b(ManManLuComicsFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m12019a(it);
        this$0.m12028Va();
    }

    /* renamed from: a */
    public static final ManManLuHanManComicsResponse m12024a(ManManLuResponse it) {
        Intrinsics.m3923c(it, "it");
        return (ManManLuHanManComicsResponse) it.m12036a();
    }

    /* renamed from: a */
    public static final List m12025a(ManManLuHanManComicsResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ManManLuShouYeSection("no_more_content", "最新", "", it.m12043c().m12047a()));
        arrayList.add(new ManManLuShouYeSection("korea", "连载韩漫", "2", it.m12044b().m12047a()));
        arrayList.add(new ManManLuShouYeSection("korea", "完结韩漫", "1", it.m12044b().m12047a()));
        arrayList.add(new ManManLuShouYeSection("ranking", "排行", "1", it.m12042d().m12047a()));
        arrayList.add(new ManManLuShouYeSection("recommend", "推荐", "1", it.m12041e().m12047a()));
        for (ManManLuShouYeCategoryResponse manManLuShouYeCategoryResponse : it.m12045a()) {
            arrayList.add(new ManManLuShouYeSection("tag", manManLuShouYeCategoryResponse.m12032b().m12035a(), manManLuShouYeCategoryResponse.m12032b().m12034b(), manManLuShouYeCategoryResponse.m12033a()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final List m12020a(ManManLuComicsFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f30955ja.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ManManLuShouYeSection manManLuShouYeSection = (ManManLuShouYeSection) it2.next();
            arrayList.add(new CommonIndexSectionModel(true, manManLuShouYeSection));
            for (ManManLuComic manManLuComic : manManLuShouYeSection.m12051a()) {
                arrayList.add(new CommonIndexSectionModel(false, manManLuComic));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m12021a(ManManLuComicsFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this$0.f30954ia.m31943r().m31810h();
        BaseLoadMoreModule.m31824a(this$0.f30954ia.m31943r(), false, 1, null);
        ToastUtils.m8718a((CharSequence) "无更多更数据");
    }

    /* renamed from: a */
    public final void m12019a(List<CommonIndexSectionModel> list) {
        if (list.isEmpty()) {
            BaseLoadMoreModule.m31824a(this.f30954ia.m31943r(), false, 1, null);
        } else {
            this.f30954ia.m31976b(list);
        }
    }
}
