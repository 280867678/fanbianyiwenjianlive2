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
import com.wasai.apk.bean.CompanyBean;
import com.wasai.apk.bean.GuildCountBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.MyActorRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class MyActorActivity extends BaseActivity {
    private MyActorRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<CompanyBean> mFocusBeans = new ArrayList();
    @BindView
    TextView mGoldTv;
    @BindView
    TextView mNumberTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;

    static /* synthetic */ int access$008(MyActorActivity myActorActivity) {
        int i = myActorActivity.mCurrentPage;
        myActorActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_my_actor_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected int getStatusBarColor() {
        return getResources().getColor(R.color.pink_main);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initRecycler();
        getGuildCount();
        getMyActor(this.mRefreshLayout, true, 1);
    }

    private void getGuildCount() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21829ay).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<GuildCountBean>>() { // from class: com.wasai.apk.activity.MyActorActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<GuildCountBean> baseResponse, int i) {
                GuildCountBean guildCountBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (guildCountBean = baseResponse.m_object) != null) {
                    MyActorActivity.this.mNumberTv.setText(String.valueOf(guildCountBean.anchorCount));
                    MyActorActivity.this.mGoldTv.setText(String.valueOf(guildCountBean.totalGold));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMyActor(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21830az).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<CompanyBean>>>() { // from class: com.wasai.apk.activity.MyActorActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<CompanyBean>> baseResponse, int i2) {
                if (!MyActorActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(MyActorActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<CompanyBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<CompanyBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    MyActorActivity.this.mCurrentPage = 1;
                                    MyActorActivity.this.mFocusBeans.clear();
                                    MyActorActivity.this.mFocusBeans.addAll(list);
                                    MyActorActivity.this.mAdapter.m4998a(MyActorActivity.this.mFocusBeans);
                                    if (MyActorActivity.this.mFocusBeans.size() > 0) {
                                        MyActorActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        MyActorActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    MyActorActivity.access$008(MyActorActivity.this);
                                    MyActorActivity.this.mFocusBeans.addAll(list);
                                    MyActorActivity.this.mAdapter.m4998a(MyActorActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(MyActorActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.MyActorActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                MyActorActivity.this.getMyActor(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.MyActorActivity.4
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                MyActorActivity myActorActivity = MyActorActivity.this;
                myActorActivity.getMyActor(iVar, false, myActorActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new MyActorRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.back_iv) {
            finish();
        }
    }
}
