package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectVideoListVHDelegate.java */
/* loaded from: classes.dex */
public class g2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8122g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8123h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8124i;
    public TextView j;
    public TextView k;
    public TextView l;

    public final void b(View view) {
        this.f8122g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8123h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8124i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.k = (TextView) view.findViewById(R.id.tv_num);
        this.l = (TextView) view.findViewById(R.id.tv_like_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_collect_video_list;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((g2) videoBean, i2);
        if (videoBean != null) {
            try {
                this.j.setText(String.format("第%s集 | %s", String.valueOf(i2 + 1), n.a(videoBean.getTitle())));
                this.f8124i.setText(n.a(videoBean.getDuration_str()));
                if (videoBean.getCoins() > 0) {
                    this.k.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
                    this.k.setTextColor(b().getResources().getColor(R.color.color_d2a152));
                } else {
                    this.k.setText(b().getString(R.string.str_free));
                    this.k.setTextColor(b().getResources().getColor(R.color.third_text_color));
                }
                this.f8123h.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8122g, (int) R.drawable.bg_cover_default_horizontal);
                this.l.setText(z.a(String.valueOf(videoBean.getLike()), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
