package com.hex.wanshiwu.v2.nidongde.manmanlu.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuHandler;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.launch.ManManLuLaunchActivity */
/* loaded from: classes2.dex */
public final class ManManLuLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30956t;

    /* renamed from: u */
    public boolean f30957u = true;

    /* compiled from: ManManLuLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.launch.ManManLuLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12014a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, ManManLuLaunchActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return ManManLuLaunchFragment.f30958da.m11990a(this.f30956t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(this.f30957u ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f30957u) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f30956t = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f30957u = ManManLuPlatformUtil.m11968a(this.f30956t);
    }

    /* renamed from: n */
    public final void m12015n() {
        ManManLuHandler manManLuHandler = ManManLuHandler.f30967a;
        Platform a = Platform.m10779a(this.f30956t);
        Intrinsics.m3926b(a, "of(platform)");
        manManLuHandler.m11973a(a);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m12015n();
    }
}
