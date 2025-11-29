package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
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
import com.wasai.apk.bean.ActiveCommentBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.ActiveCommentRecyclerAdapter;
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
public class ActiveCommentActivity extends BaseActivity {
    private int mActorId;
    private ActiveCommentRecyclerAdapter mAdapter;
    private int mCommentCount;
    @BindView
    EditText mCommentEt;
    @BindView
    RecyclerView mContentRv;
    private int mDynamicId;
    @BindView
    TextView mNumberTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private int mCurrentPage = 1;
    private List<ActiveCommentBean> mFocusBeans = new ArrayList();

    static /* synthetic */ int access$008(ActiveCommentActivity activeCommentActivity) {
        int i = activeCommentActivity.mCurrentPage;
        activeCommentActivity.mCurrentPage = i + 1;
        return i;
    }

    static /* synthetic */ int access$510(ActiveCommentActivity activeCommentActivity) {
        int i = activeCommentActivity.mCommentCount;
        activeCommentActivity.mCommentCount = i - 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_active_comment_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initStart();
        initRecycler();
    }

    private void initStart() {
        this.mDynamicId = getIntent().getIntExtra("active_id", 0);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        this.mCommentCount = getIntent().getIntExtra("comment_number", 0);
        this.mNumberTv.setText(getResources().getString(R.string.comment_number) + this.mCommentCount);
        if (this.mDynamicId > 0) {
            getCommentList(this.mRefreshLayout, true, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCommentList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("dynamicId", String.valueOf(this.mDynamicId));
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21834bC).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<ActiveCommentBean>>>() { // from class: com.wasai.apk.activity.ActiveCommentActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<ActiveCommentBean>> baseResponse, int i2) {
                List<ActiveCommentBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<ActiveCommentBean> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            ActiveCommentActivity.this.mCurrentPage = 1;
                            ActiveCommentActivity.this.mFocusBeans.clear();
                            ActiveCommentActivity.this.mFocusBeans.addAll(list);
                            ActiveCommentActivity.this.mAdapter.m4933a(ActiveCommentActivity.this.mFocusBeans);
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            ActiveCommentActivity.access$008(ActiveCommentActivity.this);
                            ActiveCommentActivity.this.mFocusBeans.addAll(list);
                            ActiveCommentActivity.this.mAdapter.m4933a(ActiveCommentActivity.this.mFocusBeans);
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
                ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.ActiveCommentActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                ActiveCommentActivity.this.getCommentList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.ActiveCommentActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                ActiveCommentActivity activeCommentActivity = ActiveCommentActivity.this;
                activeCommentActivity.getCommentList(iVar, false, activeCommentActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new ActiveCommentRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
        this.mAdapter.m4935a(new ActiveCommentRecyclerAdapter.AbstractC4697b() { // from class: com.wasai.apk.activity.ActiveCommentActivity.4
            @Override // com.wasai.apk.p426a.ActiveCommentRecyclerAdapter.AbstractC4697b
            /* renamed from: a */
            public void mo4792a(String str) {
                ActiveCommentActivity.this.deleteComment(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteComment(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("commentId", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21836bE).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ActiveCommentActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.delete_fail);
                    return;
                }
                ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.delete_success);
                if (ActiveCommentActivity.this.mCommentCount > 0) {
                    ActiveCommentActivity.access$510(ActiveCommentActivity.this);
                    ActiveCommentActivity.this.mNumberTv.setText(ActiveCommentActivity.this.getResources().getString(R.string.comment_number) + ActiveCommentActivity.this.mCommentCount);
                }
                ActiveCommentActivity activeCommentActivity = ActiveCommentActivity.this;
                activeCommentActivity.getCommentList(activeCommentActivity.mRefreshLayout, true, 1);
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.send_iv) {
            postComment();
        } else if (id == R.id.top_v) {
            finish();
        }
    }

    private void postComment() {
        String trim = this.mCommentEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_comment);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverUserId", String.valueOf(this.mActorId));
        hashMap.put("comment", trim);
        hashMap.put("dynamicId", String.valueOf(this.mDynamicId));
        OkHttpUtils.m387e().m380a(ChatApi.f21835bD).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ActiveCommentActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.comment_fail_one);
                    return;
                }
                ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.comment_success_one);
                ActiveCommentActivity activeCommentActivity = ActiveCommentActivity.this;
                activeCommentActivity.closeSoft(activeCommentActivity.mCommentEt);
                ActiveCommentActivity.this.finish();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ActiveCommentActivity.this.getApplicationContext(), (int) R.string.comment_fail_one);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSoft(EditText editText) {
        InputMethodManager inputMethodManager;
        if (editText != null) {
            try {
                if (editText.hasFocus() && (inputMethodManager = (InputMethodManager) getApplicationContext().getSystemService("input_method")) != null && inputMethodManager.isActive()) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
