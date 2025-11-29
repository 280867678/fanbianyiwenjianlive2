package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blmvl.blvl.fragment.VideoCreatorRankFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoCreatorRankFragment extends AbsFragment {

    /* renamed from: b */
    public MagicIndicator f1371b;

    /* renamed from: c */
    public MyViewPager f1372c;

    /* renamed from: d */
    public List<String> f1373d = null;

    /* renamed from: e */
    public int f1374e;

    /* renamed from: com.blmvl.blvl.fragment.VideoCreatorRankFragment$a */
    /* loaded from: classes.dex */
    public class C0784a extends CommonNavigatorAdapter {

        /* renamed from: com.blmvl.blvl.fragment.VideoCreatorRankFragment$a$a */
        /* loaded from: classes.dex */
        public class C0785a implements CommonPagerTitleView.AbstractC0922b {

            /* renamed from: a */
            public final /* synthetic */ TextView f1376a;

            public C0785a(TextView textView) {
                this.f1376a = textView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: a */
            public void mo19970a(int i, int i2) {
                this.f1376a.setTextColor(VideoCreatorRankFragment.this.getResources().getColor(R.color.color_80fff));
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: a */
            public void mo19969a(int i, int i2, float f, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: b */
            public void mo19968b(int i, int i2) {
                this.f1376a.setTextColor(VideoCreatorRankFragment.this.getResources().getColor(R.color.white));
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
            /* renamed from: b */
            public void mo19967b(int i, int i2, float f, boolean z) {
            }
        }

        public C0784a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (VideoCreatorRankFragment.this.f1373d == null) {
                return 0;
            }
            return VideoCreatorRankFragment.this.f1373d.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: b */
        public float mo8982b(Context context, int i) {
            return 1.0f;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.view_rank_tab, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
            textView.setText((CharSequence) VideoCreatorRankFragment.this.f1373d.get(i));
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCreatorRankFragment.C0784a.this.m20271a(i, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0785a(textView));
            return commonPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m20271a(int i, View view) {
            VideoCreatorRankFragment.this.f1372c.setCurrentItem(i);
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
            float dimension = context.getResources().getDimension(R.dimen.dimen_30dp);
            lineGradientPagerIndicator.setLineHeight(dimension);
            lineGradientPagerIndicator.setRoundRadius(dimension / 2.0f);
            lineGradientPagerIndicator.setGradientColorList(new int[]{VideoCreatorRankFragment.this.getResources().getColor(R.color.color_cb4aed), VideoCreatorRankFragment.this.getResources().getColor(R.color.color_5d3ef9)});
            lineGradientPagerIndicator.setGradientPositionList(new float[]{0.0f, 1.0f});
            return lineGradientPagerIndicator;
        }
    }

    public final void initView(View view) {
        if (getArguments() != null) {
            this.f1374e = getArguments().getInt("out_type", 1);
            this.f1371b = (MagicIndicator) view.findViewById(R.id.indicator);
            this.f1371b.setBackgroundResource(R.drawable.bg_rank_indicator);
            this.f1372c = (MyViewPager) view.findViewById(R.id.viewPager);
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_creator;
    }

    /* renamed from: t */
    public final void m20274t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoCreatorRankInnerFragment.m20269b(this.f1374e, ConstantUtils.TOP_DAY));
        arrayList.add(VideoCreatorRankInnerFragment.m20269b(this.f1374e, ConstantUtils.TOP_WEEK));
        arrayList.add(VideoCreatorRankInnerFragment.m20269b(this.f1374e, "moon"));
        this.f1372c.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    /* renamed from: v */
    public final void m20273v() {
        this.f1373d = new ArrayList();
        this.f1373d.add(CustomWordUtil.m9463a((int) R.string.main_rank_list_day));
        this.f1373d.add(CustomWordUtil.m9463a((int) R.string.main_rank_list_week));
        this.f1373d.add(CustomWordUtil.m9463a((int) R.string.main_rank_list_month));
    }

    /* renamed from: w */
    public final void m20272w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0784a());
            this.f1371b.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1371b, this.f1372c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static VideoCreatorRankFragment m20277a(int i) {
        VideoCreatorRankFragment videoCreatorRankFragment = new VideoCreatorRankFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("out_type", i);
        videoCreatorRankFragment.setArguments(bundle);
        return videoCreatorRankFragment;
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: a */
    public void mo20157a(View view) {
        initView(view);
        m20273v();
        m20274t();
        m20272w();
        LogUtil.m9410a("BL_VIDEO_CREATOR_PAGE");
    }
}
