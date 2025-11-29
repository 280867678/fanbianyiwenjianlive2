package com.hex.wanshiwu.v2.nidongde.hongxing.index;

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
import com.google.gson.reflect.TypeToken;
import com.hex.entity.Banner;
import com.hex.wanshiwu.base.BaseViewPagerAdapter;
import com.hex.wanshiwu.http.api.AppApi;
import com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter;
import com.hex.wanshiwu.v2.analytics.Report;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.HXApi;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHomeIndexModel;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXHomeIndexModuleModel;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.v2.nidongde.hongxing.main.HXChangeToCategoryEvent;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.jude.rollviewpager.RollPagerView;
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
import kotlin.collections._Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p220j.p222b.C1896e;
import us.ljj.vip01.C5413R;

/* compiled from: HXIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.index.HXIndexFragment */
/* loaded from: classes2.dex */
public final class HXIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29945ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f29947ga;
    @NotNull

    /* renamed from: fa */
    public final HXIndexAdapter f29946fa = new HXIndexAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f29948ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ia */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f29949ia = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.index.HXIndexFragment$listener$1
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
                    SystemUtil.m31506a(HXIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(HXIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: HXIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.index.HXIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final HXIndexFragment m13367a() {
            return new HXIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m13371a(HXIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m13375Sa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m13376Ra();
        m13379Oa();
        m13378Pa();
        m13377Qa();
        m13368n(true);
    }

    /* renamed from: Na */
    public final void m13380Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m13379Oa() {
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.index.HXIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f29949ia;
                this.f29947ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.hongxing.index.HXIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f29950g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f29950g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = HXIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view, o.icon);
                            return;
                        }
                        FragmentActivity e3 = HXIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f29947ga;
                View view = null;
                if (baseViewPagerAdapter != null) {
                    View R = m38794R();
                    if (R != null) {
                        view = R.findViewById(C5413R.C5417id.adContainer);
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
    public final void m13378Pa() {
        this.f29946fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.j.b.d
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HXIndexFragment.m13373a(HXIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f29946fa.m31993a(C1896e.f7957a);
    }

    /* renamed from: Qa */
    public final void m13377Qa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 3 : 2;
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f29946fa);
    }

    /* renamed from: Ra */
    public final void m13376Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.j.b.a
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                HXIndexFragment.m13371a(HXIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m13375Sa() {
        if (HXApi.f29912a.m13434a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            HXApi a = HXApi.f29912a.m13434a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m13441a().m5687b(new Function() { // from class: c.c.a.g.c.j.b.c
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return HXIndexFragment.m13372a(HXIndexFragment.this, (HXResponse) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.j.b.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HXIndexFragment.m13370a(HXIndexFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: n */
    public final void m13368n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
        }
        m13375Sa();
    }

    /* renamed from: a */
    public static final void m13373a(HXIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        String str;
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        HXVideo hXVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof HXVideo) {
                hXVideo = (HXVideo) c;
            }
            if (hXVideo != null) {
                Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(Platform.Hong_Xing_Shi_Pin.f31561ua, hXVideo.getTitle(), hXVideo.getThumb(), String.valueOf(hXVideo.getId()), "", this$0.f29948ha.get(Integer.valueOf(hXVideo.getId())));
                String b = RandomKeywords.m14654b();
                List<String> video_tag = hXVideo.getVideo_tag();
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(hXVideo.getId()), hXVideo.getTitle(), hXVideo.getThumb(), "", Platform.Hong_Xing_Shi_Pin.f31562va, (video_tag == null || (str = (String) _Collections.m4186e((List<? extends Object>) video_tag)) == null) ? b : str), false, videoTrackingModel);
            }
        }
    }

    /* renamed from: a */
    public static final void m13374a(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            EventBus.m420a().m418a(new HXChangeToCategoryEvent());
        }
    }

    /* renamed from: a */
    public static final List m13372a(HXIndexFragment this$0, HXResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f29948ha.clear();
        HXHomeIndexModel hXHomeIndexModel = (HXHomeIndexModel) it.getData();
        ArrayList arrayList = new ArrayList();
        if (hXHomeIndexModel.getHead().getLists() != null && (!hXHomeIndexModel.getHead().getLists().isEmpty())) {
            arrayList.add(new CommonIndexSectionModel(true, "红杏头条"));
            for (HXVideo hXVideo : hXHomeIndexModel.getHead().getLists()) {
                arrayList.add(new CommonIndexSectionModel(false, hXVideo));
                this$0.f29948ha.put(Integer.valueOf(hXVideo.getId()), "红杏头条");
            }
        }
        if (hXHomeIndexModel.getMay().getLists() != null && (!hXHomeIndexModel.getMay().getLists().isEmpty())) {
            arrayList.add(new CommonIndexSectionModel(true, "猜你喜欢"));
            for (HXVideo hXVideo2 : hXHomeIndexModel.getMay().getLists()) {
                arrayList.add(new CommonIndexSectionModel(false, hXVideo2));
                this$0.f29948ha.put(Integer.valueOf(hXVideo2.getId()), "猜你喜欢");
            }
        }
        for (HXHomeIndexModuleModel hXHomeIndexModuleModel : hXHomeIndexModel.getModule()) {
            arrayList.add(new CommonIndexSectionModel(true, hXHomeIndexModuleModel.getTitle()));
            List<HXVideo> lists = hXHomeIndexModuleModel.getLists();
            if (lists != null) {
                for (HXVideo hXVideo3 : lists) {
                    arrayList.add(new CommonIndexSectionModel(false, hXVideo3));
                    this$0.f29948ha.put(Integer.valueOf(hXVideo3.getId()), hXHomeIndexModuleModel.getTitle());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m13370a(HXIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m13369a(it);
    }

    /* renamed from: a */
    public final void m13369a(List<CommonIndexSectionModel> list) {
        m13380Na();
        this.f29946fa.m31976b(list);
    }
}
