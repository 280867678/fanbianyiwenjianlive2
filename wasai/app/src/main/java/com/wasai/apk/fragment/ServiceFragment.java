package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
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
public class ServiceFragment extends BaseFragment {
    private ServiceAdapter mAdapter;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_msg;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        final SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        smartRefreshLayout.m6557b(true);
        smartRefreshLayout.mo6527i(false);
        smartRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.ServiceFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                ServiceFragment.this.getAllConversations();
                smartRefreshLayout.mo6530d(700);
                IMHelper.m4416b();
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new ServiceAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
        getAllConversations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAllConversations() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("page", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21849bR).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<List<ServiceBean>>>() { // from class: com.wasai.apk.fragment.ServiceFragment.2
            /* renamed from: a */
            public void onResponse(BaseResponse<List<ServiceBean>> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ServiceFragment.this.getActivity(), (int) R.string.system_error);
                } else if (baseResponse.m_object != null) {
                    ServiceFragment.this.mAdapter.m4959a(baseResponse.m_object);
                }
            }
        });
    }
}
