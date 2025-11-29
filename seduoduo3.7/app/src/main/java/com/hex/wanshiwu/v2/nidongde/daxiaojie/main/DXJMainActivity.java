package com.hex.wanshiwu.v2.nidongde.daxiaojie.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.daxiaojie.api.DXJApi;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DXJMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainActivity */
/* loaded from: classes2.dex */
public final class DXJMainActivity extends SingleFragmentActivity<DXJMainFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f29575t = Platform.DXJ_AV.f31561ua;
    @NotNull

    /* renamed from: u */
    public String f29576u = "";

    /* compiled from: DXJMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.main.DXJMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final Intent m13820a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, DXJMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_3", title);
            return intent;
        }
    }

    /* renamed from: c */
    private final void m13821c() {
        DXJApi.Companion companion = DXJApi.f29567a;
        String BASE_URL = AppConst.DXJConfig.f28771a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m13823a(BASE_URL);
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str) {
        return Companion.m13820a(context, i, str);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(8192);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f29575t = getIntent().getIntExtra("key_activity_param_1", Platform.DXJ_AV.f31561ua);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29576u = stringExtra;
        m13821c();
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
    public DXJMainFragment createFragment() {
        return DXJMainFragment.f29577ea.m13806a(this.f29575t, this.f29576u);
    }
}
