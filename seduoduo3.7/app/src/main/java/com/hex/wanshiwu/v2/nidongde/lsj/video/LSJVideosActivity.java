package com.hex.wanshiwu.v2.nidongde.lsj.video;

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

/* compiled from: LSJVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosActivity */
/* loaded from: classes2.dex */
public final class LSJVideosActivity extends SingleFragmentActivity<LSJVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f30595t;
    @NotNull

    /* renamed from: u */
    public String f30596u = "";

    /* compiled from: LSJVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.video.LSJVideosActivity$Companion */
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
        public final Intent m12436a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, LSJVideosActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_3", title);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str) {
        return Companion.m12436a(context, i, str);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f30595t = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30596u = stringExtra;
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
    public LSJVideosFragment createFragment() {
        return LSJVideosFragment.Companion.m12421a(LSJVideosFragment.f30599fa, "LSJ_UP_OWNER_DETAIL_TYPE", this.f30595t, 0, 4, null);
    }
}
