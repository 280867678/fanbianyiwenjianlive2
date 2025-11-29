package com.hex.wanshiwu.v2.nidongde.yaojing.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.yaojing.api.YJApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainActivity */
/* loaded from: classes2.dex */
public final class YJMainActivity extends SingleFragmentActivity<YJMainFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f32024t = Platform.YaoJing.f31561ua;
    @NotNull

    /* renamed from: u */
    public String f32025u = "";

    /* compiled from: YJMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.main.YJMainActivity$Companion */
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
        public final Intent m9659a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, YJMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_3", title);
            return intent;
        }
    }

    /* renamed from: c */
    private final void m9660c() {
        YJApi.Companion companion = YJApi.f32013a;
        String BASE_URL = AppConst.YaoJingConfig.f28988a;
        Intrinsics.m3926b(BASE_URL, "BASE_URL");
        companion.m9662a(BASE_URL);
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str) {
        return Companion.m9659a(context, i, str);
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
        this.f32024t = getIntent().getIntExtra("key_activity_param_1", Platform.YaoJing.f31561ua);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra);
        this.f32025u = stringExtra;
        m9660c();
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
    public YJMainFragment createFragment() {
        return YJMainFragment.f32026ea.m9645a(this.f32024t, this.f32025u);
    }
}
