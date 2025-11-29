package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.videos;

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

/* compiled from: KSDSPVideoListActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.videos.KSDSPVideoListActivity */
/* loaded from: classes2.dex */
public final class KSDSPVideoListActivity extends SingleFragmentActivity<KSDSPVideoListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30212t = -1;
    @NotNull

    /* renamed from: u */
    public String f30213u = "";
    @NotNull

    /* renamed from: v */
    public String f30214v = "";

    /* compiled from: KSDSPVideoListActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.videos.KSDSPVideoListActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12953a(@NotNull Activity activity, int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, KSDSPVideoListActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", param);
            intent.putExtra("key_activity_param_3", navTitle);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30212t = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30213u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f30214v = stringExtra2;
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
    public KSDSPVideoListFragment createFragment() {
        return KSDSPVideoListFragment.f30215fa.m12938a(this.f30212t, this.f30213u, this.f30214v);
    }
}
