package com.hex.wanshiwu.v2.nidongde.qiukui.index;

import android.os.Bundle;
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
import com.hex.wanshiwu.v2.nidongde.qiukui.api.QiuKuiApi;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import com.hex.wanshiwu.v2.nidongde.qiukui.main.QiuKuiChangeToCategoryEvent;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.repository.SPRepo;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p289w.p292c.C2351a;
import p013c.p059c.p060a.p072g.p077c.p289w.p292c.C2355e;
import us.ljj.vip01.C5413R;

/* compiled from: QiuKuiIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment */
/* loaded from: classes2.dex */
public final class QiuKuiIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f31110ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f31112ga;

    /* renamed from: ia */
    public Platform f31114ia;
    @NotNull

    /* renamed from: fa */
    public final QiuKuiIndexAdapter f31111fa = new QiuKuiIndexAdapter(this, R.layout.xj_index_item_header, R.layout.qk_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f31113ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ja */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f31115ja = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment$listener$1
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
                    SystemUtil.m31506a(QiuKuiIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(QiuKuiIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: QiuKuiIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final QiuKuiIndexFragment m11643a(@NotNull Platform currentPlatform) {
            Intrinsics.m3923c(currentPlatform, "currentPlatform");
            QiuKuiIndexFragment qiuKuiIndexFragment = new QiuKuiIndexFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", currentPlatform.f31561ua);
            qiuKuiIndexFragment.m38703m(bundle);
            return qiuKuiIndexFragment;
        }
    }

    /* renamed from: a */
    public static final void m11648a(QiuKuiIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11652Sa();
    }

    /* renamed from: b */
    public static final List m11645b(QiuKuiIndexFragment this$0, List homeCategoryModels) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(homeCategoryModels, "homeCategoryModels");
        this$0.f31113ha.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = homeCategoryModels.iterator();
        while (it.hasNext()) {
            QiuKuiHomeCategoryModel qiuKuiHomeCategoryModel = (QiuKuiHomeCategoryModel) it.next();
            arrayList.add(new CommonIndexSectionModel(true, qiuKuiHomeCategoryModel));
            for (QiuKuiVideo qiuKuiVideo : qiuKuiHomeCategoryModel.getList()) {
                arrayList.add(new CommonIndexSectionModel(false, qiuKuiVideo));
                this$0.f31113ha.put(Integer.valueOf(qiuKuiVideo.getId()), qiuKuiHomeCategoryModel.getName());
            }
        }
        return arrayList;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11653Ra();
        m11656Oa();
        m11655Pa();
        m11654Qa();
        m11644n(true);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        super.mo9177Ma();
        Bundle j = m38714j();
        if (j != null) {
            Platform a = Platform.m10779a(j.getInt("key_activity_param_platform", Platform.CM.f31561ua));
            Intrinsics.m3926b(a, "of(getInt(AppConst.KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
            this.f31114ia = a;
        }
    }

    /* renamed from: Na */
    public final void m11657Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m11656Oa() {
        View R = m38794R();
        View view = null;
        ((AppBarLayout) (R == null ? null : R.findViewById(C5413R.C5417id.app_bar))).setBackgroundResource(R.color.qk_bg);
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f31115ja;
                this.f31112ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.qiukui.index.QiuKuiIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f31116g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f31116g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view2, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view2, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = QiuKuiIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view2, o.icon);
                            return;
                        }
                        FragmentActivity e3 = QiuKuiIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view2, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f31112ga;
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
    public final void m11655Pa() {
        this.f31111fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.w.c.c
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QiuKuiIndexFragment.m11649a(QiuKuiIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f31111fa.m31993a(C2351a.f8462a);
    }

    /* renamed from: Qa */
    public final void m11654Qa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setBackgroundResource(R.color.qk_bg);
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R3 = m38794R();
        ((RecyclerView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f31111fa);
    }

    /* renamed from: Ra */
    public final void m11653Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.w.c.d
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                QiuKuiIndexFragment.m11648a(QiuKuiIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m11652Sa() {
        if (QiuKuiApi.f31085a.m11704a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            QiuKuiApi a = QiuKuiApi.f31085a.m11704a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11710a().m5687b(C2355e.f8466a).m5687b(new Function() { // from class: c.c.a.g.c.w.c.f
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return QiuKuiIndexFragment.m11645b(QiuKuiIndexFragment.this, (List) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.w.c.b
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    QiuKuiIndexFragment.m11647a(QiuKuiIndexFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: n */
    public final void m11644n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8551a();
        }
        m11652Sa();
    }

    /* renamed from: a */
    public static final void m11649a(QiuKuiIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            QiuKuiVideo qiuKuiVideo = c instanceof QiuKuiVideo ? (QiuKuiVideo) c : null;
            if (qiuKuiVideo != null) {
                Platform platform = this$0.f31114ia;
                if (platform != null) {
                    Report.VideoTrackingModel videoTrackingModel = new Report.VideoTrackingModel(platform.f31561ua, qiuKuiVideo.getTitle(), qiuKuiVideo.getImg(), String.valueOf(qiuKuiVideo.getId()), "", this$0.f31113ha.get(Integer.valueOf(qiuKuiVideo.getId())));
                    String b = RandomKeywords.m14654b();
                    String valueOf = String.valueOf(qiuKuiVideo.getId());
                    String title = qiuKuiVideo.getTitle();
                    String img = qiuKuiVideo.getImg();
                    Platform platform2 = this$0.f31114ia;
                    if (platform2 != null) {
                        VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(valueOf, title, img, "", platform2.f31562va, b), false, videoTrackingModel);
                    } else {
                        Intrinsics.m3918f("currentPlatform");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("currentPlatform");
                    throw null;
                }
            }
        }
    }

    /* renamed from: a */
    public static final void m11651a(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            EventBus.m420a().m418a(new QiuKuiChangeToCategoryEvent());
        }
    }

    /* renamed from: a */
    public static final List m11650a(QiuKuiResponse it) {
        Intrinsics.m3923c(it, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) it.getRescont()) {
            if (((QiuKuiHomeCategoryModel) obj).is_ad() == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m11647a(QiuKuiIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11646a(it);
    }

    /* renamed from: a */
    public final void m11646a(List<CommonIndexSectionModel> list) {
        m11657Na();
        this.f31111fa.m31976b(list);
    }
}
