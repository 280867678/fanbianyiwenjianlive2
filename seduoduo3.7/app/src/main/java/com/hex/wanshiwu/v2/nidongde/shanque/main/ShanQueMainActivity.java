package com.hex.wanshiwu.v2.nidongde.shanque.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.shanque.api.ShanQueApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShanQueMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainActivity */
/* loaded from: classes2.dex */
public final class ShanQueMainActivity extends SingleFragmentActivity<ShanQueMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: ShanQueMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.main.ShanQueMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11241a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, ShanQueMainActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    /* renamed from: n */
    public final void m11242n() {
        ShanQueApi.Companion companion = ShanQueApi.f31281a;
        String API_URL = AppConst.ShanQueConfig.f28914a;
        Intrinsics.m3926b(API_URL, "API_URL");
        companion.m11244a(API_URL);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m11242n();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ShanQueMainTabFragment createFragment() {
        return ShanQueMainTabFragment.f31291ea.m11231a();
    }
}
