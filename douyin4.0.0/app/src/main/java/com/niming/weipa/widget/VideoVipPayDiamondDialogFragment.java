package com.niming.weipa.widget;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoVipPayDiamondDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u000245B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0014J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0014J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0004J\u0010\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101J\u000e\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u0017R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\u001f\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001b¨\u00066"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "clickMakeSure", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "getClickMakeSure", "()Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "setClickMakeSure", "(Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;)V", "diamondNotEnough", "", "getDiamondNotEnough", "()Z", "setDiamondNotEnough", "(Z)V", "haveVipCoins", "", "getHaveVipCoins", "()Ljava/lang/Integer;", "setHaveVipCoins", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "makeSure", "", "getMakeSure", "()Ljava/lang/String;", "setMakeSure", "(Ljava/lang/String;)V", "notVipCoins", "getNotVipCoins", "setNotVipCoins", "tips", "getTips", "setTips", "getDimAmount", "", "getGravity", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initView", "view", "Landroid/view/View;", "setOnClickMakeSure", "onClickMakeSure", "show", "activity", "Landroid/app/Activity;", "updateMakeSureText", "text", "Companion", "OnClickMakeSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class VideoVipPayDiamondDialogFragment extends BaseDialogFragment {

    /* renamed from: e */
    public static final C6606a f32949e = new C6606a(null);
    @NotNull

    /* renamed from: a */
    public String f32950a;
    @NotNull

    /* renamed from: b */
    public String f32951b;
    @NotNull

    /* renamed from: d */
    public AbstractC6607b f32952d;

    /* renamed from: f */
    private boolean f32953f;
    @Nullable

    /* renamed from: g */
    private Integer f32954g;
    @Nullable

    /* renamed from: h */
    private Integer f32955h;

    /* renamed from: i */
    private HashMap f32956i;

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "", "clickMakeSure", "", "fragment", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "diamondNotEnough", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoVipPayDiamondDialogFragment$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6607b {
        /* renamed from: a */
        void mo6187a(@NotNull VideoVipPayDiamondDialogFragment videoVipPayDiamondDialogFragment, boolean z);
    }

    /* renamed from: a */
    public View m6205a(int i) {
        if (this.f32956i == null) {
            this.f32956i = new HashMap();
        }
        View view = (View) this.f32956i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32956i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.5f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_video_vip_pay_diamond;
    }

    /* renamed from: o */
    public void m6189o() {
        HashMap hashMap = this.f32956i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m6189o();
    }

    /* renamed from: a */
    public final void m6201a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32950a = str;
    }

    @NotNull
    /* renamed from: e */
    public final String m6195e() {
        String str = this.f32950a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        return str;
    }

    /* renamed from: b */
    public final void m6197b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32951b = str;
    }

    @NotNull
    /* renamed from: g */
    public final String m6194g() {
        String str = this.f32951b;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        return str;
    }

    /* renamed from: a */
    public final void m6203a(@NotNull AbstractC6607b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f32952d = bVar;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC6607b m6193h() {
        AbstractC6607b bVar = this.f32952d;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickMakeSure");
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m6200a(boolean z) {
        this.f32953f = z;
    }

    /* renamed from: l */
    public final boolean m6192l() {
        return this.f32953f;
    }

    /* renamed from: a */
    public final void m6202a(@Nullable Integer num) {
        this.f32954g = num;
    }

    @Nullable
    /* renamed from: m */
    public final Integer m6191m() {
        return this.f32954g;
    }

    /* renamed from: b */
    public final void m6198b(@Nullable Integer num) {
        this.f32955h = num;
    }

    @Nullable
    /* renamed from: n */
    public final Integer m6190n() {
        return this.f32955h;
    }

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "tips", "", "makeSure", "haveVipCoins", "", "notVipCoins", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoVipPayDiamondDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C6606a {
        private C6606a() {
        }

        public /* synthetic */ C6606a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VideoVipPayDiamondDialogFragment m6188a(@NotNull String tips, @NotNull String makeSure, int i, int i2) {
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
    }

    /* renamed from: a */
    public final void m6204a(@Nullable Activity activity) {
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@Nullable Bundle bundle) {
        super.mo6184a(bundle);
        Integer num = null;
        this.f32950a = String.valueOf(bundle != null ? bundle.getString("tips") : null);
        this.f32951b = String.valueOf(bundle != null ? bundle.getString("makeSure") : null);
        this.f32954g = bundle != null ? Integer.valueOf(bundle.getInt("haveVipCoins")) : null;
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("notVipCoins"));
        }
        this.f32955h = num;
    }

    /* renamed from: c */
    public final void m6196c(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.f32953f = true;
        TextView tvMakeSure = (TextView) m6205a(C5205R.C5207id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        tvMakeSure.setText(text);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        TextView tvTips = (TextView) m6205a(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        String str = this.f32950a;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
        }
        tvTips.setText(str);
        TextView tvMakeSure = (TextView) m6205a(C5205R.C5207id.tvMakeSure);
        Intrinsics.checkExpressionValueIsNotNull(tvMakeSure, "tvMakeSure");
        String str2 = this.f32951b;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("makeSure");
        }
        tvMakeSure.setText(str2);
        Integer num = this.f32954g;
        if (num != null) {
            int intValue = num.intValue();
            TextView tvHaveVipTips = (TextView) m6205a(C5205R.C5207id.tvHaveVipTips);
            Intrinsics.checkExpressionValueIsNotNull(tvHaveVipTips, "tvHaveVipTips");
            tvHaveVipTips.setText("VIP优惠价：" + intValue + "钻石");
        }
        Integer num2 = this.f32955h;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            TextView tvNotHaveVipTips = (TextView) m6205a(C5205R.C5207id.tvNotHaveVipTips);
            Intrinsics.checkExpressionValueIsNotNull(tvNotHaveVipTips, "tvNotHaveVipTips");
            tvNotHaveVipTips.setText("非VIP价：" + intValue2 + "钻石");
        }
        ((TextView) m6205a(C5205R.C5207id.tvMakeSure)).setOnClickListener(new View$OnClickListenerC6608c());
    }

    /* compiled from: VideoVipPayDiamondDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.VideoVipPayDiamondDialogFragment$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6608c implements View.OnClickListener {
        View$OnClickListenerC6608c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbstractC6607b h = VideoVipPayDiamondDialogFragment.this.m6193h();
            VideoVipPayDiamondDialogFragment videoVipPayDiamondDialogFragment = VideoVipPayDiamondDialogFragment.this;
            h.mo6187a(videoVipPayDiamondDialogFragment, videoVipPayDiamondDialogFragment.m6192l());
        }
    }

    @NotNull
    /* renamed from: b */
    public final VideoVipPayDiamondDialogFragment m6199b(@NotNull AbstractC6607b onClickMakeSure) {
        Intrinsics.checkParameterIsNotNull(onClickMakeSure, "onClickMakeSure");
        this.f32952d = onClickMakeSure;
        return this;
    }
}
