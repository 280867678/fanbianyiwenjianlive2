package com.hex.wanshiwu.v2.nidongde.lsj.search;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchActivity */
/* loaded from: classes2.dex */
public final class LSJSearchActivity extends SingleFragmentActivity<LSJSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30570t = Platform.LSJ.f31561ua;

    /* compiled from: LSJSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12500a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, LSJSearchActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30570t = getIntent().getIntExtra("key_activity_param_1", Platform.LSJ.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public LSJSearchFragment createFragment() {
        return LSJSearchFragment.f30573ea.m12462a(this.f30570t);
    }
}
