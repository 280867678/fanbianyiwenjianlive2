package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.MainVideoBodyTagItemBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p107e.MainVideoBodyTagItemVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;

/* loaded from: classes.dex */
public class VideoTagMoreActivity extends AbsListActivity<MainVideoBodyTagItemBean> {
    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: N */
    public String mo20616N() {
        return "/api/tags/list";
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
        m21291d(getString(R.string.str_tag));
        super.mo20592a(bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: c0 */
    public String mo20614c0() {
        return "getVideoTagMore";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: d0 */
    public boolean mo20645d0() {
        return true;
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: h */
    public List<MainVideoBodyTagItemBean> mo20613h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, MainVideoBodyTagItemBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    /* renamed from: m */
    public VHDelegateImpl<MainVideoBodyTagItemBean> mo20612m(int i) {
        return new MainVideoBodyTagItemVHDelegate();
    }
}
