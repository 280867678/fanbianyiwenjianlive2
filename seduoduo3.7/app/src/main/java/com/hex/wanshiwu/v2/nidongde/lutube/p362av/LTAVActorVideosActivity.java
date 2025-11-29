package com.hex.wanshiwu.v2.nidongde.lutube.p362av;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.component.SingleFragmentActivity;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTAVActorVideosActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.av.LTAVActorVideosActivity */
/* loaded from: classes2.dex */
public final class LTAVActorVideosActivity extends SingleFragmentActivity<LTAVActorVideosFragment> {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: t */
    public String f30618t;

    /* renamed from: u */
    public String f30619u;

    /* renamed from: v */
    public int f30620v;

    /* renamed from: w */
    public boolean f30621w = true;

    /* compiled from: LTAVActorVideosActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.av.LTAVActorVideosActivity$Companion */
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
        public final Intent m12403a(@NotNull Context context, @NotNull String title, @NotNull String id, int i) {
            Intrinsics.m3923c(context, "context");
            Intrinsics.m3923c(title, "title");
            Intrinsics.m3923c(id, "id");
            Intent intent = new Intent(context, LTAVActorVideosActivity.class);
            intent.putExtra("key_activity_param_1", id);
            intent.putExtra("key_activity_param_title", title);
            intent.putExtra("key_activity_param_platform", i);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newIntent(@NotNull Context context, @NotNull String str, @NotNull String str2, int i) {
        return Companion.m12403a(context, str, str2, i);
    }

    public void _$_clearFindViewByIdCache() {
    }

    public final void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(this.f30621w ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f30621w) {
            getWindow().getDecorView().setSystemUiVisibility(8192);
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.SingleFragmentActivity
    /* renamed from: l */
    public void mo9243l() {
        super.mo9243l();
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        Intrinsics.m3934a((Object) stringExtra);
        this.f30618t = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_title");
        Intrinsics.m3934a((Object) stringExtra2);
        this.f30619u = stringExtra2;
        this.f30620v = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f30621w = LTPlatformUtil.m12243a(this.f30620v);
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
    public LTAVActorVideosFragment createFragment() {
        LTAVActorVideosFragment.Companion companion = LTAVActorVideosFragment.f30622fa;
        String str = this.f30618t;
        if (str != null) {
            String str2 = this.f30619u;
            if (str2 != null) {
                return companion.m12394a(str, str2, this.f30620v);
            }
            Intrinsics.m3918f(NiDongDeListActivity.TITLE);
            throw null;
        }
        Intrinsics.m3918f(VUserManagerService.ATTR_ID);
        throw null;
    }
}
