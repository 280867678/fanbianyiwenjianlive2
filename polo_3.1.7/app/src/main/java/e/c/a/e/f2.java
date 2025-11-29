package e.c.a.e;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectVideoListEditVHDelegate.java */
/* loaded from: classes.dex */
public class f2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public CheckBox f8112g;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f8113h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8114i;
    public CustomTextView j;
    public TextView k;
    public TextView l;
    public int m;
    public ImageView n;
    public CustomTextView o;

    public f2(int i2) {
        this.m = i2;
    }

    public final void b(View view) {
        this.f8112g = (CheckBox) view.findViewById(R.id.checkbox);
        this.f8113h = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8114i = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.j = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.k = (TextView) view.findViewById(R.id.tv_title);
        this.l = (TextView) view.findViewById(R.id.tv_num);
        this.n = (ImageView) view.findViewById(R.id.img_drag_tag);
        int i2 = this.m;
        if (i2 == 1 || i2 == 2) {
            this.f8112g.setVisibility(0);
            this.n.setVisibility(8);
        } else {
            this.f8112g.setVisibility(8);
            this.n.setVisibility(0);
        }
        this.o = (CustomTextView) view.findViewById(R.id.tv_like_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_collect_video_list_edit;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((f2) videoBean, i2);
        if (videoBean != null) {
            try {
                this.k.setText(n.a(videoBean.getTitle()));
                this.j.setText(n.a(videoBean.getDuration_str()));
                if (this.m == 1 || this.m == 2) {
                    this.f8112g.setChecked(videoBean.isSelected());
                }
                if (videoBean.getCoins() > 0) {
                    this.l.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
                    this.l.setTextColor(b().getResources().getColor(R.color.color_d2a152));
                } else {
                    this.l.setText(b().getString(R.string.str_free));
                    this.l.setTextColor(b().getResources().getColor(R.color.third_text_color));
                }
                this.f8114i.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8113h, (int) R.drawable.bg_cover_default_horizontal);
                this.o.setText(z.a(String.valueOf(videoBean.getLike()), 2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
