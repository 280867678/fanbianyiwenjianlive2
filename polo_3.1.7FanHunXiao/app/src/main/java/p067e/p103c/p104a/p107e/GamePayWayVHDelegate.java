package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.PayWayBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.i0 */
/* loaded from: classes.dex */
public class GamePayWayVHDelegate extends VHDelegateImpl<PayWayBean> {

    /* renamed from: g */
    public ImageView f12445g;

    /* renamed from: h */
    public TextView f12446h;

    /* renamed from: i */
    public ImageView f12447i;

    /* renamed from: j */
    public TextView f12448j;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_pay_way;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12445g = (ImageView) view.findViewById(R.id.img_pay_way);
        this.f12446h = (TextView) view.findViewById(R.id.tv_pay_name);
        this.f12447i = (ImageView) view.findViewById(R.id.cb_pay);
        this.f12447i.setBackgroundResource(R.drawable.yellow_checkbox_style);
        this.f12448j = (TextView) view.findViewById(R.id.tv_tips);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(PayWayBean payWayBean, int i) {
        super.mo9233a((GamePayWayVHDelegate) payWayBean, i);
        if (payWayBean != null) {
            try {
                this.f12445g.setImageResource(payWayBean.getResId());
                this.f12446h.setText(CustomWordUtil.m9462a(payWayBean.getName()));
                this.f12447i.setSelected(payWayBean.isSelected());
                this.f12448j.setText(CustomWordUtil.m9462a(payWayBean.getTips()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
