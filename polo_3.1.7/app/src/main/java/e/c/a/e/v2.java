package e.c.a.e;

import android.view.View;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.banner.XBanner;
import e.c.a.k.i;
import e.f.a.b.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoSortBannerVHDelegate.java */
/* loaded from: classes.dex */
public class v2 extends d<BannerDataBean> {

    /* renamed from: g  reason: collision with root package name */
    public XBanner f8274g;

    public final void b(View view) {
        this.f8274g = (XBanner) view.findViewById(R.id.banner);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_sort_banner;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
        this.f8274g.setVisibility(8);
        i.a(b(), this.f8274g);
    }

    public void a(BannerDataBean bannerDataBean, int i2) {
        super.a((v2) bannerDataBean, i2);
        if (bannerDataBean != null) {
            try {
                List<AdBannerBean> adBannerBeans = bannerDataBean.getAdBannerBeans();
                if (adBannerBeans != null && !adBannerBeans.isEmpty()) {
                    i.a(b(), this.f8274g, R.layout.xbanner_item_image, adBannerBeans);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
