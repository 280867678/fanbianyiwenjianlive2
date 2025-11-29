package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoSmallCoverVHDelegate.java */
/* loaded from: classes.dex */
public class u2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8257g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8258h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8259i;
    public TextView j;

    public final void b(View view) {
        this.f8257g = (RoundedImageView) view.findViewById(R.id.img_cover);
        l.b(b(), this.f8257g);
        this.f8258h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8259i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.j = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_small_cover;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((u2) videoBean, i2);
        if (videoBean != null) {
            try {
                this.j.setText(n.a(videoBean.getTitle()));
                this.f8259i.setText(z.a(String.valueOf(videoBean.getLike()), 1));
                this.f8258h.setText(String.format("%s%s", z.a(videoBean.getRating(), 1), "次播放"));
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8257g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, VideoBean videoBean, int i2) {
        super.a(view, (View) videoBean, i2);
        if (a0.a(videoBean)) {
            u.a().a(b(), videoBean.getId());
        }
    }
}
