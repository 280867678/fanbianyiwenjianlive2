package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SearchResultUserAdapter;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.RecyclerViewUtil;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class SearchResultUserFragment extends AbsLazyListFragment<UserBean> {

    /* renamed from: o */
    public String f1350o;

    /* renamed from: b */
    public static SearchResultUserFragment m20308b(String str) {
        SearchResultUserFragment searchResultUserFragment = new SearchResultUserFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultUserFragment.setArguments(bundle);
        return searchResultUserFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: A */
    public RecyclerView.LayoutManager mo20312A() {
        return RecyclerViewUtil.m9212a(getContext());
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: E */
    public BaseListViewAdapter<UserBean> mo20311E() {
        return new SearchResultUserAdapter();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return "getSearchUserList";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20310a(Bundle bundle) {
        super.mo20310a(bundle);
        this.f1350o = bundle.getString("keyword");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: c */
    public void mo20292c(View view) {
        super.mo20292c(view);
        ((SearchResultUserAdapter) this.f1121k).m20586a(this.f1350o);
        EventBus.m309d().m310c(this);
        LogUtil.m9410a("BL_SEARCH_RESULT_USER_PAGE");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f1121k == null || this.f1121k.getItems().isEmpty())) {
                for (int i = 0; i < this.f1121k.getItems().size(); i++) {
                    UserBean userBean = (UserBean) this.f1121k.getItems().get(i);
                    if (userBean != null && userBean.getUid() == followEvent.getToUid()) {
                        userBean.setIs_attention(followEvent.getIsAttention());
                        this.f1121k.notifyItemChanged(i);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return "/api/search/user";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<UserBean> mo20295a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), UserBean.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20309a(HttpParams httpParams) {
        super.mo20309a(httpParams);
        httpParams.put("kwy", this.f1350o, new boolean[0]);
    }
}
