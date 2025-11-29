package com.hex.wanshiwu.v2.nidongde.fiftygrey.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.launch.FGLaunchActivity */
/* loaded from: classes2.dex */
public final class FGLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: FGLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.launch.FGLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13705a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, FGLaunchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return FGLaunchFragment.f29726da.m13696a();
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: n */
    public final void m13706n() {
        FGApi.f29707a.m13732a("http://127.0.0.1");
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m13706n();
    }
}
