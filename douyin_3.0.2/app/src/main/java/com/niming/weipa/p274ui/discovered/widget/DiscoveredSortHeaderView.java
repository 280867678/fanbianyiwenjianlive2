package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.AdGameModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.discovered.adapter.DiscoverRenQiAdapter;
import com.niming.weipa.p274ui.discovered.model.DiscoverBannerModel;
import com.niming.weipa.p274ui.discovered.model.DiscoverRankItem;
import com.niming.weipa.p274ui.discovered.model.DiscoverRenQiHeaderModel;
import com.niming.weipa.utils.BannerImageLoader;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.youth.banner.Banner;
import com.youth.banner.p311a.OnBannerListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredSortHeaderView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0016\u0010\u001f\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\b\u0010#\u001a\u00020\u001aH\u0002J\b\u0010$\u001a\u00020\u001aH\u0014J\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010&\u001a\u00020\u001aH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRenQiHeaderModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter2", "Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiAdapter;", "banner", "Lcom/youth/banner/Banner;", "bannerModels", "", "Lcom/niming/weipa/ui/discovered/model/DiscoverBannerModel;", "ivBannerIcon", "Landroid/widget/ImageView;", "llRenQiContainer", "Landroid/widget/LinearLayout;", "onAdGameClcikListener", "Lcom/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$OnAdGameClcikListener;", "getOnAdGameClcikListener", "()Lcom/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$OnAdGameClcikListener;", "setOnAdGameClcikListener", "(Lcom/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$OnAdGameClcikListener;)V", "rvRenQiListView", "Landroidx/recyclerview/widget/RecyclerView;", "adGame", "", "getAdBanner", "getVideoRankList", "getViewRes", "", "initBanner", "arrayList", "Ljava/util/ArrayList;", "", "initRenQiListView", "initView", "setOnAdGameClickListener", "update", "OnAdGameClcikListener", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView */
/* loaded from: classes2.dex */
public final class DiscoveredSortHeaderView extends BaseAdapterView<DiscoverRenQiHeaderModel> {
    @NotNull

    /* renamed from: a */
    public AbstractC4893a f27207a;

    /* renamed from: b */
    private RecyclerView f27208b;

    /* renamed from: c */
    private Banner f27209c;

    /* renamed from: d */
    private DiscoverRenQiAdapter f27210d;

    /* renamed from: e */
    private LinearLayout f27211e;

    /* renamed from: f */
    private ImageView f27212f;

    /* renamed from: g */
    private List<? extends DiscoverBannerModel> f27213g;

    /* renamed from: h */
    private HashMap f27214h;

    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$OnAdGameClcikListener;", "", "onAdGameClick", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4893a {
        /* renamed from: a */
        void m8645a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "position", "", "OnBannerClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$e */
    /* loaded from: classes2.dex */
    public static final class C4897e implements OnBannerListener {

        /* renamed from: a */
        public static final C4897e f27218a = new C4897e();

        C4897e() {
        }

        @Override // com.youth.banner.p311a.OnBannerListener
        /* renamed from: a */
        public final void mo4049a(int i) {
        }
    }

    /* renamed from: a */
    public View m8659a(int i) {
        if (this.f27214h == null) {
            this.f27214h = new HashMap();
        }
        View view = (View) this.f27214h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27214h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8660a() {
        HashMap hashMap = this.f27214h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_header_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
    }

    public DiscoveredSortHeaderView(@Nullable Context context) {
        super(context);
    }

    /* renamed from: a */
    public static final /* synthetic */ List m8658a(DiscoveredSortHeaderView discoveredSortHeaderView) {
        List<? extends DiscoverBannerModel> list = discoveredSortHeaderView.f27213g;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerModels");
        }
        return list;
    }

    /* renamed from: b */
    public static final /* synthetic */ LinearLayout m8650b(DiscoveredSortHeaderView discoveredSortHeaderView) {
        LinearLayout linearLayout = discoveredSortHeaderView.f27211e;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llRenQiContainer");
        }
        return linearLayout;
    }

    /* renamed from: d */
    public static final /* synthetic */ DiscoverRenQiAdapter m8647d(DiscoveredSortHeaderView discoveredSortHeaderView) {
        DiscoverRenQiAdapter aVar = discoveredSortHeaderView.f27210d;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter2");
        }
        return aVar;
    }

    /* renamed from: e */
    public static final /* synthetic */ ImageView m8646e(DiscoveredSortHeaderView discoveredSortHeaderView) {
        ImageView imageView = discoveredSortHeaderView.f27212f;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBannerIcon");
        }
        return imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.rvRenQiListView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.rvRenQiListView)");
        this.f27208b = (RecyclerView) findViewById;
        View findViewById2 = findViewById(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.banner)");
        this.f27209c = (Banner) findViewById2;
        View findViewById3 = findViewById(R.id.llRenQiContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.llRenQiContainer)");
        this.f27211e = (LinearLayout) findViewById3;
        View findViewById4 = findViewById(R.id.ivBannerIcon);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.ivBannerIcon)");
        this.f27212f = (ImageView) findViewById4;
        ImageView imageView = this.f27212f;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBannerIcon");
        }
        imageView.setOnClickListener(new View$OnClickListenerC4898f());
        getAdBanner();
        getVideoRankList();
        m8649c();
    }

    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$f */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC4898f implements View.OnClickListener {
        View$OnClickListenerC4898f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DiscoveredSortHeaderView.this.getOnAdGameClcikListener().m8645a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8651b() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        this.f27210d = new DiscoverRenQiAdapter(this.context);
        linearLayoutManager.mo11877b(0);
        RecyclerView recyclerView = this.f27208b;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiListView");
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.f27208b;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiListView");
        }
        DiscoverRenQiAdapter aVar = this.f27210d;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter2");
        }
        recyclerView2.setAdapter(aVar);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(4.0f));
        cVar.m6140b(false);
        cVar.m6139c(false);
        RecyclerView recyclerView3 = this.f27208b;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiListView");
        }
        recyclerView3.m32970a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8652a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            Banner banner = this.f27209c;
            if (banner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
            }
            banner.setVisibility(8);
            return;
        }
        Banner banner2 = this.f27209c;
        if (banner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner2.setVisibility(0);
        Banner banner3 = this.f27209c;
        if (banner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner3.m4089a(new BannerImageLoader());
        Banner banner4 = this.f27209c;
        if (banner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner4.m4090a(C4897e.f27218a);
        Banner banner5 = this.f27209c;
        if (banner5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner5.m4079b(arrayList);
        Banner banner6 = this.f27209c;
        if (banner6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        }
        banner6.m4097a();
    }

    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$getAdBanner$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$c */
    /* loaded from: classes2.dex */
    public static final class C4895c extends AbsHttpCallback {
        C4895c() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                DiscoveredSortHeaderView discoveredSortHeaderView = DiscoveredSortHeaderView.this;
                List b = JSONUtil.m9778b(result.getResultStr("data"), DiscoverBannerModel.class);
                Intrinsics.checkExpressionValueIsNotNull(b, "JSONUtil.parseArray(resu…rBannerModel::class.java)");
                discoveredSortHeaderView.f27213g = b;
                ArrayList arrayList = new ArrayList();
                for (DiscoverBannerModel discoverBannerModel : DiscoveredSortHeaderView.m8658a(DiscoveredSortHeaderView.this)) {
                    arrayList.add(discoverBannerModel.getCover_oss_path());
                }
                DiscoveredSortHeaderView.this.m8652a(arrayList);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    private final void getAdBanner() {
        HttpHelper.m9008a().m9016A(new C4895c());
    }

    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$getVideoRankList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$d */
    /* loaded from: classes2.dex */
    public static final class C4896d extends AbsHttpCallback {
        C4896d() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                L.m6387a("DiscoveredSortHeaderView", "result = " + result.getResult());
                List b = JSONUtil.m9778b(result.getResult(), DiscoverRankItem.class);
                if (b == null || b.size() == 0) {
                    DiscoveredSortHeaderView.m8650b(DiscoveredSortHeaderView.this).setVisibility(8);
                    return;
                }
                DiscoveredSortHeaderView.m8650b(DiscoveredSortHeaderView.this).setVisibility(0);
                DiscoveredSortHeaderView.this.m8651b();
                DiscoveredSortHeaderView.m8647d(DiscoveredSortHeaderView.this).replaceAll(b);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    private final void getVideoRankList() {
        HttpHelper.m9008a().m9013C(new C4896d());
    }

    /* compiled from: DiscoveredSortHeaderView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/discovered/widget/DiscoveredSortHeaderView$adGame$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredSortHeaderView$b */
    /* loaded from: classes2.dex */
    public static final class C4894b extends AbsHttpCallback {
        C4894b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AdGameModel adGameModel = (AdGameModel) JSONUtil.m9779a(result.getResult(), AdGameModel.class);
                if (adGameModel == null) {
                    return;
                }
                if (!TextUtils.isEmpty(adGameModel.getBanner_icon())) {
                    DiscoveredSortHeaderView.m8646e(DiscoveredSortHeaderView.this).setVisibility(0);
                    Context context = DiscoveredSortHeaderView.this.getContext();
                    if (context == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(GlideApp.m9644c(context).mo9425b(adGameModel.getBanner_icon()).m25366a(DiscoveredSortHeaderView.m8646e(DiscoveredSortHeaderView.this)), "GlideApp.with(getContext…_icon).into(ivBannerIcon)");
                    return;
                }
                DiscoveredSortHeaderView.m8646e(DiscoveredSortHeaderView.this).setVisibility(8);
                return;
            }
            DiscoveredSortHeaderView.m8646e(DiscoveredSortHeaderView.this).setVisibility(8);
            L.m6387a("adGame", result.getMessage());
        }
    }

    /* renamed from: c */
    private final void m8649c() {
        HttpHelper.m9008a().m9010F(new C4894b());
    }

    @NotNull
    public final AbstractC4893a getOnAdGameClcikListener() {
        AbstractC4893a aVar = this.f27207a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onAdGameClcikListener");
        }
        return aVar;
    }

    public final void setOnAdGameClcikListener(@NotNull AbstractC4893a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f27207a = aVar;
    }

    public final void setOnAdGameClickListener(@NotNull AbstractC4893a onAdGameClcikListener) {
        Intrinsics.checkParameterIsNotNull(onAdGameClcikListener, "onAdGameClcikListener");
        this.f27207a = onAdGameClcikListener;
    }
}
