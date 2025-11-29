package com.hex.wanshiwu.v2.nidongde.qiukui.search;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchActivity */
/* loaded from: classes2.dex */
public final class QiuKuiSearchActivity extends SingleFragmentActivity<QiuKuiSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public Platform f31118t = Platform.CM;

    /* compiled from: QiuKuiSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.search.QiuKuiSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11640a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, QiuKuiSearchActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        Platform a = Platform.m10779a(getIntent().getIntExtra("key_activity_param_platform", Platform.CM.f31561ua));
        Intrinsics.m3926b(a, "of(intent.getIntExtra(AppConst.KEY_ACTIVITY_PARAM_PLATFORM, Platform.CM.type))");
        this.f31118t = a;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.qk_toolbar));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public QiuKuiSearchFragment createFragment() {
        return QiuKuiSearchFragment.f31119ea.m11610a(this.f31118t);
    }
}
