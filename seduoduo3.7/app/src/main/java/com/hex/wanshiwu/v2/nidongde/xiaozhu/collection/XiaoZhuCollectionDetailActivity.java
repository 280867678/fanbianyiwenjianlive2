package com.hex.wanshiwu.v2.nidongde.xiaozhu.collection;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuCollectionDetailActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDetailActivity */
/* loaded from: classes2.dex */
public final class XiaoZhuCollectionDetailActivity extends SingleFragmentActivity<XiaoZhuCollectionContentFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f31869t;

    /* renamed from: u */
    public String f31870u;

    /* compiled from: XiaoZhuCollectionDetailActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDetailActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10024a(@NotNull Context context, @NotNull String collectionId, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(collectionId, "collectionId");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, XiaoZhuCollectionDetailActivity.class);
            intent.putExtra("key_activity_param_1", collectionId);
            intent.putExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE, title);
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
        this.f31869t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(AbsBottomNavigationWithToolBarActivity.KEY_TOOLBAR_TITLE);
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31870u = stringExtra2;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.xz_toolbar));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public XiaoZhuCollectionContentFragment createFragment() {
        XiaoZhuCollectionContentFragment.Companion companion = XiaoZhuCollectionContentFragment.f31860fa;
        String str = this.f31869t;
        if (str != null) {
            String str2 = this.f31870u;
            if (str2 != null) {
                return companion.m10032a(str, str2);
            }
            Intrinsics.m3918f(NiDongDeListActivity.TITLE);
            throw null;
        }
        Intrinsics.m3918f("collectionId");
        throw null;
    }
}
