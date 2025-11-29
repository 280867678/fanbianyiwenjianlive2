package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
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
public class MyFocusActivity extends BaseActivity {
    private FocusRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mNoFocusTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private List<FocusBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    static /* synthetic */ int access$008(MyFocusActivity myFocusActivity) {
        int i = myFocusActivity.mCurrentPage;
        myFocusActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_my_focus_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.focus);
        initRecycler();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getFocusList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFocusList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21941f).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<FocusBean>>>() { // from class: com.wasai.apk.activity.MyFocusActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<FocusBean>> baseResponse, int i2) {
                List<FocusBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(MyFocusActivity.this.getApplicationContext(), (int) R.string.system_error);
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
                            MyFocusActivity.this.mCurrentPage = 1;
                            MyFocusActivity.this.mFocusBeans.clear();
                            MyFocusActivity.this.mFocusBeans.addAll(list);
                            MyFocusActivity.this.mAdapter.m4836a(MyFocusActivity.this.mFocusBeans);
                            if (MyFocusActivity.this.mFocusBeans.size() > 0) {
                                MyFocusActivity.this.mNoFocusTv.setVisibility(8);
                            } else {
                                MyFocusActivity.this.mNoFocusTv.setVisibility(0);
                            }
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            MyFocusActivity.access$008(MyFocusActivity.this);
                            MyFocusActivity.this.mFocusBeans.addAll(list);
                            MyFocusActivity.this.mAdapter.m4836a(MyFocusActivity.this.mFocusBeans);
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
                ToastUtil.m3822a(MyFocusActivity.this.getApplicationContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.MyFocusActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                MyFocusActivity.this.getFocusList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.MyFocusActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                MyFocusActivity myFocusActivity = MyFocusActivity.this;
                myFocusActivity.getFocusList(iVar, false, myFocusActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new FocusRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
