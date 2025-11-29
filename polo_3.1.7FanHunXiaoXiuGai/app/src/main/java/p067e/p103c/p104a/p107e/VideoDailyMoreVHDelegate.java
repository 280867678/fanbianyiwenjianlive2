package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* renamed from: e.c.a.e.o2 */
/* loaded from: classes.dex */
public class VideoDailyMoreVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public ImageView f12536g;

    /* renamed from: h */
    public CustomTextView f12537h;

    /* renamed from: i */
    public TextView f12538i;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_daily_more;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12536g = (ImageView) view.findViewById(R.id.img_cover);
        this.f12537h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12538i = (TextView) view.findViewById(R.id.tv_title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        CustomLayoutParamsUtil.m9471c(m9232b(), this.f12536g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((VideoDailyMoreVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                ImgLoader.m9425b(m9232b(), ImgUrlUtil.m9418a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.f12536g, R.drawable.bg_cover_default_horizontal);
                this.f12538i.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                this.f12537h.setText(NumberUtil.m9067a(videoBean.getRating(), 2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, VideoBean videoBean, int i) {
        super.mo9235a(view, (View) videoBean, i);
        try {
            if (ObjUtil.m9224a(videoBean)) {
                JumpUtil.m9417a().m9414a(m9232b(), videoBean.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
