package com.blmvl.blvl.fragment;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.blmvl.blvl.fragment.VideoManageFragment;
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
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;

/* loaded from: classes.dex */
public class VideoManageFragment extends AbsLazyFragment {

    /* renamed from: e */
    public MagicIndicator f1441e;

    /* renamed from: f */
    public MyViewPager f1442f;

    /* renamed from: g */
    public LinearLayout f1443g;

    /* renamed from: h */
    public List<String> f1444h = null;

    /* renamed from: com.blmvl.blvl.fragment.VideoManageFragment$a */
    /* loaded from: classes.dex */
    public class C0795a extends CommonNavigatorAdapter {
        public C0795a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (VideoManageFragment.this.f1444h == null) {
                return 0;
            }
            return VideoManageFragment.this.f1444h.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, int i) {
            return CustomMagicIndicatorUtil.m9466a(context, i, VideoManageFragment.this.f1444h, VideoManageFragment.this.f1442f, 16, VideoManageFragment.this.getResources().getColor(R.color.color_999), VideoManageFragment.this.getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, VideoManageFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public static VideoManageFragment newInstance() {
        return new VideoManageFragment();
    }

    /* renamed from: c */
    public /* synthetic */ void m20209c(View view) {
        JumpUtil.m9417a().m9415a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20211b(view);
        this.f1443g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoManageFragment.this.m20209c(view2);
            }
        });
        m20208v();
        m20207w();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_manage;
    }

    /* renamed from: v */
    public final void m20208v() {
        this.f1444h = new ArrayList();
        this.f1444h.add(CustomWordUtil.m9463a((int) R.string.str_on_shelf_ing));
        this.f1444h.add(CustomWordUtil.m9463a((int) R.string.str_wait_review));
        this.f1444h.add(CustomWordUtil.m9463a((int) R.string.str_not_pass));
        this.f1444h.add(CustomWordUtil.m9463a((int) R.string.str_removed_shelf));
        ArrayList arrayList = new ArrayList();
        arrayList.add(WorkManageFragment.m20198a(1));
        arrayList.add(WorkManageFragment.m20198a(2));
        arrayList.add(WorkManageFragment.m20198a(3));
        arrayList.add(WorkManageFragment.m20198a(4));
        CommonPagerAdapter commonPagerAdapter = new CommonPagerAdapter(getChildFragmentManager(), arrayList);
        this.f1442f.setOffscreenPageLimit(2);
        this.f1442f.setAdapter(commonPagerAdapter);
    }

    /* renamed from: w */
    public final void m20207w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new C0795a());
            this.f1441e.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1441e, this.f1442f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20211b(View view) {
        this.f1441e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f1442f = (MyViewPager) view.findViewById(R.id.viewPager);
        this.f1443g = (LinearLayout) view.findViewById(R.id.btn_post_video);
    }
}
