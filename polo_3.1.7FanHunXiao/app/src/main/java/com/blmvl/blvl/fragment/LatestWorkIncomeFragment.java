package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.WorkIncomeAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.fragment.LatestWorkIncomeFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public class LatestWorkIncomeFragment extends AbsLazyFragment implements OnRefreshListener, OnLoadMoreListener {

    /* renamed from: e */
    public RecyclerView f1218e;

    /* renamed from: f */
    public SmartRefreshLayout f1219f;

    /* renamed from: g */
    public WorkIncomeAdapter f1220g;

    /* renamed from: h */
    public boolean f1221h = false;

    /* renamed from: i */
    public int f1222i = 1;

    /* renamed from: j */
    public boolean f1223j = true;

    /* renamed from: k */
    public MultipleStatusLayout f1224k;

    /* renamed from: com.blmvl.blvl.fragment.LatestWorkIncomeFragment$a */
    /* loaded from: classes.dex */
    public class C0761a extends HttpCallback {
        public C0761a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            LatestWorkIncomeFragment.this.m20407v();
            if (LatestWorkIncomeFragment.this.f1220g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.f1224k.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            LatestWorkIncomeFragment.this.m20407v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(LatestWorkIncomeFragment.this.getContext(), str);
            }
            if (LatestWorkIncomeFragment.this.f1220g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.f1224k.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            LatestWorkIncomeFragment.this.m20407v();
            if (LatestWorkIncomeFragment.this.f1220g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.f1224k.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                LatestWorkIncomeFragment.this.m20407v();
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            LatestWorkIncomeFragment.this.m20416D();
                        } else {
                            if (LatestWorkIncomeFragment.this.f1222i == 1) {
                                LatestWorkIncomeFragment.this.f1220g.refreshAddItems(parseArray);
                            } else {
                                LatestWorkIncomeFragment.this.f1220g.addItems(parseArray);
                            }
                            LatestWorkIncomeFragment.m20411c(LatestWorkIncomeFragment.this);
                        }
                    } else {
                        LatestWorkIncomeFragment.this.m20416D();
                    }
                } else {
                    LatestWorkIncomeFragment.this.m20416D();
                }
                if (LatestWorkIncomeFragment.this.f1220g.getItemCount() == 0) {
                    LatestWorkIncomeFragment.this.f1224k.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (LatestWorkIncomeFragment.this.f1220g.getItemCount() == 0) {
                    LatestWorkIncomeFragment.this.f1224k.m20128d();
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m20411c(LatestWorkIncomeFragment latestWorkIncomeFragment) {
        int i = latestWorkIncomeFragment.f1222i;
        latestWorkIncomeFragment.f1222i = i + 1;
        return i;
    }

    public static LatestWorkIncomeFragment newInstance() {
        return new LatestWorkIncomeFragment();
    }

    /* renamed from: A */
    public final void m20417A() {
        if (!this.f1221h) {
            this.f1221h = true;
            this.f1222i = 1;
            this.f1219f.m18522d(true);
            this.f1219f.m18516f(false);
            this.f1223j = true;
            m20406w();
        }
    }

    /* renamed from: D */
    public final void m20416D() {
        this.f1219f.m18522d(false);
        this.f1219f.m18516f(true);
        this.f1223j = false;
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20414b(view);
        LogUtil.m9410a("BL_LATEST_WORK_INCOME_PAGE");
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b("getLatestWorkIncomeList");
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f1219f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m18551a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_work_income;
    }

    /* renamed from: v */
    public final void m20407v() {
        this.f1221h = false;
        this.f1219f.m18524d();
        this.f1219f.m18534b();
    }

    /* renamed from: w */
    public final void m20406w() {
        this.f1224k.m20141a();
        HttpUtil.m9683g(this.f1222i, new C0761a());
    }

    /* renamed from: x */
    public final void m20405x() {
        if (!this.f1221h && this.f1223j) {
            this.f1221h = true;
            m20406w();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m20405x();
    }

    /* renamed from: b */
    public final void m20414b(View view) {
        this.f1218e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f1219f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f1219f.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
        this.f1219f.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
        this.f1219f.m18537a((OnRefreshListener) this);
        this.f1219f.m18538a((OnLoadMoreListener) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f1218e.setLayoutManager(linearLayoutManager);
        this.f1220g = new WorkIncomeAdapter();
        this.f1218e.setAdapter(this.f1220g);
        this.f1224k = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.f1224k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LatestWorkIncomeFragment.this.m20412c(view2);
            }
        });
    }

    /* renamed from: c */
    public /* synthetic */ void m20412c(View view) {
        this.f1219f.m18551a();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20417A();
    }
}
