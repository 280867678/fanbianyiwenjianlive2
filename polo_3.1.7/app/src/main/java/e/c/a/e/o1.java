package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.blmvl.blvl.bean.CoinPayBean;
import com.comod.baselib.view.CustomTextView;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: RechargeCoinVHDelegate.java */
/* loaded from: classes.dex */
public class o1 extends d<CoinPayBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8194g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8195h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8196i;
    public ImageView j;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_buy_coin;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            this.f8194g = (CustomTextView) view.findViewById(R.id.coin);
            this.f8195h = (CustomTextView) view.findViewById(R.id.money);
            this.f8196i = (CustomTextView) view.findViewById(R.id.give);
            this.j = (ImageView) view.findViewById(R.id.img_bg_diamond);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(CoinPayBean coinPayBean, int i2) {
        super.a((o1) coinPayBean, i2);
        if (coinPayBean != null) {
            try {
                if (coinPayBean.getCoins() > 0) {
                    this.f8194g.setText(String.format("%s%s", String.valueOf(coinPayBean.getCoins()), "鑽石"));
                } else {
                    this.f8194g.setText("");
                }
                if (coinPayBean.getP() >= 0) {
                    this.f8195h.setText(String.format("¥%s", String.valueOf(coinPayBean.getP())));
                    if (coinPayBean.getP() >= 1000) {
                        this.j.setImageResource(R.mipmap.bg_diamond_three);
                    } else if (coinPayBean.getP() >= 200) {
                        this.j.setImageResource(R.mipmap.bg_diamond_two);
                    } else {
                        this.j.setImageResource(R.mipmap.bg_diamond_one);
                    }
                } else {
                    this.f8195h.setText("");
                }
                if (!TextUtils.isEmpty(coinPayBean.getDescription())) {
                    if (this.f8196i.getVisibility() != 0) {
                        this.f8196i.setVisibility(0);
                    }
                    this.f8196i.setText(String.format("%s", coinPayBean.getDescription()));
                } else if (this.f8196i.getVisibility() == 0) {
                    this.f8196i.setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
