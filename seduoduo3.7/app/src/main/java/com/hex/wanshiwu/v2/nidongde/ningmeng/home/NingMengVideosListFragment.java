package com.hex.wanshiwu.v2.nidongde.ningmeng.home;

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
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.hex.wanshiwu.v2.nidongde.ningmeng.search.NingMengSearchActivity;
import com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMStyleUtil;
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
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p284v.p285a.C2302a;
import p013c.p059c.p060a.p072g.p077c.p284v.p285a.C2307f;
import p013c.p059c.p060a.p072g.p077c.p284v.p285a.C2308g;
import p013c.p059c.p060a.p072g.p077c.p284v.p285a.C2309h;
import us.ljj.vip01.C5413R;

/* compiled from: NingMengVideosListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengVideosListFragment */
/* loaded from: classes2.dex */
public final class NingMengVideosListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31061fa = new Companion(null);

    /* renamed from: ga */
    public int f31062ga;

    /* renamed from: ha */
    public int f31063ha = -1;
    @NotNull

    /* renamed from: ia */
    public String f31064ia = "";

    /* renamed from: ja */
    public NingMengHomeVideosAdapter f31065ja;

    /* compiled from: NingMengVideosListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengVideosListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NingMengVideosListFragment m11788a(int i, @NotNull String category) {
            Intrinsics.m3923c(category, "category");
            NingMengVideosListFragment ningMengVideosListFragment = new NingMengVideosListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("NM_VIDEOS_PATH_KEY", i);
            bundle.putString("NM_VIDEOS_CATEGORY_TITLE_KEY", category);
            ningMengVideosListFragment.m38703m(bundle);
            return ningMengVideosListFragment;
        }
    }

    /* renamed from: b */
    public static final List m11791b(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: c */
    public static final List m11790c(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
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
        this.f31063ha = m38812Da().getInt("NM_VIDEOS_PATH_KEY", -1);
        String string = m38812Da().getString("NM_VIDEOS_CATEGORY_TITLE_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(NM_VIDEOS_CATEGORY_TITLE_KEY)!!");
        this.f31064ia = string;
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
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31065ja;
        if (ningMengHomeVideosAdapter != null) {
            return ningMengHomeVideosAdapter;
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
        this.f31065ja = new NingMengHomeVideosAdapter(this, R.layout.fg_home_video_item);
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31065ja;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31815c(true);
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this.f31065ja;
            if (ningMengHomeVideosAdapter2 != null) {
                ningMengHomeVideosAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.v.a.d
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        NingMengVideosListFragment.m11798a(NingMengVideosListFragment.this);
                    }
                });
                NingMengHomeVideosAdapter ningMengHomeVideosAdapter3 = this.f31065ja;
                if (ningMengHomeVideosAdapter3 != null) {
                    ningMengHomeVideosAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.v.a.k
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            NingMengVideosListFragment.m11795a(NingMengVideosListFragment.this, baseQuickAdapter, view, i);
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
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31065ja;
        if (ningMengHomeVideosAdapter != null) {
            m11799a(ningMengHomeVideosAdapter);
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
    public final void m11802Va() {
        if (NingMengApi.f31044a.m11818a() != null) {
            final int i = this.f31062ga + 1;
            this.f29027ca.mo5602b(m11789d(i).m5665a(C2302a.f8407a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.v.a.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengVideosListFragment.m11797a(NingMengVideosListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.v.a.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    NingMengVideosListFragment.m11793a(NingMengVideosListFragment.this, (Throwable) obj);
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
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.v.a.m
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                NingMengVideosListFragment.m11794a(NingMengVideosListFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: d */
    public final Single<List<NingMengVideo>> m11789d(int i) {
        String str;
        if (NMStyleUtil.f31084a.m11718c(this.f31063ha)) {
            NingMengApi a = NingMengApi.f31044a.m11818a();
            Intrinsics.m3934a(a);
            Single a2 = a.m11822a(new NMRequestVideoByLabel(false, i, 0, null, CollectionsJVM.m4215a(Integer.valueOf(NMStyleUtil.f31084a.m11719b(this.f31063ha))), 13, null)).m5665a(C2309h.f8415a);
            Intrinsics.m3926b(a2, "NingMengApi.api!!\n                .fetchVideosByLabel(\n                    NMRequestVideoByLabel(\n                        page = page,\n                        videoLabelIds = listOf(NMStyleUtil.extractStylePath(path))\n                    )\n                )\n                .map {\n                    it.data\n                }");
            return a2;
        } else if (this.f31063ha < 0) {
            String str2 = this.f31064ia;
            if (Intrinsics.m3933a((Object) str2, (Object) "首页")) {
                str = "/videosite/video/get/u-likes";
            } else {
                str = Intrinsics.m3933a((Object) str2, (Object) "最新") ? "/videosite/video/get/latest" : "/videosite/video/get/hottest";
            }
            NingMengApi a3 = NingMengApi.f31044a.m11818a();
            Intrinsics.m3934a(a3);
            Single a4 = a3.m11820a(Intrinsics.m3930a(AppConst.NingMengConfig.f28878a, (Object) str), new NMCommonRequestPageModel(i, 10)).m5665a(C2307f.f8413a);
            Intrinsics.m3926b(a4, "NingMengApi.api!!.fetchCommonVideos(\n                AppConst.NingMengConfig.BASE_URL + relativeUrl,\n                NMCommonRequestPageModel(page, 10)\n            ).map {\n                it.data\n            }");
            return a4;
        } else {
            NingMengApi a5 = NingMengApi.f31044a.m11818a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m11823a(new NMRequestChannelVideosModel(this.f31063ha, false, i, null, 0, 26, null)).m5665a(C2308g.f8414a);
            Intrinsics.m3926b(a6, "NingMengApi.api!!.fetchChannelVideos(\n                NMRequestChannelVideosModel(path, page = page)\n            ).map {\n                it.data\n            }");
            return a6;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31062ga = 0;
        m11802Va();
    }

    /* renamed from: a */
    public static final void m11794a(NingMengVideosListFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m11798a(NingMengVideosListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m11802Va();
    }

    /* renamed from: a */
    public static final void m11795a(NingMengVideosListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        NingMengVideo ningMengVideo = obj instanceof NingMengVideo ? (NingMengVideo) obj : null;
        if (ningMengVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(ningMengVideo.getId(), ningMengVideo.getTitle(), ningMengVideo.getCover(), "", Platform.NingMeng.f31562va, ningMengVideo.getId()), false, new Report.VideoTrackingModel(Platform.NingMeng.f31561ua, ningMengVideo.getTitle(), ningMengVideo.getCover(), ningMengVideo.getId(), "", this$0.f31064ia));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.fg_action_bar_bg);
    }

    /* renamed from: a */
    public final void m11799a(NingMengHomeVideosAdapter ningMengHomeVideosAdapter) {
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
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.v.a.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NingMengVideosListFragment.m11796a(NingMengVideosListFragment.this, view);
            }
        });
        Intrinsics.m3926b(searchView, "searchView");
        BaseQuickAdapter.m31977b(ningMengHomeVideosAdapter, searchView, 0, 0, 6, null);
    }

    /* renamed from: a */
    public static final void m11796a(NingMengVideosListFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        NingMengSearchActivity.Companion companion = NingMengSearchActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m11777a(Ca));
    }

    /* renamed from: a */
    public static final List m11800a(NMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final void m11797a(NingMengVideosListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this$0.f31065ja;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m11801a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m11793a(NingMengVideosListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this$0.f31065ja;
        if (ningMengHomeVideosAdapter != null) {
            ningMengHomeVideosAdapter.m31943r().m31810h();
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this$0.f31065ja;
            if (ningMengHomeVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(ningMengHomeVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m11801a(int i, List<NingMengVideo> list) {
        if (list.isEmpty()) {
            NingMengHomeVideosAdapter ningMengHomeVideosAdapter = this.f31065ja;
            if (ningMengHomeVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(ningMengHomeVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                NingMengHomeVideosAdapter ningMengHomeVideosAdapter2 = this.f31065ja;
                if (ningMengHomeVideosAdapter2 != null) {
                    ningMengHomeVideosAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                NingMengHomeVideosAdapter ningMengHomeVideosAdapter3 = this.f31065ja;
                if (ningMengHomeVideosAdapter3 != null) {
                    ningMengHomeVideosAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f31062ga = i;
        }
    }

    /* renamed from: a */
    public static final List m11792a(List it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : it) {
            if (((NingMengVideo) obj).getId() != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
