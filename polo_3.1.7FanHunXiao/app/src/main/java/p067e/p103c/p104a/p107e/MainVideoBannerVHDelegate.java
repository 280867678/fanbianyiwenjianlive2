package p067e.p103c.p104a.p107e;

import android.view.View;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.banner.XBanner;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomAdBannerUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.w0 */
/* loaded from: classes.dex */
public class MainVideoBannerVHDelegate extends VHDelegateImpl<BannerDataBean> {

    /* renamed from: g */
    public XBanner f12664g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_banner;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12664g = (XBanner) view.findViewById(R.id.banner);
        CustomAdBannerUtil.m9491a(m9232b(), this.f12664g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(BannerDataBean bannerDataBean, int i) {
        super.mo9233a((MainVideoBannerVHDelegate) bannerDataBean, i);
        try {
            List<AdBannerBean> adBannerBeans = bannerDataBean.getAdBannerBeans();
            if (adBannerBeans != null && !adBannerBeans.isEmpty()) {
                CustomAdBannerUtil.m9489a(m9232b(), this.f12664g, R.layout.xbanner_item_image, adBannerBeans);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
