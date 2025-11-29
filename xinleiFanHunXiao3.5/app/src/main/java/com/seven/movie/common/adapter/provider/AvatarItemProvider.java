package com.seven.movie.common.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

/* loaded from: classes10.dex */
public class AvatarItemProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 4;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3954R.C3961layout.item_actress_avatar;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        if (multiTypePoster == null) {
            hLWBaseViewHolder.setImageUrl(C3954R.C3959id.civ_item_avatar, "", true);
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_item_avatar_name, "");
            return;
        }
        if (multiTypePoster.isLastLine()) {
            int groupCount = multiTypePoster.getGroupCount() % 4;
            RoundFrameLayout roundFrameLayout = (RoundFrameLayout) hLWBaseViewHolder.getView(C3954R.C3959id.rfl_item_avatar);
            if (groupCount == 1) {
                roundFrameLayout.getDelegate().setCornerRadius_BL(ArmsUtils.dip2px(this.mContext, 4.0f));
            } else if (groupCount == 0) {
                roundFrameLayout.getDelegate().setCornerRadius_BR(ArmsUtils.dip2px(this.mContext, 4.0f));
            } else {
                roundFrameLayout.getDelegate().setCornerRadius_BR(ArmsUtils.dip2px(this.mContext, 0.0f));
            }
            hLWBaseViewHolder.setGone(C3954R.C3959id.v_item_avatar_divider, true);
        } else {
            hLWBaseViewHolder.setGone(C3954R.C3959id.v_item_avatar_divider, false);
        }
        if (multiTypePoster.getExtraType() == -1) {
            hLWBaseViewHolder.setVisible(C3954R.C3959id.civ_item_avatar, false);
            hLWBaseViewHolder.setVisible(C3954R.C3959id.tv_item_avatar_name, false);
            return;
        }
        hLWBaseViewHolder.setVisible(C3954R.C3959id.civ_item_avatar, true);
        hLWBaseViewHolder.setVisible(C3954R.C3959id.tv_item_avatar_name, true);
        PosterInfo posterMovie = multiTypePoster.getPosterMovie();
        if (posterMovie == null) {
            hLWBaseViewHolder.setImageUrl(C3954R.C3959id.civ_item_avatar, "", true);
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_item_avatar_name, "");
            return;
        }
        PosterInfo.VodImgRsBean vodImgRs = posterMovie.getVodImgRs();
        if (vodImgRs != null) {
            String cycleLarge = vodImgRs.getCycleLarge();
            if (posterMovie.getModuleType() == 2) {
                hLWBaseViewHolder.getmHImageConfig().providerPlaceholderAvatar();
            } else {
                hLWBaseViewHolder.getmHImageConfig().providerMCNAvatar();
            }
            hLWBaseViewHolder.setImageUrl(C3954R.C3959id.civ_item_avatar, cycleLarge, true);
        } else {
            hLWBaseViewHolder.setImageUrl(C3954R.C3959id.civ_item_avatar, "", true);
        }
        String title = posterMovie.getTitle();
        if (StringUtils.isNotEmpty(title)) {
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_item_avatar_name, title);
        } else {
            hLWBaseViewHolder.setText(C3954R.C3959id.tv_item_avatar_name, "");
        }
        hLWBaseViewHolder.addOnClickListener(C3954R.C3959id.ll_item_avatar_container);
    }
}
