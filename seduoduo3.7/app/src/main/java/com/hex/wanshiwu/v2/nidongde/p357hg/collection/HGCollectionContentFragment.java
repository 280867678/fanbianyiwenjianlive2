package com.hex.wanshiwu.v2.nidongde.p357hg.collection;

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
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGCollectionContentRequest;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.p357hg.videos.HGVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p214i.p215a.C1851e;
import us.ljj.vip01.C5413R;

/* compiled from: HGCollectionContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.collection.HGCollectionContentFragment */
/* loaded from: classes2.dex */
public final class HGCollectionContentFragment extends AbsNiDongDeSingleListWithToolBarFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29870fa = new Companion(null);
    @NotNull

    /* renamed from: ga */
    public String f29871ga = "";
    @NotNull

    /* renamed from: ha */
    public String f29872ha = "";
    @NotNull

    /* renamed from: ia */
    public String f29873ia = "";

    /* renamed from: ja */
    public HGVideosListAdapter f29874ja;

    /* renamed from: ka */
    public int f29875ka;

    /* compiled from: HGCollectionContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.collection.HGCollectionContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGCollectionContentFragment m13529a(@NotNull String pdId, @NotNull String navName, @NotNull String clsId) {
            Intrinsics.m3923c(pdId, "pdId");
            Intrinsics.m3923c(navName, "navName");
            Intrinsics.m3923c(clsId, "clsId");
            HGCollectionContentFragment hGCollectionContentFragment = new HGCollectionContentFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", pdId);
            bundle.putString("key_activity_param_2", navName);
            bundle.putString("key_activity_param_3", clsId);
            hGCollectionContentFragment.m38703m(bundle);
            return hGCollectionContentFragment;
        }
    }

    /* renamed from: a */
    public static final void m13533a(HGCollectionContentFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        View R = m38794R();
        View view = null;
        ((LinearLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.hg_bg));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        view.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        Bundle j = m38714j();
        if (j != null) {
            String string = j.getString("key_activity_param_1", "");
            Intrinsics.m3926b(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f29871ga = string;
            String string2 = j.getString("key_activity_param_2", "");
            Intrinsics.m3926b(string2, "getString(AppConst.KEY_ACTIVITY_PARAM_2, \"\")");
            this.f29872ha = string2;
            String string3 = j.getString("key_activity_param_3", "");
            Intrinsics.m3926b(string3, "getString(AppConst.KEY_ACTIVITY_PARAM_3, \"\")");
            this.f29873ia = string3;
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
        HGVideosListAdapter hGVideosListAdapter = this.f29874ja;
        if (hGVideosListAdapter != null) {
            return hGVideosListAdapter;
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
        this.f29874ja = new HGVideosListAdapter(this, R.layout.hg_index_video_item);
        HGVideosListAdapter hGVideosListAdapter = this.f29874ja;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31815c(true);
            HGVideosListAdapter hGVideosListAdapter2 = this.f29874ja;
            if (hGVideosListAdapter2 != null) {
                hGVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.i.a.g
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HGCollectionContentFragment.m13535a(HGCollectionContentFragment.this);
                    }
                });
                HGVideosListAdapter hGVideosListAdapter3 = this.f29874ja;
                if (hGVideosListAdapter3 != null) {
                    hGVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.i.a.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HGCollectionContentFragment.m13532a(HGCollectionContentFragment.this, baseQuickAdapter, view, i);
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
        ((ImageView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_back))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.i.a.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HGCollectionContentFragment.m13533a(HGCollectionContentFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title))).setText(this.f29872ha);
        View R3 = m38794R();
        ((TextView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_title))).setTextColor(m38807G().getColor(R.color.black));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setImageTintList(ColorStateList.valueOf(m38807G().getColor(R.color.black)));
    }

    /* renamed from: Wa */
    public final void m13539Wa() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
    }

    /* renamed from: Xa */
    public final void m13538Xa() {
        HGApi a = HGApi.f29856a.m13543a();
        if (a != null) {
            String str = this.f29873ia;
            final int i = this.f29875ka + 1;
            TreeMap params = new TreeMap();
            params.put("navId", this.f29871ga);
            params.put("navCls", str);
            params.put("pageNo", String.valueOf(i));
            params.put("pageSize", "20");
            HGUtil.m13463a(HGRequestType.HG_POST, "/module/movlist2", params);
            HGCollectionContentRequest hGCollectionContentRequest = new HGCollectionContentRequest(Integer.parseInt(this.f29871ga), Integer.parseInt(str), i, Integer.parseInt("20"));
            CompositeDisposable compositeDisposable = this.f29027ca;
            String str2 = this.f29871ga;
            String valueOf = String.valueOf(i);
            Intrinsics.m3926b(params, "params");
            compositeDisposable.mo5602b(a.m13547a(str2, str, valueOf, "20", params, hGCollectionContentRequest).m5665a(C1851e.f7907a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.i.a.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGCollectionContentFragment.m13534a(HGCollectionContentFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.i.a.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGCollectionContentFragment.m13530a(HGCollectionContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29875ka = 0;
        m13538Xa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final List m13536a(HGResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getData()) {
            boolean z = true;
            if (((HGVideo) obj).getMovPackageId() == 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13534a(HGCollectionContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13539Wa();
        HGVideosListAdapter hGVideosListAdapter = this$0.f29874ja;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13537a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13530a(HGCollectionContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13539Wa();
        HGVideosListAdapter hGVideosListAdapter = this$0.f29874ja;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31810h();
            HGVideosListAdapter hGVideosListAdapter2 = this$0.f29874ja;
            if (hGVideosListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hGVideosListAdapter2.m31943r(), false, 1, null);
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
    public final void m13537a(int i, List<HGVideo> list) {
        if (list.isEmpty()) {
            HGVideosListAdapter hGVideosListAdapter = this.f29874ja;
            if (hGVideosListAdapter != null) {
                hGVideosListAdapter.m31943r().m31810h();
                HGVideosListAdapter hGVideosListAdapter2 = this.f29874ja;
                if (hGVideosListAdapter2 != null) {
                    BaseLoadMoreModule.m31824a(hGVideosListAdapter2.m31943r(), false, 1, null);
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
                HGVideosListAdapter hGVideosListAdapter3 = this.f29874ja;
                if (hGVideosListAdapter3 != null) {
                    hGVideosListAdapter3.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                HGVideosListAdapter hGVideosListAdapter4 = this.f29874ja;
                if (hGVideosListAdapter4 != null) {
                    hGVideosListAdapter4.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29875ka = i;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.hg_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.i.a.b
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                HGCollectionContentFragment.m13531a(HGCollectionContentFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    /* renamed from: a */
    public static final void m13531a(HGCollectionContentFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13535a(HGCollectionContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13538Xa();
    }

    /* renamed from: a */
    public static final void m13532a(HGCollectionContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
        if (hGVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", Platform.HG_OFFICIAL.f31562va, ""), false, new Report.VideoTrackingModel(Platform.HG_OFFICIAL.f31561ua, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", this$0.f29872ha));
        }
    }
}
