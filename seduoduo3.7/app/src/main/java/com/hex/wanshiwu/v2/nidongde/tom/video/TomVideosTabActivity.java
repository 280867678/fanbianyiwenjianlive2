package com.hex.wanshiwu.v2.nidongde.tom.video;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.tom.model.TomCategoryWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomVideosTabActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabActivity */
/* loaded from: classes2.dex */
public final class TomVideosTabActivity extends SingleFragmentActivity<TomVideosTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public final ArrayList<TomCategoryWrapper> f31478t = new ArrayList<>();

    /* compiled from: TomVideosTabActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tom.video.TomVideosTabActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10795a(@NotNull Activity activity, @NotNull ArrayList<TomCategoryWrapper> data) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(data, "data");
            Intent intent = new Intent(activity, TomVideosTabActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", data);
            return intent;
        }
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
        this.f31478t.clear();
        try {
            this.f31478t.addAll(getIntent().getParcelableArrayListExtra("key_activity_param_1"));
        } catch (Exception e) {
            e.printStackTrace();
        }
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
    public TomVideosTabFragment createFragment() {
        return TomVideosTabFragment.f31479ea.m10785a(this.f31478t);
    }
}
