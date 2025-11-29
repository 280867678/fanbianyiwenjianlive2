package com.niming.weipa.p274ui.vip;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lihang.ShadowLayout;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.dialog.C4798a;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.p274ui.vip.adapter.VipDetail3Adapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.BannerImageLoader;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import com.youth.banner.Banner;
import com.youth.banner.p311a.OnBannerListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipDetailActivity3.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010\u001a\u001a\u00020\u0011J\b\u0010\u001b\u001a\u00020\u0011H\u0002J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0006\u0010\"\u001a\u00020\u0011J\u0006\u0010#\u001a\u00020\u0011R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006%"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/VipDetailActivity3;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/VipDetail3Adapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/VipDetail3Adapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/VipDetail3Adapter;)V", "admodelList", "", "Lcom/niming/weipa/model/Ad2;", "getAdmodelList", "()Ljava/util/List;", "setAdmodelList", "(Ljava/util/List;)V", "filterLabel", "", "vipListsModel", "Lcom/niming/weipa/model/VipListsModel;", "getViewRes", "", "initBanner", "arrayList", "Ljava/util/ArrayList;", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "vipLists", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3 */
/* loaded from: classes2.dex */
public final class VipDetailActivity3 extends BaseActivity {

    /* renamed from: b */
    public static final C5418a f28800b = new C5418a(null);
    @NotNull

    /* renamed from: a */
    public VipDetail3Adapter f28801a;
    @Nullable

    /* renamed from: c */
    private List<? extends Ad2> f28802c;

    /* renamed from: d */
    private HashMap f28803d;

    /* renamed from: a */
    public View m6734a(int i) {
        if (this.f28803d == null) {
            this.f28803d = new HashMap();
        }
        View view = (View) this.f28803d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28803d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f */
    public void m6722f() {
        HashMap hashMap = this.f28803d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_vip_detail3;
    }

    @NotNull
    /* renamed from: a */
    public final VipDetail3Adapter m6735a() {
        VipDetail3Adapter gVar = this.f28801a;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return gVar;
    }

    /* renamed from: a */
    public final void m6730a(@NotNull VipDetail3Adapter gVar) {
        Intrinsics.checkParameterIsNotNull(gVar, "<set-?>");
        this.f28801a = gVar;
    }

    /* renamed from: a */
    public final void m6728a(@Nullable List<? extends Ad2> list) {
        this.f28802c = list;
    }

    @Nullable
    /* renamed from: b */
    public final List<Ad2> m6727b() {
        return this.f28802c;
    }

    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/VipDetailActivity3$Companion;", "", "()V", TtmlNode.f17432L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$a */
    /* loaded from: classes2.dex */
    public static final class C5418a {
        private C5418a() {
        }

        public /* synthetic */ C5418a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m6720a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, VipDetailActivity3.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        initTitle((TitleView) m6734a(C4800R.C4802id.titleView), "VIP充值");
        TitleView titleView = (TitleView) m6734a(C4800R.C4802id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(R.color.color_bright_blue));
        ((TitleView) m6734a(C4800R.C4802id.titleView)).m9353a("充值記錄", new View$OnClickListenerC5421d());
        m6725c();
        m6721g();
        m6724d();
        m6723e();
    }

    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5421d implements View.OnClickListener {
        View$OnClickListenerC5421d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("VIP充值-点击充值记录");
            VipBuyRecordActivity.m6742a(VipDetailActivity3.this.activity);
        }
    }

    /* renamed from: g */
    private final void m6721g() {
        this.f28801a = new VipDetail3Adapter(this);
        RecyclerView recyclerView = (RecyclerView) m6734a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        VipDetail3Adapter gVar = this.f28801a;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(gVar);
        RecyclerView recyclerView2 = (RecyclerView) m6734a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        C4798a aVar = new C4798a(this.activity, 1);
        Drawable a = ContextCompat.m35941a(this.activity, (int) R.drawable.vip_recharge_diveder);
        if (a == null) {
            Intrinsics.throwNpe();
        }
        aVar.m9187a(a);
        ((RecyclerView) m6734a(C4800R.C4802id.recyclerView)).m32970a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5420c implements View.OnClickListener {
        View$OnClickListenerC5420c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("VIP充值-点击兑换中心");
            ExchangeCentreActivity.m8593a(VipDetailActivity3.this.activity);
        }
    }

    /* renamed from: c */
    public final void m6725c() {
        ((LinearLayout) m6734a(C4800R.C4802id.llCenterOfChange)).setOnClickListener(new View$OnClickListenerC5420c());
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        m6723e();
    }

    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/vip/VipDetailActivity3$refreshData$1", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", C1509d.f10053g, "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$e */
    /* loaded from: classes2.dex */
    public static final class C5422e implements OnRefreshListener {
        C5422e() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public void mo5888a_(@NotNull RefreshLayout refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            VipDetailActivity3.this.m6723e();
        }
    }

    /* renamed from: d */
    public final void m6724d() {
        ((XRefreshLayout) m6734a(C4800R.C4802id.refreshLayout)).mo5928b(new C5422e());
    }

    /* renamed from: e */
    public final void m6723e() {
        setStatusLoading((XRefreshLayout) m6734a(C4800R.C4802id.refreshLayout));
        HttpHelper2.m8877a().m8848c(new C5423f());
    }

    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/vip/VipDetailActivity3$vipLists$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$f */
    /* loaded from: classes2.dex */
    public static final class C5423f extends AbsHttpCallback {
        C5423f() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel> vipListsModel = JSONUtil.m9778b(result.getDataStr("package"), VipListsModel.class);
                VipDetailActivity3.this.m6728a(JSONUtil.m9778b(result.getDataStr(RecommendModel.CLIENT_MODULE_AD), Ad2.class));
                VipDetailActivity3 vipDetailActivity3 = VipDetailActivity3.this;
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                vipDetailActivity3.m6726b(vipListsModel);
                List<Ad2> b = VipDetailActivity3.this.m6727b();
                if (b == null || b.size() != 0) {
                    ShadowLayout bannerContainer = (ShadowLayout) VipDetailActivity3.this.m6734a(C4800R.C4802id.bannerContainer);
                    Intrinsics.checkExpressionValueIsNotNull(bannerContainer, "bannerContainer");
                    bannerContainer.setVisibility(0);
                    ArrayList a = CommonExt.m6454a(new String[0]);
                    List<Ad2> b2 = VipDetailActivity3.this.m6727b();
                    if (b2 == null) {
                        Intrinsics.throwNpe();
                    }
                    for (Ad2 ad2 : b2) {
                        a.add(ad2.getCover());
                    }
                    VipDetailActivity3.this.m6729a((ArrayList<String>) a);
                } else {
                    ShadowLayout bannerContainer2 = (ShadowLayout) VipDetailActivity3.this.m6734a(C4800R.C4802id.bannerContainer);
                    Intrinsics.checkExpressionValueIsNotNull(bannerContainer2, "bannerContainer");
                    bannerContainer2.setVisibility(8);
                }
                VipDetailActivity3.this.m6735a().setData(vipListsModel);
                VipDetailActivity3.this.setStatusComplete();
                return;
            }
            VipDetailActivity3.this.setStatusNetworkError();
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    public final void m6726b(@NotNull List<? extends VipListsModel> vipListsModel) {
        Intrinsics.checkParameterIsNotNull(vipListsModel, "vipListsModel");
        if (!vipListsModel.isEmpty()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6729a(ArrayList<String> arrayList) {
        if (arrayList.size() == 0) {
            ShadowLayout bannerContainer = (ShadowLayout) m6734a(C4800R.C4802id.bannerContainer);
            Intrinsics.checkExpressionValueIsNotNull(bannerContainer, "bannerContainer");
            bannerContainer.setVisibility(8);
            return;
        }
        ShadowLayout bannerContainer2 = (ShadowLayout) m6734a(C4800R.C4802id.bannerContainer);
        Intrinsics.checkExpressionValueIsNotNull(bannerContainer2, "bannerContainer");
        bannerContainer2.setVisibility(0);
        ((Banner) m6734a(C4800R.C4802id.banner)).m4089a(new BannerImageLoader());
        ((Banner) m6734a(C4800R.C4802id.banner)).m4090a(new C5419b());
        ((Banner) m6734a(C4800R.C4802id.banner)).m4079b(arrayList);
        ((Banner) m6734a(C4800R.C4802id.banner)).m4097a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipDetailActivity3.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "position", "", "OnBannerClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.VipDetailActivity3$b */
    /* loaded from: classes2.dex */
    public static final class C5419b implements OnBannerListener {
        C5419b() {
        }

        @Override // com.youth.banner.p311a.OnBannerListener
        /* renamed from: a */
        public final void mo4049a(int i) {
            Ad2 ad2;
            Activity activity = VipDetailActivity3.this.activity;
            List<Ad2> b = VipDetailActivity3.this.m6727b();
            ActivityJumpUtil.m6492a(activity, (b == null || (ad2 = b.get(i)) == null) ? null : ad2.getLink(), false);
        }
    }
}
