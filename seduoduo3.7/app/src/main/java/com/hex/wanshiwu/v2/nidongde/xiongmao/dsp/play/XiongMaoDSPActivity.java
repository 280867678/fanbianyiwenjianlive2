package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play;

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

/* compiled from: XiongMaoDSPActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity */
/* loaded from: classes2.dex */
public final class XiongMaoDSPActivity extends SingleFragmentActivity<XiongMaoDSPVideoFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31926t = Platform.XiongMaoDSP.f31561ua;

    /* renamed from: u */
    public int f31927u = -1;
    @NotNull

    /* renamed from: v */
    public String f31928v = "";

    /* renamed from: w */
    public int f31929w = -1;

    /* renamed from: x */
    public int f31930x = 1;

    /* compiled from: XiongMaoDSPActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9878a(@NotNull Activity activity, int i, int i2, @NotNull String requestParams, int i3, int i4) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(requestParams, "requestParams");
            Intent intent = new Intent(activity, XiongMaoDSPActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", i2);
            intent.putExtra("key_activity_param_3", requestParams);
            intent.putExtra("key_activity_param_4", i3);
            intent.putExtra("key_activity_param_5", i4);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final int getPlatform() {
        return this.f31926t;
    }

    public final void initConfigStatusBar() {
        UltimateBarX.m6263a(this, XiongMaoDSPActivity$initConfigStatusBar$1.f31931b);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        this.f31926t = getIntent().getIntExtra("key_activity_param_1", Platform.XiongMaoDSP.f31561ua);
        this.f31927u = getIntent().getIntExtra("key_activity_param_2", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f31928v = stringExtra;
        this.f31929w = getIntent().getIntExtra("key_activity_param_4", -1);
        this.f31930x = getIntent().getIntExtra("key_activity_param_5", -1);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
    }

    public final void setPlatform(int i) {
        this.f31926t = i;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public XiongMaoDSPVideoFragment createFragment() {
        return XiongMaoDSPVideoFragment.f31942ea.m9831a(this.f31927u, this.f31928v, this.f31929w, this.f31930x);
    }
}
