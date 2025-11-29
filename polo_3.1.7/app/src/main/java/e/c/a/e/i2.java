package e.c.a.e;

import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.adapter.CommentReplyAdapter;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.h0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.m0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCommentVHDelegate.java */
/* loaded from: classes.dex */
public class i2 extends d<VideoCommentBean> implements View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8141g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f8142h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8143i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public LinearLayout o;
    public RecyclerView p;
    public VideoBean q;
    public c r;

    /* compiled from: VideoCommentVHDelegate.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(i2.this.b(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m0.c(i2.this.b(), i2.this.b().getResources().getString(R.string.comment_success));
            if (i2.this.r != null) {
                i2.this.r.a();
            }
        }
    }

    /* compiled from: VideoCommentVHDelegate.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    public i2(c cVar) {
        this.r = cVar;
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_comment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            int id = view.getId();
            if (id == R.id.linear_like) {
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
                a().notifyItemChanged(d());
                e.c.a.i.d.a(c().getId(), new e.c.a.i.a());
            } else if (id == R.id.tv_context) {
                try {
                    String nickname = c().getUser().getNickname();
                    if (!TextUtils.isEmpty(nickname)) {
                        new CommentEditTextDialog(b(), true, nickname, new a()).show(((AppCompatActivity) b()).getSupportFragmentManager(), "dialog");
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* compiled from: VideoCommentVHDelegate.java */
    /* loaded from: classes.dex */
    public class a implements CommentEditTextDialog.b {
        public a() {
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                i2.this.a(str, 0);
            }
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(SaoTalkOptionBean saoTalkOptionBean) {
            if (saoTalkOptionBean != null) {
                i2.this.a(saoTalkOptionBean.getTips(), saoTalkOptionBean.getId());
            }
        }
    }

    public void a(VideoBean videoBean) {
        this.q = videoBean;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8141g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8142h = (ImageView) view.findViewById(R.id.image_vip);
        this.f8143i = (TextView) view.findViewById(R.id.tv_name);
        ImageView imageView = (ImageView) view.findViewById(R.id.image_sex);
        this.j = (ImageView) view.findViewById(R.id.image_worker);
        this.k = (TextView) view.findViewById(R.id.tv_time);
        this.l = (TextView) view.findViewById(R.id.tv_context);
        this.m = (ImageView) view.findViewById(R.id.image_like);
        this.n = (TextView) view.findViewById(R.id.text_like_num);
        this.o = (LinearLayout) view.findViewById(R.id.linear_like);
        this.p = (RecyclerView) view.findViewById(R.id.replyRecyclerView);
        this.o.setOnClickListener(this);
        this.l.setOnClickListener(this);
    }

    public void a(VideoCommentBean videoCommentBean, int i2) {
        super.a((i2) videoCommentBean, i2);
        if (videoCommentBean != null) {
            try {
                if (videoCommentBean.getUser() != null) {
                    this.f8143i.setText(n.a(videoCommentBean.getUser().getNickname()));
                    s.a(n.a(videoCommentBean.getUser().getThumb()), this.f8141g);
                    if (a0.a(this.q) && a0.a(this.q.getUser())) {
                        if (videoCommentBean.getUser().getUid() == this.q.getUser().getUid()) {
                            this.j.setVisibility(0);
                        } else {
                            this.j.setVisibility(4);
                        }
                    }
                    h0.a(this.f8142h, videoCommentBean.getUser());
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
                if (videoCommentBean.getChild() == null || videoCommentBean.getChild().isEmpty()) {
                    this.p.setVisibility(8);
                    return;
                }
                this.p.setVisibility(0);
                CommentReplyAdapter commentReplyAdapter = new CommentReplyAdapter(this.q);
                this.p.setLayoutManager(new LinearLayoutManager(b()));
                this.p.setNestedScrollingEnabled(false);
                this.p.setFocusableInTouchMode(false);
                this.p.requestFocus();
                this.p.setAdapter(commentReplyAdapter);
                commentReplyAdapter.addItems(videoCommentBean.getChild());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(String str, int i2) {
        e.c.a.i.d.a(c().getMvID(), str, c().getId(), i2, new b());
    }
}
