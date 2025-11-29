package com.niming.weipa.notice;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CheckMakeDateDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/notice/CheckMakeDateDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "getLouFengDetailModel", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setLouFengDetailModel", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "onAlterClickListener", "Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;)V", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "OnAlterClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class CheckMakeDateDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    public static final C5262a f29360a = new C5262a(null);
    @Nullable

    /* renamed from: b */
    private LouFengDetailModel f29361b;
    @Nullable

    /* renamed from: d */
    private AbstractC5263b f29362d;

    /* renamed from: e */
    private HashMap f29363e;

    /* compiled from: CheckMakeDateDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$OnAlterClickListener;", "", "onCancelClick", "", "onMakeSureClick", "btnMakeSure", "Landroid/widget/Button;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.CheckMakeDateDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5263b {
        /* renamed from: a */
        void m11112a();

        /* renamed from: a */
        void m11111a(@NotNull Button button);
    }

    /* renamed from: a */
    public View m11120a(int i) {
        if (this.f29363e == null) {
            this.f29363e = new HashMap();
        }
        View view = (View) this.f29363e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29363e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_check_make_date;
    }

    /* renamed from: h */
    public void m11114h() {
        HashMap hashMap = this.f29363e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11114h();
    }

    /* renamed from: a */
    public final void m11119a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.f29361b = louFengDetailModel;
    }

    @Nullable
    /* renamed from: e */
    public final LouFengDetailModel m11116e() {
        return this.f29361b;
    }

    /* compiled from: CheckMakeDateDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/notice/CheckMakeDateDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/notice/CheckMakeDateDialogFragment;", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.CheckMakeDateDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C5262a {
        private C5262a() {
        }

        public /* synthetic */ C5262a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CheckMakeDateDialogFragment m11113a(@NotNull LouFengDetailModel louFengDetailModel) {
            Intrinsics.checkParameterIsNotNull(louFengDetailModel, "louFengDetailModel");
            CheckMakeDateDialogFragment checkMakeDateDialogFragment = new CheckMakeDateDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("louFengDetailModel", louFengDetailModel);
            checkMakeDateDialogFragment.setArguments(bundle);
            return checkMakeDateDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.mo6184a(bundle);
        this.f29361b = (LouFengDetailModel) bundle.getSerializable("louFengDetailModel");
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        LouFengDetailModel.UserInfoBean user_info;
        LouFengDetailModel.UserInfoBean user_info2;
        Intrinsics.checkParameterIsNotNull(view, "view");
        Context context = getContext();
        LouFengDetailModel louFengDetailModel = this.f29361b;
        Integer num = null;
        ImageLoaderUtils.m11498f(context, (louFengDetailModel == null || (user_info2 = louFengDetailModel.getUser_info()) == null) ? null : user_info2.getAvatar(), (ImageView) m11120a(C5205R.C5207id.ivAvatar1));
        TextView tvNickname = (TextView) m11120a(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        LouFengDetailModel louFengDetailModel2 = this.f29361b;
        tvNickname.setText((louFengDetailModel2 == null || (user_info = louFengDetailModel2.getUser_info()) == null) ? null : user_info.getNick());
        TextView tvAddress = (TextView) m11120a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("服务定金:");
        LouFengDetailModel louFengDetailModel3 = this.f29361b;
        sb.append(louFengDetailModel3 != null ? Integer.valueOf(louFengDetailModel3.getDecide_coins()) : null);
        sb.append("钻石");
        tvAddress.setText(sb.toString());
        TextView tvSubPrice = (TextView) m11120a(C5205R.C5207id.tvSubPrice);
        Intrinsics.checkExpressionValueIsNotNull(tvSubPrice, "tvSubPrice");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("可在服务时抵扣");
        LouFengDetailModel louFengDetailModel4 = this.f29361b;
        sb2.append(louFengDetailModel4 != null ? louFengDetailModel4.getSub_money() : null);
        sb2.append((char) 20803);
        tvSubPrice.setText(sb2.toString());
        ((Button) m11120a(C5205R.C5207id.btnMakeSure)).setOnClickListener(new View$OnClickListenerC5264c());
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
        float service_return_rate = rule.getService_return_rate();
        LouFengDetailModel louFengDetailModel5 = this.f29361b;
        Float valueOf = louFengDetailModel5 != null ? Float.valueOf(louFengDetailModel5.getDecide_coins() / service_return_rate) : null;
        TextView tvTips = (TextView) m11120a(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("提示：服务完成后，在约啪订单发布约啪 \n体验可获得");
        if (valueOf != null) {
            num = Integer.valueOf(MathKt.roundToInt(valueOf.floatValue()));
        }
        sb3.append(num);
        sb3.append("钻石奖励");
        tvTips.setText(sb3.toString());
    }

    /* compiled from: CheckMakeDateDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.CheckMakeDateDialogFragment$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5264c implements View.OnClickListener {
        View$OnClickListenerC5264c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckMakeDateDialogFragment.this.dismissAllowingStateLoss();
            AbstractC5263b g = CheckMakeDateDialogFragment.this.m11115g();
            if (g != null) {
                Button btnMakeSure = (Button) CheckMakeDateDialogFragment.this.m11120a(C5205R.C5207id.btnMakeSure);
                Intrinsics.checkExpressionValueIsNotNull(btnMakeSure, "btnMakeSure");
                g.m11111a(btnMakeSure);
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
    }

    /* renamed from: a */
    public final void m11118a(@Nullable AbstractC5263b bVar) {
        this.f29362d = bVar;
    }

    @Nullable
    /* renamed from: g */
    public final AbstractC5263b m11115g() {
        return this.f29362d;
    }

    @NotNull
    /* renamed from: b */
    public final CheckMakeDateDialogFragment m11117b(@NotNull AbstractC5263b onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.f29362d = onAlterClickListener;
        return this;
    }
}
