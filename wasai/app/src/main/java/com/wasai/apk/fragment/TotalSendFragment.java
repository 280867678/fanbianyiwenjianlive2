package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.SendBean;
import com.wasai.apk.p426a.SendRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class TotalSendFragment extends BaseFragment {
    private int mActorId;
    private SendRecyclerAdapter mAdapter;
    private AbstractC5908a mOnItemClickListener;
    private SmartRefreshLayout mRefreshLayout;
    private List<SendBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    /* renamed from: com.wasai.apk.fragment.TotalSendFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5908a {
        /* renamed from: a */
        void mo4092a(SendBean sendBean);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_user_recycler_layout;
    }

    static /* synthetic */ int access$108(TotalSendFragment totalSendFragment) {
        int i = totalSendFragment.mCurrentPage;
        totalSendFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.TotalSendFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                TotalSendFragment.this.getUserList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.TotalSendFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                TotalSendFragment totalSendFragment = TotalSendFragment.this;
                totalSendFragment.getUserList(iVar, false, totalSendFragment.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new SendRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        this.mAdapter.m4963a(new SendRecyclerAdapter.AbstractC4663b() { // from class: com.wasai.apk.fragment.TotalSendFragment.3
            @Override // com.wasai.apk.p426a.SendRecyclerAdapter.AbstractC4663b
            /* renamed from: a */
            public void mo4094a(SendBean sendBean) {
                if (TotalSendFragment.this.mOnItemClickListener != null) {
                    TotalSendFragment.this.mOnItemClickListener.mo4092a(sendBean);
                }
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mActorId = arguments.getInt("actor_id");
        }
        getUserList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(this.mActorId));
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21915ce).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SendBean>>>() { // from class: com.wasai.apk.fragment.TotalSendFragment.4
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SendBean>> baseResponse, int i2) {
                if (!TotalSendFragment.this.mContext.isFinishing()) {
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        PageBean<SendBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<SendBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    TotalSendFragment.this.mCurrentPage = 1;
                                    TotalSendFragment.this.mFocusBeans.clear();
                                    TotalSendFragment.this.mFocusBeans.addAll(list);
                                    TotalSendFragment.this.mAdapter.m4961a(TotalSendFragment.this.mFocusBeans);
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    TotalSendFragment.access$108(TotalSendFragment.this);
                                    TotalSendFragment.this.mFocusBeans.addAll(list);
                                    TotalSendFragment.this.mAdapter.m4961a(TotalSendFragment.this.mFocusBeans);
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
                    } else if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                }
            }
        });
    }

    public void setOnItemClickListener(AbstractC5908a aVar) {
        this.mOnItemClickListener = aVar;
    }
}
