package com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchActivity */
/* loaded from: classes2.dex */
public final class TianMeiFakeLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31403t = Platform.TianMeiFakeShortVideo.f31561ua;

    /* compiled from: TianMeiFakeLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.launch.TianMeiFakeLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10990a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, TianMeiFakeLaunchActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return TianMeiFakeLaunchFragment.f31404da.m10972a(this.f31403t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f31403t = getIntent().getIntExtra("key_activity_param_platform", Platform.TianMeiFakeShortVideo.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }
}
