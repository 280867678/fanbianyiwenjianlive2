package p067e.p103c.p104a.p107e;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.adapter.VideoCreatorRankAdapter;
import com.blmvl.blvl.bean.VideoCreatorBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.RankUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.k2 */
/* loaded from: classes.dex */
public class VideoCreatorRankVHDelegate extends VHDelegateImpl<VideoCreatorBean> implements View.OnClickListener {

    /* renamed from: g */
    public CustomTextView f12493g;

    /* renamed from: h */
    public ImageView f12494h;

    /* renamed from: i */
    public RoundedImageView f12495i;

    /* renamed from: j */
    public TextView f12496j;

    /* renamed from: k */
    public TextView f12497k;

    /* renamed from: l */
    public int f12498l;

    /* renamed from: m */
    public TextView f12499m;

    /* renamed from: n */
    public VideoCreatorRankAdapter f12500n;

    /* compiled from: VideoCreatorRankVHDelegate.java */
    /* renamed from: e.c.a.e.k2$a */
    /* loaded from: classes.dex */
    public class C4101a extends CommonCallback<Integer> {

        /* renamed from: a */
        public final /* synthetic */ VideoCreatorBean f12501a;

        public C4101a(VideoCreatorBean videoCreatorBean) {
            this.f12501a = videoCreatorBean;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(Integer num) {
            if (num != null) {
                try {
                    this.f12501a.setIs_attention(num.intValue());
                    VideoCreatorRankVHDelegate.this.f12500n.notifyItemChanged(VideoCreatorRankVHDelegate.this.m9229d());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public VideoCreatorRankVHDelegate(VideoCreatorRankAdapter videoCreatorRankAdapter, int i) {
        this.f12500n = videoCreatorRankAdapter;
        this.f12498l = i;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_creator_rank;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            VideoCreatorBean c = m9230c();
            if (c != null) {
                HttpUtil.m9783a(c.getUid(), new C4101a(c));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12493g = (CustomTextView) view.findViewById(R.id.tv_rank);
        this.f12494h = (ImageView) view.findViewById(R.id.img_rank);
        this.f12495i = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12496j = (TextView) view.findViewById(R.id.tv_name);
        this.f12497k = (TextView) view.findViewById(R.id.tv_hint);
        ImageView imageView = (ImageView) view.findViewById(R.id.img_mark);
        this.f12499m = (TextView) view.findViewById(R.id.btn_follow);
        this.f12499m.setOnClickListener(this);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoCreatorBean videoCreatorBean, int i) {
        super.mo9233a((VideoCreatorRankVHDelegate) videoCreatorBean, i);
        if (videoCreatorBean != null) {
            try {
                if (i < 3) {
                    this.f12494h.setVisibility(0);
                    this.f12493g.setVisibility(8);
                    RankUtil.m9395a(this.f12494h, i);
                } else {
                    this.f12494h.setVisibility(8);
                    this.f12493g.setVisibility(0);
                    this.f12493g.setText(NumberUtil.m9068a(i + 1));
                }
                if (!TextUtils.isEmpty(videoCreatorBean.getNickname())) {
                    this.f12496j.setText(videoCreatorBean.getNickname());
                } else {
                    this.f12496j.setText("");
                }
                ImgLoader.m9426b(m9232b(), CustomWordUtil.m9462a(videoCreatorBean.getAvatar_url()), this.f12495i);
                if (this.f12498l == 1) {
                    this.f12497k.setText(String.format("獲得點贊數：%s", NumberUtil.m9067a(videoCreatorBean.getLikes_count(), 2)));
                } else if (this.f12498l == 2) {
                    this.f12497k.setText(String.format("上傳視頻數：%s", NumberUtil.m9067a(videoCreatorBean.getVideos_count(), 2)));
                } else if (this.f12498l == 3) {
                    this.f12497k.setText(String.format("獲得%s數：%s", "菠蘿幣", NumberUtil.m9067a(videoCreatorBean.getVotes(), 2)));
                }
                m10083a(videoCreatorBean);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m10083a(VideoCreatorBean videoCreatorBean) {
        try {
            if (videoCreatorBean.isIs_attention() == 1) {
                this.f12499m.setText(m9232b().getString(R.string.following));
                this.f12499m.setTextColor(m9232b().getResources().getColor(R.color.color_80fff));
                this.f12499m.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.f12499m.setBackgroundResource(R.drawable.bg_rectangle_color_80fff_hollow_radius_3);
            } else {
                this.f12499m.setText(m9232b().getString(R.string.str_follow));
                this.f12499m.setTextColor(m9232b().getResources().getColor(R.color.white));
                this.f12499m.setCompoundDrawablesWithIntrinsicBounds(m9232b().getResources().getDrawable(R.mipmap.ic_plus_white), (Drawable) null, (Drawable) null, (Drawable) null);
                this.f12499m.setBackgroundResource(R.drawable.bg_rectangle_color_cb4aed_hollow_radius_3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, VideoCreatorBean videoCreatorBean, int i) {
        super.mo9235a(view, (View) videoCreatorBean, i);
        if (videoCreatorBean != null) {
            HomePageActivity.m21102a(m9232b(), videoCreatorBean.getUid());
        }
    }
}
