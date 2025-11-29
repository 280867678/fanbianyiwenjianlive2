package com.hex.wanshiwu.v2.nidongde.fiftygrey.style;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGVideosListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGStyleDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStyleDetailActivity */
/* loaded from: classes2.dex */
public final class FGStyleDetailActivity extends SingleFragmentActivity<FGVideosListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f29847t = "";
    @NotNull

    /* renamed from: u */
    public String f29848u = "";

    /* compiled from: FGStyleDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStyleDetailActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13610a(@NotNull Activity activity, @NotNull String path, @NotNull String categoryTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(path, "path");
            Intrinsics.m3923c(categoryTitle, "categoryTitle");
            Intent intent = new Intent(activity, FGStyleDetailActivity.class);
            intent.putExtra("key_activity_param_1", path);
            intent.putExtra("key_activity_param_2", categoryTitle);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29847t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29848u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public FGVideosListFragment createFragment() {
        return FGVideosListFragment.f29721fa.m13707a(this.f29847t, this.f29848u);
    }
}
