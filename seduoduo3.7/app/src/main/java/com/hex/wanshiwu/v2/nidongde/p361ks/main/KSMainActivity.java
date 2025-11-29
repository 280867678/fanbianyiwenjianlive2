package com.hex.wanshiwu.v2.nidongde.p361ks.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.main.KSMainActivity */
/* loaded from: classes2.dex */
public final class KSMainActivity extends SingleFragmentActivity<KSMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public ArrayList<KSTab> f30225t;

    /* renamed from: u */
    public int f30226u = Platform.KS.f31561ua;

    /* compiled from: KSMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.main.KSMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12916a(@NotNull Activity activity, @NotNull List<KSTab> navInfoData, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navInfoData, "navInfoData");
            Intent intent = new Intent(activity, KSMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(navInfoData));
            intent.putExtra("key_activity_param_2", i);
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
        ArrayList<KSTab> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f30225t = parcelableArrayListExtra;
        this.f30226u = getIntent().getIntExtra("key_activity_param_2", Platform.KS.f31561ua);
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
    public KSMainTabFragment createFragment() {
        KSMainTabFragment.Companion companion = KSMainTabFragment.f30227ea;
        ArrayList<KSTab> arrayList = this.f30225t;
        if (arrayList != null) {
            return companion.m12905a(arrayList, this.f30226u);
        }
        Intrinsics.m3918f("navInfoData");
        throw null;
    }
}
