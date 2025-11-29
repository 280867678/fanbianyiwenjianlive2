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
import com.wasai.apk.bean.AccountBalanceBean;
import com.wasai.apk.bean.InOutComeBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.dialog.YearMonthChooserDialog;
import com.wasai.apk.p426a.AccountBalanceRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class AccountBalanceActivity extends BaseActivity {
    private AccountBalanceRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    private int mCurrentPage = 1;
    private List<AccountBalanceBean> mFocusBeans = new ArrayList();
    @BindView
    TextView mIncomeTv;
    @BindView
    TextView mLeftNumberTv;
    @BindView
    TextView mMonthTv;
    @BindView
    TextView mOutComeTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private String mSelectMonth;
    private String mSelectYear;
    @BindView
    TextView mYearTv;
    private YearMonthChooserDialog yearMonthChooserDialog;

    static /* synthetic */ int access$408(AccountBalanceActivity accountBalanceActivity) {
        int i = accountBalanceActivity.mCurrentPage;
        accountBalanceActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_account_balance_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.account_left);
        initStart();
    }

    private void initStart() {
        this.yearMonthChooserDialog = new YearMonthChooserDialog(this) { // from class: com.wasai.apk.activity.AccountBalanceActivity.1
            @Override // com.wasai.apk.dialog.YearMonthChooserDialog
            /* renamed from: a */
            public void mo4192a() {
                AccountBalanceActivity.this.mSelectYear = m4188c();
                AccountBalanceActivity.this.mSelectMonth = m4190b();
                TextView textView = AccountBalanceActivity.this.mYearTv;
                textView.setText(AccountBalanceActivity.this.mSelectYear + AccountBalanceActivity.this.getResources().getString(R.string.year));
                AccountBalanceActivity.this.mMonthTv.setText(AccountBalanceActivity.this.mSelectMonth);
                AccountBalanceActivity.this.getProfitAndPayTotal();
                AccountBalanceActivity accountBalanceActivity = AccountBalanceActivity.this;
                accountBalanceActivity.getWalletDetail(accountBalanceActivity.mRefreshLayout, true, 1);
            }
        };
        this.yearMonthChooserDialog.mo4192a();
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.AccountBalanceActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                AccountBalanceActivity.this.getWalletDetail(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.AccountBalanceActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                AccountBalanceActivity accountBalanceActivity = AccountBalanceActivity.this;
                accountBalanceActivity.getWalletDetail(iVar, false, accountBalanceActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new AccountBalanceRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
        getProfitAndPayTotal();
        getWalletDetail(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getWalletDetail(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("queryType", "-1");
        hashMap.put("year", this.mSelectYear);
        hashMap.put("month", this.mSelectMonth);
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21867bj).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<AccountBalanceBean>>>() { // from class: com.wasai.apk.activity.AccountBalanceActivity.4
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ed -> B:38:0x00f0). Please submit an issue!!! */
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<AccountBalanceBean>> baseResponse, int i2) {
                if (!AccountBalanceActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        try {
                            ToastUtil.m3822a(AccountBalanceActivity.this.getApplicationContext(), (int) R.string.system_error);
                            if (z) {
                                AccountBalanceActivity.this.mFocusBeans.clear();
                                AccountBalanceActivity.this.mAdapter.m5032a(AccountBalanceActivity.this.mFocusBeans);
                                iVar.mo6523o();
                            } else {
                                iVar.mo6524n();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        return;
                    }
                    PageBean<AccountBalanceBean> pageBean = baseResponse.m_object;
                    if (pageBean != null) {
                        List<AccountBalanceBean> list = pageBean.data;
                        if (list != null) {
                            int size = list.size();
                            if (z) {
                                AccountBalanceActivity.this.mCurrentPage = 1;
                                AccountBalanceActivity.this.mFocusBeans.clear();
                                AccountBalanceActivity.this.mFocusBeans.addAll(list);
                                AccountBalanceActivity.this.mAdapter.m5032a(AccountBalanceActivity.this.mFocusBeans);
                                if (AccountBalanceActivity.this.mFocusBeans.size() > 0) {
                                    AccountBalanceActivity.this.mRefreshLayout.m6557b(true);
                                } else {
                                    AccountBalanceActivity.this.mRefreshLayout.m6557b(false);
                                }
                                iVar.mo6523o();
                                if (size >= 10) {
                                    iVar.mo6527i(true);
                                }
                            } else {
                                AccountBalanceActivity.access$408(AccountBalanceActivity.this);
                                AccountBalanceActivity.this.mFocusBeans.addAll(list);
                                AccountBalanceActivity.this.mAdapter.m5032a(AccountBalanceActivity.this.mFocusBeans);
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
                    ToastUtil.m3822a(AccountBalanceActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i2) {
                super.onBefore(aaVar, i2);
                if (z) {
                    AccountBalanceActivity.this.showLoadingDialog();
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i2) {
                super.onAfter(i2);
                if (z) {
                    AccountBalanceActivity.this.dismissLoadingDialog();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                try {
                    ToastUtil.m3822a(AccountBalanceActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        AccountBalanceActivity.this.mFocusBeans.clear();
                        AccountBalanceActivity.this.mAdapter.m5032a(AccountBalanceActivity.this.mFocusBeans);
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getProfitAndPayTotal() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("year", this.mSelectYear);
        hashMap.put("month", this.mSelectMonth);
        OkHttpUtils.m387e().m380a(ChatApi.f21866bi).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<InOutComeBean>>() { // from class: com.wasai.apk.activity.AccountBalanceActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse<InOutComeBean> baseResponse, int i) {
                InOutComeBean inOutComeBean;
                if (!AccountBalanceActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1 && (inOutComeBean = baseResponse.m_object) != null) {
                    int i2 = inOutComeBean.profit;
                    AccountBalanceActivity.this.mIncomeTv.setText(String.valueOf(i2));
                    int i3 = inOutComeBean.pay;
                    AccountBalanceActivity.this.mOutComeTv.setText(String.valueOf(i3));
                    int i4 = i2 - i3;
                    AccountBalanceActivity.this.mLeftNumberTv.setText(String.valueOf(i4));
                    if (i4 <= 0) {
                        AccountBalanceActivity.this.mLeftNumberTv.setTextColor(AccountBalanceActivity.this.getResources().getColor(R.color.black_3f3b48));
                    } else {
                        AccountBalanceActivity.this.mLeftNumberTv.setTextColor(AccountBalanceActivity.this.getResources().getColor(R.color.red_fe2947));
                    }
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.year_ll) {
            this.yearMonthChooserDialog.show();
        }
    }
}
