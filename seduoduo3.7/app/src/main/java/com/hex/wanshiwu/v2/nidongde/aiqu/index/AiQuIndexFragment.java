package com.hex.wanshiwu.v2.nidongde.aiqu.index;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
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
import com.hex.wanshiwu.v2.nidongde.aiqu.api.AiQuApi;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuCollectionActivity;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: AiQuIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment */
/* loaded from: classes2.dex */
public final class AiQuIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f29299ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f29301ga;
    @NotNull

    /* renamed from: fa */
    public final AiQuIndexAdapter f29300fa = new AiQuIndexAdapter(this, R.layout.xj_index_item_header, R.layout.ai_qu_video_item);
    @NotNull

    /* renamed from: ha */
    public final Map<String, String> f29302ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ia */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f29303ia = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment$listener$1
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
                    SystemUtil.m31506a(AiQuIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(AiQuIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: AiQuIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AiQuIndexFragment m14294a() {
            return new AiQuIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m14299a(AiQuIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m14302Sa();
    }

    /* renamed from: b */
    public static final void m14296b(AiQuIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuHomeCategoryModel aiQuHomeCategoryModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof AiQuHomeCategoryModel) {
                aiQuHomeCategoryModel = (AiQuHomeCategoryModel) c;
            }
            if (aiQuHomeCategoryModel != null) {
                AiQuCollectionActivity.Companion companion = AiQuCollectionActivity.Companion;
                FragmentActivity Ca = this$0.m38814Ca();
                Intrinsics.m3926b(Ca, "requireActivity()");
                this$0.m38757b(companion.m14332a(Ca, String.valueOf(aiQuHomeCategoryModel.getId())));
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.aiqu_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m14303Ra();
        m14306Oa();
        m14305Pa();
        m14304Qa();
        m14295n(true);
    }

    /* renamed from: Na */
    public final void m14307Na() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8534b(TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    /* renamed from: Oa */
    public final void m14306Oa() {
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f29303ia;
                this.f29301ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.aiqu.index.AiQuIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f29304g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f29304g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = AiQuIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view, o.icon);
                            return;
                        }
                        FragmentActivity e3 = AiQuIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f29301ga;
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
    public final void m14305Pa() {
        this.f29300fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.a.d.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AiQuIndexFragment.m14301a(AiQuIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f29300fa.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.a.d.b
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AiQuIndexFragment.m14296b(AiQuIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Qa */
    public final void m14304Qa() {
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), 2));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 0.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f29300fa);
    }

    /* renamed from: Ra */
    public final void m14303Ra() {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.a.d.e
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                AiQuIndexFragment.m14299a(AiQuIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: Sa */
    public final void m14302Sa() {
        if (AiQuApi.f29269a.m14368a() != null) {
            CompositeDisposable compositeDisposable = this.f29027ca;
            AiQuApi a = AiQuApi.f29269a.m14368a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m14374a().m5687b(new Function() { // from class: c.c.a.g.c.a.d.c
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return AiQuIndexFragment.m14300a(AiQuIndexFragment.this, (AiQuResponse) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.a.d.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AiQuIndexFragment.m14298a(AiQuIndexFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: n */
    public final void m14295n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.swipe_refresh_layout))).m8548a(1500, 300, 1.0f, true);
        }
        m14302Sa();
    }

    /* renamed from: a */
    public static final void m14301a(AiQuIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        AiQuVideoModel aiQuVideoModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof AiQuVideoModel) {
                aiQuVideoModel = (AiQuVideoModel) c;
            }
            if (aiQuVideoModel != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getName(), aiQuVideoModel.getCover(), aiQuVideoModel.getVideo_url(), Platform.AI_QU_SHI_PIN.f31562va, RandomKeywords.m14654b()), false, new Report.VideoTrackingModel(Platform.AI_QU_SHI_PIN.f31561ua, aiQuVideoModel.getName(), aiQuVideoModel.getCover(), String.valueOf(aiQuVideoModel.getId()), aiQuVideoModel.getVideo_url(), this$0.f29302ha.get(aiQuVideoModel.getVideo_url())));
            }
        }
    }

    /* renamed from: a */
    public static final List m14300a(AiQuIndexFragment this$0, AiQuResponse it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.f29302ha.clear();
        ArrayList arrayList = new ArrayList();
        for (AiQuHomeCategoryModel aiQuHomeCategoryModel : (List) it.getData()) {
            arrayList.add(new CommonIndexSectionModel(true, aiQuHomeCategoryModel));
            for (AiQuVideoModel aiQuVideoModel : aiQuHomeCategoryModel.getMovies()) {
                arrayList.add(new CommonIndexSectionModel(false, aiQuVideoModel));
                Map<String, String> map = this$0.f29302ha;
                String video_url = aiQuVideoModel.getVideo_url();
                Intrinsics.m3934a((Object) video_url);
                map.put(video_url, aiQuHomeCategoryModel.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m14298a(AiQuIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m14297a(it);
    }

    /* renamed from: a */
    public final void m14297a(List<CommonIndexSectionModel> list) {
        m14307Na();
        this.f29300fa.m31976b(list);
    }
}
