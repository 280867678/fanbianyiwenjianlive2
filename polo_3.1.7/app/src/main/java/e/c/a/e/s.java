package e.c.a.e;

import android.view.View;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.banner.XBanner;
import e.c.a.k.i;
import e.f.a.b.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: BannerVHDelegate.java */
/* loaded from: classes.dex */
public class s extends d<BannerDataBean> {

    /* renamed from: g  reason: collision with root package name */
    public XBanner f8228g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_app_center_banner;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8228g = (XBanner) view.findViewById(R.id.banner);
        i.a(b(), this.f8228g);
    }

    public void a(BannerDataBean bannerDataBean, int i2) {
        super.a((s) bannerDataBean, i2);
        if (bannerDataBean != null) {
            try {
                List<AdBannerBean> adBannerBeans = bannerDataBean.getAdBannerBeans();
                if (adBannerBeans != null && !adBannerBeans.isEmpty()) {
                    i.a(b(), this.f8228g, R.layout.xbanner_item_image, adBannerBeans);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
