package com.seven.movie.user.mvp.adapter;

import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.Avatarp;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class AvatarAdapter extends HLWBaseAdapter<Avatarp, HLWBaseViewHolder> {
    public AvatarAdapter() {
        super(R.layout.item_avatar_list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Avatarp avatarp) {
        if (avatarp.isFirstIcon()) {
            hLWBaseViewHolder.setGone(R.id.rl_album, true);
            hLWBaseViewHolder.setGone(R.id.rl_avatar, false);
            return;
        }
        hLWBaseViewHolder.setGone(R.id.rl_album, false);
        hLWBaseViewHolder.setGone(R.id.rl_avatar, true);
        hLWBaseViewHolder.getmHImageConfig().providerPlaceholderAvatar();
        hLWBaseViewHolder.setImageUrl(R.id.cv_avatar, StringUtils.emptyString(avatarp.getAvatarPath()));
        hLWBaseViewHolder.setGone(R.id.iv_select, avatarp.isSelect());
        hLWBaseViewHolder.setGone(R.id.iv_using, avatarp.isUsing());
    }
}
