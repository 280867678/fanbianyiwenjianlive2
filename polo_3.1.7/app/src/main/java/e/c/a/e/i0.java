package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.PayWayBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: GamePayWayVHDelegate.java */
/* loaded from: classes.dex */
public class i0 extends d<PayWayBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8135g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8136h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f8137i;
    public TextView j;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_pay_way;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8135g = (ImageView) view.findViewById(R.id.img_pay_way);
        this.f8136h = (TextView) view.findViewById(R.id.tv_pay_name);
        this.f8137i = (ImageView) view.findViewById(R.id.cb_pay);
        this.f8137i.setBackgroundResource(R.drawable.yellow_checkbox_style);
        this.j = (TextView) view.findViewById(R.id.tv_tips);
    }

    public void a(PayWayBean payWayBean, int i2) {
        super.a((i0) payWayBean, i2);
        if (payWayBean != null) {
            try {
                this.f8135g.setImageResource(payWayBean.getResId());
                this.f8136h.setText(n.a(payWayBean.getName()));
                this.f8137i.setSelected(payWayBean.isSelected());
                this.j.setText(n.a(payWayBean.getTips()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
