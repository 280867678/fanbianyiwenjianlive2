package com.hex.wanshiwu.v2.nidongde.lailiao.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoDSPActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity */
/* loaded from: classes2.dex */
public final class LaiLiaoDSPActivity extends SingleFragmentActivity<LaiLiaoDSPVideoFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30367t = Platform.KS_DSP.f31561ua;

    /* renamed from: u */
    public int f30368u = -1;
    @NotNull

    /* renamed from: v */
    public String f30369v = "";
    @NotNull

    /* renamed from: w */
    public String f30370w = "";

    /* renamed from: x */
    public int f30371x = 1;

    /* compiled from: LaiLiaoDSPActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12750a(@NotNull Activity activity, int i, int i2, @NotNull String requestParams, @NotNull String needPlayVideoId, int i3) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(requestParams, "requestParams");
            Intrinsics.m3923c(needPlayVideoId, "needPlayVideoId");
            Intent intent = new Intent(activity, LaiLiaoDSPActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", i2);
            intent.putExtra("key_activity_param_3", requestParams);
            intent.putExtra("key_activity_param_4", needPlayVideoId);
            intent.putExtra("key_activity_param_5", i3);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final int getPlatform() {
        return this.f30367t;
    }

    public final void initConfigStatusBar() {
        UltimateBarX.m6263a(this, LaiLiaoDSPActivity$initConfigStatusBar$1.f30372b);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f30367t = getIntent().getIntExtra("key_activity_param_1", Platform.KS_DSP.f31561ua);
        this.f30368u = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f30369v = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_4");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f30370w = stringExtra2;
        this.f30371x = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }

    public final void setPlatform(int i) {
        this.f30367t = i;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public LaiLiaoDSPVideoFragment createFragment() {
        return LaiLiaoDSPVideoFragment.f30384ea.m12709a(this.f30368u, this.f30369v, this.f30370w, this.f30371x);
    }
}
