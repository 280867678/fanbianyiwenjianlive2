package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;

/* renamed from: e.c.a.e.g1 */
/* loaded from: classes.dex */
public class MyBoughtVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public TextView f12414g;

    /* renamed from: h */
    public TextView f12415h;

    /* renamed from: i */
    public RoundedImageView f12416i;

    /* renamed from: j */
    public RoundedImageView f12417j;

    /* renamed from: k */
    public TextView f12418k;

    /* renamed from: l */
    public CustomTextView f12419l;

    /* renamed from: m */
    public CustomTextView f12420m;

    /* renamed from: b */
    public final void m10124b(View view) {
        this.f12414g = (TextView) view.findViewById(R.id.tv_title);
        this.f12415h = (TextView) view.findViewById(R.id.tv_like_num);
        this.f12416i = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12417j = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12418k = (TextView) view.findViewById(R.id.tv_name);
        this.f12419l = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12420m = (CustomTextView) view.findViewById(R.id.tv_coin_num);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_my_bought;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10124b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, VideoBean videoBean, int i) {
        super.mo9235a(view, (View) videoBean, i);
        if (ObjUtil.m9224a(videoBean)) {
            JumpUtil.m9417a().m9414a(m9232b(), videoBean.getId());
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((MyBoughtVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                if (!TextUtils.isEmpty(videoBean.getTitle())) {
                    this.f12414g.setText(videoBean.getTitle());
                }
                this.f12415h.setText(NumberUtil.m9066a(String.valueOf(videoBean.getLike()), 2));
                ImgLoader.m9424b(CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12416i, (int) R.drawable.bg_cover_default_horizontal);
                this.f12419l.setText(String.format("%s%s", NumberUtil.m9067a(videoBean.getRating(), 1), "次播放"));
                if (videoBean.getCoins() > 0) {
                    this.f12420m.setVisibility(0);
                    this.f12420m.setText(String.valueOf(videoBean.getCoins()));
                } else {
                    this.f12420m.setVisibility(4);
                }
                if (videoBean.getUser() != null) {
                    this.f12418k.setText(CustomWordUtil.m9462a(videoBean.getUser().getNickname()));
                    ImgLoader.m9426b(m9232b(), CustomWordUtil.m9462a(videoBean.getUser().getAvatar_url()), this.f12417j);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
