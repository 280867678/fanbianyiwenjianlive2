package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.WithdrawActivity;
import com.blmvl.blvl.adapter.PromoteIncomeAdapter;
import com.blmvl.blvl.bean.PromoteIncomeInfoBean;
import com.blmvl.blvl.bean.PromoteIncomeListBean;
import com.blmvl.blvl.fragment.PromoteIncomeFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class PromoteIncomeFragment extends AbsLazyFragment implements OnRefreshListener, OnLoadMoreListener, View.OnClickListener {

    /* renamed from: e */
    public RecyclerView f1308e;

    /* renamed from: f */
    public SmartRefreshLayout f1309f;

    /* renamed from: g */
    public LinearLayout f1310g;

    /* renamed from: h */
    public PromoteIncomeAdapter f1311h;

    /* renamed from: i */
    public CustomTextView f1312i;

    /* renamed from: j */
    public CustomTextView f1313j;

    /* renamed from: k */
    public CustomTextView f1314k;

    /* renamed from: l */
    public boolean f1315l = false;

    /* renamed from: m */
    public int f1316m = 1;

    /* renamed from: n */
    public boolean f1317n = true;

    /* renamed from: o */
    public MultipleStatusLayout f1318o;

    /* renamed from: p */
    public PromoteIncomeInfoBean f1319p;

    /* renamed from: q */
    public TextView f1320q;

    /* renamed from: com.blmvl.blvl.fragment.PromoteIncomeFragment$a */
    /* loaded from: classes.dex */
    public class C0770a extends HttpCallback {
        public C0770a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            PromoteIncomeFragment.this.m20342v();
            if (PromoteIncomeFragment.this.f1311h.getItemCount() == 0) {
                PromoteIncomeFragment.this.f1318o.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            PromoteIncomeFragment.this.m20342v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(PromoteIncomeFragment.this.getContext(), str);
            }
            if (PromoteIncomeFragment.this.f1311h.getItemCount() == 0) {
                PromoteIncomeFragment.this.f1318o.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            PromoteIncomeFragment.this.m20342v();
            if (PromoteIncomeFragment.this.f1311h.getItemCount() == 0) {
                PromoteIncomeFragment.this.f1318o.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            JSONObject parseObject;
            super.onSuccess(str, str2, z, z2);
            try {
                PromoteIncomeFragment.this.m20342v();
                if (!TextUtils.isEmpty(str) && (parseObject = JSON.parseObject(str)) != null) {
                    String string = parseObject.getString(ConstantUtils.RANK_TYPE_INCOME);
                    if (!TextUtils.isEmpty(string)) {
                        PromoteIncomeFragment.this.f1319p = (PromoteIncomeInfoBean) JSON.parseObject(string, PromoteIncomeInfoBean.class);
                        if (PromoteIncomeFragment.this.f1319p != null) {
                            if (!TextUtils.isEmpty(PromoteIncomeFragment.this.f1319p.getTui_coins())) {
                                PromoteIncomeFragment.this.f1312i.setText(String.valueOf(PromoteIncomeFragment.this.f1319p.getTui_coins()));
                            }
                            if (!TextUtils.isEmpty(PromoteIncomeFragment.this.f1319p.getTotal_tui_coins())) {
                                PromoteIncomeFragment.this.f1313j.setText(String.valueOf(PromoteIncomeFragment.this.f1319p.getTotal_tui_coins()));
                            }
                            PromoteIncomeFragment.this.f1314k.setText(String.valueOf(PromoteIncomeFragment.this.f1319p.getToday_tui_coins()));
                        }
                    }
                    String string2 = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string2)) {
                        List parseArray = JSON.parseArray(string2, PromoteIncomeListBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            PromoteIncomeFragment.this.f1309f.m18522d(false);
                            PromoteIncomeFragment.this.f1309f.m18516f(true);
                            PromoteIncomeFragment.this.f1317n = false;
                        } else {
                            if (PromoteIncomeFragment.this.f1316m == 1) {
                                PromoteIncomeFragment.this.f1311h.refreshAddItems(parseArray);
                            } else {
                                PromoteIncomeFragment.this.f1311h.addItems(parseArray);
                            }
                            PromoteIncomeFragment.m20346g(PromoteIncomeFragment.this);
                        }
                    }
                }
                if (PromoteIncomeFragment.this.f1311h.getItemCount() == 0) {
                    PromoteIncomeFragment.this.f1318o.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (PromoteIncomeFragment.this.f1311h.getItemCount() == 0) {
                    PromoteIncomeFragment.this.f1318o.m20128d();
                }
            }
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m20346g(PromoteIncomeFragment promoteIncomeFragment) {
        int i = promoteIncomeFragment.f1316m;
        promoteIncomeFragment.f1316m = i + 1;
        return i;
    }

    public static PromoteIncomeFragment newInstance() {
        return new PromoteIncomeFragment();
    }

    /* renamed from: A */
    public final void m20357A() {
        if (!this.f1315l) {
            this.f1315l = true;
            this.f1316m = 1;
            this.f1309f.m18522d(true);
            this.f1309f.m18516f(false);
            this.f1317n = true;
            m20341w();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20353b(view);
        LogUtil.m9410a("BL_PROMOTE_INCOME_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PromoteIncomeInfoBean promoteIncomeInfoBean = this.f1319p;
        if (promoteIncomeInfoBean != null) {
            WithdrawActivity.m20623a(getContext(), 2, JSON.toJSONString(promoteIncomeInfoBean));
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f1309f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m18551a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_promote_income;
    }

    /* renamed from: v */
    public final void m20342v() {
        this.f1315l = false;
        this.f1309f.m18524d();
        this.f1309f.m18534b();
    }

    /* renamed from: w */
    public final void m20341w() {
        this.f1318o.m20141a();
        HttpUtil.m9678h(this.f1316m, new C0770a());
    }

    /* renamed from: x */
    public final void m20340x() {
        if (!this.f1315l && this.f1317n) {
            this.f1315l = true;
            m20341w();
        }
    }

    /* renamed from: b */
    public final void m20353b(View view) {
        this.f1308e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f1309f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f1309f.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
        this.f1309f.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
        this.f1309f.m18537a((OnRefreshListener) this);
        this.f1309f.m18538a((OnLoadMoreListener) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f1308e.setLayoutManager(linearLayoutManager);
        this.f1310g = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.f1310g.setOnClickListener(this);
        this.f1311h = new PromoteIncomeAdapter();
        this.f1308e.setAdapter(this.f1311h);
        this.f1312i = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.f1313j = (CustomTextView) view.findViewById(R.id.tv_total_income);
        this.f1314k = (CustomTextView) view.findViewById(R.id.tv_today_income);
        this.f1318o = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.f1318o.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PromoteIncomeFragment.this.m20351c(view2);
            }
        });
        this.f1320q = (TextView) view.findViewById(R.id.tv_income_balance_hint);
        this.f1320q.setText("收入餘額(菠蘿幣)");
    }

    /* renamed from: c */
    public /* synthetic */ void m20351c(View view) {
        this.f1309f.m18551a();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m20340x();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20357A();
    }
}
