package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorEarnDetailBean;
import com.wasai.apk.bean.ActorEarnDetailListBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.ActorEarnDetailRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class ActorEarnDetailActivity extends BaseActivity {
    private int mActorId;
    private ActorEarnDetailRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<ActorEarnDetailListBean> mFocusBeans = new ArrayList();
    @BindView
    ImageView mHeadIv;
    @BindView
    TextView mNickTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    @BindView
    TextView mTodayTv;
    @BindView
    TextView mTotalTv;

    static /* synthetic */ int access$308(ActorEarnDetailActivity actorEarnDetailActivity) {
        int i = actorEarnDetailActivity.mCurrentPage;
        actorEarnDetailActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_actor_earn_detail_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.actor_earn_detail_title);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        initRecycler();
        if (this.mActorId > 0) {
            getActorInfo();
            getEarnDetailList(this.mRefreshLayout, true, 1);
        }
    }

    private void getActorInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("anchorId", String.valueOf(this.mActorId));
        OkHttpUtils.m387e().m380a(ChatApi.f21782aD).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorEarnDetailBean>>() { // from class: com.wasai.apk.activity.ActorEarnDetailActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ActorEarnDetailBean> baseResponse, int i) {
                ActorEarnDetailBean actorEarnDetailBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (actorEarnDetailBean = baseResponse.m_object) != null) {
                    String str = actorEarnDetailBean.t_handImg;
                    if (!TextUtils.isEmpty(str)) {
                        ImageLoadHelper.m4391b(ActorEarnDetailActivity.this.mContext, str, ActorEarnDetailActivity.this.mHeadIv, DevicesUtil.m3873a(ActorEarnDetailActivity.this.mContext, 50.0f), DevicesUtil.m3873a(ActorEarnDetailActivity.this.mContext, 50.0f));
                    } else {
                        ActorEarnDetailActivity.this.mHeadIv.setImageResource(R.drawable.default_head_img);
                    }
                    String str2 = actorEarnDetailBean.t_nickName;
                    if (!TextUtils.isEmpty(str2)) {
                        ActorEarnDetailActivity.this.mNickTv.setText(str2);
                    }
                    ActorEarnDetailActivity.this.mTotalTv.setText(ActorEarnDetailActivity.this.getResources().getString(R.string.earn_gold_des) + actorEarnDetailBean.t_devote_value + ActorEarnDetailActivity.this.getResources().getString(R.string.gold_des_one));
                    ActorEarnDetailActivity.this.mTodayTv.setText(ActorEarnDetailActivity.this.getResources().getString(R.string.today_earn_des) + actorEarnDetailBean.toDay + ActorEarnDetailActivity.this.getResources().getString(R.string.gold_des_one));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEarnDetailList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("anchorId", String.valueOf(this.mActorId));
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21783aE).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActorEarnDetailListBean>>>() { // from class: com.wasai.apk.activity.ActorEarnDetailActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActorEarnDetailListBean>> baseResponse, int i2) {
                if (!ActorEarnDetailActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(ActorEarnDetailActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<ActorEarnDetailListBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<ActorEarnDetailListBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    ActorEarnDetailActivity.this.mCurrentPage = 1;
                                    ActorEarnDetailActivity.this.mFocusBeans.clear();
                                    ActorEarnDetailActivity.this.mFocusBeans.addAll(list);
                                    ActorEarnDetailActivity.this.mAdapter.m4879a(ActorEarnDetailActivity.this.mFocusBeans);
                                    if (ActorEarnDetailActivity.this.mFocusBeans.size() > 0) {
                                        ActorEarnDetailActivity.this.mRefreshLayout.m6557b(true);
                                    } else {
                                        ActorEarnDetailActivity.this.mRefreshLayout.m6557b(false);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    ActorEarnDetailActivity.access$308(ActorEarnDetailActivity.this);
                                    ActorEarnDetailActivity.this.mFocusBeans.addAll(list);
                                    ActorEarnDetailActivity.this.mAdapter.m4879a(ActorEarnDetailActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(ActorEarnDetailActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.ActorEarnDetailActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                ActorEarnDetailActivity.this.getEarnDetailList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.ActorEarnDetailActivity.4
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                ActorEarnDetailActivity actorEarnDetailActivity = ActorEarnDetailActivity.this;
                actorEarnDetailActivity.getEarnDetailList(iVar, false, actorEarnDetailActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new ActorEarnDetailRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }
}
