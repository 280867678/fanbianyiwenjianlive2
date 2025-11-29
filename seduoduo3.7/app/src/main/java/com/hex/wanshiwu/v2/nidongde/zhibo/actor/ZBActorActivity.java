package com.hex.wanshiwu.v2.nidongde.zhibo.actor;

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

/* compiled from: ZBActorActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.actor.ZBActorActivity */
/* loaded from: classes2.dex */
public final class ZBActorActivity extends SingleFragmentActivity<ZBActorsFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f32151t = "";
    @NotNull

    /* renamed from: u */
    public String f32152u = "";

    /* renamed from: v */
    public int f32153v = 1;

    /* compiled from: ZBActorActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.actor.ZBActorActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9309a(@NotNull Activity activity, @NotNull String navId, @NotNull String navTitle, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navId, "navId");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, ZBActorActivity.class);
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
        this.f32151t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f32152u = stringExtra2;
        this.f32153v = getIntent().getIntExtra("key_activity_param_3", 1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.white));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ZBActorsFragment createFragment() {
        return ZBActorsFragment.f32155fa.m9298a(this.f32151t, this.f32152u, this.f32153v);
    }
}
