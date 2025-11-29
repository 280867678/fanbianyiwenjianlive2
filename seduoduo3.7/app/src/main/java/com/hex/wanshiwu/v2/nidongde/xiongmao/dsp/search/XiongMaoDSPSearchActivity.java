package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search;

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

/* compiled from: XiongMaoDSPSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchActivity */
/* loaded from: classes2.dex */
public final class XiongMaoDSPSearchActivity extends SingleFragmentActivity<XiongMaoDSPSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: XiongMaoDSPSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.search.XiongMaoDSPSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9829a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, XiongMaoDSPSearchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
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
    public XiongMaoDSPSearchFragment createFragment() {
        return XiongMaoDSPSearchFragment.f31954ea.m9799a();
    }
}
