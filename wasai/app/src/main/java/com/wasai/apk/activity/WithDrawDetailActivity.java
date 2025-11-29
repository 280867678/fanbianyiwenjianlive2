package com.wasai.apk.activity;

import android.app.Dialog;
import android.graphics.Point;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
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
import com.wasai.apk.bean.PageBeanOne;
import com.wasai.apk.bean.WithDrawDetailBean;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.WithDrawDetailRecyclerAdapter;
import com.wasai.apk.p426a.YearPickerRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class WithDrawDetailActivity extends BaseActivity {
    private WithDrawDetailRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    TextView mMonthTv;
    @BindView
    TextView mNoHistoryTv;
    @BindView
    TextView mNumberTv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    @BindView
    TextView mYearTv;
    private String mSelectYear = "";
    private boolean mYearHaveSelected = false;
    private String mSelectMonth = "";
    private boolean mMonthHaveSelected = false;
    private int mCurrentPage = 1;
    private List<WithDrawDetailBean> mFocusBeans = new ArrayList();

    static /* synthetic */ int access$108(WithDrawDetailActivity withDrawDetailActivity) {
        int i = withDrawDetailActivity.mCurrentPage;
        withDrawDetailActivity.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_with_draw_detail_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.with_draw_money);
        initRecycler();
        getWalletDetail(this.mRefreshLayout, true, 1);
    }

    private void initRecycler() {
        Calendar instance = Calendar.getInstance();
        this.mSelectYear = String.valueOf(instance.get(1));
        this.mYearTv.setText(this.mSelectYear + getResources().getString(R.string.year));
        this.mSelectMonth = String.valueOf(instance.get(2) + 1);
        this.mMonthTv.setText(this.mSelectMonth);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                WithDrawDetailActivity.this.getWalletDetail(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                WithDrawDetailActivity withDrawDetailActivity = WithDrawDetailActivity.this;
                withDrawDetailActivity.getWalletDetail(iVar, false, withDrawDetailActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new LinearLayoutManager(this));
        this.mAdapter = new WithDrawDetailRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getWalletDetail(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("queyType", "4");
        hashMap.put("year", this.mSelectYear);
        hashMap.put("month", this.mSelectMonth);
        hashMap.put("state", "-1");
        hashMap.put("page", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21961z).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBeanOne<WithDrawDetailBean>>>() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBeanOne<WithDrawDetailBean>> baseResponse, int i2) {
                if (!WithDrawDetailActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(WithDrawDetailActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBeanOne<WithDrawDetailBean> pageBeanOne = baseResponse.m_object;
                        if (pageBeanOne != null) {
                            WithDrawDetailActivity.this.mNumberTv.setText(String.valueOf(pageBeanOne.monthTotal));
                            List<WithDrawDetailBean> list = pageBeanOne.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    WithDrawDetailActivity.this.mCurrentPage = 1;
                                    WithDrawDetailActivity.this.mFocusBeans.clear();
                                    WithDrawDetailActivity.this.mFocusBeans.addAll(list);
                                    WithDrawDetailActivity.this.mAdapter.m4906a(WithDrawDetailActivity.this.mFocusBeans);
                                    if (WithDrawDetailActivity.this.mFocusBeans.size() > 0) {
                                        WithDrawDetailActivity.this.mNoHistoryTv.setVisibility(8);
                                    } else {
                                        WithDrawDetailActivity.this.mNoHistoryTv.setVisibility(0);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    WithDrawDetailActivity.access$108(WithDrawDetailActivity.this);
                                    WithDrawDetailActivity.this.mFocusBeans.addAll(list);
                                    WithDrawDetailActivity.this.mAdapter.m4906a(WithDrawDetailActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(WithDrawDetailActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    }
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i2) {
                super.onBefore(aaVar, i2);
                WithDrawDetailActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i2) {
                super.onAfter(i2);
                WithDrawDetailActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(WithDrawDetailActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.year_ll) {
            showCityPickerDialog();
        }
    }

    private void showCityPickerDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_year_month_picker_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        final ArrayList arrayList = new ArrayList();
        for (int i = 2018; i < 2040; i++) {
            arrayList.add(i + getResources().getString(R.string.year));
        }
        final ArrayList arrayList2 = new ArrayList();
        arrayList2.add("1月");
        arrayList2.add("2月");
        arrayList2.add("3月");
        arrayList2.add("4月");
        arrayList2.add("5月");
        arrayList2.add("6月");
        arrayList2.add("7月");
        arrayList2.add("8月");
        arrayList2.add("9月");
        arrayList2.add("10月");
        arrayList2.add("11月");
        arrayList2.add("12月");
        YearPickerRecyclerAdapter bgVar = new YearPickerRecyclerAdapter(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.left_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(getApplicationContext(), recyclerView, 1, false, 3, 0.3f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(bgVar);
        bgVar.m4899a(arrayList);
        YearPickerRecyclerAdapter bgVar2 = new YearPickerRecyclerAdapter(this);
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.right_rv);
        PickerLayoutManager pickerLayoutManager2 = new PickerLayoutManager(getApplicationContext(), recyclerView2, 1, false, 3, 0.3f, true);
        recyclerView2.setLayoutManager(pickerLayoutManager2);
        recyclerView2.setAdapter(bgVar2);
        bgVar2.m4899a(arrayList2);
        ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.5
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i2) {
                String[] split = ((String) arrayList.get(i2)).split(WithDrawDetailActivity.this.getResources().getString(R.string.year));
                if (split.length > 0) {
                    WithDrawDetailActivity.this.mSelectYear = split[0];
                    WithDrawDetailActivity.this.mYearHaveSelected = true;
                }
            }
        });
        pickerLayoutManager2.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.6
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i2) {
                String[] split = ((String) arrayList2.get(i2)).split(WithDrawDetailActivity.this.getResources().getString(R.string.month));
                if (split.length > 0) {
                    WithDrawDetailActivity.this.mSelectMonth = split[0];
                    WithDrawDetailActivity.this.mMonthHaveSelected = true;
                }
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.WithDrawDetailActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!WithDrawDetailActivity.this.mYearHaveSelected) {
                    WithDrawDetailActivity.this.mSelectYear = "2018";
                }
                if (!WithDrawDetailActivity.this.mMonthHaveSelected) {
                    WithDrawDetailActivity.this.mSelectMonth = "1";
                }
                WithDrawDetailActivity.this.mYearTv.setText(WithDrawDetailActivity.this.mSelectYear + WithDrawDetailActivity.this.getResources().getString(R.string.year));
                WithDrawDetailActivity.this.mMonthTv.setText(WithDrawDetailActivity.this.mSelectMonth);
                WithDrawDetailActivity.this.mYearHaveSelected = false;
                WithDrawDetailActivity.this.mMonthHaveSelected = false;
                dialog.dismiss();
                WithDrawDetailActivity withDrawDetailActivity = WithDrawDetailActivity.this;
                withDrawDetailActivity.getWalletDetail(withDrawDetailActivity.mRefreshLayout, true, 1);
            }
        });
    }
}
