package com.seven.movie.lvideo.mvp.ui.adapter;

import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;

public class FriendListAdapter extends HLWBaseAdapter<ShortAuthorRep, HLWBaseViewHolder> {
    private FriendListAdapter$OnClickCallBack onClickCallBack;

    public FriendListAdapter() {
        super(R.layout.adapter_friend_item);
    }

    public void setOnClickCallBack(FriendListAdapter$OnClickCallBack friendListAdapter$OnClickCallBack) {
        this.onClickCallBack = friendListAdapter$OnClickCallBack;
    }

    protected void convert(final HLWBaseViewHolder hLWBaseViewHolder, ShortAuthorRep shortAuthorRep) {
        hLWBaseViewHolder.setText(R.id.tv_name, shortAuthorRep.getUpName());
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(R.id.iv_head);
        avatarView.setAvatarUrl(StringUtils.emptyString(shortAuthorRep.getUpAvatar()));
        avatarView.setUserType(shortAuthorRep.getUserType());
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_attention);
        if (shortAuthorRep.getRelation() != 0) {
            if (shortAuthorRep.getRelation() != 2) {
                textView.setSelected(false);
                textView.setText("已关注");
                hLWBaseViewHolder.addOnClickListener(new int[]{R.id.iv_head});
                hLWBaseViewHolder.setOnClickListener(R.id.tv_attention, new HOnClickListener(10000) {
                    public void onMultiClick(View view) {
                        if (FriendListAdapter.this.onClickCallBack != null) {
                            FriendListAdapter.this.onClickCallBack.OnLike(hLWBaseViewHolder.getAdapterPosition());
                        }
                    }
                });
            }
        }
        textView.setSelected(true);
        textView.setText("关注");
        hLWBaseViewHolder.addOnClickListener(new int[]{R.id.iv_head});
        hLWBaseViewHolder.setOnClickListener(R.id.tv_attention, /* anonymous class already generated */);
    }

    public void refreshAttention(int i) {
        TextView textView = (TextView) getViewByPosition(i, R.id.tv_attention);
        ShortAuthorRep shortAuthorRep = (ShortAuthorRep) getData().get(i);
        if (shortAuthorRep.getRelation() != 0) {
            if (shortAuthorRep.getRelation() != 2) {
                textView.setSelected(0);
                textView.setText("已关注");
                return;
            }
        }
        textView.setSelected(1);
        textView.setText("关注");
    }
}
