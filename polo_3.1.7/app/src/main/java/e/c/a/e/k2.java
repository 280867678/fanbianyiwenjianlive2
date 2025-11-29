package e.c.a.e;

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
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.y;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCreatorRankVHDelegate.java */
/* loaded from: classes.dex */
public class k2 extends d<VideoCreatorBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8165g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8166h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f8167i;
    public TextView j;
    public TextView k;
    public int l;
    public TextView m;
    public VideoCreatorRankAdapter n;

    /* compiled from: VideoCreatorRankVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ VideoCreatorBean f8168a;

        public a(VideoCreatorBean videoCreatorBean) {
            this.f8168a = videoCreatorBean;
        }

        public void a(Integer num) {
            if (num != null) {
                try {
                    this.f8168a.setIs_attention(num.intValue());
                    k2.this.n.notifyItemChanged(k2.this.d());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public k2(VideoCreatorRankAdapter videoCreatorRankAdapter, int i2) {
        this.n = videoCreatorRankAdapter;
        this.l = i2;
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_creator_rank;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            VideoCreatorBean c2 = c();
            if (c2 != null) {
                e.c.a.i.d.a(c2.getUid(), new a(c2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8165g = (CustomTextView) view.findViewById(R.id.tv_rank);
        this.f8166h = (ImageView) view.findViewById(R.id.img_rank);
        this.f8167i = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.j = (TextView) view.findViewById(R.id.tv_name);
        this.k = (TextView) view.findViewById(R.id.tv_hint);
        ImageView imageView = (ImageView) view.findViewById(R.id.img_mark);
        this.m = (TextView) view.findViewById(R.id.btn_follow);
        this.m.setOnClickListener(this);
    }

    public void a(VideoCreatorBean videoCreatorBean, int i2) {
        super.a((k2) videoCreatorBean, i2);
        if (videoCreatorBean != null) {
            try {
                if (i2 < 3) {
                    this.f8166h.setVisibility(0);
                    this.f8165g.setVisibility(8);
                    y.a(this.f8166h, i2);
                } else {
                    this.f8166h.setVisibility(8);
                    this.f8165g.setVisibility(0);
                    this.f8165g.setText(z.a(i2 + 1));
                }
                if (!TextUtils.isEmpty(videoCreatorBean.getNickname())) {
                    this.j.setText(videoCreatorBean.getNickname());
                } else {
                    this.j.setText("");
                }
                s.b(b(), n.a(videoCreatorBean.getAvatar_url()), this.f8167i);
                if (this.l == 1) {
                    this.k.setText(String.format("獲得點贊數：%s", z.a(videoCreatorBean.getLikes_count(), 2)));
                } else if (this.l == 2) {
                    this.k.setText(String.format("上傳視頻數：%s", z.a(videoCreatorBean.getVideos_count(), 2)));
                } else if (this.l == 3) {
                    this.k.setText(String.format("獲得%s數：%s", "菠蘿幣", z.a(videoCreatorBean.getVotes(), 2)));
                }
                a(videoCreatorBean);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(VideoCreatorBean videoCreatorBean) {
        try {
            if (videoCreatorBean.isIs_attention() == 1) {
                this.m.setText(b().getString(R.string.following));
                this.m.setTextColor(b().getResources().getColor(R.color.color_80fff));
                this.m.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.m.setBackgroundResource(R.drawable.bg_rectangle_color_80fff_hollow_radius_3);
            } else {
                this.m.setText(b().getString(R.string.str_follow));
                this.m.setTextColor(b().getResources().getColor(R.color.white));
                this.m.setCompoundDrawablesWithIntrinsicBounds(b().getResources().getDrawable(R.mipmap.ic_plus_white), (Drawable) null, (Drawable) null, (Drawable) null);
                this.m.setBackgroundResource(R.drawable.bg_rectangle_color_cb4aed_hollow_radius_3);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(View view, VideoCreatorBean videoCreatorBean, int i2) {
        super.a(view, (View) videoCreatorBean, i2);
        if (videoCreatorBean != null) {
            HomePageActivity.a(b(), videoCreatorBean.getUid());
        }
    }
}
