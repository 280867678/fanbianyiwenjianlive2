package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0453b;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p343ui.widget.ReadMoreTextView;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1465z;

/* loaded from: classes.dex */
public class MoviesCommentAdapter extends BaseQuickAdapter<MoviesComment, BaseViewHolder> {

    /* renamed from: a */
    private boolean f20564a;

    /* renamed from: b */
    private AbstractC5378w f20565b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.adapter.MoviesCommentAdapter$a */
    /* loaded from: classes.dex */
    public class C5278a implements AbstractC5265d {

        /* renamed from: a */
        final /* synthetic */ BaseViewHolder f20566a;

        C5278a(BaseViewHolder baseViewHolder) {
            this.f20566a = baseViewHolder;
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: e */
        public void mo19218e(LikeButton likeButton) {
            if (MoviesCommentAdapter.this.f20565b != null) {
                MoviesCommentAdapter.this.f20565b.mo20872D(likeButton, this.f20566a.getLayoutPosition());
            }
        }

        @Override // com.like.AbstractC5265d
        /* renamed from: o */
        public void mo19219o(LikeButton likeButton) {
            likeButton.setLiked(Boolean.TRUE);
            C1465z.m7463e(((BaseQuickAdapter) MoviesCommentAdapter.this).mContext, ((BaseQuickAdapter) MoviesCommentAdapter.this).mContext.getString(R.string.already_liked));
        }
    }

    public MoviesCommentAdapter(int i, boolean z) {
        super(i);
        this.f20564a = z;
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
        if (this.f20564a) {
            imageView3.setVisibility(0);
        } else {
            imageView3.setVisibility(8);
        }
        if (TextUtils.isEmpty(moviesComment.getAvatar())) {
            imageView.setImageResource(R.drawable.ic_head_l);
        } else {
            ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12933x(moviesComment.getAvatar()).mo13626g().mo13617a0(R.drawable.ic_head_l).mo12907z0(imageView);
        }
        C1427c.m7324a(moviesComment.getAvatar(), imageView, R.drawable.ic_head_l);
        if (moviesComment.getIs_super_vip() == 1) {
            context = this.mContext;
            i = R.drawable.super_vip;
        } else if (moviesComment.getIs_vip() != 1) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            C1444i.m7378k(moviesComment.getNick_name(), textView);
            C1444i.m7378k(moviesComment.getCreate_time(), textView2);
            C1444i.m7378k(moviesComment.getUp_num() + "", textView3);
            likeButton.setLiked(Boolean.valueOf(moviesComment.getIs_up() != 1));
            readMoreTextView.setText(moviesComment.getContent());
            if (moviesComment.getReplys() != null || moviesComment.getReplys().size() == 0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                C1444i.m7378k(moviesComment.getReplys().get(0).getNick_name() + "等" + moviesComment.getReplys_num() + "人回复 >", textView4);
            }
            likeButton.setOnLikeListener(new C5278a(baseViewHolder));
            baseViewHolder.addOnClickListener(R.id.iv_reply);
            baseViewHolder.addOnClickListener(R.id.layout_comment_item);
        } else {
            context = this.mContext;
            i = R.drawable.icon_mine_name_vip;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0453b.m2468d(context, i), (Drawable) null);
        C1444i.m7378k(moviesComment.getNick_name(), textView);
        C1444i.m7378k(moviesComment.getCreate_time(), textView2);
        C1444i.m7378k(moviesComment.getUp_num() + "", textView3);
        likeButton.setLiked(Boolean.valueOf(moviesComment.getIs_up() != 1));
        readMoreTextView.setText(moviesComment.getContent());
        if (moviesComment.getReplys() != null) {
        }
        view.setVisibility(8);
        likeButton.setOnLikeListener(new C5278a(baseViewHolder));
        baseViewHolder.addOnClickListener(R.id.iv_reply);
        baseViewHolder.addOnClickListener(R.id.layout_comment_item);
    }

    /* renamed from: e */
    public void mo19277e(AbstractC5378w abstractC5378w) {
        this.f20565b = abstractC5378w;
    }
}
