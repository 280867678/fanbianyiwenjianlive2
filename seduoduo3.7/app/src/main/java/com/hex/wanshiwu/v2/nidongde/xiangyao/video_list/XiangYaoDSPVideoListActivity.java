package com.hex.wanshiwu.v2.nidongde.xiangyao.video_list;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoDSPVideoListActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListActivity */
/* loaded from: classes2.dex */
public final class XiangYaoDSPVideoListActivity extends SingleFragmentActivity<XiangYaoDSPVideoListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31824t = -1;
    @NotNull

    /* renamed from: u */
    public String f31825u = "";
    @NotNull

    /* renamed from: v */
    public String f31826v = "";

    /* compiled from: XiangYaoDSPVideoListActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10104a(@NotNull Activity activity, int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, XiangYaoDSPVideoListActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", param);
            intent.putExtra("key_activity_param_3", navTitle);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f31824t = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31825u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31826v = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.fg_action_bar_bg));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public XiangYaoDSPVideoListFragment createFragment() {
        return XiangYaoDSPVideoListFragment.f31827fa.m10089a(this.f31824t, this.f31825u, this.f31826v);
    }
}
