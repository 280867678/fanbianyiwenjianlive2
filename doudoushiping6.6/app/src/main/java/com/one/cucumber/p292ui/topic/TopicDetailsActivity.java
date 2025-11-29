package com.one.cucumber.p292ui.topic;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.constraint.ConstraintLayout;
import android.support.design.widget.AppBarLayout;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.danikula.videocache.p155g.C4450b;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.TopicListActivity;
import com.one.cucumber.p292ui.video.CustomScrollViewPager;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.CustomWebView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.topic.TopicDetailsActivity */
/* loaded from: classes4.dex */
public class TopicDetailsActivity extends BaseActivity {

    /* renamed from: b */
    public static final long f34213b = 1000;

    /* renamed from: c */
    public static final String f34214c = "topic_id";

    /* renamed from: d */
    public static final String f34215d = "topic_type";

    /* renamed from: k */
    private static long f34216k;

    /* renamed from: a */
    CustomScrollViewPager f34217a;

    /* renamed from: e */
    private SlidingTabLayout f34218e;

    /* renamed from: f */
    private List<Fragment> f34219f;

    /* renamed from: g */
    private TopicDetailsFragment f34220g;

    /* renamed from: h */
    private TopicDetailsFragment f34221h;

    /* renamed from: i */
    private List<String> f34222i = new ArrayList();

    /* renamed from: j */
    private String[] f34223j = {"", ""};

    /* renamed from: l */
    private int f34224l;

    /* renamed from: m */
    private CustomWebView f34225m;

    /* renamed from: n */
    private TextView f34226n;

    /* renamed from: o */
    private TextView f34227o;

    /* renamed from: p */
    private ConstraintLayout f34228p;

    /* renamed from: q */
    private Gloading.Holder f34229q;

    /* renamed from: r */
    private TextView f34230r;

    /* renamed from: s */
    private AppBarLayout f34231s;

    /* renamed from: t */
    private ImageButton f34232t;

    /* renamed from: u */
    private TopicBean f34233u;

    /* renamed from: a */
    public static void m37940a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f34216k > 1000) {
            f34216k = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("topic_id", i);
            Intent intent = new Intent();
            intent.setClass(context, TopicDetailsActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_topic_detail;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_all_topic, C8607R.C8610id.btn_post);
        this.f34231s.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: com.one.cucumber.ui.topic.-$$Lambda$TopicDetailsActivity$9wpHZ_s8VAzbAUdLX5M-663CvW4
            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                TopicDetailsActivity.this.m37939a(appBarLayout, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m37939a(AppBarLayout appBarLayout, int i) {
        boolean z = i >= 0;
        TopicDetailsFragment topicDetailsFragment = this.f34220g;
        if (topicDetailsFragment != null) {
            topicDetailsFragment.m37921a(z);
        }
        TopicDetailsFragment topicDetailsFragment2 = this.f34221h;
        if (topicDetailsFragment2 != null) {
            topicDetailsFragment2.m37921a(z);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34231s = (AppBarLayout) findViewById(C8607R.C8610id.app_bar_layout);
        this.f34217a = (CustomScrollViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f34218e = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f34225m = (CustomWebView) findViewById(C8607R.C8610id.custom_web_view);
        this.f34226n = (TextView) findViewById(C8607R.C8610id.tv_participants_number);
        this.f34228p = (ConstraintLayout) findViewById(C8607R.C8610id.ll_content);
        this.f34227o = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f34230r = (TextView) findViewById(C8607R.C8610id.tv_all_topic);
        this.f34232t = (ImageButton) findViewById(C8607R.C8610id.btn_post);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        } else if (view.getId() == C8607R.C8610id.tv_all_topic) {
            TopicListActivity.m38812b(this.mContext);
        } else if (view.getId() == C8607R.C8610id.btn_post) {
            C10680c.m36342a(this, (Fragment) null, this.f34233u);
        }
    }

    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f34224l = getIntent().getExtras().getInt("topic_id");
        String[] strArr = this.f34223j;
        strArr[0] = "最新参与";
        strArr[1] = "最热参与";
        this.f34219f = new ArrayList();
        if (this.f34220g == null) {
            this.f34220g = TopicDetailsFragment.m37926a(this.f34224l, 1);
            this.f34219f.add(this.f34220g);
        }
        if (this.f34221h == null) {
            this.f34221h = TopicDetailsFragment.m37926a(this.f34224l, 2);
            this.f34219f.add(this.f34221h);
        }
        this.f34217a.setAdapter(new C10165a(getSupportFragmentManager()));
        this.f34218e.setViewPager(this.f34217a);
        this.f34217a.setOffscreenPageLimit(this.f34222i.size());
        this.f34229q = Gloading.getDefault().wrap(this.f34228p).withRetry(new Runnable() { // from class: com.one.cucumber.ui.topic.-$$Lambda$TopicDetailsActivity$gqpQEGGPsnItHghnJsPsbh-aAQg
            @Override // java.lang.Runnable
            public final void run() {
                TopicDetailsActivity.this.m37936b();
            }
        });
        this.f34229q.showLoading();
        m37941a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m37936b() {
        this.f34229q.showLoading();
        m37941a();
    }

    /* renamed from: a */
    private void m37941a() {
        C8940b.m41306a(C8915i.f29305dO, TopicBean.class).m41250a("id", Integer.valueOf(this.f34224l)).m41253a(new RequestCallback<TopicBean>() { // from class: com.one.cucumber.ui.topic.TopicDetailsActivity.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<TopicBean> baseModel2, boolean z) {
                TopicDetailsActivity.this.hideWaitingDialog();
                TopicDetailsActivity.this.f34229q.showLoadSuccess();
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    TopicBean topicBean = baseModel2.dataList.get(0);
                    TextView textView = TopicDetailsActivity.this.f34226n;
                    textView.setText(topicBean.getCount() + "人参与话题");
                    TopicDetailsActivity.this.f34225m.m35621a(topicBean.getContent());
                    TopicDetailsActivity.this.f34227o.setText(topicBean.getTopicName());
                    TopicDetailsActivity.this.f34233u = topicBean;
                    TopicDetailsActivity.this.f34232t.setVisibility(0);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (!C4450b.m55742c(TopicDetailsActivity.this.mContext)) {
                    TopicDetailsActivity.this.f34229q.showNetError();
                } else {
                    TopicDetailsActivity.this.f34229q.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(this, intent, i, i2);
    }

    /* renamed from: com.one.cucumber.ui.topic.TopicDetailsActivity$a */
    /* loaded from: classes4.dex */
    private class C10165a extends FragmentPagerAdapter {
        public C10165a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return TopicDetailsActivity.this.f34219f.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return TopicDetailsActivity.this.f34223j[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) TopicDetailsActivity.this.f34219f.get(i);
        }
    }
}
