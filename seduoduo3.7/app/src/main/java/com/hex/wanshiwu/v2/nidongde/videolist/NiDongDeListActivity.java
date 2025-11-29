package com.hex.wanshiwu.v2.nidongde.videolist;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.base.BaseToolbarActivity;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.hex.wanshiwu.v2.core.adapter.FragmentStateWithTitleAdapter;
import com.hex.wanshiwu.v2.core.permission.IRoleSupporter;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity */
/* loaded from: classes2.dex */
public class NiDongDeListActivity extends BaseToolbarActivity implements IRoleSupporter {
    public static final String CHANNELS = "channels";
    public static final String IS_FREE = "is_free";
    public static final String TITLE = "title";
    public static final String TYPE = "type";

    /* renamed from: y */
    public static final String f31482y = "NiDongDeListActivity";

    /* renamed from: A */
    public Platform f31483A;

    /* renamed from: B */
    public String f31484B = "";

    /* renamed from: C */
    public boolean f31485C = false;

    /* renamed from: D */
    public List<Channel> f31486D = new ArrayList();
    public TabLayout mSlidingTab;
    public ViewPager2 mViewPager;

    /* renamed from: z */
    public FragmentStateWithTitleAdapter f31487z;

    public static void startActivity(Context context, String str, int i, String str2, boolean z) {
        try {
            Intent intent = new Intent(context, NiDongDeListActivity.class);
            intent.putExtra("type", i);
            intent.putExtra(TITLE, str);
            intent.putExtra("is_free", z);
            intent.putExtra(CHANNELS, str2);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity, com.fanchen.imovie.base.BaseActivity
    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
        super.mo10678a(bundle, layoutInflater);
        m10781m();
        m10780n();
        m10782l();
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: g */
    public int mo10656g() {
        return R.layout.activity_ni_dong_de;
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity
    public String getActivityTitle() {
        return this.f31484B;
    }

    @Override // com.hex.wanshiwu.p345v2.core.permission.IRoleSupporter
    public boolean isFree() {
        return this.f31485C;
    }

    /* renamed from: k */
    public int m10783k() {
        return this.f31487z.mo8888b() < 5 ? 1 : 0;
    }

    /* renamed from: l */
    public void m10782l() {
        FirebaseCrashlytics a = FirebaseCrashlytics.m16552a();
        a.m16549a("videotab site type " + this.f31483A.f31561ua);
        if (this.f31486D.size() != 0) {
            this.f31487z = this.f31483A.m10778a(this, this.f31486D);
            this.mViewPager.setAdapter(this.f31487z);
            this.mViewPager.setOffscreenPageLimit(this.f31487z.mo8888b());
            this.mViewPager.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    super.mo9832b(i);
                    NiDongDeListActivity.this.getSwipeBackLayout().setEnableGesture(i == 0);
                }
            });
            this.mSlidingTab.setTabMode(m10783k());
            new TabLayoutMediator(this.mSlidingTab, this.mViewPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: c.c.a.g.c.F.a
                @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                /* renamed from: a */
                public final void mo19729a(TabLayout.Tab tab, int i) {
                    NiDongDeListActivity.this.m10784a(tab, i);
                }
            }).m19731a();
        }
    }

    /* renamed from: m */
    public final void m10781m() {
        this.f31485C = getIntent().getBooleanExtra("is_free", false);
        this.f31483A = Platform.m10779a(getIntent().getIntExtra("type", -1));
        this.f31484B = getIntent().getStringExtra(TITLE);
        try {
            for (String str : getIntent().getStringExtra(CHANNELS).split("&")) {
                String[] split = str.split(",");
                String str2 = split[0];
                String str3 = split[1];
                if (str3.equals("kong")) {
                    str3 = "";
                }
                this.f31486D.add(new Channel(str2, str3));
            }
        } catch (Exception e) {
            Log.e(f31482y, e.getMessage() + this.f31483A.f31561ua);
        }
    }

    /* renamed from: n */
    public final void m10780n() {
        this.mTitleView.setText(getIntent().getStringExtra(TITLE));
    }

    /* renamed from: a */
    public /* synthetic */ void m10784a(TabLayout.Tab tab, int i) {
        tab.m19765b(this.f31487z.m14652i(i));
    }
}
