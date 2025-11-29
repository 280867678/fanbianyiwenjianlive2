package com.hex.wanshiwu.v2.nidongde.shanque.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: ShanQueVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideosActivity */
/* loaded from: classes2.dex */
public final class ShanQueVideosActivity extends SingleFragmentActivity<ShanQueVideoFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull

    /* renamed from: t */
    public String f31307t = "";
    @NotNull

    /* renamed from: u */
    public String f31308u = "";
    @NotNull

    /* renamed from: v */
    public String f31309v = "";

    /* compiled from: ShanQueVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.video.ShanQueVideosActivity$Companion */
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
        public final Intent m11184a(@NotNull Context context, @NotNull String fromTabNav, @NotNull String requestParam, @NotNull String title) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(fromTabNav, "fromTabNav");
            Intrinsics.m3923c(requestParam, "requestParam");
            Intrinsics.m3923c(title, "title");
            Intent intent = new Intent(context, ShanQueVideosActivity.class);
            intent.putExtra("key_activity_param_1", requestParam);
            intent.putExtra("key_activity_param_2", title);
            intent.putExtra("key_activity_param_3", fromTabNav);
            return intent;
        }
    }

    /* renamed from: a */
    public static final void m11187a(ShanQueVideosActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.finish();
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        return Companion.m11184a(context, str, str2, str3);
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: i */
    public int mo11186i() {
        return R.layout.activity_single_fragment_with_tool_bar;
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f31307t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f31308u = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_param_2");
        Intrinsics.m3934a((Object) stringExtra3);
        this.f31309v = stringExtra3;
    }

    /* renamed from: n */
    public final void m11185n() {
        findViewById(C5413R.C5417id.app_bar).setBackgroundColor(getResources().getColor(R.color.white));
        ((TextView) findViewById(C5413R.C5417id.nav_title)).setTextColor(getResources().getColor(R.color.black));
        ((TextView) findViewById(C5413R.C5417id.nav_title)).setText(this.f31309v);
        ((ImageView) findViewById(C5413R.C5417id.nav_back)).setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.ym_indicator_color)));
        ((ImageView) findViewById(C5413R.C5417id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.A.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShanQueVideosActivity.m11187a(ShanQueVideosActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            initConfigStatusBar();
        }
        m11185n();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    @NotNull
    public ShanQueVideoFragment createFragment() {
        return ShanQueVideoFragment.f31300fa.m11189a(this.f31308u, this.f31307t);
    }
}
