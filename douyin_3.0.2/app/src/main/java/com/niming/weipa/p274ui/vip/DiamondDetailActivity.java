package com.niming.weipa.p274ui.vip;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.dialog.C4798a;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.p274ui.vip.adapter.DiamondDetailAdapter;
import com.niming.weipa.utils.FireBaseUtil;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailActivity.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\nJ\b\u0010\u0011\u001a\u00020\nH\u0002J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001b"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;)V", "filterLabel", "", "vipListsModel", "", "Lcom/niming/weipa/model/VipListsModel;", "getViewRes", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "vipLists", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity */
/* loaded from: classes2.dex */
public final class DiamondDetailActivity extends BaseActivity {

    /* renamed from: b */
    public static final C5405a f28780b = new C5405a(null);
    @NotNull

    /* renamed from: a */
    public DiamondDetailAdapter f28781a;

    /* renamed from: c */
    private HashMap f28782c;

    /* renamed from: a */
    public View m6765a(int i) {
        if (this.f28782c == null) {
            this.f28782c = new HashMap();
        }
        View view = (View) this.f28782c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28782c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m6757e() {
        HashMap hashMap = this.f28782c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_diamond_detail;
    }

    @NotNull
    /* renamed from: a */
    public final DiamondDetailAdapter m6766a() {
        DiamondDetailAdapter bVar = this.f28781a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m6762a(@NotNull DiamondDetailAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f28781a = bVar;
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailActivity$Companion;", "", "()V", TtmlNode.f17432L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5405a {
        private C5405a() {
        }

        public /* synthetic */ C5405a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m6755a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DiamondDetailActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        initTitle((TitleView) m6765a(C4800R.C4802id.titleView), "鑽石充值");
        ((TitleView) m6765a(C4800R.C4802id.titleView)).m9349c();
        TitleView titleView = (TitleView) m6765a(C4800R.C4802id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(R.color.color_bright_blue));
        ((TitleView) m6765a(C4800R.C4802id.titleView)).m9353a("充值記錄", new View$OnClickListenerC5407c());
        ImageLoaderUtils.m9146d(this, (int) R.drawable.diamond_top_bg, (ImageView) m6765a(C4800R.C4802id.ivDiamondBg));
        TextView tvDiamondNum = (TextView) m6765a(C4800R.C4802id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        tvDiamondNum.setText(String.valueOf(userInfo2.getCoins()));
        ((TextView) m6765a(C4800R.C4802id.tvDiamondDetail)).setOnClickListener(new View$OnClickListenerC5408d());
        m6760b();
        m6756f();
        m6759c();
        m6758d();
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5407c implements View.OnClickListener {
        View$OnClickListenerC5407c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("VIP充值-点击充值记录");
            VipBuyRecordActivity.m6742a(DiamondDetailActivity.this.activity);
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5408d implements View.OnClickListener {
        View$OnClickListenerC5408d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DiamondDetailDetailActivity.f28788b.m6744a(DiamondDetailActivity.this);
        }
    }

    /* renamed from: f */
    private final void m6756f() {
        this.f28781a = new DiamondDetailAdapter(this);
        RecyclerView recyclerView = (RecyclerView) m6765a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        DiamondDetailAdapter bVar = this.f28781a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(bVar);
        RecyclerView recyclerView2 = (RecyclerView) m6765a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        C4798a aVar = new C4798a(this.activity, 1);
        Drawable a = ContextCompat.m35941a(this.activity, (int) R.drawable.vip_recharge_diveder);
        if (a == null) {
            Intrinsics.throwNpe();
        }
        aVar.m9187a(a);
        ((RecyclerView) m6765a(C4800R.C4802id.recyclerView)).m32970a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5406b implements View.OnClickListener {
        View$OnClickListenerC5406b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("VIP充值-点击兑换中心");
            ExchangeCentreActivity.m8593a(DiamondDetailActivity.this.activity);
        }
    }

    /* renamed from: b */
    public final void m6760b() {
        ((LinearLayout) m6765a(C4800R.C4802id.llCenterOfChange)).setOnClickListener(new View$OnClickListenerC5406b());
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        m6758d();
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$refreshData$1", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", C1509d.f10053g, "", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5409e implements OnRefreshListener {
        C5409e() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public void mo5888a_(@NotNull RefreshLayout refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            DiamondDetailActivity.this.m6758d();
        }
    }

    /* renamed from: c */
    public final void m6759c() {
        ((XRefreshLayout) m6765a(C4800R.C4802id.refreshLayout)).mo5928b(new C5409e());
    }

    /* renamed from: d */
    public final void m6758d() {
        setStatusLoading((XRefreshLayout) m6765a(C4800R.C4802id.refreshLayout));
        HttpHelper2.m8877a().m8810m(new C5410f());
    }

    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$vipLists$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5410f extends AbsHttpCallback {
        C5410f() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel> vipListsModel = JSONUtil.m9778b(result.getDataStr("package"), VipListsModel.class);
                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                diamondDetailActivity.m6761a(vipListsModel);
                DiamondDetailActivity.this.m6766a().setData(vipListsModel);
                DiamondDetailActivity.this.setStatusComplete();
                return;
            }
            DiamondDetailActivity.this.setStatusNetworkError();
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m6761a(@NotNull List<? extends VipListsModel> vipListsModel) {
        Intrinsics.checkParameterIsNotNull(vipListsModel, "vipListsModel");
        if (!vipListsModel.isEmpty()) {
            VipListsModel vipListsModel2 = (VipListsModel) vipListsModel.get(0);
            int size = vipListsModel.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                VipListsModel vipListsModel3 = (VipListsModel) vipListsModel.get(i2);
                String price = vipListsModel3.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price, "itemModel.price");
                int parseInt = Integer.parseInt(price);
                String price2 = vipListsModel2.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price2, "item.price");
                if (parseInt > Integer.parseInt(price2)) {
                    i = i2;
                    vipListsModel2 = vipListsModel3;
                }
            }
            ((VipListsModel) vipListsModel.get(i)).setShowLabel(true);
        }
    }
}
