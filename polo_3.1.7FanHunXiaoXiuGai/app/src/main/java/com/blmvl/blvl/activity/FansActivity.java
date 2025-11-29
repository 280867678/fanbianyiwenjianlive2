package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.lzy.okgo.model.HttpParams;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.SimpleUserInfoVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.IntentUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class FansActivity extends AbsListActivity<UserBean> {

    /* renamed from: k */
    public int f481k;

    /* renamed from: a */
    public static void m21147a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("uid", i);
        IntentUtil.m9080a(context, FansActivity.class, bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/users/fans";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getFansList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<UserBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, UserBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<UserBean> mo20612m(int i) {
        return new SimpleUserInfoVHDelegate();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f358h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((UserBean) arrayList.get(i)).getUid() == followEvent.getToUid()) {
                        ((UserBean) arrayList.get(i)).setIs_attention(followEvent.getIsAttention());
                        this.f358h.notifyItemChanged(i);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_fans));
        this.f481k = getIntent().getExtras().getInt("uid", -1);
        if (this.f481k != -1) {
            EventBus.m309d().m310c(this);
            super.mo20592a(bundle);
            LogUtil.m9410a("BL_FANS_PAGE");
        }
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: a */
    public void mo21145a(HttpParams httpParams) {
        httpParams.put("uid", this.f481k, new boolean[0]);
    }
}
