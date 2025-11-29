package com.blmvl.blvl.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.support.p001v4.view.ViewPager;
import android.text.TextUtils;
import android.view.Window;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.CoinPayBean;
import com.blmvl.blvl.bean.CoinRechargeMoreBean;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.fragment.RechargeCoinFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsDialogFragment;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomMagicIndicatorUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class RechargeCoinDialogFragment extends AbsDialogFragment {

    /* renamed from: c */
    public MagicIndicator f1076c;

    /* renamed from: d */
    public ViewPager f1077d;

    /* renamed from: e */
    public List<Fragment> f1078e = new ArrayList();

    /* renamed from: f */
    public List<String> f1079f = new ArrayList();

    /* renamed from: g */
    public CommonPagerAdapter f1080g;

    /* renamed from: h */
    public String f1081h;

    /* renamed from: com.blmvl.blvl.dialog.RechargeCoinDialogFragment$a */
    /* loaded from: classes.dex */
    public class C0732a extends CommonNavigatorAdapter {
        public C0732a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (RechargeCoinDialogFragment.this.f1079f == null) {
                return 0;
            }
            return RechargeCoinDialogFragment.this.f1079f.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: b */
        public float mo8982b(Context context, int i) {
            return 1.0f;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, int i) {
            return CustomMagicIndicatorUtil.m9466a(context, i, RechargeCoinDialogFragment.this.f1079f, RechargeCoinDialogFragment.this.f1077d, 16, RechargeCoinDialogFragment.this.getContext().getResources().getColor(R.color.color_999), RechargeCoinDialogFragment.this.getContext().getResources().getColor(R.color.color_1a));
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            return CustomMagicIndicatorUtil.m9469a(context, RechargeCoinDialogFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    /* renamed from: com.blmvl.blvl.dialog.RechargeCoinDialogFragment$b */
    /* loaded from: classes.dex */
    public class C0733b extends HttpCallback {
        public C0733b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(RechargeCoinDialogFragment.this.getContext(), str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            CoinRechargeMoreBean coinRechargeMoreBean;
            try {
                if (!TextUtils.isEmpty(str) && (coinRechargeMoreBean = (CoinRechargeMoreBean) JSON.parseObject(str, CoinRechargeMoreBean.class)) != null) {
                    RechargeCoinDialogFragment.this.m20570a(coinRechargeMoreBean);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.dialog_coin_recharge;
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (!m20564t()) {
                this.f1081h = getTag();
                m20565r();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        EventBus.m309d().m310c(this);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        try {
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: q */
    public final void m20566q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0732a());
            this.f1076c.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f1076c, this.f1077d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: r */
    public final void m20565r() {
        this.f1076c = (MagicIndicator) this.f1518b.findViewById(R.id.indicator);
        this.f1077d = (ViewPager) this.f1518b.findViewById(R.id.viewPager);
        this.f1080g = new CommonPagerAdapter(getChildFragmentManager());
        this.f1077d.setAdapter(this.f1080g);
        m20563v();
    }

    /* renamed from: t */
    public final boolean m20564t() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, DpUtil.m9101a((Context) Objects.requireNonNull(getContext()), 350));
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }

    /* renamed from: v */
    public final void m20563v() {
        HttpUtil.m9707d(new C0733b());
    }

    /* renamed from: a */
    public final void m20570a(CoinRechargeMoreBean coinRechargeMoreBean) {
        RechargeCoinFragment rechargeCoinFragment;
        if (coinRechargeMoreBean != null) {
            try {
                if (!this.f1078e.isEmpty()) {
                    this.f1078e.clear();
                }
                if (!this.f1079f.isEmpty()) {
                    this.f1079f.clear();
                }
                ArrayList arrayList = new ArrayList();
                List<CoinPayBean> online = coinRechargeMoreBean.getList().getOnline();
                if (online != null && !online.isEmpty()) {
                    for (CoinPayBean coinPayBean : online) {
                        coinPayBean.setViewRenderType(1);
                    }
                    arrayList.addAll(online);
                }
                ArrayList arrayList2 = new ArrayList();
                List<CoinPayBean> agent = coinRechargeMoreBean.getList().getAgent();
                if (agent != null && !agent.isEmpty()) {
                    for (CoinPayBean coinPayBean2 : agent) {
                        coinPayBean2.setViewRenderType(1);
                    }
                    arrayList2.addAll(agent);
                }
                List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
                String desc = coinRechargeMoreBean.getDesc();
                if (paySortList != null && !paySortList.isEmpty()) {
                    for (int i = 0; i < paySortList.size(); i++) {
                        this.f1079f.add(paySortList.get(i).getValue());
                        if (paySortList.get(i).getKey().equals("online")) {
                            rechargeCoinFragment = RechargeCoinFragment.m20339a(0, "coin_video", arrayList, desc, this.f1081h);
                        } else {
                            rechargeCoinFragment = RechargeCoinFragment.m20339a(1, "coin_video", arrayList2, desc, this.f1081h);
                        }
                        this.f1078e.add(rechargeCoinFragment);
                    }
                }
                this.f1080g.m20160a(this.f1078e);
                m20566q();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
