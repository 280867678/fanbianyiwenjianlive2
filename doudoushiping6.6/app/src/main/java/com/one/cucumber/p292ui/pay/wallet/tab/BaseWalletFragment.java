package com.one.cucumber.p292ui.pay.wallet.tab;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a;
import com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10065b;

/* renamed from: com.one.cucumber.ui.pay.wallet.tab.BaseWalletFragment */
/* loaded from: classes4.dex */
public abstract class BaseWalletFragment extends BaseLazyFragment implements AbstractC10064a {

    /* renamed from: a */
    private AbstractC10065b f33813a;

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: a */
    public void mo38289a(AmountBalanceBean amountBalanceBean) {
    }

    @AbstractC0220ap
    /* renamed from: r */
    protected abstract int mo38233r();

    /* renamed from: s */
    protected abstract boolean mo38232s();

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: z_ */
    public void mo38224z_() {
    }

    @Override // com.one.cucumber.base.BaseLazyFragment, android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC10065b) {
            this.f33813a = (AbstractC10065b) context;
        }
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        mo38292y_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m38296n() {
        AbstractC10065b bVar = this.f33813a;
        if (bVar != null) {
            bVar.mo38300n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean m38295o() {
        AbstractC10065b bVar = this.f33813a;
        return bVar != null && bVar.mo38299o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public boolean m38294p() {
        AbstractC10065b bVar = this.f33813a;
        if (bVar != null) {
            return bVar.mo38298p();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0209ag
    /* renamed from: q */
    public AmountBalanceBean m38293q() {
        AbstractC10065b bVar = this.f33813a;
        if (bVar != null) {
            return bVar.mo38297q();
        }
        return null;
    }

    @Override // com.one.cucumber.p292ui.pay.wallet.p296a.AbstractC10064a
    /* renamed from: y_ */
    public void mo38292y_() {
        if (this.f33813a != null && isVisible()) {
            this.f33813a.mo38301a(mo38233r(), mo38232s());
        }
    }
}
