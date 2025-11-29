package com.hex.wanshiwu.v2.nidongde.p358kh.collection;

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

/* compiled from: KHCollectionActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.collection.KHCollectionActivity */
/* loaded from: classes2.dex */
public final class KHCollectionActivity extends SingleFragmentActivity<KHCollectionContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f30013t = "";
    @NotNull

    /* renamed from: u */
    public String f30014u = "";

    /* renamed from: v */
    public int f30015v;

    /* compiled from: KHCollectionActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.kh.collection.KHCollectionActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13258a(@NotNull Activity activity, @NotNull String navId, @NotNull String navTitle, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navId, "navId");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, KHCollectionActivity.class);
            intent.putExtra("key_activity_param_1", navId);
            intent.putExtra("key_activity_param_2", navTitle);
            intent.putExtra("key_activity_param_3", i);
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
        this.f30013t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f30014u = stringExtra2;
        this.f30015v = getIntent().getIntExtra("key_activity_param_3", 0);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.kh_toolbar));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public KHCollectionContentFragment createFragment() {
        return KHCollectionContentFragment.f30016fa.m13246a(this.f30013t, this.f30014u, this.f30015v);
    }
}
