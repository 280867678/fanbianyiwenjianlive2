package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.WorkIncomeAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.fragment.HottestWorkIncomeFragment;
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
public class HottestWorkIncomeFragment extends AbsLazyFragment implements OnRefreshListener, OnLoadMoreListener {

    /* renamed from: e */
    public RecyclerView f1210e;

    /* renamed from: f */
    public SmartRefreshLayout f1211f;

    /* renamed from: g */
    public WorkIncomeAdapter f1212g;

    /* renamed from: h */
    public boolean f1213h = false;

    /* renamed from: i */
    public int f1214i = 1;

    /* renamed from: j */
    public boolean f1215j = true;

    /* renamed from: k */
    public MultipleStatusLayout f1216k;

    /* renamed from: com.blmvl.blvl.fragment.HottestWorkIncomeFragment$a */
    /* loaded from: classes.dex */
    public class C0760a extends HttpCallback {
        public C0760a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            HottestWorkIncomeFragment.this.m20424v();
            if (HottestWorkIncomeFragment.this.f1212g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.f1216k.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            HottestWorkIncomeFragment.this.m20424v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(HottestWorkIncomeFragment.this.getContext(), str);
            }
            if (HottestWorkIncomeFragment.this.f1212g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.f1216k.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            HottestWorkIncomeFragment.this.m20424v();
            if (HottestWorkIncomeFragment.this.f1212g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.f1216k.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                HottestWorkIncomeFragment.this.m20424v();
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            HottestWorkIncomeFragment.this.m20433D();
                        } else {
                            if (HottestWorkIncomeFragment.this.f1214i == 1) {
                                HottestWorkIncomeFragment.this.f1212g.refreshAddItems(parseArray);
                            } else {
                                HottestWorkIncomeFragment.this.f1212g.addItems(parseArray);
                            }
                            HottestWorkIncomeFragment.m20428c(HottestWorkIncomeFragment.this);
                        }
                    } else {
                        HottestWorkIncomeFragment.this.m20433D();
                    }
                } else {
                    HottestWorkIncomeFragment.this.m20433D();
                }
                if (HottestWorkIncomeFragment.this.f1212g.getItemCount() == 0) {
                    HottestWorkIncomeFragment.this.f1216k.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (HottestWorkIncomeFragment.this.f1212g.getItemCount() == 0) {
                    HottestWorkIncomeFragment.this.f1216k.m20128d();
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m20428c(HottestWorkIncomeFragment hottestWorkIncomeFragment) {
        int i = hottestWorkIncomeFragment.f1214i;
        hottestWorkIncomeFragment.f1214i = i + 1;
        return i;
    }

    public static HottestWorkIncomeFragment newInstance() {
        return new HottestWorkIncomeFragment();
    }

    /* renamed from: A */
    public final void m20434A() {
        if (!this.f1213h) {
            this.f1213h = true;
            this.f1214i = 1;
            this.f1211f.m18522d(true);
            this.f1211f.m18516f(false);
            this.f1215j = true;
            m20423w();
        }
    }

    /* renamed from: D */
    public final void m20433D() {
        this.f1211f.m18522d(false);
        this.f1211f.m18516f(true);
        this.f1215j = false;
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        m20431b(view);
        LogUtil.m9410a("BL_HOTTEST_WORK_INCOME_PAGE");
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b("getHotWorkIncomeList");
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f1211f;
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
    public final void m20424v() {
        this.f1213h = false;
        this.f1211f.m18524d();
        this.f1211f.m18534b();
    }

    /* renamed from: w */
    public final void m20423w() {
        this.f1216k.m20141a();
        HttpUtil.m9689f(this.f1214i, new C0760a());
    }

    /* renamed from: x */
    public final void m20422x() {
        if (!this.f1213h && this.f1215j) {
            this.f1213h = true;
            m20423w();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m20422x();
    }

    /* renamed from: b */
    public final void m20431b(View view) {
        this.f1210e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f1211f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f1211f.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
        this.f1211f.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
        this.f1211f.m18537a((OnRefreshListener) this);
        this.f1211f.m18538a((OnLoadMoreListener) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f1210e.setLayoutManager(linearLayoutManager);
        this.f1212g = new WorkIncomeAdapter();
        this.f1210e.setAdapter(this.f1212g);
        this.f1216k = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.f1216k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HottestWorkIncomeFragment.this.m20429c(view2);
            }
        });
    }

    /* renamed from: c */
    public /* synthetic */ void m20429c(View view) {
        this.f1211f.m18551a();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20434A();
    }
}
