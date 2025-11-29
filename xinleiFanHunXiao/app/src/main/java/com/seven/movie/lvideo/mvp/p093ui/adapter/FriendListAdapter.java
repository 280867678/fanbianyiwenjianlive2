package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.FriendListAdapter */
/* loaded from: classes14.dex */
public class FriendListAdapter extends HLWBaseAdapter<ShortAuthorRep, HLWBaseViewHolder> {
    private OnClickCallBack onClickCallBack;

    /* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.FriendListAdapter$OnClickCallBack */
    /* loaded from: classes13.dex */
    public interface OnClickCallBack {
        void OnLike(int i);
    }

    public FriendListAdapter() {
        super(C4721R.C4728layout.adapter_friend_item);
    }

    public void setOnClickCallBack(OnClickCallBack onClickCallBack) {
        this.onClickCallBack = onClickCallBack;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, ShortAuthorRep shortAuthorRep) {
        hLWBaseViewHolder.setText(C4721R.C4726id.tv_name, shortAuthorRep.getUpName());
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(C4721R.C4726id.iv_head);
        avatarView.setAvatarUrl(StringUtils.emptyString(shortAuthorRep.getUpAvatar()));
        avatarView.setUserType(shortAuthorRep.getUserType());
        TextView textView = (TextView) hLWBaseViewHolder.getView(C4721R.C4726id.tv_attention);
        if (shortAuthorRep.getRelation() == 0 || shortAuthorRep.getRelation() == 2) {
            textView.setSelected(true);
            textView.setText("关注");
        } else {
            textView.setSelected(false);
            textView.setText("已关注");
        }
        hLWBaseViewHolder.addOnClickListener(C4721R.C4726id.iv_head);
        hLWBaseViewHolder.setOnClickListener(C4721R.C4726id.tv_attention, new HOnClickListener(10000) { // from class: com.seven.movie.lvideo.mvp.ui.adapter.FriendListAdapter.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (FriendListAdapter.this.onClickCallBack != null) {
                    FriendListAdapter.this.onClickCallBack.OnLike(hLWBaseViewHolder.getAdapterPosition());
                }
            }
        });
    }

    public void refreshAttention(int i) {
        TextView textView = (TextView) getViewByPosition(i, C4721R.C4726id.tv_attention);
        ShortAuthorRep shortAuthorRep = getData().get(i);
        if (shortAuthorRep.getRelation() == 0 || shortAuthorRep.getRelation() == 2) {
            textView.setSelected(true);
            textView.setText("关注");
            return;
        }
        textView.setSelected(false);
        textView.setText("已关注");
    }
}
