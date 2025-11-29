package com.toad.jccustomer.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.ConmonCallback;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.one.cucumber.constants.C8903d;
import com.one.cucumber.p290i.C9025c;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import org.json.JSONObject;
import p477jc.badgeview.QBadgeView;
import p477jc.magicindicator.MagicIndicator;
import p477jc.magicindicator.ViewPagerHelper;
import p477jc.magicindicator.buildins.UIUtil;
import p477jc.magicindicator.buildins.commonnavigator.CommonNavigator;
import p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p477jc.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import p477jc.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;
import p477jc.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView;
import p477jc.magicindicator.buildins.commonnavigator.titles.badge.BadgeRule;

/* loaded from: classes5.dex */
public class WorkOrderActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    public ViewPager f48890a;

    /* renamed from: b */
    public Toolbar f48891b;

    /* renamed from: c */
    public AdvisoryFragment f48892c;

    /* renamed from: d */
    public FeedbackListFragment f48893d;

    /* renamed from: e */
    public BadgePagerTitleView f48894e;

    /* renamed from: f */
    public BadgePagerTitleView f48895f;

    /* renamed from: g */
    public Tinode.EventListener f48896g = new C143112();

    /* renamed from: com.toad.jccustomer.view.WorkOrderActivity$2 */
    /* loaded from: classes5.dex */
    public class C143112 extends Tinode.EventListener {
        public C143112() {
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDataMessage(MsgServerData msgServerData) {
            WorkOrderActivity workOrderActivity;
            Runnable runnable;
            super.onDataMessage(msgServerData);
            String str = msgServerData.workOrderId;
            if (str == null || !str.startsWith("GD")) {
                String str2 = msgServerData.workOrderId;
                if (str2 != null && str2.startsWith("FK")) {
                    int i = new StoredMessage(msgServerData).msgType;
                    if (i == 27 || i == 25) {
                        workOrderActivity = WorkOrderActivity.this;
                        runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.3
                            @Override // java.lang.Runnable
                            public void run() {
                                WorkOrderActivity.this.m25285b();
                                FeedbackListFragment feedbackListFragment = WorkOrderActivity.this.f48893d;
                                if (feedbackListFragment != null) {
                                    feedbackListFragment.m25317c(2);
                                }
                            }
                        };
                    } else {
                        workOrderActivity = WorkOrderActivity.this;
                        runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.4
                            @Override // java.lang.Runnable
                            public void run() {
                                WorkOrderActivity.this.m25285b();
                                FeedbackListFragment feedbackListFragment = WorkOrderActivity.this.f48893d;
                                if (feedbackListFragment != null) {
                                    feedbackListFragment.m25317c(1);
                                }
                            }
                        };
                    }
                } else {
                    return;
                }
            } else if (new StoredMessage(msgServerData).msgType == 25) {
                workOrderActivity = WorkOrderActivity.this;
                runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WorkOrderActivity.this.m25287a();
                        AdvisoryFragment advisoryFragment = WorkOrderActivity.this.f48892c;
                        if (advisoryFragment != null) {
                            advisoryFragment.m25335c(1);
                            WorkOrderActivity.this.f48892c.onRefresh();
                        }
                    }
                };
            } else {
                workOrderActivity = WorkOrderActivity.this;
                runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        WorkOrderActivity.this.m25287a();
                        AdvisoryFragment advisoryFragment = WorkOrderActivity.this.f48892c;
                        if (advisoryFragment != null) {
                            advisoryFragment.m25335c(1);
                        }
                    }
                };
            }
            workOrderActivity.runOnUiThread(runnable);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMetaMessage(MsgServerMeta msgServerMeta) {
            super.onMetaMessage(msgServerMeta);
            WorkOrderActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.5
                @Override // java.lang.Runnable
                public void run() {
                    WorkOrderActivity.this.m25287a();
                    WorkOrderActivity.this.m25285b();
                    AdvisoryFragment advisoryFragment = WorkOrderActivity.this.f48892c;
                    if (advisoryFragment != null) {
                        advisoryFragment.m25335c(1);
                    }
                    FeedbackListFragment feedbackListFragment = WorkOrderActivity.this.f48893d;
                    if (feedbackListFragment != null) {
                        feedbackListFragment.m25317c(1);
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(MsgServerPres msgServerPres) {
            WorkOrderActivity workOrderActivity;
            Runnable runnable;
            super.onPresMessage(msgServerPres);
            String str = msgServerPres.workOrderId;
            String str2 = "";
            if (str == null || !str.startsWith("GD")) {
                String str3 = msgServerPres.workOrderId;
                if (str3 != null && str3.startsWith("FK")) {
                    WorkOrderActivity workOrderActivity2 = WorkOrderActivity.this;
                    Drafty drafty = msgServerPres.content;
                    if (drafty != null) {
                        str2 = drafty.txt;
                    }
                    int a = workOrderActivity2.m25286a(str2);
                    if (a == 24 || a == 29 || a == 27 || a == 25) {
                        workOrderActivity = WorkOrderActivity.this;
                        runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.8
                            @Override // java.lang.Runnable
                            public void run() {
                                WorkOrderActivity.this.m25285b();
                                FeedbackListFragment feedbackListFragment = WorkOrderActivity.this.f48893d;
                                if (feedbackListFragment != null) {
                                    feedbackListFragment.m25317c(2);
                                }
                            }
                        };
                    } else {
                        workOrderActivity = WorkOrderActivity.this;
                        runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.9
                            @Override // java.lang.Runnable
                            public void run() {
                                WorkOrderActivity.this.m25285b();
                                FeedbackListFragment feedbackListFragment = WorkOrderActivity.this.f48893d;
                                if (feedbackListFragment != null) {
                                    feedbackListFragment.m25317c(1);
                                }
                            }
                        };
                    }
                } else {
                    return;
                }
            } else {
                WorkOrderActivity workOrderActivity3 = WorkOrderActivity.this;
                Drafty drafty2 = msgServerPres.content;
                if (drafty2 != null) {
                    str2 = drafty2.txt;
                }
                int a2 = workOrderActivity3.m25286a(str2);
                if (a2 == 24 || a2 == 29 || a2 == 31 || a2 == 26 || a2 == 25) {
                    JCCustomerInterface.getInstance().getServiceUnread(new ConmonCallback() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.6
                        @Override // co.tinode.tinodesdk.basic.ConmonCallback
                        public void onConmonCallback(int i, String str4) {
                            if (i == 1) {
                                WorkOrderActivity.this.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.6.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        WorkOrderActivity.this.m25287a();
                                        AdvisoryFragment advisoryFragment = WorkOrderActivity.this.f48892c;
                                        if (advisoryFragment != null) {
                                            advisoryFragment.m25335c(1);
                                            WorkOrderActivity.this.f48892c.m25335c(2);
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                } else {
                    workOrderActivity = WorkOrderActivity.this;
                    runnable = new Runnable() { // from class: com.toad.jccustomer.view.WorkOrderActivity.2.7
                        @Override // java.lang.Runnable
                        public void run() {
                            WorkOrderActivity.this.m25287a();
                            AdvisoryFragment advisoryFragment = WorkOrderActivity.this.f48892c;
                            if (advisoryFragment != null) {
                                advisoryFragment.m25335c(1);
                            }
                        }
                    };
                }
            }
            workOrderActivity.runOnUiThread(runnable);
        }
    }

    /* loaded from: classes5.dex */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {
        public final Context mContext;

        public SectionsPagerAdapter(Context context, FragmentManager fragmentManager) {
            super(fragmentManager);
            this.mContext = context;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return i == 0 ? WorkOrderActivity.this.f48892c : WorkOrderActivity.this.f48893d;
        }
    }

    /* renamed from: a */
    public int m25286a(String str) {
        JSONObject parJson = JCCoreHttpInterface.parJson(str);
        if (parJson == null) {
            return 0;
        }
        try {
            if (parJson.isNull("msgType")) {
                return 0;
            }
            return parJson.getInt("msgType");
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public void m25287a() {
        TextView textView;
        int unreadAdvisory = JCCustomerInterface.getInstance().getUnreadAdvisory();
        int i = 0;
        if (unreadAdvisory > 99) {
            textView = this.f48894e.getBadgeView() instanceof TextView ? (TextView) this.f48894e.getBadgeView() : null;
            if (textView == null) {
                textView = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48894e.setBadgeView(textView);
            }
            textView.setText("99+");
        } else if (unreadAdvisory > 0) {
            TextView textView2 = this.f48894e.getBadgeView() instanceof TextView ? (TextView) this.f48894e.getBadgeView() : null;
            if (textView2 == null) {
                textView2 = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48894e.setBadgeView(textView2);
            }
            textView2.setText("" + unreadAdvisory);
            textView2.setVisibility(0);
            return;
        } else {
            textView = this.f48894e.getBadgeView() instanceof TextView ? (TextView) this.f48894e.getBadgeView() : null;
            if (textView == null) {
                textView = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48894e.setBadgeView(textView);
            }
            textView.setText("0");
            i = 8;
        }
        textView.setVisibility(i);
    }

    /* renamed from: b */
    public void m25285b() {
        int unreadFeedback = JCCustomerInterface.getInstance().getUnreadFeedback();
        if (unreadFeedback > 99) {
            TextView textView = this.f48895f.getBadgeView() instanceof TextView ? (TextView) this.f48895f.getBadgeView() : null;
            if (textView == null) {
                textView = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48895f.setBadgeView(textView);
            }
            textView.setText("99+");
            textView.setVisibility(0);
        } else if (unreadFeedback > 0) {
            TextView textView2 = this.f48895f.getBadgeView() instanceof TextView ? (TextView) this.f48895f.getBadgeView() : null;
            if (textView2 == null) {
                textView2 = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48895f.setBadgeView(textView2);
            }
            textView2.setText("" + unreadFeedback);
            textView2.setVisibility(0);
        } else {
            TextView textView3 = this.f48895f.getBadgeView() instanceof TextView ? (TextView) this.f48895f.getBadgeView() : null;
            if (textView3 == null) {
                textView3 = (TextView) LayoutInflater.from(this).inflate(C14030R.C14034layout.jccustomer_simple_count_badge_layout, (ViewGroup) null);
                this.f48895f.setBadgeView(textView3);
            }
            textView3.setText("" + unreadFeedback);
            textView3.setVisibility(8);
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_activity_workorder);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48891b = toolbar;
        setSupportActionBar(toolbar);
        int i = 1;
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48891b.setTitle("工单记录");
        JCUtil.getScreenWidth(this);
        int intExtra = getIntent().getIntExtra(C8903d.f28972f, 0);
        AdvisoryFragment advisoryFragment = new AdvisoryFragment();
        advisoryFragment.setArguments(new Bundle());
        this.f48892c = advisoryFragment;
        FeedbackListFragment feedbackListFragment = new FeedbackListFragment();
        feedbackListFragment.setArguments(new Bundle());
        this.f48893d = feedbackListFragment;
        new QBadgeView(this);
        new QBadgeView(this);
        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = (ViewPager) findViewById(C14030R.C14033id.view_pager);
        this.f48890a = viewPager;
        viewPager.setAdapter(sectionsPagerAdapter);
        MagicIndicator magicIndicator = (MagicIndicator) findViewById(C14030R.C14033id.tabs);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() { // from class: com.toad.jccustomer.view.WorkOrderActivity.1
            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                return 2;
            }

            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setMode(2);
                linePagerIndicator.setLineWidth(UIUtil.dip2px(context, 140.0d));
                linePagerIndicator.setYOffset(UIUtil.dip2px(context, 4.5d));
                linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#FFAC48")));
                return linePagerIndicator;
            }

            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, final int i2) {
                if (i2 == 0) {
                    WorkOrderActivity.this.f48894e = new BadgePagerTitleView(context);
                    ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
                    colorTransitionPagerTitleView.setText("我的咨询");
                    colorTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
                    colorTransitionPagerTitleView.setSelectedColor(Color.parseColor("#FFAC48"));
                    colorTransitionPagerTitleView.setWidth(JCUtil.getScreenWidth(WorkOrderActivity.this) / 2);
                    colorTransitionPagerTitleView.setTextSize(16.0f);
                    if (Build.VERSION.SDK_INT >= 21) {
                        colorTransitionPagerTitleView.setBackgroundResource(C14030R.C14032drawable.jccore_button_tab);
                    }
                    colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.WorkOrderActivity.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            WorkOrderActivity.this.f48890a.setCurrentItem(i2);
                        }
                    });
                    WorkOrderActivity.this.f48894e.setInnerPagerTitleView(colorTransitionPagerTitleView);
                    WorkOrderActivity.this.m25287a();
                    WorkOrderActivity.this.f48894e.setXBadgeRule(new BadgeRule(BadgeAnchor.CONTENT_RIGHT, UIUtil.dip2px(context, 6.0d)));
                    WorkOrderActivity.this.f48894e.setYBadgeRule(new BadgeRule(BadgeAnchor.TOP, UIUtil.dip2px(context, 12.0d)));
                    WorkOrderActivity.this.f48894e.setAutoCancelBadge(false);
                    return WorkOrderActivity.this.f48894e;
                }
                WorkOrderActivity.this.f48895f = new BadgePagerTitleView(context);
                ColorTransitionPagerTitleView colorTransitionPagerTitleView2 = new ColorTransitionPagerTitleView(context);
                colorTransitionPagerTitleView2.setText(C9025c.C9102z.C9108f.f30109f);
                colorTransitionPagerTitleView2.setNormalColor(Color.parseColor("#999999"));
                colorTransitionPagerTitleView2.setSelectedColor(Color.parseColor("#FFAC48"));
                colorTransitionPagerTitleView2.setWidth(JCUtil.getScreenWidth(WorkOrderActivity.this) / 2);
                colorTransitionPagerTitleView2.setTextSize(16.0f);
                if (Build.VERSION.SDK_INT >= 21) {
                    colorTransitionPagerTitleView2.setBackgroundResource(C14030R.C14032drawable.jccore_button_tab);
                }
                colorTransitionPagerTitleView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.WorkOrderActivity.1.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        WorkOrderActivity.this.f48890a.setCurrentItem(i2);
                    }
                });
                WorkOrderActivity.this.f48895f.setInnerPagerTitleView(colorTransitionPagerTitleView2);
                WorkOrderActivity.this.m25285b();
                WorkOrderActivity.this.f48895f.setXBadgeRule(new BadgeRule(BadgeAnchor.CONTENT_RIGHT, UIUtil.dip2px(context, 6.0d)));
                WorkOrderActivity.this.f48895f.setYBadgeRule(new BadgeRule(BadgeAnchor.TOP, UIUtil.dip2px(context, 12.0d)));
                WorkOrderActivity.this.f48895f.setXBadgeRule(new BadgeRule(BadgeAnchor.CONTENT_RIGHT, UIUtil.dip2px(context, 6.0d)));
                WorkOrderActivity.this.f48895f.setYBadgeRule(new BadgeRule(BadgeAnchor.TOP, UIUtil.dip2px(context, 12.0d)));
                WorkOrderActivity.this.f48895f.setAutoCancelBadge(false);
                return WorkOrderActivity.this.f48895f;
            }
        });
        magicIndicator.setNavigator(commonNavigator);
        commonNavigator.getTitleContainer();
        ViewPagerHelper.bind(magicIndicator, this.f48890a);
        ViewPager viewPager2 = this.f48890a;
        if (intExtra != 1) {
            i = 0;
        }
        viewPager2.setCurrentItem(i);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Cache.getTinode().setListener(null);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m25287a();
        m25285b();
        Cache.getTinode().setListener(this.f48896g);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
