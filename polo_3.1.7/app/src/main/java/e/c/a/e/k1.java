package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.l;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.q0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: PersonalVideoVHDelegate.java */
/* loaded from: classes.dex */
public class k1 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public int f8162g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8163h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8164i;
    public TextView j;
    public TextView k;
    public CustomTextView l;

    public k1(int i2) {
        this.f8162g = i2;
    }

    public final void b(View view) {
        this.f8163h = (ImageView) view.findViewById(R.id.img_cover);
        l.b(b(), this.f8163h);
        this.f8164i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.j = (TextView) view.findViewById(R.id.tv_top);
        this.j.setVisibility(8);
        this.k = (TextView) view.findViewById(R.id.tv_title);
        this.l = (CustomTextView) view.findViewById(R.id.tv_play_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_personal_video;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((k1) videoBean, i2);
        if (videoBean != null) {
            try {
                if (this.f8162g == 1 && videoBean.getIs_top() == 1) {
                    this.j.setVisibility(0);
                } else {
                    this.j.setVisibility(8);
                }
                this.f8164i.setText(z.a(videoBean.getLike(), 1));
                this.l.setText(String.format("%s%s", z.a(videoBean.getRating(), 1), "次播放"));
                s.b(q0.a(videoBean.getCover_thumb_url()), this.f8163h, (int) R.drawable.bg_cover_default_horizontal);
                this.k.setText(q0.a(videoBean.getTitle()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
