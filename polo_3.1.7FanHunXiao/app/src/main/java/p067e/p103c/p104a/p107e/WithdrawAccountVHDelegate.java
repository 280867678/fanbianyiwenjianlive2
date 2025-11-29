package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blmvl.blvl.adapter.WithdrawAccountAdapter;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.x2 */
/* loaded from: classes.dex */
public class WithdrawAccountVHDelegate extends VHDelegateImpl<WithdrawAccountBean> {

    /* renamed from: g */
    public RadioButton f12684g;

    /* renamed from: h */
    public ImageView f12685h;

    /* renamed from: i */
    public TextView f12686i;

    /* renamed from: j */
    public ImageView f12687j;

    /* renamed from: k */
    public int f12688k;

    /* renamed from: l */
    public WithdrawAccountAdapter.AbstractC0716a f12689l;

    public WithdrawAccountVHDelegate(int i, WithdrawAccountAdapter.AbstractC0716a aVar) {
        this.f12688k = i;
        this.f12689l = aVar;
    }

    /* renamed from: b */
    public final void m9967b(View view) {
        this.f12684g = (RadioButton) view.findViewById(R.id.radioButton);
        this.f12685h = (ImageView) view.findViewById(R.id.icon);
        this.f12686i = (TextView) view.findViewById(R.id.account);
        this.f12687j = (ImageView) view.findViewById(R.id.btn_delete);
        this.f12687j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WithdrawAccountVHDelegate.this.m9966c(view2);
            }
        });
    }

    /* renamed from: c */
    public /* synthetic */ void m9966c(View view) {
        if (m9230c() != null) {
            this.f12689l.mo20585a(m9230c(), m9229d());
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_withdraw_account;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9967b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(WithdrawAccountBean withdrawAccountBean, int i) {
        super.mo9233a((WithdrawAccountVHDelegate) withdrawAccountBean, i);
        if (withdrawAccountBean != null) {
            try {
                this.f12685h.setImageResource(R.mipmap.icon_bank);
                this.f12686i.setText(CustomWordUtil.m9462a(withdrawAccountBean.getAccount()));
                this.f12684g.setChecked(withdrawAccountBean.getId() == this.f12688k);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
