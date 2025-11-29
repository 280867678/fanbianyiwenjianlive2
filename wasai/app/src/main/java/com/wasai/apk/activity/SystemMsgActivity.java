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
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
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
public class SystemMsgActivity extends BaseActivity {
    private SystemMessageRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<SystemMessageBean> mFocusBeans = new ArrayList();
    @BindView
    SmartRefreshLayout mRefreshLayout;

    static /* synthetic */ int access$108(SystemMsgActivity systemMsgActivity) {
        int i = systemMsgActivity.mCurrentPage;
        systemMsgActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_system_message_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(true);
        setTitle("系统消息");
        initViewS();
    }

    protected void initViewS() {
        initRecycler();
        getMessageList(this.mRefreshLayout, true, 1);
        setHaveRead();
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.SystemMsgActivity.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                SystemMsgActivity.this.getMessageList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.SystemMsgActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                SystemMsgActivity systemMsgActivity = SystemMsgActivity.this;
                systemMsgActivity.getMessageList(iVar, false, systemMsgActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new SystemMessageRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseActivity
    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMessageList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21754C).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SystemMessageBean>>>() { // from class: com.wasai.apk.activity.SystemMsgActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SystemMessageBean>> baseResponse, int i2) {
                if (!SystemMsgActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(SystemMsgActivity.this, (int) R.string.system_error);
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
                                    SystemMsgActivity.this.mCurrentPage = 1;
                                    SystemMsgActivity.this.mFocusBeans.clear();
                                    SystemMsgActivity.this.mFocusBeans.addAll(list);
                                    SystemMsgActivity.this.mAdapter.m4953a(SystemMsgActivity.this.mFocusBeans);
                                    if (SystemMsgActivity.this.mFocusBeans.size() > 0) {
                                        SystemMsgActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        SystemMsgActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    SystemMsgActivity.access$108(SystemMsgActivity.this);
                                    SystemMsgActivity.this.mFocusBeans.addAll(list);
                                    SystemMsgActivity.this.mAdapter.m4953a(SystemMsgActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(SystemMsgActivity.this, (int) R.string.system_error);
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
        OkHttpUtils.m387e().m380a(ChatApi.f21881bx).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.SystemMsgActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    C6047k.m3851a("设为已读成功");
                }
            }
        });
    }
}
