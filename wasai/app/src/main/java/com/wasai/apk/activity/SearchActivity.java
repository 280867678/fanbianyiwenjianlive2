package com.wasai.apk.activity;

import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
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
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.SearchBean;
import com.wasai.apk.p426a.SearchRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchActivity extends BaseActivity {
    private SearchRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<SearchBean> mFocusBeans = new ArrayList();
    @BindView
    SmartRefreshLayout mRefreshLayout;
    @BindView
    EditText mSearchEt;
    @BindView
    TextView mSearchTv;

    static /* synthetic */ int access$008(SearchActivity searchActivity) {
        int i = searchActivity.mCurrentPage;
        searchActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_search_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initRecycler();
        showSpan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSearchResult(final RefreshLayout iVar, final boolean z, int i) {
        String trim = this.mSearchEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.search_hint);
            iVar.mo6523o();
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("condition", trim);
        OkHttpUtils.m387e().m380a(ChatApi.f21822ar).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SearchBean>>>() { // from class: com.wasai.apk.activity.SearchActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SearchBean>> baseResponse, int i2) {
                if (!SearchActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(SearchActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<SearchBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<SearchBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    SearchActivity.this.mCurrentPage = 1;
                                    SearchActivity.this.mFocusBeans.clear();
                                    SearchActivity.this.mFocusBeans.addAll(list);
                                    SearchActivity.this.mAdapter.m4971a(SearchActivity.this.mFocusBeans);
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    } else if (size <= 0) {
                                        ToastUtil.m3822a(SearchActivity.this.getApplicationContext(), (int) R.string.no_one);
                                    }
                                } else {
                                    SearchActivity.access$008(SearchActivity.this);
                                    SearchActivity.this.mFocusBeans.addAll(list);
                                    SearchActivity.this.mAdapter.m4971a(SearchActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(SearchActivity.this.getApplicationContext(), (int) R.string.system_error);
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
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.SearchActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                SearchActivity.this.getSearchResult(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.SearchActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                SearchActivity searchActivity = SearchActivity.this;
                searchActivity.getSearchResult(iVar, false, searchActivity.mCurrentPage + 1);
            }
        });
        this.mSearchEt.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.SearchActivity.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(editable) || editable.length() <= 0) {
                    SearchActivity.this.mSearchTv.setText(SearchActivity.this.getResources().getString(R.string.cancel));
                } else {
                    SearchActivity.this.mSearchTv.setText(SearchActivity.this.getResources().getString(R.string.search));
                }
            }
        });
        this.mSearchEt.setOnKeyListener(new View.OnKeyListener() { // from class: com.wasai.apk.activity.SearchActivity.5
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (i != 66 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (TextUtils.isEmpty(SearchActivity.this.mSearchEt.getText().toString().trim())) {
                    ToastUtil.m3822a(SearchActivity.this.getApplicationContext(), (int) R.string.search_hint);
                    return true;
                }
                SearchActivity.this.closeSoft();
                SearchActivity.this.mRefreshLayout.m6542j();
                return true;
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new SearchRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back_fl) {
            closeSoft();
            finish();
        } else if (id == R.id.search_tv) {
            if (!this.mSearchTv.getText().toString().trim().equals(getResources().getString(R.string.search))) {
                closeSoft();
                finish();
            } else if (TextUtils.isEmpty(this.mSearchEt.getText().toString().trim())) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.search_hint);
            } else {
                closeSoft();
                this.mRefreshLayout.m6542j();
            }
        }
    }

    private void showSpan() {
        EditText editText = this.mSearchEt;
        if (editText != null) {
            editText.requestFocus();
            getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.SearchActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    InputMethodManager inputMethodManager;
                    if (SearchActivity.this.mSearchEt != null && SearchActivity.this.mSearchEt.requestFocus() && (inputMethodManager = (InputMethodManager) SearchActivity.this.getApplicationContext().getSystemService("input_method")) != null) {
                        inputMethodManager.showSoftInput(SearchActivity.this.mSearchEt, 1);
                    }
                }
            }, 400L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSoft() {
        InputMethodManager inputMethodManager;
        try {
            if (this.mSearchEt != null && this.mSearchEt.hasFocus() && (inputMethodManager = (InputMethodManager) getApplicationContext().getSystemService("input_method")) != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.mSearchEt.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
