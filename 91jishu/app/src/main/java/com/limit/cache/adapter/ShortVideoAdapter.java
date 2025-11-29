package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.UserInfo;
import com.bumptech.glide.load.p280q.p281d.C3803r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5290d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p340h.C5530h;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.widget.CustomGSYVideoPlayer;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ShortVideoAdapter extends BaseQuickAdapter<ShortVideoBean, BaseViewHolder> {

    /* renamed from: a */
    private final String f22726a = "ShortVideoAdapter";

    /* renamed from: b */
    private AbstractC5403w f22727b;

    /* renamed from: com.limit.cache.adapter.ShortVideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5304a implements AbstractC5290d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f22729b;

        /* renamed from: c */
        final /* synthetic */ ShortVideoBean f22730c;

        C5304a(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
            this.f22729b = baseViewHolder;
            this.f22730c = shortVideoBean;
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: e */
        public void mo6600e(LikeButton likeButton) {
            AbstractC5403w abstractC5403w;
            C7261l.m1863e(likeButton, "likeButton");
            if (ApplicationC5344b.f22811h.m14597l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                return;
            }
            if (C5530h.m6999b() && (abstractC5403w = ShortVideoAdapter.this.f22727b) != null) {
                abstractC5403w.mo5535D(likeButton, this.f22729b.getLayoutPosition());
            }
            C1481x.m20599j("video_short_like", this.f22730c.getVideo_path(), this.f22730c.getVideo_name(), this.f22730c.getVideo_id());
        }

        @Override // com.like.AbstractC5290d
        /* renamed from: o */
        public void mo6599o(LikeButton likeButton) {
            AbstractC5403w abstractC5403w;
            C7261l.m1863e(likeButton, "likeButton");
            if (ApplicationC5344b.f22811h.m14597l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5377i.m7491w((Activity) context);
                return;
            }
            if (C5530h.m6999b() && (abstractC5403w = ShortVideoAdapter.this.f22727b) != null) {
                abstractC5403w.mo5537C(likeButton, this.f22729b.getLayoutPosition());
            }
            C1481x.m20599j("video_short_like_un", this.f22730c.getVideo_path(), this.f22730c.getVideo_name(), this.f22730c.getVideo_id());
        }
    }

    public ShortVideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m7736e(BaseViewHolder baseViewHolder) {
        C7261l.m1863e(baseViewHolder, "$helper");
        baseViewHolder.setGone(R.id.ivAdd, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0138  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
        UserInfo m14601h;
        C7261l.m1863e(baseViewHolder, "helper");
        if (shortVideoBean == null) {
            return;
        }
        CustomGSYVideoPlayer customGSYVideoPlayer = (CustomGSYVideoPlayer) baseViewHolder.getView(R.id.video_player);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
        ImageView coverImage = customGSYVideoPlayer.getCoverImage();
        boolean z = false;
        if (TextUtils.isEmpty(shortVideoBean.getVideo_img())) {
            coverImage.setVisibility(8);
        } else {
            coverImage.setVisibility(0);
            C1445c.f6845a.m20703e(coverImage, shortVideoBean.getVideo_img(), new C3803r());
        }
        C1445c.C1446a c1446a = C1445c.f6845a;
        String avatar = shortVideoBean.getAvatar();
        if (avatar == null) {
            avatar = "";
        }
        C7261l.m1864d(imageView, "ivAvatar");
        c1446a.m20706b(avatar, imageView, R.mipmap.icon_round);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        customGSYVideoPlayer.setUpLazy(shortVideoBean.getVideo_path(), false, null, C5534k.m6984g(), shortVideoBean.getVideo_name());
        C1459g.f6860a.m20682b(this.f22726a, C7261l.m1857k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer.setPlayTag(this.f22726a);
        customGSYVideoPlayer.setPlayPosition(baseViewHolder.getLayoutPosition());
        customGSYVideoPlayer.setAutoFullWithSize(true);
        customGSYVideoPlayer.setDismissControlTime(GSYVideoView.CHANGE_DELAY_TIME);
        baseViewHolder.addOnClickListener(R.id.ll_comment);
        baseViewHolder.addOnClickListener(R.id.ivAdd);
        baseViewHolder.addOnClickListener(R.id.iv_avatar);
        ClickNum clickNum = shortVideoBean.getClickNum();
        if (clickNum == null) {
            clickNum = new ClickNum(0, 0, 0);
        }
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum.getLike()));
        baseViewHolder.setText(R.id.tv_comment, String.valueOf(clickNum.getComment()));
        baseViewHolder.setText(R.id.tv_play_count, String.valueOf(clickNum.getPlay_num()));
        if (shortVideoBean.is_attention() != 1) {
            String user_id = shortVideoBean.getUser_id();
            ApplicationC5344b applicationC5344b = ApplicationC5344b.f22811h;
            String str = null;
            if (applicationC5344b != null && (m14601h = applicationC5344b.m14601h()) != null) {
                str = m14601h.getUserId();
            }
            if (!C7261l.m1867a(user_id, str)) {
                baseViewHolder.setGone(R.id.ivAdd, true);
                baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
                baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
                baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
                if (shortVideoBean.is_like() != 0) {
                    z = true;
                }
                likeButton.setLiked(Boolean.valueOf(z));
                likeButton.setOnLikeListener(new C5304a(baseViewHolder, shortVideoBean));
            }
        }
        baseViewHolder.setGone(R.id.ivAdd, false);
        baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
        baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
        baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
        if (shortVideoBean.is_like() != 0) {
        }
        likeButton.setLiked(Boolean.valueOf(z));
        likeButton.setOnLikeListener(new C5304a(baseViewHolder, shortVideoBean));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: d */
    public void convertPayloads(final BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean, List<Object> list) {
        int i;
        ClickNum clickNum;
        ClickNum clickNum2;
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(list, "payloads");
        super.convertPayloads(baseViewHolder, shortVideoBean, list);
        int i2 = 0;
        if (C7261l.m1867a(list.get(0), 0)) {
            if (shortVideoBean != null && shortVideoBean.is_attention() == 1) {
                i2 = 1;
            }
            if (i2 != 0) {
                baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow_1);
                new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.adapter.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShortVideoAdapter.m7736e(BaseViewHolder.this);
                    }
                }, 500L);
                return;
            }
            baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow);
            baseViewHolder.setGone(R.id.ivAdd, true);
            return;
        }
        if (C7261l.m1867a(list.get(0), 1)) {
            ((LikeButton) baseViewHolder.getView(R.id.iv_like)).setLiked(Boolean.valueOf(!(shortVideoBean != null && shortVideoBean.is_like() == 0)));
            i = R.id.tv_like;
            if (shortVideoBean != null && (clickNum2 = shortVideoBean.getClickNum()) != null) {
                i2 = clickNum2.getLike();
            }
        } else if (!C7261l.m1867a(list.get(0), 2)) {
            return;
        } else {
            i = R.id.tv_comment;
            if (shortVideoBean != null && (clickNum = shortVideoBean.getClickNum()) != null) {
                i2 = clickNum.getComment();
            }
        }
        baseViewHolder.setText(i, String.valueOf(i2));
    }

    /* renamed from: g */
    public final void m7734g(AbstractC5403w abstractC5403w) {
        this.f22727b = abstractC5403w;
    }
}
