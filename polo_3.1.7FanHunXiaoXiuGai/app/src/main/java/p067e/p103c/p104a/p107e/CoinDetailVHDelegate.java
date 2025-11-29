package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CoinDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.slzhibo.library.utils.ConstantUtils;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.v */
/* loaded from: classes.dex */
public class CoinDetailVHDelegate extends VHDelegateImpl<CoinDetailBean> {

    /* renamed from: g */
    public TextView f12635g;

    /* renamed from: h */
    public CustomTextView f12636h;

    /* renamed from: i */
    public TextView f12637i;

    /* renamed from: b */
    public final void m10006b(View view) {
        this.f12635g = (TextView) view.findViewById(R.id.tv_title);
        this.f12636h = (CustomTextView) view.findViewById(R.id.tv_coin_num);
        this.f12637i = (TextView) view.findViewById(R.id.tv_date);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_coin_detail;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10006b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CoinDetailBean coinDetailBean, int i) {
        super.mo9233a((CoinDetailVHDelegate) coinDetailBean, i);
        if (coinDetailBean != null) {
            try {
                this.f12635g.setText(CustomWordUtil.m9462a(coinDetailBean.getDesc()));
                if (coinDetailBean.getType().equals("expend")) {
                    this.f12636h.setText(String.format("-%s", String.valueOf(coinDetailBean.getTotalcoin())));
                } else if (coinDetailBean.getType().equals(ConstantUtils.RANK_TYPE_INCOME)) {
                    this.f12636h.setText(String.format("+%s", String.valueOf(coinDetailBean.getTotalcoin())));
                }
                this.f12637i.setText(CustomWordUtil.m9462a(coinDetailBean.getAdd_time_str()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
