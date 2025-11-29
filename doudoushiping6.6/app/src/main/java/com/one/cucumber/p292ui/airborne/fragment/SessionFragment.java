package com.one.cucumber.p292ui.airborne.fragment;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8903d;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AirborneSessionBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p277b.DialogC8838b;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.airborne.AirborneRecordActivity;
import com.one.cucumber.p292ui.airborne.fragment.SessionFragment;
import com.one.cucumber.p292ui.airborne.p295a.AbstractC9367a;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractC10674a;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import de.hdodenhof.circleimageview.CircleImageView;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.ui.airborne.fragment.SessionFragment */
/* loaded from: classes4.dex */
public class SessionFragment extends BaseLazyFragment {

    /* renamed from: a */
    private TextView f31151a;

    /* renamed from: b */
    private TextView f31152b;

    /* renamed from: c */
    private TextView f31153c;

    /* renamed from: d */
    private TextView f31154d;

    /* renamed from: e */
    private TextView f31155e;

    /* renamed from: f */
    private TextView f31156f;

    /* renamed from: g */
    private TextView f31157g;

    /* renamed from: h */
    private TextView f31158h;

    /* renamed from: i */
    private TextView f31159i;

    /* renamed from: j */
    private TextView f31160j;

    /* renamed from: k */
    private CircleImageView f31161k;

    /* renamed from: l */
    private TextView f31162l;

    /* renamed from: m */
    private TextView f31163m;

    /* renamed from: n */
    private EditText f31164n;

    /* renamed from: q */
    private CountDownTimer f31167q;

    /* renamed from: t */
    private AirborneSessionBean f31170t;

    /* renamed from: u */
    private AbstractC9367a f31171u;

    /* renamed from: o */
    private int f31165o = 0;

    /* renamed from: p */
    private int f31166p = 0;

    /* renamed from: r */
    private int f31168r = 0;

    /* renamed from: s */
    private long f31169s = System.currentTimeMillis();

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
    }

    /* renamed from: a */
    public static SessionFragment m40229a(int i, AirborneSessionBean airborneSessionBean) {
        SessionFragment sessionFragment = new SessionFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", airborneSessionBean);
        bundle.putSerializable(C8903d.f28972f, Integer.valueOf(i));
        sessionFragment.setArguments(bundle);
        return sessionFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_airborne_session;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f31170t = (AirborneSessionBean) Objects.requireNonNull((AirborneSessionBean) ((Bundle) Objects.requireNonNull(getArguments())).getSerializable("bean"));
    }

    /* renamed from: a */
    public void m40224a(List<AirborneSessionBean> list) {
        AirborneSessionBean airborneSessionBean = this.f31170t;
        if (airborneSessionBean != null) {
            String id = airborneSessionBean.getId();
            for (AirborneSessionBean airborneSessionBean2 : list) {
                if (TextUtils.equals(id, airborneSessionBean2.getId())) {
                    this.f31170t = airborneSessionBean2;
                    this.f31169s = System.currentTimeMillis();
                    if (this.f31151a != null) {
                        m40214n();
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        m41502b(mo37950f());
        this.f31151a = (TextView) m41497c(C8607R.C8610id.tv_title);
        this.f31152b = (TextView) m41497c(C8607R.C8610id.tv_player_num);
        this.f31153c = (TextView) m41497c(C8607R.C8610id.tv_countdown_day);
        this.f31154d = (TextView) m41497c(C8607R.C8610id.tv_countdown_hour);
        this.f31155e = (TextView) m41497c(C8607R.C8610id.tv_countdown_minute);
        this.f31156f = (TextView) m41497c(C8607R.C8610id.tv_countdown_second);
        this.f31157g = (TextView) m41497c(C8607R.C8610id.tv_progress);
        this.f31158h = (TextView) m41497c(C8607R.C8610id.tv_my_investment);
        this.f31159i = (TextView) m41497c(C8607R.C8610id.btn_investment);
        this.f31164n = (EditText) m41497c(C8607R.C8610id.et_investment);
        this.f31160j = (TextView) m41497c(C8607R.C8610id.tv_progress_percent);
        this.f31161k = (CircleImageView) m41497c(C8607R.C8610id.iv_winner_avatar);
        this.f31162l = (TextView) m41497c(C8607R.C8610id.tv_winner_name);
        this.f31163m = (TextView) m41497c(C8607R.C8610id.tv_my_probability);
        m40214n();
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        super.mo37948h();
        m41505a(C8607R.C8610id.btn_decrease_investment, C8607R.C8610id.btn_increase_investment, C8607R.C8610id.btn_investment, C8607R.C8610id.btn_how_to_play, C8607R.C8610id.btn_investment_record);
        this.f31164n.addTextChangedListener(new AbstractC10674a() { // from class: com.one.cucumber.ui.airborne.fragment.SessionFragment.1
            @Override // com.one.cucumber.utils.p299b.AbstractC10674a, android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                if (obj.length() == 0) {
                    SessionFragment.this.f31165o = 0;
                    SessionFragment.this.f31164n.setText("0");
                    SessionFragment.this.f31164n.setSelection(1);
                } else if (obj.length() <= 1 || !obj.startsWith("0")) {
                    SessionFragment.this.f31165o = Integer.parseInt(obj);
                } else {
                    editable.delete(0, 1);
                }
            }
        });
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m40220b(false);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        m40210r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37953b(View view) {
        super.mo37953b(view);
        int id = view.getId();
        if (id == C8607R.C8610id.btn_decrease_investment) {
            if (this.f31164n.isEnabled()) {
                this.f31164n.setText(String.valueOf(Math.max(0, this.f31165o - this.f31166p)));
                EditText editText = this.f31164n;
                editText.setSelection(editText.getText().length());
            }
        } else if (id == C8607R.C8610id.btn_increase_investment) {
            if (this.f31164n.isEnabled()) {
                this.f31164n.setText(String.valueOf(Math.min(99999, this.f31165o + this.f31166p)));
                EditText editText2 = this.f31164n;
                editText2.setSelection(editText2.getText().length());
            }
        } else if (id == C8607R.C8610id.btn_investment) {
            if (m40208t().mo40256n()) {
                m40213o();
            }
        } else if (id == C8607R.C8610id.btn_how_to_play) {
            m40208t().mo40255o();
        } else if (id == C8607R.C8610id.btn_investment_record) {
            AirborneRecordActivity.m40257a(getContext(), this.f31170t.getId());
        }
    }

    /* renamed from: n */
    private void m40214n() {
        this.f31166p = Integer.parseInt(this.f31170t.getLeast_bat());
        int parseInt = Integer.parseInt(this.f31170t.getBet_money());
        int parseInt2 = Integer.parseInt(this.f31170t.getWorth());
        int parseInt3 = Integer.parseInt(this.f31170t.getMy_bet());
        this.f31151a.setText(this.f31170t.getName());
        this.f31152b.setText(getString(C8607R.string.f_airborne_joiner_in_this_period, this.f31170t.getPeriod(), this.f31170t.getBet_num()));
        this.f31157g.setText(String.format(Locale.ENGLISH, "%s/%s", Integer.valueOf(parseInt), Integer.valueOf(parseInt2)));
        this.f31163m.setText(getString(C8607R.string.f_airborne_my_probability, Integer.valueOf(parseInt > 0 ? BigDecimal.valueOf(parseInt3 * 100).divide(BigDecimal.valueOf(parseInt), 0, 3).intValue() : 0)));
        int i = (parseInt * 100) / parseInt2;
        if (parseInt > 0) {
            i = Math.max(1, i);
        }
        this.f31160j.setText(getString(C8607R.string.f_airborne_progress, Integer.valueOf(i)));
        this.f31162l.setText(this.f31170t.getLast_user_name());
        C8930b.m41332c(this.f31161k, this.f31170t.getLast_user_avatar(), new RequestOptions().placeholder(C8607R.C8609drawable.mine_default_head));
        this.f31158h.setText(getString(C8607R.string.f_invest_money, String.valueOf(parseInt3)));
        this.f31164n.setText(String.valueOf(this.f31166p));
        this.f31164n.setSelection(String.valueOf(this.f31166p).length());
        this.f31165o = this.f31166p;
        this.f31168r = Math.max(0, this.f31170t.getOpen_time());
        if (this.f31168r <= 0) {
            m40210r();
            m40209s();
        } else if (this.f31167q != null) {
            m40210r();
            m40220b(true);
        } else {
            m40209s();
        }
        if (this.f31168r <= 0) {
            this.f31164n.setEnabled(false);
            this.f31159i.setEnabled(false);
            this.f31159i.setText(C8607R.string.drawing);
            this.f31164n.setText("0");
            return;
        }
        this.f31164n.setEnabled(true);
        this.f31159i.setEnabled(true);
        this.f31159i.setText(C8607R.string.investment_amount);
        this.f31164n.setText(String.valueOf(this.f31166p));
    }

    /* renamed from: o */
    private void m40213o() {
        if (this.f31165o < this.f31166p) {
            m41509a(getString(C8607R.string.f_min_invest, Integer.valueOf(this.f31166p)));
        } else {
            m40212p();
        }
    }

    /* renamed from: p */
    private void m40212p() {
        m41503b();
        C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.airborne.fragment.SessionFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    int rechangeBalance = baseModel2.dataList.get(0).getRechangeBalance();
                    if (rechangeBalance / 100 < SessionFragment.this.f31165o) {
                        SessionFragment.this.m41498c();
                        SessionFragment sessionFragment = SessionFragment.this;
                        sessionFragment.m40230a(sessionFragment.f31165o * 100, rechangeBalance);
                        return;
                    }
                    SessionFragment.this.m40211q();
                    return;
                }
                SessionFragment.this.m41498c();
                SessionFragment.this.m41494d(C8607R.string.investment_failed);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                SessionFragment.this.m41498c();
                SessionFragment.this.m41508a(baseModel2.msg, C8607R.string.investment_failed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m40211q() {
        C8940b.m41304b(C8915i.f29349ef, String.class).m41250a("id", this.f31170t.getId()).m41250a("money", Integer.valueOf(this.f31165o)).m41250a("nickName", C10633an.m36595a().m36578b(C10633an.m36595a().m36558l())).m41253a(new C93783());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.airborne.fragment.SessionFragment$3 */
    /* loaded from: classes4.dex */
    public class C93783 extends RequestCallback<String> {
        C93783() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            SessionFragment.this.m41498c();
            SessionFragment.this.m41494d(C8607R.string.investment_success);
            SessionFragment.this.m40208t().mo40254p();
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFail(BaseModel2<String> baseModel2, Throwable th) {
            super.onFail(baseModel2, th);
            SessionFragment.this.m41498c();
            SessionFragment.this.m40208t().mo40254p();
            if (baseModel2.code == -9 || baseModel2.code == -10 || baseModel2.code == -11) {
                SessionFragment sessionFragment = SessionFragment.this;
                sessionFragment.m41515a(new DialogC8835a(sessionFragment.getContext()).m41567b(C8607R.string.cancel, (View.OnClickListener) null).m41561c(C8607R.string.open_membership, new View.OnClickListener() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$SessionFragment$3$noSEAMfTRMBgfDeo7RqkPzLx9Bw
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SessionFragment.C93783.this.m40207a(view);
                    }
                }).m41574a(C8607R.string.notifyTitle).m41564b(TextUtils.isEmpty(baseModel2.msg) ? SessionFragment.this.getString(C8607R.string.airborne_label3) : baseModel2.msg));
                return;
            }
            SessionFragment.this.m41508a(baseModel2.msg, C8607R.string.investment_failed);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40207a(View view) {
            VipRechargeActivity.m38389a(SessionFragment.this.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m40230a(int i, int i2) {
        View inflate = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.dialog_vip_recharge_balance_pay, (ViewGroup) null);
        final DialogC8838b bVar = new DialogC8838b(getContext());
        bVar.setContentView(inflate);
        bVar.setCancelable(false);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_title);
        TextView textView2 = (TextView) inflate.findViewById(C8607R.C8610id.tv_balance);
        TextView textView3 = (TextView) inflate.findViewById(C8607R.C8610id.btn_balance_pay);
        ((TextView) inflate.findViewById(C8607R.C8610id.tv_pay_amount)).setText(C10724x.m35990c(i));
        textView2.setText(getString(C8607R.string.f_yuan, C10724x.m35990c(i2)));
        ((TextView) inflate.findViewById(C8607R.C8610id.tv_label1_1)).setText(C8607R.string.investment_amount);
        textView.setText(C8607R.string.account_balance_not_enough);
        textView.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.color_FF5252));
        textView2.setTextColor(ContextCompat.getColor(getContext(), C8607R.color.color_FF5252));
        textView3.setText(C8607R.string.deposit_balance);
        textView3.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.airborne.fragment.SessionFragment.4
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                SessionFragment.this.m41501b(bVar);
                WalletActivity.m38330a(SessionFragment.this.getContext());
            }
        });
        inflate.findViewById(C8607R.C8610id.btn_close_balance_pay).setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.airborne.fragment.SessionFragment.5
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                SessionFragment.this.m41501b(bVar);
            }
        });
        m41515a(bVar);
    }

    /* renamed from: b */
    private void m40220b(boolean z) {
        if (this.f31168r > 0 && this.f31167q == null) {
            if (!z) {
                this.f31168r = (int) (this.f31168r - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.f31169s));
            }
            if (this.f31168r <= 0) {
                this.f31168r = 0;
                m40208t().mo40254p();
                return;
            }
            this.f31167q = new CountDownTimer(TimeUnit.SECONDS.toMillis(this.f31168r), TimeUnit.SECONDS.toMillis(1L)) { // from class: com.one.cucumber.ui.airborne.fragment.SessionFragment.6
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    SessionFragment.this.f31168r = (int) TimeUnit.MILLISECONDS.toSeconds(j);
                    SessionFragment.this.m40209s();
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    SessionFragment.this.f31168r = 0;
                    SessionFragment.this.m40209s();
                    SessionFragment.this.m40208t().mo40254p();
                }
            };
            this.f31167q.start();
        }
    }

    /* renamed from: r */
    private void m40210r() {
        this.f31169s = System.currentTimeMillis();
        CountDownTimer countDownTimer = this.f31167q;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f31167q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m40209s() {
        int i = this.f31168r;
        this.f31153c.setText(String.valueOf(((i / 60) / 60) / 24));
        this.f31154d.setText(String.format(Locale.ENGLISH, "%02d", Integer.valueOf(((i / 60) / 60) % 24)));
        this.f31155e.setText(String.format(Locale.ENGLISH, "%02d", Integer.valueOf((i / 60) % 60)));
        this.f31156f.setText(String.format(Locale.ENGLISH, "%02d", Integer.valueOf(i % 60)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public AbstractC9367a m40208t() {
        if (this.f31171u == null) {
            this.f31171u = (AbstractC9367a) getActivity();
        }
        return this.f31171u;
    }
}
