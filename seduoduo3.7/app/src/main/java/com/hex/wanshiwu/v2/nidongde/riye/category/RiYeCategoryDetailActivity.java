package com.hex.wanshiwu.v2.nidongde.riye.category;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.riye.video.RiYeVideosFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeCategoryDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.category.RiYeCategoryDetailActivity */
/* loaded from: classes2.dex */
public final class RiYeCategoryDetailActivity extends SingleFragmentActivity<RiYeVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f31182t;

    /* compiled from: RiYeCategoryDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.riye.category.RiYeCategoryDetailActivity$Companion */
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
        public final Intent m11487a(@NotNull Context context, @NotNull String param) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(param, "param");
            Intent intent = new Intent(context, RiYeCategoryDetailActivity.class);
            intent.putExtra("key_activity_param_title", param);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str) {
        return Companion.m11487a(context, str);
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
        String stringExtra = getIntent().getStringExtra("key_activity_param_title");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31182t = stringExtra;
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
    public RiYeVideosFragment createFragment() {
        RiYeVideosFragment.Companion companion = RiYeVideosFragment.f31205fa;
        String str = this.f31182t;
        if (str != null) {
            return companion.m11389a(str);
        }
        Intrinsics.m3918f("param");
        throw null;
    }
}
