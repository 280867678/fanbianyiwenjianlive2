package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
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
public class CallListActivity extends BaseActivity {
    private CallListRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<CallListBean> mFocusBeans = new ArrayList();
    @BindView
    SmartRefreshLayout mRefreshLayout;

    static /* synthetic */ int access$008(CallListActivity callListActivity) {
        int i = callListActivity.mCurrentPage;
        callListActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_call_list_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.my_call_list);
        initRecycler();
        getCallList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCallList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21870bm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<CallListBean>>>() { // from class: com.wasai.apk.activity.CallListActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<CallListBean>> baseResponse, int i2) {
                if (!CallListActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(CallListActivity.this.getApplicationContext(), (int) R.string.system_error);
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
                                    CallListActivity.this.mCurrentPage = 1;
                                    CallListActivity.this.mFocusBeans.clear();
                                    CallListActivity.this.mFocusBeans.addAll(list);
                                    CallListActivity.this.mAdapter.m4873a(CallListActivity.this.mFocusBeans);
                                    if (CallListActivity.this.mFocusBeans.size() > 0) {
                                        CallListActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        CallListActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    CallListActivity.access$008(CallListActivity.this);
                                    CallListActivity.this.mFocusBeans.addAll(list);
                                    CallListActivity.this.mAdapter.m4873a(CallListActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(CallListActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.CallListActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                CallListActivity.this.getCallList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.CallListActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                CallListActivity callListActivity = CallListActivity.this;
                callListActivity.getCallList(iVar, false, callListActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new CallListRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
