package com.hex.wanshiwu.v2.nidongde.smt.main;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hex.wanshiwu.v2.core.component.AbsBottomNavigationWithToolBarActivity;
import com.hex.wanshiwu.v2.core.component.model.BottomNavigationTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.smt.search.SMTSearchActivity;
import com.hex.wanshiwu.v2.nidongde.smt.selection.SMTSelectionVideoFragment;
import com.hex.wanshiwu.v2.nidongde.smt.video.SMTVideoTabFragment;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMTMainActivity.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.main.SMTMainActivity */
/* loaded from: classes2.dex */
public final class SMTMainActivity extends AbsBottomNavigationWithToolBarActivity {
    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: x */
    public ArrayList<KSTab> f31330x;

    /* renamed from: y */
    public int f31331y = Platform.SMT.f31561ua;

    /* compiled from: SMTMainActivity.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.smt.main.SMTMainActivity$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Intent m11138a(@NotNull Activity activity, @NotNull List<KSTab> navInfoData, int i) {
            Intrinsics.m3923c(activity, "activity");
            Intrinsics.m3923c(navInfoData, "navInfoData");
            Intent intent = new Intent(activity, SMTMainActivity.class);
            intent.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(navInfoData));
            intent.putExtra("key_activity_param_2", i);
            return intent;
        }
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: a */
    public void mo9281a(@NotNull View toolBarContainer, @NotNull TextView titleView, @NotNull ImageView navBackView) {
        Intrinsics.m3923c(toolBarContainer, "toolBarContainer");
        Intrinsics.m3923c(titleView, "titleView");
        Intrinsics.m3923c(navBackView, "navBackView");
        toolBarContainer.setBackgroundColor(getResources().getColor(R.color.smt_selected_color));
        titleView.setTextColor(getResources().getColor(R.color.white));
        navBackView.setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
        ImageView imageView = (ImageView) toolBarContainer.findViewById(R.id.nav_search);
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getResources().getColor(R.color.white)));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.B.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SMTMainActivity.m11140a(SMTMainActivity.this, view);
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    /* renamed from: i */
    public void mo9882i() {
        super.mo9882i();
        ArrayList<KSTab> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        Intrinsics.m3934a(parcelableArrayListExtra);
        this.f31330x = parcelableArrayListExtra;
        this.f31331y = getIntent().getIntExtra("key_activity_param_2", Platform.SMT.f31561ua);
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    public void initConfigStatusBar() {
        getWindow().setStatusBarColor(getColor(R.color.smt_selected_color));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationWithToolBarActivity
    /* renamed from: j */
    public void mo11139j() {
        this.f29024w = "水蜜桃视频";
    }

    /* renamed from: a */
    public static final void m11140a(SMTMainActivity this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.startActivity(SMTSearchActivity.Companion.m11137a(this$0));
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.AbsBottomNavigationActivity
    @NotNull
    /* renamed from: a */
    public List<BottomNavigationTab> mo9280a(@NotNull BottomNavigationView bnv) {
        Intrinsics.m3923c(bnv, "bnv");
        bnv.setBackgroundColor(getResources().getColor(R.color.white));
        bnv.setItemTextColor(getResources().getColorStateList(R.color.smt_bottom_tab_text_color_selector));
        bnv.setItemBackground(ResourcesCompat.m40076a(getResources(), R.color.white, null));
        return CollectionsKt__CollectionsKt.m4210a((Object[]) new BottomNavigationTab[]{new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.smt.main.SMTMainActivity$initBottomTabs$1
            {
                super(R.string.xj_nav_tab_index_title, R.drawable.smt_tab_shou_ye_selector);
            }

            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                ArrayList<KSTab> arrayList;
                int i;
                SMTVideoTabFragment.Companion companion = SMTVideoTabFragment.f31355ea;
                arrayList = SMTMainActivity.this.f31330x;
                if (arrayList != null) {
                    i = SMTMainActivity.this.f31331y;
                    return companion.m11045a(arrayList, i);
                }
                Intrinsics.m3918f("navInfoData");
                throw null;
            }
        }, new BottomNavigationTab() { // from class: com.hex.wanshiwu.v2.nidongde.smt.main.SMTMainActivity$initBottomTabs$2
            @Override // com.hex.wanshiwu.p345v2.core.component.model.BottomNavigationTab
            @NotNull
            /* renamed from: c */
            public Fragment mo9278c() {
                return SMTSelectionVideoFragment.f31340ea.m11076a();
            }
        }});
    }
}
