package com.limit.cache.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0464b;
import com.blankj.utilcode.util.C3432z;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.VideoComment;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;

/* loaded from: classes.dex */
public class VideoCommentAdapter extends BaseQuickAdapter<VideoComment, BaseViewHolder> {
    public VideoCommentAdapter(List<VideoComment> list) {
        super(R.layout.item_video_comment, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0066  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, VideoComment videoComment) {
        Context context;
        int i;
        baseViewHolder.setText(R.id.tv_nickname, videoComment.getNick_name());
        if (videoComment.is_super_vip() == 1) {
            context = this.mContext;
            i = R.drawable.super_vip;
        } else if (videoComment.is_vip() != 1) {
            ((TextView) baseViewHolder.getView(R.id.tv_nickname)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            baseViewHolder.setText(R.id.tv_content, videoComment.getContent());
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_like);
            C1445c.m20710a(videoComment.getUser_header(), (ImageView) baseViewHolder.getView(R.id.iv_head), R.drawable.ic_head_l);
            imageView.setImageResource(videoComment.getSelf_like() != 0 ? R.drawable.image_comment_zan_normal : R.drawable.praise_press);
            baseViewHolder.setText(R.id.tv_like_count, videoComment.getLike_num());
            baseViewHolder.setText(R.id.tv_time, C1462i.m20668e(C3432z.m14198c(videoComment.getComment_time()), false));
        } else {
            context = this.mContext;
            i = R.drawable.icon_mine_name_vip;
        }
        ((TextView) baseViewHolder.getView(R.id.tv_nickname)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0464b.m24645d(context, i), (Drawable) null);
        baseViewHolder.setText(R.id.tv_content, videoComment.getContent());
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_like);
        C1445c.m20710a(videoComment.getUser_header(), (ImageView) baseViewHolder.getView(R.id.iv_head), R.drawable.ic_head_l);
        imageView2.setImageResource(videoComment.getSelf_like() != 0 ? R.drawable.image_comment_zan_normal : R.drawable.praise_press);
        baseViewHolder.setText(R.id.tv_like_count, videoComment.getLike_num());
        baseViewHolder.setText(R.id.tv_time, C1462i.m20668e(C3432z.m14198c(videoComment.getComment_time()), false));
    }
}
