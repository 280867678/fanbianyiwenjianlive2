package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.WithdrawAccountActivity;
import com.blmvl.blvl.adapter.WithdrawAccountAdapter;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.blmvl.blvl.event.DelWithdrawAccountEvent;
import com.blmvl.blvl.event.SelectWithdrawAccountEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.AddWithdrawAccountDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class WithdrawAccountActivity extends AbsActivity implements OnRefreshListener, WithdrawAccountAdapter.AbstractC0716a, BaseListViewAdapter.AbstractC0888a<WithdrawAccountBean> {

    /* renamed from: b */
    public RecyclerView f974b;

    /* renamed from: c */
    public SmartRefreshLayout f975c;

    /* renamed from: d */
    public MultipleStatusLayout f976d;

    /* renamed from: e */
    public WithdrawAccountAdapter f977e;

    /* renamed from: f */
    public boolean f978f = false;

    /* renamed from: g */
    public int f979g;

    /* renamed from: h */
    public Dialog f980h;

    /* renamed from: com.blmvl.blvl.activity.WithdrawAccountActivity$a */
    /* loaded from: classes.dex */
    public class C0707a extends HttpCallback {
        public C0707a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            WithdrawAccountActivity.this.m20638G();
            if (WithdrawAccountActivity.this.f977e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f976d.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            WithdrawAccountActivity.this.m20638G();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WithdrawAccountActivity.this, str);
            }
            if (WithdrawAccountActivity.this.f977e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f976d.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            WithdrawAccountActivity.this.m20638G();
            if (WithdrawAccountActivity.this.f977e.getItemCount() == 0) {
                WithdrawAccountActivity.this.f976d.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List parseArray;
            super.onSuccess(str, str2, z, z2);
            WithdrawAccountActivity.this.m20638G();
            try {
                if (!TextUtils.isEmpty(str) && (parseArray = JSON.parseArray(str, WithdrawAccountBean.class)) != null && !parseArray.isEmpty()) {
                    WithdrawAccountActivity.this.f977e.refreshAddItems(parseArray);
                }
                if (WithdrawAccountActivity.this.f977e.getItemCount() == 0) {
                    WithdrawAccountActivity.this.f976d.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.WithdrawAccountActivity$b */
    /* loaded from: classes.dex */
    public class C0708b implements DialogUtil.AbstractC4244d {

        /* renamed from: a */
        public final /* synthetic */ WithdrawAccountBean f982a;

        /* renamed from: b */
        public final /* synthetic */ int f983b;

        /* renamed from: com.blmvl.blvl.activity.WithdrawAccountActivity$b$a */
        /* loaded from: classes.dex */
        public class C0709a extends HttpCallback {
            public C0709a() {
            }

            @Override // p067e.p103c.p104a.p111i.HttpCallback
            public void onError() {
                super.onError();
                DialogUtil.m9459a(WithdrawAccountActivity.this.f980h);
            }

            @Override // p067e.p103c.p104a.p111i.HttpCallback
            public void onException(int i, String str) {
                super.onException(i, str);
                DialogUtil.m9459a(WithdrawAccountActivity.this.f980h);
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(WithdrawAccountActivity.this, str);
                }
            }

            @Override // p067e.p103c.p104a.p111i.HttpCallback
            public void onNetworkError() {
                super.onNetworkError();
                DialogUtil.m9459a(WithdrawAccountActivity.this.f980h);
            }

            @Override // p067e.p103c.p104a.p111i.HttpCallback
            public void onSuccess(String str, String str2, boolean z, boolean z2) {
                try {
                    DialogUtil.m9459a(WithdrawAccountActivity.this.f980h);
                    if (WithdrawAccountActivity.this.f977e != null) {
                        WithdrawAccountActivity.this.f977e.removeItem(C0708b.this.f983b);
                    }
                    if (WithdrawAccountActivity.this.f977e.getItemCount() == 0) {
                        WithdrawAccountActivity.this.f976d.m20131c();
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        ToastUtil.m9102c(WithdrawAccountActivity.this, str2);
                    }
                    EventBus.m309d().m320a(new DelWithdrawAccountEvent(C0708b.this.f982a));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public C0708b(WithdrawAccountBean withdrawAccountBean, int i) {
            this.f982a = withdrawAccountBean;
            this.f983b = i;
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            WithdrawAccountActivity withdrawAccountActivity = WithdrawAccountActivity.this;
            DialogUtil.m9457a(withdrawAccountActivity, withdrawAccountActivity.f980h);
            HttpUtil.m9708d(this.f982a.getId(), new C0709a());
        }
    }

    /* renamed from: G */
    public final void m20638G() {
        this.f978f = false;
        this.f975c.m18524d();
        DialogUtil.m9459a(this.f980h);
    }

    /* renamed from: N */
    public final void m20637N() {
        this.f974b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f975c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f975c.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f975c.m18537a(this);
        this.f976d = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f976d.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WithdrawAccountActivity.this.m20633a(view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f974b.setLayoutManager(linearLayoutManager);
        this.f977e = new WithdrawAccountAdapter(this.f979g, this);
        this.f977e.setOnItemClickListener(this);
        this.f974b.setAdapter(this.f977e);
        this.f975c.m18551a();
        this.f980h = DialogUtil.m9458a(this);
    }

    /* renamed from: Q */
    public final void m20636Q() {
        this.f976d.m20141a();
        DialogUtil.m9457a(this, this.f980h);
        HttpUtil.m9638y(new C0707a());
    }

    /* renamed from: R */
    public final void m20635R() {
        if (!this.f978f) {
            this.f978f = true;
            m20636Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        try {
            AddWithdrawAccountDialog xVar = new AddWithdrawAccountDialog(this);
            xVar.m9815a(new AddWithdrawAccountDialog.AbstractC4173b() { // from class: e.c.a.c.r2
                @Override // p067e.p103c.p104a.p108f.AddWithdrawAccountDialog.AbstractC4173b
                public final void onComplete() {
                    WithdrawAccountActivity.this.m20635R();
                }
            });
            DialogUtil.m9457a(this, xVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_withdraw_account;
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20635R();
    }

    /* renamed from: a */
    public static void m20634a(Context context, int i) {
        Intent intent = new Intent(context, WithdrawAccountActivity.class);
        intent.putExtra("accountID", i);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        this.f979g = getIntent().getIntExtra("accountID", -1);
        m20637N();
        m21291d(getString(R.string.str_withdraw_account));
        m21292c(getString(R.string.str_add));
        LogUtil.m9410a("BL_WITHDRAW_ACCOUNT_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20633a(View view) {
        this.f975c.m18551a();
    }

    @Override // com.blmvl.blvl.adapter.WithdrawAccountAdapter.AbstractC0716a
    /* renamed from: a */
    public void mo20585a(WithdrawAccountBean withdrawAccountBean, int i) {
        DialogUtil.m9455a(this, CustomWordUtil.m9463a((int) R.string.withdraw_account_delete), new C0708b(withdrawAccountBean, i));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, WithdrawAccountBean withdrawAccountBean, int i) {
        EventBus.m309d().m320a(new SelectWithdrawAccountEvent(withdrawAccountBean));
        finish();
    }
}
