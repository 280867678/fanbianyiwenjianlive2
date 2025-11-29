package com.wasai.apk.fragment.invite;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseCompactFragment;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.ManBean;
import com.wasai.apk.p426a.InviteManRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ManFragment extends BaseCompactFragment {
    private LinearLayout llEmpty;
    private InviteManRecyclerAdapter mAdapter;
    private List<ManBean> mFocusBeans = new ArrayList();

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected int initLayout() {
        return R.layout.fragment_man_layout;
    }

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected void initView(View view, Bundle bundle) {
        this.llEmpty = (LinearLayout) view.findViewById(R.id.ll_empty);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.wasai.apk.fragment.invite.ManFragment.1
            @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.mAdapter = new InviteManRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected void onFirstVisible() {
        getRankList();
    }

    private void getRankList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21803aY).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<ManBean>>() { // from class: com.wasai.apk.fragment.invite.ManFragment.2
            /* renamed from: a */
            public void onResponse(BaseListResponse<ManBean> baseListResponse, int i) {
                if (baseListResponse == null || baseListResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ManFragment.this.getContext(), (int) R.string.system_error);
                    return;
                }
                List<ManBean> list = baseListResponse.m_object;
                if (list == null || list.size() <= 0) {
                    ManFragment.this.llEmpty.setVisibility(0);
                    return;
                }
                ManFragment.this.mFocusBeans.addAll(list);
                ManFragment.this.mAdapter.m5027a(ManFragment.this.mFocusBeans);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ManFragment.this.getContext(), (int) R.string.system_error);
            }
        });
    }
}
