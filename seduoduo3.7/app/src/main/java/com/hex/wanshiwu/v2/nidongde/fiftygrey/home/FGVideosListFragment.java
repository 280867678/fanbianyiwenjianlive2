package com.hex.wanshiwu.v2.nidongde.fiftygrey.home;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGCollection;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGPDD;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGPDDType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGRecommend;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGRecommendType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.search.FGSearchActivity;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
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
import p013c.p059c.p060a.p072g.p077c.p209h.p210a.C1813a;
import p013c.p059c.p060a.p072g.p077c.p209h.p210a.C1816d;
import p013c.p059c.p060a.p072g.p077c.p209h.p210a.C1821i;
import p013c.p059c.p060a.p072g.p077c.p209h.p210a.C1822j;
import p013c.p059c.p060a.p072g.p077c.p209h.p210a.C1824l;
import us.ljj.vip01.C5413R;

/* compiled from: FGVideosListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGVideosListFragment */
/* loaded from: classes2.dex */
public final class FGVideosListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29721fa = new Companion(null);

    /* renamed from: ga */
    public int f29722ga;
    @NotNull

    /* renamed from: ha */
    public String f29723ha = "";
    @NotNull

    /* renamed from: ia */
    public String f29724ia = "";

    /* renamed from: ja */
    public FGHomeVideosAdapter f29725ja;

    /* compiled from: FGVideosListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGVideosListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FGVideosListFragment m13707a(@NotNull String path, @NotNull String category) {
            Intrinsics.m3923c(path, "path");
            Intrinsics.m3923c(category, "category");
            FGVideosListFragment fGVideosListFragment = new FGVideosListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("FG_VIDEOS_PATH_KEY", path);
            bundle.putString("FG_VIDEOS_CATEGORY_TITLE_KEY", category);
            fGVideosListFragment.m38703m(bundle);
            return fGVideosListFragment;
        }
    }

    /* renamed from: b */
    public static final List m13711b(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((FGRecommend) ((FGDecryptResponse) it.deserialization(new FGRecommendType())).getData()).getList();
    }

    /* renamed from: c */
    public static final List m13710c(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((FGRecommend) ((FGDecryptResponse) it.deserialization(new FGRecommendType())).getData()).getList();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_fg_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("FG_VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(FG_VIDEOS_PATH_KEY)!!");
        this.f29723ha = string;
        String string2 = m38812Da().getString("FG_VIDEOS_CATEGORY_TITLE_KEY");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(FG_VIDEOS_CATEGORY_TITLE_KEY)!!");
        this.f29724ia = string2;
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
        FGHomeVideosAdapter fGHomeVideosAdapter = this.f29725ja;
        if (fGHomeVideosAdapter != null) {
            return fGHomeVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29725ja = new FGHomeVideosAdapter(this, R.layout.fg_home_video_item);
        FGHomeVideosAdapter fGHomeVideosAdapter = this.f29725ja;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31815c(true);
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this.f29725ja;
            if (fGHomeVideosAdapter2 != null) {
                fGHomeVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.h.a.e
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        FGVideosListFragment.m13718a(FGVideosListFragment.this);
                    }
                });
                FGHomeVideosAdapter fGHomeVideosAdapter3 = this.f29725ja;
                if (fGHomeVideosAdapter3 != null) {
                    fGHomeVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.h.a.g
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            FGVideosListFragment.m13715a(FGVideosListFragment.this, baseQuickAdapter, view, i);
                        }
                    });
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("adapter");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ra */
    public void mo11803Ra() {
        super.mo11803Ra();
        FGHomeVideosAdapter fGHomeVideosAdapter = this.f29725ja;
        if (fGHomeVideosAdapter != null) {
            m13719a(fGHomeVideosAdapter);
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
    public final void m13722Va() {
        if (FGApi.f29707a.m13733a() != null) {
            final int i = this.f29722ga + 1;
            this.f29027ca.mo5602b(m13709d(i).m5665a(C1822j.f7875a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.h.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGVideosListFragment.m13717a(FGVideosListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.h.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    FGVideosListFragment.m13713a(FGVideosListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.fg_action_bar_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.h.a.f
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                FGVideosListFragment.m13714a(FGVideosListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: d */
    public final Single<List<FGVideo>> m13709d(int i) {
        if (FGUtil.f29855a.m13553b(this.f29723ha)) {
            FGApi a = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a);
            Single a2 = a.m13734b(FGRequestBuilder.f29854a.m13565g(), FGRequestBuilder.f29854a.m13569c(i, FGUtil.f29855a.m13554a(this.f29723ha))).m5665a(C1816d.f7869a);
            Intrinsics.m3926b(a2, "FGApi.api!!\n                .fetchData(\n                    FGRequestBuilder.fetchStyleDetailUrl(),\n                    FGRequestBuilder.buildStyleDetailRequest(page, FGUtil.extractStylePath(path))\n                )\n                .map {\n                    it.deserialization(FGRecommendType()).data.list\n                }");
            return a2;
        }
        String str = this.f29723ha;
        if (Intrinsics.m3933a((Object) str, (Object) "%E6%8B%BC%E5%A4%9A%E5%A4%9A")) {
            FGApi a3 = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a3);
            Single a4 = a3.m13734b(FGRequestBuilder.f29854a.m13568d(), FGRequestBuilder.f29854a.m13576a(i)).m5665a(C1813a.f7865a);
            Intrinsics.m3926b(a4, "{\n                FGApi.api!!\n                    .fetchData(\n                        FGRequestBuilder.fetchPDDUrl(),\n                        FGRequestBuilder.buildPDDRequest(page)\n                    )\n                    .map {\n                        val result = mutableListOf<FGVideo>()\n                        it.deserialization(FGPDDType()).data.list.forEach { collection ->\n                            collection.list.forEach { video ->\n                                result.add(video)\n                            }\n                        }\n                        result\n                    }\n            }");
            return a4;
        } else if (Intrinsics.m3933a((Object) str, (Object) "%E6%8E%A8%E8%8D%90")) {
            FGApi a5 = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m13734b(FGRequestBuilder.f29854a.m13567e(), FGRequestBuilder.f29854a.m13572b(i)).m5665a(C1821i.f7874a);
            Intrinsics.m3926b(a6, "{\n                FGApi.api!!\n                    .fetchData(\n                        FGRequestBuilder.fetchRecommendUrl(),\n                        FGRequestBuilder.buildRecommendRequest(page)\n                    )\n                    .map {\n                        it.deserialization(FGRecommendType()).data.list\n                    }\n            }");
            return a6;
        } else {
            FGApi a7 = FGApi.f29707a.m13733a();
            Intrinsics.m3934a(a7);
            Single a8 = a7.m13734b(FGRequestBuilder.f29854a.m13573b(), FGRequestBuilder.f29854a.m13575a(i, this.f29723ha)).m5665a(C1824l.f7878a);
            Intrinsics.m3926b(a8, "{\n                FGApi.api!!\n                    .fetchData(\n                        FGRequestBuilder.fetchFeatureUrl(),\n                        FGRequestBuilder.buildFeatureRequest(page, path)\n                    )\n                    .map {\n                        it.deserialization(FGRecommendType()).data.list\n                    }\n            }");
            return a8;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29722ga = 0;
        m13722Va();
    }

    /* renamed from: a */
    public static final void m13714a(FGVideosListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13718a(FGVideosListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13722Va();
    }

    /* renamed from: a */
    public static final void m13715a(FGVideosListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        FGVideo fGVideo = obj instanceof FGVideo ? (FGVideo) obj : null;
        if (fGVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(fGVideo.getId()), fGVideo.getTitle(), fGVideo.getThumb_cover(), fGVideo.getSource_240(), Platform.FiftyGrey.f31562va, fGVideo.fetchKw()), false, new Report.VideoTrackingModel(Platform.FiftyGrey.f31561ua, fGVideo.getTitle(), fGVideo.getThumb_cover(), String.valueOf(fGVideo.getId()), fGVideo.getSource_240(), this$0.f29724ia));
        }
    }

    /* renamed from: d */
    public static final List m13708d(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((FGRecommend) ((FGDecryptResponse) it.deserialization(new FGRecommendType())).getData()).getList();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.fg_action_bar_bg);
    }

    /* renamed from: a */
    public final void m13719a(FGHomeVideosAdapter fGHomeVideosAdapter) {
        LayoutInflater w = m38688w();
        View R = m38794R();
        View searchView = w.inflate(R.layout.lt_search_input_layout, (ViewGroup) (R == null ? null : R.findViewById(C5413R.C5417id.rv_content)), false);
        EditText editText = (EditText) searchView.findViewById(R.id.search_input);
        editText.setBackground(ContextCompat.m40140c(editText.getContext(), R.drawable.nana_shape_search_video));
        editText.setHintTextColor(ResUtil.m8910a(R.color.nana_normal_text_color));
        ImageView imageView = (ImageView) searchView.findViewById(R.id.search_left_icon);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.nana_normal_text_color)));
        View findViewById = searchView.findViewById(R.id.lt_search_cover_view);
        findViewById.setVisibility(0);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.h.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FGVideosListFragment.m13716a(FGVideosListFragment.this, view);
            }
        });
        Intrinsics.m3926b(searchView, "searchView");
        BaseQuickAdapter.m31977b(fGHomeVideosAdapter, searchView, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m13716a(FGVideosListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        FGSearchActivity.Companion companion = FGSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13649a(Ca));
    }

    /* renamed from: a */
    public static final List m13720a(FGEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (FGCollection fGCollection : ((FGPDD) ((FGDecryptResponse) it.deserialization(new FGPDDType())).getData()).getList()) {
            for (FGVideo fGVideo : fGCollection.getList()) {
                arrayList.add(fGVideo);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13717a(FGVideosListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        FGHomeVideosAdapter fGHomeVideosAdapter = this$0.f29725ja;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13721a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13713a(FGVideosListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        FGHomeVideosAdapter fGHomeVideosAdapter = this$0.f29725ja;
        if (fGHomeVideosAdapter != null) {
            fGHomeVideosAdapter.m31943r().m31810h();
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this$0.f29725ja;
            if (fGHomeVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(fGHomeVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m13721a(int i, List<FGVideo> list) {
        if (i == 1) {
            FGHomeVideosAdapter fGHomeVideosAdapter = this.f29725ja;
            if (fGHomeVideosAdapter != null) {
                fGHomeVideosAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            FGHomeVideosAdapter fGHomeVideosAdapter2 = this.f29725ja;
            if (fGHomeVideosAdapter2 != null) {
                fGHomeVideosAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29722ga = i;
    }

    /* renamed from: a */
    public static final List m13712a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            boolean z = true;
            if (((FGVideo) obj).getIsfree() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
