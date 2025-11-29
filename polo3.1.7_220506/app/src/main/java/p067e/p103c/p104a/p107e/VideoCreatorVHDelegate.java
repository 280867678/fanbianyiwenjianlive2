package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.l2 */
/* loaded from: classes.dex */
public class VideoCreatorVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12508g;

    /* renamed from: h */
    public TextView f12509h;

    /* renamed from: b */
    public final void m10074b(View view) {
        this.f12508g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12509h = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_creator;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10074b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((VideoCreatorVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                ImgLoader.m9425b(m9232b(), WordUtil.m9084a(videoBean.getCover_thumb_url()), this.f12508g, R.drawable.bg_cover_default_horizontal);
                this.f12509h.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
