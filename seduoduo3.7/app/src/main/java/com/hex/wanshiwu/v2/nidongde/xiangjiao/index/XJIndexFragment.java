package com.hex.wanshiwu.v2.nidongde.xiangjiao.index;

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
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJApi;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.api.XJResponse;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.main.XJChangeToCategoryEvent;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJIndexVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p125K.p129d.C1328b;
import us.ljj.vip01.C5413R;

/* compiled from: XJIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.index.XJIndexFragment */
/* loaded from: classes2.dex */
public final class XJIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31761ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f31763ga;
    @NotNull

    /* renamed from: fa */
    public final XJIndexAdapter f31762fa = new XJIndexAdapter(this, R.layout.xj_index_item_header, R.layout.xj_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<String, String> f31764ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ia */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f31765ia = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.xiangjiao.index.XJIndexFragment$listener$1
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
                    SystemUtil.m31506a(XJIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(XJIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: XJIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.index.XJIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final XJIndexFragment m10261a() {
            return new XJIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m10265a(XJIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m10269Sa();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.xj_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m10270Ra();
        m10273Oa();
        m10272Pa();
        m10271Qa();
        m10262n(true);
    }

    /* renamed from: Na */
    public final void m10274Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m10273Oa() {
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.xiangjiao.index.XJIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f31765ia;
                this.f31763ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.xiangjiao.index.XJIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f31766g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f31766g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = XJIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view, o.icon);
                            return;
                        }
                        FragmentActivity e3 = XJIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f31763ga;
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
    public final void m10272Pa() {
        this.f31762fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.K.d.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                XJIndexFragment.m10267a(XJIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31762fa.m31993a(C1328b.f7330a);
    }

    /* renamed from: Qa */
    public final void m10271Qa() {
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
        ((RecyclerView) view).setAdapter(this.f31762fa);
    }

    /* renamed from: Ra */
    public final void m10270Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.K.d.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                XJIndexFragment.m10265a(XJIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m10269Sa() {
        if (XJApi.f31718a.m10375a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            XJApi a = XJApi.f31718a.m10375a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m10382a().m5687b(new Function() { // from class: c.c.a.g.c.K.d.c
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return XJIndexFragment.m10266a(XJIndexFragment.this, (XJResponse) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.K.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    XJIndexFragment.m10264a(XJIndexFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: n */
    public final void m10262n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m10269Sa();
    }

    /* renamed from: a */
    public static final void m10267a(XJIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        XJVideoModel xJVideoModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof XJVideoModel) {
                xJVideoModel = (XJVideoModel) c;
            }
            if (xJVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(XJUtil.m10223a(xJVideoModel), xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), "", Platform.XiangJiaoV2.f31562va, xJVideoModel.getTags().isEmpty() ^ true ? xJVideoModel.getTags().get(0).getTagname() : RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.XiangJiaoV2.f31561ua, xJVideoModel.getTitle(), xJVideoModel.getCoverpic(), XJUtil.m10223a(xJVideoModel), "", this$0.f31764ha.get(xJVideoModel.getPlay_url())));
            }
        }
    }

    /* renamed from: a */
    public static final void m10268a(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            EventBus.m420a().m418a(new XJChangeToCategoryEvent());
        }
    }

    /* renamed from: a */
    public static final List m10266a(XJIndexFragment this$0, XJResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f31764ha.clear();
        XJIndexVideoModel xJIndexVideoModel = (XJIndexVideoModel) it.getData();
        ArrayList arrayList = new ArrayList();
        if (!xJIndexVideoModel.getDayrows().isEmpty()) {
            List<XJVideoModel> dayrows = xJIndexVideoModel.getDayrows();
            ArrayList<XJVideoModel> arrayList2 = new ArrayList();
            for (Object obj : dayrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "香蕉头条"));
                for (XJVideoModel xJVideoModel : arrayList2) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel));
                    this$0.f31764ha.put(xJVideoModel.getPlay_url(), "香蕉头条");
                }
            }
        }
        if (!xJIndexVideoModel.getLatestrows().isEmpty()) {
            List<XJVideoModel> latestrows = xJIndexVideoModel.getLatestrows();
            ArrayList<XJVideoModel> arrayList3 = new ArrayList();
            for (Object obj2 : latestrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "最新视频"));
                for (XJVideoModel xJVideoModel2 : arrayList3) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel2));
                    this$0.f31764ha.put(xJVideoModel2.getPlay_url(), "最新视频");
                }
            }
        }
        if (!xJIndexVideoModel.getLikerows().isEmpty()) {
            List<XJVideoModel> likerows = xJIndexVideoModel.getLikerows();
            ArrayList<XJVideoModel> arrayList4 = new ArrayList();
            for (Object obj3 : likerows) {
                if (!XJUtil.m10219c((XJVideoModel) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "猜你喜欢"));
                for (XJVideoModel xJVideoModel3 : arrayList4) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel3));
                    this$0.f31764ha.put(xJVideoModel3.getPlay_url(), "猜你喜欢");
                }
            }
        }
        if (!xJIndexVideoModel.getA_vodrows().isEmpty()) {
            List<XJVideoModel> a_vodrows = xJIndexVideoModel.getA_vodrows();
            ArrayList<XJVideoModel> arrayList5 = new ArrayList();
            for (Object obj4 : a_vodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj4)) {
                    arrayList5.add(obj4);
                }
            }
            if (!arrayList5.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "偷拍自拍"));
                for (XJVideoModel xJVideoModel4 : arrayList5) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel4));
                    this$0.f31764ha.put(xJVideoModel4.getPlay_url(), "偷拍自拍");
                }
            }
        }
        if (!xJIndexVideoModel.getB_vodrows().isEmpty()) {
            List<XJVideoModel> b_vodrows = xJIndexVideoModel.getB_vodrows();
            ArrayList<XJVideoModel> arrayList6 = new ArrayList();
            for (Object obj5 : b_vodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj5)) {
                    arrayList6.add(obj5);
                }
            }
            if (!arrayList6.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "成人动漫"));
                for (XJVideoModel xJVideoModel5 : arrayList6) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel5));
                    this$0.f31764ha.put(xJVideoModel5.getPlay_url(), "成人动漫");
                }
            }
        }
        if (!xJIndexVideoModel.getC_vodrows().isEmpty()) {
            List<XJVideoModel> c_vodrows = xJIndexVideoModel.getC_vodrows();
            ArrayList<XJVideoModel> arrayList7 = new ArrayList();
            for (Object obj6 : c_vodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj6)) {
                    arrayList7.add(obj6);
                }
            }
            if (!arrayList7.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "经典伦理"));
                for (XJVideoModel xJVideoModel6 : arrayList7) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel6));
                    this$0.f31764ha.put(xJVideoModel6.getPlay_url(), "经典伦理");
                }
            }
        }
        if (!xJIndexVideoModel.getD_vodrows().isEmpty()) {
            List<XJVideoModel> d_vodrows = xJIndexVideoModel.getD_vodrows();
            ArrayList<XJVideoModel> arrayList8 = new ArrayList();
            for (Object obj7 : d_vodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj7)) {
                    arrayList8.add(obj7);
                }
            }
            if (!arrayList8.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "中文字幕"));
                for (XJVideoModel xJVideoModel7 : arrayList8) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel7));
                    this$0.f31764ha.put(xJVideoModel7.getPlay_url(), "中文字幕");
                }
            }
        }
        if (!xJIndexVideoModel.getTagvodrows().isEmpty()) {
            List<XJVideoModel> tagvodrows = xJIndexVideoModel.getTagvodrows();
            ArrayList<XJVideoModel> arrayList9 = new ArrayList();
            for (Object obj8 : tagvodrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj8)) {
                    arrayList9.add(obj8);
                }
            }
            if (!arrayList9.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "不雅视频"));
                for (XJVideoModel xJVideoModel8 : arrayList9) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel8));
                    this$0.f31764ha.put(xJVideoModel8.getPlay_url(), "不雅视频");
                }
            }
        }
        if (!xJIndexVideoModel.getHotrows().isEmpty()) {
            List<XJVideoModel> hotrows = xJIndexVideoModel.getHotrows();
            ArrayList<XJVideoModel> arrayList10 = new ArrayList();
            for (Object obj9 : hotrows) {
                if (!XJUtil.m10219c((XJVideoModel) obj9)) {
                    arrayList10.add(obj9);
                }
            }
            if (!arrayList10.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, "热门视频"));
                for (XJVideoModel xJVideoModel9 : arrayList10) {
                    arrayList.add(new CommonIndexSectionModel(false, xJVideoModel9));
                    this$0.f31764ha.put(xJVideoModel9.getPlay_url(), "热门视频");
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m10264a(XJIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m10263a(it);
    }

    /* renamed from: a */
    public final void m10263a(List<CommonIndexSectionModel> list) {
        m10274Na();
        this.f31762fa.m31976b(list);
    }
}
