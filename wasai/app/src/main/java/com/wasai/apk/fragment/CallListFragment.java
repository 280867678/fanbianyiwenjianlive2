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
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.CallListBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.CallListRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class CallListFragment extends BaseFragment {
    private CallListRecyclerAdapter mAdapter;
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<CallListBean> mFocusBeans = new ArrayList();
    SmartRefreshLayout mRefreshLayout;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.activity_call_list_layout;
    }

    static /* synthetic */ int access$008(CallListFragment callListFragment) {
        int i = callListFragment.mCurrentPage;
        callListFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mContentRv = (RecyclerView) view.findViewById(R.id.content_rv);
        initRecycler();
        getCallList(this.mRefreshLayout, true, 1);
    }

    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCallList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21870bm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<CallListBean>>>() { // from class: com.wasai.apk.fragment.CallListFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<CallListBean>> baseResponse, int i2) {
                if (!CallListFragment.this.mContext.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(CallListFragment.this.getActivity(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<CallListBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<CallListBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    CallListFragment.this.mCurrentPage = 1;
                                    CallListFragment.this.mFocusBeans.clear();
                                    CallListFragment.this.mFocusBeans.addAll(list);
                                    CallListFragment.this.mAdapter.m4873a(CallListFragment.this.mFocusBeans);
                                    if (CallListFragment.this.mFocusBeans.size() > 0) {
                                        CallListFragment.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        CallListFragment.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    CallListFragment.access$008(CallListFragment.this);
                                    CallListFragment.this.mFocusBeans.addAll(list);
                                    CallListFragment.this.mAdapter.m4873a(CallListFragment.this.mFocusBeans);
                                    if (size >= 10) {
                                        iVar.mo6524n();
                                    }
                                }
                                if (size < 10) {
                                    iVar.mo6525m();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ToastUtil.m3822a(CallListFragment.this.getActivity(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    }
                }
            }
        });
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.CallListFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                CallListFragment.this.getCallList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.CallListFragment.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                CallListFragment callListFragment = CallListFragment.this;
                callListFragment.getCallList(iVar, false, callListFragment.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new CallListRecyclerAdapter(getActivity());
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
