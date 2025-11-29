package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DividerItemDecoration;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SelectCountryCodeAdapter;
import com.blmvl.blvl.bean.CountryCodeBean;
import com.blmvl.blvl.view.indexbar.widget.IndexBar;
import com.blmvl.blvl.view.suspension.SuspensionDecoration;
import com.comod.baselib.list.BaseListViewAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class SelectCountryCodeActivity extends AbsActivity implements OnRefreshListener, BaseListViewAdapter.AbstractC0888a<CountryCodeBean> {

    /* renamed from: b */
    public RecyclerView f750b;

    /* renamed from: c */
    public SelectCountryCodeAdapter f751c;

    /* renamed from: d */
    public IndexBar f752d;

    /* renamed from: e */
    public TextView f753e;

    /* renamed from: f */
    public SuspensionDecoration f754f;

    /* renamed from: g */
    public SmartRefreshLayout f755g;

    /* renamed from: h */
    public String f756h;

    /* renamed from: com.blmvl.blvl.activity.SelectCountryCodeActivity$a */
    /* loaded from: classes.dex */
    public class C0667a extends HttpCallback {
        public C0667a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            SelectCountryCodeActivity.this.f755g.m18524d();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(SelectCountryCodeActivity.this, str);
            }
            SelectCountryCodeActivity.this.f755g.m18524d();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            SelectCountryCodeActivity.this.f755g.m18524d();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SelectCountryCodeActivity.this.f755g.m18524d();
                if (!TextUtils.isEmpty(str)) {
                    List<CountryCodeBean> parseArray = JSON.parseArray(str, CountryCodeBean.class);
                    for (CountryCodeBean countryCodeBean : parseArray) {
                        if (String.valueOf(countryCodeBean.getValue()).equals(SelectCountryCodeActivity.this.f756h)) {
                            countryCodeBean.setSelected(true);
                        } else {
                            countryCodeBean.setSelected(false);
                        }
                    }
                    SelectCountryCodeActivity.this.f751c.refreshAddItems(parseArray);
                    SelectCountryCodeActivity.this.f752d.setmSourceDatas(SelectCountryCodeActivity.this.f751c.getItems()).invalidate();
                    SelectCountryCodeActivity.this.f754f.setmDatas(SelectCountryCodeActivity.this.f751c.getItems());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m20895G() {
        HttpUtil.m9682g(new C0667a());
    }

    /* renamed from: N */
    public final void m20894N() {
        m21291d(getResources().getString(R.string.select_country_code));
        m21292c(getResources().getString(R.string.str_confirm));
        this.f756h = getIntent().getStringExtra("country_code");
        this.f750b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f750b.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f750b.setLayoutManager(linearLayoutManager);
        this.f751c = new SelectCountryCodeAdapter();
        this.f754f = new SuspensionDecoration(this, this.f751c.getItems());
        this.f750b.addItemDecoration(this.f754f);
        this.f750b.addItemDecoration(new DividerItemDecoration(this, 1));
        this.f750b.setAdapter(this.f751c);
        this.f753e = (TextView) findViewById(R.id.tvSideBarHint);
        this.f752d = (IndexBar) findViewById(R.id.indexBar);
        this.f752d.setmPressedShowTextView(this.f753e).setNeedRealIndex(true).setmLayoutManager(linearLayoutManager);
        this.f755g = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f755g.m18537a(this);
        this.f755g.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f751c.setOnItemClickListener(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        if (TextUtils.isEmpty(this.f756h)) {
            ToastUtil.m9102c(this, getString(R.string.str_please_select_country_code));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("country_code", this.f756h);
        setResult(-1, intent);
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_select_country_code;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20895G();
    }

    /* renamed from: a */
    public static void m20893a(Activity activity, String str, int i) {
        Intent intent = new Intent(activity, SelectCountryCodeActivity.class);
        intent.putExtra("country_code", str);
        activity.startActivityForResult(intent, i);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20894N();
        this.f755g.m18551a();
        LogUtil.m9410a("BL_SELECT_COUNTRY_CODE_PAGE");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, CountryCodeBean countryCodeBean, int i) {
        try {
            ArrayList arrayList = (ArrayList) this.f751c.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    CountryCodeBean countryCodeBean2 = (CountryCodeBean) arrayList.get(i2);
                    if (i2 == i) {
                        this.f756h = String.valueOf(countryCodeBean2.getValue());
                        countryCodeBean2.setSelected(true);
                    } else {
                        countryCodeBean2.setSelected(false);
                    }
                }
                this.f751c.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
