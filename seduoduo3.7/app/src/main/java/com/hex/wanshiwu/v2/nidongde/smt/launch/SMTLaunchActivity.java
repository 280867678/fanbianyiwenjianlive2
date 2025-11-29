package com.hex.wanshiwu.v2.nidongde.smt.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTApi;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.launch.SMTLaunchActivity */
/* loaded from: classes2.dex */
public final class SMTLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31327t = Platform.KS.f31561ua;

    /* compiled from: SMTLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.launch.SMTLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11154a(@NotNull Context context, int i) {
            Intrinsics.m3923c(context, "context");
            Intent intent = new Intent(context, SMTLaunchActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return SMTLaunchFragment.f31328da.m11141a(this.f31327t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f31327t = getIntent().getIntExtra("key_activity_param_1", Platform.KS.f31561ua);
        m11155n();
    }

    /* renamed from: n */
    public final void m11155n() {
        SMTApi.Companion companion = SMTApi.f31310a;
        String API_URL = AppConst.SMTConfig.f28909a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m11172a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }
}
