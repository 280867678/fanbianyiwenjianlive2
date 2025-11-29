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
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.SystemMessageBean;
import com.wasai.apk.p426a.SystemMessageRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class SystemMsgFragment extends BaseFragment {
    private SystemMessageRecyclerAdapter mAdapter;
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<SystemMessageBean> mFocusBeans = new ArrayList();
    SmartRefreshLayout mRefreshLayout;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.activity_system_message_layout;
    }

    static /* synthetic */ int access$108(SystemMsgFragment systemMsgFragment) {
        int i = systemMsgFragment.mCurrentPage;
        systemMsgFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mContentRv = (RecyclerView) view.findViewById(R.id.content_rv);
        initRecycler();
        getMessageList(this.mRefreshLayout, true, 1);
        setHaveRead();
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.SystemMsgFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                SystemMsgFragment.this.getMessageList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.SystemMsgFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                SystemMsgFragment systemMsgFragment = SystemMsgFragment.this;
                systemMsgFragment.getMessageList(iVar, false, systemMsgFragment.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new SystemMessageRecyclerAdapter(getActivity());
        this.mContentRv.setAdapter(this.mAdapter);
    }

    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMessageList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21754C).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SystemMessageBean>>>() { // from class: com.wasai.apk.fragment.SystemMsgFragment.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SystemMessageBean>> baseResponse, int i2) {
                if (!SystemMsgFragment.this.getActivity().isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(SystemMsgFragment.this.getContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<SystemMessageBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<SystemMessageBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    SystemMsgFragment.this.mCurrentPage = 1;
                                    SystemMsgFragment.this.mFocusBeans.clear();
                                    SystemMsgFragment.this.mFocusBeans.addAll(list);
                                    SystemMsgFragment.this.mAdapter.m4953a(SystemMsgFragment.this.mFocusBeans);
                                    if (SystemMsgFragment.this.mFocusBeans.size() > 0) {
                                        SystemMsgFragment.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        SystemMsgFragment.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    SystemMsgFragment.access$108(SystemMsgFragment.this);
                                    SystemMsgFragment.this.mFocusBeans.addAll(list);
                                    SystemMsgFragment.this.mAdapter.m4953a(SystemMsgFragment.this.mFocusBeans);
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
                        ToastUtil.m3822a(SystemMsgFragment.this.getContext(), (int) R.string.system_error);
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

    private void setHaveRead() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21881bx).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.SystemMsgFragment.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    C6047k.m3851a("设为已读成功");
                }
            }
        });
    }
}
