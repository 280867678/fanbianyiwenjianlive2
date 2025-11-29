package com.limit.cache.p342ui.page.vip;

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
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5528g;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment */
/* loaded from: classes.dex */
public final class RechargeMoneyFragment extends BaseFragment {

    /* renamed from: c */
    public static final C6096a f24414c = new C6096a(null);

    /* renamed from: d */
    private View f24415d;

    /* renamed from: e */
    private RechargeMoneyAdapter f24416e;

    /* renamed from: f */
    private String f24417f;

    /* renamed from: g */
    private String f24418g;

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$a */
    /* loaded from: classes.dex */
    public static final class C6096a {
        private C6096a() {
        }

        public /* synthetic */ C6096a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final Fragment m5350a(String str) {
            RechargeMoneyFragment rechargeMoneyFragment = new RechargeMoneyFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            rechargeMoneyFragment.setArguments(bundle);
            return rechargeMoneyFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$b */
    /* loaded from: classes.dex */
    public static final class C6097b extends AbstractC5471c<ListEntity<RechargeMoney>> {
        C6097b(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<RechargeMoney> listEntity) {
            List<RechargeMoney> list = listEntity == null ? null : listEntity.getList();
            if (list == null || list.size() <= 0) {
                return;
            }
            RechargeMoney rechargeMoney = list.get(0);
            if (rechargeMoney != null) {
                rechargeMoney.setChecked(true);
            }
            RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f24416e;
            if (rechargeMoneyAdapter != null) {
                rechargeMoneyAdapter.setNewData(list);
            }
            RechargeMoneyFragment.this.m5354P(0);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.RechargeMoneyFragment$c */
    /* loaded from: classes.dex */
    public static final class C6098c implements TextWatcher {
        C6098c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7261l.m1863e(editable, C6475am.f26134aB);
            if (editable.length() > 0) {
                RechargeMoneyAdapter rechargeMoneyAdapter = RechargeMoneyFragment.this.f24416e;
                Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
                C7261l.m1865c(valueOf);
                int intValue = valueOf.intValue();
                if (intValue > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        RechargeMoneyAdapter rechargeMoneyAdapter2 = RechargeMoneyFragment.this.f24416e;
                        List<RechargeMoney> data = rechargeMoneyAdapter2 == null ? null : rechargeMoneyAdapter2.getData();
                        C7261l.m1865c(data);
                        data.get(i).setChecked(false);
                        if (i2 >= intValue) {
                            break;
                        }
                        i = i2;
                    }
                }
                RechargeMoneyAdapter rechargeMoneyAdapter3 = RechargeMoneyFragment.this.f24416e;
                if (rechargeMoneyAdapter3 == null) {
                    return;
                }
                rechargeMoneyAdapter3.notifyDataSetChanged();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
        }
    }

    /* renamed from: O */
    private final void m5355O() {
        C5482i.m7101b().m7143m(this.f24417f).m2454k(C1477v.m20620g(this)).mo2376d(new C6097b(this.f13549b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public final void m5354P(int i) {
        RechargeMoney item;
        RechargeMoneyAdapter rechargeMoneyAdapter = this.f24416e;
        String str = null;
        Integer valueOf = rechargeMoneyAdapter == null ? null : Integer.valueOf(rechargeMoneyAdapter.getItemCount());
        C7261l.m1865c(valueOf);
        int intValue = valueOf.intValue();
        if (intValue > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f24416e;
                C7261l.m1865c(rechargeMoneyAdapter2);
                rechargeMoneyAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= intValue) {
                    break;
                }
                i2 = i3;
            }
        }
        RechargeMoneyAdapter rechargeMoneyAdapter3 = this.f24416e;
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
        RechargeMoneyAdapter rechargeMoneyAdapter4 = this.f24416e;
        if (rechargeMoneyAdapter4 != null && (item = rechargeMoneyAdapter4.getItem(i)) != null) {
            str = item.getPrice();
        }
        this.f24418g = str;
    }

    /* renamed from: Q */
    private final void m5353Q() {
        InputFilter[] inputFilterArr = {new C5528g()};
        View view = getView();
        View view2 = null;
        ((EditText) (view == null ? null : view.findViewById(R$id.et_money))).setFilters(inputFilterArr);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.et_money);
        }
        ((EditText) view2).addTextChangedListener(new C6098c());
    }

    /* renamed from: R */
    private final void m5352R() {
        View view = this.f24415d;
        C7261l.m1865c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7261l.m1864d(findViewById, "mView!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13549b, 3));
        RechargeMoneyAdapter rechargeMoneyAdapter = new RechargeMoneyAdapter(R.layout.item_recharge_money);
        this.f24416e = rechargeMoneyAdapter;
        recyclerView.setAdapter(rechargeMoneyAdapter);
        RechargeMoneyAdapter rechargeMoneyAdapter2 = this.f24416e;
        if (rechargeMoneyAdapter2 != null) {
            rechargeMoneyAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.l
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                    RechargeMoneyFragment.m5351S(RechargeMoneyFragment.this, baseQuickAdapter, view2, i);
                }
            });
        }
        m5353Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m5351S(RechargeMoneyFragment rechargeMoneyFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(rechargeMoneyFragment, "this$0");
        C7261l.m1863e(baseQuickAdapter, "$noName_0");
        rechargeMoneyFragment.m5354P(i);
    }

    /* renamed from: M */
    public final String m5357M() {
        View view = getView();
        Editable editable = null;
        EditText editText = (EditText) (view == null ? null : view.findViewById(R$id.et_money));
        if (!TextUtils.isEmpty(String.valueOf(editText == null ? null : editText.getText()))) {
            View view2 = getView();
            EditText editText2 = (EditText) (view2 == null ? null : view2.findViewById(R$id.et_money));
            if (editText2 != null) {
                editable = editText2.getText();
            }
            this.f24418g = String.valueOf(editable);
        }
        return this.f24418g;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_recharge_list, viewGroup, false);
        this.f24415d = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        this.f24417f = requireArguments().getString("id");
        m5352R();
        m5355O();
    }
}
