package com.hex.wanshiwu.v2.nidongde.p358kh.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.KHApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.launch.KHLaunchActivity */
/* loaded from: classes2.dex */
public final class KHLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: KHLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.launch.KHLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13188a(@NotNull Context context) {
            Intrinsics.m3923c(context, "context");
            return new Intent(context, KHLaunchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return KHLaunchFragment.f30042da.m13176a();
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    /* renamed from: n */
    public final void m13189n() {
        KHApi.Companion companion = KHApi.f29992a;
        String BASE_URL = AppConst.KHConfig.f28799a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m13264a(BASE_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m13189n();
    }
}
