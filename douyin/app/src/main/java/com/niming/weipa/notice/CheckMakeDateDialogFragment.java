package com.niming.weipa.notice;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.h;
import com.niming.weipa.R;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.LouFengDetailModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CheckMakeDateDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/niming/weipa/notice/CheckMakeDateDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "getLouFengDetailModel", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setLouFengDetailModel", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "onAlterClickListener", "Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;)V", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "OnAlterClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CheckMakeDateDialogFragment extends BaseDialogFragment {
    public static final a t0 = new a(null);
    @Nullable
    private LouFengDetailModel q0;
    @Nullable
    private b r0;
    private HashMap s0;

    /* compiled from: CheckMakeDateDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final CheckMakeDateDialogFragment a(@NotNull LouFengDetailModel louFengDetailModel) {
            Intrinsics.checkParameterIsNotNull(louFengDetailModel, "louFengDetailModel");
            CheckMakeDateDialogFragment checkMakeDateDialogFragment = new CheckMakeDateDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("louFengDetailModel", louFengDetailModel);
            checkMakeDateDialogFragment.setArguments(bundle);
            return checkMakeDateDialogFragment;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: CheckMakeDateDialogFragment.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(@NotNull Button button);
    }

    /* compiled from: CheckMakeDateDialogFragment.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckMakeDateDialogFragment.this.dismissAllowingStateLoss();
            b q = CheckMakeDateDialogFragment.this.q();
            if (q != null) {
                Button btnMakeSure = (Button) CheckMakeDateDialogFragment.this.a(R.id.btnMakeSure);
                Intrinsics.checkExpressionValueIsNotNull(btnMakeSure, "btnMakeSure");
                q.a(btnMakeSure);
            }
        }
    }

    public View a(int i) {
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        View view = (View) this.s0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.s0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.q0 = louFengDetailModel;
    }

    @NotNull
    public final CheckMakeDateDialogFragment b(@NotNull b onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.r0 = onAlterClickListener;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.dialog_fragment_check_make_date;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    public void o() {
        HashMap hashMap = this.s0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        o();
    }

    @Nullable
    public final LouFengDetailModel p() {
        return this.q0;
    }

    @Nullable
    public final b q() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.a(bundle);
        this.q0 = (LouFengDetailModel) bundle.getSerializable("louFengDetailModel");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(@NotNull View view) {
        int roundToInt;
        LouFengDetailModel.UserInfoBean user_info;
        LouFengDetailModel.UserInfoBean user_info2;
        Intrinsics.checkParameterIsNotNull(view, "view");
        Context context = getContext();
        LouFengDetailModel louFengDetailModel = this.q0;
        Integer num = null;
        com.niming.weipa.c.a.a(context, (louFengDetailModel == null || (user_info2 = louFengDetailModel.getUser_info()) == null) ? null : user_info2.getAvatar(), (ImageView) a(R.id.ivAvatar1));
        TextView tvNickname = (TextView) a(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        LouFengDetailModel louFengDetailModel2 = this.q0;
        tvNickname.setText((louFengDetailModel2 == null || (user_info = louFengDetailModel2.getUser_info()) == null) ? null : user_info.getNick());
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("服务定金:");
        LouFengDetailModel louFengDetailModel3 = this.q0;
        sb.append(louFengDetailModel3 != null ? Integer.valueOf(louFengDetailModel3.getDecide_coins()) : null);
        sb.append("钻石");
        tvAddress.setText(sb.toString());
        TextView tvSubPrice = (TextView) a(R.id.tvSubPrice);
        Intrinsics.checkExpressionValueIsNotNull(tvSubPrice, "tvSubPrice");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("可在服务时抵扣");
        LouFengDetailModel louFengDetailModel4 = this.q0;
        sb2.append(louFengDetailModel4 != null ? louFengDetailModel4.getSub_money() : null);
        sb2.append((char) 20803);
        tvSubPrice.setText(sb2.toString());
        ((Button) a(R.id.btnMakeSure)).setOnClickListener(new c());
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
        float service_return_rate = rule.getService_return_rate();
        LouFengDetailModel louFengDetailModel5 = this.q0;
        Float valueOf = louFengDetailModel5 != null ? Float.valueOf(louFengDetailModel5.getDecide_coins() / service_return_rate) : null;
        TextView tvTips = (TextView) a(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("提示：服务完成后，在约啪订单发布约啪 \n体验可获得");
        if (valueOf != null) {
            roundToInt = MathKt__MathJVMKt.roundToInt(valueOf.floatValue());
            num = Integer.valueOf(roundToInt);
        }
        sb3.append(num);
        sb3.append("钻石奖励");
        tvTips.setText(sb3.toString());
    }

    public final void a(@Nullable b bVar) {
        this.r0 = bVar;
    }
}
