package tencent.p731wp;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.api.model.PayConfig;
import com.qq.ssw.v2.api.model.PayConfigKt;
import com.qq.ssw.v2.api.model.VipType;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import com.youth.banner.Banner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p173eq.ADBanner;
import tencent.p173eq.ADBannerAdapter;
import tencent.p179f0.ContextCompat;
import tencent.p191fc.BaseFragment;
import tencent.p331js.RxJavaPlugins;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.SingleSource;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p762xp.ADRepo;
import tencent.p768y0.FragmentManager;

/* compiled from: RechargeFragmentV2Fragment.kt */
/* renamed from: tencent.wp.x */
/* loaded from: classes.dex */
public final class C6300x extends BaseFragment {

    /* renamed from: m0 */
    public static final /* synthetic */ int f23918m0 = 0;

    /* renamed from: g0 */
    public VipTypeListAdapter f23920g0;

    /* renamed from: h0 */
    public PayConfig f23921h0;

    /* renamed from: i0 */
    public VipType f23922i0;

    /* renamed from: j0 */
    public VipTypeListAdapter.AbstractC6301a f23923j0;

    /* renamed from: l0 */
    public ADBannerAdapter f23925l0;

    /* renamed from: f0 */
    public Map<Integer, View> f23919f0 = new LinkedHashMap();

    /* renamed from: k0 */
    public String f23924k0 = "";

    public C6300x() {
        C5964j.m2154d(C6300x.class.getSimpleName(), "RechargeFragmentV2Fragment::class.java.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.recharge_fragment_v2;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((TextView) m1746c1(R.id.nav_title)).setText("开通 vip ");
        View c1 = m1746c1(R.id.navigation_bar);
        Context M0 = m946M0();
        Object obj = ContextCompat.f8603a;
        c1.setBackgroundColor(M0.getColor(R.color.self_color_000000));
        ((ImageView) m1746c1(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wp.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6300x xVar = C6300x.this;
                int i = C6300x.f23918m0;
                C5964j.m2153e(xVar, "this$0");
                xVar.m950K0().finish();
            }
        });
        this.f23920g0 = new VipTypeListAdapter(m946M0(), new RechargeFragmentV2Fragment(this));
        RecyclerView recyclerView = (RecyclerView) m1746c1(R.id.recharge_items);
        VipTypeListAdapter zVar = this.f23920g0;
        VipType vipType = null;
        if (zVar != null) {
            recyclerView.setAdapter(zVar);
            ((RecyclerView) m1746c1(R.id.recharge_items)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
            boolean z = true;
            ((RecyclerView) m1746c1(R.id.recharge_items)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(12), true, (int) OkHttpUtils.m3769z(12), (int) OkHttpUtils.m3769z(8)));
            ((TextView) m1746c1(R.id.current_selected_pay_item_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.wp.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6300x xVar = C6300x.this;
                    int i = C6300x.f23918m0;
                    C5964j.m2153e(xVar, "this$0");
                    if (xVar.f23922i0 == null) {
                        AnimatorSetCompat.m2317s0("请选择 vip 类型");
                    } else {
                        xVar.m1743f1();
                    }
                }
            });
            Banner banner = (Banner) m1746c1(R.id.recharge_ad);
            ADRepo aVar = ADRepo.f25573a;
            banner.setVisibility(ADRepo.m1216a() == null ? 4 : 0);
            if (ADRepo.m1216a() != null) {
                this.f23925l0 = new ADBannerAdapter(this, null, 2);
                Banner banner2 = (Banner) m1746c1(R.id.recharge_ad);
                if (!(banner2 instanceof Banner)) {
                    banner2 = null;
                }
                if (banner2 != null) {
                    ADBannerAdapter dVar = this.f23925l0;
                    if (dVar != null) {
                        banner2.setAdapter(dVar);
                        banner2.addBannerLifecycleObserver(this);
                    } else {
                        C5964j.m2147k("bannerAdapter");
                        throw null;
                    }
                }
                ADBannerAdapter dVar2 = this.f23925l0;
                if (dVar2 != null) {
                    List<ADModel> a = ADRepo.m1216a();
                    C5964j.m2155c(a);
                    ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(a, 10));
                    for (ADModel aDModel : a) {
                        arrayList.add(new ADBanner(aDModel.getIcon(), aDModel.getHref()));
                    }
                    dVar2.setDatas(arrayList);
                } else {
                    C5964j.m2147k("bannerAdapter");
                    throw null;
                }
            }
            if (this.f23924k0.length() != 0) {
                z = false;
            }
            if (z) {
                AppApiService.C1054a aVar2 = AppApiService.f6004a;
                Objects.requireNonNull(aVar2);
                AppApiService dVar3 = AppApiService.C1054a.f6006b;
                if (dVar3 != null) {
                    CompositeDisposable aVar3 = this.f9200e0;
                    SingleSource c = dVar3.m9675u(AppApiRequestBuilder.f6002a.m9701a()).m3712c(C6290l.f23904a);
                    C5964j.m2154d(c, "fetchPayInfo(\n          …it.data\n                }");
                    aVar3.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.wp.j
                        @Override // tencent.p702vr.AbstractC5960c
                        public final void accept(Object obj2) {
                            C6300x xVar = C6300x.this;
                            PayConfig payConfig = (PayConfig) obj2;
                            int i = C6300x.f23918m0;
                            C5964j.m2153e(xVar, "this$0");
                            VipType fetchDefaultSelectedVipType = payConfig.fetchDefaultSelectedVipType();
                            if (fetchDefaultSelectedVipType == null) {
                                fetchDefaultSelectedVipType = null;
                            } else {
                                fetchDefaultSelectedVipType.setSelected(true);
                            }
                            C5964j.m2154d(payConfig, "it");
                            xVar.m1745d1(payConfig);
                            if (fetchDefaultSelectedVipType != null) {
                                xVar.m1744e1(fetchDefaultSelectedVipType);
                            }
                        }
                    }, C6287i.f23901a));
                    return;
                }
                return;
            }
            PayConfig payConfig = (PayConfig) GsonUtil.m2231a(this.f23924k0, PayConfig.class);
            C5964j.m2154d(payConfig, "payConfig");
            m1745d1(payConfig);
            List<VipType> vipTypes = payConfig.getVipTypes();
            ListIterator<VipType> listIterator = vipTypes.listIterator(vipTypes.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                VipType previous = listIterator.previous();
                if (previous.isSelected()) {
                    vipType = previous;
                    break;
                }
            }
            VipType vipType2 = vipType;
            if (vipType2 != null) {
                m1744e1(vipType2);
                m1743f1();
                return;
            }
            return;
        }
        C5964j.m2147k("vipTypeListAdapter");
        throw null;
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: c0 */
    public void mo919c0(Context context) {
        C5964j.m2153e(context, UContent.f3484Q);
        super.mo919c0(context);
        if (context instanceof VipTypeListAdapter.AbstractC6301a) {
            this.f23923j0 = (VipTypeListAdapter.AbstractC6301a) context;
        }
    }

    /* renamed from: c1 */
    public View m1746c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f23919f0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.f25994P;
        if (view2 == null || (findViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d1 */
    public final void m1745d1(PayConfig payConfig) {
        this.f23921h0 = payConfig;
        VipTypeListAdapter zVar = this.f23920g0;
        if (zVar != null) {
            zVar.m7374a(payConfig.getVipTypes());
        } else {
            C5964j.m2147k("vipTypeListAdapter");
            throw null;
        }
    }

    /* renamed from: e1 */
    public final void m1744e1(VipType vipType) {
        String str;
        this.f23922i0 = vipType;
        VipTypeListAdapter.AbstractC6301a aVar = this.f23923j0;
        if (aVar != null) {
            aVar.mo1742b(vipType);
        }
        VipType vipType2 = this.f23922i0;
        if (vipType2 == null) {
            str = m931U(R.string.default_confirm_pay_item_content);
        } else {
            C5964j.m2155c(vipType2);
            str = C5964j.m2149i("充值 ¥ ", Integer.valueOf(vipType2.getPrice()));
        }
        C5964j.m2154d(str, "if (currentSelectedVipTy…SelectedVipType!!.price}\"");
        ((TextView) m1746c1(R.id.current_selected_pay_item_btn)).setText(str);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        Bundle bundle2 = this.f26013f;
        if (bundle2 != null) {
            String string = bundle2.getString("key_activity_param_1", "");
            C5964j.m2154d(string, "getString(AppConst.KEY_ACTIVITY_PARAM_1, \"\")");
            this.f23924k0 = string;
        }
    }

    /* renamed from: f1 */
    public final void m1743f1() {
        FragmentManager L = m949L();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        PayConfig payConfig = this.f23921h0;
        if (payConfig != null) {
            C5964j.m2155c(payConfig);
            List<BillingWayConfig> thirdAli = payConfig.getThirdAli();
            if (thirdAli != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : thirdAli) {
                    VipType vipType = this.f23922i0;
                    C5964j.m2155c(vipType);
                    if (vipType.getPrice() >= ((BillingWayConfig) obj).getMinPrice()) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    BillingWayConfig billingWayConfig = (BillingWayConfig) it.next();
                    int minPrice = billingWayConfig.getMinPrice();
                    int thirdPayId = billingWayConfig.getThirdPayId();
                    PayConfig payConfig2 = this.f23921h0;
                    C5964j.m2155c(payConfig2);
                    arrayList.add(new BillingWayConfig(minPrice, thirdPayId, payConfig2.getAliPay().getPayWay(), PayConfigKt.getPAY_WAY_ALI()));
                }
            }
            PayConfig payConfig3 = this.f23921h0;
            C5964j.m2155c(payConfig3);
            List<BillingWayConfig> thirdWx = payConfig3.getThirdWx();
            if (thirdWx != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : thirdWx) {
                    VipType vipType2 = this.f23922i0;
                    C5964j.m2155c(vipType2);
                    if (vipType2.getPrice() >= ((BillingWayConfig) obj2).getMinPrice()) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    BillingWayConfig billingWayConfig2 = (BillingWayConfig) it2.next();
                    int minPrice2 = billingWayConfig2.getMinPrice();
                    int thirdPayId2 = billingWayConfig2.getThirdPayId();
                    PayConfig payConfig4 = this.f23921h0;
                    C5964j.m2155c(payConfig4);
                    arrayList.add(new BillingWayConfig(minPrice2, thirdPayId2, payConfig4.getWxPay().getPayWay(), PayConfigKt.getPAY_WAY_WX()));
                }
            }
            PayConfig payConfig5 = this.f23921h0;
            C5964j.m2155c(payConfig5);
            arrayList.add(new BillingWayConfig(0, 0, payConfig5.getCodePay().getPayWay(), PayConfigKt.getPAY_WAY_CODE()));
        }
        C5964j.m2153e(arrayList, "payChannels");
        ChoosePayChannelFragment oVar = new ChoosePayChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("PAY_CHANNELS_KEY", arrayList);
        oVar.m936R0(bundle);
        oVar.m971d1(L, oVar.f26031x);
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23919f0.clear();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: m0 */
    public void mo912m0() {
        this.f23923j0 = null;
        this.f25992D = true;
    }
}
