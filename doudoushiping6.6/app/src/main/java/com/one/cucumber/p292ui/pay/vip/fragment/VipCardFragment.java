package com.one.cucumber.p292ui.pay.vip.fragment;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.entity.VipMembershipPackageBean;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* renamed from: com.one.cucumber.ui.pay.vip.fragment.VipCardFragment */
/* loaded from: classes4.dex */
public class VipCardFragment extends BaseLazyFragment {

    /* renamed from: a */
    private ViewGroup f33771a;

    /* renamed from: b */
    private ImageView f33772b;

    /* renamed from: c */
    private TextView f33773c;

    /* renamed from: d */
    private TextView f33774d;

    /* renamed from: e */
    private TextView f33775e;

    /* renamed from: f */
    private TextView f33776f;

    /* renamed from: g */
    private TextView f33777g;

    /* renamed from: h */
    private CountDownTimer f33778h;

    /* renamed from: i */
    private int f33779i = 0;

    /* renamed from: j */
    private long f33780j = System.currentTimeMillis();

    /* renamed from: k */
    private VipMembershipPackageBean f33781k;

    /* renamed from: l */
    private int f33782l;

    /* renamed from: m */
    private AbstractC10059a f33783m;

    /* renamed from: com.one.cucumber.ui.pay.vip.fragment.VipCardFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10059a {
        /* renamed from: a */
        void mo38331a(VipMembershipPackageBean vipMembershipPackageBean);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
    }

    /* renamed from: a */
    public static VipCardFragment m38343a(VipMembershipPackageBean vipMembershipPackageBean) {
        VipCardFragment vipCardFragment = new VipCardFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", vipMembershipPackageBean);
        vipCardFragment.setArguments(bundle);
        return vipCardFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_vip_card;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f33781k = (VipMembershipPackageBean) Objects.requireNonNull((VipMembershipPackageBean) ((Bundle) Objects.requireNonNull(getArguments())).getSerializable("bean"));
    }

    /* renamed from: a */
    public void m38340a(List<VipMembershipPackageBean> list) {
        VipMembershipPackageBean vipMembershipPackageBean = this.f33781k;
        if (vipMembershipPackageBean != null) {
            int id = vipMembershipPackageBean.getId();
            for (VipMembershipPackageBean vipMembershipPackageBean2 : list) {
                if (id == vipMembershipPackageBean2.getId()) {
                    this.f33781k = vipMembershipPackageBean2;
                    this.f33780j = System.currentTimeMillis();
                    m38335n();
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
        this.f33771a = (ViewGroup) m41497c(C8607R.C8610id.ll_card_bg);
        this.f33772b = (ImageView) m41497c(C8607R.C8610id.iv_vip);
        this.f33773c = (TextView) m41497c(C8607R.C8610id.tv_active);
        this.f33774d = (TextView) m41497c(C8607R.C8610id.tv_vip);
        this.f33775e = (TextView) m41497c(C8607R.C8610id.tv_price);
        this.f33776f = (TextView) m41497c(C8607R.C8610id.tv_original_price);
        this.f33777g = (TextView) m41497c(C8607R.C8610id.tv_card_tip);
        m38335n();
        return onCreateView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        super.mo37948h();
        m41505a(C8607R.C8610id.tv_buy);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m38339b(false);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        m38334o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37953b(View view) {
        AbstractC10059a aVar;
        super.mo37953b(view);
        if (view.getId() == C8607R.C8610id.tv_buy && (aVar = this.f33783m) != null) {
            aVar.mo38331a(this.f33781k);
        }
    }

    /* renamed from: n */
    private void m38335n() {
        this.f33771a.setBackgroundResource(m38336g(this.f33781k.getPackageMonth()));
        this.f33777g.setText(this.f33781k.getDesc());
        this.f33772b.setImageResource(m38337f(this.f33781k.getPackageMonth()));
        this.f33774d.setText(this.f33781k.getPackageName());
        this.f33775e.setText(this.f33776f.getResources().getString(C8607R.string.f_price, Float.valueOf(this.f33781k.getDiscountedPrice())));
        if (TextUtils.isEmpty(this.f33781k.getDiscount())) {
            TextView textView = this.f33776f;
            textView.setText(textView.getResources().getString(C8607R.string.f_original_price, Float.valueOf(this.f33781k.getOrignalPrice())));
        } else {
            TextView textView2 = this.f33776f;
            textView2.setText(textView2.getResources().getString(C8607R.string.f_original_price_with_discount, this.f33781k.getDiscount(), Float.valueOf(this.f33781k.getOrignalPrice())));
        }
        if (this.f33782l == 1 && this.f33781k.getFirstSend() > 0) {
            this.f33773c.setVisibility(0);
            TextView textView3 = this.f33773c;
            textView3.setText(textView3.getResources().getString(C8607R.string.f_first_buy_reward, Integer.valueOf(this.f33781k.getFirstSend())));
        } else if (this.f33782l != 2 || this.f33781k.getDailySend() <= 0) {
            this.f33773c.setVisibility(4);
        } else {
            this.f33773c.setVisibility(0);
            TextView textView4 = this.f33773c;
            textView4.setText(textView4.getResources().getString(C8607R.string.f_daily_reward, Integer.valueOf(this.f33781k.getDailySend())));
        }
        this.f33779i = Math.max(0, ((int) this.f33781k.getEndTime()) / 1000);
        if (this.f33779i <= 0) {
            m38334o();
            m38333p();
        } else if (this.f33778h != null) {
            m38334o();
            m38339b(true);
        } else {
            m38333p();
        }
    }

    /* renamed from: b */
    private void m38339b(boolean z) {
        if (this.f33779i > 0 && this.f33778h == null) {
            if (!z) {
                this.f33779i = (int) (this.f33779i - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.f33780j));
            }
            if (this.f33779i <= 0) {
                this.f33779i = 0;
                m38333p();
                return;
            }
            this.f33778h = new CountDownTimer(TimeUnit.SECONDS.toMillis(this.f33779i), TimeUnit.SECONDS.toMillis(1L)) { // from class: com.one.cucumber.ui.pay.vip.fragment.VipCardFragment.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    VipCardFragment.this.f33779i = (int) TimeUnit.MILLISECONDS.toSeconds(j);
                    VipCardFragment.this.m38333p();
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    VipCardFragment.this.f33779i = 0;
                    VipCardFragment.this.m38333p();
                }
            };
            this.f33778h.start();
        }
    }

    /* renamed from: o */
    private void m38334o() {
        this.f33780j = System.currentTimeMillis();
        CountDownTimer countDownTimer = this.f33778h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f33778h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m38333p() {
        int i = this.f33779i;
        int i2 = ((i / 60) / 60) / 24;
        int i3 = ((i / 60) / 60) % 24;
        int i4 = (i / 60) % 60;
        int i5 = i % 60;
        TextView textView = this.f33777g;
        if (textView == null) {
            return;
        }
        if (i <= 0) {
            textView.setText(this.f33781k.getDesc());
        } else {
            textView.setText(getString(C8607R.string.f_vip_card_count_down, String.valueOf(i2), String.format(Locale.ENGLISH, "%02d", Integer.valueOf(i3)), String.format(Locale.ENGLISH, "%02d", Integer.valueOf(i4)), String.format(Locale.ENGLISH, "%02d", Integer.valueOf(i5))));
        }
    }

    /* renamed from: f */
    private int m38337f(int i) {
        if (i == 3 || i == 6) {
            return C8607R.C8609drawable.vip_blue1;
        }
        if (i == 12) {
            return C8607R.C8609drawable.vip_crown2;
        }
        if (i == 24) {
            return C8607R.C8609drawable.vip_two;
        }
        if (i != 1200) {
            return C8607R.C8609drawable.vip_gray1;
        }
        return C8607R.C8609drawable.vip_svip;
    }

    /* renamed from: g */
    private int m38336g(int i) {
        if (i == 3 || i == 6) {
            return C8607R.C8609drawable.vip_card_bg_season;
        }
        if (i == 12) {
            return C8607R.C8609drawable.vip_card_bg_year;
        }
        if (i == 24) {
            return C8607R.C8609drawable.vip_card_two_year;
        }
        if (i != 1200) {
            return C8607R.C8609drawable.vip_card_bg_month;
        }
        return C8607R.C8609drawable.vip_card_svip;
    }

    /* renamed from: e */
    public void m38338e(int i) {
        if (this.f33782l != i) {
            this.f33782l = i;
            m38332q();
        }
    }

    /* renamed from: q */
    private void m38332q() {
        try {
            if (this.f33782l == 1 && this.f33781k.getFirstSend() > 0) {
                this.f33773c.setVisibility(0);
                this.f33773c.setText(this.f33773c.getResources().getString(C8607R.string.f_first_buy_reward, Integer.valueOf(this.f33781k.getFirstSend())));
            } else if (this.f33782l != 2 || this.f33781k.getDailySend() <= 0) {
                this.f33773c.setVisibility(4);
            } else {
                this.f33773c.setVisibility(0);
                this.f33773c.setText(this.f33773c.getResources().getString(C8607R.string.f_daily_reward, Integer.valueOf(this.f33781k.getDailySend())));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnVipCardClickListener(AbstractC10059a aVar) {
        this.f33783m = aVar;
    }
}
