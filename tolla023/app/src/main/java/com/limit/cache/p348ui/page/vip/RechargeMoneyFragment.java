package com.limit.cache.p348ui.page.vip;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.R$id;
import com.limit.cache.adapter.RechargeMoneyAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.RechargeMoney;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5669l;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment */
/* loaded from: classes.dex */
public final class RechargeMoneyFragment extends BaseFragment {

    /* renamed from: c */
    public static final C6436a f25159c = new C6436a(null);

    /* renamed from: d */
    private View f25160d;

    /* renamed from: e */
    private RechargeMoneyAdapter f25161e;

    /* renamed from: f */
    private String f25162f;

    /* renamed from: g */
    private String f25163g;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$a */
    /* loaded from: classes.dex */
    public static final class C6436a {
        private C6436a() {
        }

        public /* synthetic */ C6436a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final Fragment m5481a(String str) {
            RechargeMoneyFragment rechargeMoneyFragment = new RechargeMoneyFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            rechargeMoneyFragment.setArguments(bundle);
            return rechargeMoneyFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$b */
    /* loaded from: classes.dex */
    public static final class C6437b extends AbstractC5583c<ListEntity<RechargeMoney>> {
        C6437b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<RechargeMoney> listEntity) {
            List<RechargeMoney> list = listEntity == null ? null : listEntity.getList();
            if (list == null || list.size() <= 0) {
                return;
            }
            RechargeMoney rechargeMoney = list.get(0);
            if (rechargeMoney != null) {
                rechargeMoney.setChecked(true);
            }
            RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f25161e;
            if (rechargeMoneyAdapter != null) {
                rechargeMoneyAdapter.setNewData(list);
            }
            RechargeMoneyFragment.this.m5485U(0);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$c */
    /* loaded from: classes.dex */
    public static final class C6438c implements TextWatcher {
        C6438c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
            if (editable.length() > 0) {
                RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f25161e;
                Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
                C7603l.m1982c(valueOf);
                int intValue = valueOf.intValue();
                if (intValue > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        RechargeMoneyAdapter rechargeMoneyAdapter2 = RechargeMoneyFragment.this.f25161e;
                        List<RechargeMoney> data = rechargeMoneyAdapter2 == null ? null : rechargeMoneyAdapter2.getData();
                        C7603l.m1982c(data);
                        data.get(i).setChecked(false);
                        if (i2 >= intValue) {
                            break;
                        }
                        i = i2;
                    }
                }
                RechargeMoneyAdapter rechargeMoneyAdapter3 = RechargeMoneyFragment.this.f25161e;
                if (rechargeMoneyAdapter3 == null) {
                    return;
                }
                rechargeMoneyAdapter3.notifyDataSetChanged();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
        }
    }

    /* renamed from: T */
    private final void m5486T() {
        C5594i.m7839b().m7886m(this.f25162f).m2583k(C1493w.m21633g(this)).mo2505d(new C6437b(this.f13691b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public final void m5485U(int i) {
        RechargeMoney item;
        RechargeMoneyAdapter rechargeMoneyAdapter = this.f25161e;
        String str = null;
        Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
        C7603l.m1982c(valueOf);
        int intValue = valueOf.intValue();
        if (intValue > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f25161e;
                C7603l.m1982c(rechargeMoneyAdapter2);
                rechargeMoneyAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= intValue) {
                    break;
                }
                i2 = i3;
            }
        }
        RechargeMoneyAdapter rechargeMoneyAdapter3 = this.f25161e;
        if (rechargeMoneyAdapter3 != null) {
            rechargeMoneyAdapter3.notifyDataSetChanged();
        }
        View view = getView();
        if (!TextUtils.isEmpty(((EditText) (view == null ? null : view.findViewById(R$id.et_money))).getText())) {
            View view2 = getView();
            ((EditText) (view2 == null ? null : view2.findViewById(R$id.et_money))).setText("");
            View view3 = getView();
            ((EditText) (view3 == null ? null : view3.findViewById(R$id.et_money))).clearFocus();
        }
        RechargeMoneyAdapter rechargeMoneyAdapter4 = this.f25161e;
        if (rechargeMoneyAdapter4 != null && (item = rechargeMoneyAdapter4.getItem(i)) != null) {
            str = item.getPrice();
        }
        this.f25163g = str;
    }

    /* renamed from: V */
    private final void m5484V() {
        InputFilter[] inputFilterArr = {new C5669l()};
        View view = getView();
        View view2 = null;
        ((EditText) (view == null ? null : view.findViewById(R$id.et_money))).setFilters(inputFilterArr);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.et_money);
        }
        ((EditText) view2).addTextChangedListener(new C6438c());
    }

    /* renamed from: W */
    private final void m5483W() {
        View view = this.f25160d;
        C7603l.m1982c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13691b, 3));
        RechargeMoneyAdapter rechargeMoneyAdapter = new RechargeMoneyAdapter(R.layout.item_recharge_money);
        this.f25161e = rechargeMoneyAdapter;
        recyclerView.setAdapter(rechargeMoneyAdapter);
        RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f25161e;
        if (rechargeMoneyAdapter2 != null) {
            rechargeMoneyAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.m
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                    RechargeMoneyFragment.m5482X(RechargeMoneyFragment.this, baseQuickAdapter, view2, i);
                }
            });
        }
        m5484V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m5482X(RechargeMoneyFragment rechargeMoneyFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(rechargeMoneyFragment, "this$0");
        C7603l.m1980e(baseQuickAdapter, "$noName_0");
        rechargeMoneyFragment.m5485U(i);
    }

    /* renamed from: Q */
    public final String m5488Q() {
        View view = getView();
        Editable editable = null;
        EditText editText = (EditText) (view == null ? null : view.findViewById(R$id.et_money));
        if (!TextUtils.isEmpty(String.valueOf(editText == null ? null : editText.getText()))) {
            View view2 = getView();
            EditText editText2 = (EditText) (view2 == null ? null : view2.findViewById(R$id.et_money));
            if (editText2 != null) {
                editable = editText2.getText();
            }
            this.f25163g = String.valueOf(editable);
        }
        return this.f25163g;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_recharge_list, viewGroup, false);
        this.f25160d = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        this.f25162f = requireArguments().getString("id");
        m5483W();
        m5486T();
    }
}
