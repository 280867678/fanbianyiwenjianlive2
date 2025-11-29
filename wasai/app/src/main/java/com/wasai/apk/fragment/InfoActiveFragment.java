package com.wasai.apk.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.InfoActiveActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.base.LazyFragment;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.InfoActiveRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class InfoActiveFragment extends LazyFragment implements View.OnClickListener {
    private int mActorId;
    private InfoActiveRecyclerAdapter mAdapter;
    public Activity mContext;
    private TextView mSeeMoreTv;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mContext = getActivity();
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.fragment_info_active_layout, viewGroup, false);
        initView(inflate);
        return inflate;
    }

    private void initView(View view) {
        this.mSeeMoreTv = (TextView) view.findViewById(R.id.see_more_tv);
        this.mSeeMoreTv.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new InfoActiveRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        this.mIsViewPrepared = true;
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFirstVisibleToUser() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mActorId = arguments.getInt("actor_id");
            getActiveList();
        }
        this.mIsDataLoadCompleted = true;
    }

    private void getActiveList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        hashMap.put("coverUserId", String.valueOf(this.mActorId));
        hashMap.put("page", String.valueOf(1));
        hashMap.put("reqType", String.valueOf(0));
        OkHttpUtils.m387e().m380a(ChatApi.f21853bV).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActiveBean<ActiveFileBean>>>>() { // from class: com.wasai.apk.fragment.InfoActiveFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActiveBean<ActiveFileBean>>> baseResponse, int i) {
                PageBean<ActiveBean<ActiveFileBean>> pageBean;
                List<ActiveBean<ActiveFileBean>> list;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (pageBean = baseResponse.m_object) != null && (list = pageBean.data) != null) {
                    InfoActiveFragment.this.mAdapter.m4805a(list);
                    if (list.size() >= 10) {
                        InfoActiveFragment.this.mSeeMoreTv.setVisibility(0);
                    }
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.see_more_tv) {
            startActivity(new Intent(this.mContext, InfoActiveActivity.class));
        }
    }
}
