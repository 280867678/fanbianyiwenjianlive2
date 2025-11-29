package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.p285q.p286d.C3876r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.widget.CustomGSYVideoPlayer;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class VideoAdapter extends BaseQuickAdapter<VideoBean, BaseViewHolder> {

    /* renamed from: a */
    public static final C5380a f22943a = new C5380a(null);

    /* renamed from: b */
    private AbstractC5464b0 f22944b;

    /* renamed from: com.limit.cache.adapter.VideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5380a {
        private C5380a() {
        }

        public /* synthetic */ C5380a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.VideoAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5381b implements AbstractC5363d {

        /* renamed from: b */
        final /* synthetic */ VideoBean f22946b;

        /* renamed from: c */
        final /* synthetic */ TextView f22947c;

        /* renamed from: d */
        final /* synthetic */ BaseViewHolder f22948d;

        C5381b(VideoBean videoBean, TextView textView, BaseViewHolder baseViewHolder) {
            VideoAdapter.this = r1;
            this.f22946b = videoBean;
            this.f22947c = textView;
            this.f22948d = baseViewHolder;
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: e */
        public void mo7155e(LikeButton likeButton) {
            AbstractC5464b0 abstractC5464b0;
            C7603l.m1980e(likeButton, "likeButton");
            if (ApplicationC5437b.f23061h.m15534l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                return;
            }
            if (C1465a0.m21719l(this.f22946b.getLike_num())) {
                String valueOf = String.valueOf(this.f22946b.getLike_total() + 1);
                VideoBean videoBean = this.f22946b;
                videoBean.setLike_total(videoBean.getLike_total() + 1);
                this.f22947c.setText(valueOf);
            }
            if (VideoAdapter.this.f22944b != null && (abstractC5464b0 = VideoAdapter.this.f22944b) != null) {
                abstractC5464b0.mo5608G(likeButton, this.f22948d.getLayoutPosition());
            }
            C1498z.m21611j("video_short_like", this.f22946b.getVideo_m3u8(), this.f22946b.getVideo_name(), this.f22946b.getVideo_id());
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: k */
        public void mo7153k(LikeButton likeButton) {
            AbstractC5464b0 abstractC5464b0;
            C7603l.m1980e(likeButton, "likeButton");
            if (ApplicationC5437b.f23061h.m15534l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                return;
            }
            if (C1465a0.m21719l(this.f22946b.getLike_num())) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f22946b.getLike_total() - 1);
                sb.append("");
                String sb2 = sb.toString();
                VideoBean videoBean = this.f22946b;
                videoBean.setLike_total(videoBean.getLike_total() - 1);
                this.f22947c.setText(sb2);
            }
            if (VideoAdapter.this.f22944b != null && (abstractC5464b0 = VideoAdapter.this.f22944b) != null) {
                abstractC5464b0.mo5609E(likeButton, this.f22948d.getLayoutPosition());
            }
            C1498z.m21611j("video_short_like_un", this.f22946b.getVideo_m3u8(), this.f22946b.getVideo_name(), this.f22946b.getVideo_id());
        }
    }

    public VideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* renamed from: d */
    public static final void m8581d(View view) {
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    public void convert(BaseViewHolder baseViewHolder, VideoBean videoBean) {
        CustomGSYVideoPlayer customGSYVideoPlayer;
        boolean z;
        File file;
        Map<String, String> m7639g;
        String str;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(videoBean, "item");
        CustomGSYVideoPlayer customGSYVideoPlayer2 = (CustomGSYVideoPlayer) baseViewHolder.getView(R.id.video_player);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_avatar);
        ImageView coverImage = customGSYVideoPlayer2.getCoverImage();
        coverImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C1457d.f6844a.m21746e(coverImage, videoBean.getCover_img(), new C3876r());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_like);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        String video_link = videoBean.getVideo_link();
        String video_m3u8 = videoBean.getVideo_m3u8();
        if (TextUtils.isEmpty(video_m3u8)) {
            z = true;
            file = null;
            m7639g = C5677p.m7639g();
            str = "";
            customGSYVideoPlayer = customGSYVideoPlayer2;
        } else {
            customGSYVideoPlayer = customGSYVideoPlayer2;
            video_link = video_m3u8;
            z = true;
            file = null;
            m7639g = C5677p.m7639g();
            str = "";
        }
        customGSYVideoPlayer.setUpLazy(video_link, z, file, m7639g, str);
        C1474g.f6864a.m21703b("VideoAdapter", C7603l.m1974k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer2.setPlayTag("VideoAdapter");
        customGSYVideoPlayer2.setPlayPosition(baseViewHolder.getLayoutPosition());
        boolean z2 = true;
        customGSYVideoPlayer2.setAutoFullWithSize(true);
        customGSYVideoPlayer2.setDismissControlTime(GSYVideoView.CHANGE_DELAY_TIME);
        baseViewHolder.addOnClickListener(R.id.ll_comment);
        baseViewHolder.addOnClickListener(R.id.iv_share);
        baseViewHolder.setText(R.id.tv_like, videoBean.getLike_num());
        baseViewHolder.setText(R.id.tv_comment, videoBean.getComment_num());
        frameLayout.setOnClickListener(View$OnClickListenerC5412r.f23016a);
        if (videoBean.getSelf_like() == 0) {
            z2 = false;
        }
        likeButton.setLiked(Boolean.valueOf(z2));
        likeButton.setOnLikeListener(new C5381b(videoBean, textView, baseViewHolder));
    }

    /* renamed from: f */
    public final void m8579f(AbstractC5464b0 abstractC5464b0) {
        this.f22944b = abstractC5464b0;
    }
}
