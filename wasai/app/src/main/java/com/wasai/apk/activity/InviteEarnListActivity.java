package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.TudiBean;
import com.wasai.apk.p426a.TudiRecyclerAdapter;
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
public class InviteEarnListActivity extends BaseActivity {
    private TudiRecyclerAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private String type;
    private List<TudiBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    static /* synthetic */ int access$108(InviteEarnListActivity inviteEarnListActivity) {
        int i = inviteEarnListActivity.mCurrentPage;
        inviteEarnListActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_invite_earn_list);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.type = getIntent().getStringExtra("type");
        setTitle("0".equals(this.type) ? "累计邀请" : "今日邀请");
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.InviteEarnListActivity.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                InviteEarnListActivity.this.getMyTudi(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.InviteEarnListActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                InviteEarnListActivity inviteEarnListActivity = InviteEarnListActivity.this;
                inviteEarnListActivity.getMyTudi(iVar, false, inviteEarnListActivity.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new TudiRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        getMyTudi(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMyTudi(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("type", "0".equals(this.type) ? "1" : "2");
        OkHttpUtils.m387e().m380a(ChatApi.f21753B).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<TudiBean>>>() { // from class: com.wasai.apk.activity.InviteEarnListActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<TudiBean>> baseResponse, int i2) {
                if (!InviteEarnListActivity.this.mContext.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(InviteEarnListActivity.this.mContext, (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<TudiBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<TudiBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    InviteEarnListActivity.this.mCurrentPage = 1;
                                    InviteEarnListActivity.this.mFocusBeans.clear();
                                    InviteEarnListActivity.this.mFocusBeans.addAll(list);
                                    InviteEarnListActivity.this.mAdapter.m4948a(InviteEarnListActivity.this.mFocusBeans);
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    InviteEarnListActivity.access$108(InviteEarnListActivity.this);
                                    InviteEarnListActivity.this.mFocusBeans.addAll(list);
                                    InviteEarnListActivity.this.mAdapter.m4948a(InviteEarnListActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(InviteEarnListActivity.this.mContext, (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(InviteEarnListActivity.this.mContext, (int) R.string.system_error);
            }
        });
    }
}
