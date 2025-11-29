package com.hex.wanshiwu.v2.nidongde.hongxing.tuijian;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveModel;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p220j.p225e.C1913d;
import us.ljj.vip01.C5413R;

/* compiled from: HXLiveListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXLiveListFragment */
/* loaded from: classes2.dex */
public final class HXLiveListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29960fa = new Companion(null);

    /* renamed from: ga */
    public HXLiveListAdapter f29961ga;

    /* renamed from: ha */
    public int f29962ha;

    /* compiled from: HXLiveListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXLiveListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXLiveListFragment m13320a() {
            return new HXLiveListFragment();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Na */
    public RecyclerView.LayoutManager mo9176Na() {
        return new GridLayoutManager(m38810Ea(), PadUtil.m8918a(m38810Ea()) ? 4 : 2);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Oa */
    public Object mo9175Oa() {
        HXLiveListAdapter hXLiveListAdapter = this.f29961ga;
        if (hXLiveListAdapter != null) {
            return hXLiveListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @NotNull
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        return new GridSpacingItemDecoration((int) SizeUtil.m14511a(8.0f), false, 0, 0, 8, null);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29961ga = new HXLiveListAdapter(this, R.layout.hx_live_video_item);
        HXLiveListAdapter hXLiveListAdapter = this.f29961ga;
        if (hXLiveListAdapter != null) {
            hXLiveListAdapter.m31943r().m31815c(true);
            HXLiveListAdapter hXLiveListAdapter2 = this.f29961ga;
            if (hXLiveListAdapter2 != null) {
                hXLiveListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.j.e.k
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HXLiveListFragment.m13324a(HXLiveListFragment.this);
                    }
                });
                HXLiveListAdapter hXLiveListAdapter3 = this.f29961ga;
                if (hXLiveListAdapter3 != null) {
                    hXLiveListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.e.e
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HXLiveListFragment.m13322a(HXLiveListFragment.this, baseQuickAdapter, view, i);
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
    public final void m13328Va() {
        if (HXApi.f29912a.m13434a() != null) {
            final int i = this.f29962ha + 1;
            HXLiveRequest hXLiveRequest = new HXLiveRequest(String.valueOf(i), null, null, 6, null);
            CompositeDisposable compositeDisposable = this.f29027ca;
            HXApi a = HXApi.f29912a.m13434a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13438a(hXLiveRequest).m5687b(C1913d.f7974a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.j.e.h
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXLiveListFragment.m13323a(HXLiveListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.j.e.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXLiveListFragment.m13321a(HXLiveListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Wa */
    public final void m13327Wa() {
        m13328Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9288a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3923c(recyclerView, "recyclerView");
        recyclerView.setBackgroundColor(m38807G().getColor(R.color.xj_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: n */
    public void mo9159n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        this.f29962ha = 0;
        m13328Va();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m13324a(HXLiveListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13327Wa();
    }

    /* renamed from: a */
    public static final void m13322a(HXLiveListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HXLiveModel hXLiveModel = obj instanceof HXLiveModel ? (HXLiveModel) obj : null;
        if (hXLiveModel != null) {
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(HXUtil.f29978a.m13294a(hXLiveModel), hXLiveModel.getTitle(), hXLiveModel.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.Hong_Xing_Shi_Pin.f31561ua, hXLiveModel.getTitle(), hXLiveModel.getThumb(), HXUtil.f29978a.m13294a(hXLiveModel), "", "直播"));
        }
    }

    /* renamed from: a */
    public static final List m13325a(HXResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((HXLiveResponse) it.getData()).getLists();
    }

    /* renamed from: a */
    public static final void m13323a(HXLiveListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HXLiveListAdapter hXLiveListAdapter = this$0.f29961ga;
        if (hXLiveListAdapter != null) {
            hXLiveListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13326a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13321a(HXLiveListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HXLiveListAdapter hXLiveListAdapter = this$0.f29961ga;
        if (hXLiveListAdapter != null) {
            hXLiveListAdapter.m31943r().m31810h();
            HXLiveListAdapter hXLiveListAdapter2 = this$0.f29961ga;
            if (hXLiveListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hXLiveListAdapter2.m31943r(), false, 1, null);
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
    public final void m13326a(int i, List<HXLiveModel> list) {
        if (list.isEmpty()) {
            HXLiveListAdapter hXLiveListAdapter = this.f29961ga;
            if (hXLiveListAdapter != null) {
                BaseLoadMoreModule.m31824a(hXLiveListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                HXLiveListAdapter hXLiveListAdapter2 = this.f29961ga;
                if (hXLiveListAdapter2 != null) {
                    hXLiveListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                HXLiveListAdapter hXLiveListAdapter3 = this.f29961ga;
                if (hXLiveListAdapter3 != null) {
                    hXLiveListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29962ha = i;
        }
    }
}
