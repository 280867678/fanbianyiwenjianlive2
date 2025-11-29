package com.one.cucumber.p292ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.PagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.p292ui.main.MainActivity;
import com.one.cucumber.p292ui.seting.LanguageActivity;
import com.one.cucumber.utils.C10633an;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.one.cucumber.ui.LauncherActivity */
/* loaded from: classes4.dex */
public class LauncherActivity extends BaseActivity {

    /* renamed from: a */
    private ViewPager f31004a;

    /* renamed from: b */
    private TextView f31005b;

    /* renamed from: c */
    private RadioGroup f31006c;

    /* renamed from: a */
    public static void m40364a(Context context) {
        C10633an.m36595a().m36584a(LanguageActivity.f34031d, C8890b.f28911i ? 2 : C8890b.f28913k);
        context.startActivity(new Intent(context, LauncherActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(C8607R.style.AppTheme);
        super.onCreate(bundle);
        C7741b.m43995a(this, (View) null);
        C7741b.m43971f(this);
        setNavigationBarTranslucent();
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        LayoutInflater from = LayoutInflater.from(this);
        View inflate = from.inflate(C8607R.C8611layout.blank, (ViewGroup) null);
        View inflate2 = from.inflate(C8607R.C8611layout.blank, (ViewGroup) null);
        View inflate3 = from.inflate(C8607R.C8611layout.blank, (ViewGroup) null);
        inflate.setBackgroundResource(C8607R.C8609drawable.luancher_1);
        inflate2.setBackgroundResource(C8607R.C8609drawable.luancher_2);
        inflate3.setBackgroundResource(C8607R.C8609drawable.luancher_3);
        final List asList = Arrays.asList(inflate, inflate2, inflate3);
        this.f31004a.setAdapter(new PagerAdapter() { // from class: com.one.cucumber.ui.LauncherActivity.1
            @Override // android.support.p019v4.view.PagerAdapter
            public boolean isViewFromObject(@AbstractC0208af View view, @AbstractC0208af Object obj) {
                return view == obj;
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return asList.size();
            }

            @Override // android.support.p019v4.view.PagerAdapter
            @AbstractC0208af
            public Object instantiateItem(@AbstractC0208af ViewGroup viewGroup, int i) {
                viewGroup.addView((View) asList.get(i));
                return asList.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public void destroyItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
                viewGroup.removeView((View) asList.get(i));
            }
        });
        final int[] iArr = {C8607R.C8610id.rb_point1, C8607R.C8610id.rb_point2, C8607R.C8610id.rb_point3};
        this.f31004a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.LauncherActivity.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                LauncherActivity.this.f31006c.check(iArr[i]);
                int i2 = 0;
                LauncherActivity.this.f31005b.setVisibility(i == asList.size() + (-1) ? 0 : 4);
                RadioGroup radioGroup = LauncherActivity.this.f31006c;
                if (i == asList.size() - 1) {
                    i2 = 4;
                }
                radioGroup.setVisibility(i2);
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_launcher;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_goto_home);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31004a = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f31005b = (TextView) findViewById(C8607R.C8610id.tv_goto_home);
        this.f31006c = (RadioGroup) findViewById(C8607R.C8610id.rg_point);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.tv_goto_home) {
            MainActivity.m39427a(this.mContext);
            finish();
        }
    }
}
