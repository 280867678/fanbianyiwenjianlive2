package com.hex.wanshiwu.v2.nidongde.p354cl.video;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CLVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosActivity */
/* loaded from: classes2.dex */
public final class CLVideosActivity extends SingleFragmentActivity<CLVideoFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f29549t = "";
    @NotNull

    /* renamed from: u */
    public String f29550u = "";

    /* compiled from: CLVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.cl.video.CLVideosActivity$Companion */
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
        public final Intent m13907a(@NotNull Context context, @NotNull String fromTabNav, @NotNull String requestParam) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(fromTabNav, "fromTabNav");
            Intrinsics.m3923c(requestParam, "requestParam");
            Intent intent = new Intent(context, CLVideosActivity.class);
            intent.putExtra("key_activity_param_1", requestParam);
            intent.putExtra("key_activity_param_3", fromTabNav);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return Companion.m13907a(context, str, str2);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29549t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29550u = stringExtra2;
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
    public CLVideoFragment createFragment() {
        return CLVideoFragment.f29536fa.m13929a(this.f29550u, this.f29549t);
    }
}
