package p067e.p103c.p104a.p107e;

import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.adapter.MainVideoBodyItemAdapter;
import com.blmvl.blvl.bean.MainVideoBodyDiscoverItemBean;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.blmvl.blvl.bean.MainVideoBodyTagItemBean;
import com.blmvl.blvl.bean.MainVideoFeaturedBodyBean;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import java.util.List;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.b1 */
/* loaded from: classes.dex */
public class MainVideoBodyVHDelegate extends VHDelegateImpl<MainVideoFeaturedBodyBean> {

    /* renamed from: g */
    public RecyclerView f12328g;

    /* renamed from: h */
    public MainVideoBodyItemAdapter f12329h;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_body;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12328g = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f12328g.setLayoutManager(new GridLayoutManager(m9232b(), 3));
        this.f12328g.addItemDecoration(new GridSpacingItemDecoration(3, DpUtil.m9101a(m9232b(), 8), true, false, true));
        this.f12329h = new MainVideoBodyItemAdapter();
        this.f12328g.setAdapter(this.f12329h);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean, int i) {
        super.mo9233a((MainVideoBodyVHDelegate) mainVideoFeaturedBodyBean, i);
        if (mainVideoFeaturedBodyBean != null) {
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!(mainVideoFeaturedBodyBean.getItem() == null || mainVideoFeaturedBodyBean.getItem().isEmpty())) {
                String type = mainVideoFeaturedBodyBean.getType();
                char c = 65535;
                switch (type.hashCode()) {
                    case -1095463966:
                        if (type.equals("fa_xian")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -1077891227:
                        if (type.equals("mei_ri")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -376920941:
                        if (type.equals("dou_xi_huan")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 99149761:
                        if (type.equals("he_ji")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 732165007:
                        if (type.equals("biao_qian")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 1844880608:
                        if (type.equals("dou_mai")) {
                            c = 1;
                            break;
                        }
                        break;
                }
                if (c == 0 || c == 1 || c == 2) {
                    try {
                        List<VideoBean> javaList = mainVideoFeaturedBodyBean.getItem().toJavaList(VideoBean.class);
                        for (VideoBean videoBean : javaList) {
                            videoBean.setViewRenderType(1);
                        }
                        this.f12329h.refreshAddItems(javaList);
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                } else if (c == 3) {
                    try {
                        List<MainVideoBodySetItemBean> javaList2 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodySetItemBean.class);
                        for (MainVideoBodySetItemBean mainVideoBodySetItemBean : javaList2) {
                            mainVideoBodySetItemBean.setViewRenderType(2);
                        }
                        this.f12329h.refreshAddItems(javaList2);
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                } else if (c == 4) {
                    try {
                        List<MainVideoBodyTagItemBean> javaList3 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodyTagItemBean.class);
                        for (MainVideoBodyTagItemBean mainVideoBodyTagItemBean : javaList3) {
                            mainVideoBodyTagItemBean.setViewRenderType(3);
                        }
                        this.f12329h.refreshAddItems(javaList3);
                        return;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return;
                    }
                } else if (c == 5) {
                    try {
                        List<MainVideoBodyDiscoverItemBean> javaList4 = mainVideoFeaturedBodyBean.getItem().toJavaList(MainVideoBodyDiscoverItemBean.class);
                        for (MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean : javaList4) {
                            mainVideoBodyDiscoverItemBean.setViewRenderType(4);
                        }
                        this.f12329h.refreshAddItems(javaList4);
                        return;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return;
                    }
                } else {
                    return;
                }
                e.printStackTrace();
            }
        }
    }
}
