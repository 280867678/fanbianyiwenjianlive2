package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.CoinDetailBean;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.CoinDetailVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.IntentUtil;

/* loaded from: classes.dex */
public class CoinDetailActivity extends AbsListActivity<CoinDetailBean> {
    /* renamed from: a */
    public static void m21244a(Context context) {
        IntentUtil.m9081a(context, CoinDetailActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/users/consume_log";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getCoinDetail";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<CoinDetailBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, CoinDetailBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<CoinDetailBean> mo20612m(int i) {
        return new CoinDetailVHDelegate();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d("鑽石明細");
        super.mo20592a(bundle);
        LogUtil.m9410a("BL_COIN_DETAIL_PAGE");
    }
}
