package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.f2 */
/* loaded from: classes.dex */
public class VideoCollectVideoListEditVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public CheckBox f12394g;

    /* renamed from: h */
    public RoundedImageView f12395h;

    /* renamed from: i */
    public CustomTextView f12396i;

    /* renamed from: j */
    public CustomTextView f12397j;

    /* renamed from: k */
    public TextView f12398k;

    /* renamed from: l */
    public TextView f12399l;

    /* renamed from: m */
    public int f12400m;

    /* renamed from: n */
    public ImageView f12401n;

    /* renamed from: o */
    public CustomTextView f12402o;

    public VideoCollectVideoListEditVHDelegate(int i) {
        this.f12400m = i;
    }

    /* renamed from: b */
    public final void m10133b(View view) {
        this.f12394g = (CheckBox) view.findViewById(R.id.checkbox);
        this.f12395h = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12396i = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12397j = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12398k = (TextView) view.findViewById(R.id.tv_title);
        this.f12399l = (TextView) view.findViewById(R.id.tv_num);
        this.f12401n = (ImageView) view.findViewById(R.id.img_drag_tag);
        int i = this.f12400m;
        if (i == 1 || i == 2) {
            this.f12394g.setVisibility(0);
            this.f12401n.setVisibility(8);
        } else {
            this.f12394g.setVisibility(8);
            this.f12401n.setVisibility(0);
        }
        this.f12402o = (CustomTextView) view.findViewById(R.id.tv_like_num);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_collect_video_list_edit;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10133b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((VideoCollectVideoListEditVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                this.f12398k.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                this.f12397j.setText(CustomWordUtil.m9462a(videoBean.getDuration_str()));
                if (this.f12400m == 1 || this.f12400m == 2) {
                    this.f12394g.setChecked(videoBean.isSelected());
                }
                if (videoBean.getCoins() > 0) {
                    this.f12399l.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
                    this.f12399l.setTextColor(m9232b().getResources().getColor(R.color.color_d2a152));
                } else {
                    this.f12399l.setText(m9232b().getString(R.string.str_free));
                    this.f12399l.setTextColor(m9232b().getResources().getColor(R.color.third_text_color));
                }
                this.f12396i.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
                ImgLoader.m9424b(CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12395h, (int) R.drawable.bg_cover_default_horizontal);
                this.f12402o.setText(NumberUtil.m9066a(String.valueOf(videoBean.getLike()), 2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
