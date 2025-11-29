package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.Fragment;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.adapter.MemberWelfareAdapter;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.MemberInfoBean;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.fragment.BuyMemberFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.MyViewPager;
import com.comod.baselib.view.banner.XBanner;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomAdBannerUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.VipMakerMarkUtil;
import p067e.p130f.p131a.p135d.DateFormatUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import p067e.p248k.p249a.ImmersionBar;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class BuyMemberActivity extends AbsActivity {

    /* renamed from: b */
    public MagicIndicator f380b;

    /* renamed from: c */
    public MyViewPager f381c;

    /* renamed from: d */
    public CommonPagerAdapter f382d;

    /* renamed from: e */
    public List<Fragment> f383e = new ArrayList();

    /* renamed from: f */
    public List<String> f384f = new ArrayList();

    /* renamed from: g */
    public RecyclerView f385g;

    /* renamed from: h */
    public MemberWelfareAdapter f386h;

    /* renamed from: i */
    public RoundedImageView f387i;

    /* renamed from: j */
    public TextView f388j;

    /* renamed from: k */
    public TextView f389k;

    /* renamed from: l */
    public XBanner f390l;

    /* renamed from: m */
    public TextView f391m;

    /* renamed from: n */
    public ImageView f392n;

    /* renamed from: com.blmvl.blvl.activity.BuyMemberActivity$a */
    /* loaded from: classes.dex */
    public class C0596a extends CommonNavigatorAdapter {
        public C0596a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (BuyMemberActivity.this.f384f == null) {
                return 0;
            }
            return BuyMemberActivity.this.f384f.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return null;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) BuyMemberActivity.this.f384f.get(i));
            scaleTransitionPagerTitleView.setTextSize(18.0f);
            scaleTransitionPagerTitleView.setNormalColor(BuyMemberActivity.this.getResources().getColor(R.color.color_666));
            scaleTransitionPagerTitleView.setSelectedColor(BuyMemberActivity.this.getResources().getColor(R.color.color_333));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BuyMemberActivity.C0596a.this.m21245a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m21245a(int i, View view) {
            BuyMemberActivity.this.f381c.setCurrentItem(i);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.BuyMemberActivity$b */
    /* loaded from: classes.dex */
    public class C0597b extends HttpCallback {
        public C0597b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(BuyMemberActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            MemberInfoBean memberInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (memberInfoBean = (MemberInfoBean) JSON.parseObject(str, MemberInfoBean.class)) != null) {
                    if (memberInfoBean.getPrivilege() != null && !memberInfoBean.getPrivilege().isEmpty()) {
                        BuyMemberActivity.this.f386h.refreshAddItems(memberInfoBean.getPrivilege());
                    }
                    BuyMemberActivity.this.m21253a(memberInfoBean);
                    List<AdBannerBean> ads = memberInfoBean.getAds();
                    if (ads != null && !ads.isEmpty()) {
                        CustomAdBannerUtil.m9489a(BuyMemberActivity.this, BuyMemberActivity.this.f390l, R.layout.xbanner_item_normal, ads);
                    }
                    if (memberInfoBean.getUser() != null) {
                        UserBean user = memberInfoBean.getUser();
                        ImgLoader.m9426b(BuyMemberActivity.this, user.getAvatar_url(), BuyMemberActivity.this.f387i);
                        VipMakerMarkUtil.m9496a(BuyMemberActivity.this.f392n, user);
                        BuyMemberActivity.this.f388j.setText(CustomWordUtil.m9462a(user.getNickname()));
                        if (user.getIs_vip() == 1) {
                            BuyMemberActivity.this.f389k.setText(String.format("%s %s", DateFormatUtil.m9131a(user.getExpired_str()), BuyMemberActivity.this.getString(R.string.str_expire)));
                        } else {
                            BuyMemberActivity.this.f389k.setText(CustomWordUtil.m9463a((int) R.string.str_you_not_member));
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m21260G() {
        HttpUtil.m9661m(new C0597b());
    }

    /* renamed from: N */
    public final void m21259N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new C0596a());
            this.f380b.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f380b, this.f381c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m21258Q() {
        try {
            this.f387i = (RoundedImageView) findViewById(R.id.img_avatar);
            this.f388j = (TextView) findViewById(R.id.tv_name);
            this.f389k = (TextView) findViewById(R.id.tv_date);
            this.f385g = (RecyclerView) findViewById(R.id.recyclerView);
            this.f385g.setLayoutManager(new GridLayoutManager(this, 4));
            this.f386h = new MemberWelfareAdapter();
            this.f385g.setAdapter(this.f386h);
            this.f380b = (MagicIndicator) findViewById(R.id.indicator);
            this.f381c = (MyViewPager) findViewById(R.id.viewPager);
            this.f382d = new CommonPagerAdapter(getSupportFragmentManager());
            this.f381c.setAdapter(this.f382d);
            this.f390l = (XBanner) findViewById(R.id.banner);
            this.f390l.setVisibility(8);
            CustomAdBannerUtil.m9487b(this, this.f390l);
            this.f391m = (TextView) findViewById(R.id.tv_recharge_record);
            this.f391m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BuyMemberActivity.this.m21256a(view);
                }
            });
            this.f392n = (ImageView) findViewById(R.id.img_mark);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_buy_member;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21258Q();
        m21260G();
        LogUtil.m9410a("BL_BUY_MEMBER_PAGE");
    }

    /* renamed from: a */
    public static void m21257a(Context context) {
        IntentUtil.m9081a(context, BuyMemberActivity.class);
    }

    /* renamed from: a */
    public /* synthetic */ void m21256a(View view) {
        RechargeRecordActivity.m20960a(this);
    }

    /* renamed from: a */
    public final void m21253a(MemberInfoBean memberInfoBean) {
        BuyMemberFragment buyMemberFragment;
        try {
            if (!this.f383e.isEmpty()) {
                this.f383e.clear();
            }
            if (!this.f384f.isEmpty()) {
                this.f384f.clear();
            }
            List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
            if (paySortList != null && !paySortList.isEmpty()) {
                for (int i = 0; i < paySortList.size(); i++) {
                    this.f384f.add(paySortList.get(i).getValue());
                    if (paySortList.get(i).getKey().equals("online")) {
                        buyMemberFragment = BuyMemberFragment.m20510a(0, (ArrayList) memberInfoBean.getList().getOnline());
                    } else {
                        buyMemberFragment = BuyMemberFragment.m20510a(1, (ArrayList) memberInfoBean.getList().getAgent());
                    }
                    this.f383e.add(buyMemberFragment);
                }
            }
            this.f382d.m20160a(this.f383e);
            m21259N();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
