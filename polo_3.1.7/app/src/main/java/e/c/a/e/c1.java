package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.CoinVideoActivity;
import com.blmvl.blvl.activity.CreateCourseActivity;
import com.blmvl.blvl.activity.DiscoverVideoActivity;
import com.blmvl.blvl.activity.LatestUploadActivity;
import com.blmvl.blvl.activity.VideoCreatorActivity;
import com.blmvl.blvl.activity.VideoHotRankActivity;
import com.blmvl.blvl.bean.MainVideoFunIconBean;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoFunVHDelegate.java */
/* loaded from: classes.dex */
public class c1 extends d<MainVideoFunIconBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8083g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8084h;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_mid_fun;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8083g = (ImageView) view.findViewById(R.id.img_fun);
        this.f8084h = (TextView) view.findViewById(R.id.tv_fun);
    }

    public void a(MainVideoFunIconBean mainVideoFunIconBean, int i2) {
        super.a((c1) mainVideoFunIconBean, i2);
        if (mainVideoFunIconBean != null) {
            try {
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getIcon())) {
                    s.a(b(), mainVideoFunIconBean.getIcon(), this.f8083g);
                }
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getName())) {
                    this.f8084h.setText(mainVideoFunIconBean.getName());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, MainVideoFunIconBean mainVideoFunIconBean, int i2) {
        super.a(view, (View) mainVideoFunIconBean, i2);
        if (mainVideoFunIconBean != null) {
            try {
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getType())) {
                    String type = mainVideoFunIconBean.getType();
                    char c2 = 65535;
                    switch (type.hashCode()) {
                        case -981520537:
                            if (type.equals("find-video")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -934952213:
                            if (type.equals("rebang")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case -690912177:
                            if (type.equals("zuixin")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case -235368425:
                            if (type.equals("up-study")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 95354622:
                            if (type.equals("daren")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case 1655054676:
                            if (type.equals("diamond")) {
                                c2 = 1;
                                break;
                            }
                            break;
                    }
                    if (c2 == 0) {
                        LatestUploadActivity.a(b());
                    } else if (c2 == 1) {
                        CoinVideoActivity.a(b());
                    } else if (c2 == 2) {
                        DiscoverVideoActivity.a(b());
                    } else if (c2 == 3) {
                        CreateCourseActivity.a(b());
                    } else if (c2 == 4) {
                        VideoHotRankActivity.a(b(), 0);
                    } else if (c2 == 5) {
                        VideoCreatorActivity.a(b(), 0);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
