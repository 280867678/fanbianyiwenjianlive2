package com.hex.wanshiwu.v2.nidongde.madou.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfo;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.main.MDMainActivity */
/* loaded from: classes2.dex */
public final class MDMainActivity extends SingleFragmentActivity<MDMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public ArrayList<MDNavInfo> f30805t;

    /* compiled from: MDMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.madou.main.MDMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12179a(@NotNull Activity activity, @NotNull List<MDNavInfo> navInfoData) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navInfoData, "navInfoData");
            Intent intent = new Intent(activity, MDMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(navInfoData));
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
        ArrayList<MDNavInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f30805t = parcelableArrayListExtra;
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
    public MDMainTabFragment createFragment() {
        MDMainTabFragment.Companion companion = MDMainTabFragment.f30806ea;
        ArrayList<MDNavInfo> arrayList = this.f30805t;
        if (arrayList != null) {
            return companion.m12169a(arrayList);
        }
        Intrinsics.m3918f("navInfoData");
        throw null;
    }
}
