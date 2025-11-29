package com.hex.wanshiwu.v2.nidongde.loufeng.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.BaseFragment;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.loufeng.api.LFApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainActivity */
/* loaded from: classes2.dex */
public final class LouFengMainActivity extends SingleFragmentActivity<BaseFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f30437t = "";

    /* compiled from: LouFengMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LouFengMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m12623a(@NotNull Context context, @NotNull String config) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(config, "config");
            Intent intent = new Intent(context, LouFengMainActivity.class);
            intent.putExtra("key_activity_param_pin_dao_config", config);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public BaseFragment createFragment() {
        return LouFengMainTabFragment.f30438ea.m12616a(this.f30437t);
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        m12624o();
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m12625n();
    }

    /* renamed from: n */
    public final void m12625n() {
        LFApi.Companion companion = LFApi.f30423a;
        String BASE_URL = AppConst.LouFengConfig.f28831a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m12639a(BASE_URL);
    }

    /* renamed from: o */
    public final void m12624o() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_pin_dao_config");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30437t = stringExtra;
    }
}
