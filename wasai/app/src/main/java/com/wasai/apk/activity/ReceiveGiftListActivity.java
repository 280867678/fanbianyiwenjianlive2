package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.ReceiveListBean;
import com.wasai.apk.p426a.ReceiveListRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class ReceiveGiftListActivity extends BaseActivity {
    private int mActorId;
    private ReceiveListRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<ReceiveListBean> mFocusBeans = new ArrayList();
    @BindView
    SmartRefreshLayout mRefreshLayout;

    static /* synthetic */ int access$008(ReceiveGiftListActivity receiveGiftListActivity) {
        int i = receiveGiftListActivity.mCurrentPage;
        receiveGiftListActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_receive_gift_list_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        String stringExtra = getIntent().getStringExtra("nick_name");
        if (!TextUtils.isEmpty(stringExtra)) {
            setTitle(stringExtra);
        } else {
            setTitle(R.string.receive_red);
        }
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        initRecycler();
        getReceiveList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getReceiveList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(this.mActorId));
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21784aF).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ReceiveListBean>>>() { // from class: com.wasai.apk.activity.ReceiveGiftListActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ReceiveListBean>> baseResponse, int i2) {
                if (!ReceiveGiftListActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(ReceiveGiftListActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<ReceiveListBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<ReceiveListBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    ReceiveGiftListActivity.this.mCurrentPage = 1;
                                    ReceiveGiftListActivity.this.mFocusBeans.clear();
                                    ReceiveGiftListActivity.this.mFocusBeans.addAll(list);
                                    ReceiveGiftListActivity.this.mAdapter.m4979a(ReceiveGiftListActivity.this.mFocusBeans);
                                    if (ReceiveGiftListActivity.this.mFocusBeans.size() > 0) {
                                        ReceiveGiftListActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        ReceiveGiftListActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    ReceiveGiftListActivity.access$008(ReceiveGiftListActivity.this);
                                    ReceiveGiftListActivity.this.mFocusBeans.addAll(list);
                                    ReceiveGiftListActivity.this.mAdapter.m4979a(ReceiveGiftListActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(ReceiveGiftListActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.ReceiveGiftListActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                ReceiveGiftListActivity.this.getReceiveList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.ReceiveGiftListActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                ReceiveGiftListActivity receiveGiftListActivity = ReceiveGiftListActivity.this;
                receiveGiftListActivity.getReceiveList(iVar, false, receiveGiftListActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new ReceiveListRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
