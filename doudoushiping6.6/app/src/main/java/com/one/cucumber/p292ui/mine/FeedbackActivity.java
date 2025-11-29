package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.usernotification.ViewPagerIndicator_Fix;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.FeedbackActivity */
/* loaded from: classes4.dex */
public class FeedbackActivity extends BackBaseActivity {

    /* renamed from: d */
    ViewPager f33094d;

    /* renamed from: e */
    private ViewPagerIndicator_Fix f33095e;

    /* renamed from: f */
    private List<Fragment> f33096f;

    /* renamed from: g */
    private List<String> f33097g = new ArrayList();

    /* renamed from: h */
    private FeedbackQAFragment f33098h;

    /* renamed from: i */
    private FeedbackFragment f33099i;

    /* renamed from: j */
    private MyFeedbackFragment f33100j;

    /* renamed from: a */
    public static void m38932a(Context context, int i) {
        Intent intent = new Intent(context, FeedbackActivity.class);
        intent.putExtra("page", i);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("page", 0);
        this.f33097g.add(getString(C8607R.string.normal_question));
        this.f33097g.add(getString(C8607R.string.start_feedback));
        this.f33097g.add(getString(C8607R.string.mine_feedback));
        this.f33096f = new ArrayList();
        if (this.f33098h == null) {
            this.f33098h = new FeedbackQAFragment();
            this.f33096f.add(this.f33098h);
        }
        if (this.f33099i == null) {
            this.f33099i = new FeedbackFragment();
            this.f33096f.add(this.f33099i);
        }
        if (this.f33100j == null) {
            this.f33100j = new MyFeedbackFragment();
            this.f33096f.add(this.f33100j);
        }
        this.f33095e.setTabTitle(this.f33097g);
        this.f33095e.setViewPager(this.f33094d);
        this.f33094d.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) { // from class: com.one.cucumber.ui.mine.FeedbackActivity.1
            @Override // android.support.p019v4.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                return (Fragment) FeedbackActivity.this.f33096f.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return FeedbackActivity.this.f33097g.size();
            }
        });
        this.f33094d.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.mine.FeedbackActivity.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                feedbackActivity.hideKeyBoard(feedbackActivity);
                if (i == 0) {
                    C8932e.m41311a("我的", "立即反馈", C9025c.C9102z.C9108f.f30105b);
                } else if (i == 1) {
                    C8932e.m41311a("我的", "立即反馈", "立即反馈");
                } else if (i == 2) {
                    C8932e.m41311a("我的", "立即反馈", C9025c.C9102z.C9108f.f30109f);
                }
            }
        });
        this.f33094d.setOffscreenPageLimit(this.f33097g.size());
        this.f33094d.setCurrentItem(intExtra);
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.feedback;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.f33099i.onActivityResult(i, i2, intent);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_feedback;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33094d = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f33095e = (ViewPagerIndicator_Fix) findViewById(C8607R.C8610id.id_indication);
    }
}
