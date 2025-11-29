package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.b0 */
/* loaded from: classes.dex */
public class CreateVideoCollectAddVideoVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12324g;

    /* renamed from: h */
    public CustomTextView f12325h;

    /* renamed from: i */
    public CustomTextView f12326i;

    /* renamed from: j */
    public TextView f12327j;

    /* renamed from: b */
    public final void m10169b(View view) {
        this.f12324g = (RoundedImageView) view.findViewById(R.id.img_cover);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f12324g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((ScreenUtil.m9202b(m9232b()) - (DpUtil.m9101a(m9232b(), 12) * 3)) / 2) * 9) / 16;
        this.f12324g.setLayoutParams(layoutParams);
        this.f12325h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12325h.setVisibility(8);
        this.f12326i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12327j = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_create_video_collect_add_video;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10169b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((CreateVideoCollectAddVideoVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                this.f12326i.setText(CustomWordUtil.m9462a(videoBean.getDuration_str()));
                this.f12325h.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
                this.f12327j.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                ImgLoader.m9424b(CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12324g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
