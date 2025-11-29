package com.hex.wanshiwu.v2.nidongde.yingtao.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTCategory;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.main.YTMainActivity */
/* loaded from: classes2.dex */
public final class YTMainActivity extends SingleFragmentActivity<YTMainTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public final List<YTCategory> f32056t = new ArrayList();

    /* compiled from: YTMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.main.YTMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9602a(@NotNull Activity activity, @NotNull List<YTCategory> categories) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(categories, "categories");
            Intent intent = new Intent(activity, YTMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(categories));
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
        this.f32056t.clear();
        List<YTCategory> list = this.f32056t;
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        list.addAll(parcelableArrayListExtra);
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
    public YTMainTabFragment createFragment() {
        return YTMainTabFragment.f32057ea.m9592a(this.f32056t);
    }
}
