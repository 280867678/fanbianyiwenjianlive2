package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoCollectActivity;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.y0 */
/* loaded from: classes.dex */
public class MainVideoBodySetItemVHDelegate extends VHDelegateImpl<MainVideoBodySetItemBean> {

    /* renamed from: g */
    public ImageView f12691g;

    /* renamed from: h */
    public TextView f12692h;

    /* renamed from: i */
    public CustomTextView f12693i;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_set_item;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12691g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12692h = (TextView) view.findViewById(R.id.tv_title);
        this.f12693i = (CustomTextView) view.findViewById(R.id.tv_num);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        CustomLayoutParamsUtil.m9471c(m9232b(), this.f12691g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MainVideoBodySetItemBean mainVideoBodySetItemBean, int i) {
        super.mo9233a((MainVideoBodySetItemVHDelegate) mainVideoBodySetItemBean, i);
        if (mainVideoBodySetItemBean != null) {
            try {
                ImgLoader.m9425b(m9232b(), ImgUrlUtil.m9418a(mainVideoBodySetItemBean.getY_cover_url(), mainVideoBodySetItemBean.getImage_full()), this.f12691g, R.drawable.bg_cover_default_horizontal);
                this.f12692h.setText(CustomWordUtil.m9462a(mainVideoBodySetItemBean.getTitle()));
                this.f12693i.setText(String.format("%s部視頻", String.valueOf(mainVideoBodySetItemBean.getMv_number())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, MainVideoBodySetItemBean mainVideoBodySetItemBean, int i) {
        super.mo9235a(view, (View) mainVideoBodySetItemBean, i);
        if (!TextUtils.isEmpty(mainVideoBodySetItemBean.getTitle())) {
            VideoCollectActivity.m20767a(m9232b(), mainVideoBodySetItemBean.getTitle(), mainVideoBodySetItemBean.getId());
        }
    }
}
