package p067e.p103c.p104a.p107e;

import android.view.View;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.banner.XBanner;
import java.util.List;
import p067e.p103c.p104a.p113k.CustomAdBannerUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.v2 */
/* loaded from: classes.dex */
public class VideoSortBannerVHDelegate extends VHDelegateImpl<BannerDataBean> {

    /* renamed from: g */
    public XBanner f12661g;

    /* renamed from: b */
    public final void m9985b(View view) {
        this.f12661g = (XBanner) view.findViewById(R.id.banner);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_sort_banner;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9985b(view);
        this.f12661g.setVisibility(8);
        CustomAdBannerUtil.m9491a(m9232b(), this.f12661g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(BannerDataBean bannerDataBean, int i) {
        super.mo9233a((VideoSortBannerVHDelegate) bannerDataBean, i);
        if (bannerDataBean != null) {
            try {
                List<AdBannerBean> adBannerBeans = bannerDataBean.getAdBannerBeans();
                if (adBannerBeans != null && !adBannerBeans.isEmpty()) {
                    CustomAdBannerUtil.m9489a(m9232b(), this.f12661g, R.layout.xbanner_item_image, adBannerBeans);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
