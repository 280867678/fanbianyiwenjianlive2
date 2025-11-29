package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CoinDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.slzhibo.library.utils.ConstantUtils;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: CoinDetailVHDelegate.java */
/* loaded from: classes.dex */
public class v extends d<CoinDetailBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8260g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8261h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8262i;

    public final void b(View view) {
        this.f8260g = (TextView) view.findViewById(R.id.tv_title);
        this.f8261h = (CustomTextView) view.findViewById(R.id.tv_coin_num);
        this.f8262i = (TextView) view.findViewById(R.id.tv_date);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_coin_detail;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(CoinDetailBean coinDetailBean, int i2) {
        super.a((v) coinDetailBean, i2);
        if (coinDetailBean != null) {
            try {
                this.f8260g.setText(n.a(coinDetailBean.getDesc()));
                if (coinDetailBean.getType().equals("expend")) {
                    this.f8261h.setText(String.format("-%s", String.valueOf(coinDetailBean.getTotalcoin())));
                } else if (coinDetailBean.getType().equals(ConstantUtils.RANK_TYPE_INCOME)) {
                    this.f8261h.setText(String.format("+%s", String.valueOf(coinDetailBean.getTotalcoin())));
                }
                this.f8262i.setText(n.a(coinDetailBean.getAdd_time_str()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
