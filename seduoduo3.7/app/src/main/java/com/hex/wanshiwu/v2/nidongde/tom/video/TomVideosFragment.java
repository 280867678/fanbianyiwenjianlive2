package com.hex.wanshiwu.v2.nidongde.tom.video;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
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
import com.hex.wanshiwu.v2.nidongde.tom.api.TomApi;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomResponse;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideo;
import com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomVideosResponse;
import com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper;
import com.hex.wanshiwu.v2.nidongde.tom.util.TomHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p103E.p106c.C1220a;
import p013c.p059c.p060a.p072g.p077c.p103E.p106c.C1228i;
import us.ljj.vip01.C5413R;

/* compiled from: TomVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosFragment */
/* loaded from: classes2.dex */
public final class TomVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f31474fa = new Companion(null);

    /* renamed from: ga */
    public int f31475ga;

    /* renamed from: ha */
    public TomVideosAdapter f31476ha;

    /* renamed from: ia */
    public TomCategoryWrapper f31477ia;

    /* compiled from: TomVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final TomVideosFragment m10796a(@NotNull TomCategoryWrapper data) {
            Intrinsics.m3923c(data, "data");
            TomVideosFragment tomVideosFragment = new TomVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", data);
            tomVideosFragment.m38703m(bundle);
            return tomVideosFragment;
        }
    }

    /* renamed from: b */
    public static final List m10798b(TomResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TomVideosResponse) it.getData()).getCurrentMovies();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_zyd_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Parcelable parcelable = m38812Da().getParcelable("key_activity_param_1");
        Intrinsics.m3934a(parcelable);
        Intrinsics.m3926b(parcelable, "requireArguments().getParcelable(KEY_ACTIVITY_PARAM_1)!!");
        this.f31477ia = (TomCategoryWrapper) parcelable;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        TomVideosAdapter tomVideosAdapter = this.f31476ha;
        if (tomVideosAdapter != null) {
            return tomVideosAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 14, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f31476ha = new TomVideosAdapter(this, R.layout.lt_gc_video_item);
        TomVideosAdapter tomVideosAdapter = this.f31476ha;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.E.c.h
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    TomVideosFragment.m10802a(TomVideosFragment.this);
                }
            });
            TomVideosAdapter tomVideosAdapter2 = this.f31476ha;
            if (tomVideosAdapter2 != null) {
                tomVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.E.c.e
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        TomVideosFragment.m10800a(TomVideosFragment.this, baseQuickAdapter, view, i);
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
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m10805Va() {
        if (TomApi.f31447a.m10862a() != null) {
            final int i = this.f31475ga + 1;
            this.f29027ca.mo5602b(m10797d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.E.c.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomVideosFragment.m10801a(TomVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.E.c.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    TomVideosFragment.m10799a(TomVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.zyd_text_selected_color);
        refreshLayout.m8541a(materialHeader);
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.zyd_text_selected_color));
    }

    /* renamed from: d */
    public final Single<List<TomVideo>> m10797d(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("condition", "2");
        linkedHashMap.put("page", String.valueOf(i));
        linkedHashMap.putAll(TomHandler.f31472a.m10810a());
        TomCategoryWrapper tomCategoryWrapper = this.f31477ia;
        if (tomCategoryWrapper == null) {
            Intrinsics.m3918f("data");
            throw null;
        } else if (tomCategoryWrapper.m10846a()) {
            TomCategoryWrapper tomCategoryWrapper2 = this.f31477ia;
            if (tomCategoryWrapper2 != null) {
                linkedHashMap.put("categoryId", String.valueOf(tomCategoryWrapper2.getId()));
                TomApi a = TomApi.f31447a.m10862a();
                Intrinsics.m3934a(a);
                Single a2 = a.m10866b(linkedHashMap).m5665a(C1220a.f7208a);
                Intrinsics.m3926b(a2, "{\n            param[\"categoryId\"] = data.id.toString()\n            TomApi.api!!.fetchCategoryMovies(param).map {\n                it.data.currentMovies\n            }\n        }");
                return a2;
            }
            Intrinsics.m3918f("data");
            throw null;
        } else {
            TomCategoryWrapper tomCategoryWrapper3 = this.f31477ia;
            if (tomCategoryWrapper3 != null) {
                linkedHashMap.put("tagIds", String.valueOf(tomCategoryWrapper3.getId()));
                TomApi a3 = TomApi.f31447a.m10862a();
                Intrinsics.m3934a(a3);
                Single a4 = a3.m10864d(linkedHashMap).m5665a(C1228i.f7218a);
                Intrinsics.m3926b(a4, "{\n            param[\"tagIds\"] = data.id.toString()\n            TomApi.api!!.fetchTagMovies(param).map {\n                it.data.currentMovies\n            }\n        }");
                return a4;
            }
            Intrinsics.m3918f("data");
            throw null;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f31475ga = 0;
        m10805Va();
    }

    /* renamed from: a */
    public static final void m10802a(TomVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10805Va();
    }

    /* renamed from: a */
    public static final void m10800a(TomVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        TomVideo tomVideo = obj instanceof TomVideo ? (TomVideo) obj : null;
        if (tomVideo != null) {
            int i2 = Platform.TOM.f31561ua;
            String title = tomVideo.getTitle();
            String titlepic = tomVideo.getTitlepic();
            String valueOf = String.valueOf(tomVideo.getId());
            TomCategoryWrapper tomCategoryWrapper = this$0.f31477ia;
            if (tomCategoryWrapper != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(tomVideo.getId()), tomVideo.getTitle(), tomVideo.getTitlepic(), "", Platform.TOM.f31562va, String.valueOf(tomVideo.getId())), false, new Report.VideoTrackingModel(i2, title, titlepic, valueOf, "", tomCategoryWrapper.getTitle()));
                return;
            }
            Intrinsics.m3918f("data");
            throw null;
        }
    }

    /* renamed from: a */
    public static final List m10803a(TomResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((TomVideosResponse) it.getData()).getCurrentMovies();
    }

    /* renamed from: a */
    public static final void m10801a(TomVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TomVideosAdapter tomVideosAdapter = this$0.f31476ha;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m10804a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m10799a(TomVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        TomVideosAdapter tomVideosAdapter = this$0.f31476ha;
        if (tomVideosAdapter != null) {
            tomVideosAdapter.m31943r().m31810h();
            TomVideosAdapter tomVideosAdapter2 = this$0.f31476ha;
            if (tomVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(tomVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m10804a(int i, List<TomVideo> list) {
        if (list.isEmpty()) {
            TomVideosAdapter tomVideosAdapter = this.f31476ha;
            if (tomVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(tomVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            TomVideosAdapter tomVideosAdapter2 = this.f31476ha;
            if (tomVideosAdapter2 != null) {
                tomVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            TomVideosAdapter tomVideosAdapter3 = this.f31476ha;
            if (tomVideosAdapter3 != null) {
                tomVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f31475ga = i;
    }
}
