package com.hex.wanshiwu.v2.nidongde.bale.tuijian;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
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
import com.hex.wanshiwu.v2.nidongde.bale.api.BLApi;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideoListResponse;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p195c.p199d.C1770c;
import us.ljj.vip01.C5413R;

/* compiled from: BLTuiJianVideosFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianVideosFragment */
/* loaded from: classes2.dex */
public final class BLTuiJianVideosFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29516fa = new Companion(null);

    /* renamed from: ga */
    public int f29517ga;
    @NotNull

    /* renamed from: ha */
    public String f29518ha = "";
    @NotNull

    /* renamed from: ia */
    public String f29519ia = "";

    /* renamed from: ja */
    public BLTuiJianListAdapter f29520ja;

    /* compiled from: BLTuiJianVideosFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianVideosFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final BLTuiJianVideosFragment m13964a(@NotNull String title, @NotNull String path) {
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(path, "path");
            BLTuiJianVideosFragment bLTuiJianVideosFragment = new BLTuiJianVideosFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VIDEOS_PATH_KEY", path);
            bundle.putString("VIDEOS_CATEGORY_TITLE_KEY", title);
            bLTuiJianVideosFragment.m38703m(bundle);
            return bLTuiJianVideosFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment, com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_videos_list;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        String string = m38812Da().getString("VIDEOS_PATH_KEY");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(VIDEOS_PATH_KEY)!!");
        this.f29518ha = string;
        String string2 = m38812Da().getString("VIDEOS_CATEGORY_TITLE_KEY");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(VIDEOS_CATEGORY_TITLE_KEY)!!");
        this.f29519ia = string2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        if (PadUtil.m8918a(m38810Ea())) {
            return new GridLayoutManager(m38810Ea(), 2);
        }
        return new LinearLayoutManager(m38810Ea());
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        BLTuiJianListAdapter bLTuiJianListAdapter = this.f29520ja;
        if (bLTuiJianListAdapter != null) {
            return bLTuiJianListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        if (PadUtil.m8918a(m38810Ea())) {
            return new GridSpacingItemDecoration((int) SizeUtil.m14510a(8), false, 0, 0, 14, null);
        }
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(16), 0, 4, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29520ja = new BLTuiJianListAdapter(this, R.layout.bl_tui_jian_video_item);
        BLTuiJianListAdapter bLTuiJianListAdapter = this.f29520ja;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31815c(true);
            BLTuiJianListAdapter bLTuiJianListAdapter2 = this.f29520ja;
            if (bLTuiJianListAdapter2 != null) {
                bLTuiJianListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.c.d.a
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        BLTuiJianVideosFragment.m13969a(BLTuiJianVideosFragment.this);
                    }
                });
                BLTuiJianListAdapter bLTuiJianListAdapter3 = this.f29520ja;
                if (bLTuiJianListAdapter3 != null) {
                    bLTuiJianListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.c.d.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            BLTuiJianVideosFragment.m13967a(BLTuiJianVideosFragment.this, baseQuickAdapter, view, i);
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
    /* renamed from: Ua */
    public boolean mo9172Ua() {
        return true;
    }

    /* renamed from: Va */
    public final void m13972Va() {
        if (BLApi.f29470a.m14062a() != null) {
            final int i = this.f29517ga + 1;
            CompositeDisposable compositeDisposable = this.f29027ca;
            BLApi a = BLApi.f29470a.m14062a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14064b(this.f29518ha, i).m5687b(C1770c.f7814a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.c.d.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLTuiJianVideosFragment.m13968a(BLTuiJianVideosFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.c.d.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    BLTuiJianVideosFragment.m13965a(BLTuiJianVideosFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        super.mo9288a(recyclerView);
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29517ga = 0;
        m13972Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        ClassicsHeader classicsHeader = new ClassicsHeader(m38810Ea());
        classicsHeader.m8580d(R.color.bl_bg);
        refreshLayout.m8541a(classicsHeader);
        refreshLayout.m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.c.d.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout2) {
                BLTuiJianVideosFragment.m13966a(BLTuiJianVideosFragment.this, refreshLayout2);
            }
        });
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.bl_bg));
    }

    /* renamed from: a */
    public static final void m13966a(BLTuiJianVideosFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.mo9159n(false);
    }

    /* renamed from: a */
    public static final void m13969a(BLTuiJianVideosFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13972Va();
    }

    /* renamed from: a */
    public static final void m13967a(BLTuiJianVideosFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        BLVideo bLVideo = obj instanceof BLVideo ? (BLVideo) obj : null;
        if (bLVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(bLVideo.getId()), bLVideo.getTitle(), bLVideo.getImage(), "", Platform.Bala.f31562va, ""), false, new Report.VideoTrackingModel(Platform.Bala.f31561ua, bLVideo.getTitle(), bLVideo.getImage(), String.valueOf(bLVideo.getId()), "", this$0.f29519ia));
        }
    }

    /* renamed from: a */
    public static final List m13970a(BLResponse it) {
        Intrinsics.m3923c(it, "it");
        List<BLVideo> data = ((BLVideoListResponse) it.getResult()).getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (!((BLVideo) obj).isAd()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13968a(BLTuiJianVideosFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        BLTuiJianListAdapter bLTuiJianListAdapter = this$0.f29520ja;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13971a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13965a(BLTuiJianVideosFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        BLTuiJianListAdapter bLTuiJianListAdapter = this$0.f29520ja;
        if (bLTuiJianListAdapter != null) {
            bLTuiJianListAdapter.m31943r().m31810h();
            BLTuiJianListAdapter bLTuiJianListAdapter2 = this$0.f29520ja;
            if (bLTuiJianListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(bLTuiJianListAdapter2.m31943r(), false, 1, null);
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
    public final void m13971a(int i, List<BLVideo> list) {
        if (list.isEmpty()) {
            BLTuiJianListAdapter bLTuiJianListAdapter = this.f29520ja;
            if (bLTuiJianListAdapter != null) {
                BaseLoadMoreModule.m31824a(bLTuiJianListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                BLTuiJianListAdapter bLTuiJianListAdapter2 = this.f29520ja;
                if (bLTuiJianListAdapter2 != null) {
                    bLTuiJianListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                BLTuiJianListAdapter bLTuiJianListAdapter3 = this.f29520ja;
                if (bLTuiJianListAdapter3 != null) {
                    bLTuiJianListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29517ga = i;
        }
    }
}
