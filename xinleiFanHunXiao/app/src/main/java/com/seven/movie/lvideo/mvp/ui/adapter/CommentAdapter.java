package com.seven.movie.lvideo.mvp.ui.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonservice.lvideo.bean.CommentBean;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class CommentAdapter extends HLWBaseAdapter<CommentBean, HLWBaseViewHolder> {
    private OnClickCallBack onClickCallBack;

    /* loaded from: classes13.dex */
    public interface OnClickCallBack {
        void OnLike(int i, int i2);
    }

    public CommentAdapter() {
        super(R.layout.adapter_comment_item);
    }

    public void setOnClickCallBack(OnClickCallBack onClickCallBack) {
        this.onClickCallBack = onClickCallBack;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final CommentBean commentBean) {
        hLWBaseViewHolder.setText(R.id.tv_name, commentBean.getNickName());
        hLWBaseViewHolder.getmHImageConfig().providerSmallAvatar();
        if (StringUtils.isNotEmpty(commentBean.getAvatarUrl())) {
            hLWBaseViewHolder.setImageUrl(R.id.iv_head, commentBean.getAvatarUrl(), true);
        } else {
            hLWBaseViewHolder.setImageResource(R.id.iv_head, R.mipmap.my_profile_nor);
        }
        hLWBaseViewHolder.setGone(R.id.tv_author, commentBean.isUp());
        hLWBaseViewHolder.setText(R.id.tv_comment, commentBean.getContent());
        hLWBaseViewHolder.setText(R.id.tv_time, NumberUtils.getFriendlyTimeSpanByNow(commentBean.getCreateTime()));
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_like_num);
        ImageView imageView = (ImageView) hLWBaseViewHolder.getView(R.id.iv_like);
        textView.setText(commentBean.getLikeNum() > 0 ? NumberUtils.formatNumberToW(commentBean.getLikeNum()) : "点赞");
        if (commentBean.isLikeFlag()) {
            imageView.setImageResource(R.mipmap.iv_comment_like_red);
            textView.setSelected(true);
        } else {
            imageView.setImageResource(R.mipmap.iv_comment_like_gray);
            textView.setSelected(false);
        }
        hLWBaseViewHolder.addOnClickListener(R.id.ll_report);
        hLWBaseViewHolder.addOnClickListener(R.id.iv_head);
        hLWBaseViewHolder.setOnClickListener(R.id.ll_like, new HOnClickListener(10000) { // from class: com.seven.movie.lvideo.mvp.ui.adapter.CommentAdapter.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (CommentAdapter.this.onClickCallBack != null) {
                    CommentAdapter.this.onClickCallBack.OnLike(commentBean.getId(), hLWBaseViewHolder.getAdapterPosition());
                }
            }
        });
    }

    public void refreshLike(int i) {
        TextView textView = (TextView) getViewByPosition(i, R.id.tv_like_num);
        ImageView imageView = (ImageView) getViewByPosition(i, R.id.iv_like);
        CommentBean commentBean = getData().get(i);
        textView.setText(commentBean.getLikeNum() > 0 ? NumberUtils.formatNumberToW(commentBean.getLikeNum()) : "点赞");
        if (commentBean.isLikeFlag()) {
            imageView.setImageResource(R.mipmap.iv_comment_like_red);
            textView.setSelected(true);
            return;
        }
        imageView.setImageResource(R.mipmap.iv_comment_like_gray);
        textView.setSelected(false);
    }
}
