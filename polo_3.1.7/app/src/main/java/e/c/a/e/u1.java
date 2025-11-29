package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.CountryCodeBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: SelectCountryCodeVHDelegate.java */
/* loaded from: classes.dex */
public class u1 extends d<CountryCodeBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8254g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8255h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8256i;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_select_country_code;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8254g = (ImageView) view.findViewById(R.id.image_choose);
        this.f8255h = (TextView) view.findViewById(R.id.tv_country_code);
        this.f8256i = (TextView) view.findViewById(R.id.tv_country_name);
    }

    public void a(CountryCodeBean countryCodeBean, int i2) {
        super.a((u1) countryCodeBean, i2);
        if (countryCodeBean != null) {
            try {
                this.f8255h.setText(String.valueOf(countryCodeBean.getValue()));
                this.f8256i.setText(n.a(countryCodeBean.getLabel()));
                if (countryCodeBean.isSelected()) {
                    this.f8254g.setVisibility(0);
                } else {
                    this.f8254g.setVisibility(4);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
