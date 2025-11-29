package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.PromoteIncomeListBean;
import com.comod.baselib.view.CustomTextView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.l1 */
/* loaded from: classes.dex */
public class PromoteIncomeVHDelegate extends VHDelegateImpl<PromoteIncomeListBean> {

    /* renamed from: g */
    public TextView f12505g;

    /* renamed from: h */
    public CustomTextView f12506h;

    /* renamed from: i */
    public CustomTextView f12507i;

    /* renamed from: b */
    public final void m10076b(View view) {
        this.f12505g = (TextView) view.findViewById(R.id.tv_name);
        this.f12506h = (CustomTextView) view.findViewById(R.id.tv_date);
        this.f12507i = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_promote_income;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10076b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(PromoteIncomeListBean promoteIncomeListBean, int i) {
        super.mo9233a((PromoteIncomeVHDelegate) promoteIncomeListBean, i);
        if (promoteIncomeListBean != null) {
            try {
                this.f12505g.setText(CustomWordUtil.m9462a(promoteIncomeListBean.getNickname()));
                this.f12506h.setText(CustomWordUtil.m9462a(promoteIncomeListBean.getCreate_str()));
                this.f12507i.setText(String.format("+%s", CustomWordUtil.m9462a(promoteIncomeListBean.getAmount())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
