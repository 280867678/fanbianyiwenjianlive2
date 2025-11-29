package com.hex.wanshiwu.v2.nidongde.madou.collection;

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

/* compiled from: MDCollectionActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.collection.MDCollectionActivity */
/* loaded from: classes2.dex */
public final class MDCollectionActivity extends SingleFragmentActivity<MDCollectionContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30795t;
    @NotNull

    /* renamed from: u */
    public String f30796u = "";

    /* compiled from: MDCollectionActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.collection.MDCollectionActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12209a(@NotNull Activity activity, int i, @NotNull String navTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, MDCollectionActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", navTitle);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30795t = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30796u = stringExtra;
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
    public MDCollectionContentFragment createFragment() {
        return MDCollectionContentFragment.f30797fa.m12198a(this.f30795t, this.f30796u);
    }
}
