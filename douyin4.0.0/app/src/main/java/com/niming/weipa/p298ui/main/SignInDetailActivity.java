package com.niming.weipa.p298ui.main;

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
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.SignInModel;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SignInDetailActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/main/SignInDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/main/SignInDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/main/SignInDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/main/SignInDetailAdapter;)V", "signInModel", "Lcom/niming/weipa/model/SignInModel;", "getSignInModel", "()Lcom/niming/weipa/model/SignInModel;", "setSignInModel", "(Lcom/niming/weipa/model/SignInModel;)V", "getViewRes", "", "handleData", "", "Lcom/niming/weipa/model/SignInModel$SignIniBean$IniBean;", "init", "", "initRecyclerView", "initRecyclerViewRule", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderUI", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.main.SignInDetailActivity */
/* loaded from: classes2.dex */
public final class SignInDetailActivity extends BaseActivity {

    /* renamed from: c */
    public static final C5945a f31156c = new C5945a(null);
    @NotNull

    /* renamed from: a */
    public SignInModel f31157a;
    @NotNull

    /* renamed from: b */
    public SignInDetailAdapter f31158b;

    /* renamed from: d */
    private HashMap f31159d;

    /* renamed from: a */
    public View m8638a(int i) {
        if (this.f31159d == null) {
            this.f31159d = new HashMap();
        }
        View view = (View) this.f31159d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31159d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m8633c() {
        HashMap hashMap = this.f31159d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_sign_in_detail;
    }

    @NotNull
    /* renamed from: a */
    public final SignInModel m8639a() {
        SignInModel signInModel = this.f31157a;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        return signInModel;
    }

    /* renamed from: a */
    public final void m8637a(@NotNull SignInModel signInModel) {
        Intrinsics.checkParameterIsNotNull(signInModel, "<set-?>");
        this.f31157a = signInModel;
    }

    /* renamed from: a */
    public final void m8636a(@NotNull SignInDetailAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f31158b = bVar;
    }

    @NotNull
    /* renamed from: b */
    public final SignInDetailAdapter m8635b() {
        SignInDetailAdapter bVar = this.f31158b;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    /* compiled from: SignInDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/main/SignInDetailActivity$Companion;", "", "()V", "getInstance", "", "context", "Landroid/content/Context;", "signInModel", "Lcom/niming/weipa/model/SignInModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.SignInDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5945a {
        private C5945a() {
        }

        public /* synthetic */ C5945a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8629a(@NotNull Context context, @NotNull SignInModel signInModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(signInModel, "signInModel");
            Intent intent = new Intent(context, SignInDetailActivity.class);
            intent.putExtra("signInModel", signInModel);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("signInModel");
        if (serializableExtra != null) {
            this.f31157a = (SignInModel) serializableExtra;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.SignInModel");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        BarUtils.m29529b((Activity) this, false);
        ((ImageView) m8638a(C5205R.C5207id.ivBack)).setOnClickListener(new View$OnClickListenerC5946b());
        m8632d();
    }

    /* compiled from: SignInDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.SignInDetailActivity$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5946b implements View.OnClickListener {
        View$OnClickListenerC5946b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SignInDetailActivity.this.finish();
        }
    }

    /* renamed from: d */
    private final void m8632d() {
        TextView tvSignInReward = (TextView) m8638a(C5205R.C5207id.tvSignInReward);
        Intrinsics.checkExpressionValueIsNotNull(tvSignInReward, "tvSignInReward");
        SignInModel signInModel = this.f31157a;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignInfoBean signInfoBean = signInModel.sign_info;
        Intrinsics.checkExpressionValueIsNotNull(signInfoBean, "signInModel.sign_info");
        tvSignInReward.setText(signInfoBean.getCoins());
        SpanUtils a = new SpanUtils().m31160a((CharSequence) "已連續簽到").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white)));
        StringBuilder sb = new StringBuilder();
        SignInModel signInModel2 = this.f31157a;
        if (signInModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignInfoBean signInfoBean2 = signInModel2.sign_info;
        Intrinsics.checkExpressionValueIsNotNull(signInfoBean2, "signInModel.sign_info");
        sb.append(signInfoBean2.getSign());
        sb.append((char) 22825);
        SpannableStringBuilder j = a.m31160a((CharSequence) sb.toString()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31134j();
        TextView tvContinueSignNum = (TextView) m8638a(C5205R.C5207id.tvContinueSignNum);
        Intrinsics.checkExpressionValueIsNotNull(tvContinueSignNum, "tvContinueSignNum");
        tvContinueSignNum.setText(j);
        m8630f();
        m8631e();
    }

    /* renamed from: e */
    private final void m8631e() {
        SignInModel signInModel = this.f31157a;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignIniBean signIniBean = signInModel.sign_ini;
        Intrinsics.checkExpressionValueIsNotNull(signIniBean, "signInModel.sign_ini");
        String sign_help = signIniBean.getSign_help();
        Intrinsics.checkExpressionValueIsNotNull(sign_help, "signInModel.sign_ini.sign_help");
        for (String str : StringsKt.split$default((CharSequence) sign_help, new String[]{"##"}, false, 0, 6, (Object) null)) {
            TextView textView = new TextView(this);
            textView.setText(str);
            textView.setTextColor(getResources().getColor(R.color.color_text_gray));
            textView.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = SizeUtils.m30309a(15.0f);
            textView.setLayoutParams(layoutParams);
            ((LinearLayout) m8638a(C5205R.C5207id.llSignInRuleContainer)).addView(textView);
        }
    }

    /* renamed from: f */
    private final void m8630f() {
        RecyclerView recyclerView = (RecyclerView) m8638a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(new GridLayoutManager(this.activity, 7));
        this.f31158b = new SignInDetailAdapter(this);
        RecyclerView recyclerView2 = (RecyclerView) m8638a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        SignInDetailAdapter bVar = this.f31158b;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView2.setAdapter(bVar);
        SignInModel signInModel = this.f31157a;
        if (signInModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        m8634b(signInModel);
        SignInDetailAdapter bVar2 = this.f31158b;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        SignInModel signInModel2 = this.f31157a;
        if (signInModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signInModel");
        }
        SignInModel.SignIniBean signIniBean = signInModel2.sign_ini;
        Intrinsics.checkExpressionValueIsNotNull(signIniBean, "signInModel.sign_ini");
        bVar2.addAll(signIniBean.getIni());
    }

    /* renamed from: b */
    private final List<SignInModel.SignIniBean.IniBean> m8634b(SignInModel signInModel) {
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
}
