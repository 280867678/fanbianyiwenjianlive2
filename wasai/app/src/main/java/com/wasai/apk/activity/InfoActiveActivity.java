package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveBean;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.InfoActiveRecyclerAdapter;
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
public class InfoActiveActivity extends BaseActivity {
    private int mActorId;
    private InfoActiveRecyclerAdapter mAdapter;
    @BindView
    TextView mAllTv;
    @BindView
    View mAllV;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mFocusTv;
    @BindView
    View mFocusV;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private List<ActiveBean<ActiveFileBean>> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;
    private int mReqType = 0;
    private final int ALL = 0;
    private final int FOCUS = 1;

    static /* synthetic */ int access$108(InfoActiveActivity infoActiveActivity) {
        int i = infoActiveActivity.mCurrentPage;
        infoActiveActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_info_active_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        initRecycler();
        switchTab(0);
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.InfoActiveActivity.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                InfoActiveActivity.this.getActiveList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.InfoActiveActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                InfoActiveActivity infoActiveActivity = InfoActiveActivity.this;
                infoActiveActivity.getActiveList(iVar, false, infoActiveActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new InfoActiveRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getActiveList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverUserId", String.valueOf(this.mActorId));
        hashMap.put("page", String.valueOf(i));
        hashMap.put("reqType", String.valueOf(this.mReqType));
        OkHttpUtils.m387e().m380a(ChatApi.f21853bV).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActiveBean<ActiveFileBean>>>>() { // from class: com.wasai.apk.activity.InfoActiveActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActiveBean<ActiveFileBean>>> baseResponse, int i2) {
                List<ActiveBean<ActiveFileBean>> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(InfoActiveActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<ActiveBean<ActiveFileBean>> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            InfoActiveActivity.this.mCurrentPage = 1;
                            InfoActiveActivity.this.mFocusBeans.clear();
                            InfoActiveActivity.this.mFocusBeans.addAll(list);
                            InfoActiveActivity.this.mAdapter.m4805a(InfoActiveActivity.this.mFocusBeans);
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            InfoActiveActivity.access$108(InfoActiveActivity.this);
                            InfoActiveActivity.this.mFocusBeans.addAll(list);
                            InfoActiveActivity.this.mAdapter.m4805a(InfoActiveActivity.this.mFocusBeans);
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
                ToastUtil.m3822a(InfoActiveActivity.this.getApplicationContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.all_ll) {
            switchTab(0);
        } else if (id == R.id.back_fl) {
            finish();
        } else if (id == R.id.focus_ll) {
            switchTab(1);
        }
    }

    private void switchTab(int i) {
        if (i == 0) {
            if (!this.mAllTv.isSelected() && this.mAllV.getVisibility() != 0) {
                this.mAllTv.setSelected(true);
                this.mAllV.setVisibility(0);
                this.mFocusTv.setSelected(false);
                this.mFocusV.setVisibility(4);
                this.mReqType = 0;
            } else {
                return;
            }
        } else if (i == 1) {
            if (!this.mFocusTv.isSelected() && this.mFocusV.getVisibility() != 0) {
                this.mFocusTv.setSelected(true);
                this.mFocusV.setVisibility(0);
                this.mAllTv.setSelected(false);
                this.mAllV.setVisibility(4);
                this.mReqType = 1;
            } else {
                return;
            }
        }
        SmartRefreshLayout smartRefreshLayout = this.mRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m6542j();
        }
    }
}
