package com.blmvl.blvl.fragment;

import android.content.Context;
import android.view.View;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;

/* loaded from: classes.dex */
public class PersonalWorkContainerFragment extends AbsLazyFragment {

    /* renamed from: e */
    public MagicIndicator f1302e;

    /* renamed from: f */
    public MyViewPager f1303f;

    /* renamed from: g */
    public List<String> f1304g = null;

    /* renamed from: h */
    public int f1305h;

    /* renamed from: i */
    public int f1306i;

    /* renamed from: com.blmvl.blvl.fragment.PersonalWorkContainerFragment$a */
    /* loaded from: classes.dex */
    public class C0769a extends CommonNavigatorAdapter {
        public C0769a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (PersonalWorkContainerFragment.this.f1304g == null) {
                return 0;
            }
            return PersonalWorkContainerFragment.this.f1304g.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, int i) {
            return CustomMagicIndicatorUtil.m9466a(context, i, PersonalWorkContainerFragment.this.f1304g, PersonalWorkContainerFragment.this.f1303f, 15, PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_999), PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f1305h = getArguments().getInt("key_uid");
            this.f1306i = getArguments().getInt("key_type");
            m20361b(view);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        m20359v();
        m20358w();
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_personal_work_container;
    }

    /* renamed from: v */
    public final void m20359v() {
        ArrayList arrayList = new ArrayList();
        this.f1304g = new ArrayList();
        int i = 2;
        int i2 = 1;
        if (this.f1306i == 1) {
            i = 1;
        } else {
            i2 = 2;
        }
        arrayList.add(PersonalVideoListFragment.m20383a(i, this.f1305h));
        this.f1304g.add(CustomWordUtil.m9463a((int) R.string.str_video));
        arrayList.add(PersonalVideoCollectListFragment.m20389a(i2, this.f1305h));
        this.f1304g.add(CustomWordUtil.m9463a((int) R.string.str_video_collect));
        this.f1303f.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    /* renamed from: w */
    public final void m20358w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0769a());
            this.f1302e.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1302e, this.f1303f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20361b(View view) {
        this.f1302e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f1303f = (MyViewPager) view.findViewById(R.id.viewPager);
    }
}
