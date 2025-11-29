package com.hex.wanshiwu.v2.nidongde.yabo.search;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchActivity */
/* loaded from: classes2.dex */
public final class YaBoSearchActivity extends SingleFragmentActivity<YaBoSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f32002t;

    /* compiled from: YaBoSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.search.YaBoSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9699a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, YaBoSearchActivity.class);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.white));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public YaBoSearchFragment createFragment() {
        this.f32002t = getIntent().getIntExtra("key_activity_param_platform", 0);
        return YaBoSearchFragment.f32004ea.m9666a(this.f32002t);
    }
}
