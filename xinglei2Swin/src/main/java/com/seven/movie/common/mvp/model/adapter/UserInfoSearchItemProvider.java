package com.seven.movie.common.mvp.model.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.common.R;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/UserInfoSearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "item", "position", "", "layout", "viewType", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UserInfoSearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    public int viewType() {
        return 3;
    }

    public int layout() {
        return R.layout.item_user_fans;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull MultiSearchItem multiSearchItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(multiSearchItem, "item");
        hLWBaseViewHolder.getmHImageConfig();
        AvatarView avatarView = (AvatarView) hLWBaseViewHolder.getView(R.id.iv_avatar);
        multiSearchItem = multiSearchItem.getUserInfo();
        if (multiSearchItem != null) {
            String avatarUrl = multiSearchItem.getAvatarUrl();
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            avatarView.setAvatarUrl(avatarUrl);
            avatarView.setUserType(multiSearchItem.getUserType());
            hLWBaseViewHolder.setGone(R.id.iv_sign, multiSearchItem.getCreateFlag());
            hLWBaseViewHolder.setText(R.id.tv_name, multiSearchItem.getNickName());
            hLWBaseViewHolder.setText(R.id.tv_new_time, multiSearchItem.getFansAndWorksInfo());
            hLWBaseViewHolder.setGone(R.id.fl_attention, multiSearchItem.isShowAttention());
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.fl_attention, R.id.ll_user});
        }
    }
}
