package p067e.p103c.p104a.p107e;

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
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.c1 */
/* loaded from: classes.dex */
public class MainVideoFunVHDelegate extends VHDelegateImpl<MainVideoFunIconBean> {

    /* renamed from: g */
    public ImageView f12358g;

    /* renamed from: h */
    public TextView f12359h;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_mid_fun;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12358g = (ImageView) view.findViewById(R.id.img_fun);
        this.f12359h = (TextView) view.findViewById(R.id.tv_fun);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MainVideoFunIconBean mainVideoFunIconBean, int i) {
        super.mo9233a((MainVideoFunVHDelegate) mainVideoFunIconBean, i);
        if (mainVideoFunIconBean != null) {
            try {
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getIcon())) {
                    ImgLoader.m9431a(m9232b(), mainVideoFunIconBean.getIcon(), this.f12358g);
                }
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getName())) {
                    this.f12359h.setText(mainVideoFunIconBean.getName());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, MainVideoFunIconBean mainVideoFunIconBean, int i) {
        super.mo9235a(view, (View) mainVideoFunIconBean, i);
        if (mainVideoFunIconBean != null) {
            try {
                if (!TextUtils.isEmpty(mainVideoFunIconBean.getType())) {
                    String type = mainVideoFunIconBean.getType();
                    char c = 65535;
                    switch (type.hashCode()) {
                        case -981520537:
                            if (type.equals("find-video")) {
                                c = 2;
                                break;
                            }
                            break;
                        case -934952213:
                            if (type.equals("rebang")) {
                                c = 4;
                                break;
                            }
                            break;
                        case -690912177:
                            if (type.equals("zuixin")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -235368425:
                            if (type.equals("up-study")) {
                                c = 3;
                                break;
                            }
                            break;
                        case 95354622:
                            if (type.equals("daren")) {
                                c = 5;
                                break;
                            }
                            break;
                        case 1655054676:
                            if (type.equals("diamond")) {
                                c = 1;
                                break;
                            }
                            break;
                    }
                    if (c == 0) {
                        LatestUploadActivity.m21065a(m9232b());
                    } else if (c == 1) {
                        CoinVideoActivity.m21226a(m9232b());
                    } else if (c == 2) {
                        DiscoverVideoActivity.m21169a(m9232b());
                    } else if (c == 3) {
                        CreateCourseActivity.m21219a(m9232b());
                    } else if (c == 4) {
                        VideoHotRankActivity.m20671a(m9232b(), 0);
                    } else if (c == 5) {
                        VideoCreatorActivity.m20725a(m9232b(), 0);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
