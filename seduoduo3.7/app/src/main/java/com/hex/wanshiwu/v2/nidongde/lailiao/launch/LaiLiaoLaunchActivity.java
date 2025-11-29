package com.hex.wanshiwu.v2.nidongde.lailiao.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoApi;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.launch.LaiLiaoLaunchActivity */
/* loaded from: classes2.dex */
public final class LaiLiaoLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30364t = Platform.LAI_LIAO.f31561ua;

    /* compiled from: LaiLiaoLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.launch.LaiLiaoLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12762a(@NotNull Context context, int i) {
            Intrinsics.m3923c(context, "context");
            Intent intent = new Intent(context, LaiLiaoLaunchActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return LaiLiaoLaunchFragment.f30365da.m12752a(this.f30364t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30364t = getIntent().getIntExtra("key_activity_param_1", Platform.LAI_LIAO.f31561ua);
        m12763n();
    }

    /* renamed from: n */
    public final void m12763n() {
        LaiLiaoApi.Companion companion = LaiLiaoApi.f30356a;
        String API_URL = AppConst.LaiLiaoConfig.f28825a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m12769a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }
}
