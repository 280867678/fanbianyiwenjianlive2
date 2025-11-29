package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.h0;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoBigCoverVHDelegate.java */
/* loaded from: classes.dex */
public class b2 extends d<VideoBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8072g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8073h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f8074i;
    public RoundedImageView j;
    public TextView k;
    public ImageView l;
    public CustomTextView m;
    public CustomTextView n;
    public CustomTextView o;
    public View p;
    public ImageView q;
    public TextView r;

    /* compiled from: VideoBigCoverVHDelegate.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<Integer> {
        public a() {
        }

        public void a(Integer num) {
            b2.this.c().getUser().setIs_attention(num.intValue());
            b2.this.a().notifyItemChanged(b2.this.d());
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_big_cover;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (!(view.getId() == R.id.img_avatar || view.getId() == R.id.tv_name)) {
                if (view.getId() == R.id.btn_follow) {
                    e.c.a.i.d.a(c().getUid(), new a());
                }
            }
            VideoBean c2 = c();
            if (c2 != null && a0.a(c2.getUser())) {
                HomePageActivity.a(b(), c2.getUser().getUid());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            this.f8072g = (TextView) view.findViewById(R.id.tv_title);
            this.f8073h = (TextView) view.findViewById(R.id.tv_like_num);
            this.f8074i = (RoundedImageView) view.findViewById(R.id.img_cover);
            this.j = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.k = (TextView) view.findViewById(R.id.tv_name);
            this.l = (ImageView) view.findViewById(R.id.image_vip);
            this.m = (CustomTextView) view.findViewById(R.id.tv_play_num);
            this.n = (CustomTextView) view.findViewById(R.id.tv_comment_num);
            this.o = (CustomTextView) view.findViewById(R.id.tv_duration);
            l.a(b(), (ImageView) this.f8074i);
            this.o.setVisibility(8);
            this.j.setOnClickListener(this);
            this.k.setOnClickListener(this);
            this.q = (ImageView) view.findViewById(R.id.img_add);
            this.r = (TextView) view.findViewById(R.id.tv_follow);
            this.p = view.findViewById(R.id.btn_follow);
            this.p.setOnClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((b2) videoBean, i2);
        if (videoBean != null) {
            try {
                this.f8072g.setText(n.a(videoBean.getTitle()));
                boolean z = true;
                this.f8073h.setText(z.a(String.valueOf(videoBean.getLike()), 1));
                this.n.setText(z.a(String.valueOf(videoBean.getComment()), 1));
                this.m.setText(String.format("%s%s", z.a(videoBean.getRating(), 1), "次播放"));
                if (!TextUtils.isEmpty(videoBean.getDuration_str())) {
                    this.o.setVisibility(0);
                    this.o.setText(n.a(videoBean.getDuration_str()));
                } else {
                    this.o.setVisibility(8);
                }
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8074i, (int) R.drawable.bg_cover_default_horizontal);
                if (videoBean.getUser() != null) {
                    s.a(n.a(videoBean.getUser().getAvatar_url()), this.j);
                    this.k.setText(n.a(videoBean.getUser().getNickname()));
                    h0.a(this.l, videoBean.getUser());
                    if (videoBean.getUser().getUid() != AppUser.getInstance().getUser().getUid()) {
                        z = false;
                    }
                    a(z, videoBean.getUser().getIs_attention());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(boolean z, int i2) {
        if (z) {
            this.p.setVisibility(8);
        } else {
            a(i2);
        }
    }

    public final void a(int i2) {
        if (i2 == 1) {
            this.p.setVisibility(0);
            this.p.setSelected(true);
            this.q.setVisibility(8);
            this.r.setText(n.a((int) R.string.following));
            this.r.setTextColor(b().getResources().getColor(R.color.color_b4));
            return;
        }
        this.p.setVisibility(0);
        this.p.setSelected(false);
        this.q.setVisibility(0);
        this.r.setText(n.a((int) R.string.follow));
        this.r.setTextColor(b().getResources().getColor(R.color.black));
    }

    public void a(View view, VideoBean videoBean, int i2) {
        super.a(view, (View) videoBean, i2);
        if (a0.a(videoBean)) {
            u.a().a(b(), videoBean.getId());
        }
    }
}
