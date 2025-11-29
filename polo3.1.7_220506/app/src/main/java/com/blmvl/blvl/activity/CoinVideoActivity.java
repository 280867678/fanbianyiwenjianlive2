package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.CoinVideoActivity;
import com.blmvl.blvl.fragment.BoughtVideoListFragment;
import com.blmvl.blvl.fragment.CoinVideoFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class CoinVideoActivity extends AbsActivity {

    /* renamed from: b */
    public ViewPager f411b;

    /* renamed from: c */
    public MagicIndicator f412c;

    /* renamed from: d */
    public List<String> f413d = null;

    /* renamed from: e */
    public List<Integer> f414e = null;

    /* renamed from: com.blmvl.blvl.activity.CoinVideoActivity$a */
    /* loaded from: classes.dex */
    public class C0600a extends CommonNavigatorAdapter {

        /* renamed from: com.blmvl.blvl.activity.CoinVideoActivity$a$a */
        /* loaded from: classes.dex */
        public class C0601a implements CommonPagerTitleView.AbstractC0922b {

            /* renamed from: a */
            public final /* synthetic */ TextView f416a;

            /* renamed from: b */
            public final /* synthetic */ ImageView f417b;

            public C0601a(C0600a aVar, TextView textView, ImageView imageView) {
                this.f416a = textView;
                this.f417b = imageView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: a */
            public void mo19970a(int i, int i2) {
                this.f416a.setSelected(false);
                this.f417b.setSelected(false);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: a */
            public void mo19969a(int i, int i2, float f, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: b */
            public void mo19968b(int i, int i2) {
                this.f416a.setSelected(true);
                this.f417b.setSelected(true);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: b */
            public void mo19967b(int i, int i2, float f, boolean z) {
            }
        }

        public C0600a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (CoinVideoActivity.this.f413d == null) {
                return 0;
            }
            return CoinVideoActivity.this.f413d.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return null;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.tab_coin_video_view, (ViewGroup) null);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.img_tab_title);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_tab_title);
            textView.setText((CharSequence) CoinVideoActivity.this.f413d.get(i));
            imageView.setImageResource(((Integer) CoinVideoActivity.this.f414e.get(i)).intValue());
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinVideoActivity.C0600a.this.m21222a(i, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0601a(this, textView, imageView));
            return commonPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m21222a(int i, View view) {
            CoinVideoActivity.this.f411b.setCurrentItem(i);
        }
    }

    /* renamed from: G */
    public final void m21229G() {
        try {
            this.f413d = new ArrayList();
            this.f413d.add(getString(R.string.str_plaza));
            this.f413d.add(getString(R.string.str_bought));
            this.f414e = new ArrayList();
            this.f414e.add(Integer.valueOf((int) R.drawable.ic_tab_coin_selector));
            this.f414e.add(Integer.valueOf((int) R.drawable.ic_tab_coin_buy_selector));
            ArrayList arrayList = new ArrayList();
            arrayList.add(CoinVideoFragment.newInstance());
            arrayList.add(BoughtVideoListFragment.newInstance());
            this.f411b.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m21228N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new C0600a());
            this.f412c.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f412c, this.f411b);
            this.f411b.setCurrentItem(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m21227Q() {
        this.f411b = (ViewPager) findViewById(R.id.viewPager);
        this.f412c = (MagicIndicator) findViewById(R.id.indicator);
        m21291d("鑽石廣場");
        LogUtil.m9410a("BL_COIN_VIDEO_PAGE");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_coin_video;
    }

    /* renamed from: a */
    public static void m21226a(Context context) {
        context.startActivity(new Intent(context, CoinVideoActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21227Q();
        m21229G();
        m21228N();
    }
}
