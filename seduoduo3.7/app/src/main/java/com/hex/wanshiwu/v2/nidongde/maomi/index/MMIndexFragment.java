package com.hex.wanshiwu.v2.nidongde.maomi.index;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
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
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.maomi.api.MMApi;
import com.hex.wanshiwu.v2.nidongde.maomi.collection.MMCollectionDetailActivity;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMIndexVideoModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideo;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.PadUtil;
import com.hex.wanshiwu.v2.widget.GridSectionAverageGapItemDecoration;
import com.hex.wanshiwu.util.GlideUtil;
import com.hex.wanshiwu.util.RouterUtil;
import com.jude.rollviewpager.RollPagerView;
import com.scwang.smart.refresh.header.MaterialHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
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
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p276t.p278b.C2264a;
import us.ljj.vip01.C5413R;

/* compiled from: MMIndexFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment */
/* loaded from: classes2.dex */
public final class MMIndexFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30991ea = new Companion(null);

    /* renamed from: ga */
    public BaseViewPagerAdapter<Banner> f30993ga;
    @NotNull

    /* renamed from: fa */
    public final MMIndexAdapter f30992fa = new MMIndexAdapter(this, R.layout.mm_index_item_header, R.layout.mm_index_item);
    @NotNull

    /* renamed from: ha */
    public final Map<Integer, String> f30994ha = new LinkedHashMap();
    @NotNull

    /* renamed from: ia */
    public final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> f30995ia = new BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object>() { // from class: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment$listener$1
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
                    SystemUtil.m31506a(MMIndexFragment.this.m38733e(), banner.href);
                } else {
                    RouterUtil.m14687a(MMIndexFragment.this.m38733e(), banner.href);
                }
            }
        }
    };

    /* compiled from: MMIndexFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MMIndexFragment m11920a() {
            return new MMIndexFragment();
        }
    }

    /* renamed from: a */
    public static final void m11927a(MMIndexFragment this$0, RefreshLayout it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(it, "it");
        this$0.m11921n(false);
    }

    /* renamed from: b */
    public static final void m11923b(MMIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MMCollectionModel mMCollectionModel = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof MMCollectionModel) {
                mMCollectionModel = (MMCollectionModel) c;
            }
            if (mMCollectionModel != null) {
                Context Ea = this$0.m38810Ea();
                MMCollectionDetailActivity.Companion companion = MMCollectionDetailActivity.Companion;
                Context Ea2 = this$0.m38810Ea();
                Intrinsics.m3926b(Ea2, "requireContext()");
                Ea.startActivity(companion.m11936a(Ea2, String.valueOf(mMCollectionModel.getId()), mMCollectionModel.getName()));
            }
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.mm_index_fragment;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ja */
    public void mo9255Ja() {
        super.mo9255Ja();
        View R = m38794R();
        View view = null;
        ((CoordinatorLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.app_bar);
        }
        ((AppBarLayout) view).setBackgroundColor(m38807G().getColor(R.color.mm_default_bg_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        m11932Oa();
        m11931Pa();
        m11930Qa();
        m11929Ra();
        m11921n(true);
    }

    /* renamed from: Na */
    public final void m11933Na() {
        if (MMApi.f30970a.m11958a() != null) {
            this.f30994ha.clear();
            CompositeDisposable compositeDisposable = this.f29027ca;
            MMApi a = MMApi.f30970a.m11958a();
            Intrinsics.m3934a(a);
            compositeDisposable.mo5602b(a.m11962a().m5687b(C2264a.f8365a).m5687b(new Function() { // from class: c.c.a.g.c.t.b.e
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return MMIndexFragment.m11926a(MMIndexFragment.this, (List) obj);
                }
            }).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer() { // from class: c.c.a.g.c.t.b.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    MMIndexFragment.m11922b(MMIndexFragment.this, (List) obj);
                }
            }));
        }
    }

    /* renamed from: Oa */
    public final void m11932Oa() {
        String content = SPRepo.m9034S().m8971z();
        Intrinsics.m3926b(content, "content");
        if (!(content.length() == 0)) {
            final List list = (List) m14637La().m15431a(content, new TypeToken<List<? extends Banner>>() { // from class: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment$initAD$type$1
            }.getType());
            if (!list.isEmpty()) {
                final FragmentActivity e = m38733e();
                final BaseViewPagerAdapter.OnAutoViewPagerItemClickListener<Object> onAutoViewPagerItemClickListener = this.f30995ia;
                this.f30993ga = new ImageLoopViewPagerAdapter(list, e, onAutoViewPagerItemClickListener) { // from class: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexFragment$initAD$1

                    /* renamed from: g */
                    public final /* synthetic */ List<Banner> f30996g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(e, list, onAutoViewPagerItemClickListener);
                        this.f30996g = list;
                    }

                    @Override // com.hex.wanshiwu.module.info.adapter.ImageLoopViewPagerAdapter
                    /* renamed from: a */
                    public void mo9085a(@NotNull ImageView view, int i, @NotNull Banner o) {
                        Intrinsics.m3923c(view, "view");
                        Intrinsics.m3923c(o, "o");
                        String str = o.icon;
                        Intrinsics.m3926b(str, "o.icon");
                        if (StringsKt__StringsKt.m3696a((CharSequence) str, (CharSequence) "http", false, 2, (Object) null)) {
                            FragmentActivity e2 = MMIndexFragment.this.m38733e();
                            Intrinsics.m3934a(e2);
                            GlideUtil.m14703a(e2, view, o.icon);
                            return;
                        }
                        FragmentActivity e3 = MMIndexFragment.this.m38733e();
                        Intrinsics.m3934a(e3);
                        GlideUtil.m14703a(e3, view, Intrinsics.m3930a(AppApi.f28663b, (Object) o.icon));
                    }
                };
                BaseViewPagerAdapter<Banner> baseViewPagerAdapter = this.f30993ga;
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
    public final void m11931Pa() {
        this.f30992fa.m31992a(new OnItemClickListener() { // from class: c.c.a.g.c.t.b.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            /* renamed from: a */
            public final void mo10632a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MMIndexFragment.m11928a(MMIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
        this.f30992fa.m31993a(new OnItemChildClickListener() { // from class: c.c.a.g.c.t.b.f
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            /* renamed from: a */
            public final void mo31866a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MMIndexFragment.m11923b(MMIndexFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Qa */
    public final void m11930Qa() {
        int i = PadUtil.m8918a(m38810Ea()) ? 4 : 3;
        View R = m38794R();
        View view = null;
        ((RecyclerView) (R == null ? null : R.findViewById(C5413R.C5417id.recycler_view))).setLayoutManager(new GridLayoutManager(m38810Ea(), i));
        View R2 = m38794R();
        ((RecyclerView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.recycler_view))).m37547a(new GridSectionAverageGapItemDecoration(10.0f, 10.0f, 10.0f, 0.0f));
        View R3 = m38794R();
        if (R3 != null) {
            view = R3.findViewById(C5413R.C5417id.recycler_view);
        }
        ((RecyclerView) view).setAdapter(this.f30992fa);
    }

    /* renamed from: Ra */
    public final void m11929Ra() {
        MaterialHeader materialHeader = new MaterialHeader(m38810Ea());
        materialHeader.m8576b(R.color.mm_primary_color);
        View R = m38794R();
        View view = null;
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8541a(materialHeader);
        View R2 = m38794R();
        if (R2 != null) {
            view = R2.findViewById(C5413R.C5417id.refreshLayout);
        }
        ((SmartRefreshLayout) view).m8538a(new OnRefreshListener() { // from class: c.c.a.g.c.t.b.c
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            /* renamed from: a */
            public final void mo8487a(RefreshLayout refreshLayout) {
                MMIndexFragment.m11927a(MMIndexFragment.this, refreshLayout);
            }
        });
    }

    /* renamed from: n */
    public final void m11921n(boolean z) {
        if (z) {
            View R = m38794R();
            ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8551a();
        }
        m11933Na();
    }

    /* renamed from: a */
    public static final void m11928a(MMIndexFragment this$0, BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(adapter, "adapter");
        Intrinsics.m3923c(view, "view");
        Object obj = adapter.m31952j().get(i);
        MMVideo mMVideo = null;
        CommonIndexSectionModel commonIndexSectionModel = obj instanceof CommonIndexSectionModel ? (CommonIndexSectionModel) obj : null;
        if (commonIndexSectionModel != null && !commonIndexSectionModel.mo11902b()) {
            Object c = commonIndexSectionModel.m11901c();
            if (c instanceof MMVideo) {
                mMVideo = (MMVideo) c;
            }
            if (mMVideo != null) {
                VideoDetailsActivityV2.startActivity(this$0.m38810Ea(), new Video(String.valueOf(mMVideo.getId()), mMVideo.getName(), mMVideo.getImage(), "", Platform.MaoMiShiPin.f31562va, ""), false, new Report.VideoTrackingModel(Platform.MaoMiShiPin.f31561ua, mMVideo.getName(), mMVideo.getImage(), String.valueOf(mMVideo.getId()), "", this$0.f30994ha.get(Integer.valueOf(mMVideo.getId()))));
            }
        }
    }

    /* renamed from: b */
    public static final void m11922b(MMIndexFragment this$0, List it) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3926b(it, "it");
        this$0.m11924a(it);
    }

    /* renamed from: a */
    public static final List m11925a(MMResponse it) {
        Intrinsics.m3923c(it, "it");
        return (List) it.getData();
    }

    /* renamed from: a */
    public static final List m11926a(MMIndexFragment this$0, List data) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it = data.iterator();
        while (it.hasNext()) {
            MMIndexVideoModel mMIndexVideoModel = (MMIndexVideoModel) it.next();
            arrayList.add(new CommonIndexSectionModel(true, new MMCollectionModel(mMIndexVideoModel.getId(), mMIndexVideoModel.getImage(), mMIndexVideoModel.getName(), mMIndexVideoModel.getDescribe())));
            for (MMVideo mMVideo : mMIndexVideoModel.getVideos()) {
                arrayList.add(new CommonIndexSectionModel(false, mMVideo));
                this$0.f30994ha.put(Integer.valueOf(mMVideo.getId()), mMIndexVideoModel.getName());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11924a(List<CommonIndexSectionModel> list) {
        View R = m38794R();
        ((SmartRefreshLayout) (R == null ? null : R.findViewById(C5413R.C5417id.refreshLayout))).m8531c();
        this.f30992fa.m31976b(list);
    }
}
