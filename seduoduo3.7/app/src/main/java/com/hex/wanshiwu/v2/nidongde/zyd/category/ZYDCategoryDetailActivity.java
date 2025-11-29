package com.hex.wanshiwu.v2.nidongde.zyd.category;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.zyd.video.ZYDVideosFragment;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCategoryDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.category.ZYDCategoryDetailActivity */
/* loaded from: classes2.dex */
public final class ZYDCategoryDetailActivity extends SingleFragmentActivity<ZYDVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f32187t;

    /* renamed from: u */
    public String f32188u;

    /* compiled from: ZYDCategoryDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.category.ZYDCategoryDetailActivity$Companion */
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
        public final Intent m9264a(@NotNull Context context, @NotNull String title, @NotNull String id) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            Intent intent = new Intent(context, ZYDCategoryDetailActivity.class);
            intent.putExtra("key_activity_param_1", id);
            intent.putExtra("key_activity_param_title", title);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return Companion.m9264a(context, str, str2);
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
        this.f32187t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_title");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f32188u = stringExtra2;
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
    public ZYDVideosFragment createFragment() {
        ZYDVideosFragment.Companion companion = ZYDVideosFragment.f32210fa;
        String str = this.f32187t;
        if (str != null) {
            return companion.m9158a(str);
        }
        Intrinsics.m3918f(VUserManagerService.ATTR_ID);
        throw null;
    }
}
