package com.hex.wanshiwu.v2.nidongde.lutube.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.launch.LTLaunchActivity */
/* loaded from: classes2.dex */
public final class LTLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30668t;

    /* renamed from: u */
    public boolean f30669u = true;

    /* compiled from: LTLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.launch.LTLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12343a(@NotNull Activity activity, @NotNull String iconUrl, @NotNull String config, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(iconUrl, "iconUrl");
            Intrinsics.m3923c(config, "config");
            Intent intent = new Intent(activity, LTLaunchActivity.class);
            intent.putExtra("key_activity_param_icon_url", iconUrl);
            intent.putExtra("key_activity_param_pin_dao_config", config);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return LTLaunchFragment.f30670da.m12315a(this.f30668t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(this.f30669u ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f30669u) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f30668t = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f30669u = LTPlatformUtil.m12243a(this.f30668t);
    }

    /* renamed from: n */
    public final void m12344n() {
        LutubeHandler lutubeHandler = LutubeHandler.f29618a;
        Platform a = Platform.m10779a(this.f30668t);
        Intrinsics.m3926b(a, "of(platform)");
        lutubeHandler.m13784a(a);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m12344n();
    }
}
