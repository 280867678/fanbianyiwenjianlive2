package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoDailyMoreActivity;
import com.blmvl.blvl.activity.VideoHotRankActivity;
import com.blmvl.blvl.bean.MainVideoFeaturedBodyBean;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoBodyTitleVHDelegate.java */
/* loaded from: classes.dex */
public class a1 extends d<MainVideoFeaturedBodyBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8055g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8056h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f8057i;
    public TextView j;
    public ImageView k;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_body_title;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8055g = (TextView) view.findViewById(R.id.tv_title);
        this.f8056h = (TextView) view.findViewById(R.id.tv_sub_title);
        this.f8057i = (ImageView) view.findViewById(R.id.img_type);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_title);
        this.j = (TextView) view.findViewById(R.id.tv_more);
        this.k = (ImageView) view.findViewById(R.id.img_more);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
    }

    public void a(MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean, int i2) {
        super.a((a1) mainVideoFeaturedBodyBean, i2);
        if (mainVideoFeaturedBodyBean != null) {
            if (!TextUtils.isEmpty(mainVideoFeaturedBodyBean.getName())) {
                this.f8055g.setText(mainVideoFeaturedBodyBean.getName());
            } else {
                this.f8055g.setText("");
            }
            if (!TextUtils.isEmpty(mainVideoFeaturedBodyBean.getSubName())) {
                this.f8056h.setText(mainVideoFeaturedBodyBean.getSubName());
            } else {
                this.f8056h.setText("");
            }
            if (!TextUtils.isEmpty(mainVideoFeaturedBodyBean.getIcon())) {
                s.a(b(), mainVideoFeaturedBodyBean.getIcon(), this.f8057i, R.drawable.bg_rectangle_color_f5_radius_5);
            }
            if (!TextUtils.isEmpty(mainVideoFeaturedBodyBean.getType())) {
                String type = mainVideoFeaturedBodyBean.getType();
                char c2 = 65535;
                switch (type.hashCode()) {
                    case -1077891227:
                        if (type.equals("mei_ri")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -411724099:
                        if (type.equals("hot_topic")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case -376920941:
                        if (type.equals("dou_xi_huan")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 1844880608:
                        if (type.equals("dou_mai")) {
                            c2 = 1;
                            break;
                        }
                        break;
                }
                if (c2 == 0 || c2 == 1 || c2 == 2 || c2 == 3) {
                    this.j.setVisibility(0);
                    this.k.setVisibility(0);
                }
            }
        }
    }

    public void a(View view, MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean, int i2) {
        super.a(view, (View) mainVideoFeaturedBodyBean, i2);
        if (!TextUtils.isEmpty(mainVideoFeaturedBodyBean.getType())) {
            String type = mainVideoFeaturedBodyBean.getType();
            char c2 = 65535;
            switch (type.hashCode()) {
                case -1077891227:
                    if (type.equals("mei_ri")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -411724099:
                    if (type.equals("hot_topic")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -376920941:
                    if (type.equals("dou_xi_huan")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1844880608:
                    if (type.equals("dou_mai")) {
                        c2 = 1;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                VideoDailyMoreActivity.a(b());
            } else if (c2 == 1) {
                VideoHotRankActivity.a(b(), 1);
            } else if (c2 == 2) {
                VideoHotRankActivity.a(b(), 0);
            } else if (c2 == 3) {
                VideoHotRankActivity.a(b(), 2);
            }
        }
    }
}
