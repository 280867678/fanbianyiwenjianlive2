package com.one.cucumber.p292ui.login;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.blankj.utilcode.util.C3633an;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CountryCodeAdapter;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.entity.CountryCodeBean;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.SideBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.one.cucumber.ui.login.CountryCodeActivity */
/* loaded from: classes4.dex */
public class CountryCodeActivity extends BaseActivity {

    /* renamed from: c */
    private static final int f31910c = 1;

    /* renamed from: a */
    private RecyclerView f31911a;

    /* renamed from: b */
    private SideBar f31912b;

    /* renamed from: d */
    private List<CountryCodeBean> f31913d;

    /* renamed from: e */
    private CountryCodeAdapter f31914e;

    /* renamed from: f */
    private List<CountryCodeBean> f31915f = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m39833a();
        m39831b();
        setStatusBarFullScreen();
    }

    /* renamed from: a */
    private void m39833a() {
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        this.f31911a.setLayoutManager(linearLayoutManager);
        this.f31914e = new CountryCodeAdapter(this, C8607R.C8611layout.item_country_code);
        this.f31911a.setAdapter(this.f31914e);
        this.f31912b.setOnStrSelectCallBack(new SideBar.AbstractC10978a() { // from class: com.one.cucumber.ui.login.CountryCodeActivity.1
            @Override // com.one.cucumber.widget.SideBar.AbstractC10978a
            /* renamed from: a */
            public void mo35157a(int i, String str) {
                for (int i2 = 0; i2 < CountryCodeActivity.this.f31915f.size(); i2++) {
                    if (str.equalsIgnoreCase(((CountryCodeBean) CountryCodeActivity.this.f31915f.get(i2)).getNameFirstpinyin())) {
                        C10680c.m36332a(linearLayoutManager, CountryCodeActivity.this.f31911a, i2);
                        return;
                    }
                }
            }
        });
        String[] strArr = {"中国", "中国香港", "中国澳门", "中国台湾"};
        String[] strArr2 = {"+86", "+852", "+853", "+886"};
        for (int i = 0; i < strArr.length; i++) {
            CountryCodeBean countryCodeBean = new CountryCodeBean();
            countryCodeBean.setCountryName(strArr[i]);
            countryCodeBean.setCountryCode(strArr2[i]);
            countryCodeBean.setNameFirstpinyin("");
            this.f31915f.add(countryCodeBean);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_countrycode;
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.image_country_back);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31911a = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_countrycode_list);
        this.f31912b = (SideBar) findViewById(C8607R.C8610id.side_bar);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.image_country_back) {
            finish();
        }
    }

    /* renamed from: b */
    private void m39831b() {
        this.f31913d = (List) BaseApplication.getGson().fromJson(C3633an.m59202k("country.json"), new TypeToken<ArrayList<CountryCodeBean>>() { // from class: com.one.cucumber.ui.login.CountryCodeActivity.2
        }.getType());
        Collections.sort(this.f31913d, new Comparator<CountryCodeBean>() { // from class: com.one.cucumber.ui.login.CountryCodeActivity.3
            /* renamed from: a */
            public int compare(CountryCodeBean countryCodeBean, CountryCodeBean countryCodeBean2) {
                return countryCodeBean.getNamePinyin().compareTo(countryCodeBean2.getNamePinyin());
            }
        });
        m39829c();
    }

    /* renamed from: c */
    private void m39829c() {
        List<CountryCodeBean> list = this.f31913d;
        if (list != null) {
            this.f31915f.addAll(list);
            this.f31914e.setNewData(this.f31915f);
        }
    }
}
