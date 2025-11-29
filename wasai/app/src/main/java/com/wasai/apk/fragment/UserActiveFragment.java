package com.wasai.apk.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.PostActiveActivity;
import com.wasai.apk.activity.UserSelfActiveActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.UserActiveRecyclerAdapter;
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
public class UserActiveFragment extends BaseFragment implements View.OnClickListener {
    private UserActiveRecyclerAdapter mAdapter;
    private List<ActiveBean<ActiveFileBean>> mFocusBeans = new ArrayList();
    private TextView mMoreTv;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_user_active_layout;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        ((TextView) view.findViewById(R.id.post_tv)).setOnClickListener(this);
        this.mMoreTv = (TextView) view.findViewById(R.id.more_tv);
        this.mMoreTv.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new UserActiveRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        recyclerView.setNestedScrollingEnabled(false);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        this.mContext.showLoadingDialog();
        getActiveList();
    }

    private void getActiveList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21842bK).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActiveBean<ActiveFileBean>>>>() { // from class: com.wasai.apk.fragment.UserActiveFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActiveBean<ActiveFileBean>>> baseResponse, int i) {
                List<ActiveBean<ActiveFileBean>> list;
                UserActiveFragment.this.mContext.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(UserActiveFragment.this.getContext(), (int) R.string.system_error);
                    return;
                }
                PageBean<ActiveBean<ActiveFileBean>> pageBean = baseResponse.m_object;
                if (pageBean != null && (list = pageBean.data) != null) {
                    UserActiveFragment.this.mFocusBeans.clear();
                    UserActiveFragment.this.mFocusBeans.addAll(list);
                    UserActiveFragment.this.mAdapter.m4941a(UserActiveFragment.this.mFocusBeans);
                    if (list.size() >= 10) {
                        UserActiveFragment.this.mMoreTv.setVisibility(0);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(UserActiveFragment.this.getContext(), (int) R.string.system_error);
                UserActiveFragment.this.mContext.dismissLoadingDialog();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.more_tv) {
            startActivity(new Intent(getContext(), UserSelfActiveActivity.class));
        } else if (id == R.id.post_tv) {
            startActivity(new Intent(getContext(), PostActiveActivity.class));
        }
    }
}
