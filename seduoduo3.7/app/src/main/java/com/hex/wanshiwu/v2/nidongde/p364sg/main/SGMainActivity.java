package com.hex.wanshiwu.v2.nidongde.p364sg.main;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.p364sg.util.SGHandler;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.main.SGMainActivity */
/* loaded from: classes2.dex */
public final class SGMainActivity extends SingleFragmentActivity<SGMainFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31263t = Platform.XingFuBao_LaJiao_QiuKui.f31561ua;
    @NotNull

    /* renamed from: u */
    public String f31264u = "";

    /* compiled from: SGMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.sg.main.SGMainActivity$Companion */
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
        public final Intent m11284a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, SGMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_3", title);
            return intent;
        }
    }

    /* renamed from: c */
    private final void m11285c() {
        SGHandler sGHandler = SGHandler.f31271a;
        Platform a = Platform.m10779a(this.f31263t);
        Intrinsics.m3926b(a, "of(type)");
        sGHandler.m11269a(a);
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str) {
        return Companion.m11284a(context, i, str);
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
        this.f31263t = getIntent().getIntExtra("key_activity_param_1", Platform.XingFuBao_LaJiao_QiuKui.f31561ua);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31264u = stringExtra;
        m11285c();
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
    public SGMainFragment createFragment() {
        return SGMainFragment.f31265ea.m11271a(this.f31263t, this.f31264u);
    }
}
