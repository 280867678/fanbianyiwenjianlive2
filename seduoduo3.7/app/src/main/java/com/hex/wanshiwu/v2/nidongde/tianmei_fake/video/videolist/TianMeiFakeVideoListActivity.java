package com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist;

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

/* compiled from: TianMeiFakeVideoListActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity */
/* loaded from: classes2.dex */
public final class TianMeiFakeVideoListActivity extends SingleFragmentActivity<TianMeiFakeVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f31426t = "DATA_FROM_XI_LIE";

    /* renamed from: u */
    public int f31427u;

    /* compiled from: TianMeiFakeVideoListActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.video.videolist.TianMeiFakeVideoListActivity$Companion */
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
        public final Intent m10915a(@NotNull Context context, @NotNull String dataFrom, int i) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(dataFrom, "dataFrom");
            Intent intent = new Intent(context, TianMeiFakeVideoListActivity.class);
            intent.putExtra("key_activity_param_1", dataFrom);
            intent.putExtra("key_activity_param_2", i);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, int i) {
        return Companion.m10915a(context, str, i);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31426t = stringExtra;
        this.f31427u = getIntent().getIntExtra("key_activity_param_2", 0);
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
    public TianMeiFakeVideosFragment createFragment() {
        return TianMeiFakeVideosFragment.f31428fa.m10906a(this.f31426t, this.f31427u);
    }
}
