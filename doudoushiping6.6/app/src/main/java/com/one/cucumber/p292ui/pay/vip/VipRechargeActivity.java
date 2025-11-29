package com.one.cucumber.p292ui.pay.vip;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3607a;
import com.google.gson.Gson;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.ListFragmentPagerAdapter;
import com.one.cucumber.adapter.VipRechargeChannelAdapter;
import com.one.cucumber.adapter.VipRightsAdapter;
import com.one.cucumber.agent.agencyPayment.AgencyRechargeFeedbackActivity;
import com.one.cucumber.base.BaseCommonActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.PayTypeBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VipMembershipPackageBean;
import com.one.cucumber.entity.VipPackageBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p277b.DialogC8838b;
import com.one.cucumber.p277b.DialogC8839c;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.pay.core.C10001a;
import com.one.cucumber.p292ui.pay.core.C10016b;
import com.one.cucumber.p292ui.pay.core.PayChannel;
import com.one.cucumber.p292ui.pay.core.PaymentInfo;
import com.one.cucumber.p292ui.pay.vip.fragment.VipCardFragment;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.vip.UserConsumptionRecordActivity;
import com.one.cucumber.p292ui.vip.VipChooseOrderActivity;
import com.one.cucumber.p292ui.vip.VipRcgActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10636aq;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.umeng.socialize.net.dplus.C16398a;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.one.cucumber.ui.pay.vip.VipRechargeActivity */
/* loaded from: classes4.dex */
public class VipRechargeActivity extends BaseCommonActivity implements VipCardFragment.AbstractC10059a {

    /* renamed from: a */
    private static final boolean f33724a = true;

    /* renamed from: b */
    private LinearLayout f33725b;

    /* renamed from: c */
    private CircleImageView f33726c;

    /* renamed from: d */
    private TextView f33727d;

    /* renamed from: e */
    private TextView f33728e;

    /* renamed from: f */
    private TextView f33729f;

    /* renamed from: g */
    private TextView f33730g;

    /* renamed from: h */
    private ImageView f33731h;

    /* renamed from: k */
    private boolean f33734k;

    /* renamed from: m */
    private DialogC8839c f33736m;

    /* renamed from: o */
    private FrameLayout f33738o;

    /* renamed from: p */
    private ViewPager f33739p;

    /* renamed from: r */
    private ListFragmentPagerAdapter<VipCardFragment> f33741r;

    /* renamed from: s */
    private List<VipMembershipPackageBean> f33742s;

    /* renamed from: t */
    private VipMembershipPackageBean f33743t;

    /* renamed from: i */
    private boolean f33732i = false;

    /* renamed from: j */
    private int f33733j = 0;

    /* renamed from: l */
    private VipRechargeChannelAdapter f33735l = new VipRechargeChannelAdapter();

    /* renamed from: n */
    private ArrayList<PayTypeBean> f33737n = new ArrayList<>();

    /* renamed from: q */
    private List<VipCardFragment> f33740q = new ArrayList();

    /* renamed from: a */
    public static void m38389a(Context context) {
        Intent intent = new Intent(context, VipRechargeActivity.class);
        intent.addFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected int mo38011a() {
        return C8607R.C8611layout.acivity_vip_recharge;
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38006a(@AbstractC0209ag Bundle bundle) {
        super.mo38006a(bundle);
        m41517m();
        C8967c.m41225a(C8987b.C8999d.C9000a.C9013g.C9014a.f29705a);
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: b */
    protected void mo38003b() {
        this.f33725b = (LinearLayout) findViewById(C8607R.C8610id.layout_loading);
        this.f33739p = (ViewPager) findViewById(C8607R.C8610id.view_pager);
        this.f33730g = (TextView) findViewById(C8607R.C8610id.tv_query_order);
        this.f33726c = (CircleImageView) findViewById(C8607R.C8610id.iv_avatar);
        this.f33727d = (TextView) findViewById(C8607R.C8610id.tv_nick_name);
        this.f33728e = (TextView) findViewById(C8607R.C8610id.tv_vip_info);
        this.f33729f = (TextView) findViewById(C8607R.C8610id.tv_tips);
        this.f33731h = (ImageView) findViewById(C8607R.C8610id.iv_vip);
        this.f33738o = (FrameLayout) findViewById(C8607R.C8610id.layout_container);
        this.f33741r = new ListFragmentPagerAdapter<>(getSupportFragmentManager());
        this.f33739p.setPageMargin(getResources().getDimensionPixelOffset(C8607R.dimen.dp_20));
        this.f33739p.setAdapter(this.f33741r);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_vip_rights);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.1

            /* renamed from: b */
            private final int f33745b;

            {
                this.f33745b = VipRechargeActivity.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_18);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.top = this.f33745b;
            }
        });
        recyclerView.setAdapter(new VipRightsAdapter());
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: c */
    protected void mo38320c() {
        m41529a(C8607R.C8610id.btn_back, C8607R.C8610id.btn_detailed, C8607R.C8610id.btn_query_order, C8607R.C8610id.btn_recharge_help, C8607R.C8610id.btn_recharge_feedback, C8607R.C8610id.layout_user_info);
        this.f33735l.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.12
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                VipRechargeActivity vipRechargeActivity = VipRechargeActivity.this;
                vipRechargeActivity.m41526b(vipRechargeActivity.f33736m);
                C8967c.m41225a(C8987b.C8999d.C9000a.C9013g.C9014a.f29708d);
                VipRechargeActivity vipRechargeActivity2 = VipRechargeActivity.this;
                vipRechargeActivity2.m38388a(vipRechargeActivity2.f33735l.mo40616b(i));
            }
        });
        this.f33739p.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.13
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
            }
        });
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: d */
    protected void mo37999d() {
        m38351q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38387a(C10633an.m36595a().m36558l());
        m38348t();
        m38347u();
    }

    @Override // com.one.cucumber.base.BaseCommonActivity
    /* renamed from: a */
    protected void mo38328a(View view) {
        super.mo38328a(view);
        int id = view.getId();
        if (id == C8607R.C8610id.btn_back) {
            finish();
        } else if (id == C8607R.C8610id.btn_recharge_help) {
            C8932e.m41311a("我的", "VIP", "充值帮助");
            C3607a.m59693a(VipRcgActivity.class);
        } else if (C10537c.m36867b(this)) {
            if (id == C8607R.C8610id.btn_recharge_feedback) {
                m38354n();
                C8967c.m41225a(C8987b.C8999d.C9000a.C9013g.C9014a.f29707c);
            } else if (id == C8607R.C8610id.btn_detailed) {
                C8932e.m41311a("我的", "VIP", "充值记录");
                if (C10537c.m36867b(this)) {
                    UserConsumptionRecordActivity.m36812a(this, 1);
                    C8967c.m41225a(C8987b.C8999d.C9000a.C9013g.C9014a.f29706b);
                }
            } else if (id == C8607R.C8610id.btn_query_order) {
                m38353o();
            }
        }
    }

    /* renamed from: n */
    private void m38354n() {
        m41537a(DialogC8839c.m41552a(this, Arrays.asList(getResources().getStringArray(C8607R.array.order_feedback_type)), new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.14
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                if (i == 0) {
                    C8932e.m41311a("我的", "VIP", "充值反馈");
                }
                AgencyRechargeFeedbackActivity.startActivity(VipRechargeActivity.this, 1, i + 1);
            }
        }));
    }

    /* renamed from: o */
    private void m38353o() {
        ArrayList arrayList = new ArrayList();
        if (this.f33734k) {
            arrayList.add(Html.fromHtml(getString(C8607R.string.f_red_tips, new Object[]{getString(C8607R.string.official_custom_service_order), getString(C8607R.string.you_have_incomplete_order)})));
        } else {
            arrayList.add(getString(C8607R.string.official_custom_service_order));
        }
        arrayList.add(getString(C8607R.string.other_order));
        m41537a(DialogC8839c.m41552a(this, arrayList, new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.15
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                if (i == 0) {
                    VipRechargeActivity.this.m38352p();
                } else {
                    VipChooseOrderActivity.m36809a(VipRechargeActivity.this, false, 1);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m38352p() {
        m41522f();
        C10001a.m38465a().m38463a(this, 1, new C10001a.AbstractC10012a() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.16
            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38223a() {
                VipRechargeActivity.this.m41521g();
            }

            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10012a
            /* renamed from: a */
            public void mo38222a(String str) {
                VipRechargeActivity.this.m41521g();
                VipRechargeActivity.this.m41532a(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38387a(UserInfoBean userInfoBean) {
        if (userInfoBean == null || userInfoBean.getUserCls() != 2) {
            this.f33726c.setImageBitmap(null);
            this.f33727d.setText(C8607R.string.login_prompt);
            this.f33728e.setText(C8607R.string.login_update_vip_permission);
            this.f33731h.setVisibility(4);
        } else {
            for (VipCardFragment vipCardFragment : this.f33740q) {
                vipCardFragment.m38338e(userInfoBean.getRechargeVipState());
            }
            this.f33727d.setText(C10633an.m36595a().m36578b(userInfoBean));
            C8930b.m41342a(this.f33726c, userInfoBean.getIcon());
            if (userInfoBean.getIsExpired() == 1) {
                if (!TextUtils.isEmpty(userInfoBean.getForeverVipTitle())) {
                    this.f33728e.setText(getString(C8607R.string.f_vip_expired_time_not_limit, new Object[]{userInfoBean.getForeverVipTitle()}));
                } else {
                    this.f33728e.setText(getString(C8607R.string.f_vip_expired_time, new Object[]{userInfoBean.getVipEndDate()}));
                }
            } else if (userInfoBean.getIsExpired() == 0) {
                this.f33728e.setText(C8607R.string.your_vip_expired);
            } else if (userInfoBean.getIsExpired() == 2) {
                this.f33728e.setText(getResources().getString(C8607R.string.open_vip_to_enjoy_member_privileges));
            }
            int a = C10636aq.m36544a(userInfoBean.getVipLogo());
            if (a == 0) {
                this.f33731h.setVisibility(4);
            } else {
                this.f33731h.setVisibility(0);
                this.f33731h.setImageResource(a);
            }
        }
        if (userInfoBean == null) {
            this.f33729f.setVisibility(8);
        } else if (userInfoBean.getRechargeVipState() == 1) {
            this.f33729f.setVisibility(0);
            this.f33729f.setText(getResources().getString(C8607R.string.first_send_des));
        } else if (userInfoBean.getRechargeVipState() == 2) {
            this.f33729f.setVisibility(0);
            this.f33729f.setText(getResources().getString(C8607R.string.daily_send_des));
        } else {
            this.f33729f.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m38351q() {
        if (this.f33725b.getVisibility() == 0) {
            return;
        }
        if (this.f33737n.isEmpty() || this.f33741r.m41860a()) {
            this.f33725b.setVisibility(0);
            m38350r();
        }
    }

    /* renamed from: r */
    private void m38350r() {
        C8940b.m41304b(C8915i.f29236bz, PayTypeBean.class).m41250a("purpose", (Object) 1).m41253a(new RequestCallback<PayTypeBean>() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.17
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<PayTypeBean> baseModel2, boolean z) {
                VipRechargeActivity.this.f33737n.clear();
                if (baseModel2.dataList != null) {
                    VipRechargeActivity.this.f33737n.addAll(baseModel2.dataList);
                }
                VipRechargeActivity.this.m38349s();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<PayTypeBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VipRechargeActivity.this.m38364d(TextUtils.isEmpty(baseModel2.msg) ? VipRechargeActivity.this.getString(C8607R.string.get_vip_package_failed) : baseModel2.msg);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m38349s() {
        C8940b.m41304b(C8915i.f29199bO, VipMembershipPackageBean.class).m41253a(new RequestCallback<VipMembershipPackageBean>() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.18
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VipMembershipPackageBean> baseModel2, boolean z) {
                VipRechargeActivity.this.f33725b.setVisibility(8);
                VipRechargeActivity.this.f33742s = baseModel2.dataList;
                if (!C10708m.m36153a(VipRechargeActivity.this.f33742s)) {
                    VipRechargeActivity.this.m38364d(TextUtils.isEmpty(baseModel2.msg) ? VipRechargeActivity.this.getString(C8607R.string.get_vip_package_failed) : baseModel2.msg);
                } else if (VipRechargeActivity.this.f33741r.m41860a()) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) VipRechargeActivity.this.f33738o.getLayoutParams();
                    if (VipRechargeActivity.this.f33742s.size() > 1) {
                        layoutParams.leftMargin = (int) (VipRechargeActivity.this.getResources().getDisplayMetrics().widthPixels * 0.15f);
                    } else {
                        layoutParams.leftMargin = (int) (VipRechargeActivity.this.getResources().getDisplayMetrics().widthPixels * 0.05f);
                    }
                    layoutParams.rightMargin = layoutParams.leftMargin;
                    VipRechargeActivity.this.f33738o.setLayoutParams(layoutParams);
                    for (int i = 0; i < VipRechargeActivity.this.f33742s.size(); i++) {
                        VipCardFragment a = VipCardFragment.m38343a((VipMembershipPackageBean) VipRechargeActivity.this.f33742s.get(i));
                        a.setOnVipCardClickListener(VipRechargeActivity.this);
                        VipRechargeActivity.this.f33740q.add(a);
                    }
                    VipRechargeActivity.this.f33741r.m41858b(VipRechargeActivity.this.f33740q);
                    VipRechargeActivity.this.f33739p.setOffscreenPageLimit(VipRechargeActivity.this.f33740q.size());
                } else {
                    for (VipCardFragment vipCardFragment : VipRechargeActivity.this.f33740q) {
                        vipCardFragment.m38340a(VipRechargeActivity.this.f33742s);
                    }
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VipMembershipPackageBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VipRechargeActivity.this.m38364d(TextUtils.isEmpty(baseModel2.msg) ? VipRechargeActivity.this.getString(C8607R.string.get_vip_package_failed) : baseModel2.msg);
            }
        });
    }

    /* renamed from: t */
    private void m38348t() {
        C10001a.m38465a().m38449c();
        C10001a.m38465a().m38464a(1, new C10001a.AbstractC10013b() { // from class: com.one.cucumber.ui.pay.vip.-$$Lambda$VipRechargeActivity$IEbPHpKpQ2yNraoHuZE8IcsvV8k
            @Override // com.one.cucumber.p292ui.pay.core.C10001a.AbstractC10013b
            public final void onResult(boolean z) {
                VipRechargeActivity.this.m38368b(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m38368b(boolean z) {
        this.f33734k = z;
        this.f33730g.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m38347u() {
        if (this.f33732i) {
            this.f33732i = false;
            m38346v();
            this.f33725b.setVisibility(0);
            m38350r();
        }
        m38345w();
    }

    /* renamed from: v */
    private void m38346v() {
        C8940b.m41304b(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.19
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                    UserInfoBean userInfoBean = baseModel2.dataList.get(0);
                    C10633an.m36595a().m36587a(userInfoBean);
                    VipRechargeActivity.this.m38387a(userInfoBean);
                }
            }
        });
    }

    /* renamed from: w */
    private void m38345w() {
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                    VipRechargeActivity.this.f33733j = baseModel2.dataList.get(0).getRechangeBalance();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38386a(PaymentInfo paymentInfo) {
        m41539a(C8607R.string.paying);
        C8940b.m41302c(C8915i.f29328dl, String.class).m41250a("packageId", paymentInfo.getPackageId()).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                VipRechargeActivity.this.m41521g();
                VipRechargeActivity.this.m41527b(C8607R.string.buy_success);
                VipRechargeActivity.this.f33732i = true;
                VipRechargeActivity.this.m38347u();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VipRechargeActivity.this.m41521g();
                VipRechargeActivity.this.m41531a(baseModel2.msg, C8607R.string.buy_failed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m38364d(String str) {
        this.f33725b.setVisibility(8);
        m41537a(new DialogC8835a(this).m41564b(str).m41566b(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.5
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                VipRechargeActivity.this.finish();
            }
        }).m41561c(C8607R.string.retry, new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.4
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                VipRechargeActivity.this.m38351q();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38376a(boolean z) {
        DialogC8839c cVar;
        if (z || (cVar = this.f33736m) == null || cVar.m41548d()) {
            List<PayTypeBean> x = m38344x();
            if (x.isEmpty()) {
                m41527b(C8607R.string.no_available_pay_channel);
                return;
            }
            this.f33735l.mo40618a((Collection) x);
        }
        if (this.f33736m == null) {
            this.f33736m = new DialogC8839c(this, this.f33735l).m41549a(false);
        }
        m41537a(this.f33736m);
    }

    /* renamed from: x */
    private List<PayTypeBean> m38344x() {
        VipMembershipPackageBean vipMembershipPackageBean = this.f33743t;
        int discountedPrice = (int) (vipMembershipPackageBean.getDiscountedPrice() * 100.0f);
        ArrayList arrayList = new ArrayList();
        Gson gson = new Gson();
        Iterator<PayTypeBean> it2 = this.f33737n.iterator();
        while (it2.hasNext()) {
            PayTypeBean next = it2.next();
            m41524b(gson.toJson(next));
            if (PayChannel.KFPAY.m38466is(next.getPayType())) {
                m41524b("[filterPayChannelByPackage] add 1: " + gson.toJson(vipMembershipPackageBean));
                arrayList.add(next);
            } else if (next.getFixed()) {
                ArrayList<VipPackageBean> onlineLst = next.getOnlineLst();
                if (onlineLst != null && !onlineLst.isEmpty()) {
                    Iterator<VipPackageBean> it3 = onlineLst.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (it3.next().getOrignalPrice() >= discountedPrice) {
                                m41524b("[filterPayChannelByPackage] add 2: " + gson.toJson(vipMembershipPackageBean));
                                arrayList.add(next);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } else if (next.getLargestTransaction() >= discountedPrice) {
                m41524b("[filterPayChannelByPackage] add 3: " + gson.toJson(vipMembershipPackageBean));
                arrayList.add(next);
            }
        }
        PayTypeBean payTypeBean = new PayTypeBean();
        payTypeBean.setPayType(PayChannel.BALANCE.lowerCaseName());
        payTypeBean.setShowName(getString(C8607R.string.f_balance2, new Object[]{C10724x.m35990c(this.f33733j)}));
        payTypeBean.setLargestTransaction(this.f33733j);
        if (this.f33733j >= discountedPrice) {
            arrayList.add(0, payTypeBean);
        } else {
            arrayList.add(payTypeBean);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38388a(PayTypeBean payTypeBean) {
        VipMembershipPackageBean vipMembershipPackageBean = this.f33743t;
        PaymentInfo paymentInfo = new PaymentInfo(payTypeBean, vipMembershipPackageBean);
        int discountedPrice = (int) (vipMembershipPackageBean.getDiscountedPrice() * 100.0f);
        if (PayChannel.BALANCE.m38466is(payTypeBean.getPayType())) {
            m38390a(discountedPrice, payTypeBean.getLargestTransaction(), paymentInfo);
        } else if (PayChannel.KFPAY.m38466is(payTypeBean.getPayType())) {
            m38374b(paymentInfo);
        } else if (payTypeBean.getFixed()) {
            Iterator<VipPackageBean> it2 = payTypeBean.getOnlineLst().iterator();
            VipPackageBean vipPackageBean = null;
            VipPackageBean vipPackageBean2 = null;
            while (true) {
                if (!it2.hasNext()) {
                    vipPackageBean = vipPackageBean2;
                    break;
                }
                VipPackageBean next = it2.next();
                if (next.getOrignalPrice() == discountedPrice) {
                    break;
                } else if (next.getOrignalPrice() > discountedPrice && (vipPackageBean2 == null || vipPackageBean2.getOrignalPrice() > next.getOrignalPrice())) {
                    vipPackageBean2 = next;
                }
            }
            if (vipPackageBean != null) {
                m38375a(true, payTypeBean.getSwitchShow(), vipMembershipPackageBean.getPackageName(), discountedPrice, vipPackageBean.getOrignalPrice(), paymentInfo);
            } else {
                m38374b(paymentInfo);
            }
        } else if (payTypeBean.getSmallestTransaction() > discountedPrice) {
            m38375a(false, payTypeBean.getSwitchShow(), vipMembershipPackageBean.getPackageName(), discountedPrice, payTypeBean.getSmallestTransaction(), paymentInfo);
        } else {
            m38374b(paymentInfo);
        }
    }

    /* renamed from: a */
    private void m38390a(int i, int i2, final PaymentInfo paymentInfo) {
        View inflate = LayoutInflater.from(this).inflate(C8607R.C8611layout.dialog_vip_recharge_balance_pay, (ViewGroup) null);
        final DialogC8838b bVar = new DialogC8838b(this);
        bVar.setContentView(inflate);
        bVar.setCancelable(false);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
        TextView textView2 = (TextView) inflate.findViewById(C8607R.C8610id.tv_balance);
        TextView textView3 = (TextView) inflate.findViewById(C8607R.C8610id.btn_balance_pay);
        ((TextView) inflate.findViewById(C8607R.C8610id.tv_pay_amount)).setText(C10724x.m35990c(i));
        textView2.setText(getString(C8607R.string.f_yuan, new Object[]{C10724x.m35990c(i2)}));
        if (i2 < i) {
            textView.setText(C8607R.string.my_balance_is_insufficient);
            textView.setTextColor(ContextCompat.getColor(this, C8607R.color.color_FF5252));
            textView2.setTextColor(ContextCompat.getColor(this, C8607R.color.color_FF5252));
            textView3.setText(C8607R.string.deposit_balance);
            textView3.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.6
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    VipRechargeActivity.this.m41526b(bVar);
                    WalletActivity.m38330a(VipRechargeActivity.this);
                }
            });
        } else {
            textView3.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.7
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    VipRechargeActivity.this.m41526b(bVar);
                    VipRechargeActivity.this.m38386a(paymentInfo);
                }
            });
        }
        inflate.findViewById(C8607R.C8610id.btn_close_balance_pay).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.8
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                VipRechargeActivity.this.m41526b(bVar);
            }
        });
        m41537a(bVar);
    }

    /* renamed from: a */
    private void m38375a(boolean z, String str, String str2, int i, int i2, final PaymentInfo paymentInfo) {
        View inflate = LayoutInflater.from(this).inflate(C8607R.C8611layout.dialog_vip_recharge_over_pay, (ViewGroup) null);
        final DialogC8838b bVar = new DialogC8838b(this);
        bVar.setContentView(inflate);
        bVar.setCancelable(false);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
        TextView textView2 = (TextView) inflate.findViewById(C8607R.C8610id.tv_content);
        textView.setText(Html.fromHtml(getString(z ? C8607R.string.f_over_pay_fixed_title : C8607R.string.f_over_pay_title, new Object[]{Integer.valueOf(i2 / 100)})));
        textView2.setText(Html.fromHtml(getString("0".equals(str) ? C8607R.string.f_over_pay_content0 : C8607R.string.f_over_pay_content1, new Object[]{str2, Float.valueOf(i / 100.0f), Float.valueOf((i2 - i) / 100.0f)})));
        inflate.findViewById(C8607R.C8610id.btn_positive).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.9
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                VipRechargeActivity.this.m41526b(bVar);
                VipRechargeActivity.this.m38374b(paymentInfo);
            }
        });
        inflate.findViewById(C8607R.C8610id.btn_negative).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.10
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                VipRechargeActivity.this.m41526b(bVar);
                VipRechargeActivity.this.m38376a(false);
            }
        });
        m41537a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m38374b(PaymentInfo paymentInfo) {
        m41522f();
        new C10016b(this, new C10016b.AbstractC10021a() { // from class: com.one.cucumber.ui.pay.vip.VipRechargeActivity.11
            @Override // com.one.cucumber.p292ui.pay.core.C10016b.AbstractC10021a
            /* renamed from: a */
            public void mo38221a(PaymentInfo paymentInfo2) {
                VipRechargeActivity.this.m41521g();
                VipRechargeActivity.this.f33732i = true;
            }

            @Override // com.one.cucumber.p292ui.pay.core.C10016b.AbstractC10021a
            /* renamed from: a */
            public void mo38220a(PaymentInfo paymentInfo2, int i, String str) {
                VipRechargeActivity.this.m41521g();
                VipRechargeActivity.this.m41532a(str);
            }
        }).m38441a(paymentInfo);
    }

    @Override // com.one.cucumber.p292ui.pay.vip.fragment.VipCardFragment.AbstractC10059a
    /* renamed from: a */
    public void mo38331a(VipMembershipPackageBean vipMembershipPackageBean) {
        this.f33743t = vipMembershipPackageBean;
        m38376a(true);
    }
}
