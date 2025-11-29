package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;

/* renamed from: e.c.a.e.t */
/* loaded from: classes.dex */
public class BoughtVideoVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12599g;

    /* renamed from: h */
    public CustomTextView f12600h;

    /* renamed from: i */
    public CustomTextView f12601i;

    /* renamed from: j */
    public TextView f12602j;

    /* renamed from: k */
    public TextView f12603k;

    /* renamed from: l */
    public TextView f12604l;

    /* renamed from: b */
    public final void m10023b(View view) {
        this.f12599g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12601i = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12600h = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12602j = (TextView) view.findViewById(R.id.tv_title);
        this.f12603k = (TextView) view.findViewById(R.id.tv_author);
        this.f12604l = (TextView) view.findViewById(R.id.tv_coin_num);
        CustomLayoutParamsUtil.m9473a(m9232b(), (ImageView) this.f12599g);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_bought_video;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10023b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((BoughtVideoVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                this.f12602j.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                if (videoBean.getUser() == null || TextUtils.isEmpty(videoBean.getUser().getNickname())) {
                    this.f12603k.setText("");
                } else {
                    this.f12603k.setText(String.format("作者：%s", videoBean.getUser().getNickname()));
                }
                ImgLoader.m9425b(m9232b(), CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12599g, R.drawable.bg_cover_default_horizontal);
                this.f12601i.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
                this.f12600h.setText(CustomWordUtil.m9462a(videoBean.getDuration_str()));
                this.f12604l.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
