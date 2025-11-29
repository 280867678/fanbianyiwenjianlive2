package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.p280q.p281d.C3803r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5290d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.widget.CustomGSYVideoPlayer;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class VideoAdapter extends BaseQuickAdapter<VideoBean, BaseViewHolder> {

    /* renamed from: a */
    public static final C5305a f22736a = new C5305a(null);

    /* renamed from: b */
    private AbstractC5403w f22737b;

    /* renamed from: com.limit.cache.adapter.VideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5305a {
        private C5305a() {
        }

        public /* synthetic */ C5305a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.VideoAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5306b implements AbstractC5290d {

        /* renamed from: b */
        final /* synthetic */ VideoBean f22739b;

        /* renamed from: c */
        final /* synthetic */ TextView f22740c;

        /* renamed from: d */
        final /* synthetic */ BaseViewHolder f22741d;

        C5306b(VideoBean videoBean, TextView textView, BaseViewHolder baseViewHolder) {
            VideoAdapter.this = r1;
            this.f22739b = videoBean;
            this.f22740c = textView;
            this.f22741d = baseViewHolder;
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: e */
        public void mo6600e(LikeButton likeButton) {
            AbstractC5403w abstractC5403w;
            C7261l.m1863e(likeButton, "likeButton");
            if (ApplicationC5344b.f22811h.m14597l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                return;
            }
            if (C1482y.m20587k(this.f22739b.getLike_num())) {
                String valueOf = String.valueOf(this.f22739b.getLike_total() + 1);
                VideoBean videoBean = this.f22739b;
                videoBean.setLike_total(videoBean.getLike_total() + 1);
                this.f22740c.setText(valueOf);
            }
            if (VideoAdapter.this.f22737b != null && (abstractC5403w = VideoAdapter.this.f22737b) != null) {
                abstractC5403w.mo5535D(likeButton, this.f22741d.getLayoutPosition());
            }
            C1481x.m20599j("video_short_like", this.f22739b.getVideo_m3u8(), this.f22739b.getVideo_name(), this.f22739b.getVideo_id());
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: o */
        public void mo6599o(LikeButton likeButton) {
            AbstractC5403w abstractC5403w;
            C7261l.m1863e(likeButton, "likeButton");
            if (ApplicationC5344b.f22811h.m14597l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                return;
            }
            if (C1482y.m20587k(this.f22739b.getLike_num())) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f22739b.getLike_total() - 1);
                sb.append("");
                String sb2 = sb.toString();
                VideoBean videoBean = this.f22739b;
                videoBean.setLike_total(videoBean.getLike_total() - 1);
                this.f22740c.setText(sb2);
            }
            if (VideoAdapter.this.f22737b != null && (abstractC5403w = VideoAdapter.this.f22737b) != null) {
                abstractC5403w.mo5537C(likeButton, this.f22741d.getLayoutPosition());
            }
            C1481x.m20599j("video_short_like_un", this.f22739b.getVideo_m3u8(), this.f22739b.getVideo_name(), this.f22739b.getVideo_id());
        }
    }

    public VideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* renamed from: d */
    public static final void m7714d(View view) {
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    public void convert(BaseViewHolder baseViewHolder, VideoBean videoBean) {
        CustomGSYVideoPlayer customGSYVideoPlayer;
        boolean z;
        File file;
        Map<String, String> m6984g;
        String str;
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(videoBean, "item");
        CustomGSYVideoPlayer customGSYVideoPlayer2 = (CustomGSYVideoPlayer) baseViewHolder.getView(R.id.video_player);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_avatar);
        ImageView coverImage = customGSYVideoPlayer2.getCoverImage();
        coverImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C1445c.f6845a.m20703e(coverImage, videoBean.getCover_img(), new C3803r());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_like);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        String video_link = videoBean.getVideo_link();
        String video_m3u8 = videoBean.getVideo_m3u8();
        if (TextUtils.isEmpty(video_m3u8)) {
            z = true;
            file = null;
            m6984g = C5534k.m6984g();
            str = "";
            customGSYVideoPlayer = customGSYVideoPlayer2;
        } else {
            customGSYVideoPlayer = customGSYVideoPlayer2;
            video_link = video_m3u8;
            z = true;
            file = null;
            m6984g = C5534k.m6984g();
            str = "";
        }
        customGSYVideoPlayer.setUpLazy(video_link, z, file, m6984g, str);
        C1459g.f6860a.m20682b("VideoAdapter", C7261l.m1857k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer2.setPlayTag("VideoAdapter");
        customGSYVideoPlayer2.setPlayPosition(baseViewHolder.getLayoutPosition());
        boolean z2 = true;
        customGSYVideoPlayer2.setAutoFullWithSize(true);
        customGSYVideoPlayer2.setDismissControlTime(GSYVideoView.CHANGE_DELAY_TIME);
        baseViewHolder.addOnClickListener(R.id.ll_comment);
        baseViewHolder.addOnClickListener(R.id.iv_share);
        baseViewHolder.setText(R.id.tv_like, videoBean.getLike_num());
        baseViewHolder.setText(R.id.tv_comment, videoBean.getComment_num());
        frameLayout.setOnClickListener(View$OnClickListenerC5321o.f22771a);
        if (videoBean.getSelf_like() == 0) {
            z2 = false;
        }
        likeButton.setLiked(Boolean.valueOf(z2));
        likeButton.setOnLikeListener(new C5306b(videoBean, textView, baseViewHolder));
    }

    /* renamed from: f */
    public final void m7712f(AbstractC5403w abstractC5403w) {
        this.f22737b = abstractC5403w;
    }
}
