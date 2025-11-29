package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.bean.MainVideoBodyTagItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.z0 */
/* loaded from: classes.dex */
public class MainVideoBodyTagItemVHDelegate extends VHDelegateImpl<MainVideoBodyTagItemBean> {

    /* renamed from: g */
    public RoundedImageView f12710g;

    /* renamed from: h */
    public TextView f12711h;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_tag_item;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12710g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12711h = (TextView) view.findViewById(R.id.tv_title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        CustomLayoutParamsUtil.m9471c(m9232b(), this.f12710g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MainVideoBodyTagItemBean mainVideoBodyTagItemBean, int i) {
        super.mo9233a((MainVideoBodyTagItemVHDelegate) mainVideoBodyTagItemBean, i);
        if (mainVideoBodyTagItemBean != null) {
            try {
                ImgLoader.m9425b(m9232b(), CustomWordUtil.m9462a(mainVideoBodyTagItemBean.getImg_url_full()), this.f12710g, R.drawable.bg_cover_default_horizontal);
                if (!TextUtils.isEmpty(mainVideoBodyTagItemBean.getName())) {
                    this.f12711h.setText(String.format("#%s", CustomWordUtil.m9462a(mainVideoBodyTagItemBean.getName())));
                } else {
                    this.f12711h.setText("");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, MainVideoBodyTagItemBean mainVideoBodyTagItemBean, int i) {
        super.mo9235a(view, (View) mainVideoBodyTagItemBean, i);
        try {
            if (!TextUtils.isEmpty(mainVideoBodyTagItemBean.getName())) {
                TagVideoActivity.m20797a(m9232b(), mainVideoBodyTagItemBean.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
