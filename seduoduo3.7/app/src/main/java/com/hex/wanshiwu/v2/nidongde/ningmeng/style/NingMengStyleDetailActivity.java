package com.hex.wanshiwu.v2.nidongde.ningmeng.style;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengVideosListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengStyleDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStyleDetailActivity */
/* loaded from: classes2.dex */
public final class NingMengStyleDetailActivity extends SingleFragmentActivity<NingMengVideosListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31077t = -1;
    @NotNull

    /* renamed from: u */
    public String f31078u = "";

    /* compiled from: NingMengStyleDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStyleDetailActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11740a(@NotNull Activity activity, int i, @NotNull String categoryTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(categoryTitle, "categoryTitle");
            Intent intent = new Intent(activity, NingMengStyleDetailActivity.class);
            intent.putExtra("key_activity_param_1", i);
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
        this.f31077t = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31078u = stringExtra;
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
    public NingMengVideosListFragment createFragment() {
        return NingMengVideosListFragment.f31061fa.m11788a(this.f31077t, this.f31078u);
    }
}
