package com.hex.wanshiwu.v2.nidongde.p358kh.index;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.fanchen.imovie.entity.Video;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.main.view.Menu;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHChannel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHResponse;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.collection.KHCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.label.KHLabelsActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.p360pd.KHPDActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.tencent.smtt.sdk.TbsListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p227l.p230c.C1941f;
import us.ljj.vip01.C5413R;

/* compiled from: KHIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.index.KHIndexFragment */
/* loaded from: classes2.dex */
public final class KHIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30028ea = new Companion(null);
    @NotNull

    /* renamed from: fa */
    public final KHIndexAdapter f30029fa = new KHIndexAdapter(this, R.layout.kh_list_item_header, R.layout.kh_video_item);
    @NotNull

    /* renamed from: ga */
    public final Map<String, String> f30030ga = new LinkedHashMap();

    /* compiled from: KHIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.index.KHIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final KHIndexFragment m13215a() {
            return new KHIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m13224a(KHIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13228Sa();
    }

    /* renamed from: b */
    public static final void m13219b(KHIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHChannel kHChannel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof KHChannel) {
                kHChannel = (KHChannel) c;
            }
            if (kHChannel != null) {
                KHCollectionActivity.Companion companion = KHCollectionActivity.Companion;
                FragmentActivity Ca = this$0.m38814Ca();
                Intrinsics.m3926b(Ca, "requireActivity()");
                this$0.m38757b(companion.m13258a(Ca, Intrinsics.m3933a((Object) kHChannel.getFlag(), (Object) "3") ? kHChannel.getModuleId() : kHChannel.getChannelId(), kHChannel.getName(), Intrinsics.m3933a((Object) kHChannel.getFlag(), (Object) "3") ? 6 : 0));
            }
        }
    }

    /* renamed from: c */
    public static final void m13218c(KHIndexFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KHPDActivity.Companion companion = KHPDActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13174a(Ca, "人物", 3));
    }

    /* renamed from: d */
    public static final void m13217d(KHIndexFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KHPDActivity.Companion companion = KHPDActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13174a(Ca, "合集", 4));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.kh_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13229Ra();
        m13232Oa();
        m13231Pa();
        m13230Qa();
        m13216n(true);
    }

    /* renamed from: Na */
    public final void m13233Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m13232Oa() {
        View R = m38794R();
        View view = null;
        ((Menu) (R == null ? null : R.findViewById(C5413R.C5417id.kh_top_zq))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.c.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHIndexFragment.m13227a(KHIndexFragment.this, view2);
            }
        });
        View R2 = m38794R();
        ((Menu) (R2 == null ? null : R2.findViewById(C5413R.C5417id.kh_top_pd))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.c.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHIndexFragment.m13220b(KHIndexFragment.this, view2);
            }
        });
        View R3 = m38794R();
        ((Menu) (R3 == null ? null : R3.findViewById(C5413R.C5417id.kh_top_rw))).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHIndexFragment.m13218c(KHIndexFragment.this, view2);
            }
        });
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.kh_top_hj);
        }
        ((Menu) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.l.c.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KHIndexFragment.m13217d(KHIndexFragment.this, view2);
            }
        });
    }

    /* renamed from: Pa */
    public final void m13231Pa() {
        this.f30029fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.l.c.j
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                KHIndexFragment.m13226a(KHIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f30029fa.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.l.c.g
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                KHIndexFragment.m13219b(KHIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Qa */
    public final void m13230Qa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(6.0f, 0.0f, 6.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f30029fa);
    }

    /* renamed from: Ra */
    public final void m13229Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.l.c.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                KHIndexFragment.m13224a(KHIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m13228Sa() {
        if (KHApi.f29992a.m13265a() != null) {
            Map<String, String> headers = KHUtil.m13048c();
            KHCommonRequest a = KHUtil.m13050a((Map<String, Object>) null);
            CompositeDisposable compositeDisposable = this.f29027ca;
            KHApi a2 = KHApi.f29992a.m13265a();
            Intrinsics.m3934a(a2);
            Intrinsics.m3926b(headers, "headers");
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a2.m13266l(headers, a).m5665a(new Function() { // from class: c.c.a.g.c.l.c.h
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return KHIndexFragment.m13225a(KHIndexFragment.this, (KHResponse) obj);
                }
            }).m5660b(Schedulers.m4529b()).m5670a(AndroidSchedulers.m5648a()).m5666a(new Consumer() { // from class: c.c.a.g.c.l.c.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    KHIndexFragment.m13223a(KHIndexFragment.this, (List) obj);
                }
            }, C1941f.f8006a));
        }
    }

    /* renamed from: n */
    public final void m13216n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
        }
        m13228Sa();
    }

    /* renamed from: a */
    public static final void m13226a(KHIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        KHVideo kHVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof KHVideo) {
                kHVideo = (KHVideo) c;
            }
            if (kHVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(kHVideo.getId(), kHVideo.getTitle(), kHVideo.getCover(), "", Platform.KH.f31562va, ""), false, new Report.VideoTrackingModel(Platform.KH.f31561ua, kHVideo.getTitle(), kHVideo.getCover(), kHVideo.getId(), "", this$0.f30030ga.get(kHVideo.getId())));
            }
        }
    }

    /* renamed from: b */
    public static final void m13220b(KHIndexFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KHPDActivity.Companion companion = KHPDActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13174a(Ca, "频道", 2));
    }

    /* renamed from: a */
    public static final List m13225a(KHIndexFragment this$0, KHResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f30030ga.clear();
        ArrayList arrayList = new ArrayList();
        for (KHChannel kHChannel : (List) it.getData()) {
            arrayList.add(new CommonIndexSectionModel(true, kHChannel));
            for (KHVideo kHVideo : kHChannel.getPList()) {
                arrayList.add(new CommonIndexSectionModel(false, kHVideo));
                this$0.f30030ga.put(kHVideo.getId(), kHChannel.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13223a(KHIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13221a(it);
    }

    /* renamed from: a */
    public static final void m13222a(Throwable th) {
        ToastUtil.m8893a("获取数据失败,请稍后重试");
    }

    /* renamed from: a */
    public final void m13221a(List<CommonIndexSectionModel> list) {
        m13233Na();
        this.f30029fa.m31976b(list);
    }

    /* renamed from: a */
    public static final void m13227a(KHIndexFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        KHLabelsActivity.Companion companion = KHLabelsActivity.Companion;
        FragmentActivity Ca = this$0.m38814Ca();
        Intrinsics.m3926b(Ca, "requireActivity()");
        this$0.m38757b(companion.m13190a(Ca, 1));
    }
}
