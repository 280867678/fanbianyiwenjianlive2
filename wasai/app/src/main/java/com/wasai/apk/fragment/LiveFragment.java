package com.wasai.apk.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.activity.BigHouseActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.LiveBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.LiveAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class LiveFragment extends BaseFragment {
    private LiveAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private List<LiveBean> mGirlListBeans = new ArrayList();
    private int mCurrentPage = 1;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_live_layout;
    }

    static /* synthetic */ int access$108(LiveFragment liveFragment) {
        int i = liveFragment.mCurrentPage;
        liveFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        TextView textView = (TextView) view.findViewById(R.id.live_tv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.LiveFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                LiveFragment.this.getLiveList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.LiveFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                LiveFragment liveFragment = LiveFragment.this;
                liveFragment.getLiveList(iVar, false, liveFragment.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mAdapter = new LiveAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        this.mGirlListBeans.add(0, null);
        this.mAdapter.m5017a(this.mGirlListBeans);
        if (AppManager.m4489h().m4491f().isWomenActor()) {
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.LiveFragment.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Intent intent = new Intent(LiveFragment.this.mContext, BigHouseActivity.class);
                    intent.putExtra("from_type", 1);
                    intent.putExtra("actor_id", Integer.parseInt(LiveFragment.this.mContext.getUserId()));
                    LiveFragment.this.startActivity(intent);
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        getLiveList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLiveList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21857bZ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<LiveBean>>>() { // from class: com.wasai.apk.fragment.LiveFragment.4
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<LiveBean>> baseResponse, int i2) {
                List<LiveBean> list;
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    PageBean<LiveBean> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            LiveFragment.this.mCurrentPage = 1;
                            LiveFragment.this.mGirlListBeans.clear();
                            LiveFragment.this.mGirlListBeans.add(0, null);
                            LiveFragment.this.mGirlListBeans.addAll(list);
                            LiveFragment.this.mAdapter.m5017a(LiveFragment.this.mGirlListBeans);
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            LiveFragment.access$108(LiveFragment.this);
                            LiveFragment.this.mGirlListBeans.addAll(list);
                            LiveFragment.this.mAdapter.m5017a(LiveFragment.this.mGirlListBeans);
                            if (size >= 10) {
                                iVar.mo6524n();
                            }
                        }
                        if (size < 10) {
                            iVar.mo6525m();
                        }
                    }
                } else if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        LiveAdapter aeVar = this.mAdapter;
        if (aeVar != null) {
            aeVar.m5019a();
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        LiveAdapter aeVar = this.mAdapter;
        if (aeVar != null) {
            aeVar.m5016b();
        }
    }
}
