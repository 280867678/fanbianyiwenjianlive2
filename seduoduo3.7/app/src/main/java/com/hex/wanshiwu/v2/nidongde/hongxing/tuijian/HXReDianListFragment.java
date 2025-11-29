package com.hex.wanshiwu.v2.nidongde.hongxing.tuijian;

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
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.AbsNiDongDeSingleListFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotRequest;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHotResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration;
import com.hex.wanshiwu.v2.widget.VerticalLinearLayoutSpaceItemDecoration;
import com.hjq.toast.ToastUtils;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013c.p059c.p060a.p072g.p077c.p220j.p225e.C1910a;
import us.ljj.vip01.C5413R;

/* compiled from: HXReDianListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXReDianListFragment */
/* loaded from: classes2.dex */
public final class HXReDianListFragment extends AbsNiDongDeSingleListFragment {
    @NotNull

    /* renamed from: fa */
    public static final Companion f29964fa = new Companion(null);

    /* renamed from: ga */
    public HXReDianListAdapter f29965ga;

    /* renamed from: ha */
    public int f29966ha;

    /* renamed from: ia */
    public int f29967ia = 2;

    /* compiled from: HXReDianListFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXReDianListFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXReDianListFragment m13309a(int i) {
            HXReDianListFragment hXReDianListFragment = new HXReDianListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_1", i);
            hXReDianListFragment.m38703m(bundle);
            return hXReDianListFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        this.f29967ia = m38812Da().getInt("key_activity_param_1");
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
        HXReDianListAdapter hXReDianListAdapter = this.f29965ga;
        if (hXReDianListAdapter != null) {
            return hXReDianListAdapter;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    @Nullable
    /* renamed from: Pa */
    public RecyclerView.ItemDecoration mo9174Pa() {
        if (PadUtil.m8918a(m38810Ea())) {
            return new GridSpacingItemDecoration((int) SizeUtil.m14510a(8), false, 0, 0, 14, null);
        }
        return new VerticalLinearLayoutSpaceItemDecoration(0, 0, (int) SizeUtil.m14511a(8.0f));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: Qa */
    public void mo9173Qa() {
        this.f29965ga = new HXReDianListAdapter(this, R.layout.xj_video_item);
        HXReDianListAdapter hXReDianListAdapter = this.f29965ga;
        if (hXReDianListAdapter != null) {
            hXReDianListAdapter.m31943r().m31815c(true);
            HXReDianListAdapter hXReDianListAdapter2 = this.f29965ga;
            if (hXReDianListAdapter2 != null) {
                hXReDianListAdapter2.m31943r().m31828a(new OnLoadMoreListener() { // from class: c.c.a.g.c.j.e.f
                    @Override // com.chad.library.adapter.base.listener.OnLoadMoreListener
                    /* renamed from: a */
                    public final void mo10726a() {
                        HXReDianListFragment.m13313a(HXReDianListFragment.this);
                    }
                });
                HXReDianListAdapter hXReDianListAdapter3 = this.f29965ga;
                if (hXReDianListAdapter3 != null) {
                    hXReDianListAdapter3.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.e.c
                        @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                        /* renamed from: a */
                        public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                            HXReDianListFragment.m13311a(HXReDianListFragment.this, baseQuickAdapter, view, i);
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
    public final String m13318Va() {
        int i = this.f29967ia;
        return i != 0 ? i != 1 ? "最新" : "热点" : "推荐";
    }

    /* renamed from: Wa */
    public final void m13317Wa() {
        if (HXApi.f29912a.m13434a() != null) {
            final int i = this.f29966ha + 1;
            HXHotRequest hXHotRequest = new HXHotRequest(String.valueOf(i), null, null, 6, null);
            CompositeDisposable compositeDisposable = this.f29027ca;
            HXApi a = HXApi.f29912a.m13434a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13439a(hXHotRequest).m5687b(C1910a.f7971a).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.j.e.j
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXReDianListFragment.m13312a(HXReDianListFragment.this, i, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.j.e.i
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXReDianListFragment.m13310a(HXReDianListFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: Xa */
    public final void m13316Xa() {
        m13317Wa();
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
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8548a(1500, 300, 1.0f, true);
        }
        this.f29966ha = 0;
        m13317Wa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsNiDongDeSingleListFragment
    /* renamed from: a */
    public void mo9164a(@NotNull SmartRefreshLayout refreshLayout) {
        Intrinsics.m3923c(refreshLayout, "refreshLayout");
        refreshLayout.m8541a(new ClassicsHeader(m38810Ea()));
    }

    /* renamed from: a */
    public static final void m13313a(HXReDianListFragment this$0) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m13316Xa();
    }

    /* renamed from: a */
    public static final void m13311a(HXReDianListFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HXVideo hXVideo = obj instanceof HXVideo ? (HXVideo) obj : null;
        if (hXVideo != null) {
            Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(Platform.Hong_Xing_Shi_Pin.f31561ua, hXVideo.getTitle(), hXVideo.getThumb(), String.valueOf(hXVideo.getId()), "", this$0.m13318Va());
            String b = RandomKeywords.m14654b();
            List<String> video_tag = hXVideo.getVideo_tag();
            VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, (video_tag == null || (str = (String) _Collections.m4186e((List<? extends Object>) video_tag)) == null) ? b : str), false, videoTrackingModel);
        }
    }

    /* renamed from: a */
    public static final List m13314a(HXResponse it) {
        Intrinsics.m3923c(it, "it");
        return ((HXHotResponse) it.getData()).getLists();
    }

    /* renamed from: a */
    public static final void m13312a(HXReDianListFragment this$0, int i, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HXReDianListAdapter hXReDianListAdapter = this$0.f29965ga;
        if (hXReDianListAdapter != null) {
            hXReDianListAdapter.m31943r().m31810h();
            Intrinsics.m3926b(it, "it");
            this$0.m13315a(i, it);
            return;
        }
        Intrinsics.m3918f("adapter");
        throw null;
    }

    /* renamed from: a */
    public static final void m13310a(HXReDianListFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        View R = this$0.m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        HXReDianListAdapter hXReDianListAdapter = this$0.f29965ga;
        if (hXReDianListAdapter != null) {
            hXReDianListAdapter.m31943r().m31810h();
            HXReDianListAdapter hXReDianListAdapter2 = this$0.f29965ga;
            if (hXReDianListAdapter2 != null) {
                BaseLoadMoreModule.m31824a(hXReDianListAdapter2.m31943r(), false, 1, null);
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
    public final void m13315a(int i, List<HXVideo> list) {
        if (list.isEmpty()) {
            HXReDianListAdapter hXReDianListAdapter = this.f29965ga;
            if (hXReDianListAdapter != null) {
                BaseLoadMoreModule.m31824a(hXReDianListAdapter.m31943r(), false, 1, null);
            } else {
                Intrinsics.m3918f("adapter");
                throw null;
            }
        } else {
            if (i == 1) {
                HXReDianListAdapter hXReDianListAdapter2 = this.f29965ga;
                if (hXReDianListAdapter2 != null) {
                    hXReDianListAdapter2.m31976b(list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            } else {
                HXReDianListAdapter hXReDianListAdapter3 = this.f29965ga;
                if (hXReDianListAdapter3 != null) {
                    hXReDianListAdapter3.m31986a((Collection) list);
                } else {
                    Intrinsics.m3918f("adapter");
                    throw null;
                }
            }
            this.f29966ha = i;
        }
    }
}
