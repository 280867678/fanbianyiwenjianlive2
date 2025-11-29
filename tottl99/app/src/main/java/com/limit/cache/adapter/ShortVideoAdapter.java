package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.UserInfo;
import com.bumptech.glide.load.p281q.p282d.C3785r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p341h.C5504h;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.widget.CustomGSYVideoPlayer;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ShortVideoAdapter extends BaseQuickAdapter<ShortVideoBean, BaseViewHolder> {

    /* renamed from: a */
    private final String f20573a = "ShortVideoAdapter";

    /* renamed from: b */
    private AbstractC5378w f20574b;

    /* renamed from: com.limit.cache.adapter.ShortVideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5279a implements AbstractC5265d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f20576b;

        /* renamed from: c */
        final /* synthetic */ ShortVideoBean f20577c;

        C5279a(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
            this.f20576b = baseViewHolder;
            this.f20577c = shortVideoBean;
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: e */
        public void mo19218e(LikeButton likeButton) {
            AbstractC5378w abstractC5378w;
            C7234l.m30617e(likeButton, "likeButton");
            if (ApplicationC5319b.f20658h.mo12209l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                return;
            }
            if (C5504h.m24442b() && (abstractC5378w = ShortVideoAdapter.this.f20574b) != null) {
                abstractC5378w.mo20872D(likeButton, this.f20576b.getLayoutPosition());
            }
            C1463x.m7437j("video_short_like", this.f20577c.getVideo_path(), this.f20577c.getVideo_name(), this.f20577c.getVideo_id());
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: o */
        public void mo19219o(LikeButton likeButton) {
            AbstractC5378w abstractC5378w;
            C7234l.m30617e(likeButton, "likeButton");
            if (ApplicationC5319b.f20658h.mo12209l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5352i.m23845w((Activity) context);
                return;
            }
            if (C5504h.m24442b() && (abstractC5378w = ShortVideoAdapter.this.f20574b) != null) {
                abstractC5378w.mo20871C(likeButton, this.f20576b.getLayoutPosition());
            }
            C1463x.m7437j("video_short_like_un", this.f20577c.getVideo_path(), this.f20577c.getVideo_name(), this.f20577c.getVideo_id());
        }
    }

    public ShortVideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m23505e(BaseViewHolder baseViewHolder) {
        C7234l.m30617e(baseViewHolder, "$helper");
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
        UserInfo mo12205h;
        C7234l.m30617e(baseViewHolder, "helper");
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
            C1427c.f6839a.mo6741e(coverImage, shortVideoBean.getVideo_img(), new C3785r());
        }
        C1427c.C1428a c1428a = C1427c.f6839a;
        String avatar = shortVideoBean.getAvatar();
        if (avatar == null) {
            avatar = "";
        }
        C7234l.m30616d(imageView, "ivAvatar");
        c1428a.mo6738b(avatar, imageView, R.mipmap.icon_round);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        customGSYVideoPlayer.setUpLazy(shortVideoBean.getVideo_path(), false, null, C5508k.m24457g(), shortVideoBean.getVideo_name());
        C1441g.f6854a.mo6766b(this.f20573a, C7234l.m30623k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer.setPlayTag(this.f20573a);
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
            ApplicationC5319b applicationC5319b = ApplicationC5319b.f20658h;
            String str = null;
            if (applicationC5319b != null && (mo12205h = applicationC5319b.mo12205h()) != null) {
                str = mo12205h.getUserId();
            }
            if (!C7234l.m30613a(user_id, str)) {
                baseViewHolder.setGone(R.id.ivAdd, true);
                baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
                baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
                baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
                if (shortVideoBean.is_like() != 0) {
                    z = true;
                }
                likeButton.setLiked(Boolean.valueOf(z));
                likeButton.setOnLikeListener(new C5279a(baseViewHolder, shortVideoBean));
            }
        }
        baseViewHolder.setGone(R.id.ivAdd, false);
        baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
        baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
        baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
        if (shortVideoBean.is_like() != 0) {
        }
        likeButton.setLiked(Boolean.valueOf(z));
        likeButton.setOnLikeListener(new C5279a(baseViewHolder, shortVideoBean));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: d */
    public void convertPayloads(final BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean, List<Object> list) {
        int i;
        ClickNum clickNum;
        ClickNum clickNum2;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(list, "payloads");
        super.convertPayloads(baseViewHolder, shortVideoBean, list);
        int i2 = 0;
        if (C7234l.m30613a(list.get(0), 0)) {
            if (shortVideoBean != null && shortVideoBean.is_attention() == 1) {
                i2 = 1;
            }
            if (i2 != 0) {
                baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow_1);
                new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.adapter.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShortVideoAdapter.m23505e(BaseViewHolder.this);
                    }
                }, 500L);
                return;
            }
            baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow);
            baseViewHolder.setGone(R.id.ivAdd, true);
            return;
        }
        if (C7234l.m30613a(list.get(0), 1)) {
            ((LikeButton) baseViewHolder.getView(R.id.iv_like)).setLiked(Boolean.valueOf(!(shortVideoBean != null && shortVideoBean.is_like() == 0)));
            i = R.id.tv_like;
            if (shortVideoBean != null && (clickNum2 = shortVideoBean.getClickNum()) != null) {
                i2 = clickNum2.getLike();
            }
        } else if (!C7234l.m30613a(list.get(0), 2)) {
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
    public final void mo19305g(AbstractC5378w abstractC5378w) {
        this.f20574b = abstractC5378w;
    }
}
