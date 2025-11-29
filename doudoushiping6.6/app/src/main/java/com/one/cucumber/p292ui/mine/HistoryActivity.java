package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.SlidingTabLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.p290i.C9025c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.HistoryActivity */
/* loaded from: classes4.dex */
public class HistoryActivity extends BaseActivity {

    /* renamed from: a */
    public TextView f33169a;

    /* renamed from: b */
    ViewPager f33170b;

    /* renamed from: c */
    LinearLayout f33171c;

    /* renamed from: d */
    TextView f33172d;

    /* renamed from: e */
    public boolean f33173e = false;

    /* renamed from: f */
    public boolean f33174f = false;

    /* renamed from: g */
    private TextView f33175g;

    /* renamed from: h */
    private TextView f33176h;

    /* renamed from: i */
    private SlidingTabLayout f33177i;

    /* renamed from: j */
    private List<HistoryFragment> f33178j;

    /* renamed from: k */
    private String[] f33179k;

    /* renamed from: l */
    private HistoryFragment f33180l;

    /* renamed from: m */
    private HistoryFragment f33181m;

    /* renamed from: n */
    private HistoryFragment f33182n;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_history;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_feature, C8607R.C8610id.tv_check_all, C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33170b = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f33171c = (LinearLayout) findViewById(C8607R.C8610id.ll_edit);
        this.f33172d = (TextView) findViewById(C8607R.C8610id.tv_check_all);
        this.f33175g = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f33176h = (TextView) findViewById(C8607R.C8610id.tv_feature);
        this.f33177i = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        this.f33169a = (TextView) findViewById(C8607R.C8610id.tv_delete);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_feature) {
            if (!m38891d().m38879d()) {
                this.f33173e = !this.f33173e;
                if (this.f33173e) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, C9025c.C9102z.C9109g.f30113b);
                } else {
                    C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, C9025c.C9102z.C9109g.f30117f);
                }
                m38893c();
            }
        } else if (id == C8607R.C8610id.tv_check_all) {
            this.f33174f = !this.f33174f;
            m38891d().m38884a(this.f33174f);
            if (this.f33174f) {
                this.f33172d.setText(C8607R.string.txt_cancel_check_all);
                C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, C9025c.C9102z.C9109g.f30115d);
                return;
            }
            this.f33172d.setText(C8607R.string.txt_check_all);
        } else if (id == C8607R.C8610id.tv_delete) {
            C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, C9025c.C9102z.C9109g.f30116e);
            m38891d().m38881c();
        }
    }

    /* renamed from: a */
    public static void m38899a(Context context) {
        context.startActivity(new Intent(context, HistoryActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f33179k = new String[]{getResources().getString(C8607R.string.txt_today), getResources().getString(C8607R.string.txt_seven_day), getResources().getString(C8607R.string.txt_early)};
        this.f33175g.setText(C8607R.string.function_play_history);
        this.f33175g.setVisibility(0);
        this.f33176h.setText(C8607R.string.txt_edit);
        this.f33175g.setVisibility(0);
        this.f33178j = new ArrayList();
        if (this.f33180l == null) {
            this.f33180l = HistoryFragment.m38885a("1");
            this.f33178j.add(this.f33180l);
        }
        if (this.f33181m == null) {
            this.f33181m = HistoryFragment.m38885a("2");
            this.f33178j.add(this.f33181m);
        }
        if (this.f33182n == null) {
            this.f33182n = HistoryFragment.m38885a("3");
            this.f33178j.add(this.f33182n);
        }
        this.f33170b.setAdapter(new C9890a(getSupportFragmentManager()));
        this.f33177i.setViewPager(this.f33170b);
        this.f33170b.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.mine.HistoryActivity.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                HistoryActivity.this.m38896b();
                C8932e.m41311a("我的", C9025c.C9102z.C9109g.f30112a, "历史" + HistoryActivity.this.f33179k[i]);
            }
        });
        this.f33170b.setOffscreenPageLimit(this.f33178j.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38896b() {
        this.f33173e = false;
        m38893c();
    }

    /* renamed from: c */
    private void m38893c() {
        if (this.f33173e) {
            this.f33176h.setText(C8607R.string.txt_complete);
            this.f33171c.setVisibility(0);
        } else {
            this.f33176h.setText(C8607R.string.txt_edit);
            this.f33171c.setVisibility(8);
        }
        m38891d().f33189b = this.f33173e;
        m38891d().m38883b();
        this.f33174f = false;
        this.f33172d.setText(C8607R.string.txt_check_all);
        m38891d().m38884a(false);
        m38897a(m38891d().m38879d());
    }

    /* renamed from: a */
    public void m38897a(boolean z) {
        this.f33176h.setVisibility(!z ? 0 : 4);
    }

    /* renamed from: a */
    public void m38900a() {
        this.f33173e = false;
        m38891d().f33189b = false;
        this.f33172d.setText(C8607R.string.txt_check_all);
        this.f33176h.setText(C8607R.string.txt_edit);
        this.f33171c.setVisibility(8);
    }

    /* renamed from: d */
    private HistoryFragment m38891d() {
        return this.f33178j.get(this.f33170b.getCurrentItem());
    }

    /* renamed from: b */
    public void m38894b(boolean z) {
        this.f33174f = z;
        if (z) {
            this.f33172d.setText(C8607R.string.txt_cancel_check_all);
        } else {
            this.f33172d.setText(C8607R.string.txt_check_all);
        }
    }

    /* renamed from: com.one.cucumber.ui.mine.HistoryActivity$a */
    /* loaded from: classes4.dex */
    private class C9890a extends FragmentPagerAdapter {
        public C9890a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return HistoryActivity.this.f33178j.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return HistoryActivity.this.f33179k[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) HistoryActivity.this.f33178j.get(i);
        }
    }
}
