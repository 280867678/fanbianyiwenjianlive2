package tencent.p316jd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.account.AccountActivity;
import com.qq.ssw.v2.analytics.AnalyticsHandler;
import com.qq.ssw.v2.api.model.PayConfig;
import com.qq.ssw.v2.api.model.VipType;
import com.qq.ssw.v2.invite.BindInviteCodeActivity;
import com.qq.ssw.v2.invite.InviteActivity;
import com.qq.ssw.v2.kefu.KeFuActivity;
import com.qq.ssw.v2.main.view.Menu;
import com.qq.ssw.v2.main.view.VipStatusView;
import com.qq.ssw.v2.recharge.RechargeActivity;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;
import tencent.p063bc.AppApiRequestBuilder;
import tencent.p063bc.AppApiService;
import tencent.p077bq.TimeUtil;
import tencent.p085c2.Glide;
import tencent.p128dd.LoginSuccessEvent;
import tencent.p141dq.GridSpacingItemDecoration;
import tencent.p159ec.InMemoryRepo;
import tencent.p191fc.BaseFragment;
import tencent.p345kb.L;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p562rb.OkHttpUtils;
import tencent.p578rr.SingleSource;
import tencent.p640tr.CompositeDisposable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p686vb.GlideUtil;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p731wp.VipTypeListAdapter;
import tencent.p735wt.C6308c;
import tencent.p735wt.Subscribe;
import tencent.p762xp.AccountRepo;
import tencent.p768y0.ActivityC6903p;
import tencent.p793yp.C7088j;
import tencent.p801z2.RequestOptions;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.jd.s0 */
/* loaded from: classes.dex */
public final class SelfDashboardFragment extends BaseFragment {

    /* renamed from: j0 */
    public static final /* synthetic */ int f11810j0 = 0;

    /* renamed from: f0 */
    public Map<Integer, View> f11811f0 = new LinkedHashMap();

    /* renamed from: g0 */
    public VipTypeListAdapter f11812g0;

    /* renamed from: h0 */
    public PayConfig f11813h0;

    /* renamed from: i0 */
    public VipType f11814i0;

    /* compiled from: SelfDashboardFragment.kt */
    /* renamed from: tencent.jd.s0$a */
    /* loaded from: classes.dex */
    public static final class C2678a {
    }

    public SelfDashboardFragment() {
        C5964j.m2154d(C2678a.class.getSimpleName(), "SelfDashboardFragment.javaClass.simpleName");
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: D0 */
    public void mo95D0(View view, Bundle bundle) {
        C5964j.m2153e(view, "view");
        mo47a1();
        C6308c.m1725b().m1717j(this);
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: Y0 */
    public int mo48Y0() {
        return R.layout.fragment_self_dashboard;
    }

    @Override // tencent.p191fc.BaseFragment
    /* renamed from: a1 */
    public void mo47a1() {
        ((Menu) m7721c1(R.id.selfChangePassword)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                if (AccountRepo.m1206h()) {
                    ActivityC6903p K0 = s0Var.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    s0Var.m926W0(AccountActivity.m11621E(K0, 2));
                }
            }
        });
        ((Menu) m7721c1(R.id.selfMenuShare)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                new C7088j().m971d1(s0Var.m949L(), "guan_wang_dialog");
            }
        });
        ((Menu) m7721c1(R.id.selfGoToBindGiftCard)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                if (AccountRepo.m1206h()) {
                    ActivityC6903p K0 = s0Var.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    s0Var.m926W0(new Intent(K0, BindInviteCodeActivity.class));
                    return;
                }
                AnimatorSetCompat.m2317s0("请登录");
                ActivityC6903p K02 = s0Var.m950K0();
                C5964j.m2154d(K02, "requireActivity()");
                s0Var.m926W0(AccountActivity.m11621E(K02, 1));
            }
        });
        ((Menu) m7721c1(R.id.selfContactKeFu)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                if (AccountRepo.m1206h()) {
                    ActivityC6903p K0 = s0Var.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    C5964j.m2153e(K0, "activity");
                    s0Var.m926W0(new Intent(K0, KeFuActivity.class));
                    return;
                }
                AnimatorSetCompat.m2317s0("请登录后联系客服");
                ActivityC6903p K02 = s0Var.m950K0();
                C5964j.m2154d(K02, "requireActivity()");
                s0Var.m926W0(AccountActivity.m11621E(K02, 1));
            }
        });
        ((TextView) m7721c1(R.id.uiSelfDashboardLoginState)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                if (!AccountRepo.m1206h()) {
                    ActivityC6903p K0 = s0Var.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    s0Var.m926W0(AccountActivity.m11621E(K0, 1));
                }
            }
        });
        ((VipStatusView) m7721c1(R.id.vipStatusView)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                ActivityC6903p K0 = s0Var.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                s0Var.m926W0(RechargeActivity.C0533a.m11362a(K0));
            }
        });
        ((TextView) m7721c1(R.id.change_login_account)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                ActivityC6903p K0 = s0Var.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                s0Var.m926W0(AccountActivity.m11621E(K0, 1));
            }
        });
        ((Menu) m7721c1(R.id.selfChargeBtn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                ActivityC6903p K0 = s0Var.m950K0();
                C5964j.m2154d(K0, "requireActivity()");
                s0Var.m926W0(RechargeActivity.C0533a.m11362a(K0));
            }
        });
        ((ImageView) m7721c1(R.id.img_self_share_app)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                int i = SelfDashboardFragment.f11810j0;
                C5964j.m2153e(s0Var, "this$0");
                String str = InMemoryRepo.m8890a().f8454f;
                C5964j.m2154d(str, "getInstance().inviteBanner");
                if (!(str.length() == 0)) {
                    if (AccountRepo.m1206h()) {
                        ActivityC6903p K0 = s0Var.m950K0();
                        C5964j.m2154d(K0, "requireActivity()");
                        C5964j.m2153e(K0, "activity");
                        s0Var.m926W0(new Intent(K0, InviteActivity.class));
                        return;
                    }
                    AnimatorSetCompat.m2317s0("需要登录才能进行分享");
                    ActivityC6903p K02 = s0Var.m950K0();
                    C5964j.m2154d(K02, "requireActivity()");
                    s0Var.m926W0(AccountActivity.m11621E(K02, 1));
                }
            }
        });
        ((TextView) m7721c1(R.id.change_login_account)).setVisibility(8);
        ((RecyclerView) m7721c1(R.id.recharge_items)).setLayoutManager(new GridLayoutManager(m946M0(), 2));
        this.f11812g0 = new VipTypeListAdapter(m946M0(), new C2680t0(this));
        RecyclerView recyclerView = (RecyclerView) m7721c1(R.id.recharge_items);
        VipTypeListAdapter zVar = this.f11812g0;
        if (zVar != null) {
            recyclerView.setAdapter(zVar);
            ((RecyclerView) m7721c1(R.id.recharge_items)).addItemDecoration(new GridSpacingItemDecoration((int) OkHttpUtils.m3769z(12), true, (int) OkHttpUtils.m3769z(12), (int) OkHttpUtils.m3769z(8)));
            ((TextView) m7721c1(R.id.current_selected_pay_item_btn)).setOnClickListener(new View.OnClickListener() { // from class: tencent.jd.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                    int i = SelfDashboardFragment.f11810j0;
                    C5964j.m2153e(s0Var, "this$0");
                    ActivityC6903p K0 = s0Var.m950K0();
                    C5964j.m2154d(K0, "requireActivity()");
                    PayConfig payConfig = s0Var.f11813h0;
                    String c = payConfig == null ? "" : GsonUtil.m2229c(payConfig);
                    C5964j.m2154d(c, "if (payConfig == null) \"…sonUtil.toJson(payConfig)");
                    C5964j.m2153e(K0, UContent.f3484Q);
                    C5964j.m2153e(c, "payConfig");
                    Intent intent = new Intent(K0, RechargeActivity.class);
                    intent.putExtra("key_activity_param_1", c);
                    s0Var.m926W0(intent);
                }
            });
            CompositeDisposable aVar = this.f9200e0;
            AppApiService.C1054a aVar2 = AppApiService.f6004a;
            Objects.requireNonNull(aVar2);
            AppApiService dVar = AppApiService.C1054a.f6006b;
            C5964j.m2155c(dVar);
            SingleSource c = dVar.m9675u(AppApiRequestBuilder.f6002a.m9701a()).m3712c(C2660j.f11791a);
            C5964j.m2154d(c, "AppApiService.api!!.fetc…    it.data\n            }");
            aVar.mo1729c(aVar2.m9673a(c).m3709f(new AbstractC5960c() { // from class: tencent.jd.h
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    SelfDashboardFragment s0Var = SelfDashboardFragment.this;
                    PayConfig payConfig = (PayConfig) obj;
                    int i = SelfDashboardFragment.f11810j0;
                    C5964j.m2153e(s0Var, "this$0");
                    s0Var.f11813h0 = payConfig;
                    VipType fetchDefaultSelectedVipType = payConfig.fetchDefaultSelectedVipType();
                    if (fetchDefaultSelectedVipType != null) {
                        s0Var.f11814i0 = fetchDefaultSelectedVipType;
                        fetchDefaultSelectedVipType.setSelected(true);
                    }
                    s0Var.m7720d1();
                    PayConfig payConfig2 = s0Var.f11813h0;
                    if (payConfig2 != null) {
                        VipTypeListAdapter zVar2 = s0Var.f11812g0;
                        if (zVar2 != null) {
                            zVar2.m7374a(payConfig2.getVipTypes());
                        } else {
                            C5964j.m2147k("vipTypeListAdapter");
                            throw null;
                        }
                    }
                }
            }, C2670o.f11801a));
            return;
        }
        C5964j.m2147k("vipTypeListAdapter");
        throw null;
    }

    /* renamed from: c1 */
    public View m7721c1(int i) {
        View findViewById;
        Map<Integer, View> map = this.f11811f0;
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
    public final void m7720d1() {
        String str;
        VipType vipType = this.f11814i0;
        if (vipType == null) {
            str = m931U(R.string.default_confirm_pay_item_content);
        } else {
            C5964j.m2155c(vipType);
            str = C5964j.m2149i("充值 ¥ ", Integer.valueOf(vipType.getPrice()));
        }
        C5964j.m2154d(str, "if (currentSelectedVipTy…SelectedVipType!!.price}\"");
        ((TextView) m7721c1(R.id.current_selected_pay_item_btn)).setText(str);
    }

    /* renamed from: e1 */
    public final void m7719e1() {
        String str;
        String str2;
        if (!AccountRepo.m1206h() || AccountRepo.m1210d().m1204j() == null) {
            str = "登录";
        } else {
            str = AccountRepo.m1210d().m1204j().accountName;
            C5964j.m2154d(str, "getInstance().readAccount().accountName");
        }
        ((TextView) m7721c1(R.id.uiSelfDashboardLoginState)).setText(str);
        boolean z = false;
        ((TextView) m7721c1(R.id.change_login_account)).setVisibility(AccountRepo.m1206h() ? 0 : 8);
        int b = AccountRepo.m1210d().m1212b();
        if (b != -1) {
            long currentTimeMillis = b - (System.currentTimeMillis() / ((long) IjkMediaCodecInfo.RANK_MAX));
            Log.d("remainderTimeSeconds", "expiredTime " + b + " remainderTimeSeconds-> " + currentTimeMillis);
            if (currentTimeMillis > 7.884E7d) {
                str2 = "尊贵的永久会员";
            } else {
                String str3 = AbstractApplicationC3661k.f15443b[10];
                TimeUtil eVar = TimeUtil.f6192a;
                str2 = C5964j.m2149i(str3, TimeUtil.m9643a(b));
            }
        } else {
            str2 = "查询失败,请检查网络";
        }
        VipStatusView vipStatusView = (VipStatusView) m7721c1(R.id.vipStatusView);
        boolean i = AccountRepo.m1210d().m1205i();
        Objects.requireNonNull(vipStatusView);
        C5964j.m2153e(str2, "expiredTimeShowContent");
        TextView textView = (TextView) vipStatusView.m11615s(R.id.vipStatusInfo);
        String[] strArr = AbstractApplicationC3661k.f15443b;
        textView.setText(i ? strArr[6] : strArr[7]);
        ((TextView) vipStatusView.m11615s(R.id.vipChargeBtn)).setText(i ? AbstractApplicationC3661k.f15443b[8] : AbstractApplicationC3661k.f15443b[9]);
        ((TextView) vipStatusView.m11615s(R.id.vipStatusTime)).setText(str2);
        if (AccountRepo.m1206h()) {
            ((Menu) m7721c1(R.id.selfChangePassword)).setVisibility(0);
            ((Menu) m7721c1(R.id.selfChangePassword)).setTitle("修改密码");
        } else {
            ((Menu) m7721c1(R.id.selfChangePassword)).setVisibility(8);
        }
        ((TextView) m7721c1(R.id.version_info)).setText("当前版本为：2.0|510");
        String str4 = InMemoryRepo.m8890a().f8454f;
        C5964j.m2154d(str4, "getInstance().inviteBanner");
        if (str4.length() == 0) {
            z = true;
        }
        if (!z) {
            ImageView imageView = (ImageView) m7721c1(R.id.img_self_share_app);
            String str5 = InMemoryRepo.m8890a().f8454f;
            RequestOptions fVar = GlideUtil.f22554a;
            try {
                Glide.m9549e(this).mo8286p(str5).mo436a(GlideUtil.f22557d).m9535G(imageView);
            } catch (Exception e) {
                L.m7373a(e.getMessage());
            }
        }
    }

    @Override // tencent.p191fc.BaseFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        C6308c.m1725b().m1715l(this);
        super.mo39l0();
        this.f11811f0.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRefreshSelfInfoEvent(LoginSuccessEvent bVar) {
        C5964j.m2153e(bVar, "event");
        m7719e1();
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: z0 */
    public void mo37z0() {
        this.f25992D = true;
        AnalyticsHandler.INSTANCE.logScreen("self_dashboard");
        m7719e1();
    }
}
