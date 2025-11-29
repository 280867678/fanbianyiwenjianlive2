package com.hex.wanshiwu.v2.nidongde.yingtao.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.YTApi;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.launch.YTLaunchActivity */
/* loaded from: classes2.dex */
public final class YTLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f32052t = Platform.YT.f31561ua;

    /* compiled from: YTLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.launch.YTLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9618a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, YTLaunchActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return YTLaunchFragment.f32053da.m9603a(this.f32052t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f32052t = getIntent().getIntExtra("key_activity_param_platform", Platform.YT.f31561ua);
    }

    /* renamed from: n */
    public final void m9619n() {
        AppConst.YTConfig.f28973b = RandomStringGenerator.m8916a(12);
        YTApi.Companion companion = YTApi.f32039a;
        String API_URL = AppConst.YTConfig.f28972a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m9623a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m9619n();
    }
}
