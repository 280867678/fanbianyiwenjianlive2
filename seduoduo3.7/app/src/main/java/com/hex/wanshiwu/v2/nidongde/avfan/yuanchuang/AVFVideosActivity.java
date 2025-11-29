package com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang;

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

/* compiled from: AVFVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosActivity */
/* loaded from: classes2.dex */
public final class AVFVideosActivity extends SingleFragmentActivity<AVFVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public int f29457t;
    @NotNull

    /* renamed from: u */
    public String f29458u = "";

    /* renamed from: v */
    public int f29459v;

    /* compiled from: AVFVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFVideosActivity$Companion */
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
        public final Intent m14096a(@NotNull Context context, int i, @NotNull String title, int i2) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, AVFVideosActivity.class);
            intent.putExtra("key_activity_param_1", i);
            intent.putExtra("key_activity_param_2", title);
            intent.putExtra("key_activity_param_3", i2);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, int i, @NotNull String str, int i2) {
        return Companion.m14096a(context, i, str, i2);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        this.f29457t = getIntent().getIntExtra("key_activity_param_1", 0);
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra);
        this.f29458u = stringExtra;
        this.f29459v = getIntent().getIntExtra("key_activity_param_3", 0);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().setStatusBarColor(getColor(R.color.avf_bg));
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public AVFVideosFragment createFragment() {
        return AVFVideosFragment.f29460fa.m14081a(this.f29457t, this.f29458u, this.f29459v);
    }
}
