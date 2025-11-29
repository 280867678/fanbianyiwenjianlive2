package com.hex.wanshiwu.v2.nidongde.qiyou.launch;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouApi;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouLaunchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.launch.QiYouLaunchActivity */
/* loaded from: classes2.dex */
public final class QiYouLaunchActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31139t = Platform.QiYou.f31561ua;

    /* compiled from: QiYouLaunchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.launch.QiYouLaunchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11600a(@NotNull Context context, int i) {
            Intrinsics.m3923c(context, "context");
            Intent intent = new Intent(context, QiYouLaunchActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return QiYouLaunchFragment.f31140da.m11591a(this.f31139t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f31139t = getIntent().getIntExtra("key_activity_param_1", Platform.QiYou.f31561ua);
        m11601n();
    }

    /* renamed from: n */
    public final void m11601n() {
        QiYouApi.Companion companion = QiYouApi.f31126a;
        String API_URL = AppConst.QiYouConfig.f28887a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m11603a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }
}
