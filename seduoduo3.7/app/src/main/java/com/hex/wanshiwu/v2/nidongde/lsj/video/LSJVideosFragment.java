package com.hex.wanshiwu.v2.nidongde.lsj.video;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.lsj.api.LSJApi;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.request.LSJFetchCategoryVideosRequest;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponseType;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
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
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p253p.p259f.C2132d;
import p013c.p059c.p060a.p072g.p077c.p253p.p259f.C2135g;
import p013c.p059c.p060a.p072g.p077c.p253p.p259f.C2138j;
import retrofit2.HttpException;
import us.ljj.vip01.C5413R;

/* compiled from: LSJVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosFragment */
/* loaded from: classes2.dex */
public final class LSJVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30599fa = new Companion(null);

    /* renamed from: ga */
    public int f30600ga;
    @NotNull

    /* renamed from: ha */
    public String f30601ha = "";

    /* renamed from: ia */
    public int f30602ia;

    /* renamed from: ja */
    public int f30603ja;

    /* renamed from: ka */
    public LSJVideosAdapter f30604ka;

    /* compiled from: LSJVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static /* synthetic */ LSJVideosFragment m12421a(Companion companion, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i = 46;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return companion.m12420a(str, i, i2);
        }

        @NotNull
        /* renamed from: a */
        public final LSJVideosFragment m12420a(@NotNull String type, int i, int i2) {
            Intrinsics.m3923c(type, "type");
            LSJVideosFragment lSJVideosFragment = new LSJVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", type);
            bundle.putInt("key_activity_param_2", i);
            bundle.putInt("key_activity_param_3", i2);
            lSJVideosFragment.m38703m(bundle);
            return lSJVideosFragment;
        }
    }

    /* renamed from: b */
    public static final List m12424b(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJCommonVideosResponse) it.deserialization(new LSJCommonVideosResponseType())).getList();
    }

    /* renamed from: c */
    public static final List m12423c(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJCommonVideosResponse) it.deserialization(new LSJCommonVideosResponseType())).getList();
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
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_1)!!");
        this.f30601ha = string;
        this.f30602ia = m38812Da().getInt("key_activity_param_2");
        this.f30603ja = m38812Da().getInt("key_activity_param_3");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        LSJVideosAdapter lSJVideosAdapter = this.f30604ka;
        if (lSJVideosAdapter != null) {
            return lSJVideosAdapter;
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
        this.f30604ka = new LSJVideosAdapter(Platform.LSJ.f31561ua, this, R.layout.lsj_video_item);
        LSJVideosAdapter lSJVideosAdapter = this.f30604ka;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.p.f.i
                @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                /* renamed from: a */
                public final void mo10726a() {
                    LSJVideosFragment.m12429a(LSJVideosFragment.this);
                }
            });
            LSJVideosAdapter lSJVideosAdapter2 = this.f30604ka;
            if (lSJVideosAdapter2 != null) {
                lSJVideosAdapter2.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.p.f.f
                    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                    /* renamed from: a */
                    public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                        LSJVideosFragment.m12427a(LSJVideosFragment.this, baseQuickAdapter, view, i);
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
    public final void m12432Va() {
        if (LSJApi.f30444a.m12592a() != null) {
            final int i = this.f30600ga + 1;
            this.f29027ca.mo5602b(m12422d(i).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.p.f.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJVideosFragment.m12428a(LSJVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.p.f.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    LSJVideosFragment.m12425a(LSJVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundResource(R.color.lsg_bg);
    }

    /* renamed from: d */
    public final Single<List<LSJVideo>> m12422d(int i) {
        String str = this.f30601ha;
        if (Intrinsics.m3933a((Object) str, (Object) "LSJ_UP_OWNER_DETAIL_TYPE")) {
            LSJApi a = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a);
            Single<List<LSJVideo>> a2 = LSJApi.DefaultImpls.m12584b(a, 0, this.f30602ia, i, 1, null).m5665a(C2132d.f8214a);
            Intrinsics.m3926b(a2, "{\n                LSJApi.api!!.fetchVideosByActor(\n                    userId = extParam1,\n                    page = page\n                ).map {\n                    it.deserialization(LSJCommonVideosResponseType()).list\n                }\n            }");
            return a2;
        } else if (Intrinsics.m3933a((Object) str, (Object) "LSJ_CATEGORY_DETAIL_TYPE")) {
            ArrayList arrayList = new ArrayList();
            if (i > 1) {
                LSJVideosAdapter lSJVideosAdapter = this.f30604ka;
                if (lSJVideosAdapter == null) {
                    Intrinsics.m3918f("adapter");
                    throw null;
                } else if (!lSJVideosAdapter.m31952j().isEmpty()) {
                    LSJVideosAdapter lSJVideosAdapter2 = this.f30604ka;
                    if (lSJVideosAdapter2 != null) {
                        List<LSJVideo> j = lSJVideosAdapter2.m31952j();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.m4204a(j, 10));
                        for (LSJVideo lSJVideo : j) {
                            arrayList2.add(Integer.valueOf(lSJVideo.getVideoId()));
                        }
                        arrayList.addAll(arrayList2);
                    } else {
                        Intrinsics.m3918f("adapter");
                        throw null;
                    }
                }
            }
            LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest = new LSJFetchCategoryVideosRequest(this.f30602ia, this.f30603ja, 0, 0, 30, arrayList);
            LSJApi a3 = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a3);
            Single a4 = a3.m12600a(lSJFetchCategoryVideosRequest).m5665a(C2138j.f8222a);
            Intrinsics.m3926b(a4, "{\n                val videoIds = mutableListOf<Int>()\n                if (page > 1 && adapter.data.isNotEmpty()) {\n                    videoIds.addAll(\n                        adapter.data.map {\n                            it.videoId\n                        }\n                    )\n                }\n                val categoryVideosRequest = LSJFetchCategoryVideosRequest(\n                    extParam1,\n                    extParam2,\n                    0,\n                    0,\n                    30,\n                    videoIds\n                )\n                LSJApi.api!!.fetchCategoryVideos(\n                    categoryVideosRequest\n                ).map {\n                    it.deserialization(LSJCommonVideosResponseType()).list\n                }\n            }");
            return a4;
        } else {
            LSJApi a5 = LSJApi.f30444a.m12592a();
            Intrinsics.m3934a(a5);
            Single a6 = a5.m12595c().m5665a(C2135g.f8218a);
            Intrinsics.m3926b(a6, "{\n                LSJApi.api!!.fetchRecommendVideos()\n                    .map {\n                        it.deserialization(LSJCommonVideosResponseType()).list\n                    }\n            }");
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
        this.f30600ga = 0;
        m12432Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.lsg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.p.f.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                LSJVideosFragment.m12426a(LSJVideosFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.lsg_bg));
    }

    /* renamed from: a */
    public static final void m12426a(LSJVideosFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m12429a(LSJVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m12432Va();
    }

    /* renamed from: a */
    public static final void m12427a(LSJVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        LSJVideo lSJVideo = obj instanceof LSJVideo ? (LSJVideo) obj : null;
        if (lSJVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(lSJVideo.getId(), lSJVideo.getTitle(), lSJVideo.getVideoImg(), lSJVideo.getPlayUrl(), Platform.LSJ.f31562va, lSJVideo.getKw()), false, null);
        }
    }

    /* renamed from: a */
    public static final List m12430a(LSJEncryptResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((LSJCommonVideosResponse) it.deserialization(new LSJCommonVideosResponseType())).getList();
    }

    /* renamed from: a */
    public static final void m12428a(LSJVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJVideosAdapter lSJVideosAdapter = this$0.f30604ka;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m12431a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m12425a(LSJVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        if ((th instanceof HttpException) && ((HttpException) th).m250b() == 400) {
            SPRepo.m9034S().m9019b();
        }
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        LSJVideosAdapter lSJVideosAdapter = this$0.f30604ka;
        if (lSJVideosAdapter != null) {
            lSJVideosAdapter.m31943r().m31810h();
            LSJVideosAdapter lSJVideosAdapter2 = this$0.f30604ka;
            if (lSJVideosAdapter2 != null) {
                BaseLoadMoreModule.m31824a(lSJVideosAdapter2.m31943r(), false, 1, null);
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
    public final void m12431a(int i, List<LSJVideo> list) {
        if (list.isEmpty()) {
            LSJVideosAdapter lSJVideosAdapter = this.f30604ka;
            if (lSJVideosAdapter != null) {
                BaseLoadMoreModule.m31824a(lSJVideosAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        if (i == 1) {
            LSJVideosAdapter lSJVideosAdapter2 = this.f30604ka;
            if (lSJVideosAdapter2 != null) {
                lSJVideosAdapter2.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            LSJVideosAdapter lSJVideosAdapter3 = this.f30604ka;
            if (lSJVideosAdapter3 != null) {
                lSJVideosAdapter3.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f30600ga = i;
    }
}
