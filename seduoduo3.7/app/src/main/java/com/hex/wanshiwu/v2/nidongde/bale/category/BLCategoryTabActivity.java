package com.hex.wanshiwu.v2.nidongde.bale.category;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategory;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLCategoryTabActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabActivity */
/* loaded from: classes2.dex */
public final class BLCategoryTabActivity extends SingleFragmentActivity<BLCategoryTabFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f29479t = "";
    @NotNull

    /* renamed from: u */
    public String f29480u = "";

    /* renamed from: v */
    public ArrayList<BLCategory> f29481v;

    /* compiled from: BLCategoryTabActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.bale.category.BLCategoryTabActivity$Companion */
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
        public final Intent m14059a(@NotNull Context context, @NotNull String tagId, @NotNull String sortId, @NotNull ArrayList<BLCategory> sortCategories) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(tagId, "tagId");
            Intrinsics.m3923c(sortId, "sortId");
            Intrinsics.m3923c(sortCategories, "sortCategories");
            Intent intent = new Intent(context, BLCategoryTabActivity.class);
            intent.putExtra("key_activity_param_1", tagId);
            intent.putExtra("key_activity_param_2", sortId);
            intent.putParcelableArrayListExtra("key_activity_param_3", sortCategories);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull ArrayList<BLCategory> arrayList) {
        return Companion.m14059a(context, str, str2, arrayList);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.bl_toolbar));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29479t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f29480u = stringExtra2;
        ArrayList<BLCategory> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_3");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f29481v = parcelableArrayListExtra;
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
    public BLCategoryTabFragment createFragment() {
        BLCategoryTabFragment.Companion companion = BLCategoryTabFragment.f29482ea;
        String str = this.f29479t;
        String str2 = this.f29480u;
        ArrayList<BLCategory> arrayList = this.f29481v;
        if (arrayList != null) {
            return companion.m14049a(str, str2, arrayList);
        }
        Intrinsics.m3918f("sortIds");
        throw null;
    }
}
