package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ServiceBean;
import com.wasai.apk.p426a.ServiceAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class ServiceMsgActivity extends BaseActivity {
    private ServiceAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    SmartRefreshLayout refreshLayout;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.fragment_msg);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(true);
        setTitle("客服");
        initViewS();
    }

    protected void initViewS() {
        this.refreshLayout.m6557b(true);
        this.refreshLayout.mo6527i(false);
        this.refreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.ServiceMsgActivity.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                ServiceMsgActivity.this.getAllConversations();
                ServiceMsgActivity.this.refreshLayout.mo6530d(700);
                IMHelper.m4416b();
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new ServiceAdapter(this.mContext);
        this.mContentRv.setAdapter(this.mAdapter);
        getAllConversations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAllConversations() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("page", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21849bR).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<List<ServiceBean>>>() { // from class: com.wasai.apk.activity.ServiceMsgActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<List<ServiceBean>> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ServiceMsgActivity.this, (int) R.string.system_error);
                } else if (baseResponse.m_object != null) {
                    ServiceMsgActivity.this.mAdapter.m4959a(baseResponse.m_object);
                }
            }
        });
    }
}
