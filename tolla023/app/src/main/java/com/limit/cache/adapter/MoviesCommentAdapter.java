package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p348ui.widget.ReadMoreTextView;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class MoviesCommentAdapter extends BaseQuickAdapter<MoviesComment, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22920a;

    /* renamed from: b */
    private AbstractC5464b0 f22921b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.MoviesCommentAdapter$a */
    /* loaded from: classes.dex */
    public class C5378a implements AbstractC5363d {

        /* renamed from: a */
        final /* synthetic */ BaseViewHolder f22922a;

        C5378a(BaseViewHolder baseViewHolder) {
            this.f22922a = baseViewHolder;
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: e */
        public void mo7155e(LikeButton likeButton) {
            if (MoviesCommentAdapter.this.f22921b != null) {
                MoviesCommentAdapter.this.f22921b.mo5608G(likeButton, this.f22922a.getLayoutPosition());
            }
        }

        @Override // com.like.AbstractC5363d
        /* renamed from: k */
        public void mo7153k(LikeButton likeButton) {
            likeButton.setLiked(Boolean.TRUE);
            C1467b0.m21713e(((BaseQuickAdapter) MoviesCommentAdapter.this).mContext, ((BaseQuickAdapter) MoviesCommentAdapter.this).mContext.getString(R.string.already_liked));
        }
    }

    public MoviesCommentAdapter(int i, boolean z) {
        super(i);
        this.f22920a = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0103  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, MoviesComment moviesComment) {
        Context context;
        int i;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.image_item_comment_user);
        TextView textView = (TextView) baseViewHolder.getView(R.id.text_item_comment_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.text_item_comment_time);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.text_itemn_comment_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iamge_item_comment_mark);
        LikeButton likeButton = (LikeButton) baseViewHolder.getView(R.id.image_item_comment_zan);
        ReadMoreTextView readMoreTextView = (ReadMoreTextView) baseViewHolder.getView(R.id.text_item_comment_content);
        View view = baseViewHolder.getView(R.id.layout_comment_item);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.text_item_comment_replay_one);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.text_item_comment_replay_two);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.text_item_comment_checklooknum);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_reply);
        if (this.f22920a) {
            imageView3.setVisibility(0);
        } else {
            imageView3.setVisibility(8);
        }
        if (TextUtils.isEmpty(moviesComment.getAvatar())) {
            imageView.setImageResource(R.drawable.ic_head_l);
        } else {
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(moviesComment.getAvatar()).mo8397h().mo8408c0(R.drawable.ic_head_l).m14929B0(imageView);
        }
        C1457d.m21753a(moviesComment.getAvatar(), imageView, R.drawable.ic_head_l);
        if (moviesComment.getIs_super_vip() == 1) {
            context = this.mContext;
            i = R.drawable.super_vip;
        } else if (moviesComment.getIs_vip() != 1) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            C1478j.m21679o(moviesComment.getNick_name(), textView);
            C1478j.m21679o(moviesComment.getCreate_time(), textView2);
            C1478j.m21679o(moviesComment.getUp_num() + "", textView3);
            likeButton.setLiked(Boolean.valueOf(moviesComment.getIs_up() != 1));
            readMoreTextView.setText(moviesComment.getContent());
            if (moviesComment.getReplys() != null || moviesComment.getReplys().size() == 0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                C1478j.m21679o(moviesComment.getReplys().get(0).getNick_name() + "等" + moviesComment.getReplys_num() + "人回复 >", textView4);
            }
            likeButton.setOnLikeListener(new C5378a(baseViewHolder));
            baseViewHolder.addOnClickListener(R.id.iv_reply);
            baseViewHolder.addOnClickListener(R.id.layout_comment_item);
        } else {
            context = this.mContext;
            i = R.drawable.icon_mine_name_vip;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0464b.m25680d(context, i), (Drawable) null);
        C1478j.m21679o(moviesComment.getNick_name(), textView);
        C1478j.m21679o(moviesComment.getCreate_time(), textView2);
        C1478j.m21679o(moviesComment.getUp_num() + "", textView3);
        likeButton.setLiked(Boolean.valueOf(moviesComment.getIs_up() != 1));
        readMoreTextView.setText(moviesComment.getContent());
        if (moviesComment.getReplys() != null) {
        }
        view.setVisibility(8);
        likeButton.setOnLikeListener(new C5378a(baseViewHolder));
        baseViewHolder.addOnClickListener(R.id.iv_reply);
        baseViewHolder.addOnClickListener(R.id.layout_comment_item);
    }

    /* renamed from: e */
    public void m8657e(AbstractC5464b0 abstractC5464b0) {
        this.f22921b = abstractC5464b0;
    }
}
