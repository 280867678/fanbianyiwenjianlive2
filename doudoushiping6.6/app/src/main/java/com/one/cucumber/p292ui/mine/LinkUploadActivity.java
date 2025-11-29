package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.design.widget.TabLayout;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.View;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.p276a.AbstractC8622a;
import com.one.cucumber.utils.C10633an;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.mine.LinkUploadActivity */
/* loaded from: classes4.dex */
public class LinkUploadActivity extends BackBaseActivity {

    /* renamed from: d */
    public static AbstractC8622a<MyVideoBean> f33201d;

    /* renamed from: e */
    private TabLayout f33202e;

    /* renamed from: f */
    private ViewPager f33203f;

    /* renamed from: a */
    public static void m38873a(Context context, AbstractC8622a<MyVideoBean> aVar) {
        f33201d = aVar;
        context.startActivity(new Intent(context, LinkUploadActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.link_upload;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_link_upload;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33202e = (TabLayout) findViewById(C8607R.C8610id.tab_layout);
        this.f33203f = (ViewPager) findViewById(C8607R.C8610id.view_pager);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f28754c.setText("取消关联");
        m41543a(true);
        final String[] strArr = {"长视频", "短视频"};
        String myInviteCode = C10633an.m36595a().m36558l().getMyInviteCode();
        UserUploadFragment b = UserUploadFragment.m38597b(1, myInviteCode, false, 1);
        UserUploadFragment b2 = UserUploadFragment.m38597b(3, myInviteCode, true, 1);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(b);
        arrayList.add(b2);
        this.f33202e.setupWithViewPager(this.f33203f);
        this.f33203f.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) { // from class: com.one.cucumber.ui.mine.LinkUploadActivity.1
            @Override // android.support.p019v4.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                return (Fragment) arrayList.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return strArr.length;
            }

            @Override // android.support.p019v4.view.PagerAdapter
            @AbstractC0208af
            public CharSequence getPageTitle(int i) {
                return strArr[i];
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: a */
    public void mo38571a(View view) {
        super.mo38571a(view);
        AbstractC8622a<MyVideoBean> aVar = f33201d;
        if (aVar != null) {
            aVar.callback(null);
        }
        finish();
    }
}
