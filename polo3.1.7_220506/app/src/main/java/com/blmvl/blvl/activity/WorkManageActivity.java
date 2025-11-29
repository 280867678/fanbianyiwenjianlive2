package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.blmvl.blvl.activity.WorkManageActivity;
import com.blmvl.blvl.fragment.VideoCollectListManageFragment;
import com.blmvl.blvl.fragment.VideoManageFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class WorkManageActivity extends AbsActivity {

    /* renamed from: b */
    public MagicIndicator f1007b;

    /* renamed from: c */
    public MyViewPager f1008c;

    /* renamed from: d */
    public List<String> f1009d = null;

    /* renamed from: com.blmvl.blvl.activity.WorkManageActivity$a */
    /* loaded from: classes.dex */
    public class C0711a extends CommonNavigatorAdapter {
        public C0711a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (WorkManageActivity.this.f1009d == null) {
                return 0;
            }
            return WorkManageActivity.this.f1009d.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return null;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: b */
        public float mo8982b(Context context, int i) {
            return 1.0f;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) WorkManageActivity.this.f1009d.get(i));
            scaleTransitionPagerTitleView.setTextSize(18.0f);
            scaleTransitionPagerTitleView.setNormalColor(WorkManageActivity.this.getResources().getColor(R.color.color_80));
            scaleTransitionPagerTitleView.setSelectedColor(WorkManageActivity.this.getResources().getColor(R.color.color_1a));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.m2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WorkManageActivity.C0711a.this.m20604a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m20604a(int i, View view) {
            WorkManageActivity.this.f1008c.setCurrentItem(i);
        }
    }

    /* renamed from: G */
    public final void m20611G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoManageFragment.newInstance());
        arrayList.add(VideoCollectListManageFragment.newInstance());
        CommonPagerAdapter commonPagerAdapter = new CommonPagerAdapter(getSupportFragmentManager(), arrayList);
        this.f1008c.setOffscreenPageLimit(2);
        this.f1008c.setAdapter(commonPagerAdapter);
    }

    /* renamed from: N */
    public final void m20610N() {
        this.f1009d = new ArrayList();
        this.f1009d.add(CustomWordUtil.m9463a((int) R.string.str_video));
        this.f1009d.add(CustomWordUtil.m9463a((int) R.string.str_video_collect));
    }

    /* renamed from: Q */
    public final void m20609Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new C0711a());
            this.f1007b.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1007b, this.f1008c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m20608R() {
        this.f1007b = (MagicIndicator) findViewById(R.id.indicator);
        this.f1008c = (MyViewPager) findViewById(R.id.viewPager);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        UploadManageActivity.m20787a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_work_manage;
    }

    /* renamed from: a */
    public static void m20607a(Context context) {
        IntentUtil.m9081a(context, WorkManageActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21292c(getString(R.string.str_upload_management));
        m20608R();
        m20610N();
        m20611G();
        m20609Q();
        LogUtil.m9410a("BL_WORK_MANAGE_PAGE");
    }
}
