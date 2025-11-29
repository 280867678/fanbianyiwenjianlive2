package com.blmvl.blvl.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BecomeVideoMakerActivity;
import com.blmvl.blvl.activity.VideoMakerApplySubmitResultActivity;
import com.blmvl.blvl.activity.VideoMakerHomePageActivity;
import com.blmvl.blvl.activity.WithdrawActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoIncomeInfoBean;
import com.blmvl.blvl.fragment.VideoIncomeFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoIncomeFragment extends AbsLazyFragment implements View.OnClickListener {

    /* renamed from: e */
    public MagicIndicator f1427e;

    /* renamed from: f */
    public MyViewPager f1428f;

    /* renamed from: g */
    public List<String> f1429g = null;

    /* renamed from: h */
    public LinearLayout f1430h;

    /* renamed from: i */
    public CustomTextView f1431i;

    /* renamed from: j */
    public CustomTextView f1432j;

    /* renamed from: k */
    public CustomTextView f1433k;

    /* renamed from: l */
    public VideoIncomeInfoBean f1434l;

    /* renamed from: m */
    public TextView f1435m;

    /* renamed from: n */
    public TextView f1436n;

    /* renamed from: o */
    public LinearLayout f1437o;

    /* renamed from: p */
    public TextView f1438p;

    /* renamed from: com.blmvl.blvl.fragment.VideoIncomeFragment$a */
    /* loaded from: classes.dex */
    public class C0793a extends HttpCallback {
        public C0793a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(VideoIncomeFragment.this.getContext(), str);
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
                if (!TextUtils.isEmpty(str)) {
                    VideoIncomeFragment.this.f1434l = (VideoIncomeInfoBean) JSON.parseObject(str, VideoIncomeInfoBean.class);
                    if (VideoIncomeFragment.this.f1434l != null) {
                        VideoIncomeFragment.this.f1431i.setText(String.valueOf(VideoIncomeFragment.this.f1434l.getScore()));
                        VideoIncomeFragment.this.f1432j.setText(String.valueOf(VideoIncomeFragment.this.f1434l.getScore_total()));
                        VideoIncomeFragment.this.f1433k.setText(String.valueOf(VideoIncomeFragment.this.f1434l.getToday_score()));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.VideoIncomeFragment$b */
    /* loaded from: classes.dex */
    public class C0794b extends CommonNavigatorAdapter {
        public C0794b() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (VideoIncomeFragment.this.f1429g == null) {
                return 0;
            }
            return VideoIncomeFragment.this.f1429g.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            clipPagerTitleView.setText((String) VideoIncomeFragment.this.f1429g.get(i));
            clipPagerTitleView.setTextSize(UIUtil.m8988a((Context) Objects.requireNonNull(VideoIncomeFragment.this.getContext()), 13.0d));
            clipPagerTitleView.setTextColor(VideoIncomeFragment.this.getResources().getColor(R.color.color_80));
            clipPagerTitleView.setClipColor(VideoIncomeFragment.this.getResources().getColor(R.color.white));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoIncomeFragment.C0794b.this.m20213a(i, view);
                }
            });
            return clipPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m20213a(int i, View view) {
            VideoIncomeFragment.this.f1428f.setCurrentItem(i);
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setLineHeight(context.getResources().getDimension(R.dimen.dimen_30dp));
            linePagerIndicator.setRoundRadius(UIUtil.m8988a(context, 5.0d));
            linePagerIndicator.setColors(Integer.valueOf(VideoIncomeFragment.this.getResources().getColor(R.color.color_d7ab64)));
            return linePagerIndicator;
        }
    }

    public static VideoIncomeFragment newInstance() {
        return new VideoIncomeFragment();
    }

    /* renamed from: A */
    public final void m20226A() {
        HttpUtil.m9641v(new C0793a());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20222b(view);
        m20215w();
        m20216v();
        m20214x();
        m20226A();
        LogUtil.m9410a("BL_VIDEO_INCOME_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.f1434l != null) {
                WithdrawActivity.m20623a(getContext(), 1, JSON.toJSONString(this.f1434l));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_income;
    }

    /* renamed from: v */
    public final void m20216v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LatestWorkIncomeFragment.newInstance());
        arrayList.add(HottestWorkIncomeFragment.newInstance());
        this.f1428f.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    /* renamed from: w */
    public final void m20215w() {
        this.f1429g = new ArrayList();
        this.f1429g.add(CustomWordUtil.m9463a((int) R.string.str_latest_work_income));
        this.f1429g.add(CustomWordUtil.m9463a((int) R.string.str_hottest_work_income));
    }

    /* renamed from: x */
    public final void m20214x() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0794b());
            this.f1427e.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1427e, this.f1428f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m20222b(View view) {
        this.f1427e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f1427e.setBackgroundResource(R.drawable.bg_income_indicator);
        this.f1428f = (MyViewPager) view.findViewById(R.id.viewPager);
        this.f1430h = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.f1430h.setOnClickListener(this);
        this.f1431i = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.f1432j = (CustomTextView) view.findViewById(R.id.tv_total_income);
        this.f1433k = (CustomTextView) view.findViewById(R.id.tv_today_income);
        this.f1435m = (TextView) view.findViewById(R.id.tv_mul);
        this.f1436n = (TextView) view.findViewById(R.id.tv_level);
        this.f1437o = (LinearLayout) view.findViewById(R.id.layout_become_video_maker);
        UserBean user = AppUser.getInstance().getUser();
        if (user != null) {
            this.f1437o.setVisibility(0);
            final int auth_status = user.getAuth_status();
            if (auth_status == 4) {
                this.f1435m.setText(String.format("您好，%s", user.getNickname()));
                this.f1436n.setText(String.format("UP主等級LV%s", Integer.valueOf(user.getAuth_level())));
            } else {
                this.f1435m.setText("成為菠蘿UP主，流量更多分成更高");
                this.f1436n.setText("");
            }
            this.f1437o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoIncomeFragment.this.m20225a(auth_status, view2);
                }
            });
        } else {
            this.f1437o.setVisibility(8);
        }
        this.f1438p = (TextView) view.findViewById(R.id.tv_income_balance_hint);
        this.f1438p.setText("收入餘額(菠蘿幣)");
    }

    /* renamed from: a */
    public /* synthetic */ void m20225a(int i, View view) {
        if (i == 4) {
            IntentUtil.m9081a(getContext(), VideoMakerHomePageActivity.class);
        } else if (i == 0 || i == 2) {
            IntentUtil.m9081a(getContext(), BecomeVideoMakerActivity.class);
        } else if (i == 1 || i == 3) {
            IntentUtil.m9081a(getContext(), VideoMakerApplySubmitResultActivity.class);
        }
    }
}
