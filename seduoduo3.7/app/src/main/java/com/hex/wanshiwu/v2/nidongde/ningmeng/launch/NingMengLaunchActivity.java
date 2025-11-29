package com.hex.wanshiwu.v2.nidongde.ningmeng.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.NingMengApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.launch.NingMengLaunchActivity */
/* loaded from: classes2.dex */
public final class NingMengLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: NingMengLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.launch.NingMengLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11786a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, NingMengLaunchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return NingMengLaunchFragment.f31066da.m11780a();
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
    }

    /* renamed from: n */
    public final void m11787n() {
        NingMengApi.Companion companion = NingMengApi.f31044a;
        String BASE_URL = AppConst.NingMengConfig.f28878a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m11817a(BASE_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m11787n();
    }
}
