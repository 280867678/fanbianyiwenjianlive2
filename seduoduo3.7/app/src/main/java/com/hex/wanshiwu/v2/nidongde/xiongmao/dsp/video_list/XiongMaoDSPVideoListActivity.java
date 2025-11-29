package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list;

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

/* compiled from: XiongMaoDSPVideoListActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideoListActivity */
/* loaded from: classes2.dex */
public final class XiongMaoDSPVideoListActivity extends SingleFragmentActivity<XiongMaoVideoListFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f31960t = -1;
    @NotNull

    /* renamed from: u */
    public String f31961u = "";
    @NotNull

    /* renamed from: v */
    public String f31962v = "";

    /* compiled from: XiongMaoDSPVideoListActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideoListActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9798a(@NotNull Activity activity, int i, @NotNull String param, @NotNull String navTitle) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(param, "param");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intent intent = new Intent(activity, XiongMaoDSPVideoListActivity.class);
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
        this.f31960t = getIntent().getIntExtra("key_activity_param_1", -1);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31961u = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31962v = stringExtra2;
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
    public XiongMaoVideoListFragment createFragment() {
        return XiongMaoVideoListFragment.f31964fa.m9779a(this.f31960t, this.f31961u, this.f31962v);
    }
}
