package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCreatorVHDelegate.java */
/* loaded from: classes.dex */
public class l2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8175g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8176h;

    public final void b(View view) {
        this.f8175g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8176h = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_creator;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((l2) videoBean, i2);
        if (videoBean != null) {
            try {
                s.b(b(), q0.a(videoBean.getCover_thumb_url()), this.f8175g, R.drawable.bg_cover_default_horizontal);
                this.f8176h.setText(n.a(videoBean.getTitle()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
