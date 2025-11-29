package e.c.a.e;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.adapter.VideoCollectAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.s;
import e.c.a.k.t;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectVHDelegate.java */
/* loaded from: classes.dex */
public class e2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8102g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8103h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8104i;
    public CustomTextView j;
    public LinearLayout k;
    public int l;

    public e2(VideoCollectAdapter videoCollectAdapter, int i2) {
        this.l = i2;
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_collect;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8102g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8103h = (TextView) view.findViewById(R.id.tv_title);
        this.f8104i = (CustomTextView) view.findViewById(R.id.tv_length);
        this.j = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.k = (LinearLayout) view.findViewById(R.id.layout_root);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((e2) videoBean, i2);
        try {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.k.getLayoutParams();
            if (this.l == 2) {
                if (i2 == 0) {
                    this.k.setBackgroundResource(R.drawable.bg_rectangle_color_white_top_radius_10);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = n.a(b(), 100);
                } else {
                    this.k.setBackgroundColor(b().getResources().getColor(R.color.white));
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = n.a(b(), 0);
                }
            } else if (this.l == 1) {
                this.k.setBackgroundColor(b().getResources().getColor(R.color.white));
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = n.a(b(), 0);
            }
            this.k.setLayoutParams(layoutParams);
            if (videoBean != null) {
                s.b(b(), t.a(videoBean.getY_cover_url(), videoBean.getCover_thumb_url()), this.f8102g, R.drawable.bg_cover_default_horizontal);
                this.f8103h.setText(videoBean.getTitle());
                this.f8104i.setText(videoBean.getDuration_str());
                this.j.setText(z.a(videoBean.getLike(), 2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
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
