package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.MainVideoBodySetItemVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoCollectMoreActivity extends AbsListActivity<MainVideoBodySetItemBean> {
    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/topic/list";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: Q */
    public RecyclerView.ItemDecoration mo20647Q() {
        return new GridSpacingItemDecoration(3, DpUtil.m9101a(this, 8), true, true, true);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: R */
    public RecyclerView.LayoutManager mo20646R() {
        return new GridLayoutManager(this, 3);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        super.mo20592a(bundle);
        m21291d(getString(R.string.str_set));
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getVideoCollectMore";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: d0 */
    public boolean mo20645d0() {
        return true;
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<MainVideoBodySetItemBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, MainVideoBodySetItemBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<MainVideoBodySetItemBean> mo20612m(int i) {
        return new MainVideoBodySetItemVHDelegate();
    }
}
