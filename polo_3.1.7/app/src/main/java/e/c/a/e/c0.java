package e.c.a.e;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: DiscoverHotVideoCollectVHDelegate.java */
/* loaded from: classes.dex */
public class c0 extends d<VideoCollectInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8080g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8081h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8082i;
    public CustomTextView j;
    public TextView k;

    public final void b(View view) {
        this.f8080g = (RoundedImageView) view.findViewById(R.id.img_cover);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8080g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (((e0.b(b()) - (n.a(b(), 10) * 3)) / 2) * 10) / 16;
        this.f8081h = (CustomTextView) view.findViewById(R.id.tv_top);
        this.f8081h.setVisibility(8);
        this.f8082i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.j = (CustomTextView) view.findViewById(R.id.tv_video_num);
        this.k = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_discover_hot_video_collect;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoCollectInfoBean videoCollectInfoBean, int i2) {
        super.a((c0) videoCollectInfoBean, i2);
        try {
            if (i2 == 0) {
                this.f8081h.setBackgroundResource(R.mipmap.ic_top_1);
            } else if (i2 == 1) {
                this.f8081h.setBackgroundResource(R.mipmap.ic_top_2);
            } else if (i2 == 2) {
                this.f8081h.setBackgroundResource(R.mipmap.ic_top_3);
            } else {
                this.f8081h.setBackgroundResource(R.mipmap.ic_top_other);
            }
            this.f8081h.setText(String.format("TOP%s", String.valueOf(i2 + 1)));
            if (videoCollectInfoBean != null) {
                this.k.setText(e.c.a.k.n.a(videoCollectInfoBean.getTitle()));
                this.f8082i.setText(String.format("%s%s", z.a(videoCollectInfoBean.getLike_count(), 1), "人喜欢"));
                this.j.setText(String.format("%s集", String.valueOf(videoCollectInfoBean.getVideo_count())));
                s.b(b(), e.c.a.k.n.a(videoCollectInfoBean.getImage_url()), this.f8080g, R.drawable.bg_cover_default_horizontal);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
