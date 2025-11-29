package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lihang.ShadowLayout;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CityModel;
import com.niming.weipa.model.FloorListModel;
import com.niming.weipa.model.FloorSearchData;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.activity.LouFengDetailActivity;
import com.niming.weipa.p274ui.focus_on.adapter.CityItemAdapter;
import com.niming.weipa.p274ui.focus_on.adapter.FloorListAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.BannerImageLoader;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.youth.banner.Banner;
import com.youth.banner.p311a.OnBannerListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 [2\u00020\u0001:\u0001[B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0016H\u0002J\u0010\u0010H\u001a\u00020F2\u0006\u0010I\u001a\u00020JH\u0002J\u0018\u0010K\u001a\u00020F2\u0006\u0010L\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u0010H\u0002J\b\u0010N\u001a\u00020FH\u0002J\b\u0010O\u001a\u00020PH\u0016J\u0016\u0010Q\u001a\u00020F2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00100SH\u0002J\b\u0010T\u001a\u00020FH\u0002J\b\u0010U\u001a\u00020FH\u0002J\b\u0010V\u001a\u00020FH\u0002J\u0010\u0010W\u001a\u00020F2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010X\u001a\u00020FH\u0002J\u0012\u0010Y\u001a\u00020F2\b\u0010Z\u001a\u0004\u0018\u00010JH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010\u0014R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\u001a\u00109\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105R\u001c\u0010<\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001a\u0010?\u001a\u00020@X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006\\"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "banner", "Lcom/youth/banner/Banner;", "getBanner", "()Lcom/youth/banner/Banner;", "setBanner", "(Lcom/youth/banner/Banner;)V", "bannerContainer", "Lcom/lihang/ShadowLayout;", "getBannerContainer", "()Lcom/lihang/ShadowLayout;", "setBannerContainer", "(Lcom/lihang/ShadowLayout;)V", "cityLastOne", "", "getCityLastOne", "()Ljava/lang/String;", "setCityLastOne", "(Ljava/lang/String;)V", "data", "Lcom/niming/weipa/model/FloorSearchData;", "getData", "()Lcom/niming/weipa/model/FloorSearchData;", "setData", "(Lcom/niming/weipa/model/FloorSearchData;)V", "floorAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/FloorListAdapter;", "getFloorAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FloorListAdapter;", "setFloorAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FloorListAdapter;)V", "provinceAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/CityItemAdapter;", "getProvinceAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/CityItemAdapter;", "setProvinceAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/CityItemAdapter;)V", "provinceLastOne", "getProvinceLastOne", "setProvinceLastOne", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "rvFloor", "Landroidx/recyclerview/widget/RecyclerView;", "getRvFloor", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvFloor", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rvProvince", "getRvProvince", "setRvProvince", "rvSonCity", "getRvSonCity", "setRvSonCity", "sonCityAdapter", "getSonCityAdapter", "setSonCityAdapter", "tv_marquee", "Landroid/widget/TextView;", "getTv_marquee", "()Landroid/widget/TextView;", "setTv_marquee", "(Landroid/widget/TextView;)V", "changeProvinceData", "", "floorSearchData", "findView", "view", "Landroid/view/View;", "floorList", "province", "city", "floorSearchType", "getViewRes", "", "initBanner", "arrayList", "Ljava/util/ArrayList;", "initFloor", "initProvince", "initRefrash", "initView", "loadData", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengFragment extends AbstractC4808a {

    /* renamed from: q */
    public static final C5029a f27568q = new C5029a(null);
    @NotNull

    /* renamed from: j */
    public ShadowLayout f27569j;
    @NotNull

    /* renamed from: k */
    public Banner f27570k;
    @NotNull

    /* renamed from: l */
    public RecyclerView f27571l;
    @NotNull

    /* renamed from: m */
    public RecyclerView f27572m;
    @NotNull

    /* renamed from: n */
    public RecyclerView f27573n;
    @NotNull

    /* renamed from: o */
    public XRefreshLayout f27574o;
    @NotNull

    /* renamed from: p */
    public TextView f27575p;
    @Nullable

    /* renamed from: r */
    private FloorSearchData f27576r;
    @Nullable

    /* renamed from: s */
    private CityItemAdapter f27577s;
    @Nullable

    /* renamed from: t */
    private CityItemAdapter f27578t;
    @Nullable

    /* renamed from: u */
    private FloorListAdapter f27579u;
    @NotNull

    /* renamed from: v */
    private String f27580v = "";
    @NotNull

    /* renamed from: w */
    private String f27581w = "";

    /* renamed from: x */
    private HashMap f27582x;

    /* renamed from: F */
    public void m8249F() {
        HashMap hashMap = this.f27582x;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m8243a(int i) {
        if (this.f27582x == null) {
            this.f27582x = new HashMap();
        }
        View view = (View) this.f27582x.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27582x.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_lou_feng;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8249F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$h */
    /* loaded from: classes2.dex */
    public static final class C5036h extends Lambda implements Function1<RefreshLayout, Unit> {
        C5036h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(RefreshLayout jVar) {
            m8208a(jVar);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8208a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengFragment.this.f26886h = 1;
            LouFengFragment.this.m8247H();
        }
    }

    /* renamed from: a */
    public final void m8240a(@NotNull ShadowLayout shadowLayout) {
        Intrinsics.checkParameterIsNotNull(shadowLayout, "<set-?>");
        this.f27569j = shadowLayout;
    }

    @NotNull
    /* renamed from: s */
    public final ShadowLayout m8217s() {
        ShadowLayout shadowLayout = this.f27569j;
        if (shadowLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerContainer");
        }
        return shadowLayout;
    }

    /* renamed from: a */
    public final void m8229a(@NotNull Banner banner) {
        Intrinsics.checkParameterIsNotNull(banner, "<set-?>");
        this.f27570k = banner;
    }

    @NotNull
    /* renamed from: t */
    public final Banner m8216t() {
        Banner banner = this.f27570k;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        return banner;
    }

    /* renamed from: a */
    public final void m8241a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f27571l = recyclerView;
    }

    @NotNull
    /* renamed from: u */
    public final RecyclerView m8215u() {
        RecyclerView recyclerView = this.f27571l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProvince");
        }
        return recyclerView;
    }

    /* renamed from: b */
    public final void m8225b(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f27572m = recyclerView;
    }

    @NotNull
    /* renamed from: v */
    public final RecyclerView m8214v() {
        RecyclerView recyclerView = this.f27572m;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSonCity");
        }
        return recyclerView;
    }

    /* renamed from: c */
    public final void m8220c(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f27573n = recyclerView;
    }

    @NotNull
    /* renamed from: w */
    public final RecyclerView m8213w() {
        RecyclerView recyclerView = this.f27573n;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFloor");
        }
        return recyclerView;
    }

    /* renamed from: a */
    public final void m8239a(@NotNull XRefreshLayout xRefreshLayout) {
        Intrinsics.checkParameterIsNotNull(xRefreshLayout, "<set-?>");
        this.f27574o = xRefreshLayout;
    }

    @NotNull
    /* renamed from: x */
    public final XRefreshLayout m8212x() {
        XRefreshLayout xRefreshLayout = this.f27574o;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        return xRefreshLayout;
    }

    /* renamed from: a */
    public final void m8242a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27575p = textView;
    }

    @NotNull
    /* renamed from: y */
    public final TextView m8211y() {
        TextView textView = this.f27575p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_marquee");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m8238a(@Nullable FloorSearchData floorSearchData) {
        this.f27576r = floorSearchData;
    }

    @Nullable
    /* renamed from: z */
    public final FloorSearchData m8210z() {
        return this.f27576r;
    }

    @Nullable
    /* renamed from: A */
    public final CityItemAdapter m8254A() {
        return this.f27577s;
    }

    /* renamed from: a */
    public final void m8237a(@Nullable CityItemAdapter aVar) {
        this.f27577s = aVar;
    }

    @Nullable
    /* renamed from: B */
    public final CityItemAdapter m8253B() {
        return this.f27578t;
    }

    /* renamed from: b */
    public final void m8223b(@Nullable CityItemAdapter aVar) {
        this.f27578t = aVar;
    }

    @Nullable
    /* renamed from: C */
    public final FloorListAdapter m8252C() {
        return this.f27579u;
    }

    /* renamed from: a */
    public final void m8236a(@Nullable FloorListAdapter cVar) {
        this.f27579u = cVar;
    }

    @NotNull
    /* renamed from: D */
    public final String m8251D() {
        return this.f27580v;
    }

    /* renamed from: b */
    public final void m8221b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27580v = str;
    }

    @NotNull
    /* renamed from: E */
    public final String m8250E() {
        return this.f27581w;
    }

    /* renamed from: c */
    public final void m8218c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27581w = str;
    }

    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/LouFengFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$a */
    /* loaded from: classes2.dex */
    public static final class C5029a {
        private C5029a() {
        }

        public /* synthetic */ C5029a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LouFengFragment m8209a() {
            Bundle bundle = new Bundle();
            LouFengFragment hVar = new LouFengFragment();
            hVar.setArguments(bundle);
            return hVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        m8226b(view);
        m8245J();
        m8246I();
        m8247H();
        m8248G();
        RecyclerView recyclerView = this.f27573n;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFloor");
        }
        setStatusLoading(recyclerView);
    }

    /* renamed from: G */
    private final void m8248G() {
        XRefreshLayout xRefreshLayout = this.f27574o;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        CommonExt.m6458a(xRefreshLayout, new C5036h());
        XRefreshLayout xRefreshLayout2 = this.f27574o;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        xRefreshLayout2.mo5930b(new C5037i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$i */
    /* loaded from: classes2.dex */
    public static final class C5037i implements OnLoadMoreListener {
        C5037i() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengFragment.this.f26886h++;
            LouFengFragment hVar = LouFengFragment.this;
            hVar.m8228a(hVar.m8251D(), LouFengFragment.this.m8250E());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public final void m8247H() {
        m8244K();
    }

    /* renamed from: b */
    private final void m8226b(View view) {
        View findViewById = view.findViewById(R.id.bannerContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.bannerContainer)");
        this.f27569j = (ShadowLayout) findViewById;
        View findViewById2 = view.findViewById(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.banner)");
        this.f27570k = (Banner) findViewById2;
        View findViewById3 = view.findViewById(R.id.rvProvince);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.rvProvince)");
        this.f27571l = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(R.id.rvSonCity);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.rvSonCity)");
        this.f27572m = (RecyclerView) findViewById4;
        View findViewById5 = view.findViewById(R.id.rvFloor);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.rvFloor)");
        this.f27573n = (RecyclerView) findViewById5;
        View findViewById6 = view.findViewById(R.id.refresh_layout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.refresh_layout)");
        this.f27574o = (XRefreshLayout) findViewById6;
        View findViewById7 = view.findViewById(R.id.tv_marquee);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.tv_marquee)");
        this.f27575p = (TextView) findViewById7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8227a(ArrayList<String> arrayList) {
        if (arrayList.size() == 0) {
            ShadowLayout shadowLayout = this.f27569j;
            if (shadowLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerContainer");
            }
            shadowLayout.setVisibility(8);
            return;
        }
        ShadowLayout shadowLayout2 = this.f27569j;
        if (shadowLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerContainer");
        }
        shadowLayout2.setVisibility(0);
        Banner banner = this.f27570k;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner.m4089a(new BannerImageLoader());
        Banner banner2 = this.f27570k;
        if (banner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner2.m4090a(new C5034f());
        Banner banner3 = this.f27570k;
        if (banner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner3.m4079b(arrayList);
        Banner banner4 = this.f27570k;
        if (banner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner4.m4097a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "position", "", "OnBannerClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$f */
    /* loaded from: classes2.dex */
    public static final class C5034f implements OnBannerListener {
        C5034f() {
        }

        @Override // com.youth.banner.p311a.OnBannerListener
        /* renamed from: a */
        public final void mo4049a(int i) {
            List<Ad2> ad;
            Ad2 ad2;
            Context context = LouFengFragment.this.getContext();
            if (context != null) {
                Activity activity = (Activity) context;
                FloorSearchData z = LouFengFragment.this.m8210z();
                ActivityJumpUtil.m6492a(activity, (z == null || (ad = z.getAd()) == null || (ad2 = ad.get(i)) == null) ? null : ad2.getLink(), false);
                L.m6387a("HomeAdapterHeaderView", "position = " + i);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* renamed from: I */
    private final void m8246I() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f27579u = new FloorListAdapter(activity);
        RecyclerView recyclerView = this.f27573n;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFloor");
        }
        recyclerView.setAdapter(this.f27579u);
        RecyclerView recyclerView2 = this.f27573n;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFloor");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.f27573n;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvFloor");
        }
        recyclerView3.m32970a(cVar);
        FloorListAdapter cVar2 = this.f27579u;
        if (cVar2 != null) {
            cVar2.setOnItemClickListener(new C5035g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$g */
    /* loaded from: classes2.dex */
    public static final class C5035g implements BaseAdapter.AbstractC4722a {
        C5035g() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            List<FloorListModel> data;
            FloorListModel floorListModel;
            FloorListAdapter C = LouFengFragment.this.m8252C();
            if (C != null && (data = C.getData()) != null && (floorListModel = data.get(i)) != null) {
                int id = floorListModel.getId();
                LouFengDetailActivity.C4993a aVar = LouFengDetailActivity.f27489a;
                Activity activity = LouFengFragment.this.f26512c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m8386a(activity, id);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8224b(FloorSearchData floorSearchData) {
        ArrayList a = CommonExt.m6454a(new CityModel[0]);
        a.add(0, new CityModel("全部", true));
        List<FloorSearchData.ListBean> list = floorSearchData.getList();
        Intrinsics.checkExpressionValueIsNotNull(list, "floorSearchData.list");
        for (FloorSearchData.ListBean it : list) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            a.add(new CityModel(it.getProvince(), false));
        }
        CityItemAdapter aVar = this.f27577s;
        if (aVar != null) {
            aVar.replaceAll(a);
        }
        CityItemAdapter aVar2 = this.f27577s;
        if (aVar2 != null) {
            aVar2.setOnItemClickListener(new C5030b(floorSearchData));
        }
        ArrayList a2 = CommonExt.m6454a(new CityModel[0]);
        a2.add(new CityModel("全部", true));
        CityItemAdapter aVar3 = this.f27578t;
        if (aVar3 != null) {
            aVar3.replaceAll(a2);
        }
        CityItemAdapter aVar4 = this.f27578t;
        if (aVar4 != null) {
            aVar4.setOnItemClickListener(new C5031c());
        }
        m8228a("", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$b */
    /* loaded from: classes2.dex */
    public static final class C5030b implements BaseAdapter.AbstractC4722a {

        /* renamed from: b */
        final /* synthetic */ FloorSearchData f27584b;

        C5030b(FloorSearchData floorSearchData) {
            this.f27584b = floorSearchData;
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            FloorSearchData.ListBean listBean;
            String province;
            FloorSearchData.ListBean listBean2;
            ArrayList a = CommonExt.m6454a(new CityModel[0]);
            a.add(new CityModel("全部", true));
            if (i == 0) {
                CityItemAdapter B = LouFengFragment.this.m8253B();
                if (B != null) {
                    B.replaceAll(a);
                }
                LouFengFragment.this.m8228a("", "");
                return;
            }
            List<FloorSearchData.ListBean> list = this.f27584b.getList();
            List<String> son_city = (list == null || (listBean2 = list.get(i + (-1))) == null) ? null : listBean2.getSon_city();
            if (son_city != null) {
                for (String str : son_city) {
                    a.add(new CityModel(str, false));
                }
            }
            CityItemAdapter B2 = LouFengFragment.this.m8253B();
            if (B2 != null) {
                B2.replaceAll(a);
            }
            List<FloorSearchData.ListBean> list2 = this.f27584b.getList();
            if (!(list2 == null || (listBean = list2.get(i - 1)) == null || (province = listBean.getProvince()) == null)) {
                LouFengFragment.this.m8228a(province, "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$c */
    /* loaded from: classes2.dex */
    public static final class C5031c implements BaseAdapter.AbstractC4722a {
        C5031c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            List<CityModel> data;
            List<CityModel> data2;
            String str = "";
            CityItemAdapter A = LouFengFragment.this.m8254A();
            if (!(A == null || (data2 = A.getData()) == null)) {
                for (CityModel it : data2) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (it.isSelected()) {
                        str = it.getName();
                        Intrinsics.checkExpressionValueIsNotNull(str, "it.name");
                    }
                }
            }
            CityItemAdapter B = LouFengFragment.this.m8253B();
            String str2 = null;
            CityModel cityModel = (B == null || (data = B.getData()) == null) ? null : data.get(i);
            if (cityModel != null) {
                str2 = cityModel.getName();
            }
            String valueOf = String.valueOf(str2);
            if (Intrinsics.areEqual(str, "全部")) {
                str = "";
            }
            if (Intrinsics.areEqual(valueOf, "全部")) {
                valueOf = "";
            }
            LouFengFragment.this.m8228a(str, valueOf);
        }
    }

    /* renamed from: J */
    private final void m8245J() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(9.0f));
        cVar.m6141a(false);
        cVar.m6140b(true);
        Activity activity = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f27577s = new CityItemAdapter(activity);
        RecyclerView recyclerView = this.f27571l;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProvince");
        }
        recyclerView.setAdapter(this.f27577s);
        RecyclerView recyclerView2 = this.f27571l;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProvince");
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView3 = this.f27571l;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProvince");
        }
        SpaceViewItemLine cVar2 = cVar;
        recyclerView3.m32970a(cVar2);
        Activity activity2 = this.f26512c;
        Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
        this.f27578t = new CityItemAdapter(activity2);
        RecyclerView recyclerView4 = this.f27572m;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSonCity");
        }
        recyclerView4.setAdapter(this.f27578t);
        RecyclerView recyclerView5 = this.f27572m;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSonCity");
        }
        recyclerView5.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView6 = this.f27572m;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSonCity");
        }
        recyclerView6.m32970a(cVar2);
    }

    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment$floorSearchType$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$e */
    /* loaded from: classes2.dex */
    public static final class C5033e extends AbsHttpCallback {
        C5033e() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<Ad2> ad;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FloorSearchData floorSearchData = (FloorSearchData) JSONUtil.m9779a(result.getData(), FloorSearchData.class);
                LouFengFragment.this.m8238a(floorSearchData);
                ArrayList a = CommonExt.m6454a(new String[0]);
                if (!(floorSearchData == null || (ad = floorSearchData.getAd()) == null)) {
                    for (Ad2 item : ad) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        a.add(item.getCover());
                    }
                }
                LouFengFragment.this.m8227a((ArrayList<String>) a);
                LouFengFragment hVar = LouFengFragment.this;
                Intrinsics.checkExpressionValueIsNotNull(floorSearchData, "floorSearchData");
                hVar.m8224b(floorSearchData);
                LouFengFragment.this.m8211y().setText(floorSearchData.getBulletin());
            }
            LouFengFragment.this.m8212x().mo5905q();
        }
    }

    /* renamed from: K */
    private final void m8244K() {
        HttpHelper2.m8877a().m8797s(new C5033e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8228a(String str, String str2) {
        this.f27580v = str;
        this.f27581w = str2;
        HttpHelper2.m8877a().m8864a(str, str2, this.f26886h, new C5032d());
    }

    /* compiled from: LouFengFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/LouFengFragment$floorList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.h$d */
    /* loaded from: classes2.dex */
    public static final class C5032d extends AbsHttpCallback {
        C5032d() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), FloorListModel.class);
                if (LouFengFragment.this.f26886h == 1) {
                    FloorListAdapter C = LouFengFragment.this.m8252C();
                    if (C != null) {
                        C.replaceAll(b);
                    }
                } else if (b.size() > 0) {
                    FloorListAdapter C2 = LouFengFragment.this.m8252C();
                    if (C2 != null) {
                        C2.addAll(b);
                    }
                } else {
                    LouFengFragment hVar = LouFengFragment.this;
                    hVar.f26886h--;
                }
            } else {
                ToastUtils.m26594a(result.getMessage(), new Object[0]);
            }
            LouFengFragment.this.setStatusComplete();
            LouFengFragment.this.m8212x().mo5905q();
            LouFengFragment.this.m8212x().mo5907p();
        }
    }
}
