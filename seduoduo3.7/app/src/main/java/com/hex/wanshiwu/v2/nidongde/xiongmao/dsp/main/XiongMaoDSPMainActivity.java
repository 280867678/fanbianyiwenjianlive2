package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main;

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
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPVideoFragment;
import com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoVideoListFragment;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoDSPMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity */
/* loaded from: classes2.dex */
public final class XiongMaoDSPMainActivity extends AbsBottomNavigationActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: w */
    public int f31924w = Platform.XiongMaoDSP.f31561ua;

    /* compiled from: XiongMaoDSPMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m9880a(@NotNull Activity activity, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intent intent = new Intent(activity, XiongMaoDSPMainActivity.class);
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
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$initBottomTabs$1
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiongMaoDSPVideoFragment.Companion.m9830a(XiongMaoDSPVideoFragment.f31942ea, 0, null, 0, 0, 15, null);
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.main.XiongMaoDSPMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return XiongMaoVideoListFragment.f31964fa.m9779a(2, "", "最新");
            }
        }});
    }

    public final int getPlatform() {
        return this.f31924w;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        this.f31924w = getIntent().getIntExtra("key_activity_param_1", Platform.AVF.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        UltimateBarX.m6263a(this, XiongMaoDSPMainActivity$initConfigStatusBar$1.f31925b);
    }

    public final void setPlatform(int i) {
        this.f31924w = i;
    }
}
