package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p001v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.CoinVideoDataInfo;
import com.blmvl.blvl.bean.CoinVideoTabBean;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.baselib.view.banner.XBanner;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomAdBannerUtil;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class CoinVideoFragment extends AbsLazyFragment {

    /* renamed from: e */
    public XBanner f1140e;

    /* renamed from: f */
    public MagicIndicator f1141f;

    /* renamed from: g */
    public MyViewPager f1142g;

    /* renamed from: h */
    public List<String> f1143h = new ArrayList();

    /* renamed from: i */
    public List<Fragment> f1144i = new ArrayList();

    /* renamed from: j */
    public int f1145j;

    /* renamed from: k */
    public CommonPagerAdapter f1146k;

    /* renamed from: l */
    public AppBarLayout f1147l;

    /* renamed from: com.blmvl.blvl.fragment.CoinVideoFragment$a */
    /* loaded from: classes.dex */
    public class C0747a extends HttpCallback {
        public C0747a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(CoinVideoFragment.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CoinVideoDataInfo coinVideoDataInfo = (CoinVideoDataInfo) JSON.parseObject(str, CoinVideoDataInfo.class);
                List<AdBannerBean> ads = coinVideoDataInfo.getAds();
                if (ads == null || ads.isEmpty()) {
                    CoinVideoFragment.this.f1140e.setVisibility(8);
                } else {
                    CoinVideoFragment.this.f1140e.setVisibility(0);
                    CustomAdBannerUtil.m9489a(CoinVideoFragment.this.getContext(), CoinVideoFragment.this.f1140e, R.layout.xbanner_item_image, ads);
                }
                List<CoinVideoTabBean> tab = coinVideoDataInfo.getTab();
                if (tab != null && !tab.isEmpty()) {
                    CoinVideoFragment.this.f1141f.setVisibility(0);
                    CoinVideoFragment.this.m20495b(tab);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.CoinVideoFragment$b */
    /* loaded from: classes.dex */
    public class C0748b extends CommonNavigatorAdapter {
        public C0748b() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (CoinVideoFragment.this.f1143h == null) {
                return 0;
            }
            return CoinVideoFragment.this.f1143h.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, int i) {
            return CustomMagicIndicatorUtil.m9466a(context, i, CoinVideoFragment.this.f1143h, CoinVideoFragment.this.f1142g, 16, CoinVideoFragment.this.getContext().getResources().getColor(R.color.color_999), CoinVideoFragment.this.getContext().getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, CoinVideoFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public static CoinVideoFragment newInstance() {
        return new CoinVideoFragment();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20497b(view);
        this.f1146k = new CommonPagerAdapter(getChildFragmentManager());
        this.f1142g.setAdapter(this.f1146k);
        this.f1142g.setOffscreenPageLimit(3);
        EventBus.m309d().m310c(this);
        m20492v();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() >= 100) {
                this.f1147l.setExpanded(false, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_coin_video;
    }

    /* renamed from: v */
    public final void m20492v() {
        HttpUtil.m9697e(new C0747a());
    }

    /* renamed from: w */
    public final void m20491w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0748b());
            this.f1141f.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1141f, this.f1142g);
            this.f1142g.setCurrentItem(this.f1145j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20495b(List<CoinVideoTabBean> list) {
        try {
            if (!this.f1144i.isEmpty()) {
                this.f1144i.clear();
            }
            if (!this.f1143h.isEmpty()) {
                this.f1143h.clear();
            }
            for (int i = 0; i < list.size(); i++) {
                CoinVideoTabBean coinVideoTabBean = list.get(i);
                this.f1143h.add(coinVideoTabBean.getName());
                if (coinVideoTabBean.isCurrent()) {
                    this.f1145j = i;
                }
                this.f1144i.add(CoinVideoListFragment.m20490a(coinVideoTabBean, i + 100));
            }
            this.f1146k.m20160a(this.f1144i);
            m20491w();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20497b(View view) {
        this.f1140e = (XBanner) view.findViewById(R.id.banner);
        CustomAdBannerUtil.m9491a(getContext(), this.f1140e);
        this.f1140e.setVisibility(8);
        this.f1141f = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f1142g = (MyViewPager) view.findViewById(R.id.viewPager);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) view.findViewById(R.id.collapsingToolbarLayout);
        this.f1147l = (AppBarLayout) view.findViewById(R.id.appBarLayout);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(R.id.coordinatorLayout);
    }
}
