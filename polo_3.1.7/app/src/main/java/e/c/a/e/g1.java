package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: MyBoughtVHDelegate.java */
/* loaded from: classes.dex */
public class g1 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8119g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8120h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f8121i;
    public RoundedImageView j;
    public TextView k;
    public CustomTextView l;
    public CustomTextView m;

    public final void b(View view) {
        this.f8119g = (TextView) view.findViewById(R.id.tv_title);
        this.f8120h = (TextView) view.findViewById(R.id.tv_like_num);
        this.f8121i = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.j = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.k = (TextView) view.findViewById(R.id.tv_name);
        this.l = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.m = (CustomTextView) view.findViewById(R.id.tv_coin_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_my_bought;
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
        super.a((g1) videoBean, i2);
        if (videoBean != null) {
            try {
                if (!TextUtils.isEmpty(videoBean.getTitle())) {
                    this.f8119g.setText(videoBean.getTitle());
                }
                this.f8120h.setText(z.a(String.valueOf(videoBean.getLike()), 2));
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8121i, (int) R.drawable.bg_cover_default_horizontal);
                this.l.setText(String.format("%s%s", z.a(videoBean.getRating(), 1), "次播放"));
                if (videoBean.getCoins() > 0) {
                    this.m.setVisibility(0);
                    this.m.setText(String.valueOf(videoBean.getCoins()));
                } else {
                    this.m.setVisibility(4);
                }
                if (videoBean.getUser() != null) {
                    this.k.setText(n.a(videoBean.getUser().getNickname()));
                    s.b(b(), n.a(videoBean.getUser().getAvatar_url()), this.j);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
