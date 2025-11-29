package com.niming.weipa.ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.e;
import com.blankj.utilcode.util.z0;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.SignInModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SignInDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/main/SignInDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/main/SignInDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/main/SignInDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/main/SignInDetailAdapter;)V", "signInModel", "Lcom/niming/weipa/model/SignInModel;", "getSignInModel", "()Lcom/niming/weipa/model/SignInModel;", "setSignInModel", "(Lcom/niming/weipa/model/SignInModel;)V", "getViewRes", "", "handleData", "", "Lcom/niming/weipa/model/SignInModel$SignIniBean$IniBean;", "init", "", "initRecyclerView", "initRecyclerViewRule", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderUI", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class SignInDetailActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @NotNull
    public SignInModel o0;
    @NotNull
    public com.niming.weipa.ui.main.b p0;
    private HashMap q0;

    /* compiled from: SignInDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull SignInModel signInModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(signInModel, "signInModel");
            Intent intent = new Intent(context, SignInDetailActivity.class);
            intent.putExtra("signInModel", signInModel);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SignInDetailActivity.kt */
    /* loaded from: classes2.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SignInDetailActivity.this.finish();
        }
    }

    private final List<SignInModel.SignIniBean.IniBean> b(SignInModel signInModel) {
        SignInModel.SignIniBean signIniBean = signInModel.sign_ini;
        Intrinsics.checkExpressionValueIsNotNull(signIniBean, "signInModel.sign_ini");
        List<SignInModel.SignIniBean.IniBean> data = signIniBean.getIni();
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        int size = data.size();
        int i = 0;
        while (i < size) {
            SignInModel.SignIniBean.IniBean iniBean = data.get(i);
            Intrinsics.checkExpressionValueIsNotNull(iniBean, "iniBean");
            SignInModel.SignInfoBean signInfoBean = signInModel.sign_info;
            Intrinsics.checkExpressionValueIsNotNull(signInfoBean, "signInModel.sign_info");
            boolean z = true;
            iniBean.setSign(signInfoBean.getSign() > i);
            i++;
            iniBean.setEndView(i % 7 == 0);
            SignInModel.SignInfoBean signInfoBean2 = signInModel.sign_info;
            Intrinsics.checkExpressionValueIsNotNull(signInfoBean2, "signInModel.sign_info");
            if (i != signInfoBean2.getSign()) {
                z = false;
            }
            iniBean.setSignEnd(z);
        }
        return data;
    }

    private final void g() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.activity, 7));
        this.p0 = new com.niming.weipa.ui.main.b(this);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        com.niming.weipa.ui.main.b bVar = this.p0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView2.setAdapter(bVar);
        SignInModel signInModel = this.o0;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        b(signInModel);
        com.niming.weipa.ui.main.b bVar2 = this.p0;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        SignInModel signInModel2 = this.o0;
        if (signInModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignIniBean signIniBean = signInModel2.sign_ini;
        Intrinsics.checkExpressionValueIsNotNull(signIniBean, "signInModel.sign_ini");
        bVar2.addAll(signIniBean.getIni());
    }

    private final void h() {
        List<String> split$default;
        SignInModel signInModel = this.o0;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignIniBean signIniBean = signInModel.sign_ini;
        Intrinsics.checkExpressionValueIsNotNull(signIniBean, "signInModel.sign_ini");
        String sign_help = signIniBean.getSign_help();
        Intrinsics.checkExpressionValueIsNotNull(sign_help, "signInModel.sign_ini.sign_help");
        split$default = StringsKt__StringsKt.split$default((CharSequence) sign_help, new String[]{"##"}, false, 0, 6, (Object) null);
        for (String str : split$default) {
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_gray));
            textView.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = z0.a(15.0f);
            textView.setLayoutParams(layoutParams);
            ((LinearLayout) a(R.id.llSignInRuleContainer)).addView(textView);
        }
    }

    private final void i() {
        TextView tvSignInReward = (TextView) a(R.id.tvSignInReward);
        Intrinsics.checkExpressionValueIsNotNull(tvSignInReward, "tvSignInReward");
        SignInModel signInModel = this.o0;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignInfoBean signInfoBean = signInModel.sign_info;
        Intrinsics.checkExpressionValueIsNotNull(signInfoBean, "signInModel.sign_info");
        tvSignInReward.setText(signInfoBean.getCoins());
        SpanUtils a2 = new SpanUtils().a((CharSequence) "已連續簽到").a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white)));
        StringBuilder sb = new StringBuilder();
        SignInModel signInModel2 = this.o0;
        if (signInModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignInfoBean signInfoBean2 = signInModel2.sign_info;
        Intrinsics.checkExpressionValueIsNotNull(signInfoBean2, "signInModel.sign_info");
        sb.append(signInfoBean2.getSign());
        sb.append((char) 22825);
        SpannableStringBuilder b2 = a2.a((CharSequence) sb.toString()).a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_bright_blue))).b();
        TextView tvContinueSignNum = (TextView) a(R.id.tvContinueSignNum);
        Intrinsics.checkExpressionValueIsNotNull(tvContinueSignNum, "tvContinueSignNum");
        tvContinueSignNum.setText(b2);
        g();
        h();
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull SignInModel signInModel) {
        Intrinsics.checkParameterIsNotNull(signInModel, "<set-?>");
        this.o0 = signInModel;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.ui.main.b c() {
        com.niming.weipa.ui.main.b bVar = this.p0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    @NotNull
    public final SignInModel d() {
        SignInModel signInModel = this.o0;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        return signInModel;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_sign_in_detail;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("signInModel");
        if (serializableExtra != null) {
            this.o0 = (SignInModel) serializableExtra;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.SignInModel");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        e.c((Activity) this, false);
        ((ImageView) a(R.id.ivBack)).setOnClickListener(new b());
        i();
    }

    public final void a(@NotNull com.niming.weipa.ui.main.b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.p0 = bVar;
    }
}
