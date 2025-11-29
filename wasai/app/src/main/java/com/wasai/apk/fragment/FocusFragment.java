package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.FocusBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.FocusRecyclerAdapter;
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
public class FocusFragment extends BaseFragment {
    private FocusRecyclerAdapter mAdapter;
    private boolean mHaveFirstVisible;
    private TextView mNoFocusTv;
    private SmartRefreshLayout mRefreshLayout;
    private List<FocusBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_focus_layout;
    }

    static /* synthetic */ int access$108(FocusFragment focusFragment) {
        int i = focusFragment.mCurrentPage;
        focusFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mNoFocusTv = (TextView) view.findViewById(R.id.no_focus_tv);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.FocusFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                FocusFragment.this.getFocusList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.FocusFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                FocusFragment focusFragment = FocusFragment.this;
                focusFragment.getFocusList(iVar, false, focusFragment.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new FocusRecyclerAdapter(getActivity());
        recyclerView.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        this.mHaveFirstVisible = true;
        getFocusList(this.mRefreshLayout, true, 1);
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mHaveFirstVisible) {
            getFocusList(this.mRefreshLayout, true, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFocusList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21941f).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<FocusBean>>>() { // from class: com.wasai.apk.fragment.FocusFragment.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<FocusBean>> baseResponse, int i2) {
                List<FocusBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(FocusFragment.this.getContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<FocusBean> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            FocusFragment.this.mCurrentPage = 1;
                            FocusFragment.this.mFocusBeans.clear();
                            FocusFragment.this.mFocusBeans.addAll(list);
                            FocusFragment.this.mAdapter.m4836a(FocusFragment.this.mFocusBeans);
                            if (FocusFragment.this.mFocusBeans.size() > 0) {
                                FocusFragment.this.mNoFocusTv.setVisibility(8);
                            } else {
                                FocusFragment.this.mNoFocusTv.setVisibility(0);
                            }
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            FocusFragment.access$108(FocusFragment.this);
                            FocusFragment.this.mFocusBeans.addAll(list);
                            FocusFragment.this.mAdapter.m4836a(FocusFragment.this.mFocusBeans);
                            if (size >= 10) {
                                iVar.mo6524n();
                            }
                        }
                        if (size < 10) {
                            iVar.mo6525m();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(FocusFragment.this.getContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }
}
