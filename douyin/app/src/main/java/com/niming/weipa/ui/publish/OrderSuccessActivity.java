package com.niming.weipa.ui.publish;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.alipay.sdk.widget.d;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.wechat.zeroone_twenty_five_0125.R;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/niming/weipa/ui/publish/OrderSuccessActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "build", "Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "getBuild", "()Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "setBuild", "(Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;)V", "getViewRes", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "Build", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class OrderSuccessActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @Nullable
    private Build o0;
    private HashMap p0;

    /* compiled from: OrderSuccessActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010#\u001a\u00020\u0000J+\u0010\u0012\u001a\u00020\u00002#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nJ+\u0010\u001a\u001a\u00020\u00002#\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nR7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R7\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017¨\u0006$"}, d2 = {"Lcom/niming/weipa/ui/publish/OrderSuccessActivity$Build;", "Ljava/io/Serializable;", "title", "", "tipOne", "tipTwo", "btnOneText", "btnTwoText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "btnOneClick", "Lkotlin/Function1;", "Landroid/app/Activity;", "Lkotlin/ParameterName;", "name", "activity", "", "getBtnOneClick", "()Lkotlin/jvm/functions/Function1;", "setBtnOneClick", "(Lkotlin/jvm/functions/Function1;)V", "getBtnOneText", "()Ljava/lang/String;", "setBtnOneText", "(Ljava/lang/String;)V", "btnTwoClick", "getBtnTwoClick", "setBtnTwoClick", "getBtnTwoText", "setBtnTwoText", "getTipOne", "setTipOne", "getTipTwo", "setTipTwo", "getTitle", d.C0, "build", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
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
        public final Build build() {
            return new Build(this.title, this.tipOne, this.tipTwo, this.btnOneText, this.btnTwoText);
        }

        @Nullable
        public final Function1<Activity, Unit> getBtnOneClick() {
            return this.btnOneClick;
        }

        @NotNull
        public final String getBtnOneText() {
            return this.btnOneText;
        }

        @Nullable
        public final Function1<Activity, Unit> getBtnTwoClick() {
            return this.btnTwoClick;
        }

        @NotNull
        public final String getBtnTwoText() {
            return this.btnTwoText;
        }

        @NotNull
        public final String getTipOne() {
            return this.tipOne;
        }

        @NotNull
        public final String getTipTwo() {
            return this.tipTwo;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: setBtnOneClick  reason: collision with other method in class */
        public final void m7setBtnOneClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnOneClick = function1;
        }

        public final void setBtnOneText(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.btnOneText = str;
        }

        /* renamed from: setBtnTwoClick  reason: collision with other method in class */
        public final void m8setBtnTwoClick(@Nullable Function1<? super Activity, Unit> function1) {
            this.btnTwoClick = function1;
        }

        public final void setBtnTwoText(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.btnTwoText = str;
        }

        public final void setTipOne(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.tipOne = str;
        }

        public final void setTipTwo(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.tipTwo = str;
        }

        public final void setTitle(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.title = str;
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
    }

    /* compiled from: OrderSuccessActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull Build build) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(build, "build");
            context.startActivity(new Intent(context, OrderSuccessActivity.class).putExtra("build", build));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: OrderSuccessActivity.kt */
    /* loaded from: classes2.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<Activity, Unit> btnOneClick;
            Build c2 = OrderSuccessActivity.this.c();
            if (c2 != null && (btnOneClick = c2.getBtnOneClick()) != null) {
                btnOneClick.invoke(OrderSuccessActivity.this);
            }
        }
    }

    /* compiled from: OrderSuccessActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1<Activity, Unit> btnTwoClick;
            Build c2 = OrderSuccessActivity.this.c();
            if (c2 != null && (btnTwoClick = c2.getBtnTwoClick()) != null) {
                btnTwoClick.invoke(OrderSuccessActivity.this);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull Build build) {
        q0.a(context, build);
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@Nullable Build build) {
        this.o0 = build;
    }

    public void b() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final Build c() {
        return this.o0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return R.layout.activity_order_success;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.o0 = (Build) getIntent().getSerializableExtra("build");
        initTitle((TitleView) a(com.niming.weipa.R.id.titleView));
        TextView tvOrderSuccess = (TextView) a(com.niming.weipa.R.id.tvOrderSuccess);
        Intrinsics.checkExpressionValueIsNotNull(tvOrderSuccess, "tvOrderSuccess");
        Build build = this.o0;
        String str = null;
        tvOrderSuccess.setText(build != null ? build.getTitle() : null);
        TextView tvInfo = (TextView) a(com.niming.weipa.R.id.tvInfo);
        Intrinsics.checkExpressionValueIsNotNull(tvInfo, "tvInfo");
        Build build2 = this.o0;
        tvInfo.setText(build2 != null ? build2.getTipOne() : null);
        TextView tvTipTwo = (TextView) a(com.niming.weipa.R.id.tvTipTwo);
        Intrinsics.checkExpressionValueIsNotNull(tvTipTwo, "tvTipTwo");
        Build build3 = this.o0;
        tvTipTwo.setText(build3 != null ? build3.getTipTwo() : null);
        Button btnOrderDateList = (Button) a(com.niming.weipa.R.id.btnOrderDateList);
        Intrinsics.checkExpressionValueIsNotNull(btnOrderDateList, "btnOrderDateList");
        Build build4 = this.o0;
        btnOrderDateList.setText(build4 != null ? build4.getBtnOneText() : null);
        Button btnOrderContinue = (Button) a(com.niming.weipa.R.id.btnOrderContinue);
        Intrinsics.checkExpressionValueIsNotNull(btnOrderContinue, "btnOrderContinue");
        Build build5 = this.o0;
        if (build5 != null) {
            str = build5.getBtnTwoText();
        }
        btnOrderContinue.setText(str);
        ((Button) a(com.niming.weipa.R.id.btnOrderDateList)).setOnClickListener(new b());
        ((Button) a(com.niming.weipa.R.id.btnOrderContinue)).setOnClickListener(new c());
    }
}
