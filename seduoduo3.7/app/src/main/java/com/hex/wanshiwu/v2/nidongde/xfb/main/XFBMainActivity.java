package com.hex.wanshiwu.v2.nidongde.xfb.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xfb.api.XFBApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XFBMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainActivity */
/* loaded from: classes2.dex */
public final class XFBMainActivity extends SingleFragmentActivity<XFBMainFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31697t = Platform.XingFuBao_LaJiao_QiuKui.f31561ua;
    @NotNull

    /* renamed from: u */
    public String f31698u = "";
    @NotNull

    /* renamed from: v */
    public String f31699v = "";

    /* compiled from: XFBMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xfb.main.XFBMainActivity$Companion */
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
        public final Intent m10432a(@NotNull Context context, int i, @NotNull String channels, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(channels, "channels");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, XFBMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", channels);
            intent.putExtra("key_activity_param_3", title);
            return intent;
        }
    }

    /* renamed from: c */
    private final void m10433c() {
        XFBHandler.f29686a = Platform.m10779a(this.f31697t);
        XFBApi.f31690a.m10435a("http://127.0.0.1");
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str, @NotNull String str2) {
        return Companion.m10432a(context, i, str, str2);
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
        this.f31697t = getIntent().getIntExtra("key_activity_param_1", Platform.XingFuBao_LaJiao_QiuKui.f31561ua);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31698u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31699v = stringExtra2;
        m10433c();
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
    public XFBMainFragment createFragment() {
        return XFBMainFragment.f31700ea.m10421a(this.f31697t, this.f31698u, this.f31699v);
    }
}
