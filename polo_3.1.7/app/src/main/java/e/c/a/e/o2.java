package e.c.a.e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.t;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoDailyMoreVHDelegate.java */
/* loaded from: classes.dex */
public class o2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8197g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8198h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8199i;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_daily_more;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8197g = (ImageView) view.findViewById(R.id.img_cover);
        this.f8198h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8199i = (TextView) view.findViewById(R.id.tv_title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        l.c(b(), this.f8197g);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((o2) videoBean, i2);
        if (videoBean != null) {
            try {
                s.b(b(), t.a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.f8197g, R.drawable.bg_cover_default_horizontal);
                this.f8199i.setText(n.a(videoBean.getTitle()));
                this.f8198h.setText(z.a(videoBean.getRating(), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, VideoBean videoBean, int i2) {
        super.a(view, (View) videoBean, i2);
        try {
            if (a0.a(videoBean)) {
                u.a().a(b(), videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
