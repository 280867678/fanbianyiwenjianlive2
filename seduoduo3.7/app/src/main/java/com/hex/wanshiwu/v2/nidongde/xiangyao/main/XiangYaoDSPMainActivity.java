package com.hex.wanshiwu.v2.nidongde.xiangyao.main;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPVideoFragment;
import com.hex.wanshiwu.v2.nidongde.xiangyao.video_list.XiangYaoDSPVideoListFragment;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiangYaoDSPMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity */
/* loaded from: classes2.dex */
public final class XiangYaoDSPMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: w */
    public int f31787w = Platform.XiangYao.f31561ua;

    /* compiled from: XiangYaoDSPMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m10188a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, XiangYaoDSPMainActivity.class);
            intent.putExtra("key_activity_param_1", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.fg_action_bar_bg));
        bnv.setItemTextColor(AppCompatResources.m42476b(this, R.color.fg_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.color.fg_action_bar_bg, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiangYaoDSPVideoFragment.Companion.m10105a(XiangYaoDSPVideoFragment.f31812ea, 0, null, 0, 0, 15, null);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiangyao.main.XiangYaoDSPMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiangYaoDSPVideoListFragment.f31827fa.m10089a(2, "", "最新");
            }
        }});
    }

    public final int getPlatform() {
        return this.f31787w;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        this.f31787w = getIntent().getIntExtra("key_activity_param_1", Platform.XiangYao.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        UltimateBarX.m6263a(this, XiangYaoDSPMainActivity$initConfigStatusBar$1.f31788b);
    }

    public final void setPlatform(int i) {
        this.f31787w = i;
    }
}
