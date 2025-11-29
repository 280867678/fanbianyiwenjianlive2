package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.WithdrawRecordBean;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.WithdrawRecordVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.IntentUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class WithdrawRecordActivity extends AbsListActivity<WithdrawRecordBean> {
    /* renamed from: a */
    public static void m20615a(Context context) {
        IntentUtil.m9081a(context, WithdrawRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/users/myWithDrawList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getWithDrawRecord";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<WithdrawRecordBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, WithdrawRecordBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<WithdrawRecordBean> mo20612m(int i) {
        return new WithdrawRecordVHDelegate();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_withdraw_record;
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_withdraw_record));
        super.mo20592a(bundle);
        LogUtil.m9410a("BL_WITHDRAW_RECORD_PAGE");
    }
}
