package com.hex.wanshiwu.v2.nidongde.shanque.search;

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

/* compiled from: ShanQueSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchActivity */
/* loaded from: classes2.dex */
public final class ShanQueSearchActivity extends SingleFragmentActivity<ShanQueSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: ShanQueSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.search.ShanQueSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11230a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, ShanQueSearchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.mm_default_bg_color));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ShanQueSearchFragment createFragment() {
        return ShanQueSearchFragment.f31294ea.m11201a();
    }
}
