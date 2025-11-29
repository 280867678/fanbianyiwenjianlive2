package com.blmvl.blvl.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.RechargeResultActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.adapter.RechargeCoinAdapter;
import com.blmvl.blvl.bean.CoinPayBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.RechargeCoinHintBean;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.fragment.RechargeCoinFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import java.util.ArrayList;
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
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class RechargeCoinFragment extends AbsLazyFragment implements BaseListViewAdapter.AbstractC0888a {

    /* renamed from: e */
    public RecyclerView f1322e;

    /* renamed from: f */
    public RechargeCoinAdapter f1323f;

    /* renamed from: g */
    public int f1324g;

    /* renamed from: h */
    public String f1325h;

    /* renamed from: i */
    public Dialog f1326i;

    /* renamed from: j */
    public ArrayList<CoinPayBean> f1327j;

    /* renamed from: k */
    public CoinPayBean f1328k;

    /* renamed from: l */
    public String f1329l;

    /* renamed from: m */
    public PayWayBean f1330m;

    /* renamed from: com.blmvl.blvl.fragment.RechargeCoinFragment$a */
    /* loaded from: classes.dex */
    public class C0771a extends GridLayoutManager.SpanSizeLookup {
        public C0771a() {
        }

        @Override // android.support.p004v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return RechargeCoinFragment.this.f1323f.getItemViewType(i) == 1 ? 1 : 3;
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.RechargeCoinFragment$b */
    /* loaded from: classes.dex */
    public class C0772b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ CoinPayBean f1332a;

        /* renamed from: b */
        public final /* synthetic */ String f1333b;

        public C0772b(CoinPayBean coinPayBean, String str) {
            this.f1332a = coinPayBean;
            this.f1333b = str;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(RechargeCoinFragment.this.f1326i);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            DialogUtil.m9459a(RechargeCoinFragment.this.f1326i);
            if (i == 666) {
                RechargeCoinFragment.this.m20327v();
            } else if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(RechargeCoinFragment.this.getContext(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(RechargeCoinFragment.this.f1326i);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(RechargeCoinFragment.this.f1326i);
                LogUtil.m9407a("BL_COIN_PM_SUBMIT_ORDER", RechargeCoinFragment.this.f1325h, this.f1332a.getPt(), this.f1333b);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String string = parseObject.getString("pUrl");
                    if (RechargeCoinFragment.this.f1324g == 0) {
                        String string2 = parseObject.getString("pay_type");
                        if (!TextUtils.isEmpty(string2)) {
                            if (string2.equals("url") && RechargeCoinFragment.this.getContext() != null) {
                                if (!RechargeCoinFragment.this.f1325h.equals("coin_video")) {
                                    if (RechargeCoinFragment.this.getActivity() != null) {
                                        RechargeCoinFragment.this.getActivity().finish();
                                    }
                                    RechargeResultActivity.m20958a(RechargeCoinFragment.this.getContext());
                                } else if (!TextUtils.isEmpty(RechargeCoinFragment.this.f1329l)) {
                                    EventBus.m309d().m320a(new PayJumpEvent(RechargeCoinFragment.this.f1329l));
                                }
                                WebViewUtil.m9087a(RechargeCoinFragment.this.getContext(), string);
                            }
                        } else if (RechargeCoinFragment.this.getContext() != null) {
                            WebViewUtil.m9087a(RechargeCoinFragment.this.getContext(), string);
                            if (RechargeCoinFragment.this.f1325h.equals("coin_video") && !TextUtils.isEmpty(RechargeCoinFragment.this.f1329l)) {
                                EventBus.m309d().m320a(new PayJumpEvent(RechargeCoinFragment.this.f1329l));
                            }
                        }
                    } else if (RechargeCoinFragment.this.f1324g == 1 && RechargeCoinFragment.this.getContext() != null) {
                        if (!RechargeCoinFragment.this.f1325h.equals("coin_video")) {
                            if (RechargeCoinFragment.this.getActivity() != null) {
                                RechargeCoinFragment.this.getActivity().finish();
                            }
                            RechargeResultActivity.m20958a(RechargeCoinFragment.this.getContext());
                        } else if (!TextUtils.isEmpty(RechargeCoinFragment.this.f1329l)) {
                            EventBus.m309d().m320a(new PayJumpEvent(RechargeCoinFragment.this.f1329l));
                        }
                        WebViewActivity.m20642a(RechargeCoinFragment.this.getContext(), string);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.RechargeCoinFragment$c */
    /* loaded from: classes.dex */
    public class C0773c implements GraphVerifyCodeDialog.AbstractC4132b {
        public C0773c() {
        }

        @Override // p067e.p103c.p104a.p108f.GraphVerifyCodeDialog.AbstractC4132b
        /* renamed from: a */
        public void mo9915a(String str) {
            RechargeCoinFragment rechargeCoinFragment = RechargeCoinFragment.this;
            rechargeCoinFragment.m20335a(rechargeCoinFragment.f1330m.getCode(), RechargeCoinFragment.this.f1328k, str);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.f1324g = getArguments().getInt("key_pay_channel", -1);
                this.f1325h = getArguments().getString("key_pay_from", "");
                this.f1327j = getArguments().getParcelableArrayList("key_pay_list");
                this.f1329l = getArguments().getString("key_video_id");
                String string = getArguments().getString("key_desc");
                this.f1326i = DialogUtil.m9458a(getContext());
                this.f1322e = (RecyclerView) view.findViewById(R.id.recyclerView);
                this.f1322e.setHasFixedSize(true);
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
                this.f1322e.setLayoutManager(gridLayoutManager);
                this.f1322e.addItemDecoration(new GridSpacingItemDecoration(3, DpUtil.m9101a(getContext(), 10), true, true, true));
                this.f1323f = new RechargeCoinAdapter();
                this.f1323f.setOnItemClickListener(this);
                this.f1322e.setAdapter(this.f1323f);
                gridLayoutManager.setSpanSizeLookup(new C0771a());
                if (this.f1327j != null && !this.f1327j.isEmpty()) {
                    this.f1323f.refreshAddItems(this.f1327j);
                    if (!TextUtils.isEmpty(string)) {
                        RechargeCoinHintBean rechargeCoinHintBean = new RechargeCoinHintBean();
                        rechargeCoinHintBean.setViewRenderType(2);
                        rechargeCoinHintBean.setContent(string);
                        this.f1323f.addItem(rechargeCoinHintBean);
                    }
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
        return R.layout.fragment_coin_recharge;
    }

    /* renamed from: v */
    public final void m20327v() {
        DialogUtil.m9457a(getContext(), new GraphVerifyCodeDialog(requireContext(), new C0773c()));
    }

    /* renamed from: a */
    public static RechargeCoinFragment m20339a(int i, String str, ArrayList<CoinPayBean> arrayList, String str2, String str3) {
        RechargeCoinFragment rechargeCoinFragment = new RechargeCoinFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_pay_channel", i);
        bundle.putString("key_pay_from", str);
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        bundle.putString("key_desc", str2);
        bundle.putString("key_video_id", str3);
        rechargeCoinFragment.setArguments(bundle);
        return rechargeCoinFragment;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
    /* renamed from: a */
    public void mo9802a(View view, Object obj, int i) {
        try {
            if (obj instanceof CoinPayBean) {
                this.f1328k = (CoinPayBean) obj;
                if (this.f1328k.getPw().isEmpty()) {
                    ToastUtil.m9102c(getContext(), getResources().getString(R.string.str_pay_all_not_enable));
                } else if (getContext() != null) {
                    PayWayDialog j0Var = new PayWayDialog(getContext(), 1, this.f1328k);
                    j0Var.m9908a(new PayWayDialog.AbstractC4137a() { // from class: e.c.a.g.u
                        @Override // p067e.p103c.p104a.p108f.PayWayDialog.AbstractC4137a
                        /* renamed from: a */
                        public final void mo9804a(PayWayBean payWayBean) {
                            RechargeCoinFragment.this.m20338a(payWayBean);
                        }
                    });
                    DialogUtil.m9457a(getContext(), j0Var);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20338a(PayWayBean payWayBean) {
        if (payWayBean != null) {
            this.f1330m = payWayBean;
            m20335a(payWayBean.getCode(), this.f1328k, "");
        }
    }

    /* renamed from: a */
    public final void m20335a(String str, CoinPayBean coinPayBean, String str2) {
        try {
            DialogUtil.m9457a(getContext(), this.f1326i);
            HttpUtil.m9773a(coinPayBean.getId(), coinPayBean.getPt(), str, str2, new C0772b(coinPayBean, str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
