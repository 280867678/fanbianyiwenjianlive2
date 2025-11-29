package com.limit.cache.p343ui.page.vip;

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
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5502g;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment */
/* loaded from: classes.dex */
public final class RechargeMoneyFragment extends BaseFragment {

    /* renamed from: c */
    public static final C6069a f22262c = new C6069a(null);

    /* renamed from: d */
    private View f22263d;

    /* renamed from: e */
    private RechargeMoneyAdapter f22264e;

    /* renamed from: f */
    private String f22265f;

    /* renamed from: g */
    private String f22266g;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$a */
    /* loaded from: classes.dex */
    public static final class C6069a {
        private C6069a() {
        }

        public /* synthetic */ C6069a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final Fragment mo21750a(String str) {
            RechargeMoneyFragment rechargeMoneyFragment = new RechargeMoneyFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            rechargeMoneyFragment.setArguments(bundle);
            return rechargeMoneyFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$b */
    /* loaded from: classes.dex */
    public static final class C6070b extends AbstractC5445c<ListEntity<RechargeMoney>> {
        C6070b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<RechargeMoney> listEntity) {
            List<RechargeMoney> list = listEntity == null ? null : listEntity.getList();
            if (list == null || list.size() <= 0) {
                return;
            }
            RechargeMoney rechargeMoney = list.get(0);
            if (rechargeMoney != null) {
                rechargeMoney.setChecked(true);
            }
            RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f22264e;
            if (rechargeMoneyAdapter != null) {
                rechargeMoneyAdapter.setNewData(list);
            }
            RechargeMoneyFragment.this.m26579P(0);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$c */
    /* loaded from: classes.dex */
    public static final class C6071c implements TextWatcher {
        C6071c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7234l.m30617e(editable, C6448am.f23973aB);
            if (editable.length() > 0) {
                RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f22264e;
                Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
                C7234l.m30615c(valueOf);
                int intValue = valueOf.intValue();
                if (intValue > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        RechargeMoneyAdapter rechargeMoneyAdapter2 = RechargeMoneyFragment.this.f22264e;
                        List<RechargeMoney> data = rechargeMoneyAdapter2 == null ? null : rechargeMoneyAdapter2.getData();
                        C7234l.m30615c(data);
                        data.get(i).setChecked(false);
                        if (i2 >= intValue) {
                            break;
                        }
                        i = i2;
                    }
                }
                RechargeMoneyAdapter rechargeMoneyAdapter3 = RechargeMoneyFragment.this.f22264e;
                if (rechargeMoneyAdapter3 == null) {
                    return;
                }
                rechargeMoneyAdapter3.notifyDataSetChanged();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7234l.m30617e(charSequence, C6448am.f23973aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7234l.m30617e(charSequence, C6448am.f23973aB);
        }
    }

    /* renamed from: O */
    private final void m26578O() {
        C5456i.m24297b().mo21048m(this.f22265f).mo24599k(C1459v.m7425g(this)).mo24598d(new C6070b(this.f13543b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public final void m26579P(int i) {
        RechargeMoney item;
        RechargeMoneyAdapter rechargeMoneyAdapter = this.f22264e;
        String str = null;
        Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
        C7234l.m30615c(valueOf);
        int intValue = valueOf.intValue();
        if (intValue > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f22264e;
                C7234l.m30615c(rechargeMoneyAdapter2);
                rechargeMoneyAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= intValue) {
                    break;
                }
                i2 = i3;
            }
        }
        RechargeMoneyAdapter rechargeMoneyAdapter3 = this.f22264e;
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
        RechargeMoneyAdapter rechargeMoneyAdapter4 = this.f22264e;
        if (rechargeMoneyAdapter4 != null && (item = rechargeMoneyAdapter4.getItem(i)) != null) {
            str = item.getPrice();
        }
        this.f22266g = str;
    }

    /* renamed from: Q */
    private final void m26580Q() {
        InputFilter[] inputFilterArr = {new C5502g()};
        View view = getView();
        View view2 = null;
        ((EditText) (view == null ? null : view.findViewById(R$id.et_money))).setFilters(inputFilterArr);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.et_money);
        }
        ((EditText) view2).addTextChangedListener(new C6071c());
    }

    /* renamed from: R */
    private final void m26581R() {
        View view = this.f22263d;
        C7234l.m30615c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7234l.m30616d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13543b, 3));
        RechargeMoneyAdapter rechargeMoneyAdapter = new RechargeMoneyAdapter(R.layout.item_recharge_money);
        this.f22264e = rechargeMoneyAdapter;
        recyclerView.setAdapter(rechargeMoneyAdapter);
        RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f22264e;
        if (rechargeMoneyAdapter2 != null) {
            rechargeMoneyAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.l
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                    RechargeMoneyFragment.m26582S(RechargeMoneyFragment.this, baseQuickAdapter, view2, i);
                }
            });
        }
        m26580Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m26582S(RechargeMoneyFragment rechargeMoneyFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(rechargeMoneyFragment, "this$0");
        C7234l.m30617e(baseQuickAdapter, "$noName_0");
        rechargeMoneyFragment.m26579P(i);
    }

    /* renamed from: M */
    public final String mo21749M() {
        View view = getView();
        Editable editable = null;
        EditText editText = (EditText) (view == null ? null : view.findViewById(R$id.et_money));
        if (!TextUtils.isEmpty(String.valueOf(editText == null ? null : editText.getText()))) {
            View view2 = getView();
            EditText editText2 = (EditText) (view2 == null ? null : view2.findViewById(R$id.et_money));
            if (editText2 != null) {
                editable = editText2.getText();
            }
            this.f22266g = String.valueOf(editable);
        }
        return this.f22266g;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_recharge_list, viewGroup, false);
        this.f22263d = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        this.f22265f = requireArguments().getString("id");
        m26581R();
        m26578O();
    }
}
