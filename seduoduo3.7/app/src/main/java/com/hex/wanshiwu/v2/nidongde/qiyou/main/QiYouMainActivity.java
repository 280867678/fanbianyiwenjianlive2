package com.hex.wanshiwu.v2.nidongde.qiyou.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainActivity */
/* loaded from: classes2.dex */
public final class QiYouMainActivity extends SingleFragmentActivity<QiYouMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public ArrayList<QiYouNavInfo> f31142t;

    /* compiled from: QiYouMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.main.QiYouMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11590a(@NotNull Activity activity, @NotNull List<QiYouNavInfo> navInfoData) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navInfoData, "navInfoData");
            Intent intent = new Intent(activity, QiYouMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(navInfoData));
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.qiyou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        ArrayList<QiYouNavInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f31142t = parcelableArrayListExtra;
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
    public QiYouMainTabFragment createFragment() {
        QiYouMainTabFragment.Companion companion = QiYouMainTabFragment.f31143ea;
        ArrayList<QiYouNavInfo> arrayList = this.f31142t;
        if (arrayList != null) {
            return companion.m11578a(arrayList);
        }
        Intrinsics.m3918f("navInfoData");
        throw null;
    }
}
