package com.hex.wanshiwu.v2.nidongde.manmanlu.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainActivity */
/* loaded from: classes2.dex */
public final class ManManLuMainActivity extends SingleFragmentActivity<ManManLuMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30962t = Platform.ManManLu.f31561ua;

    /* compiled from: ManManLuMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.main.ManManLuMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11989a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, ManManLuMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(i));
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30962t = getIntent().getIntExtra("key_activity_param_1", Platform.ManManLu.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ManManLuMainTabFragment createFragment() {
        return ManManLuMainTabFragment.f30963ea.m11978a(this.f30962t);
    }
}
