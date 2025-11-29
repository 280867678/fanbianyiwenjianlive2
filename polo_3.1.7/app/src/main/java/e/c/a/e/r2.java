package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoMakerConditionsBean;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoMakerConditionsVHDelegate.java */
/* loaded from: classes.dex */
public class r2 extends d<VideoMakerConditionsBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8226g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8227h;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_maker_conditions;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8226g = (ImageView) view.findViewById(R.id.img_tag);
        this.f8227h = (TextView) view.findViewById(R.id.tv_title);
    }

    public void a(VideoMakerConditionsBean videoMakerConditionsBean, int i2) {
        super.a((r2) videoMakerConditionsBean, i2);
        if (videoMakerConditionsBean != null) {
            if (videoMakerConditionsBean.getReached() == 1) {
                this.f8226g.setImageResource(R.mipmap.ic_hook);
                this.f8227h.setTextColor(b().getResources().getColor(R.color.color_d19754));
            } else {
                this.f8226g.setImageResource(R.mipmap.ic_cross);
                this.f8227h.setTextColor(b().getResources().getColor(R.color.color_ff4a4a));
            }
            this.f8227h.setText(videoMakerConditionsBean.getTitle());
        }
    }
}
