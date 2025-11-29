package com.hex.wanshiwu.v2.nidongde.p357hg.collection;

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

/* compiled from: HGCollectionActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.collection.HGCollectionActivity */
/* loaded from: classes2.dex */
public final class HGCollectionActivity extends SingleFragmentActivity<HGCollectionContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f29867t = "";
    @NotNull

    /* renamed from: u */
    public String f29868u = "";
    @NotNull

    /* renamed from: v */
    public String f29869v = "";

    /* compiled from: HGCollectionActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.collection.HGCollectionActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m13540a(@NotNull Activity activity, @NotNull String navId, @NotNull String navTitle, @NotNull String clsId) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navId, "navId");
            Intrinsics.m3923c(navTitle, "navTitle");
            Intrinsics.m3923c(clsId, "clsId");
            Intent intent = new Intent(activity, HGCollectionActivity.class);
            intent.putExtra("key_activity_param_1", navId);
            intent.putExtra("key_activity_param_2", navTitle);
            intent.putExtra("key_activity_param_3", clsId);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29867t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29869v = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra3);
        this.f29868u = stringExtra3;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.mm_default_bg_color));
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public HGCollectionContentFragment createFragment() {
        return HGCollectionContentFragment.f29870fa.m13529a(this.f29867t, this.f29869v, this.f29868u);
    }
}
