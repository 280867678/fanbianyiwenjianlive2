package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.PayWayBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: PayWayVHDelegate.java */
/* loaded from: classes.dex */
public class i1 extends d<PayWayBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8138g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8139h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f8140i;
    public int j;

    public i1(int i2) {
        this.j = i2;
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_pay_way;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8138g = (ImageView) view.findViewById(R.id.img_pay_way);
        this.f8139h = (TextView) view.findViewById(R.id.tv_pay_name);
        this.f8140i = (ImageView) view.findViewById(R.id.cb_pay);
        int i2 = this.j;
        if (i2 == 2) {
            this.f8140i.setBackgroundResource(R.drawable.vv_checkbox_style);
        } else if (i2 == 1) {
            this.f8140i.setBackgroundResource(R.drawable.yellow_checkbox_style);
        }
    }

    public void a(PayWayBean payWayBean, int i2) {
        super.a((i1) payWayBean, i2);
        if (payWayBean != null) {
            try {
                this.f8138g.setImageResource(payWayBean.getResId());
                this.f8139h.setText(n.a(payWayBean.getName()));
                this.f8140i.setSelected(payWayBean.isSelected());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
