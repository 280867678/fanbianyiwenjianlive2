package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoMakerConditionsBean;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.r2 */
/* loaded from: classes.dex */
public class VideoMakerConditionsVHDelegate extends VHDelegateImpl<VideoMakerConditionsBean> {

    /* renamed from: g */
    public ImageView f12578g;

    /* renamed from: h */
    public TextView f12579h;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_maker_conditions;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12578g = (ImageView) view.findViewById(R.id.img_tag);
        this.f12579h = (TextView) view.findViewById(R.id.tv_title);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoMakerConditionsBean videoMakerConditionsBean, int i) {
        super.mo9233a((VideoMakerConditionsVHDelegate) videoMakerConditionsBean, i);
        if (videoMakerConditionsBean != null) {
            if (videoMakerConditionsBean.getReached() == 1) {
                this.f12578g.setImageResource(R.mipmap.ic_hook);
                this.f12579h.setTextColor(m9232b().getResources().getColor(R.color.color_d19754));
            } else {
                this.f12578g.setImageResource(R.mipmap.ic_cross);
                this.f12579h.setTextColor(m9232b().getResources().getColor(R.color.color_ff4a4a));
            }
            this.f12579h.setText(videoMakerConditionsBean.getTitle());
        }
    }
}
