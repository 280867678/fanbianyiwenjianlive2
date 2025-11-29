package com.hex.wanshiwu.v2.nidongde.wqsq.video;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQVideoActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideoActivity */
/* loaded from: classes2.dex */
public final class WQSQVideoActivity extends SingleFragmentActivity<WQSQVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31682t;

    /* renamed from: u */
    public String f31683u;

    /* compiled from: WQSQVideoActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideoActivity$Companion */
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
        public final Intent m10450a(@NotNull Context context, @NotNull String dataFrom, int i) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(dataFrom, "dataFrom");
            Intent intent = new Intent(context, WQSQVideoActivity.class);
            intent.putExtra("key_activity_param_1", dataFrom);
            intent.putExtra("key_activity_param_2", i);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, int i) {
        return Companion.m10450a(context, str, i);
    }

    public void _$_clearFindViewByIdCache() {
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
        this.f31683u = stringExtra;
        this.f31682t = getIntent().getIntExtra("key_activity_param_2", 0);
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
    public WQSQVideosFragment createFragment() {
        WQSQVideosFragment.Companion companion = WQSQVideosFragment.f31685fa;
        String str = this.f31683u;
        if (str != null) {
            return companion.m10439a(str, new WQSQNavInfo(this.f31682t, "", 0));
        }
        Intrinsics.m3918f("dataFrom");
        throw null;
    }
}
