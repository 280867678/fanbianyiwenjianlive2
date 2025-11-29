package e.c.a.k;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blmvl.blvl.bean.BannerSimpleModel;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.banner.DefaultPageTransformer;
import com.comod.baselib.view.banner.XBanner;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.u;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: CustomAdBannerUtil.java */
/* loaded from: classes.dex */
public class i {
    public static void a(Context context, XBanner xBanner) {
        ViewGroup.LayoutParams layoutParams = xBanner.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((e0.b(context) - (n.a(context, 12) * 2)) * 13) / 35;
    }

    public static void b(Context context, XBanner xBanner) {
        ViewGroup.LayoutParams layoutParams = xBanner.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (e0.b(context) * 4) / 25;
    }

    public static void c(Context context, XBanner xBanner) {
        ViewGroup.LayoutParams layoutParams = xBanner.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((e0.b(context) - (n.a(context, 12) * 2)) * 8) / 35;
    }

    public static void d(Context context, XBanner xBanner) {
        u.a(xBanner, e0.b(context), 75, 20);
    }

    public static /* synthetic */ void b(List list, Context context, XBanner xBanner, Object obj, View view, int i2) {
        try {
            AdBannerBean adBannerBean = (AdBannerBean) list.get(i2);
            if (adBannerBean != null) {
                u.a().a(context, adBannerBean.getType(), adBannerBean.getUrl());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void a(Context context, XBanner xBanner, int i2, List<AdBannerBean> list) {
        a(context, xBanner, i2, new DefaultPageTransformer(), list);
    }

    public static void a(final Context context, XBanner xBanner, int i2, ViewPager.PageTransformer pageTransformer, final List<AdBannerBean> list) {
        if (!(list == null || list.isEmpty())) {
            xBanner.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                arrayList.add(new BannerSimpleModel());
            }
            xBanner.setBannerData(i2, arrayList);
            xBanner.setCustomPageTransformer(pageTransformer);
            xBanner.a(new XBanner.d() { // from class: e.c.a.k.a
                @Override // com.comod.baselib.view.banner.XBanner.d
                public final void a(XBanner xBanner2, Object obj, View view, int i4) {
                    i.a(list, context, xBanner2, obj, view, i4);
                }
            });
            xBanner.setOnItemClickListener(new XBanner.c() { // from class: e.c.a.k.b
                @Override // com.comod.baselib.view.banner.XBanner.c
                public final void a(XBanner xBanner2, Object obj, View view, int i4) {
                    i.b(list, context, xBanner2, obj, view, i4);
                }
            });
        }
    }

    public static /* synthetic */ void a(List list, Context context, XBanner xBanner, Object obj, View view, int i2) {
        AdBannerBean adBannerBean = (AdBannerBean) list.get(i2);
        if (adBannerBean != null) {
            s.b(context, adBannerBean.getImgUrl(), (ImageView) view, R.drawable.bg_cover_default_horizontal);
        }
    }
}
