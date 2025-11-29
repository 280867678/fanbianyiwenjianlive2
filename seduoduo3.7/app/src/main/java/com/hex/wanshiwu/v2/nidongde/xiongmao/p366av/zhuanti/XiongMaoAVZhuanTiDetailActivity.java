package com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.zhuanti;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.xiongmao.p366av.video_list.XiongMaoAVVideosFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoAVZhuanTiDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.zhuanti.XiongMaoAVZhuanTiDetailActivity */
/* loaded from: classes2.dex */
public final class XiongMaoAVZhuanTiDetailActivity extends SingleFragmentActivity<XiongMaoAVVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f31919t = "";

    /* compiled from: XiongMaoAVZhuanTiDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.av.zhuanti.XiongMaoAVZhuanTiDetailActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9893a(@NotNull Activity activity, @NotNull String param) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(param, "param");
            Intent intent = new Intent(activity, XiongMaoAVZhuanTiDetailActivity.class);
            intent.putExtra("key_activity_param_2", param);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31919t = stringExtra;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.white));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public XiongMaoAVVideosFragment createFragment() {
        return XiongMaoAVVideosFragment.f31915fa.m9894a(this.f31919t);
    }
}
