package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.p281q.p282d.C3785r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.widget.CustomGSYVideoPlayer;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class VideoAdapter extends BaseQuickAdapter<VideoBean, BaseViewHolder> {

    /* renamed from: a */
    public static final C5280a f20583a = new C5280a(null);

    /* renamed from: b */
    private AbstractC5378w f20584b;

    /* renamed from: com.limit.cache.adapter.VideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5280a {
        private C5280a() {
        }

        public /* synthetic */ C5280a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.adapter.VideoAdapter$b */
    /* loaded from: classes.dex */
    public static final class C5281b implements AbstractC5265d {

        /* renamed from: b */
        final /* synthetic */ VideoBean f20586b;

        /* renamed from: c */
        final /* synthetic */ TextView f20587c;

        /* renamed from: d */
        final /* synthetic */ BaseViewHolder f20588d;

        C5281b(VideoBean videoBean, TextView textView, BaseViewHolder baseViewHolder) {
            VideoAdapter.this = r1;
            this.f20586b = videoBean;
            this.f20587c = textView;
            this.f20588d = baseViewHolder;
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: e */
        public void mo19218e(LikeButton likeButton) {
            AbstractC5378w abstractC5378w;
            C7234l.m30617e(likeButton, "likeButton");
            if (ApplicationC5319b.f20658h.mo12209l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                return;
            }
            if (C1464y.m7458k(this.f20586b.getLike_num())) {
                String valueOf = String.valueOf(this.f20586b.getLike_total() + 1);
                VideoBean videoBean = this.f20586b;
                videoBean.setLike_total(videoBean.getLike_total() + 1);
                this.f20587c.setText(valueOf);
            }
            if (VideoAdapter.this.f20584b != null && (abstractC5378w = VideoAdapter.this.f20584b) != null) {
                abstractC5378w.mo20872D(likeButton, this.f20588d.getLayoutPosition());
            }
            C1463x.m7437j("video_short_like", this.f20586b.getVideo_m3u8(), this.f20586b.getVideo_name(), this.f20586b.getVideo_id());
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: o */
        public void mo19219o(LikeButton likeButton) {
            AbstractC5378w abstractC5378w;
            C7234l.m30617e(likeButton, "likeButton");
            if (ApplicationC5319b.f20658h.mo12209l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) VideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                return;
            }
            if (C1464y.m7458k(this.f20586b.getLike_num())) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f20586b.getLike_total() - 1);
                sb.append("");
                String sb2 = sb.toString();
                VideoBean videoBean = this.f20586b;
                videoBean.setLike_total(videoBean.getLike_total() - 1);
                this.f20587c.setText(sb2);
            }
            if (VideoAdapter.this.f20584b != null && (abstractC5378w = VideoAdapter.this.f20584b) != null) {
                abstractC5378w.mo20871C(likeButton, this.f20588d.getLayoutPosition());
            }
            C1463x.m7437j("video_short_like_un", this.f20586b.getVideo_m3u8(), this.f20586b.getVideo_name(), this.f20586b.getVideo_id());
        }
    }

    public VideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* renamed from: d */
    public static final void m23530d(View view) {
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    public void convert(BaseViewHolder baseViewHolder, VideoBean videoBean) {
        CustomGSYVideoPlayer customGSYVideoPlayer;
        boolean z;
        File file;
        Map<String, String> m24457g;
        String str;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(videoBean, "item");
        CustomGSYVideoPlayer customGSYVideoPlayer2 = (CustomGSYVideoPlayer) baseViewHolder.getView(R.id.video_player);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_avatar);
        ImageView coverImage = customGSYVideoPlayer2.getCoverImage();
        coverImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C1427c.f6839a.mo6741e(coverImage, videoBean.getCover_img(), new C3785r());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_like);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        String video_link = videoBean.getVideo_link();
        String video_m3u8 = videoBean.getVideo_m3u8();
        if (TextUtils.isEmpty(video_m3u8)) {
            z = true;
            file = null;
            m24457g = C5508k.m24457g();
            str = "";
            customGSYVideoPlayer = customGSYVideoPlayer2;
        } else {
            customGSYVideoPlayer = customGSYVideoPlayer2;
            video_link = video_m3u8;
            z = true;
            file = null;
            m24457g = C5508k.m24457g();
            str = "";
        }
        customGSYVideoPlayer.setUpLazy(video_link, z, file, m24457g, str);
        C1441g.f6854a.mo6766b("VideoAdapter", C7234l.m30623k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer2.setPlayTag("VideoAdapter");
        customGSYVideoPlayer2.setPlayPosition(baseViewHolder.getLayoutPosition());
        boolean z2 = true;
        customGSYVideoPlayer2.setAutoFullWithSize(true);
        customGSYVideoPlayer2.setDismissControlTime(GSYVideoView.CHANGE_DELAY_TIME);
        baseViewHolder.addOnClickListener(R.id.ll_comment);
        baseViewHolder.addOnClickListener(R.id.iv_share);
        baseViewHolder.setText(R.id.tv_like, videoBean.getLike_num());
        baseViewHolder.setText(R.id.tv_comment, videoBean.getComment_num());
        frameLayout.setOnClickListener(View$OnClickListenerC5296o.f20618a);
        if (videoBean.getSelf_like() == 0) {
            z2 = false;
        }
        likeButton.setLiked(Boolean.valueOf(z2));
        likeButton.setOnLikeListener(new C5281b(videoBean, textView, baseViewHolder));
    }

    /* renamed from: f */
    public final void mo19323f(AbstractC5378w abstractC5378w) {
        this.f20584b = abstractC5378w;
    }
}
