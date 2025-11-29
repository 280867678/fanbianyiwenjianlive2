package e.c.a.e;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.adapter.MainVideoBodyItemAdapter;
import com.blmvl.blvl.bean.MainVideoBodyDiscoverItemBean;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.blmvl.blvl.bean.MainVideoBodyTagItemBean;
import com.blmvl.blvl.bean.MainVideoFeaturedBodyBean;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.f.a.b.d;
import e.f.a.d.n;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoBodyVHDelegate.java */
/* loaded from: classes.dex */
public class b1 extends d<MainVideoFeaturedBodyBean> {

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f8070g;

    /* renamed from: h  reason: collision with root package name */
    public MainVideoBodyItemAdapter f8071h;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_body;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8070g = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f8070g.setLayoutManager(new GridLayoutManager(b(), 3));
        this.f8070g.addItemDecoration(new GridSpacingItemDecoration(3, n.a(b(), 8), true, false, true));
        this.f8071h = new MainVideoBodyItemAdapter();
        this.f8070g.setAdapter(this.f8071h);
    }

    public void a(MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean, int i2) {
        super.a((b1) mainVideoFeaturedBodyBean, i2);
        if (mainVideoFeaturedBodyBean != null) {
            try {
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (!(mainVideoFeaturedBodyBean.getItem() == null || mainVideoFeaturedBodyBean.getItem().isEmpty())) {
                String type = mainVideoFeaturedBodyBean.getType();
                char c2 = 65535;
                switch (type.hashCode()) {
                    case -1095463966:
                        if (type.equals("fa_xian")) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case -1077891227:
                        if (type.equals("mei_ri")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -376920941:
                        if (type.equals("dou_xi_huan")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 99149761:
                        if (type.equals("he_ji")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 732165007:
                        if (type.equals("biao_qian")) {
                            c2 = 4;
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
                if (c2 == 0 || c2 == 1 || c2 == 2) {
                    try {
                        List<VideoBean> javaList = mainVideoFeaturedBodyBean.getItem().toJavaList(VideoBean.class);
                        for (VideoBean videoBean : javaList) {
                            videoBean.setViewRenderType(1);
                        }
                        this.f8071h.refreshAddItems(javaList);
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                } else if (c2 == 3) {
                    try {
                        List<MainVideoBodySetItemBean> javaList2 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodySetItemBean.class);
                        for (MainVideoBodySetItemBean mainVideoBodySetItemBean : javaList2) {
                            mainVideoBodySetItemBean.setViewRenderType(2);
                        }
                        this.f8071h.refreshAddItems(javaList2);
                        return;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return;
                    }
                } else if (c2 == 4) {
                    try {
                        List<MainVideoBodyTagItemBean> javaList3 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodyTagItemBean.class);
                        for (MainVideoBodyTagItemBean mainVideoBodyTagItemBean : javaList3) {
                            mainVideoBodyTagItemBean.setViewRenderType(3);
                        }
                        this.f8071h.refreshAddItems(javaList3);
                        return;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return;
                    }
                } else if (c2 == 5) {
                    try {
                        List<MainVideoBodyDiscoverItemBean> javaList4 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodyDiscoverItemBean.class);
                        for (MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean : javaList4) {
                            mainVideoBodyDiscoverItemBean.setViewRenderType(4);
                        }
                        this.f8071h.refreshAddItems(javaList4);
                        return;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        return;
                    }
                } else {
                    return;
                }
                e2.printStackTrace();
            }
        }
    }
}
