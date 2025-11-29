package com.wasai.apk.activity;

import android.content.Intent;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import butterknife.BindView;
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
import com.wasai.apk.p426a.UserActiveRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class UserSelfActiveActivity extends BaseActivity {
    private UserActiveRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<ActiveBean<ActiveFileBean>> mFocusBeans = new ArrayList();
    @BindView
    SmartRefreshLayout mRefreshLayout;

    static /* synthetic */ int access$008(UserSelfActiveActivity userSelfActiveActivity) {
        int i = userSelfActiveActivity.mCurrentPage;
        userSelfActiveActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_user_self_active_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.my_active);
        initRecycler();
        getActiveList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getActiveList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21842bK).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActiveBean<ActiveFileBean>>>>() { // from class: com.wasai.apk.activity.UserSelfActiveActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActiveBean<ActiveFileBean>>> baseResponse, int i2) {
                if (!UserSelfActiveActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(UserSelfActiveActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<ActiveBean<ActiveFileBean>> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<ActiveBean<ActiveFileBean>> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    UserSelfActiveActivity.this.mCurrentPage = 1;
                                    UserSelfActiveActivity.this.mFocusBeans.clear();
                                    UserSelfActiveActivity.this.mFocusBeans.addAll(list);
                                    UserSelfActiveActivity.this.mAdapter.m4941a(UserSelfActiveActivity.this.mFocusBeans);
                                    if (UserSelfActiveActivity.this.mFocusBeans.size() > 0) {
                                        UserSelfActiveActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        UserSelfActiveActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    UserSelfActiveActivity.access$008(UserSelfActiveActivity.this);
                                    UserSelfActiveActivity.this.mFocusBeans.addAll(list);
                                    UserSelfActiveActivity.this.mAdapter.m4941a(UserSelfActiveActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(UserSelfActiveActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRightTv.setBackgroundResource(R.drawable.active_camera);
        this.mRightTv.setVisibility(0);
        ((RelativeLayout.LayoutParams) this.mRightTv.getLayoutParams()).rightMargin = DevicesUtil.m3873a(getApplicationContext(), 15.0f);
        this.mRightTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.UserSelfActiveActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserSelfActiveActivity.this.startActivity(new Intent(UserSelfActiveActivity.this.getApplicationContext(), PostActiveActivity.class));
            }
        });
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.UserSelfActiveActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                UserSelfActiveActivity.this.getActiveList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.UserSelfActiveActivity.4
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                UserSelfActiveActivity userSelfActiveActivity = UserSelfActiveActivity.this;
                userSelfActiveActivity.getActiveList(iVar, false, userSelfActiveActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new UserActiveRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
