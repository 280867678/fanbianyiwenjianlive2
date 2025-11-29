package com.niming.weipa.ui.vip;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.monter.alipay.a;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.BuyVipModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.DiamondDetailDetailActivity;
import com.niming.weipa.ui.vip.PayWaitingActivity;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.VipPayTypeDialogFragment2;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0006\u0010\u001a\u001a\u00020\u0010J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010 \u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0006\u0010#\u001a\u00020\u0010J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0015H\u0002J\u000e\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0013J\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0019R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006,"}, d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailAdapter;)V", "buyVipModel", "Lcom/niming/weipa/model/BuyVipModel;", "getBuyVipModel", "()Lcom/niming/weipa/model/BuyVipModel;", "setBuyVipModel", "(Lcom/niming/weipa/model/BuyVipModel;)V", "filterLabel", "", "vipListsModel", "", "Lcom/niming/weipa/model/VipListsModel;", "getSubUtilSimple", "", "soap", "rgex", "getViewRes", "", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentPayWait", "onErrorClick", "v", "Landroid/view/View;", "refreshData", "showErrorPay", NotificationCompat.n0, "showPayDialog", "data", "vipLists", "vipRecharge", "amount", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiamondDetailActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @NotNull
    public com.niming.weipa.ui.vip.b.b o0;
    @Nullable
    private BuyVipModel p0;
    private HashMap q0;

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DiamondDetailActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                DiamondDetailActivity.this.c().notifyDataSetHasChanged();
                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                VipListsModel vipListsModel = diamondDetailActivity.c().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "adapter.data[position]");
                diamondDetailActivity.a(vipListsModel);
            }
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q.b().c("VIP充值-点击充值记录");
            VipBuyRecordActivity.a(((com.niming.framework.base.BaseActivity) DiamondDetailActivity.this).activity, VipBuyRecordActivity.r0);
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DiamondDetailDetailActivity.a aVar = DiamondDetailDetailActivity.v0;
            aVar.a(DiamondDetailActivity.this, aVar.a());
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.d {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(@NotNull j refreshLayout) {
            Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
            DiamondDetailActivity.this.i();
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements NoticeAppDialogFragment.a {
        f() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "dialog", "Lcom/niming/weipa/widget/VipPayTypeDialogFragment2;", "kotlin.jvm.PlatformType", "modelId", "", "paymentId", "", "clickPay"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class g implements VipPayTypeDialogFragment2.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VipListsModel f9196b;

        /* compiled from: DiamondDetailActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/niming/weipa/ui/vip/DiamondDetailActivity$showPayDialog$1$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ VipPayTypeDialogFragment2 f9198b;

            /* compiled from: DiamondDetailActivity.kt */
            /* renamed from: com.niming.weipa.ui.vip.DiamondDetailActivity$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public static final class C0342a implements a.b {
                C0342a() {
                }

                @Override // com.monter.alipay.a.b
                public void a(@Nullable String str) {
                    boolean equals$default;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.link = ");
                    BuyVipModel d2 = DiamondDetailActivity.this.d();
                    sb.append(d2 != null ? d2.getLink() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    equals$default = StringsKt__StringsJVMKt.equals$default(DiamondDetailActivity.this.a(str, "resultStatus=\\{(.+?)\\}"), "9000", false, 2, null);
                    if (equals$default) {
                        ToastUtils.b("支付成功，尽情玩耍吧！", new Object[0]);
                    } else {
                        ToastUtils.b("支付未完成", new Object[0]);
                    }
                }
            }

            a(VipPayTypeDialogFragment2 vipPayTypeDialogFragment2) {
                this.f9198b = vipPayTypeDialogFragment2;
            }

            @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
            public void onFinish() {
                super.onFinish();
                DiamondDetailActivity.this.dismissDialog();
                VipPayTypeDialogFragment2 dialog = this.f9198b;
                Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
                View o = dialog.o();
                Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
                o.setEnabled(true);
            }

            @Override // com.niming.weipa.e.a
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.f9198b.dismissAllowingStateLoss();
                if (result.isOk()) {
                    DiamondDetailActivity.this.a((BuyVipModel) com.niming.framework.b.g.b(result.getData(), BuyVipModel.class));
                    BuyVipModel d2 = DiamondDetailActivity.this.d();
                    if (d2 != null) {
                        d2.setPrice(g.this.f9196b.getPrice().toString());
                    }
                    Object[] objArr = new Object[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("buyVipModel.type = ");
                    BuyVipModel d3 = DiamondDetailActivity.this.d();
                    String str = null;
                    sb.append(d3 != null ? d3.getType() : null);
                    objArr[0] = sb.toString();
                    LogUtils.b(objArr);
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("buyVipModel.link = ");
                    BuyVipModel d4 = DiamondDetailActivity.this.d();
                    sb2.append(d4 != null ? d4.getLink() : null);
                    objArr2[0] = sb2.toString();
                    LogUtils.b(objArr2);
                    BuyVipModel d5 = DiamondDetailActivity.this.d();
                    String type = d5 != null ? d5.getType() : null;
                    if (type != null) {
                        int hashCode = type.hashCode();
                        if (hashCode != -1414960566) {
                            if (hashCode != -791770330) {
                                if (hashCode == 116079 && type.equals("url")) {
                                    BuyVipModel d6 = DiamondDetailActivity.this.d();
                                    if (Intrinsics.areEqual(d6 != null ? d6.getJump() : null, "y")) {
                                        try {
                                            if (DiamondDetailActivity.this.d() != null) {
                                                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                                                BuyVipModel d7 = DiamondDetailActivity.this.d();
                                                if (d7 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                diamondDetailActivity.b(d7);
                                            }
                                            BuyVipModel d8 = DiamondDetailActivity.this.d();
                                            if (d8 != null) {
                                                str = d8.getLink();
                                            }
                                            DiamondDetailActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                                        } catch (Exception unused) {
                                        }
                                    } else {
                                        ToastUtils.c("购买成功 - -", new Object[0]);
                                        DiamondDetailActivity.this.finish();
                                    }
                                }
                            } else if (type.equals("wechat")) {
                                ToastUtils.c("尚未开通", new Object[0]);
                            }
                        } else if (type.equals("alipay")) {
                            com.monter.alipay.a a2 = com.monter.alipay.a.a();
                            BuyVipModel d9 = DiamondDetailActivity.this.d();
                            if (d9 != null) {
                                str = d9.getLink();
                            }
                            a2.a(str, ((com.niming.framework.base.BaseActivity) DiamondDetailActivity.this).activity, new C0342a());
                        }
                    }
                } else {
                    DiamondDetailActivity diamondDetailActivity2 = DiamondDetailActivity.this;
                    String message = result.getMessage();
                    Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                    diamondDetailActivity2.b(message);
                }
            }
        }

        g(VipListsModel vipListsModel) {
            this.f9196b = vipListsModel;
        }

        @Override // com.niming.weipa.widget.VipPayTypeDialogFragment2.b
        public final void a(VipPayTypeDialogFragment2 dialog, int i, String str) {
            DiamondDetailActivity.this.showDialog("加载中..");
            Intrinsics.checkExpressionValueIsNotNull(dialog, "dialog");
            View o = dialog.o();
            Intrinsics.checkExpressionValueIsNotNull(o, "dialog.tvPay");
            o.setEnabled(false);
            com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
            String price = this.f9196b.getPrice();
            Intrinsics.checkExpressionValueIsNotNull(price, "data.price");
            b2.a(Integer.parseInt(price), i, str, 2, new a(dialog));
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VipListsModel> vipListsModel = com.niming.framework.b.g.a(result.getDataStr("package"), VipListsModel.class);
                DiamondDetailActivity diamondDetailActivity = DiamondDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(vipListsModel, "vipListsModel");
                diamondDetailActivity.c(vipListsModel);
                DiamondDetailActivity.this.c().setData(vipListsModel);
                DiamondDetailActivity.this.setStatusComplete();
                return;
            }
            DiamondDetailActivity.this.setStatusNetworkError();
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: DiamondDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            DiamondDetailActivity.this.dismissDialog();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                com.niming.framework.b.g.a(result.getData(), VipListsModel.PaymentBean.class);
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void j() {
        this.o0 = new com.niming.weipa.ui.vip.b.b(this);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        com.niming.weipa.ui.vip.b.b bVar = this.o0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(bVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 2));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(15.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.vip.b.b bVar2 = this.o0;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar2.setOnItemClickListener(new b());
    }

    public View a(int i2) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.q0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void b(int i2) {
        showDialog();
        com.niming.weipa.e.c.b().N(i2, new i());
    }

    @NotNull
    public final com.niming.weipa.ui.vip.b.b c() {
        com.niming.weipa.ui.vip.b.b bVar = this.o0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    @Nullable
    public final BuyVipModel d() {
        return this.p0;
    }

    public final void g() {
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_diamond_detail;
    }

    public final void h() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new e());
    }

    public final void i() {
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        b2.x(userInfo2.getIs_vip(), new h());
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        initTitle((TitleView) a(R.id.titleView), "钻石充值");
        ((TitleView) a(R.id.titleView)).a();
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_bright_blue));
        ((TitleView) a(R.id.titleView)).b("充值记录", new c());
        TextView tvDiamondNum = (TextView) a(R.id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        tvDiamondNum.setText(String.valueOf(userInfo2.getCoins()));
        ((TextView) a(R.id.tvDiamondDetail)).setOnClickListener(new d());
        g();
        j();
        h();
        i();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.f
    public void onErrorClick(@Nullable View view) {
        super.onErrorClick(view);
        i();
    }

    public final void c(@NotNull List<? extends VipListsModel> vipListsModel) {
        Intrinsics.checkParameterIsNotNull(vipListsModel, "vipListsModel");
        if (!vipListsModel.isEmpty()) {
            VipListsModel vipListsModel2 = (VipListsModel) vipListsModel.get(0);
            int size = vipListsModel.size();
            for (int i2 = 0; i2 < size; i2++) {
                VipListsModel vipListsModel3 = (VipListsModel) vipListsModel.get(i2);
                String price = vipListsModel3.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price, "itemModel.price");
                int parseInt = Integer.parseInt(price);
                String price2 = vipListsModel2.getPrice();
                Intrinsics.checkExpressionValueIsNotNull(price2, "item.price");
                if (parseInt > Integer.parseInt(price2)) {
                    vipListsModel2 = vipListsModel3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a(str, "好的");
        a2.a(new f());
        a2.c(this.activity);
    }

    public final void a(@NotNull com.niming.weipa.ui.vip.b.b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.o0 = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(BuyVipModel buyVipModel) {
        PayWaitingActivity.a aVar = PayWaitingActivity.q0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity, buyVipModel);
    }

    public final void a(@Nullable BuyVipModel buyVipModel) {
        this.p0 = buyVipModel;
    }

    public final void a(@NotNull VipListsModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        new VipPayTypeDialogFragment2.a().b(data.getPrice()).a(com.niming.framework.b.g.a(data)).a().a(new g(data)).c(this.activity);
    }

    @Nullable
    public final String a(@Nullable String str, @Nullable String str2) {
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }
}
