package e.c.a.e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blmvl.blvl.bean.ProductPayBean;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.e0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: BuyMemberVHDelegate.java */
/* loaded from: classes.dex */
public class u extends d<ProductPayBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8250g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_buy_member;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8250g = (ImageView) view.findViewById(R.id.img_bg);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8250g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((e0.b(b()) - (n.a(b(), 15) * 2)) * 11) / 35;
    }

    public void a(ProductPayBean productPayBean, int i2) {
        super.a((u) productPayBean, i2);
        if (productPayBean != null) {
            try {
                s.a(e.c.a.k.n.a(productPayBean.getImg()), this.f8250g, (int) R.drawable.bg_square_default);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
