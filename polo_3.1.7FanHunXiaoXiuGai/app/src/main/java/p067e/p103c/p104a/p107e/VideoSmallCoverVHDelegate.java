package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* renamed from: e.c.a.e.u2 */
/* loaded from: classes.dex */
public class VideoSmallCoverVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12631g;

    /* renamed from: h */
    public CustomTextView f12632h;

    /* renamed from: i */
    public CustomTextView f12633i;

    /* renamed from: j */
    public TextView f12634j;

    /* renamed from: b */
    public final void m10008b(View view) {
        this.f12631g = (RoundedImageView) view.findViewById(R.id.img_cover);
        CustomLayoutParamsUtil.m9472b(m9232b(), this.f12631g);
        this.f12632h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12633i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.f12634j = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_small_cover;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10008b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((VideoSmallCoverVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                this.f12634j.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                this.f12633i.setText(NumberUtil.m9066a(String.valueOf(videoBean.getLike()), 1));
                this.f12632h.setText(String.format("%s%s", NumberUtil.m9067a(videoBean.getRating(), 1), "次播放"));
                ImgLoader.m9424b(CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12631g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, VideoBean videoBean, int i) {
        super.mo9235a(view, (View) videoBean, i);
        if (ObjUtil.m9224a(videoBean)) {
            JumpUtil.m9417a().m9414a(m9232b(), videoBean.getId());
        }
    }
}
