package com.niming.weipa.widget;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoVipPayDiamondDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u000245B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0014J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0014J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0004J\u0010\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101J\u000e\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u0017R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\u001f\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001b¨\u00066"}, d2 = {"Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "clickMakeSure", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "getClickMakeSure", "()Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "setClickMakeSure", "(Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;)V", "diamondNotEnough", "", "getDiamondNotEnough", "()Z", "setDiamondNotEnough", "(Z)V", "haveVipCoins", "", "getHaveVipCoins", "()Ljava/lang/Integer;", "setHaveVipCoins", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "makeSure", "", "getMakeSure", "()Ljava/lang/String;", "setMakeSure", "(Ljava/lang/String;)V", "notVipCoins", "getNotVipCoins", "setNotVipCoins", "tips", "getTips", "setTips", "getDimAmount", "", "getGravity", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "setOnClickMakeSure", "onClickMakeSure", "show", "activity", "Landroid/app/Activity;", "updateMakeSureText", "text", "Companion", "OnClickMakeSure", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VideoVipPayDiamondDialogFragment extends BaseDialogFragment {
    public static final a x0 = new a(null);
    @NotNull
    public String q0;
    @NotNull
    public String r0;
    @NotNull
    public b s0;
    private boolean t0;
    @Nullable
    private Integer u0;
    @Nullable
    private Integer v0;
    private HashMap w0;

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final VideoVipPayDiamondDialogFragment a(@NotNull String tips, @NotNull String makeSure, int i, int i2) {
            Intrinsics.checkParameterIsNotNull(tips, "tips");
            Intrinsics.checkParameterIsNotNull(makeSure, "makeSure");
            Bundle bundle = new Bundle();
            bundle.putString("tips", tips);
            bundle.putString("makeSure", makeSure);
            bundle.putInt("haveVipCoins", i);
            bundle.putInt("notVipCoins", i2);
            VideoVipPayDiamondDialogFragment videoVipPayDiamondDialogFragment = new VideoVipPayDiamondDialogFragment();
            videoVipPayDiamondDialogFragment.setArguments(bundle);
            return videoVipPayDiamondDialogFragment;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(@NotNull VideoVipPayDiamondDialogFragment videoVipPayDiamondDialogFragment, boolean z);
    }

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    /* loaded from: classes2.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b p = VideoVipPayDiamondDialogFragment.this.p();
            VideoVipPayDiamondDialogFragment videoVipPayDiamondDialogFragment = VideoVipPayDiamondDialogFragment.this;
            p.a(videoVipPayDiamondDialogFragment, videoVipPayDiamondDialogFragment.q());
        }
    }

    public View a(int i) {
        if (this.w0 == null) {
            this.w0 = new HashMap();
        }
        View view = (View) this.w0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.w0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.r0 = str;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.q0 = str;
    }

    public final void c(boolean z) {
        this.t0 = z;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_video_vip_pay_diamond;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.5f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    public void o() {
        HashMap hashMap = this.w0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        o();
    }

    @NotNull
    public final b p() {
        b bVar = this.s0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickMakeSure");
        }
        return bVar;
    }

    public final boolean q() {
        return this.t0;
    }

    @Nullable
    public final Integer r() {
        return this.u0;
    }

    @NotNull
    public final String s() {
        String str = this.r0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        return str;
    }

    @Nullable
    public final Integer t() {
        return this.v0;
    }

    @NotNull
    public final String u() {
        String str = this.q0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        return str;
    }

    public final void a(@NotNull b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.s0 = bVar;
    }

    public final void b(@Nullable Integer num) {
        this.v0 = num;
    }

    public final void c(@Nullable Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), VideoVipPayDiamondDialogFragment.class.getSimpleName());
        }
    }

    public final void a(@Nullable Integer num) {
        this.u0 = num;
    }

    @NotNull
    public final VideoVipPayDiamondDialogFragment b(@NotNull b onClickMakeSure) {
        Intrinsics.checkParameterIsNotNull(onClickMakeSure, "onClickMakeSure");
        this.s0 = onClickMakeSure;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(@Nullable Bundle bundle) {
        super.a(bundle);
        Integer num = null;
        this.q0 = String.valueOf(bundle != null ? bundle.getString("tips") : null);
        this.r0 = String.valueOf(bundle != null ? bundle.getString("makeSure") : null);
        this.u0 = bundle != null ? Integer.valueOf(bundle.getInt("haveVipCoins")) : null;
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("notVipCoins"));
        }
        this.v0 = num;
    }

    public final void c(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.t0 = true;
        TextView tvMakeSure = (TextView) a(com.niming.weipa.R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        tvMakeSure.setText(text);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        TextView tvTips = (TextView) a(com.niming.weipa.R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        String str = this.q0;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        tvTips.setText(str);
        TextView tvMakeSure = (TextView) a(com.niming.weipa.R.id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        String str2 = this.r0;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        tvMakeSure.setText(str2);
        Integer num = this.u0;
        if (num != null) {
            int intValue = num.intValue();
            TextView tvHaveVipTips = (TextView) a(com.niming.weipa.R.id.tvHaveVipTips);
            Intrinsics.checkExpressionValueIsNotNull(tvHaveVipTips, "tvHaveVipTips");
            tvHaveVipTips.setText("VIP优惠价：" + intValue + "钻石");
        }
        Integer num2 = this.v0;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            TextView tvNotHaveVipTips = (TextView) a(com.niming.weipa.R.id.tvNotHaveVipTips);
            Intrinsics.checkExpressionValueIsNotNull(tvNotHaveVipTips, "tvNotHaveVipTips");
            tvNotHaveVipTips.setText("非VIP价：" + intValue2 + "钻石");
        }
        ((TextView) a(com.niming.weipa.R.id.tvMakeSure)).setOnClickListener(new c());
    }
}
