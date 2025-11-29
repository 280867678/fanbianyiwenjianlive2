package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.CountryCodeBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.u1 */
/* loaded from: classes.dex */
public class SelectCountryCodeVHDelegate extends VHDelegateImpl<CountryCodeBean> {

    /* renamed from: g */
    public ImageView f12628g;

    /* renamed from: h */
    public TextView f12629h;

    /* renamed from: i */
    public TextView f12630i;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_select_country_code;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12628g = (ImageView) view.findViewById(R.id.image_choose);
        this.f12629h = (TextView) view.findViewById(R.id.tv_country_code);
        this.f12630i = (TextView) view.findViewById(R.id.tv_country_name);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CountryCodeBean countryCodeBean, int i) {
        super.mo9233a((SelectCountryCodeVHDelegate) countryCodeBean, i);
        if (countryCodeBean != null) {
            try {
                this.f12629h.setText(String.valueOf(countryCodeBean.getValue()));
                this.f12630i.setText(CustomWordUtil.m9462a(countryCodeBean.getLabel()));
                if (countryCodeBean.isSelected()) {
                    this.f12628g.setVisibility(0);
                } else {
                    this.f12628g.setVisibility(4);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
