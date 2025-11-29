package com.hex.wanshiwu.v2.nidongde.p357hg.videos;

import android.os.Bundle;
import android.view.View;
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
import com.hex.wanshiwu.v2.nidongde.p357hg.api.HGApi;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGResponse;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideosListRequest;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGRequestType;
import com.hex.wanshiwu.v2.nidongde.p357hg.util.HGUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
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
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p214i.p219e.C1881g;
import us.ljj.vip01.C5413R;

/* compiled from: HGVideosTabContentFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.videos.HGVideosTabContentFragment */
/* loaded from: classes2.dex */
public final class HGVideosTabContentFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29904fa = new Companion(null);

    /* renamed from: ga */
    public HGVideosListAdapter f29905ga;

    /* renamed from: ha */
    public int f29906ha;
    @NotNull

    /* renamed from: ia */
    public String f29907ia = "";
    @NotNull

    /* renamed from: ja */
    public String f29908ja = "";

    /* compiled from: HGVideosTabContentFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.videos.HGVideosTabContentFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HGVideosTabContentFragment m13452a(int i, @NotNull String name) {
            Intrinsics.m3923c(name, "name");
            HGVideosTabContentFragment hGVideosTabContentFragment = new HGVideosTabContentFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            bundle.putString("key_activity_param_2", name);
            hGVideosTabContentFragment.m38703m(bundle);
            return hGVideosTabContentFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f29907ia = String.valueOf(m38812Da().getInt("key_activity_param_1"));
        String string = m38812Da().getString("key_activity_param_2");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(KEY_ACTIVITY_PARAM_2)!!");
        this.f29908ja = string;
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
        HGVideosListAdapter hGVideosListAdapter = this.f29905ga;
        if (hGVideosListAdapter != null) {
            return hGVideosListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(4), (int) SizeUtil.m14510a(4));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29905ga = new HGVideosListAdapter(this, R.layout.hg_video_item);
        HGVideosListAdapter hGVideosListAdapter = this.f29905ga;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31815c(true);
            HGVideosListAdapter hGVideosListAdapter2 = this.f29905ga;
            if (hGVideosListAdapter2 != null) {
                hGVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.i.e.b
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HGVideosTabContentFragment.m13456a(HGVideosTabContentFragment.this);
                    }
                });
                HGVideosListAdapter hGVideosListAdapter3 = this.f29905ga;
                if (hGVideosListAdapter3 != null) {
                    hGVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.i.e.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HGVideosTabContentFragment.m13454a(HGVideosTabContentFragment.this, baseQuickAdapter, view, i);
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
    public final void m13460Va() {
        if (HGApi.f29856a.m13543a() != null) {
            final int i = this.f29906ha + 1;
            TreeMap params = new TreeMap();
            params.put("selectionType", "1");
            params.put("pageNo", String.valueOf(i));
            params.put("pageSize", "12");
            params.put("moduleId", this.f29907ia);
            HGUtil.m13463a(HGRequestType.HG_POST, "/home/movlist", params);
            HGVideosListRequest hGVideosListRequest = new HGVideosListRequest("1", String.valueOf(i), "12", this.f29907ia);
            CompositeDisposable compositeDisposable = this.f29027ca;
            HGApi a = HGApi.f29856a.m13543a();
            Intrinsics.m3934a(a);
            String valueOf = String.valueOf(i);
            String str = this.f29907ia;
            Intrinsics.m3926b(params, "params");
            compositeDisposable.mo5602b(a.m13546a("1", valueOf, "12", str, params, hGVideosListRequest).m5665a(C1881g.f7939a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.i.e.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGVideosTabContentFragment.m13455a(HGVideosTabContentFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.i.e.c
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HGVideosTabContentFragment.m13453a(HGVideosTabContentFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m13459Wa() {
        m13460Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.hg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29906ha = 0;
        m13460Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m13456a(HGVideosTabContentFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13459Wa();
    }

    /* renamed from: a */
    public static final void m13454a(HGVideosTabContentFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HGVideo hGVideo = obj instanceof HGVideo ? (HGVideo) obj : null;
        if (hGVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hGVideo.getId()), hGVideo.getMovName(), hGVideo.getCover(), "", Platform.HG_OFFICIAL.f31562va, ""), false, new Report.VideoTrackingModel(Platform.HG_OFFICIAL.f31561ua, hGVideo.getMovName(), hGVideo.getCover(), String.valueOf(hGVideo.getId()), "", this$0.f29908ja));
        }
    }

    /* renamed from: a */
    public static final List m13457a(HGResponse it) {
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
    public static final void m13455a(HGVideosTabContentFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HGVideosListAdapter hGVideosListAdapter = this$0.f29905ga;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13458a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13453a(HGVideosTabContentFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HGVideosListAdapter hGVideosListAdapter = this$0.f29905ga;
        if (hGVideosListAdapter != null) {
            hGVideosListAdapter.m31943r().m31810h();
            HGVideosListAdapter hGVideosListAdapter2 = this$0.f29905ga;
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
    public final void m13458a(int i, List<HGVideo> list) {
        if (i == 1) {
            HGVideosListAdapter hGVideosListAdapter = this.f29905ga;
            if (hGVideosListAdapter != null) {
                hGVideosListAdapter.m31976b(list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            HGVideosListAdapter hGVideosListAdapter2 = this.f29905ga;
            if (hGVideosListAdapter2 != null) {
                hGVideosListAdapter2.m31986a((Collection) list);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        }
        this.f29906ha = i;
    }
}
