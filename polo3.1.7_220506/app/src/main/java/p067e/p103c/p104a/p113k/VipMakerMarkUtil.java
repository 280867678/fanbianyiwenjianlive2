package p067e.p103c.p104a.p113k;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.UserBean;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.k.h0 */
/* loaded from: classes.dex */
public class VipMakerMarkUtil {
    /* renamed from: a */
    public static int m9497a(int i) {
        if (i == 1) {
            return R.mipmap.ic_vip_month;
        }
        if (i == 2) {
            return R.mipmap.ic_vip_season;
        }
        if (i == 3) {
            return R.mipmap.ic_vip_year;
        }
        if (i == 4) {
            return R.mipmap.ic_vip_forever;
        }
        return 0;
    }

    /* renamed from: a */
    public static void m9496a(ImageView imageView, UserBean userBean) {
        try {
            if (userBean.getIs_vip() == 0 && userBean.getAuth_level() == 0) {
                imageView.setVisibility(8);
            } else if (userBean.getAuth_level() > 0) {
                imageView.setVisibility(0);
                imageView.setImageResource(R.mipmap.ic_video_maker_level_small);
            } else if (userBean.getIs_vip() == 1 && userBean.getVip_level() > 0) {
                imageView.setVisibility(0);
                imageView.setImageResource(m9494b(userBean.getVip_level()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static int m9494b(int i) {
        if (i == 1) {
            return R.mipmap.ic_vip_month_small;
        }
        if (i == 2) {
            return R.mipmap.ic_vip_season_small;
        }
        if (i == 3) {
            return R.mipmap.ic_vip_year_small;
        }
        if (i == 4) {
            return R.mipmap.ic_vip_forever_small;
        }
        return 0;
    }

    /* renamed from: b */
    public static void m9493b(ImageView imageView, UserBean userBean) {
        try {
            if (userBean.getIs_vip() == 0 && userBean.getAuth_status() == 0) {
                imageView.setVisibility(8);
            } else if (userBean.getAuth_status() == 1) {
                imageView.setVisibility(0);
                imageView.setImageResource(R.mipmap.ic_video_maker_level_small);
            } else if (userBean.getIs_vip() == 1 && userBean.getVip_level() > 0) {
                imageView.setVisibility(0);
                imageView.setImageResource(m9494b(userBean.getVip_level()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static String m9492c(int i) {
        return i == 1 ? "月度會員" : i == 2 ? "季度會員" : i == 3 ? "年度會員" : i == 4 ? "永久會員" : "免費會員";
    }

    /* renamed from: a */
    public static void m9495a(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, UserBean userBean) {
        try {
            if (userBean.getIs_vip() == 0 && userBean.getAuth_level() == 0) {
                linearLayout.setVisibility(8);
                return;
            }
            if (userBean.getIs_vip() != 1 || userBean.getVip_level() <= 0) {
                imageView.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                imageView.setVisibility(0);
                imageView.setImageResource(m9497a(userBean.getVip_level()));
            }
            if (userBean.getAuth_level() > 0) {
                linearLayout.setVisibility(0);
                linearLayout2.setVisibility(0);
                textView.setText(String.format("%s%s", "UP主LV.", String.valueOf(userBean.getAuth_level())));
            } else {
                linearLayout2.setVisibility(8);
            }
            if (imageView.getVisibility() == 8 && linearLayout2.getVisibility() == 8) {
                linearLayout.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
