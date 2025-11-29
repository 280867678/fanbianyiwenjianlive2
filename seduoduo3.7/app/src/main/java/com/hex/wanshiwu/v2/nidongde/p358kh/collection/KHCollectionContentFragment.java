package com.hex.wanshiwu.v2.nidongde.p358kh.collection;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListWithToolBarFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCollectionContentResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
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
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p228a.C1927e;
import us.ljj.vip01.C5413R;

/* compiled from: KHCollectionContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.collection.KHCollectionContentFragment */
/* loaded from: classes2.dex */
public final class KHCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30016fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public String f30017ga = "";
    @NotNull

    /* renamed from: ha */
    public String f30018ha = "";

    /* renamed from: ia */
    public int f30019ia;

    /* renamed from: ja */
    public KHVideosListAdapter f30020ja;

    /* renamed from: ka */
    public int f30021ka;

    /* compiled from: KHCollectionContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.collection.KHCollectionContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHCollectionContentFragment m13246a(@NotNull String channelId, @NotNull String navName, int i) {
            Intrinsics.m3923c(channelId, "channelId");
            Intrinsics.m3923c(navName, "navName");
            KHCollectionContentFragment kHCollectionContentFragment = new KHCollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", channelId);
            bundle.putString("key_activity_param_2", navName);
            bundle.putInt("key_activity_param_3", i);
            kHCollectionContentFragment.m38703m(bundle);
            return kHCollectionContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m13251a(KHCollectionContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.kh_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.kh_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f30017ga = string;
            String string2 = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f30018ha = string2;
            this.f30019ia = j.getInt("key_activity_param_3");
        }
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
        KHVideosListAdapter kHVideosListAdapter = this.f30020ja;
        if (kHVideosListAdapter != null) {
            return kHVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(4.0f), true, (int) SizeUtil.m14511a(8.0f), 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30020ja = new KHVideosListAdapter(this, R.layout.kh_video_item);
        KHVideosListAdapter kHVideosListAdapter = this.f30020ja;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31815c(true);
            KHVideosListAdapter kHVideosListAdapter2 = this.f30020ja;
            if (kHVideosListAdapter2 != null) {
                kHVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.l.a.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KHCollectionContentFragment.m13253a(KHCollectionContentFragment.this);
                    }
                });
                KHVideosListAdapter kHVideosListAdapter3 = this.f30020ja;
                if (kHVideosListAdapter3 != null) {
                    kHVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.a.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KHCollectionContentFragment.m13250a(KHCollectionContentFragment.this, baseQuickAdapter, view, i);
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

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListWithToolBarFragment
    /* renamed from: Va */
    public void mo9796Va() {
        super.mo9796Va();
        View R = m38794R();
        View view = null;
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHCollectionContentFragment.m13251a(KHCollectionContentFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f30018ha);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.white));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.white)));
    }

    /* renamed from: Wa */
    public final void m13257Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m13256Xa() {
        if (KHApi.f29992a.m13265a() != null) {
            final int i = this.f30021ka + 1;
            this.f29027ca.mo5602b(m13247d(i).m5665a(C1927e.f7992a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.a.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHCollectionContentFragment.m13252a(KHCollectionContentFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.a.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHCollectionContentFragment.m13248a(KHCollectionContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: d */
    public final Single<KHResponse<KHCollectionContentResponse>> m13247d(int i) {
        Map<String, String> headers = KHUtil.m13048c();
        TreeMap treeMap = new TreeMap();
        int i2 = this.f30019ia;
        if (i2 != 0) {
            if (i2 == 6) {
                treeMap.put("channelId", "0");
                treeMap.put("pageIndex", String.valueOf(i));
                treeMap.put("pageSize", "30");
                treeMap.put("moduleId", this.f30017ga);
                treeMap.put("oprationType", "1");
                KHCommonRequest a = KHUtil.m13050a(treeMap);
                Intrinsics.m3934a(a);
                Intrinsics.m3926b(a, "buildRequestParams(extraParam)!!");
                KHApi a2 = KHApi.f29992a.m13265a();
                Intrinsics.m3934a(a2);
                Intrinsics.m3926b(headers, "headers");
                return a2.m13272f(headers, a);
            } else if (i2 != 2) {
                if (i2 == 3) {
                    treeMap.put("actorId", this.f30017ga);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    KHCommonRequest a3 = KHUtil.m13050a(treeMap);
                    Intrinsics.m3934a(a3);
                    Intrinsics.m3926b(a3, "buildRequestParams(extraParam)!!");
                    KHApi a4 = KHApi.f29992a.m13265a();
                    Intrinsics.m3934a(a4);
                    Intrinsics.m3926b(headers, "headers");
                    return a4.m13270h(headers, a3);
                } else if (i2 != 4) {
                    treeMap.put("lableId", this.f30017ga);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    treeMap.put("type", "2");
                    treeMap.put("isFlag", "1");
                    KHCommonRequest a5 = KHUtil.m13050a(treeMap);
                    Intrinsics.m3934a(a5);
                    Intrinsics.m3926b(a5, "buildRequestParams(extraParam)!!");
                    KHApi a6 = KHApi.f29992a.m13265a();
                    Intrinsics.m3934a(a6);
                    Intrinsics.m3926b(headers, "headers");
                    return a6.m13268j(headers, a5);
                } else {
                    treeMap.put("channelIdStrings", this.f30017ga);
                    treeMap.put("oprationType", "1");
                    treeMap.put("pageIndex", String.valueOf(i));
                    treeMap.put("pageSize", "20");
                    KHCommonRequest a7 = KHUtil.m13050a(treeMap);
                    Intrinsics.m3934a(a7);
                    Intrinsics.m3926b(a7, "buildRequestParams(extraParam)!!");
                    KHApi a8 = KHApi.f29992a.m13265a();
                    Intrinsics.m3934a(a8);
                    Intrinsics.m3926b(headers, "headers");
                    return a8.m13271g(headers, a7);
                }
            }
        }
        treeMap.put("channelId", this.f30017ga);
        treeMap.put("pageIndex", String.valueOf(i));
        treeMap.put("pageSize", "30");
        treeMap.put("channelType", "1");
        treeMap.put("isFlag", "0");
        KHCommonRequest a9 = KHUtil.m13050a(treeMap);
        Intrinsics.m3934a(a9);
        Intrinsics.m3926b(a9, "buildRequestParams(extraParam)!!");
        KHApi a10 = KHApi.f29992a.m13265a();
        Intrinsics.m3934a(a10);
        Intrinsics.m3926b(headers, "headers");
        return a10.m13277a(headers, a9);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30021ka = 0;
        m13256Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final List m13254a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KHCollectionContentResponse) it.getData()).getRecords();
    }

    /* renamed from: a */
    public static final void m13252a(KHCollectionContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13257Wa();
        KHVideosListAdapter kHVideosListAdapter = this$0.f30020ja;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13255a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13248a(KHCollectionContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13257Wa();
        KHVideosListAdapter kHVideosListAdapter = this$0.f30020ja;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            KHVideosListAdapter kHVideosListAdapter2 = this$0.f30020ja;
            if (kHVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(kHVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m13255a(int i, List<KHVideo> list) {
        if (list.isEmpty()) {
            KHVideosListAdapter kHVideosListAdapter = this.f30020ja;
            if (kHVideosListAdapter != null) {
                kHVideosListAdapter.m31943r().m31810h();
                KHVideosListAdapter kHVideosListAdapter2 = this.f30020ja;
                if (kHVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(kHVideosListAdapter2.m31943r(), false, 1, null);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                KHVideosListAdapter kHVideosListAdapter3 = this.f30020ja;
                if (kHVideosListAdapter3 != null) {
                    kHVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                KHVideosListAdapter kHVideosListAdapter4 = this.f30020ja;
                if (kHVideosListAdapter4 != null) {
                    kHVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30021ka = i;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.kh_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.l.a.a
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                KHCollectionContentFragment.m13249a(KHCollectionContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final void m13249a(KHCollectionContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13253a(KHCollectionContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13256Xa();
    }

    /* renamed from: a */
    public static final void m13250a(KHCollectionContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
        if (kHVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", Platform.KH.f31562va, ""), false, new Report.VideoTrackingModel(Platform.KH.f31561ua, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", this$0.f30018ha));
        }
    }
}
