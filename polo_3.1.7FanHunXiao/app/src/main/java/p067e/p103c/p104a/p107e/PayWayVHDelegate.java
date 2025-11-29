package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.PayWayBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.i1 */
/* loaded from: classes.dex */
public class PayWayVHDelegate extends VHDelegateImpl<PayWayBean> {

    /* renamed from: g */
    public ImageView f12449g;

    /* renamed from: h */
    public TextView f12450h;

    /* renamed from: i */
    public ImageView f12451i;

    /* renamed from: j */
    public int f12452j;

    public PayWayVHDelegate(int i) {
        this.f12452j = i;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_pay_way;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12449g = (ImageView) view.findViewById(R.id.img_pay_way);
        this.f12450h = (TextView) view.findViewById(R.id.tv_pay_name);
        this.f12451i = (ImageView) view.findViewById(R.id.cb_pay);
        int i = this.f12452j;
        if (i == 2) {
            this.f12451i.setBackgroundResource(R.drawable.vv_checkbox_style);
        } else if (i == 1) {
            this.f12451i.setBackgroundResource(R.drawable.yellow_checkbox_style);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(PayWayBean payWayBean, int i) {
        super.mo9233a((PayWayVHDelegate) payWayBean, i);
        if (payWayBean != null) {
            try {
                this.f12449g.setImageResource(payWayBean.getResId());
                this.f12450h.setText(CustomWordUtil.m9462a(payWayBean.getName()));
                this.f12451i.setSelected(payWayBean.isSelected());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
