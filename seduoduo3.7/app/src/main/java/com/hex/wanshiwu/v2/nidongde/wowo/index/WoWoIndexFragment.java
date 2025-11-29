package com.hex.wanshiwu.v2.nidongde.wowo.index;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.util.SystemUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.reflect.TypeToken;
import com.hex.entity.Banner;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.wowo.api.WoWoApi;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoClassifyCollectionContent;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoIndexData;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoVideo;
import com.hex.wanshiwu.v2.nidongde.wowo.main.WoWoChangeToCategoryEvent;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import com.jude.rollviewpager.RollPagerView;
import com.scwang.smart.refresh.header.ClassicsHeader;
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
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p109H.p111b.C1237a;
import p013c.p059c.p060a.p072g.p077c.p109H.p111b.C1239c;
import us.ljj.vip01.C5413R;

/* compiled from: WoWoIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment */
/* loaded from: classes2.dex */
public final class WoWoIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31633ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f31635ga;
    @NotNull

    /* renamed from: fa */
    public final WoWoIndexAdapter f31634fa = new WoWoIndexAdapter(this, R.layout.xj_index_item_header, R.layout.wowo_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f31636ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ia */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f31637ia = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment$listener$1
        @Override // com.jude.rollviewpager.OnItemClickListener
        /* renamed from: a */
        public void mo8697a(int i) {
        }

        @Override // com.hex.wanshiwu.base.BaseViewPagerAdapter.OnAutoViewPagerItemClickListener
        /* renamed from: a */
        public void mo9086a(int i, @NotNull Object o) {
            Intrinsics.m3923c(o, "o");
            Banner banner = (Banner) o;
            String url = banner.href;
            Intrinsics.m3926b(url, "url");
            int length = url.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.m3936a(url.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (!Intrinsics.m3933a((Object) url.subSequence(i2, length + 1).toString(), (Object) "")) {
                if (banner.linktype == 2) {
                    SystemUtil.m31506a(WoWoIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(WoWoIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: WoWoIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WoWoIndexFragment m10579a() {
            return new WoWoIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m10584a(WoWoIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10589Sa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10590Ra();
        m10593Oa();
        m10592Pa();
        m10591Qa();
        m10580n(true);
    }

    /* renamed from: Na */
    public final void m10594Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m10593Oa() {
        View R = m38794R();
        View view = null;
        ((AppBarLayout) (R == null ? null : R.findViewById(C5413R.C5417id.app_bar))).setBackgroundResource(R.color.comm_background_color);
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f31637ia;
                this.f31635ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f31638g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f31638g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view2, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view2, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = WoWoIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view2, o.icon);
                            return;
                        }
                        FragmentActivity e3 = WoWoIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view2, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f31635ga;
                if (baseViewPagerAdapter != null) {
                    View R2 = m38794R();
                    if (R2 != null) {
                        view = R2.findViewById(C5413R.C5417id.adContainer);
                    }
                    baseViewPagerAdapter.m14968a((RollPagerView) view);
                    return;
                }
                Intrinsics.m3918f("adAdapter");
                throw null;
            }
        }
    }

    /* renamed from: Pa */
    public final void m10592Pa() {
        this.f31634fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.H.b.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WoWoIndexFragment.m10586a(WoWoIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31634fa.m31993a(C1237a.f7229a);
    }

    /* renamed from: Qa */
    public final void m10591Qa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setBackgroundResource(R.color.comm_background_color);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f31634fa);
    }

    /* renamed from: Ra */
    public final void m10590Ra() {
        View R = m38794R();
        View view = null;
        ((ClassicsHeader) (R == null ? null : R.findViewById(C5413R.C5417id.refreshHeader))).m8580d(R.color.white);
        View R2 = m38794R();
        ((ClassicsHeader) (R2 == null ? null : R2.findViewById(C5413R.C5417id.refreshHeader))).m8582b(R.color.black);
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.swipe_refresh_layout);
        }
        ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.H.b.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                WoWoIndexFragment.m10584a(WoWoIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m10589Sa() {
        if (WoWoApi.f31612a.m10629a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            WoWoApi a = WoWoApi.f31612a.m10629a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10631a().m5687b(C1239c.f7231a).m5687b(new Function() { // from class: c.c.a.g.c.H.b.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return WoWoIndexFragment.m10585a(WoWoIndexFragment.this, (WoWoIndexData) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5700a(new Consumer() { // from class: c.c.a.g.c.H.b.g
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WoWoIndexFragment.m10582a(WoWoIndexFragment.this, (List) obj);
                }
            }, new Consumer() { // from class: c.c.a.g.c.H.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    WoWoIndexFragment.m10583a(WoWoIndexFragment.this, (Throwable) obj);
                }
            }));
        }
    }

    /* renamed from: n */
    public final void m10580n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
        }
        m10589Sa();
    }

    /* renamed from: a */
    public static final void m10586a(WoWoIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        WoWoVideo woWoVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof WoWoVideo) {
                woWoVideo = (WoWoVideo) c;
            }
            if (woWoVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(woWoVideo.getId()), woWoVideo.getVideoName(), woWoVideo.getVideoCover(), "", Platform.WO_WO_SHE_QU.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.WO_WO_SHE_QU.f31561ua, woWoVideo.getVideoName(), woWoVideo.getVideoCover(), String.valueOf(woWoVideo.getId()), "", this$0.f31636ha.get(Integer.valueOf(woWoVideo.getId()))));
            }
        }
    }

    /* renamed from: a */
    public static final void m10588a(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            EventBus.m420a().m418a(new WoWoChangeToCategoryEvent());
        }
    }

    /* renamed from: a */
    public static final WoWoIndexData m10587a(WoWoHomeIndexResponse it) {
        Intrinsics.m3923c(it, "it");
        return it.getData();
    }

    /* renamed from: a */
    public static final List m10585a(WoWoIndexFragment this$0, WoWoIndexData it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31636ha.clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommonIndexSectionModel(true, "最新片源"));
        for (WoWoVideo woWoVideo : it.getNewVideoList()) {
            arrayList.add(new CommonIndexSectionModel(false, woWoVideo));
            this$0.f31636ha.put(Integer.valueOf(woWoVideo.getId()), "最新片源");
        }
        arrayList.add(new CommonIndexSectionModel(true, "重磅热播"));
        for (WoWoVideo woWoVideo2 : it.getMostVideoList()) {
            arrayList.add(new CommonIndexSectionModel(false, woWoVideo2));
            this$0.f31636ha.put(Integer.valueOf(woWoVideo2.getId()), "重磅热播");
        }
        for (WoWoClassifyCollectionContent woWoClassifyCollectionContent : it.getClassifyListCollect()) {
            arrayList.add(new CommonIndexSectionModel(true, woWoClassifyCollectionContent.getName()));
            for (WoWoVideo woWoVideo3 : woWoClassifyCollectionContent.getVideoList()) {
                arrayList.add(new CommonIndexSectionModel(false, woWoVideo3));
                this$0.f31636ha.put(Integer.valueOf(woWoVideo3.getId()), woWoClassifyCollectionContent.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10582a(WoWoIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10581a(it);
    }

    /* renamed from: a */
    public static final void m10583a(WoWoIndexFragment this$0, Throwable th) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m10594Na();
        ToastUtils.m8718a((CharSequence) "数据获取失败");
    }

    /* renamed from: a */
    public final void m10581a(List<CommonIndexSectionModel> list) {
        m10594Na();
        this.f31634fa.m31976b(list);
    }
}
