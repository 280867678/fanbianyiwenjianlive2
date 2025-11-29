package e.c.a.e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: CreateVideoCollectAddVideoVHDelegate.java */
/* loaded from: classes.dex */
public class b0 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8067g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8068h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8069i;
    public TextView j;

    public final void b(View view) {
        this.f8067g = (RoundedImageView) view.findViewById(R.id.img_cover);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8067g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((e0.b(b()) - (n.a(b(), 12) * 3)) / 2) * 9) / 16;
        this.f8067g.setLayoutParams(layoutParams);
        this.f8068h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8068h.setVisibility(8);
        this.f8069i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_create_video_collect_add_video;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((b0) videoBean, i2);
        if (videoBean != null) {
            try {
                this.f8069i.setText(e.c.a.k.n.a(videoBean.getDuration_str()));
                this.f8068h.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                this.j.setText(e.c.a.k.n.a(videoBean.getTitle()));
                s.b(e.c.a.k.n.a(videoBean.getCover_thumb_url()), this.f8067g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
