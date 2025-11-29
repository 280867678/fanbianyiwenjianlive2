package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.blmvl.blvl.bean.CoinPayBean;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.o1 */
/* loaded from: classes.dex */
public class RechargeCoinVHDelegate extends VHDelegateImpl<CoinPayBean> {

    /* renamed from: g */
    public CustomTextView f12532g;

    /* renamed from: h */
    public CustomTextView f12533h;

    /* renamed from: i */
    public CustomTextView f12534i;

    /* renamed from: j */
    public ImageView f12535j;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_buy_coin;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        try {
            this.f12532g = (CustomTextView) view.findViewById(R.id.coin);
            this.f12533h = (CustomTextView) view.findViewById(R.id.money);
            this.f12534i = (CustomTextView) view.findViewById(R.id.give);
            this.f12535j = (ImageView) view.findViewById(R.id.img_bg_diamond);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CoinPayBean coinPayBean, int i) {
        super.mo9233a((RechargeCoinVHDelegate) coinPayBean, i);
        if (coinPayBean != null) {
            try {
                if (coinPayBean.getCoins() > 0) {
                    this.f12532g.setText(String.format("%s%s", String.valueOf(coinPayBean.getCoins()), "鑽石"));
                } else {
                    this.f12532g.setText("");
                }
                if (coinPayBean.getP() >= 0) {
                    this.f12533h.setText(String.format("¥%s", String.valueOf(coinPayBean.getP())));
                    if (coinPayBean.getP() >= 1000) {
                        this.f12535j.setImageResource(R.mipmap.bg_diamond_three);
                    } else if (coinPayBean.getP() >= 200) {
                        this.f12535j.setImageResource(R.mipmap.bg_diamond_two);
                    } else {
                        this.f12535j.setImageResource(R.mipmap.bg_diamond_one);
                    }
                } else {
                    this.f12533h.setText("");
                }
                if (!TextUtils.isEmpty(coinPayBean.getDescription())) {
                    if (this.f12534i.getVisibility() != 0) {
                        this.f12534i.setVisibility(0);
                    }
                    this.f12534i.setText(String.format("%s", coinPayBean.getDescription()));
                } else if (this.f12534i.getVisibility() == 0) {
                    this.f12534i.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
