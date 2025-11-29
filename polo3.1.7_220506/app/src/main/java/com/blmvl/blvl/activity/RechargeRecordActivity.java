package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.RechargeRecordBean;
import com.blmvl.blvl.bean.RechargeRecordDataBean;
import com.comod.baselib.util.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.RechargeRecordVHDelegate;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ColorUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class RechargeRecordActivity extends AbsListActivity<RechargeRecordBean> {
    /* renamed from: a */
    public static void m20960a(Context context) {
        IntentUtil.m9081a(context, RechargeRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/users/orders";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: Q */
    public RecyclerView.ItemDecoration mo20647Q() {
        return new SpacesItemDecoration(0, DpUtil.m9101a(this, 10));
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getRechargeRecord";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<RechargeRecordBean> mo20613h(String str) {
        try {
            RechargeRecordDataBean rechargeRecordDataBean = (RechargeRecordDataBean) JSON.parseObject(str, RechargeRecordDataBean.class);
            if (!(rechargeRecordDataBean == null || rechargeRecordDataBean.getList() == null || rechargeRecordDataBean.getList().isEmpty())) {
                return rechargeRecordDataBean.getList();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<RechargeRecordBean> mo20612m(int i) {
        return new RechargeRecordVHDelegate();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(CustomWordUtil.m9463a((int) R.string.str_recharge_record));
        super.mo20592a(bundle);
        this.f356f.setBackgroundColor(ColorUtil.m9199a(this, R.color.color_f5));
        LogUtil.m9410a("BL_RECHARGE_RECORD_PAGE");
    }
}
