package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.AppCenterAdapter;
import com.blmvl.blvl.bean.AppCenterBean;
import com.blmvl.blvl.bean.AppCenterItemBean;
import com.blmvl.blvl.bean.AppCenterTitleBean;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public class AppCenterActivity extends AbsActivity implements OnRefreshListener {

    /* renamed from: b */
    public RecyclerView f364b;

    /* renamed from: c */
    public SmartRefreshLayout f365c;

    /* renamed from: d */
    public AppCenterAdapter f366d;

    /* renamed from: com.blmvl.blvl.activity.AppCenterActivity$a */
    /* loaded from: classes.dex */
    public class C0593a extends HttpCallback {
        public C0593a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            AppCenterActivity.this.f365c.m18524d();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            AppCenterActivity.this.f365c.m18524d();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(AppCenterActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            AppCenterActivity.this.f365c.m18524d();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                AppCenterActivity.this.f365c.m18524d();
                AppCenterActivity.this.f366d.clear();
                AppCenterBean appCenterBean = (AppCenterBean) JSON.parseObject(str, AppCenterBean.class);
                BannerDataBean bannerDataBean = new BannerDataBean();
                bannerDataBean.setViewRenderType(1);
                bannerDataBean.setAdBannerBeans(appCenterBean.getBanner());
                AppCenterActivity.this.f366d.addItem(bannerDataBean);
                AppCenterTitleBean appCenterTitleBean = new AppCenterTitleBean();
                appCenterTitleBean.setName(AppCenterActivity.this.getString(R.string.str_everyone_play));
                appCenterTitleBean.setViewRenderType(2);
                AppCenterActivity.this.f366d.addItem(appCenterTitleBean);
                List<AppCenterItemBean> apps = appCenterBean.getApps();
                for (AppCenterItemBean appCenterItemBean : apps) {
                    appCenterItemBean.setViewRenderType(3);
                }
                AppCenterActivity.this.f366d.addItems(apps);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m21269G() {
        this.f365c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f365c.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f365c.m18537a(this);
        MultipleStatusLayout multipleStatusLayout = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f364b = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f364b.setLayoutManager(linearLayoutManager);
        this.f366d = new AppCenterAdapter();
        this.f364b.setAdapter(this.f366d);
        this.f365c.m18551a();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_app_center;
    }

    /* renamed from: a */
    public static void m21268a(Context context) {
        context.startActivity(new Intent(context, AppCenterActivity.class));
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        HttpUtil.m9736b(new C0593a());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_app_center));
        m21269G();
        LogUtil.m9410a("BL_APP_CENTER_PAGE");
    }
}
