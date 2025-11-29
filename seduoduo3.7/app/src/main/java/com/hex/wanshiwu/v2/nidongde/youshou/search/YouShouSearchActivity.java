package com.hex.wanshiwu.v2.nidongde.youshou.search;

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

/* compiled from: YouShouSearchActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchActivity */
/* loaded from: classes2.dex */
public final class YouShouSearchActivity extends SingleFragmentActivity<YouShouSearchFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: YouShouSearchActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9493a(@NotNull Activity activity) {
            Intrinsics.m3923c(activity, "activity");
            return new Intent(activity, YouShouSearchActivity.class);
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.you_shou_bg));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public YouShouSearchFragment createFragment() {
        return YouShouSearchFragment.f32096ea.m9459a();
    }
}
