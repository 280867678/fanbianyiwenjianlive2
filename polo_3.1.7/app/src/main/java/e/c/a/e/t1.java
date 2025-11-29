package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.c0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: SearchVideoListVHDelegate.java */
/* loaded from: classes.dex */
public class t1 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public String f8244g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8245h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8246i;
    public RoundedImageView j;
    public RoundedImageView k;
    public TextView l;
    public CustomTextView m;
    public CustomTextView n;

    public t1(String str) {
        this.f8244g = str;
    }

    public final void b(View view) {
        this.f8245h = (TextView) view.findViewById(R.id.tv_title);
        this.f8246i = (TextView) view.findViewById(R.id.tv_like_num);
        this.j = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.k = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.l = (TextView) view.findViewById(R.id.tv_name);
        this.m = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.n = (CustomTextView) view.findViewById(R.id.tv_duration);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_mid_cover;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(View view, VideoBean videoBean, int i2) {
        super.a(view, (View) videoBean, i2);
        if (a0.a(videoBean)) {
            u.a().a(b(), videoBean.getId());
        }
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((t1) videoBean, i2);
        if (videoBean != null) {
            try {
                if (!TextUtils.isEmpty(videoBean.getTitle())) {
                    String title = videoBean.getTitle();
                    this.f8245h.setText(title);
                    if (!TextUtils.isEmpty(this.f8244g)) {
                        this.f8245h.setText(c0.a(-206539, title, this.f8244g));
                    }
                }
                this.f8246i.setText(z.a(String.valueOf(videoBean.getLike()), 2));
                s.b(n.a(videoBean.getCover_thumb_url()), this.j, (int) R.drawable.bg_cover_default_horizontal);
                this.m.setText(String.format("%s%s", z.a(videoBean.getRating(), 1), "次播放"));
                if (!TextUtils.isEmpty(videoBean.getDuration_str())) {
                    this.n.setVisibility(0);
                    this.n.setText(n.a(videoBean.getDuration_str()));
                } else {
                    this.n.setVisibility(4);
                }
                if (videoBean.getUser() != null) {
                    this.l.setText(n.a(videoBean.getUser().getNickname()));
                    s.b(b(), n.a(videoBean.getUser().getAvatar_url()), this.k);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
