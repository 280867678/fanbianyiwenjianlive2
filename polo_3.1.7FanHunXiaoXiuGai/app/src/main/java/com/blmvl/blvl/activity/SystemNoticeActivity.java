package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.SystemNoticeBean;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p107e.SystemNoticeVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.IntentUtil;

/* loaded from: classes.dex */
public class SystemNoticeActivity extends AbsListActivity<SystemNoticeBean> {
    /* renamed from: a */
    public static void m20802a(Context context) {
        IntentUtil.m9081a(context, SystemNoticeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/message/list";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getSystemNoticeList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<SystemNoticeBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, SystemNoticeBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<SystemNoticeBean> mo20612m(int i) {
        return new SystemNoticeVHDelegate();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        super.mo20592a(bundle);
        m21291d(getResources().getString(R.string.str_system_notice));
        this.f356f.setBackgroundColor(getResources().getColor(R.color.color_f5));
        LogUtil.m9410a("BL_SYSTEM_NOTICE_PAGE");
    }
}
