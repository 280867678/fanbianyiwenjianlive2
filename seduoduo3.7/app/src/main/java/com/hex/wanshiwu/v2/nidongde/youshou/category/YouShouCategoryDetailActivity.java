package com.hex.wanshiwu.v2.nidongde.youshou.category;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideosFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouCategoryDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.category.YouShouCategoryDetailActivity */
/* loaded from: classes2.dex */
public final class YouShouCategoryDetailActivity extends SingleFragmentActivity<YouShouVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f32084t;

    /* compiled from: YouShouCategoryDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.category.YouShouCategoryDetailActivity$Companion */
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
        public final Intent m9522a(@NotNull Context context, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, YouShouCategoryDetailActivity.class);
            intent.putExtra("key_activity_param_title", title);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str) {
        return Companion.m9522a(context, str);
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
        this.f32084t = stringExtra;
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
    public YouShouVideosFragment createFragment() {
        YouShouVideosFragment.Companion companion = YouShouVideosFragment.f32109fa;
        String str = this.f32084t;
        if (str != null) {
            return companion.m9423a(str);
        }
        Intrinsics.m3918f(NiDongDeListActivity.TITLE);
        throw null;
    }
}
