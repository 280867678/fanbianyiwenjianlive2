package com.hex.wanshiwu.v2.nidongde.wqsq.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainActivity */
/* loaded from: classes2.dex */
public final class WQSQMainActivity extends SingleFragmentActivity<WQSQMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public ArrayList<WQSQNavInfo> f31663t;

    /* compiled from: WQSQMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.main.WQSQMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10522a(@NotNull Activity activity, @NotNull List<WQSQNavInfo> navInfos) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navInfos, "navInfos");
            Intent intent = new Intent(activity, WQSQMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(navInfos));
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
        ArrayList<WQSQNavInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f31663t = parcelableArrayListExtra;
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
    public WQSQMainTabFragment createFragment() {
        WQSQMainTabFragment.Companion companion = WQSQMainTabFragment.f31664ea;
        ArrayList<WQSQNavInfo> arrayList = this.f31663t;
        if (arrayList != null) {
            return companion.m10512a(arrayList);
        }
        Intrinsics.m3918f("navInfos");
        throw null;
    }
}
