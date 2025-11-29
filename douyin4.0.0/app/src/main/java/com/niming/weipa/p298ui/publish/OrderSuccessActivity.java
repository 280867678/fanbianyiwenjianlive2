package com.niming.weipa.p298ui.publish;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.alipay.sdk.widget.C1721d;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: OrderSuccessActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/OrderSuccessActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "build", "Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "getBuild", "()Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "setBuild", "(Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;)V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Build", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.OrderSuccessActivity */
/* loaded from: classes2.dex */
public final class OrderSuccessActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6206a f31740a = new C6206a(null);
    @Nullable

    /* renamed from: b */
    private Build f31741b;

    /* renamed from: c */
    private HashMap f31742c;

    @JvmStatic
    /* renamed from: a */
    public static final void m7701a(@NotNull Context context, @NotNull Build build) {
        f31740a.m7698a(context, build);
    }

    /* renamed from: a */
    public View m7702a(int i) {
        if (this.f31742c == null) {
            this.f31742c = new HashMap();
        }
        View view = (View) this.f31742c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31742c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7699b() {
        HashMap hashMap = this.f31742c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_order_success;
    }

    @Nullable
    /* renamed from: a */
    public final Build m7703a() {
        return this.f31741b;
    }

    /* renamed from: a */
    public final void m7700a(@Nullable Build build) {
        this.f31741b = build;
    }

    /* compiled from: OrderSuccessActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "build", "Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.OrderSuccessActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6206a {
        private C6206a() {
        }

        public /* synthetic */ C6206a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7698a(@NotNull Context context, @NotNull Build build) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(build, "build");
            context.startActivity(new Intent(context, OrderSuccessActivity.class).putExtra("build", build));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f31741b = (Build) getIntent().getSerializableExtra("build");
        initTitle((TitleView) m7702a(C5205R.C5207id.titleView));
        TextView tvOrderSuccess = (TextView) m7702a(C5205R.C5207id.tvOrderSuccess);
        Intrinsics.checkExpressionValueIsNotNull(tvOrderSuccess, "tvOrderSuccess");
        Build build = this.f31741b;
        String str = null;
        tvOrderSuccess.setText(build != null ? build.getTitle() : null);
        TextView tvInfo = (TextView) m7702a(C5205R.C5207id.tvInfo);
        Intrinsics.checkExpressionValueIsNotNull(tvInfo, "tvInfo");
        Build build2 = this.f31741b;
        tvInfo.setText(build2 != null ? build2.getTipOne() : null);
        TextView tvTipTwo = (TextView) m7702a(C5205R.C5207id.tvTipTwo);
        Intrinsics.checkExpressionValueIsNotNull(tvTipTwo, "tvTipTwo");
        Build build3 = this.f31741b;
        tvTipTwo.setText(build3 != null ? build3.getTipTwo() : null);
        Button btnOrderDateList = (Button) m7702a(C5205R.C5207id.btnOrderDateList);
        Intrinsics.checkExpressionValueIsNotNull(btnOrderDateList, "btnOrderDateList");
        Build build4 = this.f31741b;
        btnOrderDateList.setText(build4 != null ? build4.getBtnOneText() : null);
        Button btnOrderContinue = (Button) m7702a(C5205R.C5207id.btnOrderContinue);
        Intrinsics.checkExpressionValueIsNotNull(btnOrderContinue, "btnOrderContinue");
        Build build5 = this.f31741b;
        if (build5 != null) {
            str = build5.getBtnTwoText();
        }
        btnOrderContinue.setText(str);
        ((Button) m7702a(C5205R.C5207id.btnOrderDateList)).setOnClickListener(new View$OnClickListenerC6207b());
        ((Button) m7702a(C5205R.C5207id.btnOrderContinue)).setOnClickListener(new View$OnClickListenerC6208c());
    }

    /* compiled from: OrderSuccessActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.OrderSuccessActivity$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6207b implements View.OnClickListener {
        View$OnClickListenerC6207b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<Activity, Unit> btnOneClick;
            Build a = OrderSuccessActivity.this.m7703a();
            if (a != null && (btnOneClick = a.getBtnOneClick()) != null) {
                btnOneClick.invoke(OrderSuccessActivity.this);
            }
        }
    }

    /* compiled from: OrderSuccessActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.OrderSuccessActivity$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6208c implements View.OnClickListener {
        View$OnClickListenerC6208c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<Activity, Unit> btnTwoClick;
            Build a = OrderSuccessActivity.this.m7703a();
            if (a != null && (btnTwoClick = a.getBtnTwoClick()) != null) {
                btnTwoClick.invoke(OrderSuccessActivity.this);
            }
        }
    }

    /* compiled from: OrderSuccessActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010#\u001a\u00020\u0000J+\u0010\u0012\u001a\u00020\u00002#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nJ+\u0010\u001a\u001a\u00020\u00002#\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nR7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017¨\u0006$"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "Ljava/io/Serializable;", "title", "", "tipOne", "tipTwo", "btnOneText", "btnTwoText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "btnOneClick", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lkotlin/ParameterName;", "name", "activity", "", "getBtnOneClick", "()Lkotlin/jvm/functions/Function1;", "setBtnOneClick", "(Lkotlin/jvm/functions/Function1;)V", "getBtnOneText", "()Ljava/lang/String;", "setBtnOneText", "(Ljava/lang/String;)V", "btnTwoClick", "getBtnTwoClick", "setBtnTwoClick", "getBtnTwoText", "setBtnTwoText", "getTipOne", "setTipOne", "getTipTwo", "setTipTwo", "getTitle", C1721d.f11582f, "build", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.OrderSuccessActivity$Build */
    /* loaded from: classes2.dex */
    public static final class Build implements Serializable {
        @Nullable
        private Function1<? super Activity, Unit> btnOneClick;
        @NotNull
        private String btnOneText;
        @Nullable
        private Function1<? super Activity, Unit> btnTwoClick;
        @NotNull
        private String btnTwoText;
        @NotNull
        private String tipOne;
        @NotNull
        private String tipTwo;
        @NotNull
        private String title;

        public Build(@NotNull String title, @NotNull String tipOne, @NotNull String tipTwo, @NotNull String btnOneText, @NotNull String btnTwoText) {
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intrinsics.checkParameterIsNotNull(tipOne, "tipOne");
            Intrinsics.checkParameterIsNotNull(tipTwo, "tipTwo");
            Intrinsics.checkParameterIsNotNull(btnOneText, "btnOneText");
            Intrinsics.checkParameterIsNotNull(btnTwoText, "btnTwoText");
            this.title = title;
            this.tipOne = tipOne;
            this.tipTwo = tipTwo;
            this.btnOneText = btnOneText;
            this.btnTwoText = btnTwoText;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final void setTitle(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.title = str;
        }

        @NotNull
        public final String getTipOne() {
            return this.tipOne;
        }

        public final void setTipOne(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.tipOne = str;
        }

        @NotNull
        public final String getTipTwo() {
            return this.tipTwo;
        }

        public final void setTipTwo(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.tipTwo = str;
        }

        @NotNull
        public final String getBtnOneText() {
            return this.btnOneText;
        }

        public final void setBtnOneText(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.btnOneText = str;
        }

        @NotNull
        public final String getBtnTwoText() {
            return this.btnTwoText;
        }

        public final void setBtnTwoText(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.btnTwoText = str;
        }

        @Nullable
        public final Function1<Activity, Unit> getBtnOneClick() {
            return this.btnOneClick;
        }

        /* renamed from: setBtnOneClick  reason: collision with other method in class */
        public final void m43939setBtnOneClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnOneClick = function1;
        }

        @Nullable
        public final Function1<Activity, Unit> getBtnTwoClick() {
            return this.btnTwoClick;
        }

        /* renamed from: setBtnTwoClick  reason: collision with other method in class */
        public final void m43940setBtnTwoClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnTwoClick = function1;
        }

        @NotNull
        public final Build setBtnOneClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnOneClick = function1;
            return this;
        }

        @NotNull
        public final Build setBtnTwoClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnTwoClick = function1;
            return this;
        }

        @NotNull
        public final Build build() {
            return new Build(this.title, this.tipOne, this.tipTwo, this.btnOneText, this.btnTwoText);
        }
    }
}
