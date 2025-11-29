package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.s0 */
/* loaded from: classes.dex */
public class HotVideoListVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12581g;

    /* renamed from: h */
    public TextView f12582h;

    /* renamed from: i */
    public CustomTextView f12583i;

    /* renamed from: j */
    public RoundedImageView f12584j;

    /* renamed from: k */
    public TextView f12585k;

    /* renamed from: l */
    public CustomTextView f12586l;

    public HotVideoListVHDelegate(BaseListViewAdapter baseListViewAdapter) {
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_hot_video_list;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        try {
            this.f12581g = (RoundedImageView) view.findViewById(R.id.img_cover);
            this.f12582h = (TextView) view.findViewById(R.id.tv_title);
            this.f12583i = (CustomTextView) view.findViewById(R.id.tv_top);
            this.f12584j = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f12585k = (TextView) view.findViewById(R.id.tv_name);
            this.f12586l = (CustomTextView) view.findViewById(R.id.tv_like_num);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        try {
            if (i == 0) {
                this.f12583i.setBackgroundResource(R.mipmap.ic_top_1);
            } else if (i == 1) {
                this.f12583i.setBackgroundResource(R.mipmap.ic_top_2);
            } else if (i == 2) {
                this.f12583i.setBackgroundResource(R.mipmap.ic_top_3);
            } else {
                this.f12583i.setBackgroundResource(R.mipmap.ic_top_other);
            }
            this.f12583i.setText(String.format("TOP%s", String.valueOf(i + 1)));
            if (videoBean != null) {
                this.f12582h.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                ImgLoader.m9425b(m9232b(), ImgUrlUtil.m9418a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.f12581g, R.drawable.bg_cover_default_horizontal);
                if (videoBean.getUser() != null) {
                    ImgLoader.m9426b(m9232b(), videoBean.getUser().getAvatar_url(), this.f12584j);
                    this.f12585k.setText(videoBean.getUser().getNickname());
                }
                this.f12586l.setText(NumberUtil.m9067a(videoBean.getLike(), 2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
