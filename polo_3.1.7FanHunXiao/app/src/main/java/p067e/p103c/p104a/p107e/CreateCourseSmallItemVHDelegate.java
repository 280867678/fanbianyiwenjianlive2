package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.bean.CreateCourseItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;

/* renamed from: e.c.a.e.y */
/* loaded from: classes.dex */
public class CreateCourseSmallItemVHDelegate extends VHDelegateImpl<CreateCourseItemBean> {

    /* renamed from: g */
    public RoundedImageView f12690g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_create_course;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12690g = (RoundedImageView) view.findViewById(R.id.img_cover);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f12690g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((ScreenUtil.m9202b(m9232b()) - (DpUtil.m9101a(m9232b(), 15) * 3)) / 2) * 8) / 17;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CreateCourseItemBean createCourseItemBean, int i) {
        super.mo9233a((CreateCourseSmallItemVHDelegate) createCourseItemBean, i);
        try {
            ImgLoader.m9424b(CustomWordUtil.m9462a(createCourseItemBean.getBg()), this.f12690g, (int) R.drawable.bg_cover_default_horizontal);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, CreateCourseItemBean createCourseItemBean, int i) {
        super.mo9235a(view, (View) createCourseItemBean, i);
        if (createCourseItemBean != null) {
            try {
                if (!TextUtils.isEmpty(createCourseItemBean.getUrl())) {
                    WebViewActivity.m20642a(m9232b(), createCourseItemBean.getUrl());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
