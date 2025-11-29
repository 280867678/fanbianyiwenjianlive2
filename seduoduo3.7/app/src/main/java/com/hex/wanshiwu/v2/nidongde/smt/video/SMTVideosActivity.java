package com.hex.wanshiwu.v2.nidongde.smt.video;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideosActivity */
/* loaded from: classes2.dex */
public final class SMTVideosActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f31359t = "smt_9_4_daily";
    @NotNull

    /* renamed from: u */
    public String f31360u = "";

    /* compiled from: SMTVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideosActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11044a(@NotNull Context context, @NotNull String videoFrom, @NotNull String requestParam) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(videoFrom, "videoFrom");
            Intrinsics.m3923c(requestParam, "requestParam");
            Intent intent = new Intent(context, SMTVideosActivity.class);
            intent.putExtra("key_activity_param_1", videoFrom);
            intent.putExtra("key_activity_param_2", requestParam);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return SMTVideoFragment.f31350fa.m11053a(new KSTab("", this.f31359t, "", this.f31360u), Platform.SMT.f31561ua);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31359t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31360u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }
}
