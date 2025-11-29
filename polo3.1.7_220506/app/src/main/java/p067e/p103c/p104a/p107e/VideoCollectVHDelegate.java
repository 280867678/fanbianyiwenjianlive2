package p067e.p103c.p104a.p107e;

import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.adapter.VideoCollectAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.ImgUrlUtil;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.e2 */
/* loaded from: classes.dex */
public class VideoCollectVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12381g;

    /* renamed from: h */
    public TextView f12382h;

    /* renamed from: i */
    public CustomTextView f12383i;

    /* renamed from: j */
    public CustomTextView f12384j;

    /* renamed from: k */
    public LinearLayout f12385k;

    /* renamed from: l */
    public int f12386l;

    public VideoCollectVHDelegate(VideoCollectAdapter videoCollectAdapter, int i) {
        this.f12386l = i;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_collect;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12381g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12382h = (TextView) view.findViewById(R.id.tv_title);
        this.f12383i = (CustomTextView) view.findViewById(R.id.tv_length);
        this.f12384j = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.f12385k = (LinearLayout) view.findViewById(R.id.layout_root);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((VideoCollectVHDelegate) videoBean, i);
        try {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f12385k.getLayoutParams();
            if (this.f12386l == 2) {
                if (i == 0) {
                    this.f12385k.setBackgroundResource(R.drawable.bg_rectangle_color_white_top_radius_10);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = DpUtil.m9101a(m9232b(), 100);
                } else {
                    this.f12385k.setBackgroundColor(m9232b().getResources().getColor(R.color.white));
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = DpUtil.m9101a(m9232b(), 0);
                }
            } else if (this.f12386l == 1) {
                this.f12385k.setBackgroundColor(m9232b().getResources().getColor(R.color.white));
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = DpUtil.m9101a(m9232b(), 0);
            }
            this.f12385k.setLayoutParams(layoutParams);
            if (videoBean != null) {
                ImgLoader.m9425b(m9232b(), ImgUrlUtil.m9418a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.f12381g, R.drawable.bg_cover_default_horizontal);
                this.f12382h.setText(videoBean.getTitle());
                this.f12383i.setText(videoBean.getDuration_str());
                this.f12384j.setText(NumberUtil.m9067a(videoBean.getLike(), 2));
            }
        } catch (Exception e) {
            e.printStackTrace();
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
