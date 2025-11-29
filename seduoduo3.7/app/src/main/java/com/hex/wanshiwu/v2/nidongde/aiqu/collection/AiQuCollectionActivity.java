package com.hex.wanshiwu.v2.nidongde.aiqu.collection;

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

/* compiled from: AiQuCollectionActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuCollectionActivity */
/* loaded from: classes2.dex */
public final class AiQuCollectionActivity extends SingleFragmentActivity<AiQuCollectionFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f29288t = "";

    /* compiled from: AiQuCollectionActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuCollectionActivity$Companion */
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
        public final Intent m14332a(@NotNull Context context, @NotNull String spid) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(spid, "spid");
            Intent intent = new Intent(context, AiQuCollectionActivity.class);
            intent.putExtra("KEY_NI_DONG_DE_PARAM_COLLECTION_ID", spid);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str) {
        return Companion.m14332a(context, str);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.aq_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("KEY_NI_DONG_DE_PARAM_COLLECTION_ID");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29288t = stringExtra;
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
    public AiQuCollectionFragment createFragment() {
        return AiQuCollectionFragment.f29289fa.m14321a(this.f29288t);
    }
}
