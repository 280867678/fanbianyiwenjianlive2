package com.hex.wanshiwu.v2.nidongde.p358kh.redian;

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
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCollectionContentResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHVideosListAdapter;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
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
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p235h.C1971b;
import us.ljj.vip01.C5413R;

/* compiled from: KHReDianListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.redian.KHReDianListFragment */
/* loaded from: classes2.dex */
public final class KHReDianListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f30135fa = new Companion(null);

    /* renamed from: ga */
    public KHVideosListAdapter f30136ga;

    /* renamed from: ha */
    public int f30137ha;
    @NotNull

    /* renamed from: ia */
    public final SimpleDateFormat f30138ia = new SimpleDateFormat("yyyy-MM-dd");

    /* compiled from: KHReDianListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.redian.KHReDianListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHReDianListFragment m13119a() {
            return new KHReDianListFragment();
        }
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
        KHVideosListAdapter kHVideosListAdapter = this.f30136ga;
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
        return new VerticalLinearLayoutSpaceItemDecoration((int) SizeUtil.m14510a(8), (int) SizeUtil.m14510a(8), (int) SizeUtil.m14511a(6.0f));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f30136ga = new KHVideosListAdapter(this, R.layout.kh_re_dian_video_item);
        KHVideosListAdapter kHVideosListAdapter = this.f30136ga;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31815c(true);
            KHVideosListAdapter kHVideosListAdapter2 = this.f30136ga;
            if (kHVideosListAdapter2 != null) {
                kHVideosListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.l.h.c
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        KHReDianListFragment.m13123a(KHReDianListFragment.this);
                    }
                });
                KHVideosListAdapter kHVideosListAdapter3 = this.f30136ga;
                if (kHVideosListAdapter3 != null) {
                    kHVideosListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.h.d
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            KHReDianListFragment.m13121a(KHReDianListFragment.this, baseQuickAdapter, view, i);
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

    /* renamed from: Va */
    public final void m13127Va() {
        if (KHApi.f29992a.m13265a() != null) {
            final int i = this.f30137ha + 1;
            Map<String, String> headers = KHUtil.m13048c();
            TreeMap treeMap = new TreeMap();
            treeMap.put("pageIndex", String.valueOf(i));
            treeMap.put("pageSize", "12");
            String format = this.f30138ia.format(new Date());
            Intrinsics.m3926b(format, "dataFormat.format(Date())");
            treeMap.put("recommendTime", format);
            KHCommonRequest a = KHUtil.m13050a(treeMap);
            Intrinsics.m3934a(a);
            Intrinsics.m3926b(a, "buildRequestParams(extraParam)!!");
            CompositeDisposable compositeDisposable = this.f29027ca;
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            compositeDisposable.mo5602b(a2.m13267k(headers, a).m5665a(C1971b.f8038a).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.h.e
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHReDianListFragment.m13122a(KHReDianListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.l.h.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHReDianListFragment.m13120a(KHReDianListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m13126Wa() {
        m13127Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f30137ha = 0;
        m13127Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
        refreshLayout.setBackgroundColor(m38807G().getColor(R.color.kh_bg));
    }

    /* renamed from: a */
    public static final void m13123a(KHReDianListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13126Wa();
    }

    /* renamed from: a */
    public static final void m13121a(KHReDianListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHVideo kHVideo = obj instanceof KHVideo ? (KHVideo) obj : null;
        if (kHVideo != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", Platform.KH.f31562va, ""), false, new Report.VideoTrackingModel(Platform.KH.f31561ua, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", "热点"));
        }
    }

    /* renamed from: a */
    public static final List m13124a(KHResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((KHCollectionContentResponse) it.getData()).getRecords();
    }

    /* renamed from: a */
    public static final void m13122a(KHReDianListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KHVideosListAdapter kHVideosListAdapter = this$0.f30136ga;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13125a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13120a(KHReDianListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        KHVideosListAdapter kHVideosListAdapter = this$0.f30136ga;
        if (kHVideosListAdapter != null) {
            kHVideosListAdapter.m31943r().m31810h();
            KHVideosListAdapter kHVideosListAdapter2 = this$0.f30136ga;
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
    public final void m13125a(int i, List<KHVideo> list) {
        if (list.isEmpty()) {
            KHVideosListAdapter kHVideosListAdapter = this.f30136ga;
            if (kHVideosListAdapter != null) {
                BaseLoadMoreModule.m31824a(kHVideosListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                KHVideosListAdapter kHVideosListAdapter2 = this.f30136ga;
                if (kHVideosListAdapter2 != null) {
                    kHVideosListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                KHVideosListAdapter kHVideosListAdapter3 = this.f30136ga;
                if (kHVideosListAdapter3 != null) {
                    kHVideosListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f30137ha = i;
        }
    }
}
