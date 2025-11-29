package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blmvl.blvl.bean.ProductPayBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;

/* renamed from: e.c.a.e.u */
/* loaded from: classes.dex */
public class BuyMemberVHDelegate extends VHDelegateImpl<ProductPayBean> {

    /* renamed from: g */
    public ImageView f12624g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_buy_member;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12624g = (ImageView) view.findViewById(R.id.img_bg);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f12624g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((ScreenUtil.m9202b(m9232b()) - (DpUtil.m9101a(m9232b(), 15) * 2)) * 11) / 35;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(ProductPayBean productPayBean, int i) {
        super.mo9233a((BuyMemberVHDelegate) productPayBean, i);
        if (productPayBean != null) {
            try {
                ImgLoader.m9427a(CustomWordUtil.m9462a(productPayBean.getImg()), this.f12624g, (int) R.drawable.bg_square_default);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
