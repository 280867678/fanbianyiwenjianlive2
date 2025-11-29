package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.adapter.CommentReplyAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.i.a;
import e.c.a.k.h0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCommentReplyVHDelegate.java */
/* loaded from: classes.dex */
public class h2 extends d<VideoCommentBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8130g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8131h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8132i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public LinearLayout o;
    public CommentReplyAdapter p;
    public VideoBean q;

    public h2(CommentReplyAdapter commentReplyAdapter, VideoBean videoBean) {
        this.p = commentReplyAdapter;
        this.q = videoBean;
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_comment_reply;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == R.id.linear_like) {
                if (c().isHasLike()) {
                    c().setHasLike(false);
                    int likes = c().getLikes();
                    if (likes > 0) {
                        c().setLikes(likes - 1);
                    }
                } else {
                    c().setHasLike(true);
                    c().setLikes(c().getLikes() + 1);
                }
                this.p.notifyItemChanged(d());
                e.c.a.i.d.a(c().getId(), new a());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8130g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8131h = (ImageView) view.findViewById(R.id.image_vip);
        this.f8132i = (TextView) view.findViewById(R.id.tv_name);
        ImageView imageView = (ImageView) view.findViewById(R.id.image_sex);
        this.j = (ImageView) view.findViewById(R.id.image_worker);
        this.k = (TextView) view.findViewById(R.id.tv_time);
        this.l = (TextView) view.findViewById(R.id.tv_context);
        this.m = (ImageView) view.findViewById(R.id.image_like);
        this.n = (TextView) view.findViewById(R.id.text_like_num);
        this.o = (LinearLayout) view.findViewById(R.id.linear_like);
        this.o.setOnClickListener(this);
    }

    public void a(VideoCommentBean videoCommentBean, int i2) {
        super.a((h2) videoCommentBean, i2);
        if (videoCommentBean != null) {
            try {
                if (videoCommentBean.getUser() != null) {
                    this.f8132i.setText(n.a(videoCommentBean.getUser().getNickname()));
                    s.b(b(), n.a(videoCommentBean.getUser().getThumb()), this.f8130g);
                    if (this.q.getUser().getUid() == videoCommentBean.getUser().getUid()) {
                        this.j.setVisibility(0);
                    } else {
                        this.j.setVisibility(4);
                    }
                    h0.a(this.f8131h, videoCommentBean.getUser());
                }
                this.l.setText(n.a(videoCommentBean.getComment()));
                if (videoCommentBean.getLikes() > 0) {
                    this.n.setText(z.a(videoCommentBean.getLikes(), 2));
                } else {
                    this.n.setText(b().getString(R.string.str_like_action));
                }
                this.k.setText(n.a(videoCommentBean.getCreatedAt()));
                if (videoCommentBean.isHasLike()) {
                    this.m.setImageResource(R.mipmap.icon_like_checked);
                } else {
                    this.m.setImageResource(R.mipmap.icon_like_gray);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
