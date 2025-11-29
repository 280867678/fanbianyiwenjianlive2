package com.blmvl.blvl.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.RechargeResultActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.adapter.BuyMemberAdapter;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.ProductPayBean;
import com.blmvl.blvl.fragment.BuyMemberFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.GraphVerifyCodeDialog;
import p067e.p103c.p104a.p108f.PayWayDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WebViewUtil;

/* loaded from: classes.dex */
public class BuyMemberFragment extends AbsLazyFragment implements BaseListViewAdapter.AbstractC0888a<ProductPayBean> {

    /* renamed from: e */
    public RecyclerView f1129e;

    /* renamed from: f */
    public ProductPayBean f1130f;

    /* renamed from: g */
    public int f1131g;

    /* renamed from: h */
    public Dialog f1132h;

    /* renamed from: i */
    public ArrayList<ProductPayBean> f1133i;

    /* renamed from: j */
    public BuyMemberAdapter f1134j;

    /* renamed from: k */
    public PayWayBean f1135k;

    /* renamed from: com.blmvl.blvl.fragment.BuyMemberFragment$a */
    /* loaded from: classes.dex */
    public class C0745a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ ProductPayBean f1136a;

        /* renamed from: b */
        public final /* synthetic */ String f1137b;

        public C0745a(ProductPayBean productPayBean, String str) {
            this.f1136a = productPayBean;
            this.f1137b = str;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(BuyMemberFragment.this.f1132h);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(BuyMemberFragment.this.f1132h);
            if (i == 666) {
                BuyMemberFragment.this.m20500v();
            } else if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(BuyMemberFragment.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(BuyMemberFragment.this.f1132h);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            DialogUtil.m9459a(BuyMemberFragment.this.f1132h);
            LogUtil.m9407a("BL_VIP_PM_SUBMIT_ORDER", "vv", this.f1136a.getPt(), this.f1137b);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String string = parseObject.getString("pUrl");
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    if (BuyMemberFragment.this.f1131g == 0) {
                        String string2 = parseObject.getString("pay_type");
                        if (!TextUtils.isEmpty(string2)) {
                            if (string2.equals("url") && BuyMemberFragment.this.getContext() != null) {
                                if (BuyMemberFragment.this.getActivity() != null) {
                                    BuyMemberFragment.this.getActivity().finish();
                                }
                                RechargeResultActivity.m20958a(BuyMemberFragment.this.getContext());
                                WebViewUtil.m9087a(BuyMemberFragment.this.getContext(), string);
                            }
                        } else if (BuyMemberFragment.this.getContext() != null) {
                            WebViewUtil.m9087a(BuyMemberFragment.this.getContext(), string);
                        }
                    } else if (BuyMemberFragment.this.f1131g == 1 && BuyMemberFragment.this.getContext() != null) {
                        if (BuyMemberFragment.this.getActivity() != null) {
                            BuyMemberFragment.this.getActivity().finish();
                        }
                        RechargeResultActivity.m20958a(BuyMemberFragment.this.getContext());
                        WebViewActivity.m20642a(BuyMemberFragment.this.getContext(), string);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.BuyMemberFragment$b */
    /* loaded from: classes.dex */
    public class C0746b implements GraphVerifyCodeDialog.AbstractC4132b {
        public C0746b() {
        }

        @Override // p067e.p103c.p104a.p108f.GraphVerifyCodeDialog.AbstractC4132b
        /* renamed from: a */
        public void mo9915a(String str) {
            BuyMemberFragment buyMemberFragment = BuyMemberFragment.this;
            buyMemberFragment.m20505a(buyMemberFragment.f1135k.getCode(), BuyMemberFragment.this.f1130f, str);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.f1131g = getArguments().getInt("key_pay_channel", -1);
                this.f1133i = getArguments().getParcelableArrayList("key_pay_list");
                if (this.f1133i != null && !this.f1133i.isEmpty()) {
                    this.f1129e = (RecyclerView) view.findViewById(R.id.recyclerView);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
                    linearLayoutManager.setOrientation(1);
                    this.f1129e.setLayoutManager(linearLayoutManager);
                    this.f1129e.addItemDecoration(new SpacesItemDecoration(0, DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 15)));
                    this.f1134j = new BuyMemberAdapter();
                    this.f1129e.setAdapter(this.f1134j);
                    this.f1134j.refreshAddItems(this.f1133i);
                    this.f1134j.setOnItemClickListener(this);
                    this.f1132h = DialogUtil.m9458a(getContext());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_member_recharge;
    }

    /* renamed from: v */
    public final void m20500v() {
        DialogUtil.m9457a(getContext(), new GraphVerifyCodeDialog(requireContext(), new C0746b()));
    }

    /* renamed from: a */
    public static BuyMemberFragment m20510a(int i, ArrayList<ProductPayBean> arrayList) {
        BuyMemberFragment buyMemberFragment = new BuyMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_pay_channel", i);
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        buyMemberFragment.setArguments(bundle);
        return buyMemberFragment;
    }

    /* renamed from: a */
    public final void m20505a(String str, ProductPayBean productPayBean, String str2) {
        if (productPayBean != null) {
            DialogUtil.m9457a(getContext(), this.f1132h);
            HttpUtil.m9773a(productPayBean.getId(), productPayBean.getPt(), str, str2, new C0745a(productPayBean, str));
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, ProductPayBean productPayBean, int i) {
        try {
            this.f1130f = this.f1133i.get(i);
            if (this.f1130f == null) {
                ToastUtil.m9102c(getContext(), "請先選擇會員類型～");
                return;
            }
            if (this.f1130f.getPw() != null && !this.f1130f.getPw().isEmpty()) {
                if (getContext() != null) {
                    PayWayDialog j0Var = new PayWayDialog(getContext(), 2, this.f1130f);
                    j0Var.m9908a(new PayWayDialog.AbstractC4137a() { // from class: e.c.a.g.b
                        @Override // p067e.p103c.p104a.p108f.PayWayDialog.AbstractC4137a
                        /* renamed from: a */
                        public final void mo9804a(PayWayBean payWayBean) {
                            BuyMemberFragment.this.m20508a(payWayBean);
                        }
                    });
                    DialogUtil.m9457a(getContext(), j0Var);
                    return;
                }
                return;
            }
            ToastUtil.m9102c(getContext(), getResources().getString(R.string.str_pay_all_not_enable));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20508a(PayWayBean payWayBean) {
        if (payWayBean != null) {
            this.f1135k = payWayBean;
            m20505a(payWayBean.getCode(), this.f1130f, "");
        }
    }
}
