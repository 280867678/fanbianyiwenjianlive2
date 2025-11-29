package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.base.LazyFragment;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.InfoVideoRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ActorVideoFragment extends LazyFragment {
    private int mActorId;
    private InfoVideoRecyclerAdapter mAdapter;
    private boolean mHaveFirstVisible;
    private TextView mNoVideoTv;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_actor_video_layout, viewGroup, false);
        initView(inflate);
        return inflate;
    }

    private void initView(View view) {
        this.mNoVideoTv = (TextView) view.findViewById(R.id.no_video_tv);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.video_rv);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.mAdapter = new InfoVideoRecyclerAdapter(getActivity());
        recyclerView.setAdapter(this.mAdapter);
        this.mIsViewPrepared = true;
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFirstVisibleToUser() {
        this.mHaveFirstVisible = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mActorId = arguments.getInt("actor_id");
            getActorVideo();
        }
        this.mIsDataLoadCompleted = true;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mHaveFirstVisible && this.mActorId > 0) {
            getActorVideo();
        }
    }

    private void getActorVideo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverUserId", Integer.valueOf(this.mActorId));
        hashMap.put("page", 1);
        hashMap.put("fileType", 1);
        OkHttpUtils.m387e().m380a(ChatApi.f21955t).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<AlbumBean>>>() { // from class: com.wasai.apk.fragment.ActorVideoFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<AlbumBean>> baseResponse, int i) {
                List<AlbumBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ActorVideoFragment.this.getContext(), (int) R.string.system_error);
                    return;
                }
                PageBean<AlbumBean> pageBean = baseResponse.m_object;
                if (pageBean != null && (list = pageBean.data) != null) {
                    if (list.size() > 0) {
                        ActorVideoFragment.this.mAdapter.m5030a(list, ActorVideoFragment.this.mActorId);
                        ActorVideoFragment.this.mNoVideoTv.setVisibility(8);
                        return;
                    }
                    ActorVideoFragment.this.mNoVideoTv.setVisibility(0);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ActorVideoFragment.this.getContext(), (int) R.string.system_error);
            }
        });
    }
}
