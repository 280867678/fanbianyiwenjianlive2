package com.limit.cache.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.UserAvatar;
import com.basics.frame.bean.UserInfo;
import com.bumptech.glide.load.p285q.p286d.C3876r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.widget.CustomGSYVideoPlayer;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ShortVideoAdapter extends BaseQuickAdapter<ShortVideoBean, BaseViewHolder> {

    /* renamed from: a */
    private final String f22933a = "ShortVideoAdapter";

    /* renamed from: b */
    private AbstractC5464b0 f22934b;

    /* renamed from: com.limit.cache.adapter.ShortVideoAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5379a implements AbstractC5363d {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f22936b;

        /* renamed from: c */
        final /* synthetic */ ShortVideoBean f22937c;

        C5379a(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
            this.f22936b = baseViewHolder;
            this.f22937c = shortVideoBean;
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: e */
        public void mo7155e(LikeButton likeButton) {
            AbstractC5464b0 abstractC5464b0;
            C7603l.m1980e(likeButton, "likeButton");
            if (ApplicationC5437b.f23061h.m15534l()) {
                likeButton.setLiked(Boolean.FALSE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                return;
            }
            if (C5671m.m7667b() && (abstractC5464b0 = ShortVideoAdapter.this.f22934b) != null) {
                abstractC5464b0.mo5608G(likeButton, this.f22936b.getLayoutPosition());
            }
            C1498z.m21611j("video_short_like", this.f22937c.getVideo_path(), this.f22937c.getVideo_name(), this.f22937c.getVideo_id());
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: k */
        public void mo7153k(LikeButton likeButton) {
            AbstractC5464b0 abstractC5464b0;
            C7603l.m1980e(likeButton, "likeButton");
            if (ApplicationC5437b.f23061h.m15534l()) {
                likeButton.setLiked(Boolean.TRUE);
                Context context = ((BaseQuickAdapter) ShortVideoAdapter.this).mContext;
                Objects.requireNonNull(context, "null cannot be cast to non-null type android.app.Activity");
                C5477j.m8341B((Activity) context);
                return;
            }
            if (C5671m.m7667b() && (abstractC5464b0 = ShortVideoAdapter.this.f22934b) != null) {
                abstractC5464b0.mo5609E(likeButton, this.f22936b.getLayoutPosition());
            }
            C1498z.m21611j("video_short_like_un", this.f22937c.getVideo_path(), this.f22937c.getVideo_name(), this.f22937c.getVideo_id());
        }
    }

    public ShortVideoAdapter() {
        super((int) R.layout.item_video_pager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m8605e(BaseViewHolder baseViewHolder) {
        C7603l.m1980e(baseViewHolder, "$helper");
        baseViewHolder.setGone(R.id.ivAdd, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0143  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean) {
        UserInfo m15538h;
        String avatar;
        C7603l.m1980e(baseViewHolder, "helper");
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
            C1457d.f6844a.m21746e(coverImage, shortVideoBean.getVideo_img(), new C3876r());
        }
        C1457d.C1458a c1458a = C1457d.f6844a;
        UserAvatar userAvatar = shortVideoBean.getUserAvatar();
        String str = "";
        if (userAvatar != null && (avatar = userAvatar.getAvatar()) != null) {
            str = avatar;
        }
        C7603l.m1981d(imageView, "ivAvatar");
        c1458a.m21749b(str, imageView, R.drawable.icon_round);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_like);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.iv_like);
        customGSYVideoPlayer.setUpLazy(shortVideoBean.getVideo_path(), false, null, C5677p.m7639g(), shortVideoBean.getVideo_name());
        C1474g.f6864a.m21703b(this.f22933a, C7603l.m1974k("adapter:", Integer.valueOf(baseViewHolder.getLayoutPosition())));
        customGSYVideoPlayer.setPlayTag(this.f22933a);
        customGSYVideoPlayer.setPlayPosition(baseViewHolder.getLayoutPosition());
        customGSYVideoPlayer.setAutoFullWithSize(true);
        customGSYVideoPlayer.setDismissControlTime(GSYVideoView.CHANGE_DELAY_TIME);
        baseViewHolder.addOnClickListener(R.id.ll_comment);
        baseViewHolder.addOnClickListener(R.id.iv_share);
        baseViewHolder.addOnClickListener(R.id.ivAdd);
        baseViewHolder.addOnClickListener(R.id.iv_avatar);
        ClickNum clickNum = shortVideoBean.getClickNum();
        if (clickNum == null) {
            clickNum = new ClickNum(0, 0);
        }
        baseViewHolder.setText(R.id.tv_like, String.valueOf(clickNum.getLike()));
        baseViewHolder.setText(R.id.tv_comment, String.valueOf(clickNum.getComment()));
        if (shortVideoBean.is_attention() != 1) {
            String user_id = shortVideoBean.getUser_id();
            ApplicationC5437b applicationC5437b = ApplicationC5437b.f23061h;
            String str2 = null;
            if (applicationC5437b != null && (m15538h = applicationC5437b.m15538h()) != null) {
                str2 = m15538h.getUserId();
            }
            if (!C7603l.m1984a(user_id, str2)) {
                baseViewHolder.setGone(R.id.ivAdd, true);
                baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
                baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
                baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
                if (shortVideoBean.is_like() != 0) {
                    z = true;
                }
                likeButton.setLiked(Boolean.valueOf(z));
                likeButton.setOnLikeListener(new C5379a(baseViewHolder, shortVideoBean));
            }
        }
        baseViewHolder.setGone(R.id.ivAdd, false);
        baseViewHolder.setGone(R.id.ll_like, !shortVideoBean.isHidePraise());
        baseViewHolder.setGone(R.id.ll_comment, !shortVideoBean.isHideComment());
        baseViewHolder.setGone(R.id.fl_avatar, !shortVideoBean.isHideAvatar());
        if (shortVideoBean.is_like() != 0) {
        }
        likeButton.setLiked(Boolean.valueOf(z));
        likeButton.setOnLikeListener(new C5379a(baseViewHolder, shortVideoBean));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: d */
    public void convertPayloads(final BaseViewHolder baseViewHolder, ShortVideoBean shortVideoBean, List<Object> list) {
        int i;
        ClickNum clickNum;
        ClickNum clickNum2;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(list, "payloads");
        super.convertPayloads(baseViewHolder, shortVideoBean, list);
        int i2 = 0;
        if (C7603l.m1984a(list.get(0), 0)) {
            if (shortVideoBean != null && shortVideoBean.is_attention() == 1) {
                i2 = 1;
            }
            if (i2 != 0) {
                baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow_1);
                new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.adapter.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShortVideoAdapter.m8605e(BaseViewHolder.this);
                    }
                }, 500L);
                return;
            }
            baseViewHolder.setImageResource(R.id.ivAdd, R.drawable.icon_video_follow);
            baseViewHolder.setGone(R.id.ivAdd, true);
            return;
        }
        if (C7603l.m1984a(list.get(0), 1)) {
            ((LikeButton) baseViewHolder.getView(R.id.iv_like)).setLiked(Boolean.valueOf(!(shortVideoBean != null && shortVideoBean.is_like() == 0)));
            i = R.id.tv_like;
            if (shortVideoBean != null && (clickNum2 = shortVideoBean.getClickNum()) != null) {
                i2 = clickNum2.getLike();
            }
        } else if (!C7603l.m1984a(list.get(0), 2)) {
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
    public final void m8603g(AbstractC5464b0 abstractC5464b0) {
        this.f22934b = abstractC5464b0;
    }
}
